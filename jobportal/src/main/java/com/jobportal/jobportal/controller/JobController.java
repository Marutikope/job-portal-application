package com.jobportal.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.jobportal.jobportal.entity.Job;
import com.jobportal.jobportal.service.JobService;

@Controller
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService){
        this.jobService = jobService;
    }
    

    @GetMapping("/recruiter/jobs")
    public String viewJobs(Model model){

        model.addAttribute("jobs",jobService.getAllJobs());

        return "jobs";
    }

    @GetMapping("/recruiter/post-job")
    public String postJobPage(){

        return "post-job";
    }

    @PostMapping("/recruiter/save-job")
    public String saveJob(@ModelAttribute Job job){

        jobService.saveJob(job);

        return "redirect:/recruiter/jobs";
    }

    @GetMapping("/recruiter/edit-job/{id}")
    public String editJob(@PathVariable Long id,Model model){

      Job job = jobService.getJobById(id);
                     //.orElseThrow(() -> new RuntimeException("Job not found"));

          model.addAttribute("job",job);

          return "post-job";
    }
   

    @GetMapping("/recruiter/delete-job/{id}")
    public String deleteJob(@PathVariable Long id){

        jobService.deleteJob(id);

        return "redirect:/recruiter/jobs";
    }


    
}
