package com.jobportal.jobportal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobportal.jobportal.entity.Application;
import com.jobportal.jobportal.repository.ApplicationRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationrepository){
        this.applicationRepository = applicationrepository;
    }

    public Application saveApplication(Application application){
        return applicationRepository.save(application);
    }
     
    public List<Application> getAllApplications(){
        return applicationRepository.findAll();
    }

    public List<Application> getApplicationsByUserId(Long userId){
        return applicationRepository.findByUserId(userId);
    }

    public List<Application> getApplicationsByJobId(Long jobId){
        return applicationRepository.findByJobId(jobId);
    }
      
   public Application getApplicationById(Long id) {
    return applicationRepository.findById(id).orElse(null);
}

   
    
}
