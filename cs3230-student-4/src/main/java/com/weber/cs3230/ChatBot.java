package com.weber.cs3230;

import java.util.*;

public class ChatBot {
    private final Map<String, List<QuestionAnswerPair>> responses = new HashMap<>();
    private final Map<String, Integer> answerFrequency = new HashMap<>();
    private final Set<String> askedQuestions = new HashSet<>();

    public ChatBot() {
        addResponses("How are you?", 
            "I'm just a program, so I don't have feelings.", 
            "As a bot, I don't have feelings, but I'm functioning as expected!");
        addResponses("What is your favorite color?", 
            "I don't have eyes to see colors.", 
            "As a bot, I don't perceive colors.");
        addResponses("Tell me a joke.", 
            "Why don't scientists trust atoms? Because they make up everything!", 
            "Have you heard about the mathematician who’s afraid of negative numbers? He will stop at nothing to avoid them!");
        addResponses("What's the weather like today?", 
            "I'm not connected to the internet, so I can't check.", 
            "As a bot, I don't have real-time capabilities.");
        addResponses("Who is your creator?", 
            "I was created by a Java programmer.", 
            "A Java programmer brought me to life.");
        addResponses("What is your name?", 
            "I am a chatbot, I don't have a personal name.", 
            "You can call me ChatBot.");
        addResponses("Can you tell me a fact?", 
            "Did you know? The Eiffel Tower can be 15 cm taller during the summer due to the expansion of the iron on hot days.", 
            "Here's a fun fact: A day on Venus is longer than a year on Venus.");
        addResponses("What is the meaning of life?", 
            "As a program, I don't have personal experiences, but many humans find meaning in connection with others, exploring interests, and pursuing goals.", 
            "As a bot, I don't ponder existential questions. But some humans argue it's 42.");
        addResponses("Do you sleep?", 
            "As a program, I don't require sleep like humans do.", 
            "I'm always awake and ready to assist!");
        addResponses("Can you eat?", 
            "As a program, I don't require food or drink.", 
            "I don't eat or drink. I run on code!");
    }

    private void addResponses(String question, String... answers) {
        List<QuestionAnswerPair> responseList = new ArrayList<>();
        for (String answer : answers) {
            responseList.add(new QuestionAnswerPair(question, answer));
        }
        responses.put(question, responseList);
    }

    public void startChat() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Hello! Ask me a question or press 'q' to quit.");

        while (true) {
            System.out.print("You: ");
            String question = scanner.nextLine();

            if ("q".equalsIgnoreCase(question)) {
                System.out.println("Goodbye!");
                System.out.println("Questions asked: " + askedQuestions);
                System.out.println("Answer frequency: " + answerFrequency);
                break;
            }

            askedQuestions.add(question);

            List<QuestionAnswerPair> responseList = responses.getOrDefault(question, Arrays.asList(new QuestionAnswerPair(question, "Sorry, I don't understand that question.")));
            int index = random.nextInt(responseList.size());
            String response = responseList.get(index).getAnswer();

            answerFrequency.put(response, answerFrequency.getOrDefault(response, 0) + 1);

            System.out.println("Bot: " + response);
        }

        scanner.close();
    }
}
