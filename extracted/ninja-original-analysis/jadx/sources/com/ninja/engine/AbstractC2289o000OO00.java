package com.ninja.engine;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.o000OO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2289o000OO00 {
    public static final String OooO0Oo = "ActionProvider(support)";
    public final Context OooO00o;
    public OooO00o OooO0O0;
    public OooO0O0 OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.o000OO00$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooO00o {
        void OooO00o(boolean z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO00$OooO0O0 */
    public interface OooO0O0 {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public AbstractC2289o000OO00(@InterfaceC1485da Context context) {
        this.OooO00o = context;
    }

    public void OooO() {
        if (this.OooO0OO == null || !OooO0oo()) {
            return;
        }
        this.OooO0OO.onActionProviderVisibilityChanged(OooO0OO());
    }

    @InterfaceC1485da
    public Context OooO00o() {
        return this.OooO00o;
    }

    public boolean OooO0O0() {
        return false;
    }

    public boolean OooO0OO() {
        return true;
    }

    @InterfaceC1485da
    public abstract View OooO0Oo();

    public boolean OooO0o() {
        return false;
    }

    @InterfaceC1485da
    public View OooO0o0(@InterfaceC1485da MenuItem menuItem) {
        return OooO0Oo();
    }

    public boolean OooO0oo() {
        return false;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOO0() {
        this.OooO0OO = null;
        this.OooO0O0 = null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOO0O(@InterfaceC0711Ka OooO00o oooO00o) {
        this.OooO0O0 = oooO00o;
    }

    public void OooOO0o(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        if (this.OooO0OO != null && oooO0O0 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this ");
            sb.append(getClass().getSimpleName());
            sb.append(" instance while it is still in use somewhere else?");
        }
        this.OooO0OO = oooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOO0(boolean z) {
        OooO00o oooO00o = this.OooO0O0;
        if (oooO00o != null) {
            oooO00o.OooO00o(z);
        }
    }

    public void OooO0oO(@InterfaceC1485da SubMenu subMenu) {
    }
}
