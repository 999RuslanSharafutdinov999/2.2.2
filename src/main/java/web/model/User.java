package web.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users221")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "lastname", nullable = false)
    private String lastname;
    @Column(name = "year_of_registration")
    private Integer yearOfRegistration;

    public User() {
    }
    public User(String name, String lastname, int yearOfRegistration) {
        this.name = name;
        this.lastname = lastname;
        this.yearOfRegistration = yearOfRegistration;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastName) {
        this.lastname = lastName;
    }

    public int getYearOfRegistration() {
        return yearOfRegistration;
    }
    public void setYearOfRegistration(int yearOfRegistration) {
        this.yearOfRegistration = yearOfRegistration;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastname='" + lastname + '\'' +
                ", yearOfRegistration=" + yearOfRegistration +
                '}';
    }
}


