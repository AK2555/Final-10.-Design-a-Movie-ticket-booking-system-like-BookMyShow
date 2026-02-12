package org.example.manager;

import org.example.entities.Cinema;

import java.util.HashMap;
import java.util.Map;

public class CinemaManager {
    private Map<Integer, Cinema> cache=new HashMap<>();
    public void addCinema(int cinemaId,int cityId,int screenCount,int screenRow,int screenColumn){
        Cinema cinema=new Cinema(cinemaId,cityId,screenCount,screenRow,screenColumn);
        cache.put(cinemaId,cinema);
    }
    public Cinema getCinema(int cinemaId){
        return cache.get(cinemaId);
    }
}
