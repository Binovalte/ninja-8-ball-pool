package com.ninja.engine;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;

/* JADX INFO: renamed from: com.ninja.engine.d9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1459d9 extends C0177OooO0o0 {
    public C1459d9(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0, android.view.Menu
    @InterfaceC1485da
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0179OooO0oo c0179OooO0oo = (C0179OooO0oo) OooO00o(i, i2, i3, charSequence);
        C1856j9 c1856j9 = new C1856j9(OooOo(), this, c0179OooO0oo);
        c0179OooO0oo.OooOoOO(c1856j9);
        return c1856j9;
    }
}
