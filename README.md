# Blackjack - Java Console Project

A simple, object-oriented Blackjack game implemented in Java.  
This project runs entirely in the console and is designed as a learning exercise focusing on Java fundamentals, OOP design, and incremental feature development.

---

## Project Purpose

This repository is a hands-on exploration of:

- Object-oriented program structure (classes + interactions)  
- Game state management  
- Conditional branching and loops  
- Encapsulation of player, dealer, and deck behavior  
- Method design and responsibility boundaries  
- User input handling in a console environment  

It serves as a practical foundation for building more advanced games or automation-style logic.

---

## Project Structure

```Layout
src/
 └─ main/
     └─ java/
         └─ <package>/
             ├─ Main.java               (entry point)
             ├─ Deck.java
             ├─ Card.java
             ├─ Hand.java
             ├─ Player.java
             ├─ Dealer.java
             ├─ Chips.java
             └─ (supporting classes as added)
README.md
.gitignore

**Class Responsibilities (High-level)
Class	Responsibility
Main	Runs the game loop; orchestrates player and dealer turns
Deck	Creates, stores, shuffles, and deals cards
Card	Represents a single playing card (value + suit)
Hand	Stores the cards a player/dealer holds and calculates scores
Player	Handles player actions (hit, stand) & bet interactions
Dealer	Controls dealer behavior (hit until rules satisfied)
Chips	Tracks betting amounts and bankroll
🃏 Gameplay Features
✔ Current Functionality (Option A)

Single-player blackjack vs. the dealer
Standard 52-card deck
Deck shuffles at start
Player places a bet
Two cards dealt to both player and dealer
Dealer shows only one card
Player chooses Hit or Stand
Automatic dealer logic:
Hits on 16 or below
(Soft 17 rules may be added later)
Win/loss/bust logic
Bankroll adjusts based on results

User Flow
Game announces shuffled deck
Player enters a bet
Cards dealt
Player sees full hand & score
Dealer shows only first card
Player chooses Hit or Stand
Dealer reveals cards and completes turn
Game prints outcome
Optionally loops for another round (if implemented)

Game Round Flow
    A[Start Round] --> B[Shuffle Deck (if needed)]
    B --> C[Player Places Bet]
    C --> D[Deal 2 Cards to Player]
    D --> E[Deal 2 Cards to Dealer]
    E --> F[Show Player Hand]
    F --> G[Show Dealer Up-Card]
    G --> H{Player Hit or Stand?}
    H -->|Hit| I[Player Receives Card]
    I --> J{Player Busts?}
    J -->|Yes| K[Dealer Wins] --> Z[End Round]
    J -->|No| H
    H -->|Stand| L[Reveal Dealer Hand]
    L --> M{Dealer Score <= 16?}
    M -->|Yes| N[Dealer Hits]
    N --> O{Dealer Busts?}
    O -->|Yes| P[Player Wins] --> Z
    O -->|No| M
    M -->|No| Q[Compare Player vs Dealer Scores]
    Q --> R[Determine Winner]
    R --> Z[End Round]******
