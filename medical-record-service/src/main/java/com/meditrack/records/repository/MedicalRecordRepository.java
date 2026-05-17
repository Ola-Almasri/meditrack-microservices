package com.meditrack.records.repository;
import com.meditrack.records.model.MedicalRecord; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> { List<MedicalRecord> findByPatientId(Long patientId); List<MedicalRecord> findByDoctorId(Long doctorId); }
