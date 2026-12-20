package com.ninja.engine;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class MenuItemC1524e6 extends AbstractC2696o0OO00o implements MenuItem {
    public static final String OooOOo0 = "MenuItemWrapper";
    public final Rw OooOOOO;
    public Method OooOOOo;

    /* JADX INFO: renamed from: com.ninja.engine.e6$OooO00o */
    public class OooO00o extends AbstractC2289o000OO00 implements ActionProvider.VisibilityListener {
        public final ActionProvider OooO0o;
        public AbstractC2289o000OO00.OooO0O0 OooO0o0;

        public OooO00o(Context context, ActionProvider actionProvider) {
            super(context);
            this.OooO0o = actionProvider;
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public void OooO() {
            this.OooO0o.refreshVisibility();
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public boolean OooO0O0() {
            return this.OooO0o.hasSubMenu();
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public boolean OooO0OO() {
            return this.OooO0o.isVisible();
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        @InterfaceC1485da
        public View OooO0Oo() {
            return this.OooO0o.onCreateActionView();
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public boolean OooO0o() {
            return this.OooO0o.onPerformDefaultAction();
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public View OooO0o0(MenuItem menuItem) {
            return this.OooO0o.onCreateActionView(menuItem);
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public void OooO0oO(SubMenu subMenu) {
            this.OooO0o.onPrepareSubMenu(MenuItemC1524e6.this.OooO0o(subMenu));
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public boolean OooO0oo() {
            return this.OooO0o.overridesItemVisibility();
        }

        @Override // com.ninja.engine.AbstractC2289o000OO00
        public void OooOO0o(AbstractC2289o000OO00.OooO0O0 oooO0O0) {
            this.OooO0o0 = oooO0O0;
            this.OooO0o.setVisibilityListener(oooO0O0 != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z) {
            AbstractC2289o000OO00.OooO0O0 oooO0O0 = this.OooO0o0;
            if (oooO0O0 != null) {
                oooO0O0.onActionProviderVisibilityChanged(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e6$OooO0O0 */
    public static class OooO0O0 extends FrameLayout implements InterfaceC3098o0ooo0O {
        public final CollapsibleActionView OooOOoo;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(View view) {
            super(view.getContext());
            this.OooOOoo = (CollapsibleActionView) view;
            addView(view);
        }

        public View OooO00o() {
            return (View) this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC3098o0ooo0O
        public void OooO0OO() {
            this.OooOOoo.onActionViewExpanded();
        }

        @Override // com.ninja.engine.InterfaceC3098o0ooo0O
        public void OooO0oo() {
            this.OooOOoo.onActionViewCollapsed();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e6$OooO0OO */
    public class OooO0OO implements MenuItem.OnActionExpandListener {
        public final MenuItem.OnActionExpandListener OooO00o;

        public OooO0OO(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.OooO00o = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.OooO00o.onMenuItemActionCollapse(MenuItemC1524e6.this.OooO0o0(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.OooO00o.onMenuItemActionExpand(MenuItemC1524e6.this.OooO0o0(menuItem));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e6$OooO0Oo, reason: case insensitive filesystem */
    public class MenuItemOnMenuItemClickListenerC1525OooO0Oo implements MenuItem.OnMenuItemClickListener {
        public final MenuItem.OnMenuItemClickListener OooO00o;

        public MenuItemOnMenuItemClickListenerC1525OooO0Oo(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.OooO00o = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.OooO00o.onMenuItemClick(MenuItemC1524e6.this.OooO0o0(menuItem));
        }
    }

    public MenuItemC1524e6(Context context, Rw rw) {
        super(context);
        if (rw == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.OooOOOO = rw;
    }

    public void OooOO0(boolean z) {
        try {
            if (this.OooOOOo == null) {
                this.OooOOOo = this.OooOOOO.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.OooOOOo.invoke(this.OooOOOO, Boolean.valueOf(z));
        } catch (Exception unused) {
        }
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.OooOOOO.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.OooOOOO.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC2289o000OO00 abstractC2289o000OO00OooO00o = this.OooOOOO.OooO00o();
        if (abstractC2289o000OO00OooO00o instanceof OooO00o) {
            return ((OooO00o) abstractC2289o000OO00OooO00o).OooO0o;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.OooOOOO.getActionView();
        return actionView instanceof OooO0O0 ? ((OooO0O0) actionView).OooO00o() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.OooOOOO.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.OooOOOO.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.OooOOOO.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.OooOOOO.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.OooOOOO.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.OooOOOO.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.OooOOOO.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.OooOOOO.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.OooOOOO.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.OooOOOO.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.OooOOOO.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.OooOOOO.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.OooOOOO.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return OooO0o(this.OooOOOO.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.OooOOOO.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.OooOOOO.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.OooOOOO.getTooltipText();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.OooOOOO.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.OooOOOO.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.OooOOOO.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.OooOOOO.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.OooOOOO.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.OooOOOO.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        OooO00o oooO00o = new OooO00o(this.OooOO0o, actionProvider);
        Rw rw = this.OooOOOO;
        if (actionProvider == null) {
            oooO00o = null;
        }
        rw.OooO0OO(oooO00o);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i) {
        this.OooOOOO.setActionView(i);
        View actionView = this.OooOOOO.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.OooOOOO.setActionView(new OooO0O0(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.OooOOOO.setAlphabeticShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.OooOOOO.setCheckable(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.OooOOOO.setChecked(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.OooOOOO.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.OooOOOO.setEnabled(z);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.OooOOOO.setIcon(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.OooOOOO.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.OooOOOO.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.OooOOOO.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.OooOOOO.setNumericShortcut(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.OooOOOO.setOnActionExpandListener(onActionExpandListener != null ? new OooO0OO(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.OooOOOO.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItemOnMenuItemClickListenerC1525OooO0Oo(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.OooOOOO.setShortcut(c, c2);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i) {
        this.OooOOOO.setShowAsAction(i);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i) {
        this.OooOOOO.setShowAsActionFlags(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.OooOOOO.setTitle(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.OooOOOO.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.OooOOOO.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.OooOOOO.setVisible(z);
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new OooO0O0(view);
        }
        this.OooOOOO.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.OooOOOO.setAlphabeticShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.OooOOOO.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i) {
        this.OooOOOO.setNumericShortcut(c, i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.OooOOOO.setShortcut(c, c2, i, i2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.OooOOOO.setTitle(charSequence);
        return this;
    }
}
