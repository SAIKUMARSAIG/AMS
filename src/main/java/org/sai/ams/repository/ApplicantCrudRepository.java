//package org.sai.ams.repository;
//
//import org.sai.ams.entity.Applicant;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.repository.CrudRepository;
//
//public interface ApplicantCrudRepository extends CrudRepository<Applicant,Long> {
//
//}

package org.sai.ams.repository;

import org.sai.ams.entity.Applicant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

//public interface ApplicantCrudRepository extends CrudRepository<Applicant, Long> {
//    long countByStatus(String status);
//}

@Repository
public interface ApplicantCrudRepository extends JpaRepository<Applicant, Long> {
    long countByStatus(String status);
}