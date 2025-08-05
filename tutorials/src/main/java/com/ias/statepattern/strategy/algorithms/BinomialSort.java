package com.ias.statepattern.strategy.algorithms;

import com.ias.statepattern.strategy.SortingStrategy;

import java.util.List;

public class BinomialSort<T extends Comparable<T>> implements SortingStrategy<T> {

    @Override
    public List<T> run(List<T> list) {
        for (int i = 1; i < list.size(); i++) {
            T key = list.get(i);
            int insertIdx = binarySearch(list, key, 0, i - 1);

            // Shift elements to the right
            for (int j = i - 1; j >= insertIdx; j--) {
                list.set(j + 1, list.get(j));
            }

            list.set(insertIdx, key);
        }

        return list;
    }

    private int binarySearch(List<T> list, T key, int low, int high) {
        while (low <= high) {
            int mid = (low + high) / 2;
            if (key.compareTo(list.get(mid)) < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
