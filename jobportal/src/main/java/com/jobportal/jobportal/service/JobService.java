package com.jobportal.jobportal.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.jobportal.jobportal.entity.Job;
import com.jobportal.jobportal.repository.JobRepository;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository){
        this.jobRepository = jobRepository;
    }

    public Job saveJob(Job job){
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }

    
    public Job getJobById(Long id) {

    return jobRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Job not found"));

}
    
    public Job updateJob(Job job){
        return jobRepository.save(job);
    }

    public void deleteJob(Long id){
        jobRepository.deleteById(id);
    }
    
    public List<Job> searchJobs(String keyword) {
     return jobRepository.searchJobs(keyword);
   }

   public Page<Job> getAllJobs(int page){

    Pageable pageable = PageRequest.of(page,5);

    return jobRepository.findAll(pageable);
   }
    
}
