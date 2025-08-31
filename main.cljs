(ns main
  (:require
    [reagent.core :as r]
    [reagent.dom :as rdom]))

(defonce !counter (r/atom 0))
(defonce !state (r/atom :running))

(defn increment! []
  (swap! !counter inc)
  ; (js/setTimeout increment! 100)
  (js/window.requestAnimationFrame increment!))

(defn block! []
  (reset! !state :blocked)
  (js/setTimeout
   (fn []
    (doseq [i (range 10000000)]
      (str i))
    (reset! !state :running)
    (js/setTimeout block! 3000))
   1))

(defn app []
  [:main
   [:h1 "Inner counter"]
   [:pre "State: " (pr-str @!state)]
   [:pre "Count: " (pr-str @!counter)]])

(rdom/render [app] (.getElementById js/document "app"))

(increment!)
(block!)
