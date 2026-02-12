package org.example.observer;

import org.example.entities.Show;

public interface ShowSubject {
    void addObserver(ShowObserver observer);
    void notifyAll(Show show);
}
