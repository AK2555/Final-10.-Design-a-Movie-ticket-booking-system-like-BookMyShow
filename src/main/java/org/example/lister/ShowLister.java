package org.example.lister;

import org.example.entities.Show;
import org.example.observer.ShowObserver;

import java.util.*;

public class ShowLister implements ShowObserver {


    private Map<String, List<Show>> cache=new HashMap<>();


    public List<Integer> listShows(int movieId,int cinemaId){
        List<Integer> list=new ArrayList<>();
        List<Show> set=cache.get(movieId+"-"+cinemaId);
        if(set!=null){
            Collections.sort(set,(a,b)-> a.getStartTime()!=b.getEndTime()?
                    Long.compare(b.getStartTime(),(a.getStartTime())):
                    a.getShowId()-b.getShowId());
            for(Show show: set){
                list.add(show.getShowId());
            }
        }
        return list;
    }

    @Override
    public void update(Show show) {
        String key= show.getMovieId()+"-"+show.getCinema().getCinemaId();
        cache.putIfAbsent(key,new ArrayList<>());
        cache.get(key).add(show);
    }
}
