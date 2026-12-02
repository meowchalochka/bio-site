;; @file    <components/repo-card.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <repos card component>
;; @version <1.17>

;; @secstart->@secname <ns>
(ns bio-site.ui.components.repo-card
  (:require [reagent.core :as r]
            [bio-site.i18n :as i18n]))
;; @secend->@secname   <ns>

;; @secstart->@secname <icons>
  ;; @info <inline icons, no font or cdn dependency>
(def ^:private star-path
  "M8 .25a.75.75 0 0 1 .673.418l1.882 3.815 4.21.612a.75.75 0 0 1 .416 1.279l-3.046 2.97.719 4.192a.75.75 0 0 1-1.088.791L8 12.347l-3.766 1.98a.75.75 0 0 1-1.088-.79l.72-4.194L.818 6.375a.75.75 0 0 1 .416-1.28l4.21-.611L7.327.668A.75.75 0 0 1 8 .25Z")

(def ^:private fork-path
  "M5 3.25a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Zm0 2.122a2.25 2.25 0 1 0-1.5 0v.878A2.25 2.25 0 0 0 5.75 8.5h2.5v2.128a2.251 2.251 0 1 0 1.5 0V8.5h2.5a2.25 2.25 0 0 0 2.25-2.25v-.878a2.25 2.25 0 1 0-1.5 0v.878a.75.75 0 0 1-.75.75h-4.5a.75.75 0 0 1-.75-.75v-.878Zm9.75 8.503a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Zm-9 0a.75.75 0 1 1-1.5 0 .75.75 0 0 1 1.5 0Z")

(def ^:private copy-path
  "M0 6.75C0 5.784.784 5 1.75 5h1.5a.75.75 0 0 1 0 1.5h-1.5a.25.25 0 0 0-.25.25v7.5c0 .138.112.25.25.25h7.5a.25.25 0 0 0 .25-.25v-1.5a.75.75 0 0 1 1.5 0v1.5A1.75 1.75 0 0 1 9.25 16h-7.5A1.75 1.75 0 0 1 0 14.25ZM5 1.75C5 .784 5.784 0 6.75 0h7.5C15.216 0 16 .784 16 1.75v7.5A1.75 1.75 0 0 1 14.25 11h-7.5A1.75 1.75 0 0 1 5 9.25Zm1.75-.25a.25.25 0 0 0-.25.25v7.5c0 .138.112.25.25.25h7.5a.25.25 0 0 0 .25-.25v-7.5a.25.25 0 0 0-.25-.25Z")

(def ^:private open-path
  "M3.75 2h3.5a.75.75 0 0 1 0 1.5h-3.5a.25.25 0 0 0-.25.25v8.5c0 .138.112.25.25.25h8.5a.25.25 0 0 0 .25-.25v-3.5a.75.75 0 0 1 1.5 0v3.5A1.75 1.75 0 0 1 12.25 14h-8.5A1.75 1.75 0 0 1 2 12.25v-8.5C2 2.784 2.784 2 3.75 2Zm6.5-1.5h4.5a.25.25 0 0 1 .25.25v4.5a.75.75 0 0 1-1.5 0V2.56L8.78 7.28a.75.75 0 0 1-1.06-1.06l4.72-4.72h-2.19a.75.75 0 0 1 0-1.5Z")

(defn- repo-icon [d]
  [:svg.repo-icon {:viewBox "0 0 16 16" :aria-hidden "true" :focusable "false"}
   [:path {:d d :fill "currentColor"}]])
;; @secend->@secname   <icons>

;; @secstart->@secname <updatedago>
  ;; @funcinfo <relative updated time like updated 3d ago, nil on bad input>
(defn- updated-ago [iso]
  (try
    (when (seq iso)
      (let [mins (max 1 (quot (- (.now js/Date) (.parse js/Date iso)) 60000))]
        (cond (< mins 60) (i18n/t :repo/updated-mins {:n mins})
              (< mins 1440) (i18n/t :repo/updated-hours {:n (quot mins 60)})
              (< mins 43200) (i18n/t :repo/updated-days {:n (quot mins 1440)})
              :else (i18n/t :repo/updated-months {:n (quot mins 43200)}))))
    (catch js/Error _ nil)))
;; @secend->@secname   <updatedago>

;; @secstart->@secname <freshbadge>
  ;; @funcinfo <freshness badge from updated date, new under 7d and active under 30d>
(defn- fresh-badge [updated-at]
  (try
    (when (seq updated-at)
      (let [days (quot (- (.now js/Date) (.parse js/Date updated-at)) 86400000)]
        (cond (< days 7) [:span.repo-badge.repo-badge-new (i18n/t :repo/new)]
              (< days 30) [:span.repo-badge.repo-badge-active (i18n/t :repo/active)])))
    (catch js/Error _ nil)))
;; @secend->@secname   <freshbadge>

;; @secstart->@secname <copiedurl>
  ;; @funcinfo <last copied clone url, drives copied checkmark>
(defonce copied-url (r/atom nil))
;; @secend->@secname   <copiedurl>

;; @secstart->@secname <cardactions>
  ;; @funcinfo <open repo subpage in new tab without triggering card link>
(defn- open-sub [base sub]
  (fn [e]
    (.preventDefault e)
    (.stopPropagation e)
    (.open js/window (str base "/" sub) "_blank")))

  ;; @funcinfo <copy git clone url, flips copied checkmark for a moment>
(defn- copy-clone! [html-url]
  (-> (.. js/navigator -clipboard (writeText (str "git clone " html-url ".git")))
      (.then (fn []
               (reset! copied-url html-url)
               (js/setTimeout #(when (= @copied-url html-url)
                                 (reset! copied-url nil))
                              1500)))
      (.catch (fn [_] nil))))
;; @secend->@secname   <cardactions>

;; @secstart->@secname <repocard>
  ;; @funcinfo <repos card component with stars, forks, language and updated date>
(defn repo-card [{:keys [name description html_url stars_count forks_count
                         language lang-color languages lang-bar-fn
                         topics updated_at]}]
  ;; @info <clicking on a repository takes u to the next page>
  [:a {:href html_url :target "_blank" :rel "noopener noreferrer"
       :class "repo-card"}

   ;; @secstart->@secname <repomaster> :: @secinfo <gets name repos & stargazers count & forks count>
   [:div.repo-master
    [:div.repo-title
     [:h3 name]
     (fresh-badge updated_at)]
    [:div.repo-stats
     (when (some? stars_count)
       [:span.repo-stat.repo-stat-link {:title (i18n/t :repo/stargazers)
                                        :on-click (open-sub html_url "stars")}
        [repo-icon star-path]
        [:span stars_count]])
     (when (some? forks_count)
       [:span.repo-stat.repo-stat-link {:title (i18n/t :repo/forks)
                                        :on-click (open-sub html_url "forks")}
        [repo-icon fork-path]
        [:span forks_count]])
     [:span.repo-stat.repo-clone {:title (i18n/t :repo/copy-clone)
                                  :on-click (fn [e]
                                              (.preventDefault e)
                                              (.stopPropagation e)
                                              (copy-clone! html_url))}
      (if (= @copied-url html_url)
        [:span.repo-copied "✓"]
        [repo-icon copy-path])]]]
   ;; @secend->@secname  <repomaster>

   ;; @info <gets description repos>
   [:p.repo-description (or description (i18n/t :repo/no-description))]

   ;; @info <repo topics, first three>
   (when (seq topics)
     [:div.repo-topics
      (for [t (take 3 topics)]
        ^{:key t}
        [:span.repo-topic t])])

   (when lang-bar-fn
     [lang-bar-fn languages])

   ;; @secstart->@secname <repofooter> :: @secinfo <language, updated date and open link>
   [:div.repo-footer
    (when (seq language)
      [:span.repo-lang
       [:span.lang-dot {:style {:background-color (or lang-color "#888")}}]
       language])
    [:span.repo-foot-right
     (when-let [ago (updated-ago updated_at)]
       [:span.repo-updated ago])
     [:span.repo-open [repo-icon open-path]]]]
   ;; @secend->@secname  <repofooter>
   ])
;; @secend->@secname   <repocard>
