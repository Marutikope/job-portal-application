package com.jobportal.jobportal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jobportal.jobportal.entity.Job;

@Repository
public interface  JobRepository extends JpaRepository<Job, Long> {

  @Query("""
        SELECT j FROM Job j
        WHERE LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(j.location) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(j.companyName) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(j.jobType) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(j.experience) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR CAST(j.salary AS string) LIKE CONCAT('%', :keyword, '%')
      """)
      List<Job> searchJobs(@Param("keyword") String keyword);

      long count();

    
}
