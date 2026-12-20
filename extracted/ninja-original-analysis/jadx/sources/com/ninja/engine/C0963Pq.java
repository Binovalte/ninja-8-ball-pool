package com.ninja.engine;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Pq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0963Pq implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final List<InterfaceC4563ooOOOoo0> OooO0O0;
    public final boolean OooO0OO;

    public C0963Pq(String str, List<InterfaceC4563ooOOOoo0> list, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = list;
        this.OooO0OO = z;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        return new C3254oO00ooOO(c1937k, abstractC2699o0OO00oo, this);
    }

    public List<InterfaceC4563ooOOOoo0> OooO0O0() {
        return this.OooO0O0;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.OooO00o + "' Shapes: " + Arrays.toString(this.OooO0O0.toArray()) + '}';
    }
}
