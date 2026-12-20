package com.ninja.engine;

import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5370vl {
    public static final C5370vl OooO0O0 = new C5370vl();
    public HashMap<String, InterfaceC5428wl> OooO00o = new HashMap<>();

    public static C5370vl OooO0OO() {
        return OooO0O0;
    }

    public void OooO(String str, InterfaceC5428wl interfaceC5428wl) {
        this.OooO00o.remove(str);
    }

    public String OooO00o(String str) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            return interfaceC5428wl.OooO0O0();
        }
        return null;
    }

    public String OooO0O0(String str) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            return interfaceC5428wl.OooO0oO();
        }
        return null;
    }

    public long OooO0Oo(String str) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            return interfaceC5428wl.OooO0oo();
        }
        return Long.MAX_VALUE;
    }

    public void OooO0o(String str, InterfaceC5428wl interfaceC5428wl) {
        this.OooO00o.put(str, interfaceC5428wl);
    }

    public Set<String> OooO0o0() {
        return this.OooO00o.keySet();
    }

    public void OooO0oO(String str, int i) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            interfaceC5428wl.OooO0OO(i);
        }
    }

    public void OooO0oo(String str, int i) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            interfaceC5428wl.OooO0Oo(i);
        }
    }

    public void OooOO0(String str, String str2) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            interfaceC5428wl.OooO00o(str2);
        }
    }

    public void OooOO0O(String str, int i, int i2) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            interfaceC5428wl.OooO0o(i, i2);
        }
    }

    public void OooOO0o(String str, float f) {
        InterfaceC5428wl interfaceC5428wl = this.OooO00o.get(str);
        if (interfaceC5428wl != null) {
            interfaceC5428wl.OooO0o0(f);
        }
    }
}
