package vincenzomanfredi.u5d10.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vincenzomanfredi.u5d10.entities.Viaggio;
import vincenzomanfredi.u5d10.exceptions.ValidationException;
import vincenzomanfredi.u5d10.payloads.ViaggioDTO;
import vincenzomanfredi.u5d10.payloads.ViaggioUpdateDTO;
import vincenzomanfredi.u5d10.services.ViaggioService;

import java.util.List;

@RestController
@RequestMapping("/viaggi")
public class ViaggioController {

    @Autowired
    private ViaggioService viaggioService;

    //GET ALL
    @GetMapping
    public Page<Viaggio> getAllViaggi(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String orderBy) {
        return this.viaggioService.getAll(page, size, orderBy);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Viaggio getViaggioById(@PathVariable long id) {
        return viaggioService.findById(id);
    }

    // POST
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // Restituisce 201 Created invece di 200 OK
    public Viaggio save(@RequestBody @Validated ViaggioDTO body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            List<String> errorsList = validationResult.getFieldErrors().stream()
                    .map(fieldError -> fieldError.getDefaultMessage())
                    .toList();
            throw new ValidationException(errorsList);
        }
        return viaggioService.save(body);
    }

    //PUT
    @PutMapping("/{id}")
    public Viaggio updateViaggio(@PathVariable long id, @RequestBody @Valid ViaggioUpdateDTO body) {
        return this.viaggioService.findByIdAndUpdate(id, body);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteViaggio(@PathVariable long id) {
        viaggioService.findByIdAndDelete(id);
    }
}
