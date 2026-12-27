package com.squareup.picasso;
public interface Callback {

    public static class EmptyCallback implements Callback {
        @Override
        public void onError(Exception exc) {
        }

        @Override
        public void onSuccess() {
        }
    }

    void onError(Exception exc);

    void onSuccess();
}
