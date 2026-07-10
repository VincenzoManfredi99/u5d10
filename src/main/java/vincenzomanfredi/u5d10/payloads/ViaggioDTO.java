package vincenzomanfredi.u5d10.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ViaggioDTO(
        @NotBlank(message = "La destinazione è obbligatoria, non può essere vuota")
        @Size(min = 2, max = 50, message = "La destinazione deve essere compresa tra 2 e 50 caratteri")
        String destinazione,

        @NotNull(message = "La data del viaggio è obbligatoria")
        LocalDate data,

        @NotBlank(message = "Lo stato del viaggio è obbligatorio")
        String stato
) {

}
