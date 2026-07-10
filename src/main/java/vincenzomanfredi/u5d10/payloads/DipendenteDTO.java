package vincenzomanfredi.u5d10.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DipendenteDTO(
        @NotBlank(message = "Il nome è obbligatorio, non può essere una stringa vuota")
        @Size(min = 2, max = 40, message = "Il nome deve avere un numero di caratteri compreso tra 2 e 40")
        String nome,

        @NotBlank(message = "Il cognome è obbligatorio, non può essere una stringa vuota")
        @Size(min = 2, max = 40, message = "Il cognome deve avere un numero di caratteri compreso tra 2 e 40")
        String cognome,

        @NotBlank(message = "Lo username è obbligatorio, non può essere una stringa vuota")
        @Size(min = 3, max = 20, message = "Lo username deve avere un numero di caratteri compreso tra 3 e 20")
        String username,

        @NotBlank(message = "L'email è obbligatoria, non può essere una stringa vuota")
        @Email(message = "L'email deve essere nel formato corretto")
        String email
) {
}



