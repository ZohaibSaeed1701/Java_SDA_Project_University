import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Question class
class Question {
    private String questionText;
    private String[] options;
    private char correctAnswer;
    
    public Question(String questionText, String[] options, char correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
    
    public String getQuestionText() {
        return questionText;
    }
    
    public String[] getOptions() {
        return options;
    }
    
    public char getCorrectAnswer() {
        return correctAnswer;
    }
    
    public void displayQuestion() {
        System.out.println("\n" + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((char)('A' + i) + ") " + options[i]);
        }
    }
}

// Student class
class Student {
    private String name;
    private String universityId;
    private int marks;
    
    public Student(String name, String universityId) {
        this.name = name;
        this.universityId = universityId;
        this.marks = 0;
    }
    
    public String getName() {
        return name;
    }
    
    public String getUniversityId() {
        return universityId;
    }
    
    public int getMarks() {
        return marks;
    }
    
    public void setMarks(int marks) {
        this.marks = marks;
    }
    
    @Override
    public String toString() {
        return name + "," + universityId + "," + marks;
    }
}

// QuestionBank class
class QuestionBank {
    private List<Question> questions;
    
    public QuestionBank() {
        questions = new ArrayList<>();
        loadQuestions();
    }
    
    private void loadQuestions() {
        questions.add(new Question("What is the full form of OOP?", 
            new String[]{"Object Oriented Programming", "Open Office Program", "Original Operating Process", "Optional Object Program"}, 'A'));
        
        questions.add(new Question("What does a class mean in OOP?", 
            new String[]{"Data type", "Function", "Blueprint of an object", "Variable"}, 'C'));
        
        questions.add(new Question("What is an object?", 
            new String[]{"Instance of a class", "Variable", "Function", "Package"}, 'A'));
        
        questions.add(new Question("What is the concept of binding data and methods into a single unit called?", 
            new String[]{"Inheritance", "Encapsulation", "Polymorphism", "Abstraction"}, 'B'));
        
        questions.add(new Question("Which concept is responsible for protecting data from direct access?", 
            new String[]{"Abstraction", "Polymorphism", "Encapsulation", "Inheritance"}, 'C'));
        
        questions.add(new Question("What is it called when one class uses properties of another class?", 
            new String[]{"Abstraction", "Inheritance", "Encapsulation", "Polymorphism"}, 'B'));
        
        questions.add(new Question("What is another name for a parent class?", 
            new String[]{"Child class", "Object class", "Super class", "Abstract class"}, 'C'));
        
        questions.add(new Question("What is another name for a child class?", 
            new String[]{"Super class", "Main class", "Sub class", "Final class"}, 'C'));
        
        questions.add(new Question("What is it called when a method works in multiple forms?", 
            new String[]{"Encapsulation", "Abstraction", "Inheritance", "Polymorphism"}, 'D'));
        
        questions.add(new Question("Method overloading is an example of which concept?", 
            new String[]{"Encapsulation", "Polymorphism", "Abstraction", "Inheritance"}, 'B'));
        
        questions.add(new Question("What is showing only important details and hiding implementation called?", 
            new String[]{"Encapsulation", "Inheritance", "Abstraction", "Polymorphism"}, 'C'));
        
        questions.add(new Question("What is the purpose of a constructor?", 
            new String[]{"Delete methods", "Initialize objects", "Inherit classes", "Free memory"}, 'B'));
        
        questions.add(new Question("What is the main purpose of a destructor?", 
            new String[]{"Create objects", "Hide data", "Free memory", "Call methods"}, 'C'));
        
        questions.add(new Question("What does the private access modifier mean?", 
            new String[]{"Access everywhere", "Access only inside the class", "Access in child class", "Access in package"}, 'B'));
        
        questions.add(new Question("What does the public access modifier mean?", 
            new String[]{"Access only in class", "Access only in child class", "Access everywhere", "Access only in package"}, 'C'));
        
        questions.add(new Question("What does the protected access modifier mean?", 
            new String[]{"Only in class", "In class and child class", "Everywhere", "Only in object"}, 'B'));
        
        questions.add(new Question("Which concept provides code reusability?", 
            new String[]{"Encapsulation", "Polymorphism", "Inheritance", "Abstraction"}, 'C'));
        
        questions.add(new Question("What are functions inside a class called?", 
            new String[]{"Variables", "Objects", "Methods", "Packages"}, 'C'));
        
        questions.add(new Question("What are variables inside a class called?", 
            new String[]{"Attributes", "Objects", "Methods", "Interfaces"}, 'A'));
        
        questions.add(new Question("What does an interface define?", 
            new String[]{"Variables", "Method implementation", "Method structure", "Objects"}, 'C'));
        
        questions.add(new Question("What is the main purpose of an abstract class?", 
            new String[]{"Create objects", "Multiple inheritance", "Provide common structure", "Free memory"}, 'C'));
        
        questions.add(new Question("What type of language is Java?", 
            new String[]{"Procedural", "Functional", "Object Oriented", "Markup"}, 'C'));
        
        questions.add(new Question("What is the main advantage of OOP?", 
            new String[]{"Slow execution", "Code complexity", "Code reusability", "More errors"}, 'C'));
        
        questions.add(new Question("What is used to represent real world entities in code?", 
            new String[]{"Loop", "Function", "Object", "Array"}, 'C'));
        
        questions.add(new Question("Hiding implementation details in OOP is part of which concept?", 
            new String[]{"Inheritance", "Polymorphism", "Abstraction", "Compilation"}, 'C'));
    }
    
    public List<Question> getRandomQuestions(int count) {
        List<Question> randomQuestions = new ArrayList<>();
        List<Integer> usedIndices = new ArrayList<>();
        
        while (randomQuestions.size() < count) {
            int randomIndex = (int)(Math.random() * questions.size());
            if (!usedIndices.contains(randomIndex)) {
                randomQuestions.add(questions.get(randomIndex));
                usedIndices.add(randomIndex);
            }
        }
        return randomQuestions;
    }
}

// FileManager class
class FileManager {
    private static final String FILE_NAME = "exam_results.txt";
    
    public void saveResult(Student student) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(student.toString());
            System.out.println("\n✓ Result saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving result: " + e.getMessage());
        }
    }
    
    public Student searchById(String id) {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3 && parts[1].equals(id)) {
                    Student student = new Student(parts[0], parts[1]);
                    student.setMarks(Integer.parseInt(parts[2]));
                    return student;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No records found yet!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return null;
    }
    
    public List<Student> getAllResults() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Student student = new Student(parts[0], parts[1]);
                    student.setMarks(Integer.parseInt(parts[2]));
                    students.add(student);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No records found yet!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return students;
    }
}

// ExamSystem class
class ExamSystem {
    private QuestionBank questionBank;
    private FileManager fileManager;
    private Scanner scanner;
    
    public ExamSystem() {
        questionBank = new QuestionBank();
        fileManager = new FileManager();
        scanner = new Scanner(System.in);
    }
    
    public void startExam() {
        System.out.println("\n========== OOP QUIZ EXAMINATION SYSTEM ==========");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your University ID: ");
        String id = scanner.nextLine();
        
        Student student = new Student(name, id);
        
        List<Question> examQuestions = questionBank.getRandomQuestions(5);
        int score = 0;
        
        System.out.println("\n--- Quiz Started! Please answer the following questions ---");
        
        for (int i = 0; i < examQuestions.size(); i++) {
            System.out.println("\nQuestion " + (i + 1) + " of 5:");
            examQuestions.get(i).displayQuestion();
            
            System.out.print("Your answer (A/B/C/D): ");
            char answer = scanner.nextLine().toUpperCase().charAt(0);
            
            if (answer == examQuestions.get(i).getCorrectAnswer()) {
                score++;
                System.out.println("✓ Correct!");
            } else {
                System.out.println("✗ Incorrect! The correct answer was: " + examQuestions.get(i).getCorrectAnswer());
            }
        }
        
        student.setMarks(score);
        System.out.println("\n========== EXAMINATION COMPLETED ==========");
        System.out.println("Your Total Score: " + score + " out of 5");
        
        fileManager.saveResult(student);
    }
    
    public void searchResult() {
        System.out.print("\nEnter University ID to search: ");
        String id = scanner.nextLine();
        
        Student student = fileManager.searchById(id);
        if (student != null) {
            System.out.println("\n--- Search Result ---");
            System.out.println("Name: " + student.getName());
            System.out.println("University ID: " + student.getUniversityId());
            System.out.println("Marks Obtained: " + student.getMarks() + " out of 5");
        } else {
            System.out.println("No record found for ID: " + id);
        }
    }
    
    public void showAllResults() {
        List<Student> students = fileManager.getAllResults();
        
        if (students.isEmpty()) {
            System.out.println("\nNo records available!");
            return;
        }
        
        System.out.println("\n========== ALL EXAMINATION RESULTS ==========");
        System.out.println(String.format("%-25s %-20s %-15s", "Student Name", "University ID", "Marks"));
        System.out.println("-------------------------------------------------------------");
        
        for (Student student : students) {
            System.out.println(String.format("%-25s %-20s %-15s", 
                student.getName(), 
                student.getUniversityId(), 
                student.getMarks() + "/5"));
        }
    }
    
    public void displayMenu() {
        while (true) {
            System.out.println("\n\n========== EXAMINATION MANAGEMENT SYSTEM ==========");
            System.out.println("1. Start New Examination");
            System.out.println("2. Search Result by University ID");
            System.out.println("3. Display All Results");
            System.out.println("4. Exit System");
            System.out.print("Please enter your choice (1-4): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    startExam();
                    break;
                case 2:
                    searchResult();
                    break;
                case 3:
                    showAllResults();
                    break;
                case 4:
                    System.out.println("\nThank you for using the Examination Management System!");
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please select a valid option (1-4).");
            }
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        ExamSystem examSystem = new ExamSystem();
        examSystem.displayMenu();
    }
}