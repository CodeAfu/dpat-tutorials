package com.ias.statepattern.strategy;

import java.util.List;

public class SortHandler<T extends Comparable<T>> {
    SortingStrategy<T> strategy;
    
    public SortHandler() {}

    public List<T> sort(List<T> list) {
        return strategy.run(list);
    }
    
    public void setStrategy(SortingStrategy<T> strategy) {
        this.strategy = strategy;
    }

}
