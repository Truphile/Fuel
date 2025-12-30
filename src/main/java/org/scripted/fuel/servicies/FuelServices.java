package org.scripted.fuel.servicies;

import org.scripted.fuel.exceptions.FuelTypeException;
import org.scripted.fuel.data.models.Fuel;
import org.scripted.fuel.data.repositories.FuelRepository;
import org.scripted.fuel.data.repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuelServices {

 @Autowired
 private FuelRepository fuelRepository;
 @Autowired
 private TransactionRepository transactionRepository;

 public Fuel addFuel(Fuel fuel) {
     boolean fuelNameExists = fuelRepository.existsByFuelType(fuel.getFuelType());
     if (fuelNameExists) throw new FuelTypeException("Fuel type already exists");
     return fuelRepository.save(fuel);
 }

}
