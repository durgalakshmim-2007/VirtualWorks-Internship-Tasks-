# Rock Paper Scissors Game

## Project Overview
Rock Paper Scissors is a console-based Java application that allows a player to compete against the computer in a classic game.

The computer randomly selects Rock, Paper, or Scissors, and the winner is determined based on the game rules. The first player to score 3 points wins the game.

## Features
- User-friendly console interface.
- Random computer selection.
- Player vs Computer gameplay.
- Automatic winner determination.
- Real-time scoreboard.
- First-to-3-points winning system.
- Invalid input validation.
- Final score and winner display.

## Technologies Used
- **Programming Language:** Java
- **IDE:** Visual Studio Code
- **JDK:** Java Development Kit

## Game Rules
| Player Choice | Beats |
|---|---|
| Rock | Scissors |
| Paper | Rock |
| Scissors | Paper |

- If both choices are the same, the round is a draw.
- The first player to reach 3 points wins.

## How to Execute

**Step 1: Compile the Program**

```bash
javac RockPaperScissors.java
```

**Step 2: Run the Program**

```bash
java RockPaperScissors
```

## Sample Output

```text
==================================
     ROCK PAPER SCISSORS GAME
==================================
First to 3 points wins!

---------- ROUND 1 ----------
1. Rock
2. Paper
3. Scissors

Enter your choice (1-3): 3

Your Choice: Scissors
Computer Choice: Paper
Result: You Win This Round!

------ SCOREBOARD ------
Player Score: 1
Computer Score: 0

---------- ROUND 2 ----------
Enter your choice (1-3): 2

Your Choice: Paper
Computer Choice: Rock
Result: You Win This Round!

------ SCOREBOARD ------
Player Score: 2
Computer Score: 0

---------- ROUND 3 ----------
Enter your choice (1-3): 1

Your Choice: Rock
Computer Choice: Scissors
Result: You Win This Round!

------ SCOREBOARD ------
Player Score: 3
Computer Score: 0

==================================
CONGRATULATIONS! YOU WON!
Final Player Score: 3
Final Computer Score: 0

Thank you for playing!
```

*Note: The computer's choices and scores may vary in each execution.*

## Concepts Implemented
- Java Classes and Methods
- Scanner Class
- Random Class
- Conditional Statements
- Loops
- Input Validation
- Score Management

## Learning Outcomes
Through this project, I gained practical experience in Java programming, logical decision-making, random number generation, and handling user input.

## Internship
**Virtual Works Internship Program**

**Project:** Rock Paper Scissors Game

