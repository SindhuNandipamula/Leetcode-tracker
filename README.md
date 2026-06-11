# LeetCode Tracker

A Java-based application to track solved LeetCode problems using JSON storage. The project helps organize problems by title, difficulty, and topics while providing statistics on solving progress.

## Features

* Add new LeetCode problems
* Prevent duplicate problem entries
* View all stored problems
* Update topics for existing problems
* Display difficulty-wise statistics
* Store data persistently using JSON
* Built with Maven and Jackson

## Tech Stack

* Java
* Maven
* Jackson Databind
* JSON

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── org
│   │       └── sindhu
│   │           ├── Main.java
│   │           ├── Problem.java
│   │           └── ProblemManager.java
│   └── resources
│       └── problems.json
```

## Problem Format

Problems are stored in JSON format:

```json
{
  "title": "Two Sum",
  "difficulty": "Easy",
  "topic": "Array,HashTable"
}
```

## Available Operations

### Add Problem

Add a new LeetCode problem with:

* Title
* Difficulty
* Topic(s)

### View Problems

Display all tracked problems stored in the JSON file.

### Update Topic

Update the topic information of an existing problem.

### Statistics

Shows:

* Number of Easy problems solved
* Number of Medium problems solved
* Number of Hard problems solved
* Total problems solved

## Running the Project

### Clone the Repository

```bash
git clone https://github.com/SindhuNandipamula/Leetcode-tracker.git
cd Leetcode-tracker
```

### Build

```bash
mvn clean compile
```

### Run

```bash
mvn exec:java
```

or run the `Main` class directly from IntelliJ IDEA.

## Future Enhancements

* Search problems by title
* Filter problems by difficulty
* Filter problems by topic
* Export statistics
* Progress tracking dashboard
* Topic-wise analytics

## Sample Menu

```text
1. Add Problem
2. View Problems
3. View Statistics
4. Update Topic
5. Exit
```

## Author

**Sindhu Nandipamula**

B.Tech Information Technology
Prasad V Potluri Siddhartha Institute of Technology
