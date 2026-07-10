package vincenzomanfredi.u5d10.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DIpendenteUpdateDTO(
        @NotBlank String nome,
        @NotBlank String cognome,
        @NotBlank String username,
        @NotBlank @Email String email
) {
}
