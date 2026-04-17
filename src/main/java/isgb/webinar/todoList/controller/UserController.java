package isgb.webinar.todoList.controller;

import isgb.webinar.todoList.model.User;
import isgb.webinar.todoList.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    //Créer un nouveau User
    @PostMapping("/addUser")
    public ResponseEntity<User> createUser(@RequestBody User u)
    {
        User savedUser =userService.sauvegarderUser(u);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<User>> getAllUser(){
        List<User> users=userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
}
