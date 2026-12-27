package com.squareup.picasso;

import android.graphics.Bitmap;
public interface Cache {
    public static final Cache NONE = new Cache() {
        @Override
        public void clear() {
        }

        @Override
        public void clearKeyUri(String str) {
        }

        @Override
        public Bitmap get(String str) {
            return null;
        }

        @Override
        public int maxSize() {
            return 0;
        }

        @Override
        public void set(String str, Bitmap bitmap) {
        }

        @Override
        public int size() {
            return 0;
        }
    };

    void clear();

    void clearKeyUri(String str);

    Bitmap get(String str);

    int maxSize();

    void set(String str, Bitmap bitmap);

    int size();
}
