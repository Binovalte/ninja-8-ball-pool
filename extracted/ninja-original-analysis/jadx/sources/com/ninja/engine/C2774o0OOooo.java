package com.ninja.engine;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.o0OOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2774o0OOooo implements BF, DF {
    public static final C2774o0OOooo OooO00o = new C2774o0OOooo();

    @Override // com.ninja.engine.DF
    public void OooO00o(Object obj, C2046lK c2046lK) {
        c2046lK.OooOO0O(obj.toString());
    }

    @Override // com.ninja.engine.BF
    public Object OooO0O0(String str, AtomicInteger atomicInteger, C3278oO0O0Oo0 c3278oO0O0Oo0) {
        Boolean bool = str.substring(atomicInteger.get()).startsWith("true") ? Boolean.TRUE : Boolean.FALSE;
        atomicInteger.addAndGet((bool == Boolean.TRUE ? 4 : 5) - 1);
        return bool;
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0OO() {
        return true;
    }

    @Override // com.ninja.engine.BF
    public boolean OooO0Oo(String str) {
        return str.startsWith("true") || str.startsWith("false");
    }

    @Override // com.ninja.engine.DF
    public boolean OooO0o0(Object obj) {
        return Boolean.class.isInstance(obj);
    }

    public String toString() {
        return InterfaceC1967kC.OooO0O0.OooO0o;
    }
}
