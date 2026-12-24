# Android Learning Assessment System

### Android Quiz Application with Machine Learning-Based Performance Prediction

An Android-based educational assessment application developed using **Java, XML, SQLite, and Simple Linear Regression**.

The application enables students to assess their knowledge of Android Development through timed multiple-choice quizzes, monitor their performance, and receive predictions of future assessment scores.

It also provides an administrator dashboard for monitoring registered users and quiz performance.

---

## 📌 Project Overview

The Android Learning Assessment System is an educational mobile application designed to improve the assessment and monitoring of students' knowledge.

Unlike traditional quiz applications that primarily display assessment scores, this system incorporates historical performance tracking and machine-learning-based score prediction.

The application uses **Simple Linear Regression** to analyse previous quiz attempts and estimate a student's potential score in a subsequent assessment.

The project demonstrates the integration of:

- Android Application Development
- Object-Oriented Programming
- SQLite Database Management
- User Authentication
- Automated Assessment
- Machine Learning
- Predictive Analytics
- UI/UX Design

---

## 🚀 Key Features

### 1. User Registration and Authentication

- New user registration
- Username availability checking
- Login authentication
- Session tracking
- User logout functionality

User information is stored locally using SQLite.

### 2. Timed Multiple-Choice Quiz

- Android Development questions
- Four answer options per question
- One question displayed at a time
- 60-second countdown timer
- Automatic submission when time expires
- Automated score calculation

### 3. Results and Performance Analysis

After completing a quiz, users can view:

- Percentage score
- Visual score progress bar
- Current performance level
- Learning feedback
- Predicted next quiz score
- Predicted future performance level

Performance categories include:

| Score | Performance Level |
|---|---|
| 0–49% | Beginner |
| 50–69% | Intermediate |
| 70–84% | Advanced |
| 85–100% | Expert |

### 4. Machine Learning-Based Score Prediction

The application integrates **Simple Linear Regression** to predict future learner performance.

The model uses historical quiz scores stored in SQLite.

**Independent Variable (X):**
Quiz attempt number.

**Dependent Variable (Y):**
Percentage score obtained.

The regression equation is:

ŷ = a + bX

Where:

- ŷ = Predicted score
- a = Intercept
- b = Slope
- X = Quiz attempt number

The model calculates the slope and intercept using historical assessment data and estimates the score for the next attempt.

Predictions are limited to the range of 0–100%.

**Note:** Predictions are estimates based on historical performance and do not guarantee future results. At least two attempts are required to calculate a regression trend.

### 5. Administrator Dashboard

The application includes a separate administrator interface.

Administrators can:

- Log in using administrator credentials
- View the total number of registered users
- View the highest recorded quiz score
- View the average quiz score
- Access individual quiz summaries
- Monitor overall learner performance

### 6. Improved User Interface

The application includes redesigned screens with:

- Consistent colour themes
- Improved navigation
- Styled buttons
- Structured layouts
- Readable input fields
- Score visualisation
- Scrollable results tables

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Android Studio | Application development |
| Java | Application logic |
| XML | User interface design |
| SQLite | Local database management |
| Android SDK | Android APIs and development tools |
| Gradle | Build automation |
| Simple Linear Regression | Performance prediction |
| Git | Version control |
| GitHub | Source code management |

---

## 🏗️ System Architecture

The application follows a logical three-layer structure.

### Presentation Layer

Contains the user interface components developed using XML.

Includes:

- Login Screen
- Registration Screen
- Menu Screen
- Quiz Screen
- Results Screen
- Administrator Dashboard

### Application Logic Layer

Implemented using Java.

Responsible for:

- User authentication
- Quiz navigation
- Answer evaluation
- Timer management
- Score calculation
- Performance classification
- Linear regression prediction

### Data Layer

Implemented using SQLite.

Responsible for storing and retrieving:

- Registered users
- Administrator credentials
- Latest quiz results
- Historical quiz summaries

---

## 🗄️ Database Structure

The application uses a local SQLite database named:

`registration.db`

The database contains four tables.

### Users Table

| Column | Description |
|---|---|
| id | Unique user identifier |
| username | Registered username |
| password | User password |
| is_logged_in | Login status |

### Admins Table

| Column | Description |
|---|---|
| id | Administrator identifier |
| username | Administrator username |
| password | Administrator password |

### Results Table

| Column | Description |
|---|---|
| id | Result identifier |
| username | Student username |
| score | Latest quiz score |

### Quiz Summary Table

| Column | Description |
|---|---|
| id | Quiz attempt identifier |
| username | Student username |
| total_questions | Number of questions |
| correct_answers | Correct responses |
| score_percent | Percentage score |

The `quiz_summary` table provides the historical data required for machine-learning predictions.

---

## 🔄 Application Workflow

1. A new user registers an account.
2. The user logs in using valid credentials.
3. The application displays the main menu.
4. The user selects **Attempt Quiz**.
5. The quiz presents multiple-choice questions.
6. The countdown timer monitors the assessment duration.
7. The application evaluates submitted answers.
8. The score is calculated automatically.
9. Quiz results are saved in SQLite.
10. Historical scores are analysed using Linear Regression.
11. The predicted next score is displayed.
12. The administrator can monitor assessment statistics through the dashboard.

---

## 📱 Application Screens

The application contains the following screens:

1. User Login
2. User Registration
3. Administrator Login
4. Main Menu
5. Quiz Assessment
6. Results and Performance Prediction
7. Administrator Dashboard

Screenshots can be added to this section to demonstrate the application's interface.

---

## 💻 Installation and Setup

### Prerequisites

- Android Studio
- Android SDK
- Java-compatible Android development environment
- Android Emulator or physical Android device
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/FRANKYctm/QuizApp.git
```

### Step 2: Open the Project

1. Launch Android Studio.
2. Select **Open**.
3. Navigate to the cloned `QuizApp` folder.
4. Open the project.
5. Allow Gradle Sync to complete.

### Step 3: Build the Application

Select:

**Build → Assemble Project**

Wait for the build to finish successfully.

### Step 4: Run the Application

1. Start an Android emulator or connect a physical Android device.
2. Enable USB debugging when using a physical device.
3. Select the device in Android Studio.
4. Click **Run**.

Android Studio will build and launch the application.

---

## 🧪 Testing

The application is designed to support testing of:

- User registration
- Duplicate username validation
- Login authentication
- Administrator authentication
- Quiz navigation
- Answer evaluation
- Countdown timer
- Automatic submission
- Score calculation
- SQLite data storage
- Results display
- Performance prediction
- Administrator dashboard
- Logout navigation

Further testing should evaluate prediction accuracy across multiple historical quiz attempts.

---

## ⚠️ Current Limitations

- Quiz questions are predefined within the application.
- Machine-learning predictions depend on the availability of historical quiz scores.
- The regression model uses only quiz attempt numbers and percentage scores.
- The application uses local SQLite storage.
- Authentication requires stronger password protection for production use.
- Cloud-based generative AI is not currently integrated.


---

## 🔮 Future Enhancements

Potential improvements include:

- Dynamic question bank management
- Multiple quiz subjects
- Randomised question selection
- Adaptive quiz difficulty
- Topic-based performance analysis
- Advanced machine-learning models
- AI-generated learning recommendations
- Cloud database integration
- Improved authentication security
- Interactive performance charts
- Exportable administrator reports

---

## 🎯 Project Objectives

The main objectives of this project are:

1. Develop an interactive Android learning assessment application.
2. Implement user registration and authentication.
3. Automate quiz evaluation and score calculation.
4. Store user and assessment data using SQLite.
5. Provide performance monitoring and administrative analytics.
6. Integrate machine learning for future score prediction.
7. Improve the overall user experience through modern interface design.

---

## 📚 Academic Relevance

This project demonstrates the practical application of concepts from:

- Mobile Application Development
- Database Management Systems
- Object-Oriented Programming
- Software Engineering
- Machine Learning
- Predictive Analytics
- Human-Computer Interaction


## 👨‍💻 Developer

**Tebogo Collin**
M.Sc.  
University of Delhi
