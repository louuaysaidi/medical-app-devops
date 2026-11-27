package tn.iteam.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.models.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long> {
}
