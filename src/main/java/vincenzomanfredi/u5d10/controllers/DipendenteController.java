package vincenzomanfredi.u5d10.controllers;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vincenzomanfredi.u5d10.entities.Dipendente;
import vincenzomanfredi.u5d10.exceptions.BadRequestException;
import vincenzomanfredi.u5d10.exceptions.ValidationException;
import vincenzomanfredi.u5d10.payloads.DIpendenteUpdateDTO;
import vincenzomanfredi.u5d10.payloads.DipendenteDTO;
import vincenzomanfredi.u5d10.payloads.DipendenteResponseDTO;
import vincenzomanfredi.u5d10.payloads.EmailUpdateDTO;
import vincenzomanfredi.u5d10.services.DipendenteService;

import java.util.List;

@RestController
@RequestMapping("/dipendenti")
public class DipendenteController {
    private final DipendenteService dipendenteService;

    public DipendenteController(DipendenteService dipendenteService) {
        this.dipendenteService = dipendenteService;
    }

    //POST
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DipendenteResponseDTO saveDipendente(@RequestBody @Validated DipendenteDTO body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream().map(fieldError -> fieldError.getDefaultMessage()).toList();

            throw new ValidationException(errorsList);
        }
        Dipendente saved = this.dipendenteService.save(body);
        return new DipendenteResponseDTO(saved.getId());
    }

    //GET ALL
    @GetMapping
    public Page<Dipendente> getAllDipendenti(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String orderBy) {
        return this.dipendenteService.getAll(page, size, orderBy);
    }

    //GET BY ID
    @GetMapping("/{id}")
    public Dipendente getDipendenteById(@PathVariable long id) {
        return this.dipendenteService.findById(id);
    }

    //PUT
    @PutMapping("/{id}")
    public Dipendente updateDipendente(@PathVariable long id, @RequestBody DIpendenteUpdateDTO body) {
        return this.dipendenteService.findByIdAndUpdate(id, body);
    }

    //PATCH
    @PatchMapping("/{id}/email")
    public DipendenteResponseDTO updateEmail(@PathVariable long id, @RequestBody @Validated EmailUpdateDTO body, BindingResult validationResult) {

        if (validationResult.hasErrors()) {
            throw new BadRequestException("Email non valida");
        }

        return this.dipendenteService.findAndUpdateEmail(id, body.email());
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDipendente(@PathVariable long id) {
        this.dipendenteService.findByIdAndDelete(id);
    }
}

