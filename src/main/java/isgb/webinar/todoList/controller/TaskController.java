package isgb.webinar.todoList.controller;


import isgb.webinar.todoList.model.Task;
import isgb.webinar.todoList.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskService service;

    @PostMapping("/addTask")
    public Task addTask(@RequestBody Task t, @RequestParam Long id){
        return service.saveTask(t,id);
    }
}
