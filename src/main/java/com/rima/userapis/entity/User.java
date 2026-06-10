//package com.rima.userapis.entity;
//
//import jakarta.persistence.*;
//import jakarta.validation.constraints.*;
//
//@Entity
//@Table(name = "user")
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer rollNo;
//
////    @NotBlank(message = "Name cannot be empty")
////    @Size(min = 3, max = 15, message = "Name must be between 3 and 15 characters")
//    @Column(name = "user_name")
//    private String name;
//
////    @NotNull(message = "Percentage cannot be null")
////    @Min(value = 0, message = "Percentage cannot be less than 0")
////    @Max(value = 100, message = "Percentage cannot be more than 100")
//    @Column(name = "user_percentage")
//    private Float percentage;
//
//    public User() {
//    }
//
//    public User(Integer rollNo, String name, Float percentage) {
//        this.rollNo = rollNo;
//        this.name = name;
//        this.percentage = percentage;
//    }
//
//    public Integer getRollNo() {
//        return rollNo;
//    }
//
//    public void setRollNo(Integer rollNo) {
//        this.rollNo = rollNo;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public Float getPercentage() {
//        return percentage;
//    }
//
//    public void setPercentage(Float percentage) {
//        this.percentage = percentage;
//    }
//
//
//}
package com.rima.userapis.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // fixed (avoid reserved keyword)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer rollNo;

    @Column(name = "user_name", nullable = false, length = 50)
    private String name;

    @Column(name = "user_percentage", nullable = false)
    private Float percentage;

    // ✅ Default constructor (required by JPA)
    public User() {}

    // ✅ Private constructor for Builder
    private User(Builder builder) {
        this.rollNo = builder.rollNo;
        this.name = builder.name;
        this.percentage = builder.percentage;
    }

    // ✅ Builder Class
    public static class Builder {
        private Integer rollNo;
        private String name;
        private Float percentage;

        public Builder rollNo(Integer rollNo) {
            this.rollNo = rollNo;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder percentage(Float percentage) {
            this.percentage = percentage;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    // ✅ Getters & Setters

    public Integer getRollNo() {
        return rollNo;
    }

    public void setRollNo(Integer rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Float getPercentage() {
        return percentage;
    }

    public void setPercentage(Float percentage) {
        this.percentage = percentage;
    }
}