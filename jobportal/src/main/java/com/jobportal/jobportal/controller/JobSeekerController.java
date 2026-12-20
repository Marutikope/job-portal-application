package com.jobportal.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.jobportal.jobportal.entity.Job;
import com.jobportal.jobportal.service.JobService;

@Controller
public class JobSeekerController {

    @Autowired
    private JobService jobService;
    
    @GetMapping("/jobseeker/jobs")
    public String viewAllJobs(@RequestParam(defaultValue  ="0")int page,
         Model model){

        Page<Job> jobPage = jobService.getAllJobs(page);

        model.addAttribute("jobPage",jobPage);

        model.addAttribute("jobs",jobPage.getContent());

        model.addAttribute("currentPage",page);

        model.addAttribute("totalPages",jobPage.getTotalPages());

        return "jobseeker-jobs";
    }
    

    @GetMapping("/jobseeker/job/{id}")
    public String viewJobDetails(@PathVariable Long id ,Model model){

        model.addAttribute("job",jobService.getJobById(id));

        return "job-details";
    }

    @GetMapping("/jobseeker/search")
   public String searchJobs(@RequestParam("keyword") String keyword, Model model) {

    List<Job> jobs = jobService.searchJobs(keyword);

    model.addAttribute("jobs", jobs);
    model.addAttribute("keyword", keyword);

    model.addAttribute("currentPage", 0);
    model.addAttribute("totalPages", 1);

      return "jobseeker-jobs";
   }

}