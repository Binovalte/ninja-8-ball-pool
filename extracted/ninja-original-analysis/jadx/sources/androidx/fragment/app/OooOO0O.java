package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2066lj;
import com.ninja.engine.C2905o0o00oo0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC5132ru;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooOO0O {
    public final ViewGroup OooO00o;
    public final ArrayList<C0261OooO0o0> OooO0O0 = new ArrayList<>();
    public final ArrayList<C0261OooO0o0> OooO0OO = new ArrayList<>();
    public boolean OooO0Oo = false;
    public boolean OooO0o0 = false;

    public class OooO00o implements Runnable {
        public final /* synthetic */ C0260OooO0Oo OooOOoo;

        public OooO00o(C0260OooO0Oo c0260OooO0Oo) {
            this.OooOOoo = c0260OooO0Oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OooOO0O.this.OooO0O0.contains(this.OooOOoo)) {
                this.OooOOoo.OooO0o0().OooO0OO(this.OooOOoo.OooO0o().OoooOoo);
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public final /* synthetic */ C0260OooO0Oo OooOOoo;

        public OooO0O0(C0260OooO0Oo c0260OooO0Oo) {
            this.OooOOoo = c0260OooO0Oo;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooOO0O.this.OooO0O0.remove(this.OooOOoo);
            OooOO0O.this.OooO0OO.remove(this.OooOOoo);
        }
    }

    public static /* synthetic */ class OooO0OO {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[C0261OooO0o0.OooO0O0.values().length];
            OooO0O0 = iArr;
            try {
                iArr[C0261OooO0o0.OooO0O0.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0O0[C0261OooO0o0.OooO0O0.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO0O0[C0261OooO0o0.OooO0O0.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C0261OooO0o0.OooO0OO.values().length];
            OooO00o = iArr2;
            try {
                iArr2[C0261OooO0o0.OooO0OO.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[C0261OooO0o0.OooO0OO.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[C0261OooO0o0.OooO0OO.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[C0261OooO0o0.OooO0OO.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooOO0O$OooO0Oo, reason: case insensitive filesystem */
    public static class C0260OooO0Oo extends C0261OooO0o0 {

        @InterfaceC1485da
        public final C0259OooO0oo OooO0oo;

        public C0260OooO0Oo(@InterfaceC1485da C0261OooO0o0.OooO0OO oooO0OO, @InterfaceC1485da C0261OooO0o0.OooO0O0 oooO0O0, @InterfaceC1485da C0259OooO0oo c0259OooO0oo, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0) {
            super(oooO0OO, oooO0O0, c0259OooO0oo.OooOO0O(), c2905o0o00oo0);
            this.OooO0oo = c0259OooO0oo;
        }

        @Override // androidx.fragment.app.OooOO0O.C0261OooO0o0
        public void OooO0OO() {
            super.OooO0OO();
            this.OooO0oo.OooOOO0();
        }

        @Override // androidx.fragment.app.OooOO0O.C0261OooO0o0
        public void OooOO0o() {
            if (OooO0oO() != C0261OooO0o0.OooO0O0.ADDING) {
                if (OooO0oO() == C0261OooO0o0.OooO0O0.REMOVING) {
                    Fragment fragmentOooOO0O = this.OooO0oo.OooOO0O();
                    View viewO000Oooo = fragmentOooOO0O.o000Oooo();
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Clearing focus ");
                        sb.append(viewO000Oooo.findFocus());
                        sb.append(" on view ");
                        sb.append(viewO000Oooo);
                        sb.append(" for Fragment ");
                        sb.append(fragmentOooOO0O);
                    }
                    viewO000Oooo.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentOooOO0O2 = this.OooO0oo.OooOO0O();
            View viewFindFocus = fragmentOooOO0O2.OoooOoo.findFocus();
            if (viewFindFocus != null) {
                fragmentOooOO0O2.o000o0oO(viewFindFocus);
                if (FragmentManager.o0000O(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("requestFocus: Saved focused view ");
                    sb2.append(viewFindFocus);
                    sb2.append(" for Fragment ");
                    sb2.append(fragmentOooOO0O2);
                }
            }
            View viewO000Oooo2 = OooO0o().o000Oooo();
            if (viewO000Oooo2.getParent() == null) {
                this.OooO0oo.OooO0O0();
                viewO000Oooo2.setAlpha(0.0f);
            }
            if (viewO000Oooo2.getAlpha() == 0.0f && viewO000Oooo2.getVisibility() == 0) {
                viewO000Oooo2.setVisibility(4);
            }
            viewO000Oooo2.setAlpha(fragmentOooOO0O2.OoooO00());
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooOO0O$OooO0o0, reason: case insensitive filesystem */
    public static class C0261OooO0o0 {

        @InterfaceC1485da
        public OooO0OO OooO00o;

        @InterfaceC1485da
        public OooO0O0 OooO0O0;

        @InterfaceC1485da
        public final Fragment OooO0OO;

        @InterfaceC1485da
        public final List<Runnable> OooO0Oo = new ArrayList();

        @InterfaceC1485da
        public final HashSet<C2905o0o00oo0> OooO0o0 = new HashSet<>();
        public boolean OooO0o = false;
        public boolean OooO0oO = false;

        /* JADX INFO: renamed from: androidx.fragment.app.OooOO0O$OooO0o0$OooO00o */
        public class OooO00o implements C2905o0o00oo0.OooO00o {
            public OooO00o() {
            }

            @Override // com.ninja.engine.C2905o0o00oo0.OooO00o
            public void onCancel() {
                C0261OooO0o0.this.OooO0O0();
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.OooOO0O$OooO0o0$OooO0O0 */
        public enum OooO0O0 {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: renamed from: androidx.fragment.app.OooOO0O$OooO0o0$OooO0OO */
        public enum OooO0OO {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            @InterfaceC1485da
            public static OooO0OO OooO0Oo(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i);
            }

            @InterfaceC1485da
            public static OooO0OO OooO0o0(@InterfaceC1485da View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : OooO0Oo(view.getVisibility());
            }

            public void OooO0OO(@InterfaceC1485da View view) {
                int i;
                int i2 = OooO0OO.OooO00o[ordinal()];
                if (i2 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("SpecialEffectsController: Removing view ");
                            sb.append(view);
                            sb.append(" from container ");
                            sb.append(viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i2 == 2) {
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: Setting view ");
                        sb2.append(view);
                        sb2.append(" to VISIBLE");
                    }
                    i = 0;
                } else {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            return;
                        }
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("SpecialEffectsController: Setting view ");
                            sb3.append(view);
                            sb3.append(" to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("SpecialEffectsController: Setting view ");
                        sb4.append(view);
                        sb4.append(" to GONE");
                    }
                    i = 8;
                }
                view.setVisibility(i);
            }
        }

        public C0261OooO0o0(@InterfaceC1485da OooO0OO oooO0OO, @InterfaceC1485da OooO0O0 oooO0O0, @InterfaceC1485da Fragment fragment, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0) {
            this.OooO00o = oooO0OO;
            this.OooO0O0 = oooO0O0;
            this.OooO0OO = fragment;
            c2905o0o00oo0.OooO0Oo(new OooO00o());
        }

        public final boolean OooO() {
            return this.OooO0oO;
        }

        public final void OooO00o(@InterfaceC1485da Runnable runnable) {
            this.OooO0Oo.add(runnable);
        }

        public final void OooO0O0() {
            if (OooO0oo()) {
                return;
            }
            this.OooO0o = true;
            if (this.OooO0o0.isEmpty()) {
                OooO0OO();
                return;
            }
            Iterator it = new ArrayList(this.OooO0o0).iterator();
            while (it.hasNext()) {
                ((C2905o0o00oo0) it.next()).OooO00o();
            }
        }

        @InterfaceC2877o0o000O0
        public void OooO0OO() {
            if (this.OooO0oO) {
                return;
            }
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("SpecialEffectsController: ");
                sb.append(this);
                sb.append(" has called complete.");
            }
            this.OooO0oO = true;
            Iterator<Runnable> it = this.OooO0Oo.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final void OooO0Oo(@InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0) {
            if (this.OooO0o0.remove(c2905o0o00oo0) && this.OooO0o0.isEmpty()) {
                OooO0OO();
            }
        }

        @InterfaceC1485da
        public final Fragment OooO0o() {
            return this.OooO0OO;
        }

        @InterfaceC1485da
        public OooO0OO OooO0o0() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0oO() {
            return this.OooO0O0;
        }

        public final boolean OooO0oo() {
            return this.OooO0o;
        }

        public final void OooOO0(@InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0) {
            OooOO0o();
            this.OooO0o0.add(c2905o0o00oo0);
        }

        public final void OooOO0O(@InterfaceC1485da OooO0OO oooO0OO, @InterfaceC1485da OooO0O0 oooO0O0) {
            OooO0O0 oooO0O1;
            int i = OooO0OO.OooO0O0[oooO0O0.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && this.OooO00o != OooO0OO.REMOVED) {
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("SpecialEffectsController: For fragment ");
                            sb.append(this.OooO0OO);
                            sb.append(" mFinalState = ");
                            sb.append(this.OooO00o);
                            sb.append(" -> ");
                            sb.append(oooO0OO);
                            sb.append(". ");
                        }
                        this.OooO00o = oooO0OO;
                        return;
                    }
                    return;
                }
                if (FragmentManager.o0000O(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: For fragment ");
                    sb2.append(this.OooO0OO);
                    sb2.append(" mFinalState = ");
                    sb2.append(this.OooO00o);
                    sb2.append(" -> REMOVED. mLifecycleImpact  = ");
                    sb2.append(this.OooO0O0);
                    sb2.append(" to REMOVING.");
                }
                this.OooO00o = OooO0OO.REMOVED;
                oooO0O1 = OooO0O0.REMOVING;
            } else {
                if (this.OooO00o != OooO0OO.REMOVED) {
                    return;
                }
                if (FragmentManager.o0000O(2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("SpecialEffectsController: For fragment ");
                    sb3.append(this.OooO0OO);
                    sb3.append(" mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ");
                    sb3.append(this.OooO0O0);
                    sb3.append(" to ADDING.");
                }
                this.OooO00o = OooO0OO.VISIBLE;
                oooO0O1 = OooO0O0.ADDING;
            }
            this.OooO0O0 = oooO0O1;
        }

        public void OooOO0o() {
        }

        @InterfaceC1485da
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.OooO00o + "} {mLifecycleImpact = " + this.OooO0O0 + "} {mFragment = " + this.OooO0OO + "}";
        }
    }

    public OooOO0O(@InterfaceC1485da ViewGroup viewGroup) {
        this.OooO00o = viewGroup;
    }

    @InterfaceC1485da
    public static OooOO0O OooOOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da FragmentManager fragmentManager) {
        return OooOOOO(viewGroup, fragmentManager.o00000oo());
    }

    @InterfaceC1485da
    public static OooOO0O OooOOOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da InterfaceC5132ru interfaceC5132ru) {
        Object tag = viewGroup.getTag(C2066lj.OooO0OO.OooO0O0);
        if (tag instanceof OooOO0O) {
            return (OooOO0O) tag;
        }
        OooOO0O oooOO0OOooO00o = interfaceC5132ru.OooO00o(viewGroup);
        viewGroup.setTag(C2066lj.OooO0OO.OooO0O0, oooOO0OOooO00o);
        return oooOO0OOooO00o;
    }

    @InterfaceC0711Ka
    public final C0261OooO0o0 OooO(@InterfaceC1485da Fragment fragment) {
        for (C0261OooO0o0 c0261OooO0o0 : this.OooO0OO) {
            if (c0261OooO0o0.OooO0o().equals(fragment) && !c0261OooO0o0.OooO0oo()) {
                return c0261OooO0o0;
            }
        }
        return null;
    }

    public final void OooO00o(@InterfaceC1485da C0261OooO0o0.OooO0OO oooO0OO, @InterfaceC1485da C0261OooO0o0.OooO0O0 oooO0O0, @InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        synchronized (this.OooO0O0) {
            try {
                C2905o0o00oo0 c2905o0o00oo0 = new C2905o0o00oo0();
                C0261OooO0o0 c0261OooO0o0OooO0oo = OooO0oo(c0259OooO0oo.OooOO0O());
                if (c0261OooO0o0OooO0oo != null) {
                    c0261OooO0o0OooO0oo.OooOO0O(oooO0OO, oooO0O0);
                    return;
                }
                C0260OooO0Oo c0260OooO0Oo = new C0260OooO0Oo(oooO0OO, oooO0O0, c0259OooO0oo, c2905o0o00oo0);
                this.OooO0O0.add(c0260OooO0Oo);
                c0260OooO0Oo.OooO00o(new OooO00o(c0260OooO0Oo));
                c0260OooO0Oo.OooO00o(new OooO0O0(c0260OooO0Oo));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooO0O0(@InterfaceC1485da C0261OooO0o0.OooO0OO oooO0OO, @InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("SpecialEffectsController: Enqueuing add operation for fragment ");
            sb.append(c0259OooO0oo.OooOO0O());
        }
        OooO00o(oooO0OO, C0261OooO0o0.OooO0O0.ADDING, c0259OooO0oo);
    }

    public void OooO0OO(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("SpecialEffectsController: Enqueuing hide operation for fragment ");
            sb.append(c0259OooO0oo.OooOO0O());
        }
        OooO00o(C0261OooO0o0.OooO0OO.GONE, C0261OooO0o0.OooO0O0.NONE, c0259OooO0oo);
    }

    public void OooO0Oo(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("SpecialEffectsController: Enqueuing remove operation for fragment ");
            sb.append(c0259OooO0oo.OooOO0O());
        }
        OooO00o(C0261OooO0o0.OooO0OO.REMOVED, C0261OooO0o0.OooO0O0.REMOVING, c0259OooO0oo);
    }

    public abstract void OooO0o(@InterfaceC1485da List<C0261OooO0o0> list, boolean z);

    public void OooO0o0(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("SpecialEffectsController: Enqueuing show operation for fragment ");
            sb.append(c0259OooO0oo.OooOO0O());
        }
        OooO00o(C0261OooO0o0.OooO0OO.VISIBLE, C0261OooO0o0.OooO0O0.NONE, c0259OooO0oo);
    }

    public void OooO0oO() {
        if (this.OooO0o0) {
            return;
        }
        if (!C1864jG.o0000oo(this.OooO00o)) {
            OooOO0();
            this.OooO0Oo = false;
            return;
        }
        synchronized (this.OooO0O0) {
            try {
                if (!this.OooO0O0.isEmpty()) {
                    ArrayList<C0261OooO0o0> arrayList = new ArrayList(this.OooO0OO);
                    this.OooO0OO.clear();
                    for (C0261OooO0o0 c0261OooO0o0 : arrayList) {
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("SpecialEffectsController: Cancelling operation ");
                            sb.append(c0261OooO0o0);
                        }
                        c0261OooO0o0.OooO0O0();
                        if (!c0261OooO0o0.OooO()) {
                            this.OooO0OO.add(c0261OooO0o0);
                        }
                    }
                    OooOOo0();
                    ArrayList arrayList2 = new ArrayList(this.OooO0O0);
                    this.OooO0O0.clear();
                    this.OooO0OO.addAll(arrayList2);
                    FragmentManager.o0000O(2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((C0261OooO0o0) it.next()).OooOO0o();
                    }
                    OooO0o(arrayList2, this.OooO0Oo);
                    this.OooO0Oo = false;
                    FragmentManager.o0000O(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public final C0261OooO0o0 OooO0oo(@InterfaceC1485da Fragment fragment) {
        for (C0261OooO0o0 c0261OooO0o0 : this.OooO0O0) {
            if (c0261OooO0o0.OooO0o().equals(fragment) && !c0261OooO0o0.OooO0oo()) {
                return c0261OooO0o0;
            }
        }
        return null;
    }

    public void OooOO0() {
        FragmentManager.o0000O(2);
        boolean zO0000oo = C1864jG.o0000oo(this.OooO00o);
        synchronized (this.OooO0O0) {
            try {
                OooOOo0();
                Iterator<C0261OooO0o0> it = this.OooO0O0.iterator();
                while (it.hasNext()) {
                    it.next().OooOO0o();
                }
                for (C0261OooO0o0 c0261OooO0o0 : new ArrayList(this.OooO0OO)) {
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        sb.append(zO0000oo ? "" : "Container " + this.OooO00o + " is not attached to window. ");
                        sb.append("Cancelling running operation ");
                        sb.append(c0261OooO0o0);
                    }
                    c0261OooO0o0.OooO0O0();
                }
                for (C0261OooO0o0 c0261OooO0o1 : new ArrayList(this.OooO0O0)) {
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        sb2.append(zO0000oo ? "" : "Container " + this.OooO00o + " is not attached to window. ");
                        sb2.append("Cancelling pending operation ");
                        sb2.append(c0261OooO0o1);
                    }
                    c0261OooO0o1.OooO0O0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOO0O() {
        if (this.OooO0o0) {
            FragmentManager.o0000O(2);
            this.OooO0o0 = false;
            OooO0oO();
        }
    }

    @InterfaceC0711Ka
    public C0261OooO0o0.OooO0O0 OooOO0o(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        C0261OooO0o0 c0261OooO0o0OooO0oo = OooO0oo(c0259OooO0oo.OooOO0O());
        C0261OooO0o0.OooO0O0 oooO0O0OooO0oO = c0261OooO0o0OooO0oo != null ? c0261OooO0o0OooO0oo.OooO0oO() : null;
        C0261OooO0o0 c0261OooO0o0OooO = OooO(c0259OooO0oo.OooOO0O());
        return (c0261OooO0o0OooO == null || !(oooO0O0OooO0oO == null || oooO0O0OooO0oO == C0261OooO0o0.OooO0O0.NONE)) ? oooO0O0OooO0oO : c0261OooO0o0OooO.OooO0oO();
    }

    @InterfaceC1485da
    public ViewGroup OooOOO0() {
        return this.OooO00o;
    }

    public void OooOOOo() {
        synchronized (this.OooO0O0) {
            try {
                OooOOo0();
                this.OooO0o0 = false;
                for (int size = this.OooO0O0.size() - 1; size >= 0; size--) {
                    C0261OooO0o0 c0261OooO0o0 = this.OooO0O0.get(size);
                    C0261OooO0o0.OooO0OO oooO0OOOooO0o0 = C0261OooO0o0.OooO0OO.OooO0o0(c0261OooO0o0.OooO0o().OoooOoo);
                    C0261OooO0o0.OooO0OO oooO0OOOooO0o1 = c0261OooO0o0.OooO0o0();
                    C0261OooO0o0.OooO0OO oooO0OO = C0261OooO0o0.OooO0OO.VISIBLE;
                    if (oooO0OOOooO0o1 == oooO0OO && oooO0OOOooO0o0 != oooO0OO) {
                        this.OooO0o0 = c0261OooO0o0.OooO0o().o0ooOOo();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOOo(boolean z) {
        this.OooO0Oo = z;
    }

    public final void OooOOo0() {
        for (C0261OooO0o0 c0261OooO0o0 : this.OooO0O0) {
            if (c0261OooO0o0.OooO0oO() == C0261OooO0o0.OooO0O0.ADDING) {
                c0261OooO0o0.OooOO0O(C0261OooO0o0.OooO0OO.OooO0Oo(c0261OooO0o0.OooO0o().o000Oooo().getVisibility()), C0261OooO0o0.OooO0O0.NONE);
            }
        }
    }
}
