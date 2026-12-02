;; @file    <components/theme_toggle.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <theme toggle button component>
;; @version <1.5>

;; @secstart->@secname <nsrc>
(ns bio-site.ui.components.theme-toggle
  (:require [bio-site.i18n :as i18n]
            [bio-site.utils.theme :as theme]))
;; @secend->@secname   <nsrc>

;; @funcinfo <theme toggle button component>
(defn theme-toggle []
  [:button.theme-btn
   {:type "button"
    :aria-label (i18n/t (if (= @theme/theme-state :dark)
                          :theme/aria-light
                          :theme/aria-dark))
    :on-click theme/toggle!}
   "d/l"])
