package org.scripted.fuel.data.repositories;

import org.scripted.fuel.data.models.Fuel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuelRepository extends MongoRepository<Fuel, String> {


    boolean existsByFuelType(String fuelType);
}
