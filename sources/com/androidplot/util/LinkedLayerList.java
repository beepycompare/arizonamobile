package com.androidplot.util;

import java.util.LinkedList;
import java.util.List;
public class LinkedLayerList<Type> extends LinkedList<Type> implements Layerable<Type> {
    private LayerListOrganizer<Type> organizer = new LayerListOrganizer<>(this);

    @Override
    public boolean moveToTop(Type type) {
        return this.organizer.moveToTop(type);
    }

    @Override
    public boolean moveAbove(Type type, Type type2) {
        return this.organizer.moveAbove(type, type2);
    }

    @Override
    public boolean moveBeneath(Type type, Type type2) {
        return this.organizer.moveBeneath(type, type2);
    }

    @Override
    public boolean moveToBottom(Type type) {
        return this.organizer.moveToBottom(type);
    }

    @Override
    public boolean moveUp(Type type) {
        return this.organizer.moveUp(type);
    }

    @Override
    public boolean moveDown(Type type) {
        return this.organizer.moveDown(type);
    }

    @Override
    public List<Type> elements() {
        return this.organizer.elements();
    }

    public void addToBottom(Type type) {
        this.organizer.addToBottom(type);
    }

    public void addToTop(Type type) {
        this.organizer.addToTop(type);
    }
}
