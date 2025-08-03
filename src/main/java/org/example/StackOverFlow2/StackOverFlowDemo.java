package org.example.StackOverFlow2;

import java.util.Arrays;
import java.util.List;

public class StackOverFlowDemo {
    public static void main(String[] args) {
        // Create a StackOverFlow instance
        StackOverFlow stackOverFlow = StackOverFlow.getInstance();
        // Create a user
        User ritesh = stackOverFlow.createUser( "Ritesh", "ritesh512@gmail.com");
//        System.out.println("User created: " + ritesh.getUserId());
        User atharva = stackOverFlow.createUser( "Atharva", "atharva123@gmail.com");
//        System.out.println("User created: " + atharva.getUserId());


        // Create a question
        Question question = stackOverFlow.postQuestion(ritesh.getUserId(),"How to implement a Singleton pattern in Java?",
                "I am trying to implement a Singleton pattern in Java. Can anyone provide an example?",  Arrays.asList("java", "oop"));
        System.out.println("Question created: " + question);

        Question question2 = stackOverFlow.postQuestion( atharva.getUserId(),"How to use Spring Boot?",
                "I am new to Spring Boot. Can anyone provide a simple example?", Arrays.asList("spring", "boot"));
        System.out.println("Question created: " + question2);

        // Create an answer

        Answer answer = stackOverFlow.postAnswer( ritesh.getUserId(),"You can implement a Singleton pattern using a private constructor and a static method.",  question.getQuestionId());
        System.out.println("Answer created: " + answer);

        Answer answer2 = stackOverFlow.postAnswer(  atharva.getUserId(),"Spring Boot is a framework that simplifies the development of Spring applications.", question2.getQuestionId());
        System.out.println("Answer created: " + answer2);

        stackOverFlow.addComment(ritesh.getUserId(),question,
                "Great answer! Thanks for the explanation.");

        stackOverFlow.addComment(atharva.getUserId(),question2,
                "This is very helpful! Thanks for sharing.");

        // Print out the current state
        System.out.println("Question: " + question.getTitle());
        System.out.println("Asked by: " + question.getUser().getUserName());
        System.out.println("Tags: " + question.getTags().stream().map(Tag::getName).reduce((a, b) -> a + ", " + b).orElse(""));
        System.out.println("Votes: " + question.getVoteCount());
        System.out.println("Comments: " + question.getComments().size());
        System.out.println("\nAnswer by " + answer.getUser().getUserName() + ":");
        System.out.println(answer.getContent());
        System.out.println("Votes: " + answer.getVoteCount());
        System.out.println("Comments: " + answer.getComments().size());

        // Search questions by keyword
        System.out.println("\nSearch Results for 'java':");
        List<Question> searchResults = stackOverFlow.searchQuestions("java");
        for (Question q : searchResults) {
            System.out.println(q.getTitle());
        }

        // Search questions by user
        System.out.println("\nAlice's Questions:");
        List<Question> bobQuestions = stackOverFlow.getQuestionsByUser(ritesh.getUserId());
        for (Question q : bobQuestions) {
            System.out.println(q.getTitle());
        }

        System.out.println("\nReputation of Ritesh: " + stackOverFlow.userReputation(ritesh));
        System.out.println("Reputation of Atharva: " + stackOverFlow.userReputation(atharva));


    }
}
