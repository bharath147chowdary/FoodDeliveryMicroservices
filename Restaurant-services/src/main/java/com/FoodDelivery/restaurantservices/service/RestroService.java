package com.FoodDelivery.restaurantservices.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.FoodDelivery.restaurantservices.Dao.IteamMenu;
import com.FoodDelivery.restaurantservices.Dao.Restaurant;
import com.FoodDelivery.restaurantservices.dtos.IteamMenuDto;
import com.FoodDelivery.restaurantservices.dtos.RequestRestaurantDto;
import com.FoodDelivery.restaurantservices.dtos.ResponceIteamMenuDto;
import com.FoodDelivery.restaurantservices.dtos.ResponceRestaurantDto;
import com.FoodDelivery.restaurantservices.repo.RestroRepository;

import jakarta.validation.Valid;

@Service
public class RestroService {
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RestroService.class);
	private RestroRepository restoRepo;
	RestroService(RestroRepository restoRepo){
		this.restoRepo=restoRepo;
	}

	public String addRestarent(@Valid RequestRestaurantDto resDto) {

		try {
			if (restoRepo.existsByRestaurantName(resDto.getRestarentName())) {
				throw new RuntimeException("Restaurant with the same name already exists");
			}
			Restaurant resto = new Restaurant(resDto.getRestarentName(), resDto.getLocation(),
					resDto.getRestarentPhone(), resDto.getRestarentEmail(), new ArrayList<>());

			// create items and attach to restaurant before saving so cascade persists them
			resDto.getIteamMenu().forEach(itemDto -> {
				IteamMenu item = new IteamMenu(itemDto.getIteamName(), itemDto.getIteamPrice());
				item.setRestaurant(resto);
				resto.getIteamMenu().add(item);
			});

			Restaurant saved = restoRepo.save(resto); // cascade persists items
			log.info("Saved restaurant id={}", saved.getId());
			return "Saved restaurant id" + saved.getId();
		} catch (RuntimeException e) {
			log.error(e.getMessage());
			throw new RuntimeException(e.getMessage());
		} catch (Error err) {
			log.error("Failed to add restaurant", err);
			throw new RuntimeException("Failed to add restaurant", err);
		}

	}

	public List<ResponceRestaurantDto> getAllRestarent() {
		List<ResponceRestaurantDto>  responceRequestList=new ArrayList<>();
		List<Restaurant> restoList= restoRepo.findAll();
		restoList.stream().forEach(resto->{
			List<ResponceIteamMenuDto> itemMenuDtos = resto.getIteamMenu().stream()
	                .map(item -> new ResponceIteamMenuDto(item.getIteamId(),item.getIteamName(), item.getIteamPrice()))
	                .collect(Collectors.toList());
			
			ResponceRestaurantDto dto=new ResponceRestaurantDto(resto.getId(),resto.getRestaurantName(),
					resto.getLocation(),resto.getRestaurantPhone(),
					resto.getRestaurantEmail(),itemMenuDtos);
			responceRequestList.add(dto);
		});
		return responceRequestList;
	}

	public ResponceRestaurantDto getRestarentById(Long restroId) {
		// Find the restaurant by id and map to RequestRestaurantDto if present
		Optional<Restaurant> opt = restoRepo.findById(restroId);
		if (opt.isEmpty()) {
			 throw new RuntimeException("Restaurant not found");
		}
		Restaurant restro = opt.get();
		List<ResponceIteamMenuDto> itemMenuDtos = restro.getIteamMenu().stream()
		        .map(item -> new ResponceIteamMenuDto(item.getIteamId(),item.getIteamName(), item.getIteamPrice()))
		        .collect(Collectors.toList());
		
		return new ResponceRestaurantDto(restro.getId(),restro.getRestaurantName(),
				restro.getLocation(),restro.getRestaurantPhone(),
				restro.getRestaurantEmail(),itemMenuDtos);
	}

	public String deleteRestarentById(Long restroId) {
		try {
			if (!restoRepo.existsById(restroId)) {
				throw new RuntimeException("Restaurant not found");
			}
			restoRepo.deleteById(restroId);
			return "Restaurant deleted successfully";
		} catch (RuntimeException e) {
			log.error(e.getMessage());
			throw new RuntimeException(e.getMessage());
		} catch (Error err) {
			log.error("Failed to delete restaurant", err);
			throw new RuntimeException("Failed to delete restaurant", err);
		}
	}

	public ResponceRestaurantDto getRestarentByName(String restroName) {
		
		Restaurant res=restoRepo.findByRestaurantName(restroName);
		if(res!=null) {
			List<ResponceIteamMenuDto> itemMenuDtos = res.getIteamMenu().stream()
			        .map(item -> new ResponceIteamMenuDto(item.getIteamId(),item.getIteamName(), item.getIteamPrice()))
			        .collect(Collectors.toList());
			
			return new ResponceRestaurantDto(res.getId(),res.getRestaurantName(),
					res.getLocation(),res.getRestaurantPhone(),
					res.getRestaurantEmail(),itemMenuDtos);
		}
		else {
			throw new RuntimeException("Restaurant not found");
		}	
	}

}