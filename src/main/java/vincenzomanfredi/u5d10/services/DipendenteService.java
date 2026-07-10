package vincenzomanfredi.u5d10.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vincenzomanfredi.u5d10.entities.Dipendente;
import vincenzomanfredi.u5d10.exceptions.BadRequestException;
import vincenzomanfredi.u5d10.exceptions.NotFoundException;
import vincenzomanfredi.u5d10.payloads.DIpendenteUpdateDTO;
import vincenzomanfredi.u5d10.payloads.DipendenteDTO;
import vincenzomanfredi.u5d10.payloads.DipendenteResponseDTO;
import vincenzomanfredi.u5d10.repositories.DipendenteRepository;

@Service
@Slf4j
public class DipendenteService {
    private DipendenteRepository dipendenteRepository;

    public DipendenteService(DipendenteRepository dipendenteRepository) {
        this.dipendenteRepository = dipendenteRepository;
    }

    // SAVE
    public Dipendente save(DipendenteDTO payload) {
        if (this.dipendenteRepository.existsByEmail(payload.email())) {
            throw new BadRequestException("L'indirizzo email" + payload.email() + " è gia utilizzato");
        }

        Dipendente newDipendente = new Dipendente(payload.nome(), payload.cognome(), payload.username(), payload.email());
        Dipendente savedDipendente = this.dipendenteRepository.save(newDipendente);
        log.info("Dipendente con ID " + savedDipendente.getId() + " salvato");
        return savedDipendente;
    }

    //GET
    public Page<Dipendente> getAll(int page, int size, String orderBy) {
        if (size > 50) size = 50;
        if (size < 0) size = 10;
        if (page < 0) page = 0;
        Pageable pageable = PageRequest.of(page, size, Sort.by(orderBy));
        return this.dipendenteRepository.findAll(pageable);
    }

    //FIND BY ID
    public Dipendente findById(long id) {
        return this.dipendenteRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    // UPDATE
    public Dipendente findByIdAndUpdate(long id, DIpendenteUpdateDTO payload) {
        Dipendente found = this.findById(id);

        if (!found.getEmail().equals(payload.email())) {
            if (this.dipendenteRepository.existsByEmail(payload.email())) {
                throw new BadRequestException("L'indirizzo email " + payload.email() + " è già utilizzato!");
            }
        }
        found.setNome(payload.nome());
        found.setCognome(payload.cognome());
        found.setUsername(payload.username());
        found.setEmail(payload.email());

        return this.dipendenteRepository.save(found);
    }

    // // PATCH EMAIL
    public DipendenteResponseDTO findAndUpdateEmail(long id, String nuovaEmail) {
        Dipendente found = this.findById(id);

        if (!found.getEmail().equals(nuovaEmail)) {
            if (this.dipendenteRepository.existsByEmail(nuovaEmail)) {
                throw new BadRequestException("L'indirizzo email " + nuovaEmail + " è già utilizzato!");
            }
        }

        found.setEmail(nuovaEmail);
        Dipendente updated = this.dipendenteRepository.save(found);

        log.info("Email del dipendente ID " + updated.getId() + " aggiornata");
        return new DipendenteResponseDTO(updated.getId());
    }

    // DELETE
    public void findByIdAndDelete(long id) {
        Dipendente found = this.findById(id);
        this.dipendenteRepository.delete(found);
        log.info("Dipendente con ID " + id + " eliminato con successo");
    }
}
