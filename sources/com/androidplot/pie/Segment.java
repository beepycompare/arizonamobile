package com.androidplot.pie;

import com.androidplot.Series;
public class Segment implements Series {
    private String title;
    private Number value;

    public Segment(String str, Number number) {
        this.title = str;
        setValue(number);
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public Number getValue() {
        return this.value;
    }

    public void setValue(Number number) {
        this.value = number;
    }
}
