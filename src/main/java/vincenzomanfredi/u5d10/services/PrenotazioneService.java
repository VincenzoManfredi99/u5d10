package vincenzomanfredi.u5d10.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vincenzomanfredi.u5d10.entities.Dipendente;
import vincenzomanfredi.u5d10.entities.Prenotazione;
import vincenzomanfredi.u5d10.entities.Viaggio;
import vincenzomanfredi.u5d10.exceptions.BadRequestException;
import vincenzomanfredi.u5d10.exceptions.NotFoundException;
import vincenzomanfredi.u5d10.payloads.PrenotazioneDTO;
import vincenzomanfredi.u5d10.payloads.PrenotazioneUpdateDTO;
import vincenzomanfredi.u5d10.repositories.PrenotazioneRepository;

@Service
@Slf4j
public class PrenotazioneService {
    private final PrenotazioneRepository prenotazioneRepository;
    private final DipendenteService dipendenteService;
    private final ViaggioService viaggioService;

    public PrenotazioneService(PrenotazioneRepository prenotazioneRepository,
                               DipendenteService dipendenteService,
                               ViaggioService viaggioService) {
        this.prenotazioneRepository = prenotazioneRepository;
        this.dipendenteService = dipendenteService;
        this.viaggioService = viaggioService;
    }

    //SAVE
    public Prenotazione save(PrenotazioneDTO payload) {
        Dipendente dipendente = this.dipendenteService.findById(payload.dipendenteId());
        Viaggio viaggio = this.viaggioService.findById(payload.viaggioId());

        if (this.prenotazioneRepository.existsByDipendenteAndViaggioData(dipendente, viaggio.getData())) {
            throw new BadRequestException("Il dipendente " + dipendente.getNome() + " " + dipendente.getCognome() +
                    " ha già un viaggio prenotato per il giorno " + viaggio.getData() + "!");
        }

        Prenotazione newPrenotazione = new Prenotazione(
                payload.dataRichiesta(),
                payload.note(),
                viaggio,
                dipendente
        );

        Prenotazione savedPrenotazione = this.prenotazioneRepository.save(newPrenotazione);

        log.info("Prenotazione con ID " + savedPrenotazione.getId() + " salvata con successo");
        return savedPrenotazione;
    }

    //GET
    public Page<Prenotazione> getAll(int page, int size, String orderBy) {
        if (size > 50) size = 50;
        if (size < 0) size = 10;
        if (page < 0) page = 0;
        Pageable pageable = PageRequest.of(page, size, Sort.by(orderBy));
        return this.prenotazioneRepository.findAll(pageable);
    }

    // FIND BY ID
    public Prenotazione findById(long id) {
        return this.prenotazioneRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    //PUT
    public Prenotazione findByIdAndUpdate(long id, PrenotazioneUpdateDTO body) {
        Prenotazione found = this.findById(id);

        found.setDataRichiesta(body.data());
        found.setNote(body.note());
        return this.prenotazioneRepository.save(found);
    }

    // DELETE (Eliminazione)
    public void findByIdAndDelete(long id) {
        Prenotazione found = this.findById(id);
        this.prenotazioneRepository.delete(found);
        log.info("Prenotazione con ID " + id + " eliminata con successo");
    }
}
