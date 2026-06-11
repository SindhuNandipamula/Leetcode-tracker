package org.sindhu;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        ProblemManager manager = new ProblemManager();
        Scanner s = new Scanner(System.in);
        while(true){
            System.out.println("Menu:");
            System.out.println("1. Add Problem");
            System.out.println("2. View Problems");
            System.out.println("3. View Statistics");
            System.out.println("4. Update topic");
            System.out.println("5. Exit");
            int option = s.nextInt();
            if(option == 1){
                System.out.println("Enter title : ");
                s.nextLine();
                String title = s.nextLine();
                //s.next();
                System.out.println("Enter difficulty : ");
                String difficulty = s.nextLine();

                System.out.println("Enter topics : ");
                String topics = s.nextLine();

                Problem problem = new Problem(title,difficulty,topics);
                manager.addProblem(problem);

            }
            else if(option == 2){
                manager.viewAllProblems();
            }
            else if(option == 3){
                manager.displayStatistics();
            }
            else if(option == 4){
                s.nextLine();
                System.out.println("Enter title of the problem: ");
                String title = s.nextLine();
                manager.updateTopics(title);
            }
            else if(option == 5) break;
            else{
                System.out.println("Choose correct option");
            }

        }
    }
}
