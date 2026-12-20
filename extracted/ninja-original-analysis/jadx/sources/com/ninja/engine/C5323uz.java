package com.ninja.engine;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.ninja.engine.uz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5323uz<T> {
    public final int OooO00o;
    public final SparseArray<OooO00o<T>> OooO0O0 = new SparseArray<>(10);
    public OooO00o<T> OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.uz$OooO00o */
    public static class OooO00o<T> {
        public final T[] OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public OooO00o<T> OooO0Oo;

        public OooO00o(@InterfaceC1485da Class<T> cls, int i) {
            this.OooO00o = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        }

        public boolean OooO00o(int i) {
            int i2 = this.OooO0O0;
            return i2 <= i && i < i2 + this.OooO0OO;
        }

        public T OooO0O0(int i) {
            return this.OooO00o[i - this.OooO0O0];
        }
    }

    public C5323uz(int i) {
        this.OooO00o = i;
    }

    public OooO00o<T> OooO00o(OooO00o<T> oooO00o) {
        int iIndexOfKey = this.OooO0O0.indexOfKey(oooO00o.OooO0O0);
        if (iIndexOfKey < 0) {
            this.OooO0O0.put(oooO00o.OooO0O0, oooO00o);
            return null;
        }
        OooO00o<T> oooO00oValueAt = this.OooO0O0.valueAt(iIndexOfKey);
        this.OooO0O0.setValueAt(iIndexOfKey, oooO00o);
        if (this.OooO0OO == oooO00oValueAt) {
            this.OooO0OO = oooO00o;
        }
        return oooO00oValueAt;
    }

    public void OooO0O0() {
        this.OooO0O0.clear();
    }

    public OooO00o<T> OooO0OO(int i) {
        if (i < 0 || i >= this.OooO0O0.size()) {
            return null;
        }
        return this.OooO0O0.valueAt(i);
    }

    public T OooO0Oo(int i) {
        OooO00o<T> oooO00o = this.OooO0OO;
        if (oooO00o == null || !oooO00o.OooO00o(i)) {
            int iIndexOfKey = this.OooO0O0.indexOfKey(i - (i % this.OooO00o));
            if (iIndexOfKey < 0) {
                return null;
            }
            this.OooO0OO = this.OooO0O0.valueAt(iIndexOfKey);
        }
        return this.OooO0OO.OooO0O0(i);
    }

    public int OooO0o() {
        return this.OooO0O0.size();
    }

    public OooO00o<T> OooO0o0(int i) {
        OooO00o<T> oooO00o = this.OooO0O0.get(i);
        if (this.OooO0OO == oooO00o) {
            this.OooO0OO = null;
        }
        this.OooO0O0.delete(i);
        return oooO00o;
    }
}
