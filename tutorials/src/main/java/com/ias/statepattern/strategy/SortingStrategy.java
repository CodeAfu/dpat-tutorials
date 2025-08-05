package com.ias.statepattern.strategy;

import java.util.List;

public interface SortingStrategy<T extends Comparable<T>> {
    List<T> run(List<T> list);
}
