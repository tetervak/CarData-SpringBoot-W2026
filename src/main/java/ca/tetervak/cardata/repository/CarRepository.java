package ca.tetervak.cardata.repository;

import ca.tetervak.cardata.domain.Car;
import org.springframework.data.repository.CrudRepository;

public interface CarRepository extends CrudRepository<Car, Long> {
}
