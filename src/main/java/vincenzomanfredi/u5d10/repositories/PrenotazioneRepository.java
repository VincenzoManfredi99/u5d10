package vincenzomanfredi.u5d10.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vincenzomanfredi.u5d10.entities.Dipendente;
import vincenzomanfredi.u5d10.entities.Prenotazione;

import java.time.LocalDate;

@Repository
public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {
    boolean existsByDipendenteAndViaggioData(Dipendente dipendente, LocalDate data);
}
