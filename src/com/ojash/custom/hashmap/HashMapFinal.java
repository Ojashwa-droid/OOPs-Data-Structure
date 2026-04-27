package com.ojash.custom.hashmap;

import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapFinal<K, V> {
    private ArrayList<LinkedList<Entity<K, V>>> list;

    private int size = 0;
    private final float loadFactor = 0.5f;

    public HashMapFinal() {
        this.list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            list.add(new LinkedList<>());
        }
    }

    public void put(K key, V value) {
        int hash = Math.abs(key.hashCode() % list.size());
        LinkedList<Entity<K, V>> entities = list.get(hash);

        for (Entity<K, V> entity : entities) {
            if (entity.key.equals(key)) {
                entity.value = value;
                return;
            }
        }

        if ((float) size / list.size() > loadFactor) {
            reHash();
        }
        entities.add(new Entity<>(key, value));
        size++;
    }


    private void reHash() {
        System.out.println("Rehashing...");

        ArrayList<LinkedList<Entity<K, V>>> oldList = list;
        list = new ArrayList<>();

        size = 0;

        for (int i = 0; i < oldList.size() * 2; i++) {
            list.add(new LinkedList<>());
        }

        for (LinkedList<Entity<K, V>> entityList : oldList) {
            for (Entity<K, V> entity : entityList) {
                put(entity.key, entity.value);
            }
        }
    }

    public V get(K key) {
        int hash = Math.abs(key.hashCode() % list.size());
        LinkedList<Entity<K, V>> entities = list.get(hash);

        for (Entity<K, V> entity : entities) {
            if (entity.key.equals(key)) {
                return entity.value;
            }
        }
        return null;
    }

    public void remove(K key) {
        int hash = Math.abs(key.hashCode() % list.size());
        LinkedList<Entity<K, V>> entities = list.get(hash);

        Entity<K, V> targetEntity = null;
        for (Entity<K, V> entity : entities) {
            if (entity.key.equals(key)) {
                targetEntity = entity;
            }
        }
        entities.remove(targetEntity);
        size--;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");

        for (LinkedList<Entity<K, V>> entityList : list) {
            for (Entity<K, V> entity : entityList) {
                stringBuilder.append(entity.key.toString() + " = ");
                stringBuilder.append(entity.value.toString() + ",");
            }
        }


        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static class Entity<K, V> {
        K key;
        V value;

        public Entity(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
