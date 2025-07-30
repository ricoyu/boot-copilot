package com.awesomecopilot.tidb.copilot.entity;

import com.awesomecopilot.orm.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@ToString
@Entity
@Table(name = "employee", indexes = {
        @Index(name = "ids_username", columnList = "username"),
        @Index(name = "idx_age_emp_salary", columnList = "age, emp_id, salary")
})
public class Employee extends BaseEntity {

    @Column(name = "full_name", nullable = false, length = 50)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private Gender gender;

    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "address", nullable = false)
    private String address = "";

    @Column(name = "emp_id", nullable = false, length = 20)
    private String empId;

    @Column(name = "salary", nullable = false)
    private BigDecimal salary;

    @Column(name = "username", unique = true, length = 50)
    private String username;

    @Column(name = "deleted")
    private Boolean deleted = false;

    public enum Gender {
        男, 女
    }
}