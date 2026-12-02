;; @file    <pages/contacts.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <contacts page>
;; @version <1.8>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.pages.contacts
  (:require [bio-site.i18n :as i18n]
            [bio-site.router :as router]
            [bio-site.utils.reveal :refer [reveal-props]]
            [bio-site.utils.tilt :as tilt]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <contactspage>
 ;; @funcinfo <contacts page implementation, basic contacts => github, email, discord>
(defn page []
  [:div

   ;; @secstart->@secname <contactscontainer>
    ;; @info <main container which contains all the sections & content>
   [:main.contacts-container

    ;; @secstart->@secname <contacts>
     ;; @info <contactinformation>
    [:section.contacts (reveal-props 0)
     [:h1 (i18n/t :contacts/title)]
     [:p (i18n/t :contacts/intro)]]
    ;; @secend->@secname   <contacts>

    ;; @secstart->@secname <howtowriteme>
      ;; @info <how to write me: no meta-questions, straight to the point>
    [:section.contacts-guide (reveal-props 80)
     [:h2 (i18n/t :contacts/guide-title)]

     [:p (i18n/t :contacts/guide-p1)]

     [:p (i18n/t :contacts/guide-p2)]

     [:p (i18n/t :contacts/guide-p3)]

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
      [:span.comm-card-arrow "→"]]]
    ;; @secend->@secname   <commcard>
    ;; @secend->@secname   <howtowriteme>

    ;; @secstart->@secname <contactlist>
     ;; @info <contact links as cards>
    [:section.contact-list (reveal-props 120)
     [:a.contact-item {:href "https://codeberg.org/meowchalochkaa"
                       :target "_blank" :rel "noopener noreferrer"}
      [:span.contact-icon "gh"]
      [:span.contact-info
       [:span.contact-name "codeberg"]
       [:span.contact-handle "@meowchalochka"]]
      [:span.contact-arrow "→"]]
     [:a.contact-item {:href "mailto:wakaranakattari"}
      [:span.contact-icon "em"]
      [:span.contact-info
       [:span.contact-name "email"]
       [:span.contact-handle "wakaranakattari"]]
      [:span.contact-arrow "→"]]
     [:a.contact-item {:href "https://discord.com/users/1466086440499941689"
                       :target "_blank" :rel "noopener noreferrer"}
      [:span.contact-icon "ds"]
      [:span.contact-info
       [:span.contact-name "discord"]
       [:span.contact-handle "@meowchalochka"]]
      [:span.contact-arrow "→"]]]]])
   ;; @secend->@secname    <contactlist>
  ;; @secend->@secname    <contactscontainer>
;; @secend->@secname   <contactspage>
