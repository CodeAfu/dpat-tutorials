package com.ias.statepattern.strategy.algorithms;

import com.ias.statepattern.strategy.SortingStrategy;

import java.util.List;

public class QuickSort<T extends Comparable<T>> implements SortingStrategy<T> {

    @Override
    public List<T> run(List<T> list) {
        quickSort(list, 0, list.size() - 1);
        return list;
    }

    private void quickSort(List<T> list, int low, int high) {
        if (low < high) {
            int pivotIdx = partition(list, low, high);
            quickSort(list, low, pivotIdx - 1);
            quickSort(list, pivotIdx + 1, high);
        }
    }

    private int partition(List<T> list, int low, int high) {
        T pivot = list.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).compareTo(pivot) <= 0) {
                i++;
                swap(list, i, j);
            }
        }

        swap(list, i + 1, high);
        return i + 1;
    }

    private void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
