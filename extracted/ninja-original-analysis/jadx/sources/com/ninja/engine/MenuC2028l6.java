package com.ninja.engine;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: renamed from: com.ninja.engine.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class MenuC2028l6 extends AbstractC2696o0OO00o implements Menu {
    public final Ow OooOOOO;

    public MenuC2028l6(Context context, Ow ow) {
        super(context);
        if (ow == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.OooOOOO = ow;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return OooO0o0(this.OooOOOO.add(i));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.OooOOOO.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = OooO0o0(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return OooO0o(this.OooOOOO.addSubMenu(i));
    }

    @Override // android.view.Menu
    public void clear() {
        OooO0oO();
        this.OooOOOO.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.OooOOOO.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return OooO0o0(this.OooOOOO.findItem(i));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return OooO0o0(this.OooOOOO.getItem(i));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.OooOOOO.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.OooOOOO.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return this.OooOOOO.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.OooOOOO.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        OooO0oo(i);
        this.OooOOOO.removeGroup(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        OooO(i);
        this.OooOOOO.removeItem(i);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        this.OooOOOO.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        this.OooOOOO.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        this.OooOOOO.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.OooOOOO.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public int size() {
        return this.OooOOOO.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return OooO0o0(this.OooOOOO.add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return OooO0o(this.OooOOOO.addSubMenu(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return OooO0o0(this.OooOOOO.add(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return OooO0o(this.OooOOOO.addSubMenu(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return OooO0o0(this.OooOOOO.add(charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return OooO0o(this.OooOOOO.addSubMenu(charSequence));
    }
}
