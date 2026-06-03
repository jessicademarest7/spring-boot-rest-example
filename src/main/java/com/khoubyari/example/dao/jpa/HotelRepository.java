package com.khoubyari.example.dao.jpa;

import com.khoubyari.example.domain.Hotel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;

public interface HotelRepository extends PagingAndSortingRepository<Hotel, Long>, CrudRepository<Hotel, Long> {
    Hotel findHotelByCity(String city);
    Page<Hotel> findAll(Pageable pageable);
}
