package quiz_system;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;

public class QuizManager {
    private static final String QUIZ_FILE = "src/main/resources/quiz.json";
    private static Scanner sc = new Scanner(System.in);

    // --------------------------- ADMIN PANEL ---------------------------
    public static void adminPanel() {
        System.out.println("Welcome admin! Please create new questions in the question bank.");

        while (true) {
            System.out.print("Input your question (or press 'q' to quit): ");
            String question = sc.nextLine();
            if (question.equalsIgnoreCase("q")) break;

            System.out.print("Input option 1: ");
            String op1 = sc.nextLine();
            System.out.print("Input option 2: ");
            String op2 = sc.nextLine();
            System.out.print("Input option 3: ");
            String op3 = sc.nextLine();
            System.out.print("Input option 4: ");
            String op4 = sc.nextLine();
            System.out.print("What is the answer key (1-4): ");
            int ans = Integer.parseInt(sc.nextLine());

            saveQuestion(question, op1, op2, op3, op4, ans);
            System.out.println("✅ Saved successfully!");
        }
    }

    private static void saveQuestion(String q, String o1, String o2, String o3, String o4, int ans) {
        JSONParser parser = new JSONParser();
        JSONArray arr = new JSONArray();

        try (FileReader reader = new FileReader(QUIZ_FILE)) {
            arr = (JSONArray) parser.parse(reader);
        } catch (Exception ignored) {}

        JSONObject obj = new JSONObject();
        obj.put("question", q);
        obj.put("option 1", o1);
        obj.put("option 2", o2);
        obj.put("option 3", o3);
        obj.put("option 4", o4);
        obj.put("answerkey", ans);
        arr.add(obj);

        try (FileWriter writer = new FileWriter(QUIZ_FILE)) {
            writer.write(arr.toJSONString());
        } catch (Exception e) {
            System.out.println("Error saving question: " + e.getMessage());
        }
    }

    // --------------------------- STUDENT PANEL ---------------------------
    public static void studentPanel(String username) {
        System.out.println("Welcome " + username + " to the quiz!");
        System.out.println("We will throw you 10 questions. Each MCQ = 1 mark. No negative marking.");
        System.out.print("Press 's' to start: ");
        String start = sc.nextLine();
        if (!start.equalsIgnoreCase("s")) return;

        List<QuizQuestion> questions = loadQuestions();
        if (questions.isEmpty()) {
            System.out.println("No questions available. Contact admin.");
            return;
        }

        Collections.shuffle(questions);
        int totalQuestions = Math.min(10, questions.size());
        List<QuizQuestion> quizSet = questions.subList(0, totalQuestions);

        int score = 0;
        for (int i = 0; i < quizSet.size(); i++) {
            QuizQuestion q = quizSet.get(i);
            System.out.println("\n[" + (i + 1) + "] " + q.getQuestion());
            System.out.println("1. " + q.getOption1());
            System.out.println("2. " + q.getOption2());
            System.out.println("3. " + q.getOption3());
            System.out.println("4. " + q.getOption4());
            System.out.print("Your answer: ");
            int ans = Integer.parseInt(sc.nextLine());
            if (ans == q.getAnswerkey()) score++;
        }

        System.out.println("\n🎯 Your Score: " + score + "/" + totalQuestions);
        if (score >= 8) System.out.println("Excellent!");
        else if (score >= 5) System.out.println("Good.");
        else if (score >= 3) System.out.println("Very poor!");
        else System.out.println("Sorry, you failed.");
    }

    // --------------------------- LOAD QUESTIONS ---------------------------
    private static List<QuizQuestion> loadQuestions() {
        List<QuizQuestion> list = new ArrayList<>();
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader(QUIZ_FILE)) {
            JSONArray arr = (JSONArray) parser.parse(reader);
            for (Object obj : arr) {
                JSONObject o = (JSONObject) obj;
                list.add(new QuizQuestion(
                        (String) o.get("question"),
                        (String) o.get("option 1"),
                        (String) o.get("option 2"),
                        (String) o.get("option 3"),
                        (String) o.get("option 4"),
                        ((Long) o.get("answerkey")).intValue()
                ));
            }
        } catch (Exception ignored) {}
        return list;
    }
}
