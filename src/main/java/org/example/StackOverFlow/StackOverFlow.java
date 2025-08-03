package org.example.StackOverFlow;

import java.util.List;

public class StackOverFlow {
    public static void main(String[] args) {
        User user1 = new User("1","Ritesh","ritesh@gmail.com");
        User user2 = new User("2","Atharva","atharva@gmail.com");

        Tag tag1 = new Tag("1","Java");
        Tag tag2 = new Tag("2","Python");
        Tag tag3 = new Tag("3","JavaScript");
        Tag tag4 = new Tag("4","C++");
        Tag tag5 = new Tag("5","C#");

        List<Tag> tags = List.of(tag1, tag2, tag3, tag4, tag5);

        Question question1 = new Question("1","What is Java?","Java is a programming language.","1",tags);
        Question question2 = new Question("2","What is Python?","Python is a programming language.","2",tags);

        List<Question> questions = List.of(question1, question2);

        Answer answer1 = new Answer("1","Java is a high-level programming language.","1");
        Answer answer2 = new Answer("2","Java is a multithreaded programming language.","2");

        question1.addAnswer(answer1);
        question1.addAnswer(answer2);

        Answer answer3 = new Answer("3","Python is a high-level programming language.","1");
        Answer answer4 = new Answer("4","Python is a dynamically typed programming language.","2");

        question2.addAnswer(answer3);
        question2.addAnswer(answer4);

        List<Answer> answers = List.of(answer1, answer2, answer3, answer4);


        Comment comment1 = new Comment("1", "This is a comment on answer 1", "1");
        Comment comment2 = new Comment("2", "This is a comment on answer 1", "2");

        answer1.addComment(comment1);
        answer1.addComment(comment2);


        System.out.println("Questions:");
        for (Question question : questions) {
            System.out.println("--------------------------------------------------");
            System.out.println("Question: " + question);
            System.out.println("--------------------------------------------------");
            for (Answer answer : question.getAnswers()) {
                System.out.println("  |- Answer: " + answer);
                for (Comment comment : answer.getComments()) {
                    System.out.println("      |- Comment: " + comment);
                }
            }
        }
        System.out.println("--------------------------------------------------");


    }
}
