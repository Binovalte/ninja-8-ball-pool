package com.ninja.engine;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class OOO00OO implements InterfaceC5259u {
    public static final Set<String> OooO00o = new HashSet();

    @Override // com.ninja.engine.InterfaceC5259u
    public void OooO00o(String str, Throwable th) {
        boolean z = O0000O00.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC5259u
    public void OooO0O0(String str) {
        OooO0o0(str, null);
    }

    @Override // com.ninja.engine.InterfaceC5259u
    public void OooO0OO(String str, Throwable th) {
        Set<String> set = OooO00o;
        if (set.contains(str)) {
            return;
        }
        set.add(str);
    }

    @Override // com.ninja.engine.InterfaceC5259u
    public void OooO0Oo(String str) {
        OooO0OO(str, null);
    }

    @Override // com.ninja.engine.InterfaceC5259u
    public void OooO0o0(String str, Throwable th) {
        boolean z = O0000O00.OooO00o;
    }
}
