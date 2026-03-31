# Java Alarm Clock

A simple command-line alarm clock application built in Java. It allows the user to set a specific target time, displays a live ticking clock in the terminal, and plays an epic anime soundtrack ("My Hero Academia - You Say Run") when the alarm goes off!

## Features
* **Custom Alarm Time:** Set the alarm time using standard 24-hour `HH:mm:ss` format.
* **Live Timer:** The terminal constantly updates with the current system time until the target time is reached.
* **Audio Playback:** Automatically plays a `.wav` file using Java's `javax.sound.sampled` library when the alarm triggers.
* **Multithreading:** The alarm countdown and audio playback are handled on a separate thread using the `Runnable` interface, preventing the main thread from blocking.

## Prerequisites
* **Java Development Kit (JDK):** Make sure Java is installed and added to your system's PATH. 
* **Audio File:** The project requires the `.wav` audio file included in the repository.

## Installation & Setup

1. **Clone or Download** the repository to your local machine.
2. **Important - Update Audio File Path:** Currently, the path to the alarm sound is hardcoded in `AlarmClock.java`. Before running the program on a new machine, open `AlarmClock.java` and update this line to match the location of the `.wav` file on your computer:
   ```java
   String filepath="c:\\Users\\sasmi\\Desktop\\alarm clock\\My Hero Academia Best Part of You Say Run.wav";