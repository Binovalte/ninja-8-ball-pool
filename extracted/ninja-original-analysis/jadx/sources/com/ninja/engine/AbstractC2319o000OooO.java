package com.ninja.engine;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.ninja.engine.o000OooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2319o000OooO<I, O> {

    /* JADX INFO: renamed from: com.ninja.engine.o000OooO$OooO00o */
    public static final class OooO00o<T> {
        public final T OooO00o;

        public OooO00o(T t) {
            this.OooO00o = t;
        }

        public final T OooO00o() {
            return this.OooO00o;
        }
    }

    @InterfaceC1993ka
    public abstract Intent OooO00o(@InterfaceC1993ka Context context, I i);

    @InterfaceC0687Ja
    public OooO00o<O> OooO0O0(@InterfaceC1993ka Context context, I i) {
        C4897ooooo0.OooOOOo(context, "context");
        return null;
    }

    public abstract O OooO0OO(int i, @InterfaceC0687Ja Intent intent);
}
