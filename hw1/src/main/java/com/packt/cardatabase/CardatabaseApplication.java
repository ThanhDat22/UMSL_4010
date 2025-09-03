package com.packt.cardatabase;

import java.time.LocalDate;
import java.util.Arrays;

import com.packt.cardatabase.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CardatabaseApplication implements CommandLineRunner {
	private static final Logger logger = LoggerFactory.getLogger(CardatabaseApplication.class);

	private final CarRepository repository;
	private final OwnerRepository orepository;
	private final PetRepository petrepository;

	public CardatabaseApplication(CarRepository repository, OwnerRepository orepository, PetRepository petrepository) {
		this.repository = repository;
		this.orepository = orepository;
		this.petrepository = petrepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(CardatabaseApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Add owner objects and save these to db
		Owner owner1 = new Owner("John" , "Johnson");
		Owner owner2 = new Owner("Mary" , "Robinson");
		Owner owner3 = new Owner("ThanhDat" , "Nguyen");
		Owner owner4 = new Owner("Chile" , "Nguyen");
		Owner owner5 = new Owner("ThanhDuc" , "Nguyen");
		Owner owner6 = new Owner("Ann" , "Nguyen");
		Owner owner7 = new Owner("Brian" , "Thai");
		Owner owner8 = new Owner("Celine" , "Dion");
		Owner owner9 = new Owner("Godric" , "Gryffindor");
		Owner owner10 = new Owner("Helga" , "Hufflepuff");
		Owner owner11 = new Owner("Rowena" , "Ravenclaw");
		Owner owner12 = new Owner("Salazar" , "Slytherin");
		Owner owner13 = new Owner("Hue" , "Nguyen");


		orepository.saveAll(Arrays.asList(owner1, owner2, owner3, owner4, owner5, owner6, owner7, owner8, owner9, owner10, owner11, owner12, owner13));
			
		repository.save(new Car("Ford", "Mustang", "Red", "ADF-1121", 2023, 59000, owner1));
		repository.save(new Car("Nissan", "Leaf", "White", "SSJ-3002", 2020, 29000, owner2));
		repository.save(new Car("Toyota", "Prius", "Silver", "KKO-0212", 2022, 39000, owner2));
		repository.save(new Car("Honda", "Accord", "White", "MO0-0212", 2015, 25000, owner13));
		repository.save(new Car("Honda", "Pilot", "Silver", "VA0-F5M", 2015, 21000, owner3));
		repository.save(new Car("Cadillac", "Celestiq", "Navy Blue", "MO1-Y23", 2020, 29000, owner4));
		repository.save(new Car("Porsche", "Cayenne", "White", "VA0-F8M", 2024, 41000, owner5 ));
		repository.save(new Car("Cayenne", "Coupe", "Blac", "MA0-F8N", 2020, 42000, owner6));
		repository.save(new Car("Audi", "A6", "Yellow", "AL3-0021", 2019, 56000, owner7));
		repository.save(new Car("Jeep", "Grand Cherokee", "Blue", "MOO-4632", 2020, 56000, owner8));
		repository.save(new Car("Jeep", "Wrangler", "Yellow", "MOO-6632", 2020, 46000, owner9));
		repository.save(new Car("Honda", "SUV", "White", "VAO-K45", 2020, 32000, owner10));
		repository.save(new Car("Jeep", "CJ", "Silver", "FL0-456", 2012, 25000, owner11));
		repository.save(new Car("Toyota", "RAV4", "Navy", "MTM-4567", 2024, 41000, owner12));
		repository.save(new Car("BMW", "Series", "Black", "WA0-723", 2019, 56000, owner13));

		// Insert Pet
		petrepository.save(new Pet("Tui", "Fish", LocalDate.of(2023,02,02), owner1));
		petrepository.save(new Pet("La", "Fish", LocalDate.of(2022,01,19), owner2));
		petrepository.save(new Pet("Appa", "Sky bison", LocalDate.of(1984,10,31), owner3));
		petrepository.save(new Pet("Fawkes", "Phoenix", LocalDate.of(2020,3,25), owner4));
		petrepository.save(new Pet("Hedwig", "Owl", LocalDate.of(2022,4,15), owner5));
		petrepository.save(new Pet("Buckbeak", "Hippogriff", LocalDate.of(1999,6,5), owner6));
		petrepository.save(new Pet("Fang", "Dog", LocalDate.of(2020,3,25), owner7));
		petrepository.save(new Pet("Crookshanks", "Cat", LocalDate.of(1998,8,25), owner8));
		petrepository.save(new Pet("Toads", "Frog", LocalDate.of(2022,9,6), owner9));
		petrepository.save(new Pet("Daisy", "Beagle", LocalDate.of(2023,11,12), owner10));
		petrepository.save(new Pet("Mula", "Cat", LocalDate.of(2024,12,28), owner11));
		petrepository.save(new Pet("Baobei", "Dog", LocalDate.of(2020,1,1), owner12));
		petrepository.save(new Pet("Baibai", "Dog", LocalDate.of(2022,3,25), owner13));
		petrepository.save(new Pet("Bi", "Cat", LocalDate.of(2021,3,25), owner13));
		petrepository.save(new Pet("Mi", "Cat", LocalDate.of(2020,3,25), owner2));
		petrepository.save(new Pet("Kafei", "Dog", LocalDate.of(2022,3,17), owner3));


		
		// Fetch all cars and log to console
		for (Car car : repository.findAll()) {
			logger.info("brand: {}, model: {}", car.getBrand(), car.getModel());
		}

		// Fetch all pets and log to console
		for (Pet pet : petrepository.findAll()) {
			logger.info("Pet name: {}, species: {}", pet.getName(), pet.getSpecies());
		}
	}
}
