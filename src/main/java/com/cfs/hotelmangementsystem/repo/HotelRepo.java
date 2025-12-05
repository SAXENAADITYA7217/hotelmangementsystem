package com.cfs.hotelmangementsystem.repo;

import com.cfs.hotelmangementsystem.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepo extends JpaRepository<Hotel,Long> {
}
