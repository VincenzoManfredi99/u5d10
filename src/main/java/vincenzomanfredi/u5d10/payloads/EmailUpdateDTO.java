package vincenzomanfredi.u5d10.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmailUpdateDTO(
        @NotBlank(message = "L'email è obbligatoria")
        @Email(message = "Inserisci un'email valida")
        String email
) {
}
