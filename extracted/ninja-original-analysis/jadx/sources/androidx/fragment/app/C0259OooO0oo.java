package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.AbstractC4196oo0O000o;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2066lj;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.C4209oo0O0OO;
import com.ninja.engine.C4210oo0O0OO0;
import com.ninja.engine.C4213oo0O0Oo0;
import com.ninja.engine.GG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.fragment.app.OooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0259OooO0oo {
    public static final String OooO = "android:view_state";
    public static final String OooO0o = "FragmentManager";
    public static final String OooO0oO = "android:target_req_state";
    public static final String OooO0oo = "android:target_state";
    public static final String OooOO0 = "android:view_registry_state";
    public static final String OooOO0O = "android:user_visible_hint";
    public final OooO0o OooO00o;
    public final C4209oo0O0OO OooO0O0;

    @InterfaceC1485da
    public final Fragment OooO0OO;
    public boolean OooO0Oo = false;
    public int OooO0o0 = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0oo$OooO00o */
    public class OooO00o implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View OooOOoo;

        public OooO00o(View view) {
            this.OooOOoo = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.OooOOoo.removeOnAttachStateChangeListener(this);
            C1864jG.o000O0oO(this.OooOOoo);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0oo$OooO0O0 */
    public static /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[AbstractC0265OooO0oo.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[AbstractC0265OooO0oo.OooO0O0.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[AbstractC0265OooO0oo.OooO0O0.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[AbstractC0265OooO0oo.OooO0O0.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[AbstractC0265OooO0oo.OooO0O0.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C0259OooO0oo(@InterfaceC1485da OooO0o oooO0o, @InterfaceC1485da C4209oo0O0OO c4209oo0O0OO, @InterfaceC1485da Fragment fragment) {
        this.OooO00o = oooO0o;
        this.OooO0O0 = c4209oo0O0OO;
        this.OooO0OO = fragment;
    }

    public void OooO() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("movefrom ATTACHED: ");
            sb.append(this.OooO0OO);
        }
        this.OooO0OO.o000Ooo();
        this.OooO00o.OooO0o0(this.OooO0OO, false);
        Fragment fragment = this.OooO0OO;
        fragment.OooOOoo = -1;
        fragment.Oooo0o = null;
        fragment.Oooo0oo = null;
        fragment.Oooo0o0 = null;
        if ((!fragment.OooOooo || fragment.o00oO0o()) && !this.OooO0O0.OooOOo0().OooOo0(this.OooO0OO)) {
            return;
        }
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("initState called for fragment: ");
            sb2.append(this.OooO0OO);
        }
        this.OooO0OO.o00O0O();
    }

    public void OooO00o() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto ACTIVITY_CREATED: ");
            sb.append(this.OooO0OO);
        }
        Fragment fragment = this.OooO0OO;
        fragment.o0000oO0(fragment.OooOo00);
        OooO0o oooO0o = this.OooO00o;
        Fragment fragment2 = this.OooO0OO;
        oooO0o.OooO00o(fragment2, fragment2.OooOo00, false);
    }

    public void OooO0O0() {
        int iOooOO0 = this.OooO0O0.OooOO0(this.OooO0OO);
        Fragment fragment = this.OooO0OO;
        fragment.OoooOoO.addView(fragment.OoooOoo, iOooOO0);
    }

    public void OooO0OO() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto ATTACHED: ");
            sb.append(this.OooO0OO);
        }
        Fragment fragment = this.OooO0OO;
        Fragment fragment2 = fragment.OooOoO;
        C0259OooO0oo c0259OooO0ooOooOOOO = null;
        if (fragment2 != null) {
            C0259OooO0oo c0259OooO0ooOooOOOO2 = this.OooO0O0.OooOOOO(fragment2.OooOo);
            if (c0259OooO0ooOooOOOO2 == null) {
                throw new IllegalStateException("Fragment " + this.OooO0OO + " declared target fragment " + this.OooO0OO.OooOoO + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.OooO0OO;
            fragment3.OooOoOO = fragment3.OooOoO.OooOo;
            fragment3.OooOoO = null;
            c0259OooO0ooOooOOOO = c0259OooO0ooOooOOOO2;
        } else {
            String str = fragment.OooOoOO;
            if (str != null && (c0259OooO0ooOooOOOO = this.OooO0O0.OooOOOO(str)) == null) {
                throw new IllegalStateException("Fragment " + this.OooO0OO + " declared target fragment " + this.OooO0OO.OooOoOO + " that does not belong to this FragmentManager!");
            }
        }
        if (c0259OooO0ooOooOOOO != null) {
            c0259OooO0ooOooOOOO.OooOOO0();
        }
        Fragment fragment4 = this.OooO0OO;
        fragment4.Oooo0o = fragment4.Oooo0o0.o00000OO();
        Fragment fragment5 = this.OooO0OO;
        fragment5.Oooo0oo = fragment5.Oooo0o0.o0000Ooo();
        this.OooO00o.OooO0oO(this.OooO0OO, false);
        this.OooO0OO.o0000oOO();
        this.OooO00o.OooO0O0(this.OooO0OO, false);
    }

    public int OooO0Oo() {
        Fragment fragment = this.OooO0OO;
        if (fragment.Oooo0o0 == null) {
            return fragment.OooOOoo;
        }
        int iMin = this.OooO0o0;
        int i = OooO0O0.OooO00o[fragment.Ooooooo.ordinal()];
        if (i != 1) {
            if (i == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i != 3) {
                iMin = i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.OooO0OO;
        if (fragment2.Oooo00O) {
            if (fragment2.Oooo00o) {
                iMin = Math.max(this.OooO0o0, 2);
                View view = this.OooO0OO.OoooOoo;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.OooO0o0 < 4 ? Math.min(iMin, fragment2.OooOOoo) : Math.min(iMin, 1);
            }
        }
        if (!this.OooO0OO.OooOooO) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.OooO0OO;
        ViewGroup viewGroup = fragment3.OoooOoO;
        OooOO0O.C0261OooO0o0.OooO0O0 oooO0O0OooOO0o = viewGroup != null ? OooOO0O.OooOOO(viewGroup, fragment3.Oooo0o()).OooOO0o(this) : null;
        if (oooO0O0OooOO0o == OooOO0O.C0261OooO0o0.OooO0O0.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (oooO0O0OooOO0o == OooOO0O.C0261OooO0o0.OooO0O0.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.OooO0OO;
            if (fragment4.OooOooo) {
                iMin = fragment4.o00oO0o() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.OooO0OO;
        if (fragment5.Ooooo00 && fragment5.OooOOoo < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("computeExpectedState() of ");
            sb.append(iMin);
            sb.append(" for ");
            sb.append(this.OooO0OO);
        }
        return iMin;
    }

    public void OooO0o() {
        String resourceName;
        if (this.OooO0OO.Oooo00O) {
            return;
        }
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto CREATE_VIEW: ");
            sb.append(this.OooO0OO);
        }
        Fragment fragment = this.OooO0OO;
        LayoutInflater layoutInflaterO000O0O = fragment.o000O0O(fragment.OooOo00);
        Fragment fragment2 = this.OooO0OO;
        ViewGroup viewGroup = fragment2.OoooOoO;
        if (viewGroup == null) {
            int i = fragment2.OoooO00;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.OooO0OO + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.Oooo0o0.o000000().OooO(this.OooO0OO.OoooO00);
                if (viewGroup == null) {
                    Fragment fragment3 = this.OooO0OO;
                    if (!fragment3.Oooo0) {
                        try {
                            resourceName = fragment3.OoooO0O().getResourceName(this.OooO0OO.OoooO00);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = C3819oOoO0oo.OooO00o;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.OooO0OO.OoooO00) + " (" + resourceName + ") for fragment " + this.OooO0OO);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C4213oo0O0Oo0.OooOOo(this.OooO0OO, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.OooO0OO;
        fragment4.OoooOoO = viewGroup;
        fragment4.o000O000(layoutInflaterO000O0O, viewGroup, fragment4.OooOo00);
        View view = this.OooO0OO.OoooOoo;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.OooO0OO;
            fragment5.OoooOoo.setTag(C2066lj.OooO0OO.OooO00o, fragment5);
            if (viewGroup != null) {
                OooO0O0();
            }
            Fragment fragment6 = this.OooO0OO;
            if (fragment6.OoooO0O) {
                fragment6.OoooOoo.setVisibility(8);
            }
            if (C1864jG.o0000oo(this.OooO0OO.OoooOoo)) {
                C1864jG.o000O0oO(this.OooO0OO.OoooOoo);
            } else {
                View view2 = this.OooO0OO.OoooOoo;
                view2.addOnAttachStateChangeListener(new OooO00o(view2));
            }
            this.OooO0OO.o0OoO0o();
            OooO0o oooO0o = this.OooO00o;
            Fragment fragment7 = this.OooO0OO;
            oooO0o.OooOOO0(fragment7, fragment7.OoooOoo, fragment7.OooOo00, false);
            int visibility = this.OooO0OO.OoooOoo.getVisibility();
            this.OooO0OO.o000oo0o(this.OooO0OO.OoooOoo.getAlpha());
            Fragment fragment8 = this.OooO0OO;
            if (fragment8.OoooOoO != null && visibility == 0) {
                View viewFindFocus = fragment8.OoooOoo.findFocus();
                if (viewFindFocus != null) {
                    this.OooO0OO.o000o0oO(viewFindFocus);
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("requestFocus: Saved focused view ");
                        sb2.append(viewFindFocus);
                        sb2.append(" for Fragment ");
                        sb2.append(this.OooO0OO);
                    }
                }
                this.OooO0OO.OoooOoo.setAlpha(0.0f);
            }
        }
        this.OooO0OO.OooOOoo = 2;
    }

    public void OooO0o0() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto CREATED: ");
            sb.append(this.OooO0OO);
        }
        Fragment fragment = this.OooO0OO;
        if (fragment.Oooooo) {
            fragment.o000o000(fragment.OooOo00);
            this.OooO0OO.OooOOoo = 1;
            return;
        }
        this.OooO00o.OooO0oo(fragment, fragment.OooOo00, false);
        Fragment fragment2 = this.OooO0OO;
        fragment2.o0000ooO(fragment2.OooOo00);
        OooO0o oooO0o = this.OooO00o;
        Fragment fragment3 = this.OooO0OO;
        oooO0o.OooO0OO(fragment3, fragment3.OooOo00, false);
    }

    public void OooO0oO() {
        Fragment fragmentOooO0o;
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("movefrom CREATED: ");
            sb.append(this.OooO0OO);
        }
        Fragment fragment = this.OooO0OO;
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.OooOooo && !fragment.o00oO0o();
        if (z) {
            Fragment fragment2 = this.OooO0OO;
            if (!fragment2.Oooo000) {
                this.OooO0O0.OooOoo(fragment2.OooOo, null);
            }
        }
        if (!z && !this.OooO0O0.OooOOo0().OooOo0(this.OooO0OO)) {
            String str = this.OooO0OO.OooOoOO;
            if (str != null && (fragmentOooO0o = this.OooO0O0.OooO0o(str)) != null && fragmentOooO0o.OoooOO0) {
                this.OooO0OO.OooOoO = fragmentOooO0o;
            }
            this.OooO0OO.OooOOoo = 0;
            return;
        }
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.OooO0OO.Oooo0o;
        if (abstractC4196oo0O000o instanceof GG) {
            zIsChangingConfigurations = this.OooO0O0.OooOOo0().OooOOo0();
        } else if (abstractC4196oo0O000o.OooOOO0() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC4196oo0O000o.OooOOO0()).isChangingConfigurations();
        }
        if ((z && !this.OooO0OO.Oooo000) || zIsChangingConfigurations) {
            this.OooO0O0.OooOOo0().OooO0oo(this.OooO0OO);
        }
        this.OooO0OO.o000OoO();
        this.OooO00o.OooO0Oo(this.OooO0OO, false);
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.OooOO0o()) {
            if (c0259OooO0oo != null) {
                Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
                if (this.OooO0OO.OooOo.equals(fragmentOooOO0O.OooOoOO)) {
                    fragmentOooOO0O.OooOoO = this.OooO0OO;
                    fragmentOooOO0O.OooOoOO = null;
                }
            }
        }
        Fragment fragment3 = this.OooO0OO;
        String str2 = fragment3.OooOoOO;
        if (str2 != null) {
            fragment3.OooOoO = this.OooO0O0.OooO0o(str2);
        }
        this.OooO0O0.OooOo00(this);
    }

    public void OooO0oo() {
        View view;
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("movefrom CREATE_VIEW: ");
            sb.append(this.OooO0OO);
        }
        Fragment fragment = this.OooO0OO;
        ViewGroup viewGroup = fragment.OoooOoO;
        if (viewGroup != null && (view = fragment.OoooOoo) != null) {
            viewGroup.removeView(view);
        }
        this.OooO0OO.o000O0o();
        this.OooO00o.OooOOO(this.OooO0OO, false);
        Fragment fragment2 = this.OooO0OO;
        fragment2.OoooOoO = null;
        fragment2.OoooOoo = null;
        fragment2.ooOO = null;
        fragment2.o00O0O.OooOOo(null);
        this.OooO0OO.Oooo00o = false;
    }

    public void OooOO0() {
        Fragment fragment = this.OooO0OO;
        if (fragment.Oooo00O && fragment.Oooo00o && !fragment.Oooo0O0) {
            if (FragmentManager.o0000O(3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("moveto CREATE_VIEW: ");
                sb.append(this.OooO0OO);
            }
            Fragment fragment2 = this.OooO0OO;
            fragment2.o000O000(fragment2.o000O0O(fragment2.OooOo00), null, this.OooO0OO.OooOo00);
            View view = this.OooO0OO.OoooOoo;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.OooO0OO;
                fragment3.OoooOoo.setTag(C2066lj.OooO0OO.OooO00o, fragment3);
                Fragment fragment4 = this.OooO0OO;
                if (fragment4.OoooO0O) {
                    fragment4.OoooOoo.setVisibility(8);
                }
                this.OooO0OO.o0OoO0o();
                OooO0o oooO0o = this.OooO00o;
                Fragment fragment5 = this.OooO0OO;
                oooO0o.OooOOO0(fragment5, fragment5.OoooOoo, fragment5.OooOo00, false);
                this.OooO0OO.OooOOoo = 2;
            }
        }
    }

    @InterfaceC1485da
    public Fragment OooOO0O() {
        return this.OooO0OO;
    }

    public final boolean OooOO0o(@InterfaceC1485da View view) {
        if (view == this.OooO0OO.OoooOoo) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.OooO0OO.OoooOoo) {
                return true;
            }
        }
        return false;
    }

    public void OooOOO() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("movefrom RESUMED: ");
            sb.append(this.OooO0OO);
        }
        this.OooO0OO.o000O0Oo();
        this.OooO00o.OooO0o(this.OooO0OO, false);
    }

    public void OooOOO0() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.OooO0Oo) {
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Ignoring re-entrant call to moveToExpectedState() for ");
                sb.append(OooOO0O());
                return;
            }
            return;
        }
        try {
            this.OooO0Oo = true;
            boolean z = false;
            while (true) {
                int iOooO0Oo = OooO0Oo();
                Fragment fragment = this.OooO0OO;
                int i = fragment.OooOOoo;
                if (iOooO0Oo == i) {
                    if (!z && i == -1 && fragment.OooOooo && !fragment.o00oO0o() && !this.OooO0OO.Oooo000) {
                        if (FragmentManager.o0000O(3)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Cleaning up state of never attached fragment: ");
                            sb2.append(this.OooO0OO);
                        }
                        this.OooO0O0.OooOOo0().OooO0oo(this.OooO0OO);
                        this.OooO0O0.OooOo00(this);
                        if (FragmentManager.o0000O(3)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("initState called for fragment: ");
                            sb3.append(this.OooO0OO);
                        }
                        this.OooO0OO.o00O0O();
                    }
                    Fragment fragment2 = this.OooO0OO;
                    if (fragment2.OooooOo) {
                        if (fragment2.OoooOoo != null && (viewGroup = fragment2.OoooOoO) != null) {
                            OooOO0O oooOO0OOooOOO = OooOO0O.OooOOO(viewGroup, fragment2.Oooo0o());
                            if (this.OooO0OO.OoooO0O) {
                                oooOO0OOooOOO.OooO0OO(this);
                            } else {
                                oooOO0OOooOOO.OooO0o0(this);
                            }
                        }
                        Fragment fragment3 = this.OooO0OO;
                        FragmentManager fragmentManager = fragment3.Oooo0o0;
                        if (fragmentManager != null) {
                            fragmentManager.o0000O0O(fragment3);
                        }
                        Fragment fragment4 = this.OooO0OO;
                        fragment4.OooooOo = false;
                        fragment4.o0000oo(fragment4.OoooO0O);
                        this.OooO0OO.Oooo0oO.OoooO00();
                    }
                    return;
                }
                if (iOooO0Oo <= i) {
                    switch (i - 1) {
                        case -1:
                            OooO();
                            break;
                        case 0:
                            if (fragment.Oooo000 && this.OooO0O0.OooOOo(fragment.OooOo) == null) {
                                OooOOoo();
                            }
                            OooO0oO();
                            break;
                        case 1:
                            OooO0oo();
                            this.OooO0OO.OooOOoo = 1;
                            break;
                        case 2:
                            fragment.Oooo00o = false;
                            fragment.OooOOoo = 2;
                            break;
                        case 3:
                            if (FragmentManager.o0000O(3)) {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("movefrom ACTIVITY_CREATED: ");
                                sb4.append(this.OooO0OO);
                            }
                            Fragment fragment5 = this.OooO0OO;
                            if (fragment5.Oooo000) {
                                OooOOoo();
                            } else if (fragment5.OoooOoo != null && fragment5.OooOo0 == null) {
                                OooOo00();
                            }
                            Fragment fragment6 = this.OooO0OO;
                            if (fragment6.OoooOoo != null && (viewGroup2 = fragment6.OoooOoO) != null) {
                                OooOO0O.OooOOO(viewGroup2, fragment6.Oooo0o()).OooO0Oo(this);
                            }
                            this.OooO0OO.OooOOoo = 3;
                            break;
                        case 4:
                            OooOo0o();
                            break;
                        case 5:
                            fragment.OooOOoo = 5;
                            break;
                        case 6:
                            OooOOO();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            OooO0OO();
                            break;
                        case 1:
                            OooO0o0();
                            break;
                        case 2:
                            OooOO0();
                            OooO0o();
                            break;
                        case 3:
                            OooO00o();
                            break;
                        case 4:
                            if (fragment.OoooOoo != null && (viewGroup3 = fragment.OoooOoO) != null) {
                                OooOO0O.OooOOO(viewGroup3, fragment.Oooo0o()).OooO0O0(OooOO0O.C0261OooO0o0.OooO0OO.OooO0Oo(this.OooO0OO.OoooOoo.getVisibility()), this);
                            }
                            this.OooO0OO.OooOOoo = 4;
                            break;
                        case 5:
                            OooOo0O();
                            break;
                        case 6:
                            fragment.OooOOoo = 6;
                            break;
                        case 7:
                            OooOOOo();
                            break;
                    }
                }
                z = true;
            }
        } finally {
            this.OooO0Oo = false;
        }
    }

    public void OooOOOO(@InterfaceC1485da ClassLoader classLoader) {
        Bundle bundle = this.OooO0OO.OooOo00;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.OooO0OO;
        fragment.OooOo0 = fragment.OooOo00.getSparseParcelableArray(OooO);
        Fragment fragment2 = this.OooO0OO;
        fragment2.OooOo0O = fragment2.OooOo00.getBundle(OooOO0);
        Fragment fragment3 = this.OooO0OO;
        fragment3.OooOoOO = fragment3.OooOo00.getString(OooO0oo);
        Fragment fragment4 = this.OooO0OO;
        if (fragment4.OooOoOO != null) {
            fragment4.OooOoo0 = fragment4.OooOo00.getInt(OooO0oO, 0);
        }
        Fragment fragment5 = this.OooO0OO;
        Boolean bool = fragment5.OooOo0o;
        if (bool != null) {
            fragment5.Ooooo0o = bool.booleanValue();
            this.OooO0OO.OooOo0o = null;
        } else {
            fragment5.Ooooo0o = fragment5.OooOo00.getBoolean(OooOO0O, true);
        }
        Fragment fragment6 = this.OooO0OO;
        if (fragment6.Ooooo0o) {
            return;
        }
        fragment6.Ooooo00 = true;
    }

    public void OooOOOo() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto RESUMED: ");
            sb.append(this.OooO0OO);
        }
        View viewOooOoo = this.OooO0OO.OooOoo();
        if (viewOooOoo != null && OooOO0o(viewOooOoo)) {
            boolean zRequestFocus = viewOooOoo.requestFocus();
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(viewOooOoo);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.OooO0OO);
                sb2.append(" resulting in focused view ");
                sb2.append(this.OooO0OO.OoooOoo.findFocus());
            }
        }
        this.OooO0OO.o000o0oO(null);
        this.OooO0OO.o000O0oO();
        this.OooO00o.OooO(this.OooO0OO, false);
        Fragment fragment = this.OooO0OO;
        fragment.OooOo00 = null;
        fragment.OooOo0 = null;
        fragment.OooOo0O = null;
    }

    @InterfaceC0711Ka
    public Fragment.OooOOO OooOOo() {
        Bundle bundleOooOOo0;
        if (this.OooO0OO.OooOOoo <= -1 || (bundleOooOOo0 = OooOOo0()) == null) {
            return null;
        }
        return new Fragment.OooOOO(bundleOooOOo0);
    }

    public final Bundle OooOOo0() {
        Bundle bundle = new Bundle();
        this.OooO0OO.o000O0oo(bundle);
        this.OooO00o.OooOO0(this.OooO0OO, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.OooO0OO.OoooOoo != null) {
            OooOo00();
        }
        if (this.OooO0OO.OooOo0 != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(OooO, this.OooO0OO.OooOo0);
        }
        if (this.OooO0OO.OooOo0O != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle(OooOO0, this.OooO0OO.OooOo0O);
        }
        if (!this.OooO0OO.Ooooo0o) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean(OooOO0O, this.OooO0OO.Ooooo0o);
        }
        return bundle;
    }

    public void OooOOoo() {
        C4210oo0O0OO0 c4210oo0O0OO0 = new C4210oo0O0OO0(this.OooO0OO);
        Fragment fragment = this.OooO0OO;
        if (fragment.OooOOoo <= -1 || c4210oo0O0OO0.OooOooo != null) {
            c4210oo0O0OO0.OooOooo = fragment.OooOo00;
        } else {
            Bundle bundleOooOOo0 = OooOOo0();
            c4210oo0O0OO0.OooOooo = bundleOooOOo0;
            if (this.OooO0OO.OooOoOO != null) {
                if (bundleOooOOo0 == null) {
                    c4210oo0O0OO0.OooOooo = new Bundle();
                }
                c4210oo0O0OO0.OooOooo.putString(OooO0oo, this.OooO0OO.OooOoOO);
                int i = this.OooO0OO.OooOoo0;
                if (i != 0) {
                    c4210oo0O0OO0.OooOooo.putInt(OooO0oO, i);
                }
            }
        }
        this.OooO0O0.OooOoo(this.OooO0OO.OooOo, c4210oo0O0OO0);
    }

    public void OooOo0(int i) {
        this.OooO0o0 = i;
    }

    public void OooOo00() {
        if (this.OooO0OO.OoooOoo == null) {
            return;
        }
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Saving view state for fragment ");
            sb.append(this.OooO0OO);
            sb.append(" with view ");
            sb.append(this.OooO0OO.OoooOoo);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.OooO0OO.OoooOoo.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.OooO0OO.OooOo0 = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.OooO0OO.ooOO.OooO0oO(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.OooO0OO.OooOo0O = bundle;
    }

    public void OooOo0O() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto STARTED: ");
            sb.append(this.OooO0OO);
        }
        this.OooO0OO.o000O();
        this.OooO00o.OooOO0O(this.OooO0OO, false);
    }

    public void OooOo0o() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("movefrom STARTED: ");
            sb.append(this.OooO0OO);
        }
        this.OooO0OO.o000OO00();
        this.OooO00o.OooOO0o(this.OooO0OO, false);
    }

    public C0259OooO0oo(@InterfaceC1485da OooO0o oooO0o, @InterfaceC1485da C4209oo0O0OO c4209oo0O0OO, @InterfaceC1485da Fragment fragment, @InterfaceC1485da C4210oo0O0OO0 c4210oo0O0OO0) {
        this.OooO00o = oooO0o;
        this.OooO0O0 = c4209oo0O0OO;
        this.OooO0OO = fragment;
        fragment.OooOo0 = null;
        fragment.OooOo0O = null;
        fragment.Oooo0OO = 0;
        fragment.Oooo00o = false;
        fragment.OooOooO = false;
        Fragment fragment2 = fragment.OooOoO;
        fragment.OooOoOO = fragment2 != null ? fragment2.OooOo : null;
        fragment.OooOoO = null;
        Bundle bundle = c4210oo0O0OO0.OooOooo;
        fragment.OooOo00 = bundle == null ? new Bundle() : bundle;
    }

    public C0259OooO0oo(@InterfaceC1485da OooO0o oooO0o, @InterfaceC1485da C4209oo0O0OO c4209oo0O0OO, @InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da C0257OooO0o0 c0257OooO0o0, @InterfaceC1485da C4210oo0O0OO0 c4210oo0O0OO0) {
        this.OooO00o = oooO0o;
        this.OooO0O0 = c4209oo0O0OO;
        Fragment fragmentOooO00o = c4210oo0O0OO0.OooO00o(c0257OooO0o0, classLoader);
        this.OooO0OO = fragmentOooO00o;
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Instantiated fragment ");
            sb.append(fragmentOooO00o);
        }
    }
}
