package com.packt.cardatabase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.packt.cardatabase.domain.Car;
import com.packt.cardatabase.domain.CarRepository;


@RestController
@RequestMapping("/cars")
public class CarController {
	private final CarRepository repository;

	@Autowired
	public CarController(CarRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public Iterable<Car> getCars() {
		return repository.findAll();
	}

	@PostMapping
	public void addCar(@RequestBody Car car) {
		repository.save(car);
	}

	@PutMapping("/{id}")
	public Car updateCar(@RequestBody Car car) {
		return repository.save(car);
	}

	@DeleteMapping("/{id}")
	public void deleteCar(@PathVariable Long id) {
		repository.deleteById(id);
	}
}
