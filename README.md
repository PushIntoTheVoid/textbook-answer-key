# SIS-211 — Textbook Answer Key (Java 21 LTS)

Official solutions repository for **Técnicas de Programación II (SIS-211)**, organized by topic and activity. Each activity lives in its own standalone folder so it can be compiled and executed independently without build tools.

## Requirements

- **Java JDK 21 (LTS)** (`java --version` and `javac --version`)
- **Git** and **GitHub CLI (`gh`)** (for Topic 1)

## How to Compile and Run an Activity

From inside any activity directory (for example, `topic-02-java-fundamentals-and-standard-classes/activity-01-feature-record/`):

```bash
javac -d bin -sourcepath src src/*.java
java -cp bin Main
```

For activities organized in packages (for example, `src/edu/uatf/sis211/...` or `src/tcp/...`):

```bash
javac -d bin -sourcepath src $(find src -name "*.java")
java -cp bin <package.MainClass>
```

---

## Directory Structure

### Topic 1 — Git, GitHub and Java Setup
`topic-01-git-github-and-java-setup/`
- `activity-01-environment-and-config/`
- `activity-02-local-repo-and-gitignore/src/`
- `activity-03-github-connection/`
- `activity-04-branches-and-pull-request/`
- `activity-05-recovery-and-conflicts/`
- `activity-06-pair-collaboration/`

### Topic 2 — Java Fundamentals and Standard Classes
`topic-02-java-fundamentals-and-standard-classes/`
- `activity-01-feature-record/src/`
- `activity-02-academic-risk-classifier/src/`
- `activity-03-basic-sentiment-detector/src/`
- `activity-04-normalization-and-profile-similarity/src/`
- `activity-05-accuracy-and-confusion-matrix/src/`
- `activity-06-mini-ai-console-menu/src/`

### Topic 3 — Object-Oriented Programming (OOP) in Java
`topic-03-oop-in-java/`
- `activity-01-data-sample-and-static-counter/src/`
- `activity-02-aggregation-and-composition/src/`
- `activity-03-inheritance-and-overloading-sensors/src/`
- `activity-04-abstract-classes-and-polymorphism/src/`
- `activity-05-solid-refactoring/src/`
- `activity-06-mini-agent-simulator/src/`
- `activity-07-basic-artificial-neural-network/src/`

### Topic 4 — Collections and File Persistence
`topic-04-collections-and-file-persistence/`
- `activity-01-metrics-tracker-arraylist/src/`
- `activity-02-context-memory-linkedlist/src/`
- `activity-03-bag-of-words-hashmap/src/`
- `activity-04-ai-model-registry-and-exceptions/src/`
- `activity-05-binary-persistence-and-transient/src/`
- `activity-06-inverted-index-search-engine/src/`
- `activity-07-mini-text-tokenizer/src/`

### Topic 5 — Interfaces, Functional Programming and Streams
`topic-05-interfaces-functional-and-streams/`
- `activity-01-functional-interfaces-and-lambdas/src/`
- `activity-02-functional-text-preprocessor/src/`
- `activity-03-dataset-queries-with-streams/src/`
- `activity-04-collectors-flatmap-and-lazy-eval/src/`
- `activity-05-stream-search-engine/src/`
- `activity-06-mini-embeddings-search/src/`

### Topic 6 — Java Swing GUI
`topic-06-java-swing-gui/`
- `activity-01-first-edt-safe-window/src/`
- `activity-02-modular-custom-components/src/`
- `activity-03-adaptive-layout-managers/src/`
- `activity-04-login-form-with-validations/src/`
- `activity-05-ai-analyzer-gui/src/`
- `activity-06-mini-ai-chat-swingworker/src/`

### Topic 7 — TCP Sockets and Concurrency (Java 21 Virtual Threads)
`topic-07-tcp-sockets-and-concurrency/`
- `activity-01-tcp-echo-server/src/`
- `activity-02-object-network-protocol/src/`
- `activity-03-virtual-threads-server/src/`
- `activity-04-remote-ai-inference-server/src/`
- `activity-05-thread-safe-multiroom-chat/src/`
- `activity-06-advanced-chat-and-swing-client/src/`
