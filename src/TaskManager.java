/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author abhin
 */
public class TaskManager {
    ArrayList <Task> tasks = new ArrayList <>();

    
    public void addTask(String description,String category,String dueDate){
        int latestID;
        if (tasks.size() == 0){
            latestID = 1;
        }else{
            latestID = tasks.getLast().getTaskID()+1;
        }
        
    if (dueDate == null || dueDate.isEmpty()){
            Task newTask = new Task(latestID, description, category);
            tasks.add(newTask);
            
        }else{
        TimedTask newTimedTask = new TimedTask( latestID, description, category, dueDate);
        tasks.add(newTimedTask);
    }
    
      
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    

}
