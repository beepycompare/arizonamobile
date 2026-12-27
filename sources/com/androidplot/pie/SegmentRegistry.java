package com.androidplot.pie;

import com.androidplot.SeriesRegistry;
public class SegmentRegistry extends SeriesRegistry<SegmentBundle, Segment, SegmentFormatter> {
    @Override
    public SegmentBundle newSeriesBundle(Segment segment, SegmentFormatter segmentFormatter) {
        return new SegmentBundle(segment, segmentFormatter);
    }
}
