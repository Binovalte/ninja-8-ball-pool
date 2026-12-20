package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.C0300OooOo0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.C0980Qj;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C3921oOoo0OOO;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2151mv;
import com.ninja.engine.InterfaceC2257o0000o;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import com.ninja.engine.InterfaceC5553yi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public static final int Oooo = 1;
    public static final int Oooo0o = 0;
    public static final int Oooo0oO = 1;
    public static final int Oooo0oo = 0;
    public static final int OoooO0 = -1;
    public static final int OoooO00 = 2;
    public static boolean OoooO0O = true;
    public final Rect OooOOoo;
    public RecyclerView.OooOO0 OooOo;
    public androidx.viewpager2.widget.OooO00o OooOo0;
    public final Rect OooOo00;
    public int OooOo0O;
    public boolean OooOo0o;
    public int OooOoO;
    public LinearLayoutManager OooOoO0;
    public Parcelable OooOoOO;
    public C0300OooOo0 OooOoo;
    public RecyclerView OooOoo0;
    public C0339OooO0o0 OooOooO;
    public androidx.viewpager2.widget.OooO00o OooOooo;
    public boolean Oooo0;
    public C3921oOoo0OOO Oooo000;
    public C0338OooO0Oo Oooo00O;
    public RecyclerView.OooOOO0 Oooo00o;
    public boolean Oooo0O0;
    public int Oooo0OO;
    public AbstractC0341OooO0o0 Oooo0o0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC4663ooOoOooO(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO {
    }

    public class OooO00o extends AbstractC0342OooO0oO {
        public OooO00o() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0342OooO0oO, androidx.recyclerview.widget.RecyclerView.OooOO0
        public void OooO00o() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.OooOo0o = true;
            viewPager2.OooOooO.OooOOO();
        }
    }

    public class OooO0O0 extends OooOO0 {
        public OooO0O0() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO00o(int i) {
            if (i == 0) {
                ViewPager2.this.OooOoO0();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO0OO(int i) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.OooOo0O != i) {
                viewPager2.OooOo0O = i;
                viewPager2.Oooo0o0.OooOOo();
            }
        }
    }

    public class OooO0OO extends OooOO0 {
        public OooO0OO() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
        public void OooO0OO(int i) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.OooOoo0.requestFocus(2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooO0Oo, reason: case insensitive filesystem */
    public class C0340OooO0Oo implements RecyclerView.InterfaceC0319OooOOo {
        public C0340OooO0Oo() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0319OooOOo
        public void OooO0O0(@InterfaceC1485da View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0319OooOOo
        public void OooO0Oo(@InterfaceC1485da View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c0320OooOOo0).width != -1 || ((ViewGroup.MarginLayoutParams) c0320OooOOo0).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    public class OooO0o extends AbstractC0341OooO0o0 {
        public OooO0o() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public boolean OooO0O0(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.OooOO0o();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public boolean OooO0Oo() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOO0(@InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            if (ViewPager2.this.OooOO0o()) {
                return;
            }
            c2247o0000OOO.o000OO(C2247o0000OOO.OooO00o.OooOOoo);
            c2247o0000OOO.o000OO(C2247o0000OOO.OooO00o.OooOOo);
            c2247o0000OOO.oooo00o(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public boolean OooOO0o(int i) {
            if (OooO0O0(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public CharSequence OooOOOO() {
            if (OooO0Oo()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooO0o0, reason: case insensitive filesystem */
    public abstract class AbstractC0341OooO0o0 {
        public AbstractC0341OooO0o0() {
        }

        public void OooO(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        public boolean OooO00o() {
            return false;
        }

        public boolean OooO0O0(int i) {
            return false;
        }

        public boolean OooO0OO(int i, Bundle bundle) {
            return false;
        }

        public boolean OooO0Oo() {
            return false;
        }

        public void OooO0o(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
        }

        public void OooO0o0(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
        }

        public String OooO0oO() {
            throw new IllegalStateException("Not implemented.");
        }

        public void OooO0oo(@InterfaceC1485da androidx.viewpager2.widget.OooO00o oooO00o, @InterfaceC1485da RecyclerView recyclerView) {
        }

        public boolean OooOO0o(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        public void OooOOO() {
        }

        public boolean OooOOO0(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        public CharSequence OooOOOO() {
            throw new IllegalStateException("Not implemented.");
        }

        public void OooOOOo(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        }

        public void OooOOo() {
        }

        public void OooOOo0() {
        }

        public void OooOOoo() {
        }

        public void OooOo00() {
        }

        public /* synthetic */ AbstractC0341OooO0o0(ViewPager2 viewPager2, OooO00o oooO00o) {
            this();
        }

        public void OooOO0(@InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        }

        public void OooOO0O(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooO0oO, reason: case insensitive filesystem */
    public static abstract class AbstractC0342OooO0oO extends RecyclerView.OooOO0 {
        public AbstractC0342OooO0oO() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public abstract void OooO00o();

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0O0(int i, int i2) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0OO(int i, int i2, @InterfaceC0711Ka Object obj) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0Oo(int i, int i2) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0o(int i, int i2) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0o0(int i, int i2, int i3) {
            OooO00o();
        }

        public /* synthetic */ AbstractC0342OooO0oO(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooO0oo, reason: case insensitive filesystem */
    public class C0343OooO0oo extends LinearLayoutManager {
        public C0343OooO0oo(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
        public void o0000o(@InterfaceC1485da RecyclerView.OooOo oooOo, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.o0000o(oooOo, c0330OooOooO, c2247o0000OOO);
            ViewPager2.this.Oooo0o0.OooOO0(c2247o0000OOO);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
        public void o0000oOo(@InterfaceC1485da RecyclerView.OooOo oooOo, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            ViewPager2.this.Oooo0o0.OooOO0O(view, c2247o0000OOO);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
        public boolean o000O0oo(@InterfaceC1485da RecyclerView.OooOo oooOo, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, int i, @InterfaceC0711Ka Bundle bundle) {
            return ViewPager2.this.Oooo0o0.OooO0O0(i) ? ViewPager2.this.Oooo0o0.OooOO0o(i) : super.o000O0oo(oooOo, c0330OooOooO, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
        public boolean o000Ooo0(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, @InterfaceC1485da Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void o000ooOO(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.o000ooOO(c0330OooOooO, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }
    }

    public static abstract class OooOO0 {
        public void OooO00o(int i) {
        }

        public void OooO0O0(int i, float f, @InterfaceC5553yi int i2) {
        }

        public void OooO0OO(int i) {
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0O {
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOO0o, reason: case insensitive filesystem */
    public class C0344OooOO0o extends AbstractC0341OooO0o0 {
        public final InterfaceC2257o0000o OooO0O0;
        public final InterfaceC2257o0000o OooO0OO;
        public RecyclerView.OooOO0 OooO0Oo;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOO0o$OooO00o */
        public class OooO00o implements InterfaceC2257o0000o {
            public OooO00o() {
            }

            @Override // com.ninja.engine.InterfaceC2257o0000o
            public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC2257o0000o.OooO00o oooO00o) {
                C0344OooOO0o.this.OooOo(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOO0o$OooO0O0 */
        public class OooO0O0 implements InterfaceC2257o0000o {
            public OooO0O0() {
            }

            @Override // com.ninja.engine.InterfaceC2257o0000o
            public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC0711Ka InterfaceC2257o0000o.OooO00o oooO00o) {
                C0344OooOO0o.this.OooOo(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOO0o$OooO0OO */
        public class OooO0OO extends AbstractC0342OooO0oO {
            public OooO0OO() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0342OooO0oO, androidx.recyclerview.widget.RecyclerView.OooOO0
            public void OooO00o() {
                C0344OooOO0o.this.OooOoO0();
            }
        }

        public C0344OooOO0o() {
            super(ViewPager2.this, null);
            this.OooO0O0 = new OooO00o();
            this.OooO0OO = new OooO0O0();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooO(AccessibilityNodeInfo accessibilityNodeInfo) {
            C2247o0000OOO c2247o0000OOOO000oooO = C2247o0000OOO.o000oooO(accessibilityNodeInfo);
            OooOo0(c2247o0000OOOO000oooO);
            OooOo0o(c2247o0000OOOO000oooO);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public boolean OooO00o() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public boolean OooO0OO(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooO0o(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
            if (abstractC0314OooO0oo != null) {
                abstractC0314OooO0oo.Oooo0(this.OooO0Oo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooO0o0(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
            OooOoO0();
            if (abstractC0314OooO0oo != null) {
                abstractC0314OooO0oo.Oooo000(this.OooO0Oo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public String OooO0oO() {
            if (OooO00o()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooO0oo(@InterfaceC1485da androidx.viewpager2.widget.OooO00o oooO00o, @InterfaceC1485da RecyclerView recyclerView) {
            recyclerView.setImportantForAccessibility(2);
            this.OooO0Oo = new OooO0OO();
            if (ViewPager2.this.getImportantForAccessibility() == 0) {
                ViewPager2.this.setImportantForAccessibility(1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOO0O(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            OooOo0O(view, c2247o0000OOO);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOOO() {
            OooOoO0();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public boolean OooOOO0(int i, Bundle bundle) {
            if (!OooO0OO(i, bundle)) {
                throw new IllegalStateException();
            }
            OooOo(i == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOOOo(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(OooO0oO());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOOo() {
            OooOoO0();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOOo0() {
            OooOoO0();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOOoo() {
            OooOoO0();
        }

        public void OooOo(int i) {
            if (ViewPager2.this.OooOO0o()) {
                ViewPager2.this.OooOo00(i, true);
            }
        }

        public final void OooOo0(C2247o0000OOO c2247o0000OOO) {
            int iOooO0oO;
            int iOooO0oO2;
            if (ViewPager2.this.getAdapter() != null) {
                iOooO0oO2 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    iOooO0oO2 = ViewPager2.this.getAdapter().OooO0oO();
                    iOooO0oO = 1;
                } else {
                    iOooO0oO = ViewPager2.this.getAdapter().OooO0oO();
                }
            } else {
                iOooO0oO = 0;
                iOooO0oO2 = 0;
            }
            c2247o0000OOO.o0000oo0(C2247o0000OOO.OooO0o.OooO0oo(iOooO0oO2, iOooO0oO, false, 0));
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0341OooO0o0
        public void OooOo00() {
            OooOoO0();
        }

        public final void OooOo0O(View view, C2247o0000OOO c2247o0000OOO) {
            c2247o0000OOO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.OooOoO0.o0ooOoO(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.OooOoO0.o0ooOoO(view) : 0, 1, false, false));
        }

        public final void OooOo0o(C2247o0000OOO c2247o0000OOO) {
            int iOooO0oO;
            RecyclerView.AbstractC0314OooO0oo adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (iOooO0oO = adapter.OooO0oO()) == 0 || !ViewPager2.this.OooOO0o()) {
                return;
            }
            if (ViewPager2.this.OooOo0O > 0) {
                c2247o0000OOO.OooO00o(8192);
            }
            if (ViewPager2.this.OooOo0O < iOooO0oO - 1) {
                c2247o0000OOO.OooO00o(4096);
            }
            c2247o0000OOO.oooo00o(true);
        }

        public void OooOoO0() {
            int iOooO0oO;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = R.id.accessibilityActionPageLeft;
            C1864jG.o000O0Oo(viewPager2, R.id.accessibilityActionPageLeft);
            C1864jG.o000O0Oo(viewPager2, R.id.accessibilityActionPageRight);
            C1864jG.o000O0Oo(viewPager2, R.id.accessibilityActionPageUp);
            C1864jG.o000O0Oo(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (iOooO0oO = ViewPager2.this.getAdapter().OooO0oO()) == 0 || !ViewPager2.this.OooOO0o()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.OooOo0O < iOooO0oO - 1) {
                    C1864jG.o000O0o0(viewPager2, new C2247o0000OOO.OooO00o(R.id.accessibilityActionPageDown, null), null, this.OooO0O0);
                }
                if (ViewPager2.this.OooOo0O > 0) {
                    C1864jG.o000O0o0(viewPager2, new C2247o0000OOO.OooO00o(R.id.accessibilityActionPageUp, null), null, this.OooO0OO);
                    return;
                }
                return;
            }
            boolean zOooOO0O = ViewPager2.this.OooOO0O();
            int i2 = zOooOO0O ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (zOooOO0O) {
                i = R.id.accessibilityActionPageRight;
            }
            if (ViewPager2.this.OooOo0O < iOooO0oO - 1) {
                C1864jG.o000O0o0(viewPager2, new C2247o0000OOO.OooO00o(i2, null), null, this.OooO0O0);
            }
            if (ViewPager2.this.OooOo0O > 0) {
                C1864jG.o000O0o0(viewPager2, new C2247o0000OOO.OooO00o(i, null), null, this.OooO0OO);
            }
        }
    }

    public class OooOOO extends C0300OooOo0 {
        public OooOOO() {
        }

        @Override // androidx.recyclerview.widget.C0300OooOo0, androidx.recyclerview.widget.AbstractC0304OooOoO0
        @InterfaceC0711Ka
        public View OooO0oo(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
            if (ViewPager2.this.OooOO0()) {
                return null;
            }
            return super.OooO0oo(abstractC0317OooOOOo);
        }
    }

    public interface OooOOO0 {
        void OooO00o(@InterfaceC1485da View view, float f);
    }

    public class OooOOOO extends RecyclerView {
        public OooOOOO(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @InterfaceC1300am(23)
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.Oooo0o0.OooO0Oo() ? ViewPager2.this.Oooo0o0.OooOOOO() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.OooOo0O);
            accessibilityEvent.setToIndex(ViewPager2.this.OooOo0O);
            ViewPager2.this.Oooo0o0.OooOOOo(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.OooOO0o() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.OooOO0o() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOOOo, reason: case insensitive filesystem */
    public static class C0345OooOOOo extends View.BaseSavedState {
        public static final Parcelable.Creator<C0345OooOOOo> CREATOR = new OooO00o();
        public int OooOOoo;
        public Parcelable OooOo0;
        public int OooOo00;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOOOo$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C0345OooOOOo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0345OooOOOo createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0345OooOOOo createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new C0345OooOOOo(parcel, classLoader) : new C0345OooOOOo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C0345OooOOOo[] newArray(int i) {
                return new C0345OooOOOo[i];
            }
        }

        public C0345OooOOOo(Parcel parcel) {
            super(parcel);
            OooO00o(parcel, null);
        }

        public final void OooO00o(Parcel parcel, ClassLoader classLoader) {
            this.OooOOoo = parcel.readInt();
            this.OooOo00 = parcel.readInt();
            this.OooOo0 = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOOoo);
            parcel.writeInt(this.OooOo00);
            parcel.writeParcelable(this.OooOo0, i);
        }

        @InterfaceC1300am(24)
        @SuppressLint({"ClassVerificationFailure"})
        public C0345OooOOOo(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            OooO00o(parcel, classLoader);
        }

        public C0345OooOOOo(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOOo, reason: case insensitive filesystem */
    public static class RunnableC0346OooOOo implements Runnable {
        public final int OooOOoo;
        public final RecyclerView OooOo00;

        public RunnableC0346OooOOo(int i, RecyclerView recyclerView) {
            this.OooOOoo = i;
            this.OooOo00 = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOo00.oooo00o(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0347OooOOo0 {
    }

    public ViewPager2(@InterfaceC1485da Context context) {
        super(context);
        this.OooOOoo = new Rect();
        this.OooOo00 = new Rect();
        this.OooOo0 = new androidx.viewpager2.widget.OooO00o(3);
        this.OooOo0o = false;
        this.OooOo = new OooO00o();
        this.OooOoO = -1;
        this.Oooo00o = null;
        this.Oooo0 = false;
        this.Oooo0O0 = true;
        this.Oooo0OO = -1;
        OooO0oo(context, null);
    }

    public void OooO() {
        this.OooOoo0.o0000O00();
    }

    public void OooO00o(@InterfaceC1485da RecyclerView.OooOOOO oooOOOO) {
        this.OooOoo0.OooOOOo(oooOOOO);
    }

    public void OooO0O0(@InterfaceC1485da RecyclerView.OooOOOO oooOOOO, int i) {
        this.OooOoo0.OooOOo0(oooOOOO, i);
    }

    public boolean OooO0OO() {
        return this.Oooo000.OooO0O0();
    }

    public boolean OooO0Oo() {
        return this.Oooo000.OooO0Oo();
    }

    public boolean OooO0o(@SuppressLint({"SupportAnnotationUsage"}) @InterfaceC5553yi float f) {
        return this.Oooo000.OooO0o0(f);
    }

    public final RecyclerView.InterfaceC0319OooOOo OooO0o0() {
        return new C0340OooO0Oo();
    }

    @InterfaceC1485da
    public RecyclerView.OooOOOO OooO0oO(int i) {
        return this.OooOoo0.o000000o(i);
    }

    public final void OooO0oo(Context context, AttributeSet attributeSet) {
        this.Oooo0o0 = OoooO0O ? new C0344OooOO0o() : new OooO0o();
        OooOOOO oooOOOO = new OooOOOO(context);
        this.OooOoo0 = oooOOOO;
        oooOOOO.setId(View.generateViewId());
        this.OooOoo0.setDescendantFocusability(131072);
        C0343OooO0oo c0343OooO0oo = new C0343OooO0oo(context);
        this.OooOoO0 = c0343OooO0oo;
        this.OooOoo0.setLayoutManager(c0343OooO0oo);
        this.OooOoo0.setScrollingTouchSlop(1);
        OooOo0(context, attributeSet);
        this.OooOoo0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.OooOoo0.OooOOo(OooO0o0());
        C0339OooO0o0 c0339OooO0o0 = new C0339OooO0o0(this);
        this.OooOooO = c0339OooO0o0;
        this.Oooo000 = new C3921oOoo0OOO(this, c0339OooO0o0, this.OooOoo0);
        OooOOO oooOOO = new OooOOO();
        this.OooOoo = oooOOO;
        oooOOO.OooO0O0(this.OooOoo0);
        this.OooOoo0.OooOo00(this.OooOooO);
        androidx.viewpager2.widget.OooO00o oooO00o = new androidx.viewpager2.widget.OooO00o(3);
        this.OooOooo = oooO00o;
        this.OooOooO.OooOOo(oooO00o);
        OooO0O0 oooO0O0 = new OooO0O0();
        OooO0OO oooO0OO = new OooO0OO();
        this.OooOooo.OooO0Oo(oooO0O0);
        this.OooOooo.OooO0Oo(oooO0OO);
        this.Oooo0o0.OooO0oo(this.OooOooo, this.OooOoo0);
        this.OooOooo.OooO0Oo(this.OooOo0);
        C0338OooO0Oo c0338OooO0Oo = new C0338OooO0Oo(this.OooOoO0);
        this.Oooo00O = c0338OooO0Oo;
        this.OooOooo.OooO0Oo(c0338OooO0Oo);
        RecyclerView recyclerView = this.OooOoo0;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    public boolean OooOO0() {
        return this.Oooo000.OooO0o();
    }

    public boolean OooOO0O() {
        return this.OooOoO0.o00O0O() == 1;
    }

    public boolean OooOO0o() {
        return this.Oooo0O0;
    }

    public void OooOOO(@InterfaceC1485da OooOO0 oooOO0) {
        this.OooOo0.OooO0Oo(oooOO0);
    }

    public final void OooOOO0(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
        if (abstractC0314OooO0oo != null) {
            abstractC0314OooO0oo.Oooo000(this.OooOo);
        }
    }

    public void OooOOOO(@InterfaceC1485da RecyclerView.OooOOOO oooOOOO) {
        this.OooOoo0.o000O0o0(oooOOOO);
    }

    public void OooOOOo(int i) {
        this.OooOoo0.o000O0oO(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooOOo() {
        RecyclerView.AbstractC0314OooO0oo adapter;
        if (this.OooOoO == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.OooOoOO;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC2151mv) {
                ((InterfaceC2151mv) adapter).OooO0O0(parcelable);
            }
            this.OooOoOO = null;
        }
        int iMax = Math.max(0, Math.min(this.OooOoO, adapter.OooO0oO() - 1));
        this.OooOo0O = iMax;
        this.OooOoO = -1;
        this.OooOoo0.o000OoOO(iMax);
        this.Oooo0o0.OooOOO();
    }

    public void OooOOo0() {
        if (this.Oooo00O.OooO0Oo() == null) {
            return;
        }
        double dOooO0oO = this.OooOooO.OooO0oO();
        int i = (int) dOooO0oO;
        float f = (float) (dOooO0oO - ((double) i));
        this.Oooo00O.OooO0O0(i, f, Math.round(getPageSize() * f));
    }

    public void OooOOoo(int i, boolean z) {
        if (OooOO0()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        OooOo00(i, z);
    }

    public void OooOo(@InterfaceC1485da OooOO0 oooOO0) {
        this.OooOo0.OooO0o0(oooOO0);
    }

    public final void OooOo0(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0980Qj.OooO00o.OooO00o);
        C1864jG.o0OoO0o(this, context, C0980Qj.OooO00o.OooO00o, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(C0980Qj.OooO00o.OooO0O0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void OooOo00(int i, boolean z) {
        RecyclerView.AbstractC0314OooO0oo adapter = getAdapter();
        if (adapter == null) {
            if (this.OooOoO != -1) {
                this.OooOoO = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.OooO0oO() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.OooO0oO() - 1);
        if (iMin == this.OooOo0O && this.OooOooO.OooOO0O()) {
            return;
        }
        int i2 = this.OooOo0O;
        if (iMin == i2 && z) {
            return;
        }
        double dOooO0oO = i2;
        this.OooOo0O = iMin;
        this.Oooo0o0.OooOOo();
        if (!this.OooOooO.OooOO0O()) {
            dOooO0oO = this.OooOooO.OooO0oO();
        }
        this.OooOooO.OooOOOo(iMin, z);
        if (!z) {
            this.OooOoo0.o000OoOO(iMin);
            return;
        }
        double d = iMin;
        if (Math.abs(d - dOooO0oO) <= 3.0d) {
            this.OooOoo0.oooo00o(iMin);
            return;
        }
        this.OooOoo0.o000OoOO(d > dOooO0oO ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.OooOoo0;
        recyclerView.post(new RunnableC0346OooOOo(iMin, recyclerView));
    }

    public void OooOo0O() {
        View viewOooO0oo = this.OooOoo.OooO0oo(this.OooOoO0);
        if (viewOooO0oo == null) {
            return;
        }
        int[] iArrOooO0OO = this.OooOoo.OooO0OO(this.OooOoO0, viewOooO0oo);
        int i = iArrOooO0OO[0];
        if (i == 0 && iArrOooO0OO[1] == 0) {
            return;
        }
        this.OooOoo0.o000o000(i, iArrOooO0OO[1]);
    }

    public final void OooOo0o(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
        if (abstractC0314OooO0oo != null) {
            abstractC0314OooO0oo.Oooo0(this.OooOo);
        }
    }

    public void OooOoO0() {
        C0300OooOo0 c0300OooOo0 = this.OooOoo;
        if (c0300OooOo0 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewOooO0oo = c0300OooOo0.OooO0oo(this.OooOoO0);
        if (viewOooO0oo == null) {
            return;
        }
        int iO0ooOoO = this.OooOoO0.o0ooOoO(viewOooO0oo);
        if (iO0ooOoO != this.OooOo0O && getScrollState() == 0) {
            this.OooOooo.OooO0OO(iO0ooOoO);
        }
        this.OooOo0o = false;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.OooOoo0.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.OooOoo0.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof C0345OooOOOo) {
            int i = ((C0345OooOOOo) parcelable).OooOOoo;
            sparseArray.put(this.OooOoo0.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        OooOOo();
    }

    @Override // android.view.ViewGroup, android.view.View
    @InterfaceC1300am(23)
    public CharSequence getAccessibilityClassName() {
        return this.Oooo0o0.OooO00o() ? this.Oooo0o0.OooO0oO() : super.getAccessibilityClassName();
    }

    @InterfaceC0711Ka
    public RecyclerView.AbstractC0314OooO0oo getAdapter() {
        return this.OooOoo0.getAdapter();
    }

    public int getCurrentItem() {
        return this.OooOo0O;
    }

    public int getItemDecorationCount() {
        return this.OooOoo0.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.Oooo0OO;
    }

    public int getOrientation() {
        return this.OooOoO0.o00O0OOO() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.OooOoo0;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.OooOooO.OooO0oo();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.Oooo0o0.OooO(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.OooOoo0.getMeasuredWidth();
        int measuredHeight = this.OooOoo0.getMeasuredHeight();
        this.OooOOoo.left = getPaddingLeft();
        this.OooOOoo.right = (i3 - i) - getPaddingRight();
        this.OooOOoo.top = getPaddingTop();
        this.OooOOoo.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.OooOOoo, this.OooOo00);
        RecyclerView recyclerView = this.OooOoo0;
        Rect rect = this.OooOo00;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.OooOo0o) {
            OooOoO0();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.OooOoo0, i, i2);
        int measuredWidth = this.OooOoo0.getMeasuredWidth();
        int measuredHeight = this.OooOoo0.getMeasuredHeight();
        int measuredState = this.OooOoo0.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0345OooOOOo)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0345OooOOOo c0345OooOOOo = (C0345OooOOOo) parcelable;
        super.onRestoreInstanceState(c0345OooOOOo.getSuperState());
        this.OooOoO = c0345OooOOOo.OooOo00;
        this.OooOoOO = c0345OooOOOo.OooOo0;
    }

    @Override // android.view.View
    @InterfaceC0711Ka
    public Parcelable onSaveInstanceState() {
        C0345OooOOOo c0345OooOOOo = new C0345OooOOOo(super.onSaveInstanceState());
        c0345OooOOOo.OooOOoo = this.OooOoo0.getId();
        int i = this.OooOoO;
        if (i == -1) {
            i = this.OooOo0O;
        }
        c0345OooOOOo.OooOo00 = i;
        Parcelable parcelableOooO00o = this.OooOoOO;
        if (parcelableOooO00o != null) {
            c0345OooOOOo.OooOo0 = parcelableOooO00o;
        } else {
            Object adapter = this.OooOoo0.getAdapter();
            if (adapter instanceof InterfaceC2151mv) {
                parcelableOooO00o = ((InterfaceC2151mv) adapter).OooO00o();
                c0345OooOOOo.OooOo0 = parcelableOooO00o;
            }
        }
        return c0345OooOOOo;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, @InterfaceC0711Ka Bundle bundle) {
        return this.Oooo0o0.OooO0OO(i, bundle) ? this.Oooo0o0.OooOOO0(i, bundle) : super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo abstractC0314OooO0oo) {
        RecyclerView.AbstractC0314OooO0oo adapter = this.OooOoo0.getAdapter();
        this.Oooo0o0.OooO0o(adapter);
        OooOo0o(adapter);
        this.OooOoo0.setAdapter(abstractC0314OooO0oo);
        this.OooOo0O = 0;
        OooOOo();
        this.Oooo0o0.OooO0o0(abstractC0314OooO0oo);
        OooOOO0(abstractC0314OooO0oo);
    }

    public void setCurrentItem(int i) {
        OooOOoo(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.Oooo0o0.OooOOo0();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.Oooo0OO = i;
        this.OooOoo0.requestLayout();
    }

    public void setOrientation(int i) {
        this.OooOoO0.o00O(i);
        this.Oooo0o0.OooOOoo();
    }

    public void setPageTransformer(@InterfaceC0711Ka OooOOO0 oooOOO0) {
        boolean z = this.Oooo0;
        if (oooOOO0 != null) {
            if (!z) {
                this.Oooo00o = this.OooOoo0.getItemAnimator();
                this.Oooo0 = true;
            }
            this.OooOoo0.setItemAnimator(null);
        } else if (z) {
            this.OooOoo0.setItemAnimator(this.Oooo00o);
            this.Oooo00o = null;
            this.Oooo0 = false;
        }
        if (oooOOO0 == this.Oooo00O.OooO0Oo()) {
            return;
        }
        this.Oooo00O.OooO0o0(oooOOO0);
        OooOOo0();
    }

    public void setUserInputEnabled(boolean z) {
        this.Oooo0O0 = z;
        this.Oooo0o0.OooOo00();
    }

    public ViewPager2(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new Rect();
        this.OooOo00 = new Rect();
        this.OooOo0 = new androidx.viewpager2.widget.OooO00o(3);
        this.OooOo0o = false;
        this.OooOo = new OooO00o();
        this.OooOoO = -1;
        this.Oooo00o = null;
        this.Oooo0 = false;
        this.Oooo0O0 = true;
        this.Oooo0OO = -1;
        OooO0oo(context, attributeSet);
    }

    public ViewPager2(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new Rect();
        this.OooOo00 = new Rect();
        this.OooOo0 = new androidx.viewpager2.widget.OooO00o(3);
        this.OooOo0o = false;
        this.OooOo = new OooO00o();
        this.OooOoO = -1;
        this.Oooo00o = null;
        this.Oooo0 = false;
        this.Oooo0O0 = true;
        this.Oooo0OO = -1;
        OooO0oo(context, attributeSet);
    }

    @InterfaceC1300am(21)
    @SuppressLint({"ClassVerificationFailure"})
    public ViewPager2(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.OooOOoo = new Rect();
        this.OooOo00 = new Rect();
        this.OooOo0 = new androidx.viewpager2.widget.OooO00o(3);
        this.OooOo0o = false;
        this.OooOo = new OooO00o();
        this.OooOoO = -1;
        this.Oooo00o = null;
        this.Oooo0 = false;
        this.Oooo0O0 = true;
        this.Oooo0OO = -1;
        OooO0oo(context, attributeSet);
    }
}
