package com.ninja.engine;

import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2928o0o0OOOo extends C4445ooO0OO0o {

    @InterfaceC1485da
    @Deprecated
    public HashMap<String, Float> o00oO0O;

    @InterfaceC1485da
    @Deprecated
    public HashMap<String, Float> o00oO0o;
    public float o00ooo;
    public HashMap<String, Float> o0ooOO0;
    public HashMap<String, Float> o0ooOOo;

    @InterfaceC1485da
    public C1510dv.OooO00o o0ooOoO;

    @InterfaceC1485da
    @Deprecated
    public HashMap<String, Float> oo000o;

    public C2928o0o0OOOo(@InterfaceC1485da C1510dv c1510dv, @InterfaceC1485da C1510dv.EnumC1511OooO0Oo enumC1511OooO0Oo) {
        super(c1510dv, enumC1511OooO0Oo);
        this.o00ooo = 0.5f;
        this.oo000o = new HashMap<>();
        this.o00oO0o = new HashMap<>();
        this.o00oO0O = new HashMap<>();
        this.o0ooOoO = C1510dv.OooO00o.SPREAD;
    }

    @Override // com.ninja.engine.C3350oO0OooOo
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000O, reason: merged with bridge method [inline-methods] */
    public C2928o0o0OOOo OooOOO(float f) {
        this.o00ooo = f;
        return this;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o0000O0O(@InterfaceC1485da Object obj, float f, float f2, float f3, float f4, float f5) {
        super.o0000(obj);
        String string = obj.toString();
        if (!Float.isNaN(f)) {
            this.oo000o.put(string, Float.valueOf(f));
        }
        if (!Float.isNaN(f2)) {
            this.o00oO0o.put(string, Float.valueOf(f2));
        }
        if (!Float.isNaN(f3)) {
            this.o00oO0O.put(string, Float.valueOf(f3));
        }
        if (!Float.isNaN(f4)) {
            if (this.o0ooOO0 == null) {
                this.o0ooOO0 = new HashMap<>();
            }
            this.o0ooOO0.put(string, Float.valueOf(f4));
        }
        if (Float.isNaN(f5)) {
            return;
        }
        if (this.o0ooOOo == null) {
            this.o0ooOOo = new HashMap<>();
        }
        this.o0ooOOo.put(string, Float.valueOf(f5));
    }

    public float o0000OO(@InterfaceC1485da String str) {
        HashMap<String, Float> map = this.o0ooOOo;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.o0ooOOo.get(str).floatValue();
    }

    public float o0000OO0() {
        return this.o00ooo;
    }

    public float o0000OOO(@InterfaceC1485da String str) {
        if (this.o00oO0O.containsKey(str)) {
            return this.o00oO0O.get(str).floatValue();
        }
        return 0.0f;
    }

    public float o0000OOo(@InterfaceC1485da String str) {
        HashMap<String, Float> map = this.o0ooOO0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.o0ooOO0.get(str).floatValue();
    }

    @InterfaceC1485da
    public C1510dv.OooO00o o0000Oo() {
        return C1510dv.OooO00o.SPREAD;
    }

    public float o0000Oo0(@InterfaceC1485da String str) {
        if (this.o00oO0o.containsKey(str)) {
            return this.o00oO0o.get(str).floatValue();
        }
        return 0.0f;
    }

    public float o0000OoO(@InterfaceC1485da String str) {
        if (this.oo000o.containsKey(str)) {
            return this.oo000o.get(str).floatValue();
        }
        return -1.0f;
    }

    @InterfaceC1485da
    public C2928o0o0OOOo o0000o0(@InterfaceC1485da C1510dv.OooO00o oooO00o) {
        this.o0ooOoO = oooO00o;
        return this;
    }

    public void o000OO(@InterfaceC1485da String str, float f, float f2, float f3) {
        o0000O0O(str, f, f2, f3, 0.0f, 0.0f);
    }
}
