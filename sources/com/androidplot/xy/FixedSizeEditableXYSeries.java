package com.androidplot.xy;

import com.androidplot.util.FastNumber;
import java.util.ArrayList;
import java.util.List;
public class FixedSizeEditableXYSeries implements EditableXYSeries {
    private String title;
    private List<FastNumber> xVals = new ArrayList();
    private List<FastNumber> yVals = new ArrayList();

    public FixedSizeEditableXYSeries(String str, int i) {
        setTitle(str);
        resize(i);
    }

    @Override
    public void setX(Number number, int i) {
        this.xVals.set(i, FastNumber.orNull(number));
    }

    @Override
    public void setY(Number number, int i) {
        this.yVals.set(i, FastNumber.orNull(number));
    }

    @Override
    public void resize(int i) {
        resize(this.xVals, i);
        resize(this.yVals, i);
    }

    protected void resize(List list, int i) {
        if (i > list.size()) {
            while (list.size() < i) {
                list.add(null);
            }
        } else if (i < list.size()) {
            while (list.size() > i) {
                list.remove(list.size() - 1);
            }
        }
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override
    public int size() {
        return this.xVals.size();
    }

    @Override
    public Number getX(int i) {
        return this.xVals.get(i);
    }

    @Override
    public Number getY(int i) {
        return this.yVals.get(i);
    }
}
