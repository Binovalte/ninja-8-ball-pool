package com.ninja.engine;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: renamed from: com.ninja.engine.o0OO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2696o0OO00o {
    public final Context OooOO0o;
    public C1714gt<Tw, SubMenu> OooOOO;
    public C1714gt<Rw, MenuItem> OooOOO0;

    public AbstractC2696o0OO00o(Context context) {
        this.OooOO0o = context;
    }

    public final void OooO(int i) {
        if (this.OooOOO0 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.OooOOO0.size(); i2++) {
            if (this.OooOOO0.OooO(i2).getItemId() == i) {
                this.OooOOO0.OooOO0O(i2);
                return;
            }
        }
    }

    public final SubMenu OooO0o(SubMenu subMenu) {
        if (!(subMenu instanceof Tw)) {
            return subMenu;
        }
        Tw tw = (Tw) subMenu;
        if (this.OooOOO == null) {
            this.OooOOO = new C1714gt<>();
        }
        SubMenu subMenu2 = this.OooOOO.get(tw);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC5634zw subMenuC5634zw = new SubMenuC5634zw(this.OooOO0o, tw);
        this.OooOOO.put(tw, subMenuC5634zw);
        return subMenuC5634zw;
    }

    public final MenuItem OooO0o0(MenuItem menuItem) {
        if (!(menuItem instanceof Rw)) {
            return menuItem;
        }
        Rw rw = (Rw) menuItem;
        if (this.OooOOO0 == null) {
            this.OooOOO0 = new C1714gt<>();
        }
        MenuItem menuItem2 = this.OooOOO0.get(rw);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC1524e6 menuItemC1524e6 = new MenuItemC1524e6(this.OooOO0o, rw);
        this.OooOOO0.put(rw, menuItemC1524e6);
        return menuItemC1524e6;
    }

    public final void OooO0oO() {
        C1714gt<Rw, MenuItem> c1714gt = this.OooOOO0;
        if (c1714gt != null) {
            c1714gt.clear();
        }
        C1714gt<Tw, SubMenu> c1714gt2 = this.OooOOO;
        if (c1714gt2 != null) {
            c1714gt2.clear();
        }
    }

    public final void OooO0oo(int i) {
        if (this.OooOOO0 == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.OooOOO0.size()) {
            if (this.OooOOO0.OooO(i2).getGroupId() == i) {
                this.OooOOO0.OooOO0O(i2);
                i2--;
            }
            i2++;
        }
    }
}
