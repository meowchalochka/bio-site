;; @file    <i18n.cljs>
;; @author  <wakaranakattari@gmail.com>
;; @info    <ui translations, finnish main language with english fallback>
;; @version <1.0>

;; @secstart->@secname <nsrq>
(ns bio-site.i18n
  (:require [clojure.string :as str]
            [reagent.core :as r]))
;; @secend->@secname   <nsrq>

;; @secstart->@secname <fitranslations>
(def ^:private fi
  {:meta/title "nika · ohjelmistokehittäjä"
   :meta/description "nika aka meowchalochka - ohjelmistokehittäjä, joka rakastaa eksoottisia ja outoja ohjelmointikieliä. projektit, kirjoitukset ja yhteystiedot."
   :meta/og-title "nika · ohjelmistokehittäjä"
   :meta/og-description "nika aka meowchalochka - ohjelmistokehittäjä, joka rakastaa eksoottisia ja outoja ohjelmointikieliä. projektit, kirjoitukset ja yhteystiedot."

   :nav/home "koti"
   :nav/about "tietoja"
   :nav/projects "projektit"
   :nav/writing "kirjoitukset"
   :nav/contacts "yhteystiedot"
   :header/palette-label "avaa pikasiirtymä"
   :lang/aria-fi "vaihda kieleksi suomi"
   :lang/aria-en "vaihda kieleksi englanti"
   :theme/aria-light "vaihda vaaleaan teemaan"
   :theme/aria-dark "vaihda tummaan teemaan"

   :home/greeting-prefix "hei, olen "
   :home/intro "henkilökohtainen nurkkaus internetissä - ajatuksia, koodia ja kokeiluja"
   :home/roles ["backend-kehittäjä" "rust & c#" "haskell · t&k"]
   :home/repos-count "{n} repositoriota Codebergissä"
   :home/view-projects "katso projektit"
   :home/contact-me "ota yhteyttä"

   :about/title "minusta"
   :about/tagline "nika · she/her · t-girl · backend-kehittäjä · 18 vuotta · infj-a"
   :about/p1 "rakennan backend-järjestelmiä rustilla ja c#:lla. tutkin t&k:ta, funktionaalista ohjelmointia ja ohjelmointikielten suunnittelua haskellilla."
   :about/philosophy-title "filosofiani"
   :about/philosophy-p1 "ohjelmointi ei ole minulle koskaan ollut vakioratkaisuja tai saman mukavan työkalun kanssa jumittamista. se on luovuuden kankaani. valtavirran ulkopuolelle astuminen ja teknologian outojen nurkkien tutkiminen muovaa ajatteluasi - se tekee sinusta monipuolisen, innovatiivisen ja avoimen."
   :about/philosophy-p2 "infj:nä haluan luonnostani jakaa tämän tunteen muiden kanssa. rakastan ihmisten maailmankuvan laajentamista ja sen näyttämistä, että koodin maailma on paljon laajempi ja kauniimpi kuin he luulevat. jos kieltä pidetään kuolleena tai liian niche-kielenä, se yleensä tarkoittaa vain sitä, että ihmiset eivät ole vielä todella ymmärtäneet sen sielua."
   :about/behind-title "koodin takana"
   :about/books-p "kirjat - olen intohimoinen lukija, en yksinkertaisesti voi kuvitella elämääni ilman niitä. ne ovat tapani ymmärtää ihmisluontoa ja löytää uusia näkökulmia."
   :about/authors-title "lempikirjailijat"
   :about/music-p "musiikki - minulle hyvin henkilökohtainen asia. se on turvapaikka, paikka johon palaan aina, kun tarvitsen keinoa elää tunteitani läpi ja löytää rauhaa."
   :about/creation-p "luominen - ohjelmointi on minun ihmelääkkeeni. se voi kuulostaa typerältä, mutta sen kautta näytän maailmalle, kuka olen. se on todiste siitä, että teknologia ei ole vain kylmää logiikkaa - oikeissa käsissä se on puhdasta taidetta."
   :about/uses-title "mitä käytän"
   :about/main-langs-title "pääkielet"
   :about/focus-title "painopisteet"
   :about/focus-backend "backend-kehitys"
   :about/focus-systems "järjestelmäohjelmointi"
   :about/focus-functional "funktionaalinen ohjelmointi"
   :about/focus-rd "t&k"
   :about/tools-title "työvälineet"
   :about/environment-title "ympäristö"
   :about/data-title "data"
   :about/what-title "mitä teen"
   :about/backend-p "backend-järjestelmät ja arkkitehtuuri - api:t, palvelut ja kehittäjätyökalut, jotka pysyvät yksinkertaisina, nopeina ja helppoina ylläpitää."
   :about/haskell-p "t&k, funktionaalinen ohjelmointi ja ohjelmointikielten suunnittelu - siellä tutkin ideoita, jotka myöhemmin parantavat backend-työtäni."
   :about/now-title "nyt"
   :about/now-p1 "backend-arkkitehtuuri, järjestelmäohjelmointi, ohjelmointikielet, kehittäjätyökalut ja ohjelmistotekniikan syvempi tutkiminen."
   :about/now-p2 "suurin osa koodistani on Codebergissä - katso projektit-sivulta, mitä rakennan."

   :comm/title "miten kommunikoin"
   :comm/sub "ei meta-kysymyksiä, ei trollausta - lue lyhyt ohje"

   :projects/title "projektit"
   :projects/intro "jotain mitä olen rakentanut ja pidän Codebergissä"
   :projects/stats "{repos} repositoriota · {stars} tähteä"
   :projects/showing " · näytetään {n}"
   :projects/all "kaikki"
   :projects/search-placeholder "hae repositorioita, aiheita..."
   :projects/failed "repositorioiden lataus epäonnistui"
   :projects/retry "yritä uudelleen"
   :projects/nothing-matches "ei osumia, kokeile toista hakua"
   :projects/no-repos "ei vielä repositorioita"
   :projects/clear-filters "tyhjennä suodattimet"

   :writing/title "kirjoitukset"
   :writing/intro "henkilökohtainen foorumini: ideoita, artikkeleita ja ajatuksia kategorioittain."
   :writing/no-articles "ei vielä artikkeleita"
   :writing/back-all "← kaikki artikkelit"
   :writing/loading "ladataan artikkelia..."
   :writing/failed "artikkelin lataus epäonnistui"
   :writing/not-found "artikkelia ei löytynyt"
   :category/ideas "ideat"

   :contacts/title "yhteystiedot"
   :contacts/intro "voit ottaa minuun yhteyttä milloin tahansa sopivana hetkenä, yksityisviestini ovat aina avoinna sinulle"
   :contacts/guide-title "miten kirjoittaa minulle"
   :contacts/guide-p1 "älä kysy meta-kysymyksiä - ei \"hei\", \"oletko paikalla?\", \"onko sinulla hetki?\" tai \"saanko kysyä yhden kysymyksen?\". kysy kysymyksesi heti."
   :contacts/guide-p2 "hyvässä ensiviestissä on kolme asiaa: konteksti, mitä olet jo kokeillut ja varsinainen kysymys. chat on asynkroninen - jos olen offline, vastaan kun palaan sen sijaan, että tuijottaisin \"hei\"-viestiäsi ja miettisin, mitä tapahtui."
   :contacts/guide-p3 "kielet - ru/en. koodi, kielet ja työkalut ovat tervetulleita. vastaan yleensä päivän tai kahden kuluessa."

   :communication/back-about "← tietoja"
   :communication/title "miten kommunikoida"
   :communication/intro "olen rentoutuneen ja mukavan kommunikoinnin puolella, joka tuntuu kaikille asianmukaiselta. tämä sivu on lyhyt ohje siihen, miten minulle kannattaa kirjoittaa, jotta emme tuhlaa toistemme aikaa."
   :communication/meta-title "älä kysy meta-kysymyksiä"
   :communication/meta-intro "meta-kysymys on kysymys, joka vihjaa muita kysymyksiä sen sijaan, että kysyisi suoraan:"
   :communication/bubble-ask "saanko kysyä yhden kysymyksen?"
   :communication/bubble-here "hei. oletko paikalla?"
   :communication/bubble-minute "onko sinulla hetki??"
   :communication/bubble-topic "minulla on kysymys aiheesta %topic%..."
   :communication/meta-outro "ihmiset kirjoittavat paljon hitaammin kuin puhuvat. heti kysyminen avaa asynkronisen kommunikoinnin - jos olen offline, vastaan kun palaan sen sijaan, että tuijottaisin \"hei\"-viestiäsi ja miettisin, mitä tapahtui."
   :communication/good-title "hyvä ensiviesti"
   :communication/good-intro "kolme asiaa: konteksti, mitä olet jo kokeillut ja varsinainen kysymys. esimerkiksi:"
   :communication/good-bubble "hei! yritän tehdä x:ää y:llä, kokeilin jo a:ta ja b:tä, sain virheen c - onko ideoita?"
   :communication/languages "kielet - ru/en. koodi, kielet ja työkalut ovat aina tervetulleita. vastaan yleensä päivän tai kahden kuluessa."
   :communication/boundaries-title "rajat"
   :communication/boundaries-p1 "mitä en siedä: trollausta, loukkauksia, kiusaamista ja viestejä, joissa on trollaava sävy - passiivis-aggressiiviset piikit mukaan lukien."
   :communication/boundaries-p2 "olen täällä hyvän fiiliksen ja kaikille mukavan asianmukaisen kommunikoinnin takia. jos ylität rajan, lopetan vain vastaamisen. ei draamaa, ei toisten mahdollisuuksien luentoa."

   :not-found/message "sivua ei löytynyt"
   :not-found/home "takaisin kotiin"

   :palette/home "koti"
   :palette/about "tietoja"
   :palette/projects "projektit"
   :palette/writing "kirjoitukset"
   :palette/communication "kommunikointi"
   :palette/contacts "yhteystiedot"
   :palette/hint-page "sivu"
   :palette/hint-article "artikkeli"
   :palette/placeholder "kirjoita sivu tai artikkeli..."
   :palette/empty "ei tuloksia"

   :repo/updated-mins "päivitetty {n} min sitten"
   :repo/updated-hours "päivitetty {n} h sitten"
   :repo/updated-days "päivitetty {n} pv sitten"
   :repo/updated-months "päivitetty {n} kk sitten"
   :repo/new "uusi"
   :repo/active "aktiivinen"
   :repo/no-description "ei kuvausta"
   :repo/stargazers "tähdet"
   :repo/forks "haarukat"
   :repo/copy-clone "kopioi kloonaus-URL"
   :repo/no-license "ei lisenssiä"})
;; @secend->@secname   <fitranslations>

;; @secstart->@secname <entranslations>
(def ^:private en
  {:meta/title "nika · software engineer"
   :meta/description "personal site of nika aka meowchalochka - software engineer who loves exotic and strange programming languages. projects, writing and contacts."
   :meta/og-title "nika · software engineer"
   :meta/og-description "personal site of nika aka meowchalochka - software engineer who loves exotic and strange programming languages. projects, writing and contacts."

   :nav/home "home"
   :nav/about "about"
   :nav/projects "projects"
   :nav/writing "writing"
   :nav/contacts "contacts"
   :header/palette-label "open quick navigation"
   :lang/aria-fi "switch language to Finnish"
   :lang/aria-en "switch language to English"
   :theme/aria-light "switch to light theme"
   :theme/aria-dark "switch to dark theme"

   :home/greeting-prefix "hi, im "
   :home/intro "a personal corner of the internet - thoughts, code and experiments"
   :home/roles ["backend engineer" "rust & c#" "haskell · r&d"]
   :home/repos-count "{n} repos on codeberg"
   :home/view-projects "view projects"
   :home/contact-me "contact me"

   :about/title "about me"
   :about/tagline "nika · she/her · t-girl · backend engineer · 18 years · infj-a"
   :about/p1 "building backend systems with rust and c#. exploring r&d, functional programming, and programming language design with haskell."
   :about/philosophy-title "my philosophy"
   :about/philosophy-p1 "programming was never about standard solutions for me, or sitting with the same comfortable tool forever. its a canvas for creativity. stepping outside the mainstream and exploring the strange corners of tech shapes how you think - it makes you versatile, innovative and open-minded"
   :about/philosophy-p2 "as an infj, i naturally want to share this feeling with others. i love expanding peoples horizons and showing them that the world of code is much wider and more beautiful than they think. if a language is considered dead or too niche, it usually just means people havent truly understood its soul yet"
   :about/behind-title "behind the code"
   :about/books-p "books - im an avid reader, i simply cannot imagine my life without them. they are my way of understanding human nature and finding new perspectives"
   :about/authors-title "favorite authors"
   :about/music-p "music - something deeply personal to me. its a sanctuary, a place i always return to when i need to live through my emotions and find peace"
   :about/creation-p "creation - programming is my panacea. it might sound silly, but its how i show the world who i am. its proof that tech isnt just cold logic - in the right hands, its a pure form of art"
   :about/uses-title "what i use"
   :about/main-langs-title "main languages"
   :about/focus-title "focus areas"
   :about/focus-backend "backend engineering"
   :about/focus-systems "systems programming"
   :about/focus-functional "functional programming"
   :about/focus-rd "r&d"
   :about/tools-title "uses"
   :about/environment-title "environment"
   :about/data-title "data"
   :about/what-title "what i do"
   :about/backend-p "backend systems and architecture - apis, services, and developer tooling that stay simple, fast, and easy to maintain."
   :about/haskell-p "r&d, functional programming, and programming language design - where i explore ideas that later make my backend work better."
   :about/now-title "now"
   :about/now-p1 "backend architecture, systems programming, programming languages, developer tooling, and deeper exploration of software engineering."
   :about/now-p2 "most of my code lives on codeberg - see the projects page for what im building."

   :comm/title "how i communicate"
   :comm/sub "no meta-questions, no trolling - read the short guide"

   :projects/title "projects"
   :projects/intro "some things i built and keep on codeberg"
   :projects/stats "{repos} repos · {stars} stars"
   :projects/showing " · showing {n}"
   :projects/all "all"
   :projects/search-placeholder "search repos, topics..."
   :projects/failed "failed to load repositories"
   :projects/retry "try again"
   :projects/nothing-matches "nothing matches, try another search"
   :projects/no-repos "no repositories yet"
   :projects/clear-filters "clear filters"

   :writing/title "writing"
   :writing/intro "my personal forum: ideas, articles and thoughts, sorted by category."
   :writing/no-articles "no articles yet"
   :writing/back-all "← all articles"
   :writing/loading "loading article..."
   :writing/failed "failed to load article"
   :writing/not-found "article not found"
   :category/ideas "ideas"

   :contacts/title "contacts"
   :contacts/intro "you can contact me at any convenient time, my private messages are always open for you"
   :contacts/guide-title "how to write me"
   :contacts/guide-p1 "dont ask meta-questions - no \"hi\", \"are you here?\", \"do you have a minute?\" or \"can i ask a question?\". just ask your question right away."
   :contacts/guide-p2 "a good first message has three things: context, what you already tried, and the actual question. chat is async - if im offline, ill answer when im back instead of staring at your \"hi\" and wondering what happened."
   :contacts/guide-p3 "languages - ru/en. code, languages, and tooling are welcome. i usually reply within a day or two."

   :communication/back-about "← about"
   :communication/title "how to communicate"
   :communication/intro "im all for chill, comfortable communication that feels adequate for everyone. this page is a short guide on how to write me so we dont waste each others time."
   :communication/meta-title "dont ask meta-questions"
   :communication/meta-intro "a meta-question is a question that implies other questions instead of just asking:"
   :communication/bubble-ask "may i ask a question?"
   :communication/bubble-here "hi. are you here?"
   :communication/bubble-minute "do you have a minute??"
   :communication/bubble-topic "i have a question about %topic%..."
   :communication/meta-outro "people type much slower than they speak. asking right away opens up async communication - if im offline, ill answer when im back instead of staring at your \"hi\" and wondering what happened."
   :communication/good-title "a good first message"
   :communication/good-intro "three things: context, what you already tried, and the actual question. for example:"
   :communication/good-bubble "hi! im trying to do x with y, already tried a and b, got error c - any ideas?"
   :communication/languages "languages - ru/en. code, languages, and tooling are always welcome. i usually reply within a day or two."
   :communication/boundaries-title "boundaries"
   :communication/boundaries-p1 "what i dont tolerate: trolling, insults, bullying, and messages with a trolling subtext - passive-aggressive jabs included."
   :communication/boundaries-p2 "im here for vibe, adequate communication thats comfortable for everyone. cross the line and i just stop replying. no drama, no second chances lecture."

   :not-found/message "page not found"
   :not-found/home "go home"

   :palette/home "home"
   :palette/about "about"
   :palette/projects "projects"
   :palette/writing "writing"
   :palette/communication "communication"
   :palette/contacts "contacts"
   :palette/hint-page "page"
   :palette/hint-article "article"
   :palette/placeholder "type a page or article..."
   :palette/empty "nothing found"

   :repo/updated-mins "updated {n}m ago"
   :repo/updated-hours "updated {n}h ago"
   :repo/updated-days "updated {n}d ago"
   :repo/updated-months "updated {n}mo ago"
   :repo/new "new"
   :repo/active "active"
   :repo/no-description "no description"
   :repo/stargazers "stargazers"
   :repo/forks "forks"
   :repo/copy-clone "copy clone url"
   :repo/no-license "no license"})
;; @secend->@secname   <entranslations>

;; @secstart->@secname <dictionary>
(def ^:private dict
  {:fi fi
   :en en})
;; @secend->@secname   <dictionary>

;; @secstart->@secname <language>
  ;; @funcinfo <current ui language, persisted in localStorage with finnish default>
(defonce lang
  (let [saved (try (.getItem js/localStorage "lang") (catch js/Error _ nil))]
    (r/atom (if (#{"fi" "en"} saved) (keyword saved) :fi))))
;; @secend->@secname   <language>

;; @secstart->@secname <translate>
  ;; @funcinfo <translate key for current language, replace {name} params>
(defn t
  ([k] (t k nil))
  ([k params]
   (let [text (or (get-in dict [@lang k])
                  (get-in dict [:en k])
                  (name k))]
     (if (and params (string? text))
       (reduce-kv (fn [acc pk pv]
                    (str/replace acc (str "{" (name pk) "}") (str pv)))
                  text
                  params)
       text))))
;; @secend->@secname   <translate>

;; @secstart->@secname <meta>
  ;; @funcinfo <write current language strings into document title and meta tags>
(defn- set-meta! [selector content]
  (when-let [node (.querySelector js/document selector)]
    (.setAttribute node "content" content)))

(defn- apply-meta! []
  (let [doc js/document]
    (set! (.-lang (.-documentElement doc)) (name @lang))
    (set! (.-title doc) (t :meta/title))
    (set-meta! "meta[name='description']" (t :meta/description))
    (set-meta! "meta[property='og:title']" (t :meta/og-title))
    (set-meta! "meta[property='og:description']" (t :meta/og-description))
    (set-meta! "meta[property='og:locale']" (if (= @lang :fi) "fi_FI" "en_US"))))
;; @secend->@secname   <meta>

;; @secstart->@secname <setlanguage>
  ;; @funcinfo <switch language, persist choice and refresh document metadata>
(defn set-lang! [language]
  (reset! lang language)
  (try (.setItem js/localStorage "lang" (name language)) (catch js/Error _ nil))
  (apply-meta!))
;; @secend->@secname   <setlanguage>

;; @funcinfo <apply saved language on startup>
(defn init []
  (apply-meta!))
