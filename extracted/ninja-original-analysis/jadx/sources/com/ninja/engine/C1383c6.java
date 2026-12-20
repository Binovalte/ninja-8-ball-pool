package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1383c6 {
    public static final String OooO00o = "MenuItemCompat";

    @Deprecated
    public static final int OooO0O0 = 0;

    @Deprecated
    public static final int OooO0OO = 1;

    @Deprecated
    public static final int OooO0Oo = 2;

    @Deprecated
    public static final int OooO0o = 8;

    @Deprecated
    public static final int OooO0o0 = 4;

    /* JADX INFO: renamed from: com.ninja.engine.c6$OooO00o */
    public class OooO00o implements MenuItem.OnActionExpandListener {
        public final /* synthetic */ OooO0OO OooO00o;

        public OooO00o(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.OooO00o.onMenuItemActionCollapse(menuItem);
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.OooO00o.onMenuItemActionExpand(menuItem);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.c6$OooO0O0 */
    @InterfaceC1300am(26)
    public static class OooO0O0 {
        public static MenuItem OooO(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        public static int OooO00o(MenuItem menuItem) {
            return menuItem.getAlphabeticModifiers();
        }

        public static CharSequence OooO0O0(MenuItem menuItem) {
            return menuItem.getContentDescription();
        }

        public static ColorStateList OooO0OO(MenuItem menuItem) {
            return menuItem.getIconTintList();
        }

        public static PorterDuff.Mode OooO0Oo(MenuItem menuItem) {
            return menuItem.getIconTintMode();
        }

        public static CharSequence OooO0o(MenuItem menuItem) {
            return menuItem.getTooltipText();
        }

        public static int OooO0o0(MenuItem menuItem) {
            return menuItem.getNumericModifiers();
        }

        public static MenuItem OooO0oO(MenuItem menuItem, char c, int i) {
            return menuItem.setAlphabeticShortcut(c, i);
        }

        public static MenuItem OooO0oo(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        public static MenuItem OooOO0(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        public static MenuItem OooOO0O(MenuItem menuItem, char c, int i) {
            return menuItem.setNumericShortcut(c, i);
        }

        public static MenuItem OooOO0o(MenuItem menuItem, char c, char c2, int i, int i2) {
            return menuItem.setShortcut(c, c2, i, i2);
        }

        public static MenuItem OooOOO0(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.c6$OooO0OO */
    @Deprecated
    public interface OooO0OO {
        boolean onMenuItemActionCollapse(MenuItem menuItem);

        boolean onMenuItemActionExpand(MenuItem menuItem);
    }

    public static int OooO(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).getNumericModifiers();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO0o0(menuItem);
        }
        return 0;
    }

    @InterfaceC0698Jl(expression = "item.collapseActionView()")
    @Deprecated
    public static boolean OooO00o(MenuItem menuItem) {
        return menuItem.collapseActionView();
    }

    @InterfaceC0698Jl(expression = "item.expandActionView()")
    @Deprecated
    public static boolean OooO0O0(MenuItem menuItem) {
        return menuItem.expandActionView();
    }

    @InterfaceC0711Ka
    public static AbstractC2289o000OO00 OooO0OO(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).OooO00o();
        }
        return null;
    }

    @InterfaceC0698Jl(expression = "item.getActionView()")
    @Deprecated
    public static View OooO0Oo(MenuItem menuItem) {
        return menuItem.getActionView();
    }

    @InterfaceC0711Ka
    public static CharSequence OooO0o(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).getContentDescription();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO0O0(menuItem);
        }
        return null;
    }

    public static int OooO0o0(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).getAlphabeticModifiers();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO00o(menuItem);
        }
        return 0;
    }

    @InterfaceC0711Ka
    public static ColorStateList OooO0oO(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).getIconTintList();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO0OO(menuItem);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static PorterDuff.Mode OooO0oo(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).getIconTintMode();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO0Oo(menuItem);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static CharSequence OooOO0(@InterfaceC1485da MenuItem menuItem) {
        if (menuItem instanceof Rw) {
            return ((Rw) menuItem).getTooltipText();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO0o(menuItem);
        }
        return null;
    }

    @InterfaceC0698Jl(expression = "item.isActionViewExpanded()")
    @Deprecated
    public static boolean OooOO0O(MenuItem menuItem) {
        return menuItem.isActionViewExpanded();
    }

    @InterfaceC0711Ka
    public static MenuItem OooOO0o(@InterfaceC1485da MenuItem menuItem, @InterfaceC0711Ka AbstractC2289o000OO00 abstractC2289o000OO00) {
        return menuItem instanceof Rw ? ((Rw) menuItem).OooO0OO(abstractC2289o000OO00) : menuItem;
    }

    @InterfaceC0698Jl(expression = "item.setActionView(view)")
    @Deprecated
    public static MenuItem OooOOO(MenuItem menuItem, View view) {
        return menuItem.setActionView(view);
    }

    @InterfaceC0698Jl(expression = "item.setActionView(resId)")
    @Deprecated
    public static MenuItem OooOOO0(MenuItem menuItem, int i) {
        return menuItem.setActionView(i);
    }

    public static void OooOOOO(@InterfaceC1485da MenuItem menuItem, char c, int i) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setAlphabeticShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooO0oO(menuItem, c, i);
        }
    }

    public static void OooOOOo(@InterfaceC1485da MenuItem menuItem, @InterfaceC0711Ka CharSequence charSequence) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooO0oo(menuItem, charSequence);
        }
    }

    public static void OooOOo(@InterfaceC1485da MenuItem menuItem, @InterfaceC0711Ka PorterDuff.Mode mode) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooOO0(menuItem, mode);
        }
    }

    public static void OooOOo0(@InterfaceC1485da MenuItem menuItem, @InterfaceC0711Ka ColorStateList colorStateList) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooO(menuItem, colorStateList);
        }
    }

    public static void OooOOoo(@InterfaceC1485da MenuItem menuItem, char c, int i) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setNumericShortcut(c, i);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooOO0O(menuItem, c, i);
        }
    }

    public static void OooOo0(@InterfaceC1485da MenuItem menuItem, char c, char c2, int i, int i2) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setShortcut(c, c2, i, i2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooOO0o(menuItem, c, c2, i, i2);
        }
    }

    @Deprecated
    public static MenuItem OooOo00(MenuItem menuItem, OooO0OO oooO0OO) {
        return menuItem.setOnActionExpandListener(new OooO00o(oooO0OO));
    }

    @InterfaceC0698Jl(expression = "item.setShowAsAction(actionEnum)")
    @Deprecated
    public static void OooOo0O(MenuItem menuItem, int i) {
        menuItem.setShowAsAction(i);
    }

    public static void OooOo0o(@InterfaceC1485da MenuItem menuItem, @InterfaceC0711Ka CharSequence charSequence) {
        if (menuItem instanceof Rw) {
            ((Rw) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooOOO0(menuItem, charSequence);
        }
    }
}
