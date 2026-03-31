package ru.mustafa.management_system.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * Class User.
 * @author Mustafa
 * @version 1.0.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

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
        User user = (User) obj;
        return (id.equals(user.id))
                && (username.equals(user.username))
                && (email.equals(user.email));
    }

    /**
     * Method that calculates object hash code.
     * @return hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, username, email);
    }

    /**
     * Method toString().
     * @return Object in string expression.
     */
    @Override
    public String toString() {
        return "User{"
                + "id=" + id
                + ", username=" + username
                + ", email=" + email
                + '}';
    }

}
