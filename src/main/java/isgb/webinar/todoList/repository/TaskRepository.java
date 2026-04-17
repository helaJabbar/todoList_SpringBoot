package isgb.webinar.todoList.repository;

import isgb.webinar.todoList.model.Statut;
import isgb.webinar.todoList.model.Task;
import isgb.webinar.todoList.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByStatut(Statut statut);
    //ca remplace select * from task where statut= statu;
    List<Task> findByDateCreationBetween(LocalDateTime deb,LocalDateTime fin);
    //select *from task where date_creation betwenn deb and fin
    List<Task> findByUser(User id_user);
    //select * from task where id= id_user

}
