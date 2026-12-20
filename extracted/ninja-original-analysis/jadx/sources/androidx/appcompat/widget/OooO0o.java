package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.ninja.engine.AbstractC2289o000OO00;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C5554yj;

/* JADX INFO: loaded from: classes.dex */
public class OooO0o extends AbstractC2289o000OO00 {
    public static final int OooOO0O = 4;
    public static final String OooOO0o = "share_history.xml";
    public OooO00o OooO;
    public final OooO0OO OooO0o;
    public int OooO0o0;
    public final Context OooO0oO;
    public String OooO0oo;
    public androidx.appcompat.widget.OooO0O0.OooO0o OooOO0;

    public interface OooO00o {
        boolean OooO00o(OooO0o oooO0o, Intent intent);
    }

    public class OooO0O0 implements androidx.appcompat.widget.OooO0O0.OooO0o {
        public OooO0O0() {
        }

        @Override // androidx.appcompat.widget.OooO0O0.OooO0o
        public boolean OooO00o(androidx.appcompat.widget.OooO0O0 oooO0O0, Intent intent) {
            OooO0o oooO0o = OooO0o.this;
            OooO00o oooO00o = oooO0o.OooO;
            if (oooO00o == null) {
                return false;
            }
            oooO00o.OooO00o(oooO0o, intent);
            return false;
        }
    }

    public class OooO0OO implements MenuItem.OnMenuItemClickListener {
        public OooO0OO() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            OooO0o oooO0o = OooO0o.this;
            Intent intentOooO0O0 = androidx.appcompat.widget.OooO0O0.OooO0Oo(oooO0o.OooO0oO, oooO0o.OooO0oo).OooO0O0(menuItem.getItemId());
            if (intentOooO0O0 == null) {
                return true;
            }
            String action = intentOooO0O0.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                OooO0o.this.OooOOo(intentOooO0O0);
            }
            OooO0o.this.OooO0oO.startActivity(intentOooO0O0);
            return true;
        }
    }

    public OooO0o(Context context) {
        super(context);
        this.OooO0o0 = 4;
        this.OooO0o = new OooO0OO();
        this.OooO0oo = OooOO0o;
        this.OooO0oO = context;
    }

    @Override // com.ninja.engine.AbstractC2289o000OO00
    public boolean OooO0O0() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC2289o000OO00
    public View OooO0Oo() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.OooO0oO);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(androidx.appcompat.widget.OooO0O0.OooO0Oo(this.OooO0oO, this.OooO0oo));
        }
        TypedValue typedValue = new TypedValue();
        this.OooO0oO.getTheme().resolveAttribute(C5554yj.OooO0O0.OooOoOO, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(C2503o00o0o0O.OooO0O0(this.OooO0oO, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(C5554yj.OooOO0O.OooOoO);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(C5554yj.OooOO0O.OooOoO0);
        return activityChooserView;
    }

    @Override // com.ninja.engine.AbstractC2289o000OO00
    public void OooO0oO(SubMenu subMenu) {
        subMenu.clear();
        androidx.appcompat.widget.OooO0O0 oooO0O0OooO0Oo = androidx.appcompat.widget.OooO0O0.OooO0Oo(this.OooO0oO, this.OooO0oo);
        PackageManager packageManager = this.OooO0oO.getPackageManager();
        int iOooO0o = oooO0O0OooO0Oo.OooO0o();
        int iMin = Math.min(iOooO0o, this.OooO0o0);
        for (int i = 0; i < iMin; i++) {
            ResolveInfo resolveInfoOooO0o0 = oooO0O0OooO0Oo.OooO0o0(i);
            subMenu.add(0, i, i, resolveInfoOooO0o0.loadLabel(packageManager)).setIcon(resolveInfoOooO0o0.loadIcon(packageManager)).setOnMenuItemClickListener(this.OooO0o);
        }
        if (iMin < iOooO0o) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.OooO0oO.getString(C5554yj.OooOO0O.OooO0o0));
            for (int i2 = 0; i2 < iOooO0o; i2++) {
                ResolveInfo resolveInfoOooO0o1 = oooO0O0OooO0Oo.OooO0o0(i2);
                subMenuAddSubMenu.add(0, i2, i2, resolveInfoOooO0o1.loadLabel(packageManager)).setIcon(resolveInfoOooO0o1.loadIcon(packageManager)).setOnMenuItemClickListener(this.OooO0o);
            }
        }
    }

    public final void OooOOO() {
        if (this.OooO == null) {
            return;
        }
        if (this.OooOO0 == null) {
            this.OooOO0 = new OooO0O0();
        }
        androidx.appcompat.widget.OooO0O0.OooO0Oo(this.OooO0oO, this.OooO0oo).OooOo0(this.OooOO0);
    }

    public void OooOOOO(OooO00o oooO00o) {
        this.OooO = oooO00o;
        OooOOO();
    }

    public void OooOOOo(String str) {
        this.OooO0oo = str;
        OooOOO();
    }

    public void OooOOo(Intent intent) {
        intent.addFlags(134742016);
    }

    public void OooOOo0(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                OooOOo(intent);
            }
        }
        androidx.appcompat.widget.OooO0O0.OooO0Oo(this.OooO0oO, this.OooO0oo).OooOo00(intent);
    }
}
