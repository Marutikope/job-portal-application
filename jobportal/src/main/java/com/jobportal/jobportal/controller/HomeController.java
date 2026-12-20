package com.jobportal.jobportal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jobportal.jobportal.service.DashboardService;

@Controller
public class HomeController{

    private final DashboardService dashboardService;

    HomeController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }
    @GetMapping("/about")
    public String about() {
        return "about";
    }

     @GetMapping("/admin-home")
     public String admin(){
         return "admin";
     }

    @GetMapping("/recruiter")
    public String recuriter(){
        return "recruiter";
    }

    @GetMapping("/jobseeker")
    public String jobSeeker(){
        return "jobseeker";
    }

     @GetMapping("/")
     public String home(Model model){
        
        model.addAttribute("totalUsers",dashboardService.getTotalUsers());

         model.addAttribute("totalRecruiters",dashboardService.getTotalRecruiters());

        model.addAttribute("totalJobSeekers",dashboardService.getTotalJobSeekers());

        model.addAttribute("totalJobs",dashboardService.getTotalJobs());
        
        model.addAttribute("totalApplications",dashboardService.getTotalApplications());
        
        model.addAttribute("pendingApplications",dashboardService.getPendingApplications());

         model.addAttribute("acceptedApplications",dashboardService.getAcceptedApplications());

          model.addAttribute("rejectedApplications", dashboardService.getRejectedApplications());

         return "home";
      }

   

} 