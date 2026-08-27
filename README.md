# Email Application

A simple Java command-line application that simulates creating email accounts for new employees.

The application generates an employee email address based on their first name, last name, and department, creates a random password, and provides basic account-management options.

## Features

- Generates an email address using the format:
  `firstname.lastname@department.company.com`
- Supports the following departments:
  - Sales
  - Development
  - Accounting
- Generates a random password
- Allows the user to change their password
- Sets the mailbox capacity
- Allows an alternate email address to be defined
- Displays the employee's name, email address, and mailbox capacity

## Concepts Demonstrated

This project was built to practice core Java and object-oriented programming concepts, including:

- Classes and objects
- Encapsulation
- Constructors
- Methods
- Getters and setters
- Strings and string manipulation
- Conditional statements
- Loops
- `Scanner` for command-line input
- Random value generation

## Tech Stack

- **Language:** Java
- **Interface:** Command Line Interface (CLI)
- **IDE:** Eclipse

## Getting Started

### Prerequisites

- Java JDK installed
- Eclipse IDE (recommended) or any Java-compatible IDE

### Run with Eclipse

1. Clone this repository.
2. Open Eclipse.
3. Import the project as an **Existing Projects into Workspace** project, or import the source code into a Java project.
4. Locate the main Java class inside `src`.
5. Run the class containing the `main()` method.
6. Follow the prompts in the console.

### Run from the Terminal

If you want to compile and run the project without Eclipse, compile the Java source files and run the class containing `main()`.

Example:

```bash
javac -d bin src/*.java
java -cp bin MainClass
```

Replace `MainClass` with the actual class containing your `main()` method.

## Project Structure

```text
email-application-java/
├── src/          # Java source code
├── .gitignore    # Files ignored by Git
└── README.md     # Project documentation
```

The Eclipse-generated `bin/` directory and Eclipse metadata are intentionally excluded from version control through `.gitignore`.

## Purpose

This is a beginner Java/OOP project created to practice building a small real-world style application using the command line.

## Future Improvements

Possible improvements include:

- Add input validation
- Store employee accounts in a file or database
- Add login/authentication functionality
- Improve password generation and security
- Add a menu-driven interface
- Support more departments
- Add unit tests
- Separate the application into multiple classes

## License

This project is intended for learning and educational purposes.
