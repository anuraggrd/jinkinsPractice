# Jenkins Java Practice

A simple Java project created to learn Jenkins CI/CD integration with GitHub, Docker, and automated build execution.

## Project Structure

```text
jinkinsPractice/
│
├── Helloworld.java
└── README.md
```

## Technologies Used

- Java
- Git & GitHub
- Jenkins
- Docker
- Bash Shell Scripting

## Java Application

The project contains a simple Java program that prints a Hello World message.

```java
public class Helloworld {
    public static void main(String[] args) {
        System.out.println("Hello world jenkins");
    }
}
```

## Run Locally

### 1. Compile the Java program

```bash
javac Helloworld.java
```

### 2. Execute the program

```bash
java Helloworld
```

Expected output:

```text
Hello world jenkins
```

## Jenkins CI/CD Integration

Jenkins runs inside a Docker container and fetches the source code from this GitHub repository.

### CI Workflow

1. Developer modifies Java source code.
2. Changes are committed and pushed to GitHub.
3. Jenkins detects repository changes using Poll SCM.
4. Jenkins fetches the latest source code.
5. Jenkins compiles the Java application.
6. Jenkins executes the application.
7. Build status is reported in Jenkins Console Output.

### Jenkins Build Commands

```bash
javac Helloworld.java
java Helloworld
```

## Docker Setup

Jenkins is hosted inside a Docker container and accessed through:

```text
http://localhost:8071
```

## Learning Objectives

- Understand Jenkins installation using Docker.
- Create and configure Jenkins Freestyle jobs.
- Integrate Jenkins with GitHub.
- Understand Git commits, branches, and remote repositories.
- Automate Java compilation and execution.
- Configure automatic builds when GitHub source code changes.
- Learn CI/CD fundamentals.

## Author

Anurag Kumar Gupta

---

**Note:** This is a learning project for practising Java, Git, Jenkins, Docker, and CI/CD concepts.