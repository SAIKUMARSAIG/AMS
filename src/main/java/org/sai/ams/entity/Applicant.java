//package org.sai.ams.entity;
//
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Entity
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//public class Applicant {
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    Long id;
//    public String name;
//    public String email;
//    public String phone;
//    public String status;
//}
package org.sai.ams.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Applicant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String phone;
    private String status;
    private String positionApplied;
    private LocalDate applicationDate;
    private String resumeSummary;
    private String skills;
    private Integer experienceYears;
}