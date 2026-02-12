package org.example.lister;

import com.sun.source.tree.Tree;
import org.example.entities.Show;
import org.example.observer.ShowObserver;

import java.util.*;

public class CinemaLister implements ShowObserver {

    private Map<String, TreeSet<Integer>> cache=new HashMap<>();



    @Override
    public void update(Show show) {
        String key=show.getMovieId()+"-"+show.getCinema().getCityId();
        cache.putIfAbsent(key,new TreeSet<>());
        cache.get(key).add(show.getCinema().getCinemaId());
    }

    public List<Integer> listCinemas(int movieId,int cityId){
        List<Integer> list=new ArrayList<>();
        TreeSet<Integer> set=cache.get(movieId+"-"+cityId);
        if(set!=null) list.addAll(set);
        return list;
    }

}
