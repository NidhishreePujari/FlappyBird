# 🐦 Flappy Bird - Java Swing Game

A simple implementation of the popular Flappy Bird game using Java Swing.

## Description
This is a Flappy Bird clone built with Java Swing. The player controls a bird that must fly through pipes without colliding. The game features gravity physics, collision detection, and scoring.

## Features
- Bird physics with gravity and jumping 🚀
- Randomly generated pipes 🚧
- Score tracking 📊
- Collision detection ⚠️
- Game over screen with restart option

## How to Play
1. Run the game using Java
2. Press the SPACE key to make the bird jump 🕹️
3. Navigate through the gaps between pipes
4. Each pipe passed increases your score 📈
5. If you hit a pipe or the ground/ceiling, the game ends
6. Press SPACE after game over to restart

## Requirements
- Java Runtime Environment (JRE) 8 or higher

## Files
- `FlappyBird.java` - Main game class
- `GamePanel.java` - Game logic and rendering
- `Bird.png` - Bird sprite image

## Controls
- **SPACE** - Jump / Restart after game over

## Game Mechanics
- The bird is constantly affected by gravity
- Pressing SPACE makes the bird jump upward
- Pipes move from right to left at a constant speed
- Passing through a pipe gap increases the score by 1
- Collision with pipes or boundaries ends the game