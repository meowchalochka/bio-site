;; @file    <pages/not_found.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <404 page>
;; @version <1.0>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.pages.not-found
  (:require [bio-site.i18n :as i18n]
            [bio-site.router :as router]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <notfoundpage>
  ;; @funcinfo <404 page, shown for unknown routes>
(defn page []
  [:div

   [:main.not-found-container
    [:h1 "404"]
    [:p (i18n/t :not-found/message)]
    [:a.button-home
     {:href "/"
      :on-click (fn [e]
                  (.preventDefault e)
                  (router/navigate! "/"))}
     (i18n/t :not-found/home)]]])
;; @secend->@secname   <notfoundpage>
