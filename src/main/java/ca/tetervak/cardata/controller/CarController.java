package ca.tetervak.cardata.controller;

import ca.tetervak.cardata.domain.Car;
import ca.tetervak.cardata.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class CarController {
	private final CarRepository repository;

	public CarController(CarRepository repository) {
		this.repository = repository;
	}

	@GetMapping("/cars")
	public Iterable<Car> getCars() {
		return repository.findAll();
	}

	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/cars/{id}")
	public void deleteCar(@PathVariable Long id) {
		repository.deleteById(id);
	}
}
