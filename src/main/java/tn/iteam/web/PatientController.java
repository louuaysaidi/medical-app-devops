package tn.iteam.web;

import org.hibernate.annotations.Audited;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tn.iteam.models.Patient;
import tn.iteam.repos.PatientRepo;

import java.util.List;

@Controller
public class PatientController {
    // Appel a la couche repo
    @Autowired
    PatientRepo patientRepo;
    /// une action
    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = "size", defaultValue = "5") int size
    ){
//        List<Patient> patientList = patientRepo.findAll();
        Page<Patient> patientPages= patientRepo.findAll(PageRequest.of(page,size));
        model.addAttribute("patients", patientPages.getContent());
        model.addAttribute("pages", new int[patientPages.getTotalPages()]);
        return "patients";
    }
}
