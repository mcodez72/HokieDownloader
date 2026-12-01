# HokieDownloader Reflection

## 1. What changed from the spec, and why?

For the most part, our project stayed true to our specs. We changed things whenever a test or a bad input showed a gap. `U``r``l``P``a``r``s``er` now trims spaces and accepts only http and https, because our first version let `hello` and padded URLs through. We simulate the one-minute timer with a manual `tick(int)` so nothing freezes and tests never wait. For priority downloads we built a separate `addPriorityDownload(url)` instead of the planned `addDownload(``i``n``t`` ``l``e``v``e``l`` ,  ``S``t`` ring  ``u``r``l``)`, so the old method and its tests stayed the same, and priority became menu option 4 while Exit stayed 3. Testing also led us to trim stored URLs for the duplicate check and reject negative ticks, and we dropped the GUI and real networking to spend our time on priority ordering.

## 2. What does “separation of concerns” mean to us after this project?

Separation of concerns means each class answers one question and nothing else. `UrlParser` decides what a valid file name is, `DownloadManager` decides ordering and timing, `ConsoleView` only prints and reads, and `DownloadController` connects them by checking input, calling the model, and showing errors. The model knows nothing about the view and the view never makes decisions, although the view still uses `DownloadItem` and the error wording lives in the model.

## 3. Where did keeping the model and view apart pay off?

Keeping them apart let us test the whole download lifecycle in `DownloadManagerTest` in milliseconds, because `tick()` replaces waiting a real minute and no view is involved. We built the model and view in parallel in D3, and in D4 we rewrote the manager’s insides without changing `showQueue`, so the view needed just one new menu line. Bad input also takes one path, from model exception to controller to view, so bad URLs and duplicates show an error instead of crashing, and a fake view let us test the controller without a keyboard.

## 4. What did adding the D4 feature reveal about our design, and what would we draw differently?

Adding priority showed that position in the queue was hiding state: the front item was both first in line and the file downloading now, which broke once there were two lines. We had to make `current` an explicit field, check duplicates in three places, and we found the untrimmed URL bug along the way. The blocking countdown in the controller also means nothing can be added while files download. If we started over, we would keep the current download explicit with one method choosing who goes next, store priority on `DownloadItem` so the view can label it, and keep the clock out of the controller.

## 5. Where did MVC feel like overhead, and how did we handle it?

MVC felt like overhead in the two near-identical controller handlers for normal and priority downloads, and in a view that is mostly thin wrappers around `System.out` and `Scanner`. We kept the view simple, put the shared logic in one private model method, and left the two small handlers separate because merging them would need a flag.&#32;

## 6. How did our approach to GenAI shift across all three projects?

For Project 1 and 2, we used GenAI to help us plan out certain pieces of code we had trouble approaching, using it to debug, or making small tweaks in our code in order for a cleaner execution. In Project 3, D3 used GenAI on small pieces we could check ourselves, such as the `UrlParser` index math, the `ConsoleView` stub, and the model tests, while the controller was written without it. In D4 we used it for more, including the priority implementation, new tests, and a README draft, but only after our D3 plan spelled out the feature, the classes to touch, and the ordering rule, which gave us something to check its output against. GenAI works best for us when the design is already laid out and the output can be tested.
