package ca.tetervak.cardata.repository;

import ca.tetervak.cardata.domain.Owner;
import org.springframework.data.repository.CrudRepository;

public interface OwnerRepository extends CrudRepository<Owner, Long> {
}
