package tn.iteam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tn.iteam.models.Patient;
import tn.iteam.repos.PatientRepo;

import java.time.LocalDate;

@SpringBootApplication
public class MedicalWebAppApplication implements CommandLineRunner {

    @Autowired
    private PatientRepo repositry;

    public static void main(String[] args) {
        SpringApplication.run(MedicalWebAppApplication.class, args);
        System.out.println("***Medical Web App strarted successfully***");
    }

    // faire appel à la couche DAO




    @Override
    public void run(String... args) throws Exception {
        Patient patient1 = new Patient();
        patient1.setName("Amine");
        patient1.setBirthDate(LocalDate.now());
        patient1.setSick(true);
        patient1.setScore(12345);
        repositry.save(patient1);
        Patient patient2 = new Patient();
        patient2.setName("Ghofrane");
        patient2.setBirthDate(LocalDate.now());
        patient2.setSick(false);
        patient2.setScore(12346);
        repositry.save(patient2);
        Patient patient3 = new Patient();
        patient3.setName("adem");
        patient3.setBirthDate(LocalDate.now());
        patient3.setSick(false);
        patient3.setScore(56659);
        repositry.save(patient3);
    }

}
