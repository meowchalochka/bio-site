;; @file    <services/codeberg.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <codeberg fetch api for dynamic loading repos>
;; @version <2.0>

;; @secstart->@secname <ns>
(ns bio-site.services.codeberg)
;; @secend->@secname   <ns>

;; @secstart->@secname <reposcache>
  ;; @funcinfo <localStorage cache for codeberg repos with 1h ttl>
(def ^:private cache-key "codeberg-repos-cache")
(def ^:private cache-ttl-ms (* 60 60 1000))

  ;; @funcinfo <keep only fields needed by the ui (codeberg/gitea field names)>
(defn- slim-repo
  [repo]
  (select-keys repo [:name :description :html_url :stars_count
                     :forks_count :language :languages :topics :updated_at]))

  ;; @funcinfo <read cached repos from localStorage, nil if missing or expired>
(defn- read-cache []
  (try
    (when-let [raw (.getItem js/localStorage cache-key)]
      (let [cached (js->clj (js/JSON.parse raw) :keywordize-keys true)
            ts     (:ts cached)]
        (when (and ts (> (+ ts cache-ttl-ms) (.now js/Date)))
          (:repos cached))))
    (catch js/Error _ nil)))

  ;; @funcinfo <write repos to localStorage with current timestamp>
(defn- write-cache!
  [repos]
  (try
    (.setItem js/localStorage cache-key
              (js/JSON.stringify (clj->js {:ts (.now js/Date) :repos repos})))
    (catch js/Error _ nil)))
;; @secend->@secname   <reposcache>

;; @secstart->@secname <fetchfresh>
  ;; @funcinfo <throw if codeberg answers with non-ok status>
(defn- check-res!
  [res]
  (if (.-ok res)
    res
    (let [status (.-status res)]
      (throw (js/Error. (if (= status 429)
                          "codeberg rate limit, try later"
                          (str "codeberg error " status)))))))

  ;; @funcinfo <fetch languages for one repo, empty map on failure>
(defn- fetch-one-langs!
  [repo]
  (let [owner "meowchalochka"
        name  (:name repo)
        url   (str "https://codeberg.org/api/v1/repos/" owner "/" name "/languages")]
    (-> (js/fetch url
                  #js {:cache "force-cache"
                       :headers #js {"Accept" "application/json"}})
        (.then (fn [res] (if (.-ok res) (.json res) (js/Promise.resolve #js {}))))
        (.then (fn [langs] (assoc repo :languages (js->clj langs :keywordize-keys true))))
        (.catch (fn [_] (assoc repo :languages {}))))))

  ;; @funcinfo <fetch languages in chunks of 5 to save rate limit>
(defn- fetch-langs-limited!
  [repos]
  (let [chunks (partition-all 5 repos)]
    (reduce (fn [acc chunk]
              (.then acc
                (fn [done]
                  (-> (js/Promise.all (into-array (map fetch-one-langs! chunk)))
                      (.then (fn [res] (into done (array-seq res))))))))
            (js/Promise.resolve [])
            chunks)))

  ;; @funcinfo <fetch codeberg repos, async, on-success (repos) and on-error (err-msg)>
(defn- fetch-fresh!
  [on-success on-error]

  (let [stale-by-name (into {} (map (fn [r] [(:name r) r])
                                    (or (read-cache) [])))]
    (-> (js/fetch "https://codeberg.org/api/v1/users/meowchalochka/repos?limit=50"
                  #js {:cache "no-store"
                       :headers #js {"Accept" "application/json"}})
      (.then check-res!)
      (.then #(.json %))
      (.then (fn [data]
               (let [repos    (js->clj data :keywordize-keys true)
                     ;; codeberg repos don't have :fork field; filter by :mirror if needed
                     filtered (filter #(not (:mirror %)) repos)
                     ;; codeberg uses :updated_at, sort descending
                     sorted   (sort-by :updated_at #(compare %2 %1) filtered)
                     ;; reuse cached languages when updated_at is unchanged
                     reuse    (into {} (keep (fn [r]
                                               (let [old (get stale-by-name (:name r))]
                                                 (when (and old
                                                            (= (:updated_at old) (:updated_at r))
                                                            (seq (:languages old)))
                                                   [(:name r) (:languages old)])))
                                             sorted))
                     to-fetch (remove #(contains? reuse (:name %)) sorted)]
                 (if (empty? to-fetch)
                   (js/Promise.resolve
                    (map #(assoc % :languages (get reuse (:name %))) sorted))
                   (-> (fetch-langs-limited! to-fetch)
                       (.then (fn [fetched]
                                (let [by-name (into reuse (map (fn [r] [(:name r) (:languages r)]) fetched))]
                                  (map (fn [r]
                                         (let [langs (get by-name (:name r))]
                                           (if (seq langs)
                                             (assoc r :languages langs)
                                             (if-let [old (get stale-by-name (:name r))]
                                               (assoc r :languages (:languages old))
                                               r))))
                                       sorted)))))))))
      (.then (fn [repos-with-langs]
               (let [slim (map slim-repo repos-with-langs)]
                 (write-cache! slim)
                 (on-success slim))))
      (.catch (fn [err]
                (on-error (.-message err)))))))
;; @secend->@secname   <fetchfresh>

;; @secstart->@secname <fetchrepos>
  ;; @funcinfo <public fetch, cached repos first, then fresh>
(defn fetch-repos!
  [on-success on-error]

  (let [cached (read-cache)]
    (when cached
      (on-success cached))

    (fetch-fresh!
     (fn [repos] (on-success repos))
     (fn [msg] (when-not cached (on-error msg))))))
;; @secend->@secname   <fetchrepos>

;; @secstart->@secname <calcpercents>
  ;; @funcinfo <calc language percentages>
(defn calc-lang-percents
  [languages]

  (let [total (reduce + (vals languages))]
    (if (zero? total)
      []
      (->> languages
           (map (fn [[lang bytes]]
                  {:lang    (name lang)
                   :percent (/ (* bytes 100.0) total)}))
           (sort-by :percent >)))))
;; @secend->@secname   <calcpercents>

;; @secstart->@secname <stats>
  ;; @funcinfo <public stats fetch, reuses repos cache, returns repos count and stars sum>
(defn fetch-stats!
  [on-success]
  (fetch-repos!
   (fn [repos]
     (on-success {:repos (count repos)
                  :stars (reduce + 0 (map :stars_count repos))}))
   (fn [_] nil)))
;; @secend->@secname   <stats>
