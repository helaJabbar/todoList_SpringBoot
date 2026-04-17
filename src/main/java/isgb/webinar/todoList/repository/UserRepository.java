package isgb.webinar.todoList.repository;

import isgb.webinar.todoList.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    /*
    * JpaRepository: cela permet de gerer directement les éléments à partie de la base
    * de données sans écrire du code SQL
    *
    * */
}
