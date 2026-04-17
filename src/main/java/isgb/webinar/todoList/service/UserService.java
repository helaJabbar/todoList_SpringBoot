package isgb.webinar.todoList.service;

import isgb.webinar.todoList.model.User;
import isgb.webinar.todoList.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private  UserRepository userRepo;

    public User sauvegarderUser(User u){
        return userRepo.save(u);
        //insert into user values(u.username,u.email, u.password)
    }
    public List<User> getAllUsers()
    {return userRepo.findAll();
    //ca remplace select * from user_app
    }
    public User getUserById(Long id){
    return userRepo.findById(id).orElseThrow(()->new RuntimeException("user Not found"));}

}
