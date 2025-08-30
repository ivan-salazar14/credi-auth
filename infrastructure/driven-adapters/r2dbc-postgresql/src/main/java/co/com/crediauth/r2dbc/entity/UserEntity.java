package co.com.crediauth.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigInteger;
import java.time.LocalDate;

/**
 * Entity class representing a user in the database.
 * Maps to the 'users' table in PostgreSQL.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("users")
public class UserEntity {
    
    @Id
    @Column("id")
    private BigInteger id;
    
    @Column("name")
    private String name;
    
    @Column("email")
    private String email;
    
    @Column("password")
    private String password;
    
    @Column("phone")
    private String phone;
    
    @Column("address")
    private String address;
    
    @Column("salary_base")
    private String salaryBase;
    
    @Column("datebirth")
    private LocalDate datebirth;
}
