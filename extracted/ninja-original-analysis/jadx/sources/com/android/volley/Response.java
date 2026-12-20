package com.android.volley;

import com.ninja.engine.InterfaceC0711Ka;

/* JADX INFO: loaded from: classes.dex */
public class Response<T> {

    @InterfaceC0711Ka
    public final Cache.Entry cacheEntry;

    @InterfaceC0711Ka
    public final VolleyError error;
    public boolean intermediate;

    @InterfaceC0711Ka
    public final T result;

    public interface ErrorListener {
        void onErrorResponse(VolleyError volleyError);
    }

    public interface Listener<T> {
        void onResponse(T t);
    }

    private Response(VolleyError volleyError) {
        this.intermediate = false;
        this.result = null;
        this.cacheEntry = null;
        this.error = volleyError;
    }

    public static <T> Response<T> error(VolleyError volleyError) {
        return new Response<>(volleyError);
    }

    public static <T> Response<T> success(@InterfaceC0711Ka T t, @InterfaceC0711Ka Cache.Entry entry) {
        return new Response<>(t, entry);
    }

    public boolean isSuccess() {
        return this.error == null;
    }

    private Response(@InterfaceC0711Ka T t, @InterfaceC0711Ka Cache.Entry entry) {
        this.intermediate = false;
        this.result = t;
        this.cacheEntry = entry;
        this.error = null;
    }
}
