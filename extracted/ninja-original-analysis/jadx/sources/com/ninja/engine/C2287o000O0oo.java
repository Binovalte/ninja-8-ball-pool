package com.ninja.engine;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.o000O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C2287o000O0oo implements Rw {
    public static final int Oooo0 = 8;
    public static final int Oooo000 = 1;
    public static final int Oooo00O = 2;
    public static final int Oooo00o = 4;
    public static final int Oooo0O0 = 16;
    public final int OooOO0o;
    public final int OooOOO;
    public final int OooOOO0;
    public CharSequence OooOOOO;
    public CharSequence OooOOOo;
    public char OooOOo;
    public Intent OooOOo0;
    public MenuItem.OnMenuItemClickListener OooOo;
    public char OooOo00;
    public Drawable OooOo0O;
    public Context OooOo0o;
    public CharSequence OooOoO;
    public CharSequence OooOoO0;
    public int OooOOoo = 4096;
    public int OooOo0 = 4096;
    public ColorStateList OooOoOO = null;
    public PorterDuff.Mode OooOoo0 = null;
    public boolean OooOoo = false;
    public boolean OooOooO = false;
    public int OooOooo = 16;

    public C2287o000O0oo(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.OooOo0o = context;
        this.OooOO0o = i2;
        this.OooOOO0 = i;
        this.OooOOO = i4;
        this.OooOOOO = charSequence;
    }

    public C2287o000O0oo OooO(boolean z) {
        this.OooOooo = (z ? 4 : 0) | (this.OooOooo & (-5));
        return this;
    }

    @Override // com.ninja.engine.Rw
    public AbstractC2289o000OO00 OooO00o() {
        return null;
    }

    @Override // com.ninja.engine.Rw
    public boolean OooO0O0() {
        return false;
    }

    @Override // com.ninja.engine.Rw
    @InterfaceC1485da
    public Rw OooO0OO(AbstractC2289o000OO00 abstractC2289o000OO00) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.Rw
    public boolean OooO0Oo() {
        return true;
    }

    public boolean OooO0o() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.OooOo;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.OooOOo0;
        if (intent == null) {
            return false;
        }
        this.OooOo0o.startActivity(intent);
        return true;
    }

    public final void OooO0o0() {
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            if (this.OooOoo || this.OooOooO) {
                Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawable);
                this.OooOo0O = drawableOooOOo;
                Drawable drawableMutate = drawableOooOOo.mutate();
                this.OooOo0O = drawableMutate;
                if (this.OooOoo) {
                    C3603oOOOOoO.OooOOOO(drawableMutate, this.OooOoOO);
                }
                if (this.OooOooO) {
                    C3603oOOOOoO.OooOOOo(this.OooOo0O, this.OooOoo0);
                }
            }
        }
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public Rw setActionView(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public Rw setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
    public Rw setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.OooOo0;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.OooOoO0;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.OooOOO0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.OooOoOO;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.OooOoo0;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.OooOOo0;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.OooOO0o;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public int getNumericModifiers() {
        return this.OooOOoo;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.OooOOo;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.OooOOO;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.OooOOOO;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.OooOOOo;
        return charSequence != null ? charSequence : this.OooOOOO;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.OooOoO;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.OooOooo & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.OooOooo & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.OooOooo & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.OooOooo & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.OooOo00 = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.OooOooo = (z ? 1 : 0) | (this.OooOooo & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.OooOooo = (z ? 2 : 0) | (this.OooOooo & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.OooOooo = (z ? 16 : 0) | (this.OooOooo & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.OooOo0O = C3284oO0O0oO.OooOO0o(this.OooOo0o, i);
        OooO0o0();
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoOO = colorStateList;
        this.OooOoo = true;
        OooO0o0();
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.OooOoo0 = mode;
        this.OooOooO = true;
        OooO0o0();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.OooOOo0 = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.OooOOo = c;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.OooOo = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.OooOOo = c;
        this.OooOo00 = Character.toLowerCase(c2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.OooOOOO = this.OooOo0o.getResources().getString(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.OooOOOo = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        this.OooOooo = (this.OooOooo & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.OooOo00 = Character.toLowerCase(c);
        this.OooOo0 = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public Rw setContentDescription(CharSequence charSequence) {
        this.OooOoO0 = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.OooOo0O = drawable;
        OooO0o0();
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setNumericShortcut(char c, int i) {
        this.OooOOo = c;
        this.OooOOoo = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.OooOOo = c;
        this.OooOOoo = KeyEvent.normalizeMetaState(i);
        this.OooOo00 = Character.toLowerCase(c2);
        this.OooOo0 = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.OooOOOO = charSequence;
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public Rw setTooltipText(CharSequence charSequence) {
        this.OooOoO = charSequence;
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public void setShowAsAction(int i) {
    }
}
