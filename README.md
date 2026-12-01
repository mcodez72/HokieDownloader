# HokieDownloader
A VT / Hokie themed download manager simulator that showcases the implementation of the Queue data structure.

# Hokie Downloader - Deliverable 5

## How to Run
*   **To run the Program:** Run the `main` method located in `DownloadController.java`. This will launch the interactive console application where you can test normal downloads, urgent priority downloads, and view the live queue.
*   **To run the Tests:** Run `LinkedQueueTest`, `DownloadItemTest`, `DownloadManagerTest`, and `UrlParserTest` as JUnit tests. They execute the model classes directly without any UI dependencies, covering all core methods, interleaved enqueues/dequeues, and bad-input cases.

## Using the program

| Option | What it does |
|---|---|
| 1. Download a file | Paste a URL, and the file joins the back of the normal line |
| 2. Display download queue | Shows the queue one time without starting it |
| 3. Download a file (URGENT) | Paste a URL, and the file goes right after the current file, ahead of the normal line |
| 4. Start downloads | Shows each file counting down until all files are downloaded. Press Enter to pause, then Enter to resume or `s` to stop and go back to the menu, and your files keep their time left |
| 5. Exit | Closes the program |

## Attribution

| Class / Test File | Team Member | Contribution (How) |
| :--- | :--- | :--- |
| `UrlParser.java` | Mikey | Wrote logic, validated URI substring index math, also added checks for URL with no website GenAI-assisted. |
| `ConsoleView.java` | Mikey, Shafiur | Wrote class, stubbed UI, implemented single-line `\r` refresh logic, added an option for urgent and separated star and view GenAI-assisted. |
| `UrlParserTest.java` | Mikey | Wrote JUnit tests for UrlParser covering normal URLs, empty, null, too-long input, missing file names, directory traversal, and invalid URLs. |
| `LinkedQueue.java` | Allycia | Wrote our own linked queue with head and tail pointers. |
| `DownloadManager.java` | Allycia, Shafiur | Implemented the two-queue Priority structure, tick logic, and queue merging. Added changes for pause and go back to menu |
| `DownloadItem.java` | Allycia | Wrote the class for one download with its URL, file name, 60-second timer, and status.|
| Model JUnit Tests | Shafiur | Completed the test classes for the project, including interleaved enqueues/dequeues and priority tests. GenAI-Assisted. |
| `DownloadController.java`| Shafiur | Wrote the menu loop, input checks, `handleAddPriorityDownload`, and handlers connecting the view to the model. |
| `Main.java` | Shafiur | Wrote main, which creates the model, view, and controller and starts the program (integrated directly into DownloadController). |

**GenAI Note:** 
Mikey used GenAI as a sounding board to debug the `String.substring` index math when extracting filenames from the `URI.getPath()` method, to verify the `ConsoleView` met the "thin view" decoupling requirements of the spec and write template readme
Shafiur used GenAI to write the D4 tests for the urgent line, fix `getCompleted()` so the project would compile, and clean up the final code.
