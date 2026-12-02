;; @file    <components/header.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <header component>
;; @version <2.1>

;; @secstart->@secname <nsrc>
(ns bio-site.ui.components.header
  (:require [bio-site.ui.components.theme-toggle :refer [theme-toggle]]
            [bio-site.ui.components.lang-toggle :refer [lang-toggle]]
            [bio-site.ui.components.palette :as palette]
            [bio-site.i18n :as i18n]
            [bio-site.router :as router]))
;; @secend->@secname   <nsrc>

;; @funcinfo <nav link with spa navigation and active highlight>
(defn- nav-link [href label]
  [:a.nav-item
   {:href href
    :class (when (= @router/current-path href) "active")
    :aria-current (when (= @router/current-path href) "page")
    :on-click (fn [e]
                (.preventDefault e)
                (router/navigate! href))}
   label])

;; @secstart->@secname <headerrouting>
  ;; @funcinfo <header routing to highlight the active page>
(defn header []
  [:header.header

   ;; @secstart->@secname <navigation> :: @secinfo <navigation section & basic routing header>
   [:nav.header-nav

    ;; @info <routing in "/" home page, if active => highlight>
    [nav-link "/" (i18n/t :nav/home)]

    ;; @info <routing in "/about" about page, if active => highlight>
    [nav-link "/about" (i18n/t :nav/about)]

    ;; @info <routing in "/projects" projects page, if active => highlight>
    [nav-link "/projects" (i18n/t :nav/projects)]

    ;; @info <routing in "/writing" writing page, if active => highlight>
    [nav-link "/writing" (i18n/t :nav/writing)]

    ;; @info <routing in "/contacts" contacts page, if active => highlight>
    [nav-link "/contacts" (i18n/t :nav/contacts)]]
   ;; @secend->@secname    <navigation>

   ;; @secstart->@secname <actions> :: @secinfo <palette, language and theme buttons>
   [:div.header-actions
    ;; @info <language toggle button>
    [lang-toggle]

    ;; @info <command palette button>
    [:button.palette-btn {:type "button"
                          :aria-label (i18n/t :header/palette-label)
                          :on-click palette/open!}
     "⌘k"]

    ;; @info <theme toggle button>
    [theme-toggle]]
   ;; @secend->@secname   <actions>
   ])
;; @secend->@secname   <headerrouting>
