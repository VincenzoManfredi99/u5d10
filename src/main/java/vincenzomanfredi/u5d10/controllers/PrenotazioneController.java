package vincenzomanfredi.u5d10.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vincenzomanfredi.u5d10.entities.Prenotazione;
import vincenzomanfredi.u5d10.payloads.PrenotazioneDTO;
import vincenzomanfredi.u5d10.payloads.PrenotazioneUpdateDTO;
import vincenzomanfredi.u5d10.services.PrenotazioneService;

@RestController
@RequestMapping("/prenotazioni")
public class PrenotazioneController {

    @Autowired
    private PrenotazioneService prenotazioneService;

    //GET ALL
    @GetMapping
    public Page<Prenotazione> getAllPrenotazioni(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String orderBy) {
        return this.prenotazioneService.getAll(page, size, orderBy);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Prenotazione getPrenotazioneById(@PathVariable long id) {
        return prenotazioneService.findById(id);
    }

    //POST
    @PostMapping
    public Prenotazione save(@RequestBody PrenotazioneDTO body) {
        return prenotazioneService.save(body);
    }

    //PUT
    @PutMapping("/{id}")
    public Prenotazione updatePrenotazione(@PathVariable long id, @RequestBody PrenotazioneUpdateDTO body) {
        return this.prenotazioneService.findByIdAndUpdate(id, body);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrenotazione(@PathVariable long id) {
        prenotazioneService.findByIdAndDelete(id);
    }
}
