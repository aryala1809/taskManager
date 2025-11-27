/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author abhin
 */
public class App {
    public static void displayMenu(){
        System.out.println("Choose from: ");
        System.out.println("1)add task ");
        System.out.println("2)view tasks");
        System.out.println("3)mark tasks as complete");
        System.out.println("4)delete your task");
        System.out.println("5)filter task by category");
        System.out.println("6)exit");
    }
    public static int chooseOption(){
        Scanner userInput = new Scanner(System.in);
        System.out.println("choose option");
        int option = userInput.nextInt();
        while (option < 1 || option > 6){
            System.out.println("choose a valid option");
            option = userInput.nextInt();
        }
        return option;
    }
    public static void addingTask(TaskManager taskManager){
        Scanner user = new Scanner(System.in);
        System.out.println("Enter the task description");
        String description = user.next();
        System.out.println("enter the category");
        String category = user.next();
        System.out.println("enter due date");
        String dueDate = user.next();
        taskManager.addTask(description,category, dueDate);


    }

    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        if(chooseOption() == 1) {

            addingTask(taskManager);


        }
        
        ArrayList <Task> tasks = taskManager.getTasks();
        for (int index = 0; index < tasks.size(); index ++){
            System.out.println(tasks.get(index).getCategory());
        }
    }
}

    

