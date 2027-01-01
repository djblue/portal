(ns tasks.jar
  (:require [clojure.tools.build.api :as b]
            [tasks.info :refer [options]]))

(defn build []
  (let [{:keys [class-dir jar-file]} options]
    (b/copy-dir {:src-dirs   ["src/portal"]
                 :target-dir (str class-dir "/portal")})
    (b/copy-dir {:src-dirs   ["resources/portal"]
                 :target-dir (str class-dir "/portal")})
    (b/copy-dir {:src-dirs   [".portal/vendor"]
                 :target-dir (str class-dir "/portal/vendor")})
    (b/copy-dir {:src-dirs   [".portal/include"]
                 :target-dir (str class-dir "/portal/include")})
    (b/copy-file {:src    "src/jank-build.bb"
                  :target (str class-dir "/jank-build.bb")})
    (b/delete {:path (str class-dir "/portal/extensions/")})
    (b/jar {:class-dir class-dir :jar-file  jar-file})
    (shutdown-agents)))

(defn install []
  (b/install (assoc options :basis (b/create-basis options))))
