# Safe Cracker Game: Logic & State Management

A logic-based Java console game where a player acts as an agent trying to crack a digital safe. This project demonstrates core Java principles, state management, and interaction with user input.

## About The Project
I created this project to practice Object-Oriented Programming (OOP) basics and modern Java features. The focus was on building a clean execution flow, managing game states (Win/Loss), and using structured data models to store mission results.

## Tech Stack
* Language: Java 21 (LTS)
* Data Modeling: Java Records (Immutable data structures)
* Logic: Control Flow (for-loops, if-else), java.util.Random
* Input/Output: java.util.Scanner for interactive CLI
* State Management: Enums for game status tracking

## Key Features
* Modern Java Syntax: Utilizes Records for clean, boilerplate-free data storage of game results.
* Algorithmic Logic: Implements "Higher/Lower" hint logic to guide the player toward the secret code.
* Encapsulation: Uses Enums to represent fixed game states, preventing invalid status assignments.
* Randomized Gameplay: Ensures a unique experience for every session using the Random class.

## Example Usage

```text
=== 🔐 Місія: Взлом Сейфу ===
Введіть своє ім'я, агенте: Діана
У тебе є 3 спроби, щоб вгадати код (1-10).

Спроба №1. Твій варіант: 5
❌ Невірно. Код більший за 5

Спроба №2. Твій варіант: 8
🎊 БУМ! Сейф відчинено! Код дійсно був: 8
