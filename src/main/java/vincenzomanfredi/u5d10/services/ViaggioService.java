package vincenzomanfredi.u5d10.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vincenzomanfredi.u5d10.entities.StatoViaggio;
import vincenzomanfredi.u5d10.entities.Viaggio;
import vincenzomanfredi.u5d10.exceptions.BadRequestException;
import vincenzomanfredi.u5d10.exceptions.NotFoundException;
import vincenzomanfredi.u5d10.payloads.ViaggioDTO;
import vincenzomanfredi.u5d10.payloads.ViaggioUpdateDTO;
import vincenzomanfredi.u5d10.repositories.ViaggioRepository;

@Service
@Slf4j
public class ViaggioService {
    private final ViaggioRepository viaggioRepository;

    public ViaggioService(ViaggioRepository viaggioRepository) {
        this.viaggioRepository = viaggioRepository;
    }

    // 1. SAVE
    public Viaggio save(ViaggioDTO payload) {
        StatoViaggio stato;
        try {
            stato = StatoViaggio.valueOf(payload.stato().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Stato viaggio non valido! Gli stati ammessi sono IN_PROGRAMMA o COMPLETATO.");
        }

        Viaggio newViaggio = new Viaggio(payload.destinazione(), payload.data(), stato);

        Viaggio savedViaggio = this.viaggioRepository.save(newViaggio);

        log.info("Viaggio per " + savedViaggio.getDestinazione() + " salvato con successo con ID " + savedViaggio.getId());
        return savedViaggio;
    }

    //GET
    public Page<Viaggio> getAll(int page, int size, String orderBy) {
        if (size > 50) size = 50;
        if (size < 0) size = 10;
        if (page < 0) page = 0;
        Pageable pageable = PageRequest.of(page, size, Sort.by(orderBy));
        return this.viaggioRepository.findAll(pageable);
    }

    //FIND BY ID
    public Viaggio findById(long id) {
        return this.viaggioRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    // UPDATE
    public Viaggio findByIdAndUpdate(long id, ViaggioUpdateDTO payload) {
        Viaggio found = this.findById(id);

        StatoViaggio nuovoStato;
        try {
            nuovoStato = StatoViaggio.valueOf(payload.stato().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Stato viaggio non valido! Gli stati ammessi sono IN_PROGRAMMA o COMPLETATO.");
        }

        found.setDestinazione(payload.destinazione());
        found.setData(payload.data());
        found.setStato(nuovoStato);

        Viaggio updatedViaggio = this.viaggioRepository.save(found);
        log.info("Viaggio con ID " + updatedViaggio.getId() + " aggiornato con successo");
        return updatedViaggio;
    }

    // DELETE
    public void findByIdAndDelete(long id) {
        Viaggio found = this.findById(id);
        this.viaggioRepository.delete(found);
        log.info("Viaggio con ID " + id + " eliminato con successo");
    }
}
