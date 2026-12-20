package com.jobportal.jobportal.controller;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.jobportal.jobportal.dto.ApplicationDetails;
import com.jobportal.jobportal.entity.Application;
import com.jobportal.jobportal.entity.User;
import com.jobportal.jobportal.repository.UserRepository;
import com.jobportal.jobportal.service.ApplicationService;



@Controller
public class ApplicationController {

    private final ApplicationService applicationService;

    private final UserRepository userRepository;

    public ApplicationController(ApplicationService applicationService, UserRepository userRepository){
        this.applicationService = applicationService;
        this.userRepository = userRepository;
    }

    @GetMapping("/jobseeker/apply/{jobId}")
    public String applyJob(@PathVariable Long jobId){

        Application application = new Application();

        application.setJobId(jobId);
    
        application.setUserId(1L);

        application.setStatus("Applied");

        applicationService.saveApplication(application);

        return "redirect:/jobseeker/jobs";

    }

    @GetMapping("/jobseeker/applied-jobs")
    public String viewAppliedJobs(Model model){

        Long userId = 1L;
             
        model.addAttribute("applications",
                   applicationService.getApplicationsByUserId(userId));


                 return "applied-jobs";

    }


   

  @GetMapping("/recruiter/application/accept/{id}")
  public String acceptApplication(@PathVariable Long id){

    Application application = applicationService.getApplicationById(id);

    application.setStatus("Accepted");

    applicationService.saveApplication(application);

    return "redirect:/recruiter/job-applications/" + application.getJobId();
  }

  
  @GetMapping("/recruiter/application/reject/{id}")
  public String rejectApplication(@PathVariable Long id){

    Application application = applicationService.getApplicationById(id);

    application.setStatus("Rejected");

    applicationService.saveApplication(application);

    return "redirect:/recruiter/job-applications/" + application.getJobId();
  }


@GetMapping("/recruiter/job-applications/{jobId}")
public String viewApplications(@PathVariable Long jobId, Model model) {

    List<Application> applications =
            applicationService.getApplicationsByJobId(jobId);

    List<ApplicationDetails> detailsList = new ArrayList<>();

    for (Application application : applications) {

        Optional<User> user = userRepository.findById(application.getUserId());

        if (user.isPresent()) {

            ApplicationDetails details =
                    new ApplicationDetails(application, user.get());

            detailsList.add(details);
            }
         }

          model.addAttribute("detailsList", detailsList);

           return "job-applications";
       }

       @GetMapping("/recruiter/applicant/{id}")
       public String viewApplicantProfile(@PathVariable Long id,Model model){

        Optional<User> user = userRepository.findById(id);

        if(user.isPresent()){

            model.addAttribute("user",user.get());
        }

        return "applicant-profile";
       }

      @GetMapping("/jobseeker/profile/edit")
      public String editProfile(Model model){

        Long userId = 1L;

        User user = userRepository.findById(userId).get();

        model.addAttribute("user",user);

        return "edit-profile";
      }

      /*@PostMapping("/jobseeker/profile/update")
      public String updateProfile(@ModelAttribute User user,@RequestParam("resumeFile") MultipartFile resumeFile){

      User existingUser = userRepository.findById(user.getId()).get();

      System.out.println("Resume Name : " + resumeFile.getOriginalFilename());
      System.out.println("Resume Empty : " + resumeFile.isEmpty());
      
      String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";

File directory = new File(uploadDir);

if (!directory.exists()) {
    directory.mkdirs();
}

String fileName = resumeFile.getOriginalFilename();

File destination = new File(directory, fileName);

System.out.println("Saving to : " + destination.getAbsolutePath());

resumeFile.transferTo(destination);

existingUser.setResume(fileName);      
      
      System.out.println("Saved Successfully : " + destination.getAbsolutePath());

      try{
        resumeFile.transferTo(destination);
      }catch(IOException e){
        e.printStackTrace();
        
      }
      existingUser.setResume(fileName);
    }

      existingUser.setSkills(user.getSkills());
      existingUser.setEducation(user.getEducation());
      existingUser.setExperience(user.getExperience());
      existingUser.setLinkedin(user.getLinkedin());
      existingUser.setGithub(user.getGithub());
  

        userRepository.save(existingUser);

        return "redirect:/jobseeker/profile/edit";
      }*/
      @PostMapping("/jobseeker/profile/update")
      public String updateProfile(@ModelAttribute User user,
                            @RequestParam("resumeFile") MultipartFile resumeFile) throws IOException {

    User existingUser = userRepository.findById(user.getId()).get();

    existingUser.setSkills(user.getSkills());
    existingUser.setEducation(user.getEducation());
    existingUser.setExperience(user.getExperience());
    existingUser.setLinkedin(user.getLinkedin());
    existingUser.setGithub(user.getGithub());

    if (!resumeFile.isEmpty()) {

        String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";

        File directory = new File(uploadDir);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        String fileName = resumeFile.getOriginalFilename();

        File destination = new File(directory, fileName);

        System.out.println("Saving to : " + destination.getAbsolutePath());

        resumeFile.transferTo(destination);

        existingUser.setResume(fileName);
    }

    userRepository.save(existingUser);

    return "redirect:/jobseeker/profile/edit";
}

          /*  @GetMapping("/resume/{fileName}")
            public ResponseEntity<Resource> viewResume(@PathVariable String fileName) throws Exception {

             Path path = Paths.get("uploads").resolve(fileName);

           Resource resource = new UrlResource(path.toUri());

            return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
            .body(resource);
}*/                 
            @GetMapping("/resume/{fileName}")
          public ResponseEntity<Resource> viewResume(@PathVariable String fileName) throws Exception {

        System.out.println("Requested file: " + fileName);

    //Path path = Paths.get("uploads").resolve(fileName);
          Path path = Paths.get(System.getProperty("user.dir"), "uploads", fileName);

       System.out.println("Full path: " + path.toAbsolutePath());

       Resource resource = new UrlResource(path.toUri());

    if (!resource.exists()) {
        System.out.println("File not found!");
        return ResponseEntity.notFound().build();
    }


        return ResponseEntity.ok()
        .contentType(MediaType.APPLICATION_PDF)
        .header(HttpHeaders.CONTENT_DISPOSITION,
                "inline; filename=\"" + fileName + "\"")
        .body(resource);
}
     
}
