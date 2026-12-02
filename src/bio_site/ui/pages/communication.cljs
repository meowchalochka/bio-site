;; @file    <pages/communication.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <communication guide page, not in header, linked from about>
;; @version <1.1>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.pages.communication
  (:require [bio-site.i18n :as i18n]
            [bio-site.router :as router]
            [bio-site.utils.reveal :refer [reveal-props]]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <chatbubble>
  ;; @funcinfo <renders a chat message bubble, kind is either bad or good>
(defn chat-bubble [kind text]
  [:div.bubble {:class (str "bubble-" (name kind))} text])
;; @secend->@secname   <chatbubble>

;; @secstart->@secname <commpage>
  ;; @funcinfo <communication guide page implementation>
(defn page []
  [:div

   ;; @secstart->@secname <maincontainer>
    ;; @info <main container which contains all the sections & content>
   [:main.comm-container

    ;; @secstart->@secname <back>
     ;; @info <back link to about page>
    [:nav.comm-back
     [:a {:href "/about"
          :on-click (fn [e]
                      (.preventDefault e)
                      (router/navigate! "/about"))}
      (i18n/t :communication/back-about)]]
    ;; @secend->@secname   <back>

    ;; @secstart->@secname <commhero>
      ;; @info <page heading and short intro>
    [:section.comm-hero (reveal-props 0)
     [:h1 (i18n/t :communication/title)]
     [:p (i18n/t :communication/intro)]]
    ;; @secend->@secname   <commhero>

    ;; @secstart->@secname <metaquestions>
      ;; @info <dont ask meta-questions, with bad examples as chat bubbles>
    [:section.comm-block (reveal-props 60)
     [:h2 (i18n/t :communication/meta-title)]

     [:p (i18n/t :communication/meta-intro)]

     ;; @secstart->@secname <badexamples> :: @secinfo <bad first messages>
     [:div.chat
      [chat-bubble :bad (i18n/t :communication/bubble-ask)]
      [chat-bubble :bad (i18n/t :communication/bubble-here)]
      [chat-bubble :bad (i18n/t :communication/bubble-minute)]
      [chat-bubble :bad (i18n/t :communication/bubble-topic)]]
     ;; @secend->@secname   <badexamples>

     [:p (i18n/t :communication/meta-outro)]]
    ;; @secend->@secname   <metaquestions>

    ;; @secstart->@secname <goodmessage>
      ;; @info <what a good first message looks like, with a good example bubble>
    [:section.comm-block (reveal-props 80)
     [:h2 (i18n/t :communication/good-title)]

     [:p (i18n/t :communication/good-intro)]

     [:div.chat
      [chat-bubble :good (i18n/t :communication/good-bubble)]]

     [:p (i18n/t :communication/languages)]]
    ;; @secend->@secname   <goodmessage>

    ;; @secstart->@secname <boundaries>
      ;; @info <what i dont tolerate in communication>
    [:section.comm-block (reveal-props 100)
     [:h2 (i18n/t :communication/boundaries-title)]

     [:p (i18n/t :communication/boundaries-p1)]

     [:p (i18n/t :communication/boundaries-p2)]]]])
   ;; @secend->@secname <maincontainer>
;; @secend->@secname   <commpage>
