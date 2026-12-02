;; @file    <pages/about.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <about me page>
;; @version <2.2>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.pages.about
  (:require [bio-site.i18n :as i18n]
            [bio-site.router :as router]
            [bio-site.utils.reveal :refer [reveal-props]]
            [bio-site.utils.tilt :as tilt]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <techchips>
  ;; @funcinfo <renders a group of technology tags as chips>
(defn tech-chips [items]
  [:div.tech-chips
   (for [item items]
     ^{:key item}
     [:span.tech-chip item])])
;; @secend->@secname   <techchips>

;; @secstart->@secname <aboutpage>
  ;; @funcinfo <about page implementation, this contains all the basic information about me>
(defn page []
  [:div

   ;; @secstart->@secname <maincontainer>
    ;; @info <main container which contains all the sections & content>
   [:main.about-container

    ;; @secstart->@secname <aboutme>
      ;; @info <main information for me>
    [:section.about-hero (reveal-props 0)
     [:h1 (i18n/t :about/title)]

     [:p.about-tagline (i18n/t :about/tagline)]

     [:p (i18n/t :about/p1)]]
    ;; @secend->@secname   <aboutme>

    ;; @secstart->@secname <myphilosophy>
      ;; @info <my personal philosophy>
    [:section.about-block (reveal-props 60)
     [:h2 (i18n/t :about/philosophy-title)]

     [:p (i18n/t :about/philosophy-p1)]

     [:p (i18n/t :about/philosophy-p2)]]
    ;; @secend->@secname   <myphilosophy>

    ;; @secstart->@secname <behindthecode>
      ;; @info <my most basics interests>
    [:section.about-block (reveal-props 60)
     [:h2 (i18n/t :about/behind-title)]

     [:p (i18n/t :about/books-p)]

     [:h3 (i18n/t :about/authors-title)]
     [tech-chips ["kafka" "camus" "sartre" "dostoevsky" "strugatsky" "dan brown" "chuck palahniuk"]]

     [:p (i18n/t :about/music-p)]

     [:p (i18n/t :about/creation-p)]]
    ;; @secend->@secname   <behindthecode>

    ;; @secstart->@secname <mystack>
      ;; @info <my main stack: haskell, rust, go>
    [:section.about-block (reveal-props 60)
     [:h2 (i18n/t :about/uses-title)]

     [:h3 (i18n/t :about/main-langs-title)]
     [tech-chips ["haskell" "rust" "c#"]]

     [:h3 (i18n/t :about/focus-title)]
     [tech-chips [(i18n/t :about/focus-backend)
                  (i18n/t :about/focus-systems)
                  (i18n/t :about/focus-functional)
                  (i18n/t :about/focus-rd)]]]
    ;; @secend->@secname   <mystack>

    ;; @secstart->@secname <uses>
      ;; @info <my environment: editor, os, and infra>
    [:section.about-block (reveal-props 60)
     [:h2 (i18n/t :about/tools-title)]

     [:h3 (i18n/t :about/environment-title)]
     [tech-chips ["zed" "neovim" "arch linux" "docker" "nginx"]]

     [:h3 (i18n/t :about/data-title)]
     [tech-chips ["postgres" "mongodb" "redis"]]]
    ;; @secend->@secname   <uses>

    ;; @secstart->@secname <whatido>
      ;; @info <what i actually do with my stack>
    [:section.about-block (reveal-props 60)
     [:h2 (i18n/t :about/what-title)]

     [:h3 "rust & c#"]
     [:p (i18n/t :about/backend-p)]

     [:h3 "haskell"]
     [:p (i18n/t :about/haskell-p)]]
    ;; @secend->@secname   <whatido>

    ;; @secstart->@secname <now>
      ;; @info <what i am focused on right now>
    [:section.about-block (reveal-props 60)
     [:h2 (i18n/t :about/now-title)]

     [:p (i18n/t :about/now-p1)]

     [:p (i18n/t :about/now-p2)]

     ;; @secstart->@secname <commcard> :: @secinfo <card linking to the full communication guide>
     [:a (merge {:href "/communication"
                 :class "comm-card"
                 :on-click (fn [e]
                             (.preventDefault e)
                             (router/navigate! "/communication"))}
                (tilt/tilt-props))
      [:span.comm-card-text
       [:span.comm-card-title (i18n/t :comm/title)]
       [:span.comm-card-sub (i18n/t :comm/sub)]]
      [:span.comm-card-arrow "→"]]]]])
     ;; @secend->@secname   <commcard>
    ;; @secend->@secname   <now>
   ;; @secend->@secname <maincontainer>
;; @secend->@secname   <aboutpage>
