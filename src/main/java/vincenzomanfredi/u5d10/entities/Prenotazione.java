package vincenzomanfredi.u5d10.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "prenotazione")
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Prenotazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private long id;

    @Column(nullable = false, name = "data_richiesta")
    private LocalDate dataRichiesta;

    @Column(nullable = false)
    private String note;

    @ManyToOne
    @JoinColumn(nullable = false, name = "viaggio_id")
    private Viaggio viaggio;

    @ManyToOne
    @JoinColumn(nullable = false, name = "dipendente_id")
    private Dipendente dipendente;

    public Prenotazione(LocalDate dataRichiesta, String note, Viaggio viaggio, Dipendente dipendente) {
        this.dataRichiesta = dataRichiesta;
        this.note = note;
        this.viaggio = viaggio;
        this.dipendente = dipendente;
    }
}
