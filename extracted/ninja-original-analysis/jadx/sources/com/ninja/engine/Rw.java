package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public interface Rw extends MenuItem {
    public static final int OooO = 2;
    public static final int OooO0oO = 0;
    public static final int OooO0oo = 1;
    public static final int OooOO0 = 4;
    public static final int OooOO0O = 8;

    @InterfaceC0711Ka
    AbstractC2289o000OO00 OooO00o();

    boolean OooO0O0();

    @InterfaceC1485da
    Rw OooO0OO(@InterfaceC0711Ka AbstractC2289o000OO00 abstractC2289o000OO00);

    boolean OooO0Oo();

    @Override // android.view.MenuItem
    boolean collapseActionView();

    @Override // android.view.MenuItem
    boolean expandActionView();

    @Override // android.view.MenuItem
    @InterfaceC0711Ka
    View getActionView();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    @InterfaceC0711Ka
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    @InterfaceC0711Ka
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    @InterfaceC0711Ka
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    @InterfaceC0711Ka
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    boolean isActionViewExpanded();

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setActionView(int i);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setActionView(@InterfaceC0711Ka View view);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setAlphabeticShortcut(char c, int i);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    /* bridge */ /* synthetic */ MenuItem setContentDescription(@InterfaceC0711Ka CharSequence charSequence);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    Rw setContentDescription(@InterfaceC0711Ka CharSequence charSequence);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setIconTintList(@InterfaceC0711Ka ColorStateList colorStateList);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setIconTintMode(@InterfaceC0711Ka PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setNumericShortcut(char c, int i);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setShortcut(char c, char c2, int i, int i2);

    @Override // android.view.MenuItem
    void setShowAsAction(int i);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    MenuItem setShowAsActionFlags(int i);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    /* bridge */ /* synthetic */ MenuItem setTooltipText(@InterfaceC0711Ka CharSequence charSequence);

    @Override // android.view.MenuItem
    @InterfaceC1485da
    Rw setTooltipText(@InterfaceC0711Ka CharSequence charSequence);
}
