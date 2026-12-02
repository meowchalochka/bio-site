;; @file    <pages/home.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <home page>
;; @version <1.8>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.pages.home
  (:require [reagent.core :as r]
            [bio-site.i18n :as i18n]
            [bio-site.router :as router]
            [bio-site.services.codeberg :as codeberg]
            [bio-site.ui.components.typing :refer [typing-roles]]
            [bio-site.utils.reveal :refer [reveal-props]]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <navbutton>
  ;; @funcinfo <spa nav button with label and arrow>
(defn- nav-button [href label]
  [:a.button-link {:href href
                   :on-click (fn [e]
                               (.preventDefault e)
                               (router/navigate! href))}
   [:span.button-label label]
   [:span.button-arrow "→"]])
;; @secend->@secname   <navbutton>

;; @secstart->@secname <herostats>
  ;; @funcinfo <live codeberg stats strip, renders nothing until loaded>
(defn- hero-stats [stats]
  (when @stats
    [:div.hero-stats (reveal-props 250)
     [:span.hero-stat "★ " (:stars @stats)]
     [:span.hero-stat-dot "·"]
     [:span.hero-stat (i18n/t :home/repos-count {:n (:repos @stats)})]]))
;; @secend->@secname   <herostats>

;; @secstart->@secname <homepage>
;; @funcinfo <home page implementation, displays hero section and navigation buttons>
(defn page []
  (let [stats (r/atom nil)]
    ;; @info <fetch stats once for the hero strip>
    (codeberg/fetch-stats! #(reset! stats %))
    (fn []
      [:div

       ;; @secstart->@secname <homecontainer>
       ;; @info <main container with hero and CTA buttons>
       [:main.home-container

        ;; @secstart->@secname <herosection>
        ;; @info <hero section with greeting, typing roles and live stats>
        [:section.hero (reveal-props 0)
         [:h1 (i18n/t :home/greeting-prefix) [:span.hero-name "nika aka meowchalochka"] "!"]
         [:h2 [typing-roles (i18n/t :home/roles)]]
         [:p.hero-intro (i18n/t :home/intro)]
         [hero-stats stats]]
        ;; @secend->@secname <herosection>

        ;; @secstart->@secname <buttongroup>
        ;; @info <button group for navigation to projects and contacts>
        [:div.button-group (reveal-props 150)
         [nav-button "/projects" (i18n/t :home/view-projects)]
         [nav-button "/contacts" (i18n/t :home/contact-me)]]]])))
;; @secend->@secname   <homecontainer>
;; @secend->@secname   <homepage>
