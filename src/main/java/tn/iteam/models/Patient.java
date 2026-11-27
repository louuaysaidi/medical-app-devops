package tn.iteam.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

//pour créer une table
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    // id : pour creer la cle primaire
    @Id
    // anotation qui génére automatiquement la clé
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private LocalDate birthDate;
    private boolean sick;
    private int score;
}
