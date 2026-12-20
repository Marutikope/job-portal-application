package com.jobportal.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.jobportal.repository.ApplicationRepository;
import com.jobportal.jobportal.repository.JobRepository;
import com.jobportal.jobportal.repository.UserRepository;


@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobReposiotory;

    @Autowired
    private ApplicationRepository applicationRepository;

     public long getTotalUsers(){
        return userRepository.count();
     }

     public long getTotalRecruiters(){
      return userRepository.countByRole("RECRUITER");
     }

     public long getTotalJobSeekers(){
     return userRepository.countByRole("JOB_SEEKER");
     }

     public long getTotalJobs(){
      return userRepository.count();
     }

     public long getTotalApplications(){
      return applicationRepository.count();
     }

     public long getPendingApplications(){
      return applicationRepository.countByStatus("Applied");
     }
      public long getAcceptedApplications(){
          return applicationRepository.countByStatus("Accepted");
       }

       public long getRejectedApplications(){
         return applicationRepository.countByStatus("Rejected");
       }
    
}
