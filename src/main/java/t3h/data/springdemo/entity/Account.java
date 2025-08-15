package t3h.data.springdemo.entity;

import jakarta.persistence.*;
import lombok.Data;



@Data
@Entity
@Table(name="accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String password;
    private String username;
    private String email;





}
