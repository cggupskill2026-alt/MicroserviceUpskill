package cgg.example.flyway_demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="user_tbl")
public class User {

	@Id
	@GeneratedValue
	private int id;
	private String username;
	private String firstName;
	private String lastName;
	private String email;
	private String mobile;
	
}
