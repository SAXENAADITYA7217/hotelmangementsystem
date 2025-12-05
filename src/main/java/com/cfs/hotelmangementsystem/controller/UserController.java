package com.cfs.hotelmangementsystem.controller;

import com.cfs.hotelmangementsystem.model.Hotel;
import com.cfs.hotelmangementsystem.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1")
public class UserController {

    @Autowired
    private HotelService hotelService;



    @PostMapping("/addHotel")
    public Hotel addUser(@RequestBody Hotel hotel){
        return hotelService.addHotel(hotel);
    }
    @GetMapping("/getAllHotel")
    public List<Hotel> getAllHotel(){
       return hotelService.getAllHotel();
    }

    @GetMapping("/hotel/{id}")
    public Hotel getHotel(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @DeleteMapping("/hotel/{id}")
    public String deleteHotel(@PathVariable Long id){
        return hotelService.deleteHotel(id);
    }
    @PutMapping("/hotel/{id}")
    public Hotel editHotel(@PathVariable Long id, @RequestBody Hotel hotel){
        return hotelService.editHotel(id,hotel);
    }
    @PostMapping("/addAllHotel")
    public List<Hotel> addAllHotel(@RequestBody List<Hotel> hotelList){
        return hotelService.addAllHotel(hotelList);
    }
}


