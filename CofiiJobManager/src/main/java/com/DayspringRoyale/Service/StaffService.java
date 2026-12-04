package com.DayspringRoyale.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DayspringRoyale.Model.Job;
import com.DayspringRoyale.Model.Staff;
import com.DayspringRoyale.Model.StaffDTO;
import com.DayspringRoyale.Repository.StaffRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class StaffService {
  @Autowired
  private StaffRepository repository;

  private JobService jobService;
  

  public Staff createStaff(StaffDTO data) {
    String cleanedFirstName = data.getFirstName().trim();
    String cleanedLastName = data.getLastName().trim();

    Staff newStaff = new Staff(cleanedFirstName,cleanedLastName);

    repository.save(newStaff);

    return newStaff;
  }

  public List<Staff> all() {
    return repository.findAll();
  }

  public Optional<Staff> findOne(Long Staffid) {
    return repository.findById(Staffid);
  }

  public List<Staff> findAvailableStaff(Long jobId) {
    List<Staff> allStaffs = this.all();
    Optional<Job> maybeJob = this.jobService.findOne(jobId);

    if(maybeJob.isEmpty())
      throw new RuntimeException("This job doesn't exist");
    
    Job job = maybeJob.get();
    LocalDate startDate = job.getStartDate();


    List<Staff> availbleStaff = allStaffs.stream().filter(
      staff -> staff.getJobs().stream().allMatch(j -> !j.getStartDate().isEqual(startDate))
      ).toList();

    return availbleStaff;
  }
}


