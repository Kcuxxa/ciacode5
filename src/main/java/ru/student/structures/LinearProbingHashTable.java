package ru.student.structures;

import java.util.Objects;

public class LinearProbingHashTable<K, V> {
    private Object[] keys;
    private Object[] values;

    private int size;

    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.7;

    public LinearProbingHashTable() {
        keys = new Object[INITIAL_CAPACITY];
        values = new Object[INITIAL_CAPACITY];
        size = 0;
    }

    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException(
                    "Ключ не может быть null"
            );
        }
        if ((double) (size + 1) / keys.length > LOAD_FACTOR
                && !containsKey(key)) {
            resize();
        }

        int index = hash(key);

        while (keys[index] != null) {
            if (keys[index].equals(key)) {
                values[index] = value;
                return;
            }

            index = (index + 1) % keys.length;
        }
        keys[index] = key;
        values[index] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    public V get(K key) {
        if (key == null) {
            return null;
        }

        int index = hash(key);

        while (keys[index] != null) {
            if (keys[index].equals(key)) {
                return (V) values[index];
            }

            index = (index + 1) % keys.length;
        } return null;
    }

    public boolean containsKey(K key) {
        if (key == null) {
            return false;
        }

        int index = hash(key);

        while (keys[index] != null) {
            if (keys[index].equals(key)) {
                return true;
            }

            index = (index + 1) % keys.length;
        } return false;
    }

    private int hash(K key) {
        return Math.floorMod(
                Objects.hashCode(key),
                keys.length
        );
    }

    private void resize() {
        Object[] oldKeys = keys;
        Object[] oldValues = values;

        keys = new Object[oldKeys.length * 2];
        values = new Object[oldValues.length * 2];

        size = 0;

        for (int i = 0; i < oldKeys.length; i++) {
            if (oldKeys[i] != null) {
                @SuppressWarnings("unchecked")
                K key = (K) oldKeys[i];

                @SuppressWarnings("unchecked")
                V value = (V) oldValues[i];

                put(key, value);
            }
        }
    }
    public int size() {
        return size;
    }
    public int getCapacity() {
        return keys.length;
    }
}
