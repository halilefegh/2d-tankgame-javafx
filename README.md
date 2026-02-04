Tank oyunu için GitHub'a ekleyeceğin README dosyası, projenin sadece bir "ödev" değil, bir yazılım ürünü gibi görünmesini sağlamalı. Senin kod yapına (JavaFX kullanımı, OOP prensipleri, AI mantığı) göre en ideal README içeriğini aşağıda hazırladım.

Bunu doğrudan README.md dosyasına yapıştırabilirsin:

Markdown
# 2D Tank Battle Game (JavaFX)

A classic 2D tank combat game developed as a part of the Object-Oriented Programming curriculum. This project demonstrates the implementation of core OOP principles, real-time animation, and autonomous enemy AI within a Java environment.

## 🚀 Key Features

- **Object-Oriented Design:** Built using an abstract `Tank` class with specialized `PlayerTank` and `EnemyTank` subclasses.
- **Autonomous Enemy AI:** Enemies move and behave using `AnimationTimer` with randomized decision-making logic.
- **Real-time Collision System:** Custom collision detection between tanks, bullets, and map boundaries (walls).
- **Dynamic Map Design:** Modular `Wall` class that handles environment layout and rendering.
- **Game Mechanics:** Health system, score tracking, and smooth animation transitions (60 FPS).

## 🛠 Tech Stack

- **Language:** Java
- **Framework:** JavaFX (for GUI and Animations)
- **Concepts:** Polymorphism, Inheritance, Encapsulation, and Event-Driven Programming.

## 🎮 How to Play

1. **Movement:** Use Arrow Keys to navigate your tank.
2. **Shoot:** Press the **F** key to fire at enemies.
3. **Restart:** Press **R** after a Game Over to try again.
4. **Pause:** Use the **P** key to pause/resume the game.

## 📁 Project Structure

- `Main.java`: The entry point of the application, managing the game loop and scene transitions.
- `Tank.java`: Abstract base class defining common tank behaviors.
- `PlayerTank.java`: Specialized class for user-controlled actions.
- `EnemyTank.java`: AI-controlled tank logic.
- `Bullet.java`: Handles projectile physics and impact effects.
- `Wall.java`: Manages the static environment and map structure.

## 📺 Demo
[Link to Demo Video](https://www.youtube.com/watch?v=1GD9Uk0_Pv4)

---
Developed by **Halil Efe Güzelimdağ**