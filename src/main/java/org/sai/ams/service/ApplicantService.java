package org.sai.ams.service;

import org.sai.ams.entity.Applicant;
import org.sai.ams.repository.ApplicantCrudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ApplicantService {

    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;

//    public List<Applicant> getAllApplicants() {
//        return StreamSupport.stream(applicantCrudRepository.findAll().spliterator(), false)
//                .collect(Collectors.toList());
//    }

//    public List<Applicant> getAllApplicants() {
//        return StreamSupport.stream(applicantCrudRepository.findAll().spliterator(), false)
//                .collect(Collectors.toList());
//    }

    public List<Applicant> getAllApplicants() {
        List<Applicant> applicants = new ArrayList<>();
        applicantCrudRepository.findAll().forEach(applicants::add);
        return applicants;
    }

    public List<Applicant> getAll(){
        List<Applicant> list = new ArrayList<>();
        list = applicantCrudRepository.findAll();
        return list;
    }



    public Applicant getApplicantById(Long id) {
        return applicantCrudRepository.findById(id).orElse(null);
    }

    public Applicant saveApplicant(Applicant applicant) {
        if (applicant.getApplicationDate() == null) {
            applicant.setApplicationDate(LocalDate.now());
        }
        if (applicant.getStatus() == null) {
            applicant.setStatus("NEW");
        }
        return applicantCrudRepository.save(applicant);
    }

    public void deleteApplicant(Long id) {
        applicantCrudRepository.deleteById(id);
    }

    public long countApplicants() {
        return applicantCrudRepository.count();
    }

    public Map<String, Long> getApplicantStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("total", countApplicants());
        stats.put("new", applicantCrudRepository.countByStatus("NEW"));
        stats.put("reviewed", applicantCrudRepository.countByStatus("REVIEWED"));
        stats.put("interviewed", applicantCrudRepository.countByStatus("INTERVIEWED"));
        stats.put("accepted", applicantCrudRepository.countByStatus("ACCEPTED"));
        stats.put("rejected", applicantCrudRepository.countByStatus("REJECTED"));
        return stats;
    }
}