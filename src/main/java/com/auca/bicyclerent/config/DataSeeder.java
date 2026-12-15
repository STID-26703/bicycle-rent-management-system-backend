package com.auca.bicyclerent.config;

import com.auca.bicyclerent.entity.Accessory;
import com.auca.bicyclerent.entity.Bicycle;
import com.auca.bicyclerent.entity.Rack;
import com.auca.bicyclerent.repository.AccessoryRepository;
import com.auca.bicyclerent.repository.BicycleRepository;
import com.auca.bicyclerent.repository.RackRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(RackRepository rackRepository,
                               AccessoryRepository accessoryRepository,
                               BicycleRepository bicycleRepository) {
        return args -> {
            if (rackRepository.count() == 0) {
                rackRepository.saveAll(List.of(
                        new Rack(1, "North Rack"),
                        new Rack(2, "Central Rack"),
                        new Rack(3, "South Rack")
                ))
                .forEach(rack -> rackRepository.flush());
            }

            if (accessoryRepository.count() == 0) {
                accessoryRepository.saveAll(List.of(
                        new Accessory("Helmet"),
                        new Accessory("Bike Lock"),
                        new Accessory("Basket")
                ))
                .forEach(accessory -> accessoryRepository.flush());
            }

            if (bicycleRepository.count() == 0) {
                List<Rack> racks = rackRepository.findAll();
                List<Accessory> accessories = accessoryRepository.findAll();

                Bicycle mountain = new Bicycle("Trek", "Marlin 6", "BIKE-001", racks.get(0));
                if (!accessories.isEmpty()) {
                    mountain.setAccessories(List.of(accessories.get(0)));
                }

                Bicycle city = new Bicycle("Giant", "Escape 3", "BIKE-002", racks.get(1));
                if (accessories.size() > 1) {
                    city.setAccessories(List.of(accessories.get(1)));
                }

                Bicycle road = new Bicycle("Specialized", "Allez", "BIKE-003", racks.get(2));

                bicycleRepository.saveAll(List.of(mountain, city, road));
            }
        };
    }
}
