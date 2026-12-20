package com.jobportal.jobportal.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.jobportal.jobportal.entity.Application;
import com.jobportal.jobportal.entity.Job;
import com.jobportal.jobportal.entity.User;
import com.jobportal.jobportal.repository.ApplicationRepository;
import com.jobportal.jobportal.repository.JobRepository;
import com.jobportal.jobportal.repository.UserRepository;


@Controller
public class AdminController {


    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public AdminController(UserRepository  userRepository,
                            JobRepository jobRepository,
                            ApplicationRepository applicationRepository){

        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    @GetMapping("/admin")
    public String adminDashboard(){

        return "admin-dashboard";
    }

    @GetMapping("/admin/users")
    public String viewAllusers(Model model){

        List<User> users = userRepository.findAll();

        model.addAttribute("users",users);

        return "admin-users";
    }

    @GetMapping("/admin/recruiters")
    public String viewRecruiters(Model model){

        List<User> recruiters = userRepository.findByRole("RECRUITER");

        model.addAttribute("users",recruiters);

        return "admin-users";
    }

    @GetMapping("/admin/jobseekers")
    public String viewJobseekers(Model model){

        List<User> jobSeekers = userRepository.findByRole("JOB_SEEKER");

        model.addAttribute("users",jobSeekers);

        return "admin-users";
    }

    @GetMapping("/admin/jobs")
    public String viewJobs(Model model){

        List<Job> jobs = jobRepository.findAll();

        model.addAttribute("jobs",jobs);

        return "admin-jobs";
    }

    @GetMapping("/admin/job/delete/{id}")
    public String deleteJob(@PathVariable Long id){

        jobRepository.deleteById(id);

        return "redirect:/admin/jobs";
    }

    @GetMapping("/admin/user/delete/{id}")
    public String deleteUser(@PathVariable Long  id) {
        
        userRepository.deleteById(id);

        return "redirect:/admin";
    }

    @GetMapping("/admin/applications")
    public String viewAllApplications(Model model){

        List<Application> applications = applicationRepository.findAll();

        System.out.println("Applications = "+ applications);


        model.addAttribute("applications",applications);

        return "admin-applications";
    }
    @GetMapping("/admin/application/delete/{id}")
    public String deleteApplication(@PathVariable Long id) {

    applicationRepository.deleteById(id);

    return "redirect:/admin/applications";
}

   
    
}
