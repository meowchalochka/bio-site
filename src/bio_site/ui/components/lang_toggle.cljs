;; @file    <components/lang_toggle.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <language toggle button component>
;; @version <1.0>

;; @secstart->@secname <nsrq>
(ns bio-site.ui.components.lang-toggle
  (:require [bio-site.i18n :as i18n]))
;; @secend->@secname   <nsrq>

;; @funcinfo <single language button, active when its language is selected>
(defn- lang-btn [language label aria]
  [:button.lang-btn
   {:type "button"
    :class (when (= @i18n/lang language) "active")
    :aria-pressed (if (= @i18n/lang language) "true" "false")
    :aria-label (i18n/t aria)
    :on-click #(i18n/set-lang! language)}
   label])

;; @secstart->@secname <langtoggle>
  ;; @funcinfo <fi/en language toggle component>
(defn lang-toggle []
  [:div.lang-toggle
   [lang-btn :fi "fi" :lang/aria-fi]
   [lang-btn :en "en" :lang/aria-en]])
;; @secend->@secname   <langtoggle>
