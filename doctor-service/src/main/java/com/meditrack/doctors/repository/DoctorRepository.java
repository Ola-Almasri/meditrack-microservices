package com.meditrack.doctors.repository;
import com.meditrack.doctors.model.Doctor; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface DoctorRepository extends JpaRepository<Doctor, Long> { List<Doctor> findBySpecializationContainingIgnoreCase(String specialization); }
