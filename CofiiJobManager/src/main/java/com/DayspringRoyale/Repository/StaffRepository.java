package com.DayspringRoyale.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DayspringRoyale.Model.Staff;
import com.DayspringRoyale.Model.StaffStatus;


public interface StaffRepository extends JpaRepository<Staff, Long> {

	List<Staff> findByStatus(StaffStatus available);

}
