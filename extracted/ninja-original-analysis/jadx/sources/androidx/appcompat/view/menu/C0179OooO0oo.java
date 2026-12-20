package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ninja.engine.AbstractC2289o000OO00;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.Rw;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C0179OooO0oo implements Rw {
    public static final int OoooO = 2;
    public static final int OoooO0 = 3;
    public static final String OoooO00 = "MenuItemImpl";
    public static final int OoooO0O = 1;
    public static final int OoooOO0 = 4;
    public static final int OoooOOO = 16;
    public static final int OoooOOo = 32;
    public static final int OoooOo0 = 0;
    public static final int o000oOoO = 8;
    public final int OooOO0o;
    public final int OooOOO;
    public final int OooOOO0;
    public final int OooOOOO;
    public CharSequence OooOOOo;
    public Intent OooOOo;
    public CharSequence OooOOo0;
    public char OooOOoo;
    public char OooOo0;
    public Drawable OooOo0o;
    public OooOOO0 OooOoO;
    public C0177OooO0o0 OooOoO0;
    public Runnable OooOoOO;
    public CharSequence OooOoo;
    public MenuItem.OnMenuItemClickListener OooOoo0;
    public CharSequence OooOooO;
    public ContextMenu.ContextMenuInfo Oooo;
    public int Oooo0OO;
    public AbstractC2289o000OO00 Oooo0o;
    public View Oooo0o0;
    public MenuItem.OnActionExpandListener Oooo0oO;
    public int OooOo00 = 4096;
    public int OooOo0O = 4096;
    public int OooOo = 0;
    public ColorStateList OooOooo = null;
    public PorterDuff.Mode Oooo000 = null;
    public boolean Oooo00O = false;
    public boolean Oooo00o = false;
    public boolean Oooo0 = false;
    public int Oooo0O0 = 16;
    public boolean Oooo0oo = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0oo$OooO00o */
    public class OooO00o implements AbstractC2289o000OO00.OooO0O0 {
        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00.OooO0O0
        public void onActionProviderVisibilityChanged(boolean z) {
            C0179OooO0oo c0179OooO0oo = C0179OooO0oo.this;
            c0179OooO0oo.OooOoO0.Oooo0oO(c0179OooO0oo);
        }
    }

    public C0179OooO0oo(C0177OooO0o0 c0177OooO0o0, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.OooOoO0 = c0177OooO0o0;
        this.OooOO0o = i2;
        this.OooOOO0 = i;
        this.OooOOO = i3;
        this.OooOOOO = i4;
        this.OooOOOo = charSequence;
        this.Oooo0OO = i5;
    }

    public static void OooO0o(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    public int OooO() {
        return this.OooOOOO;
    }

    @Override // com.ninja.engine.Rw
    public AbstractC2289o000OO00 OooO00o() {
        return this.Oooo0o;
    }

    @Override // com.ninja.engine.Rw
    public boolean OooO0O0() {
        return (OooO0Oo() || OooOOo0()) ? false : true;
    }

    @Override // com.ninja.engine.Rw
    @InterfaceC1485da
    public Rw OooO0OO(AbstractC2289o000OO00 abstractC2289o000OO00) {
        AbstractC2289o000OO00 abstractC2289o000OO01 = this.Oooo0o;
        if (abstractC2289o000OO01 != null) {
            abstractC2289o000OO01.OooOO0();
        }
        this.Oooo0o0 = null;
        this.Oooo0o = abstractC2289o000OO00;
        this.OooOoO0.Oooo0oo(true);
        AbstractC2289o000OO00 abstractC2289o000OO02 = this.Oooo0o;
        if (abstractC2289o000OO02 != null) {
            abstractC2289o000OO02.OooOO0o(new OooO00o());
        }
        return this;
    }

    @Override // com.ninja.engine.Rw
    public boolean OooO0Oo() {
        return (this.Oooo0OO & 2) == 2;
    }

    public void OooO0o0() {
        this.OooOoO0.Oooo0o(this);
    }

    public final Drawable OooO0oO(Drawable drawable) {
        if (drawable != null && this.Oooo0 && (this.Oooo00O || this.Oooo00o)) {
            drawable = C3603oOOOOoO.OooOOo(drawable).mutate();
            if (this.Oooo00O) {
                C3603oOOOOoO.OooOOOO(drawable, this.OooOooo);
            }
            if (this.Oooo00o) {
                C3603oOOOOoO.OooOOOo(drawable, this.Oooo000);
            }
            this.Oooo0 = false;
        }
        return drawable;
    }

    public Runnable OooO0oo() {
        return this.OooOoOO;
    }

    public char OooOO0() {
        return this.OooOoO0.Oooo0OO() ? this.OooOo0 : this.OooOOoo;
    }

    public String OooOO0O() {
        int i;
        char cOooOO0 = OooOO0();
        if (cOooOO0 == 0) {
            return "";
        }
        Resources resources = this.OooOoO0.OooOo().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.OooOoO0.OooOo()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C5554yj.OooOO0O.OooOOo));
        }
        int i2 = this.OooOoO0.Oooo0OO() ? this.OooOo0O : this.OooOo00;
        OooO0o(sb, i2, 65536, resources.getString(C5554yj.OooOO0O.OooOOO));
        OooO0o(sb, i2, 4096, resources.getString(C5554yj.OooOO0O.OooOO0));
        OooO0o(sb, i2, 2, resources.getString(C5554yj.OooOO0O.OooO));
        OooO0o(sb, i2, 1, resources.getString(C5554yj.OooOO0O.OooOOOO));
        OooO0o(sb, i2, 4, resources.getString(C5554yj.OooOO0O.OooOOo0));
        OooO0o(sb, i2, 8, resources.getString(C5554yj.OooOO0O.OooOOO0));
        if (cOooOO0 == '\b') {
            i = C5554yj.OooOO0O.OooOO0O;
        } else {
            if (cOooOO0 != '\n') {
                if (cOooOO0 != ' ') {
                    sb.append(cOooOO0);
                } else {
                    i = C5554yj.OooOO0O.OooOOOo;
                }
                return sb.toString();
            }
            i = C5554yj.OooOO0O.OooOO0o;
        }
        sb.append(resources.getString(i));
        return sb.toString();
    }

    public CharSequence OooOO0o(OooOO0O.OooO00o oooO00o) {
        return (oooO00o == null || !oooO00o.OooO0Oo()) ? getTitle() : getTitleCondensed();
    }

    public boolean OooOOO() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.OooOoo0;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0177OooO0o0 c0177OooO0o0 = this.OooOoO0;
        if (c0177OooO0o0.OooO(c0177OooO0o0, this)) {
            return true;
        }
        Runnable runnable = this.OooOoOO;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.OooOOo != null) {
            try {
                this.OooOoO0.OooOo().startActivity(this.OooOOo);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        AbstractC2289o000OO00 abstractC2289o000OO00 = this.Oooo0o;
        return abstractC2289o000OO00 != null && abstractC2289o000OO00.OooO0o();
    }

    public boolean OooOOO0() {
        AbstractC2289o000OO00 abstractC2289o000OO00;
        if ((this.Oooo0OO & 8) == 0) {
            return false;
        }
        if (this.Oooo0o0 == null && (abstractC2289o000OO00 = this.Oooo0o) != null) {
            this.Oooo0o0 = abstractC2289o000OO00.OooO0o0(this);
        }
        return this.Oooo0o0 != null;
    }

    public boolean OooOOOO() {
        return (this.Oooo0O0 & 32) == 32;
    }

    public boolean OooOOOo() {
        return (this.Oooo0O0 & 4) != 0;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOOo, reason: merged with bridge method [inline-methods] */
    public Rw setActionView(int i) {
        Context contextOooOo = this.OooOoO0.OooOo();
        setActionView(LayoutInflater.from(contextOooOo).inflate(i, (ViewGroup) new LinearLayout(contextOooOo), false));
        return this;
    }

    public boolean OooOOo0() {
        return (this.Oooo0OO & 1) == 1;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOOoo, reason: merged with bridge method [inline-methods] */
    public Rw setActionView(View view) {
        int i;
        this.Oooo0o0 = view;
        this.Oooo0o = null;
        if (view != null && view.getId() == -1 && (i = this.OooOO0o) > 0) {
            view.setId(i);
        }
        this.OooOoO0.Oooo0o(this);
        return this;
    }

    public void OooOo(boolean z) {
        this.Oooo0O0 = z ? this.Oooo0O0 | 32 : this.Oooo0O0 & (-33);
    }

    public MenuItem OooOo0(Runnable runnable) {
        this.OooOoOO = runnable;
        return this;
    }

    public void OooOo00(boolean z) {
        this.Oooo0oo = z;
        this.OooOoO0.Oooo0oo(false);
    }

    public void OooOo0O(boolean z) {
        int i = this.Oooo0O0;
        int i2 = (z ? 2 : 0) | (i & (-3));
        this.Oooo0O0 = i2;
        if (i != i2) {
            this.OooOoO0.Oooo0oo(false);
        }
    }

    public void OooOo0o(boolean z) {
        this.Oooo0O0 = (z ? 4 : 0) | (this.Oooo0O0 & (-5));
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOoO, reason: merged with bridge method [inline-methods] */
    public Rw setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    public void OooOoO0(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.Oooo = contextMenuInfo;
    }

    public void OooOoOO(OooOOO0 oooOOO0) {
        this.OooOoO = oooOOO0;
        oooOOO0.setHeaderTitle(getTitle());
    }

    public boolean OooOoo() {
        return this.OooOoO0.OooOooO();
    }

    public boolean OooOoo0(boolean z) {
        int i = this.Oooo0O0;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.Oooo0O0 = i2;
        return i != i2;
    }

    public boolean OooOooO() {
        return this.OooOoO0.Oooo0o0() && OooOO0() != 0;
    }

    public boolean OooOooo() {
        return (this.Oooo0OO & 4) == 4;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.Oooo0OO & 8) == 0) {
            return false;
        }
        if (this.Oooo0o0 == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.Oooo0oO;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.OooOoO0.OooO0oO(this);
        }
        return false;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public boolean expandActionView() {
        if (!OooOOO0()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.Oooo0oO;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.OooOoO0.OooOOO(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public View getActionView() {
        View view = this.Oooo0o0;
        if (view != null) {
            return view;
        }
        AbstractC2289o000OO00 abstractC2289o000OO00 = this.Oooo0o;
        if (abstractC2289o000OO00 == null) {
            return null;
        }
        View viewOooO0o0 = abstractC2289o000OO00.OooO0o0(this);
        this.Oooo0o0 = viewOooO0o0;
        return viewOooO0o0;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.OooOo0O;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.OooOoo;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.OooOOO0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.OooOo0o;
        if (drawable != null) {
            return OooO0oO(drawable);
        }
        if (this.OooOo == 0) {
            return null;
        }
        Drawable drawableOooO0O0 = C2503o00o0o0O.OooO0O0(this.OooOoO0.OooOo(), this.OooOo);
        this.OooOo = 0;
        this.OooOo0o = drawableOooO0O0;
        return OooO0oO(drawableOooO0O0);
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.OooOooo;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.Oooo000;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.OooOOo;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.OooOO0o;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.Oooo;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public int getNumericModifiers() {
        return this.OooOo00;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.OooOOoo;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.OooOOO;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.OooOoO;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.OooOOOo;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.OooOOo0;
        return charSequence != null ? charSequence : this.OooOOOo;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.OooOooO;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.OooOoO != null;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.Oooo0oo;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.Oooo0O0 & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.Oooo0O0 & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.Oooo0O0 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC2289o000OO00 abstractC2289o000OO00 = this.Oooo0o;
        if (abstractC2289o000OO00 == null || !abstractC2289o000OO00.OooO0oo()) {
            return (this.Oooo0O0 & 8) == 0;
        }
        return (this.Oooo0O0 & 8) == 0 && this.Oooo0o.OooO0OO();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.OooOo0 == c) {
            return this;
        }
        this.OooOo0 = Character.toLowerCase(c);
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int i = this.Oooo0O0;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.Oooo0O0 = i2;
        if (i != i2) {
            this.OooOoO0.Oooo0oo(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        if ((this.Oooo0O0 & 4) != 0) {
            this.OooOoO0.Ooooo00(this);
        } else {
            OooOo0O(z);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.Oooo0O0 = z ? this.Oooo0O0 | 16 : this.Oooo0O0 & (-17);
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.OooOo0o = null;
        this.OooOo = i;
        this.Oooo0 = true;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setIconTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOooo = colorStateList;
        this.Oooo00O = true;
        this.Oooo0 = true;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.Oooo000 = mode;
        this.Oooo00o = true;
        this.Oooo0 = true;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.OooOOo = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.OooOOoo == c) {
            return this;
        }
        this.OooOOoo = c;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.Oooo0oO = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.OooOoo0 = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.OooOOoo = c;
        this.OooOo0 = Character.toLowerCase(c2);
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    public void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.Oooo0OO = i;
        this.OooOoO0.Oooo0o(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        return setTitle(this.OooOoO0.OooOo().getString(i));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.OooOOo0 = charSequence;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        if (OooOoo0(z)) {
            this.OooOoO0.Oooo0oO(this);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.OooOOOo;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.OooOo0 == c && this.OooOo0O == i) {
            return this;
        }
        this.OooOo0 = Character.toLowerCase(c);
        this.OooOo0O = KeyEvent.normalizeMetaState(i);
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public Rw setContentDescription(CharSequence charSequence) {
        this.OooOoo = charSequence;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.OooOo = 0;
        this.OooOo0o = drawable;
        this.Oooo0 = true;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setNumericShortcut(char c, int i) {
        if (this.OooOOoo == c && this.OooOo00 == i) {
            return this;
        }
        this.OooOOoo = c;
        this.OooOo00 = KeyEvent.normalizeMetaState(i);
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.OooOOoo = c;
        this.OooOo00 = KeyEvent.normalizeMetaState(i);
        this.OooOo0 = Character.toLowerCase(c2);
        this.OooOo0O = KeyEvent.normalizeMetaState(i2);
        this.OooOoO0.Oooo0oo(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.OooOOOo = charSequence;
        this.OooOoO0.Oooo0oo(false);
        OooOOO0 oooOOO0 = this.OooOoO;
        if (oooOOO0 != null) {
            oooOOO0.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // com.ninja.engine.Rw, android.view.MenuItem
    @InterfaceC1485da
    public Rw setTooltipText(CharSequence charSequence) {
        this.OooOooO = charSequence;
        this.OooOoO0.Oooo0oo(false);
        return this;
    }
}
