package com.ninja.engine;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class SubMenuC5634zw extends MenuC2028l6 implements SubMenu {
    public final Tw OooOOOo;

    public SubMenuC5634zw(Context context, Tw tw) {
        super(context, tw);
        this.OooOOOo = tw;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.OooOOOo.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return OooO0o0(this.OooOOOo.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        this.OooOOOo.setHeaderIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        this.OooOOOo.setHeaderTitle(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.OooOOOo.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.OooOOOo.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.OooOOOo.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.OooOOOo.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.OooOOOo.setIcon(drawable);
        return this;
    }
}
