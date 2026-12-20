package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class OooOOO0 extends C0177OooO0o0 implements SubMenu {
    public C0179OooO0oo OoooO0;
    public C0177OooO0o0 OoooO00;

    public OooOOO0(Context context, C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        super(context);
        this.OoooO00 = c0177OooO0o0;
        this.OoooO0 = c0179OooO0oo;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public boolean OooO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
        return super.OooO(c0177OooO0o0, menuItem) || this.OoooO00.OooO(c0177OooO0o0, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public boolean OooO0oO(C0179OooO0oo c0179OooO0oo) {
        return this.OoooO00.OooO0oO(c0179OooO0oo);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public boolean OooOOO(C0179OooO0oo c0179OooO0oo) {
        return this.OoooO00.OooOOO(c0179OooO0oo);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public String OooOo0o() {
        C0179OooO0oo c0179OooO0oo = this.OoooO0;
        int itemId = c0179OooO0oo != null ? c0179OooO0oo.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.OooOo0o() + ":" + itemId;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public C0177OooO0o0 Oooo00O() {
        return this.OoooO00.Oooo00O();
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public boolean Oooo0O0() {
        return this.OoooO00.Oooo0O0();
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public boolean Oooo0OO() {
        return this.OoooO00.Oooo0OO();
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public boolean Oooo0o0() {
        return this.OoooO00.Oooo0o0();
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public void OoooOo0(C0177OooO0o0.OooO00o oooO00o) {
        this.OoooO00.OoooOo0(oooO00o);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.OoooO0;
    }

    public Menu o00Ooo() {
        return this.OoooO00;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0
    public void o0OoOo0(boolean z) {
        this.OoooO00.o0OoOo0(z);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0, com.ninja.engine.Ow, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.OoooO00.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.Ooooo0o(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.OooooOo(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.Oooooo(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.OoooO0.setIcon(i);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.OoooO00.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.OooooO0(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.Oooooo0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.OoooO0.setIcon(drawable);
        return this;
    }
}
