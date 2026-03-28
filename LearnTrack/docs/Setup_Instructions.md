# Setup Instructions - LearnTrack Project

## JDK Installation & Configuration

### JDK Version Used

- **JDK 17 (Long Term Support)**
- Download from: https://www.oracle.com/java/technologies/downloads/

### Environment Setup Steps

1. **Install JDK 17**
   - Download the installer from Oracle's official website
   - Run the installer and follow the default installation path (e.g., `C:\Program Files\Java\jdk-17.x.x`)

2. **Set JAVA_HOME Environment Variable**
   - Right-click on "This PC" or "My Computer" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", click "New"
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17.x.x` (adjust version number accordingly)
   - Click OK

3. **Add Java to PATH**
   - In Environment Variables, find the `Path` variable under "System variables"
   - Click "Edit"
   - Click "New" and add: `%JAVA_HOME%\bin`
   - Click OK

### Verify Installation

Open Command Prompt (cmd) and run:

```bash
java -version
javac -version
```

**Expected Output:**

```
java version "17.0.x"
Java(TM) SE Runtime Environment (build 17.0.x+xx)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.x+xx, mixed mode, sharing)

javac 17.0.x
```

## Compiling & Running LearnTrack

### From Command Line

1. Navigate to the project root directory:

```bash
cd C:\Users\Ayush\JAVA\Project\LearnTrack
```

2. Compile all Java files:

```bash
javac -d bin src\com\airtribe\learntrack\entity\*.java src\com\airtribe\learntrack\exception\*.java src\com\airtribe\learntrack\util\*.java src\com\airtribe\learntrack\service\*.java src\com\airtribe\learntrack\ui\*.java
```

3. Run the application:

```bash
java -cp bin com.airtribe.learntrack.ui.Main
```

### Using IDE (VS Code, IntelliJ IDEA, or Eclipse)

- Open the `LearnTrack` folder in your IDE
- Configure the IDE to recognize the `src` folder as the source directory
- Build/Compile the project using the IDE's build tool
- Run the `Main.java` class

## Project Structure

```
LearnTrack/
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   ├── Design_Notes.md
│   └── class-diagram.png
├── src/
│   └── com/
│       └── airtribe/
│           └── learntrack/
│               ├── entity/
│               │   ├── Person.java
│               │   ├── Student.java
│               │   ├── Course.java
│               │   └── Enrollment.java
│               ├── exception/
│               │   ├── EntityNotFoundException.java
│               │   └── InvalidInputException.java
│               ├── service/
│               │   ├── StudentService.java
│               │   ├── CourseService.java
│               │   └── EnrollmentService.java
│               ├── ui/
│               │   └── Main.java
│               └── util/
│                   ├── IdGenerator.java
│                   └── InputValidator.java
└── README.md
```