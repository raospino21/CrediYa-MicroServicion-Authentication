package co.com.authentication.model.user;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {


    // Identificadores
    private Long id;
    private String userId; // UUID único

    // Datos personales
    private String names;
    private String lastNames;
    private LocalDate birthDate;
    private String DocumentType;
    private String DocumentNumber;

    // Contacto
    private String address;
    private String telephone;
    private String email;

    // Información financiera
    private Double BaseSalary;
    private String occupation;
    private String company;

    // Sistema
    private LocalDateTime CreateDate;
    private LocalDateTime updateDate;

    // Métodos de negocio
    public boolean isValidAge() {
        return birthDate.isBefore(LocalDate.now().minusYears(18));
    }

    public String getFullName() {
        return names + " " + lastNames;
    }

}
