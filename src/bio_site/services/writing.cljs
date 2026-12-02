;; @file    <services/writing.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <writing service: markdown renderer for embedded article bodies>
;; @version <1.3>

;; @secstart->@secname <ns>
(ns bio-site.services.writing
  (:require ["markdown-it" :as md-it]))
;; @secend->@secname   <ns>

;; @secstart->@secname <mdrenderer>
  ;; @info <markdown renderer instance, html is escaped by default>
(defonce ^:private md (md-it #js {:html false :linkify true}))
;; @secend->@secname   <mdrenderer>

;; @secstart->@secname <renderbody>
  ;; @funcinfo <render markdown body to html, articles are embedded at build time>
(defn render-body
  [body]
  (.render md (or body "")))
;; @secend->@secname   <renderbody>
