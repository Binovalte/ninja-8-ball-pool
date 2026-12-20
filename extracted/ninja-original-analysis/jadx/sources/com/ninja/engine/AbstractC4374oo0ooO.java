package com.ninja.engine;

import com.ninja.engine.InterfaceC5365vg;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4374oo0ooO<T extends InterfaceC5365vg> {
    public static final int OooO0O0 = 20;
    public final Queue<T> OooO00o = C1465dF.OooO0oO(20);

    public abstract T OooO00o();

    public T OooO0O0() {
        T tPoll = this.OooO00o.poll();
        return tPoll == null ? (T) OooO00o() : tPoll;
    }

    public void OooO0OO(T t) {
        if (this.OooO00o.size() < 20) {
            this.OooO00o.offer(t);
        }
    }
}
