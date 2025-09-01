//package org.sai.ams.controller;
//
//
//import org.sai.ams.entity.Applicant;
//import org.sai.ams.service.ApplicantService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/applicants")
//public class ApplicantController {
//
//    @Autowired
//    public ApplicantService applicantService;
//
//    @GetMapping("/count")
//    public String count(){
//        return applicantService.count()+"";
//    }
//
//    @GetMapping("/getall")
//    public List<Applicant> getAllApplicants(){
//        return applicantService.getAllApplicants();
//    }
//
//    @PostMapping("/postData")
//    public Applicant saveApplicant(@RequestBody Applicant applicant){
//        return applicantService.saveApplicantCrud(applicant);
//    }
//}


package org.sai.ams.controller;

import org.sai.ams.entity.Applicant;
import org.sai.ams.repository.ApplicantCrudRepository;
import org.sai.ams.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/applicants")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;
    @Autowired
    private ApplicantCrudRepository applicantCrudRepository;

    // Dashboard
    @GetMapping
    public String dashboard(Model model) {
        Map<String, Long> stats = applicantService.getApplicantStats();
        model.addAttribute("stats", stats);
        return "index";
    }

    // List all applicants
//    @GetMapping("/list")
//    public String getAllApplicants(Model model) {
//        model.addAttribute("applicants", applicantService.getAllApplicants());
//        return "applicant/list";
//    }

//    @GetMapping("/list")
//    public String getAllApplicants(Model model) {
//        List<Applicant> applicants = applicantService.getAllApplicants();
//        System.out.println("Number of applicants fetched: " + applicants.size()); // Debug log
//        model.addAttribute("applicants", applicants);
//        return "applicant/list";
//    }


//    @GetMapping("/list")
//    public String listApplicants(Model model) {
//        List<Applicant> applicants = applicantCrudRepository.findAll();
//        model.addAttribute("applicants", applicants);
//        model.addAttribute("totalCount", applicants.size());
//        return "applicant/list";
//    }


//    @GetMapping("/list")
//    public String listApplicants(Model model) {
//        try {
//            List<Applicant> applicants = applicantService.getAllApplicants();
//            System.out.println("Number of applicants fetched: " + applicants.size()); // Debug log
//            applicants.forEach(applicant -> System.out.println(applicant.toString())); // Debug log
//            model.addAttribute("applicants", applicants);
//            model.addAttribute("totalCount", applicants.size());
//            return "applicant/list";
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw e; // Re-throw to see the error in the browser
//        }
//    }





    @GetMapping("/list")
    public String listApplicants(Model model) {
        try {
            List<Applicant> applicants = applicantService.getAllApplicants();
            model.addAttribute("applicants", applicants);
            model.addAttribute("totalCount", applicants.size());
            return "applicant/list"; // Make sure this matches your template path
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Error fetching applicants");
            return "error"; // Create a simple error.html template
        }
    }


    // API endpoint for getting all applicants
    @GetMapping("/api/getall")
    @ResponseBody
    public List<Applicant> getAllApplicantsApi() {
        return applicantService.getAllApplicants();
    }


    // Show form for new applicant
    @GetMapping("/new")
    public String showApplicantForm(Model model) {
        model.addAttribute("applicant", new Applicant());
        return "applicant/form";
    }

    // Save new applicant
    @PostMapping("/save")
    public String saveApplicant(@ModelAttribute Applicant applicant) {
//        applicantService.saveApplicant(applicant);
        applicantCrudRepository.save(applicant);
        return "redirect:/applicants/list";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("applicant", applicantService.getApplicantById(id));
        return "applicant/form";
    }

    // Delete applicant
    @GetMapping("/delete/{id}")
    public String deleteApplicant(@PathVariable Long id) {
        applicantService.deleteApplicant(id);
        return "redirect:/applicants/list";
    }

    // View applicant details
    @GetMapping("/view/{id}")
    public String viewApplicant(@PathVariable Long id, Model model) {
        model.addAttribute("applicant", applicantService.getApplicantById(id));
        return "applicant/view";
    }

    // API endpoints (for AJAX calls)
    @GetMapping("/api/count")
    @ResponseBody
    public String countApplicants() {
        return applicantService.countApplicants() + "";
    }

    @GetMapping("/api/stats")
    @ResponseBody
    public Map<String, Long> getStats() {
        return applicantService.getApplicantStats();
    }
}