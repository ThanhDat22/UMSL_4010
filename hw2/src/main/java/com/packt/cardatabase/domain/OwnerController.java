package com.packt.cardatabase.domain;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/owners")
@CrossOrigin
public class OwnerController {
    private final OwnerRepository ownerRepository;

    @Autowired
    public OwnerController(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @GetMapping
    public Iterable<Owner> getOwners() {
        return ownerRepository.findAll();
    }

    @PostMapping
    public void addOwner( @RequestBody Owner owner) {
        ownerRepository.save(owner);

    }

    @PutMapping("/{id}")
    public void updateOwner(@RequestBody Owner owner) {
        ownerRepository.save(owner);
    }

    @DeleteMapping("/{id}")
    public void deleteOwner(@PathVariable Long id) {
        ownerRepository.deleteById(id);
    }

}
