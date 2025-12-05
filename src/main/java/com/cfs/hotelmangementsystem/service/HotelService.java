package com.cfs.hotelmangementsystem.service;

import com.cfs.hotelmangementsystem.model.Hotel;
import com.cfs.hotelmangementsystem.repo.HotelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelRepo hotelRepo;

    public List<Hotel> getAllHotel() {
        return hotelRepo.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public Hotel addHotel(Hotel hotel){
        return hotelRepo.save(hotel);
    }
    public String deleteHotel(Long id){
        hotelRepo.deleteById(id);
        return "hotel delete successfully";
    }

    public Hotel getHotelById(Long id) {
        return hotelRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }

    public Hotel editHotel(Long id, Hotel hotel){
        Hotel newHotel = hotelRepo.findById(id).orElse(null);
        if(hotel==null){
            return null;
        }
        newHotel.setTitle(hotel.getTitle());
        newHotel.setImageUrl(hotel.getImageUrl());
        newHotel.setAddress(hotel.getAddress());
        newHotel.setCountry(hotel.getCountry());
        newHotel.setPrice(hotel.getPrice());
        newHotel.setDescription(hotel.getDescription());
         return  hotelRepo.save(newHotel);


    }

    public List<Hotel> addAllHotel(List<Hotel> hotelList){
        return hotelRepo.saveAll(hotelList);
    }

}
