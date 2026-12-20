package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ninja.engine.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1599f7 implements InterfaceC1967kC {
    public static final String OooOOO = "alpha";
    public static int OooOOO0 = -1;
    public static final String OooOOOO = "elevation";
    public static final String OooOOOo = "rotationZ";
    public static final String OooOOo = "transitionPathRotate";
    public static final String OooOOo0 = "rotationX";
    public static final String OooOOoo = "scaleX";
    public static final String OooOo = "visibility";
    public static final String OooOo0 = "translationX";
    public static final String OooOo00 = "scaleY";
    public static final String OooOo0O = "translationY";
    public static final String OooOo0o = "CUSTOM";
    public int OooO;
    public int OooO0oo;
    public String OooOO0;
    public int OooOO0O;
    public HashMap<String, C3392oO0oO00o> OooOO0o;

    public AbstractC1599f7() {
        int i = OooOOO0;
        this.OooO0oo = i;
        this.OooO = i;
        this.OooOO0 = null;
    }

    public abstract void OooO(HashSet<String> hashSet);

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        if (i != 100) {
            return false;
        }
        this.OooO0oo = i2;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i != 101) {
            return false;
        }
        this.OooOO0 = str;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0Oo(int i, boolean z) {
        return false;
    }

    public abstract void OooO0o(HashMap<String, AbstractC0461Au> map);

    @Override // 
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC1599f7 clone();

    public AbstractC1599f7 OooO0oo(AbstractC1599f7 abstractC1599f7) {
        this.OooO0oo = abstractC1599f7.OooO0oo;
        this.OooO = abstractC1599f7.OooO;
        this.OooOO0 = abstractC1599f7.OooOO0;
        this.OooOO0O = abstractC1599f7.OooOO0O;
        return this;
    }

    public int OooOO0() {
        return this.OooO0oo;
    }

    public boolean OooOO0O(String str) {
        String str2 = this.OooOO0;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void OooOO0o(String str, int i, float f) {
        this.OooOO0o.put(str, new C3392oO0oO00o(str, i, f));
    }

    public void OooOOO(String str, int i, String str2) {
        this.OooOO0o.put(str, new C3392oO0oO00o(str, i, str2));
    }

    public void OooOOO0(String str, int i, int i2) {
        this.OooOO0o.put(str, new C3392oO0oO00o(str, i, i2));
    }

    public void OooOOOO(String str, int i, boolean z) {
        this.OooOO0o.put(str, new C3392oO0oO00o(str, i, z));
    }

    public void OooOOOo(int i) {
        this.OooO0oo = i;
    }

    public AbstractC1599f7 OooOOo(int i) {
        this.OooO = i;
        return this;
    }

    public boolean OooOOoo(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    public int OooOo0(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    public float OooOo00(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public void OooOOo0(HashMap<String, Integer> map) {
    }
}
