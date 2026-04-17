package isgb.webinar.todoList.service;

import isgb.webinar.todoList.model.Task;
import isgb.webinar.todoList.model.User;
import isgb.webinar.todoList.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repository;

    @Autowired
    private UserService userService;

    public Task saveTask(Task task,Long userId){
        User u=userService.getUserById(userId);
        task.setUser(u);
        return repository.save(task);
    }

}
