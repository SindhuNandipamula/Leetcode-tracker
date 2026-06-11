package org.sindhu;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.*;

public class ProblemManager {

    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("src/main/resources/problems.json");
    private final List<Problem> problems;
    private final HashMap<String,Integer> statisticsTable = new HashMap<>();

    // Constructor ensures problems is always initialized
    public ProblemManager() throws Exception {
        if (file.exists() && file.length() > 0) {
            problems = mapper.readValue(file, new TypeReference<List<Problem>>() {});
        } else {
            problems = new ArrayList<>();
        }
        if(statisticsTable.isEmpty()) updateStatistics();
    }

    public void addProblem(Problem problem) throws Exception {
        for (Problem p : problems) {
            if (p.getTitle().equalsIgnoreCase(problem.getTitle())) {
                System.out.println("Problem already exists!");
                return;
            }
        }
        problems.add(problem);
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, problems);
    }
    //This method is used by me for updating the empty topic field in the JSON file.
    public void updateTopics() throws Exception {
        Scanner sc = new Scanner(System.in);

        List<Problem> problems =
                mapper.readValue(file, new TypeReference<List<Problem>>() {});

        for (Problem p : problems) {
            System.out.println(
                    "[" + p.getTitle() + "] Topic = '" + p.getTopic() + "'"
            );
            if (p.getTopic() == null || p.getTopic().isBlank()) {

                System.out.println("\nProblem: " + p.getTitle());
                System.out.print("Enter topic: ");

                String topic = sc.nextLine();

                p.setTopic(topic);
            }
        }

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file, problems);

        System.out.println("Topics updated successfully!");
    }
    public void updateTopics(String title) throws Exception {
        Scanner sc = new Scanner(System.in);

        for (Problem p : problems) {
            if (p.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Old topics: " + p.getTopic());
                System.out.print("Enter new topic: ");
                String topic = sc.nextLine();

                p.setTopic(topic);

                mapper.writerWithDefaultPrettyPrinter()
                        .writeValue(file, problems);

                System.out.println("Topic updated successfully!");
                return;
            }
        }

        System.out.println("Problem not found!");
    }
    public void viewAllProblems() throws Exception {
        List<Problem> latest =
                mapper.readValue(file, new TypeReference<List<Problem>>() {});

       System.out.println(
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(latest)
        );
       // return latest;
    }
    public void updateStatistics(){
        for(Problem p : problems){
            String difficulty = p.getDifficulty();
            statisticsTable.put(difficulty,statisticsTable.getOrDefault(difficulty,0) + 1);
        }
    }
    public void displayStatistics(){
        int total = 0;
        for(String difficulty : statisticsTable.keySet()){
            System.out.println(difficulty + ":" + statisticsTable.get(difficulty));
            total += statisticsTable.get(difficulty);
        }
        System.out.println("Total problems solved :" + total);
    }
}
