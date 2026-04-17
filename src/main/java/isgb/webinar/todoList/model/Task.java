package isgb.webinar.todoList.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="task")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(nullable=false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Statut statut;

    @Column(name="date_creation",nullable = false)
    private LocalDateTime dateCreation;

    //pour dire que la date de creation aura valeur par défaut
    //l instant de la création
    @PrePersist
    public void prePersist(){
        this.dateCreation=LocalDateTime.now();
    }

    @ManyToOne
    @JoinColumn(name="user_id" ,nullable = false)
    private User user;
}
