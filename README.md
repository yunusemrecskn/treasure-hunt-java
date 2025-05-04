<div align="center">

# 🗺️ Treasure Hunt — Data Structures Game

**Two-level Java Swing treasure-hunt game built on a custom linked list map and a binary-search-tree scoreboard.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Java Swing](https://img.shields.io/badge/Java%20Swing-5382A1?style=for-the-badge) ![Data Structures](https://img.shields.io/badge/Data%20Structures-8250df?style=for-the-badge) ![2025](https://img.shields.io/badge/2025-2ea44f?style=for-the-badge)

</div>

---

## 📖 Overview

A treasure-hunt game whose game logic is built on hand-written data structures: the map is a **linked list of spots**, and the high-score table is a **binary search tree** persisted to a text file.

## ✨ Features

- Two levels with their own GUI and linked-list game logic
- Username entry and a sorted scoreboard (BST in-order traversal)
- Scores saved to and loaded from `score.txt`

## 🚀 Getting Started

```bash
cd TreasureHunt
javac -d ../out *.java
java -cp ../out MainGUI
```

## 📁 Project Structure

```text
treasure-hunt-java/
├── TreasureHunt/
│   ├── BSTNode.java
│   ├── BSTree.java
│   ├── FileHandler.java
│   ├── LevelOneGUI.java
│   ├── LevelOneLinkedListGame.java
│   ├── LevelOneLinkedListGameDialog.java
│   ├── LevelTwoGUI.java
│   ├── LevelTwoLinkedListGame.java
│   ├── LevelTwoLinkedListGameDialog.java
│   ├── LinkedListMap.java
│   ├── MainGUI.java
│   ├── score.txt
│   ├── ScoreboardGUI.java
│   ├── Spot.java
│   └── … (1 more)
└── score.txt
```

## 🎓 Context

Term project — Data Structures, Fatih Sultan Mehmet Vakıf University, May 2025.

---

<div align="center">

Made by **[Yunus Emre Coşkun](https://github.com/yunusemrecskn)** · Computer Engineering @ Fatih Sultan Mehmet Vakıf University

</div>
