package com.ninja.engine;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class Z8 extends C0177OooO0o0 {
    public final int OoooO0;

    @InterfaceC1485da
    public final Class<?> OoooO00;

    public Z8(@InterfaceC1485da Context context, @InterfaceC1485da Class<?> cls, int i) {
        super(context);
        this.OoooO00 = cls;
        this.OoooO0 = i;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    @InterfaceC1485da
    public MenuItem OooO00o(int i, int i2, int i3, @InterfaceC1485da CharSequence charSequence) {
        if (size() + 1 <= this.OoooO0) {
            o00Oo0();
            MenuItem menuItemOooO00o = super.OooO00o(i, i2, i3, charSequence);
            if (menuItemOooO00o instanceof C0179OooO0oo) {
                ((C0179OooO0oo) menuItemOooO00o).OooOo0o(true);
            }
            o00O0O();
            return menuItemOooO00o;
        }
        String simpleName = this.OoooO00.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.OoooO0 + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0, android.view.Menu
    @InterfaceC1485da
    public SubMenu addSubMenu(int i, int i2, int i3, @InterfaceC1485da CharSequence charSequence) {
        throw new UnsupportedOperationException(this.OoooO00.getSimpleName() + " does not support submenus");
    }

    public int o00Ooo() {
        return this.OoooO0;
    }
}
