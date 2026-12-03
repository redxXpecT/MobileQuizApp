package com.example.mobilequizapp;

import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    public static List<Subject> getSubjects() {
        List<Subject> subjects = new ArrayList<>();


        List<Question> oopQuestions = new ArrayList<>();
        oopQuestions.add(new Question(
                "1. Which OOP pillar hides internal object state behind public methods?",
                new String[]{"Encapsulation", "Polymorphism", "Abstraction", "Composition"},
                0
        ));
        oopQuestions.add(new Question(
                "2. Which keyword in Java allows a subclass to inherit from a superclass?",
                new String[]{"implements", "extends", "import", "package"},
                1
        ));
        oopQuestions.add(new Question(
                "3. Method overriding in a subclass is an example of which concept?",
                new String[]{"Runtime Polymorphism", "Encapsulation", "Garbage Collection", "Static Binding"},
                0
        ));
        oopQuestions.add(new Question(
                "4. What is a blueprint used to create objects in Java?",
                new String[]{"Interface", "Class", "Array", "Constructor"},
                1
        ));
        subjects.add(new Subject("OOP", "Classes, inheritance & design", R.drawable.subj_oop, oopQuestions));


        List<Question> humanitiesQuestions = new ArrayList<>();
        humanitiesQuestions.add(new Question(
                "1. Which discipline examines human culture, values, history, and creative expression?",
                new String[]{"Humanities", "Thermodynamics", "Organic Chemistry", "Astrophysics"},
                0
        ));
        humanitiesQuestions.add(new Question(
                "2. Which branch of philosophy studies ethics and moral reasoning?",
                new String[]{"Ethics", "Syntax", "Cartography", "Botany"},
                0
        ));
        humanitiesQuestions.add(new Question(
                "3. Primary sources in historical and cultural study refer to:",
                new String[]{"Direct records from the era", "Modern textbook summaries", "Random internet polls", "Software benchmarks"},
                0
        ));
        humanitiesQuestions.add(new Question(
                "4. Critical analysis of literature and art helps develop:",
                new String[]{"Cultural empathy & reasoning", "Compiler optimization", "SQL indexing", "Subnet masking"},
                0
        ));
        subjects.add(new Subject("Humanities", "Culture, ethics & thought", R.drawable.subj_humanities, humanitiesQuestions));


        List<Question> researchQuestions = new ArrayList<>();
        researchQuestions.add(new Question(
                "1. What is the main purpose of a literature review in IT research?",
                new String[]{"Identify existing work & gaps", "Compile Java bytecode", "Configure Wi-Fi routers", "Design app icons"},
                0
        ));
        researchQuestions.add(new Question(
                "2. A testable statement predicting a relationship between variables is a:",
                new String[]{"Hypothesis", "Syntax error", "Primary key", "Breakpoint"},
                0
        ));
        researchQuestions.add(new Question(
                "3. Which data collection method uses structured questions given to participants?",
                new String[]{"Questionnaire / Survey", "Kernel profiling", "Memory dumping", "Binary search"},
                0
        ));
        researchQuestions.add(new Question(
                "4. Research ethics requires participants to give:",
                new String[]{"Informed consent", "Source code licenses", "Admin passwords", "Hardware warranties"},
                0
        ));
        subjects.add(new Subject("IT Research Methods", " Inquiry, data & methodology", R.drawable.subj_research, researchQuestions));

        // 4. Advance Prob and Stats
        List<Question> statsQuestions = new ArrayList<>();
        statsQuestions.add(new Question(
                "1. For any two events A and B, P(A ∪ B) equals:",
                new String[]{"P(A) + P(B) - P(A ∩ B)", "P(A) * P(B)", "P(A) / P(B)", "1 - P(A ∩ B)"},
                0
        ));
        statsQuestions.add(new Question(
                "2. In a standard normal distribution, the mean is 0 and standard deviation is:",
                new String[]{"1", "0", "10", "-1"},
                0
        ));
        statsQuestions.add(new Question(
                "3. Which measure describes the spread or dispersion of values around the mean?",
                new String[]{"Variance", "Mode count", "Sample size", "Median index"},
                0
        ));
        statsQuestions.add(new Question(
                "4. Two events are independent if P(A ∩ B) equals:",
                new String[]{"P(A) * P(B)", "P(A) + P(B)", "0", "P(A | B)"},
                0
        ));
        subjects.add(new Subject("Advance Prob and Stats", "Distributions & inference", R.drawable.subj_stats, statsQuestions));


        List<Question> theoryQuestions = new ArrayList<>();
        theoryQuestions.add(new Question(
                "1. Which automaton model recognizes regular languages?",
                new String[]{"Finite Automaton (DFA/NFA)", "Turing Machine only", "Hash Table", "B-Tree"},
                0
        ));
        theoryQuestions.add(new Question(
                "2. Context-free grammars are closely associated with which machine?",
                new String[]{"Pushdown Automaton", "Logic Gate", "Heap Sort", "IP Router"},
                0
        ));
        theoryQuestions.add(new Question(
                "3. A problem that no algorithm can solve for all inputs is called:",
                new String[]{"Undecidable", "Linear", "Deterministic", "Sorted"},
                0
        ));
        theoryQuestions.add(new Question(
                "4. Big-O notation primarily describes:",
                new String[]{"Asymptotic growth rate", "Screen resolution", "Battery voltage", "File extension"},
                0
        ));
        subjects.add(new Subject("Computing Theory", "Automata, grammars & computability", R.drawable.subj_theory, theoryQuestions));


        List<Question> dsaQuestions = new ArrayList<>();
        dsaQuestions.add(new Question(
                "1. Which data structure follows Last-In, First-Out (LIFO) order?",
                new String[]{"Stack", "Queue", "Graph", "Linked List"},
                0
        ));
        dsaQuestions.add(new Question(
                "2. What is the average time complexity of binary search on a sorted array?",
                new String[]{"O(log n)", "O(n!)", "O(n^3)", "O(1) always"},
                0
        ));
        dsaQuestions.add(new Question(
                "3. Which data structure operates on First-In, First-Out (FIFO)?",
                new String[]{"Queue", "Stack", "Trie", "Binary Tree"},
                0
        ));
        dsaQuestions.add(new Question(
                "4. Which traversal visits Left subtree, Root, then Right subtree in a binary tree?",
                new String[]{"Inorder", "Postorder", "Level-order only", "Reverse order"},
                0
        ));
        subjects.add(new Subject("Data Structures and Algorithm", "Structures & complexity", R.drawable.subj_dsa, dsaQuestions));

        return subjects;
    }

    public static Subject getSubjectByName(String subjectName) {
        for (Subject subject : getSubjects()) {
            if (subject.getName().equals(subjectName)) {
                return subject;
            }
        }
        return getSubjects().get(0);
    }
}