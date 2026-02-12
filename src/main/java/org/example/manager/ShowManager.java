package org.example.manager;

import org.example.entities.Cinema;
import org.example.entities.Show;
import org.example.observer.ShowObserver;
import org.example.observer.ShowSubject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ShowManager implements ShowSubject {
    private List<ShowObserver> observers=new ArrayList<>();
    private HashMap<Integer, Show> cache=new HashMap<>();
    public Show addShow(int showId, int movieId, Cinema cinema,int screenIndex,long startTime,long endTime){
        Show show= new Show(showId,movieId,screenIndex,startTime,endTime,cinema);
        cache.put(showId,show);
        notifyAll(show);
        return show;
    }
   public  Show getShow(int showId){
        return cache.get(showId);
    }

    @Override
    public void addObserver(ShowObserver observer) {
        observers.add(observer);
    }

    @Override
    public void notifyAll(Show show) {
      for(ShowObserver observer: observers){
          observer.update(show);
      }
    }
}
