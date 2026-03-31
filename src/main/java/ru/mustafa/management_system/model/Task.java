package ru.mustafa.management_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * Class Task.
 * @author Mustafa
 * @version 1.0.
 */
@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    /**
     * Method that compare 2 objects.
     * @param obj input object.
     * @return true if objects are equal else false.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Task task = (Task) obj;
        return (id.equals(task.id))
                && (name.equals(task.name))
                && (user.equals(task.user))
                && (description.equals(task.description))
                && (status.equals(task.status));
    }

    /**
     * Method that calculates object hash code.
     * @return hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, name, user,  description, status);
    }

    /**
     * Method toString().
     * @return Object in string expression.
     */
    @Override
    public String toString() {
        return "Task{"
                + "id=" + id
                + ", name=" + name
                + ", user=" + user
                + ", description=" + description
                + ", status=" + status
                + '}';
    }


}
