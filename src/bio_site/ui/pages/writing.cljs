;; @file    <pages/writing.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <writing page, personal forum with articles and ideas>
;; @version <2.3>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.pages.writing
  (:require [reagent.core :as r]
            [bio-site.i18n :as i18n]
            [bio-site.services.writing :as writing]
            [bio-site.data.articles :as articles]
            [bio-site.router :as router]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <articlelist>
  ;; @funcinfo <article list component, manifest is embedded at build time>
(defn article-list []
  (let [lang  (name @i18n/lang)
        items (filter #(= (:lang %) lang) articles/articles)]
    [:main.writing-container
     [:h1 (i18n/t :writing/title)]
     [:p.writing-intro (i18n/t :writing/intro)]
     [:div.writing-list
      (if (seq items)
       (for [{:keys [slug title category date summary]} items]
         ^{:key slug}
         [:a.writing-card {:href (str "/writing/" slug)
                           :on-click (fn [e]
                                       (.preventDefault e)
                                       (router/navigate! (str "/writing/" slug)))}
          [:div.writing-card-meta
           [:span.writing-category (i18n/t (keyword "category" category))]
           [:span.writing-date date]]
          [:h2 title]
          (when summary [:p.writing-summary summary])])
       [:div.writing-status
        [:p (i18n/t :writing/no-articles)]])]]))
;; @secend->@secname   <articlelist>

;; @secstart->@secname <articleview>
  ;; @funcinfo <single article view, body is embedded at build time so it renders instantly>
(defn- article-back []
  [:nav.writing-back
   [:a {:href "/writing"
        :on-click (fn [e]
                    (.preventDefault e)
                    (router/navigate! "/writing"))}
    (i18n/t :writing/back-all)]])

(defn article-view [{:keys [lang slug]}]
  (if-let [{:keys [category date body]}
           (first (filter #(and (= (:lang %) lang) (= (:slug %) slug)) articles/articles))]
    [:main.writing-container
     [article-back]
     [:article.writing-article
      [:div.writing-card-meta
       [:span.writing-category (i18n/t (keyword "category" category))]
       [:span.writing-date date]]
      [:div.article-body
       {:dangerouslySetInnerHTML (r/unsafe-html (writing/render-body body))}]]]
    [:main.writing-container
     [article-back]
     [:div.writing-status
      [:p (i18n/t :writing/not-found)]]]))
;; @secend->@secname   <articleview>

;; @secstart->@secname <writingpage>
  ;; @funcinfo <writing page router: list on /writing, article on /writing/:slug>
(defn page []
  (let [path @router/current-path
        lang (name @i18n/lang)]
    [:div
     (if-let [slug (second (re-find #"^/writing/(.+?)/?$" path))]
       [article-view {:slug slug :lang lang}]
       [article-list])]))
;; @secend->@secname   <writingpage>
