# 🔤 Word Guessing Game

This project is a simple **Java** console application that implements a word guessing game.  
It was developed in **IntelliJ IDEA** as part of my learning journey, replicating one of the projects from the **Intermediate Java: 5 Projects** course on *LinkedIn Learning*, created by **Shaun Wassell**.

---

## 📌 Description

The application randomly selects a word from a predefined list and allows the user to guess it one letter at a time.  
The player has a limited number of attempts to guess the word correctly.

At the end of each round, the user can decide whether to play again or quit.  
The program keeps track of:
- ✅ Games won
- ❌ Games lost (Game Over)

Example of game flow:

```
Guessed Letters: ____ 
You have 4 attempts left.
Guess a letter: a

[Great] That was correct!

Guessed Letters: a__a
You have 3 attempts left.
Guess a letter: v

[Congrats!] You have guessed the word! You win!
```

---

## 🚀 How to Run

### 1. Clone the repository
```bash
git clone https://github.com/yourusername/word-guessing-game.git
cd word-guessing-game
```

### 2. Open in IntelliJ IDEA
- Import the project as a **Java** project.
- Make sure you have a **JDK 17** (or higher) configured.

### 3. Run
Execute the main class:

```java
dev.jmvillanueva.wordgame.App
```

---

## 🛠️ Technologies Used
- **Java 17**
- **IntelliJ IDEA**
- **Scanner** for user input
- **Random** for word selection

---

## 📚 Learning Outcomes

This project helped me practice:
- Working with **arrays and strings**.
- Implementing **game loops** with replay functionality.
- Tracking results across multiple sessions.
- Handling **user input** and validating it.
- Designing with **multiple classes** (`App` and `WordGuessingName`).

---

## 📖 Reference
Original course: [Intermediate Java: 5 Projects - LinkedIn Learning](https://www.linkedin.com/learning-login/share?account=89145882&forceAccount=false&redirect=https%3A%2F%2Fwww.linkedin.com%2Flearning%2Fintermediate-java-5-projects%3Ftrk%3Dshare_ent_url%26shareId%3DErJEi1FUQeeYOZrixjqv1Q%253D%253D)  
Instructor: **Shaun Wassell**

---

## 👤 Author
Project replicated and adapted for learning purposes by **Jhonny Villanueva Montoya**.
