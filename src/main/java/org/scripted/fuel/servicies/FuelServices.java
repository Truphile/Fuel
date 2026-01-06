package org.scripted.fuel.servicies;

import jakarta.validation.Valid;
import org.scripted.fuel.dtos.requests.FuelRequest;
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

 public Fuel addFuel(FuelRequest requests) {
     boolean fuelNameExists = fuelRepository.existsByFuelType(requests.getFuelType());
     if (fuelNameExists) throw new FuelTypeException("Fuel type already exists");
     Fuel fuels = new Fuel();
     fuels.setFuelType(requests.getFuelType());
     fuels.setQuantity(requests.getQuantity());
     fuels.setPrice(requests.getPrice());
     return fuelRepository.save(fuels);
 }


    public Fuel getAvailableFuel(@Valid FuelRequest fuelRequest) {
     if (fuelRepository.existsByFuelType(fuelRequest.getFuelType())) {
         throw new FuelTypeException("Fuel type not found");
     }
     return fuelRepository.findByFuelType(fuelRequest.getFuelType());
     
    }

    public Fuel updateFuel(@Valid FuelRequest fuelRequest) {
     Fuel existingFuel = fuelRepository.findByFuelType(fuelRequest.getFuelType());
     if  (existingFuel == null) {
         throw new FuelTypeException("Fuel type not found");
     }
         existingFuel.setQuantity(fuelRequest.getQuantity());
         existingFuel.setPrice(fuelRequest.getPrice());

     return fuelRepository.save(existingFuel);

    }

    public Fuel restockFuel(@Valid FuelRequest fuelRequest) {
     Fuel tankQuantity = fuelRepository.findByFuelType(fuelRequest.getFuelType());
     if (tankQuantity == null) {
         throw new FuelTypeException("Cannot restock fuel" + fuelRequest.getFuelType() + " because it does not exist");
     }
     double CurrentQuantity = tankQuantity.getQuantity();
     double quantityToAdd = fuelRequest.getQuantity();
     double newQuantity = CurrentQuantity + quantityToAdd;

     tankQuantity.setQuantity((int) newQuantity);

     return fuelRepository.save(tankQuantity);

    }


}

