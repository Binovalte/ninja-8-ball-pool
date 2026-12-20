package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.o0o0O00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C2912o0o0O00O implements InterfaceC2915o0o0O0O0 {
    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, float f) {
        OooOOOo(interfaceC2909o0o0O0).OooO0oO(f, interfaceC2909o0o0O0.OooO0o0(), interfaceC2909o0o0O0.OooO0Oo());
        OooOO0o(interfaceC2909o0o0O0);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO00o(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        OooO(interfaceC2909o0o0O0, OooO0oO(interfaceC2909o0o0O0));
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0O0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        interfaceC2909o0o0O0.OooO0OO(new C5306un(colorStateList, f));
        View viewOooO0oO = interfaceC2909o0o0O0.OooO0oO();
        viewOooO0oO.setClipToOutline(true);
        viewOooO0oO.setElevation(f2);
        OooO(interfaceC2909o0o0O0, f3);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooO0OO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOO(interfaceC2909o0o0O0) * 2.0f;
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooO0Oo(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOO(interfaceC2909o0o0O0) * 2.0f;
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public ColorStateList OooO0o(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOOo(interfaceC2909o0o0O0).OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0o0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, float f) {
        interfaceC2909o0o0O0.OooO0oO().setElevation(f);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooO0oO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOOo(interfaceC2909o0o0O0).OooO0OO();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooOO0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return interfaceC2909o0o0O0.OooO0oO().getElevation();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOO0O(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, @InterfaceC0711Ka ColorStateList colorStateList) {
        OooOOOo(interfaceC2909o0o0O0).OooO0o(colorStateList);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOO0o(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        if (!interfaceC2909o0o0O0.OooO0o0()) {
            interfaceC2909o0o0O0.OooO00o(0, 0, 0, 0);
            return;
        }
        float fOooO0oO = OooO0oO(interfaceC2909o0o0O0);
        float fOooOOO = OooOOO(interfaceC2909o0o0O0);
        int iCeil = (int) Math.ceil(C5372vn.OooO0OO(fOooO0oO, fOooOOO, interfaceC2909o0o0O0.OooO0Oo()));
        int iCeil2 = (int) Math.ceil(C5372vn.OooO0Oo(fOooO0oO, fOooOOO, interfaceC2909o0o0O0.OooO0Oo()));
        interfaceC2909o0o0O0.OooO00o(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public float OooOOO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return OooOOOo(interfaceC2909o0o0O0).OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOOO0(InterfaceC2909o0o0O0 interfaceC2909o0o0O0, float f) {
        OooOOOo(interfaceC2909o0o0O0).OooO0oo(f);
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooOOOO(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        OooO(interfaceC2909o0o0O0, OooO0oO(interfaceC2909o0o0O0));
    }

    public final C5306un OooOOOo(InterfaceC2909o0o0O0 interfaceC2909o0o0O0) {
        return (C5306un) interfaceC2909o0o0O0.OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC2915o0o0O0O0
    public void OooO0oo() {
    }
}
