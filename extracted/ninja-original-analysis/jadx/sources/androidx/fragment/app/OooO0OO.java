package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.ninja.engine.AbstractC1928jr;
import com.ninja.engine.AbstractC4223oo0O0o0O;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2569o00ooo0o;
import com.ninja.engine.C2905o0o00oo0;
import com.ninja.engine.C4222oo0O0o00;
import com.ninja.engine.C4951pG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.ViewTreeObserverOnPreDrawListenerC1687gc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OooO0OO extends androidx.fragment.app.OooOO0O {

    public class OooO implements Runnable {
        public final /* synthetic */ ArrayList OooOOoo;

        public OooO(ArrayList arrayList) {
            this.OooOOoo = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4222oo0O0o00.OooO0o0(this.OooOOoo, 4);
        }
    }

    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.values().length];
            OooO00o = iArr;
            try {
                iArr[androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public final /* synthetic */ List OooOOoo;
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooOo00;

        public OooO0O0(List list, androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0) {
            this.OooOOoo = list;
            this.OooOo00 = c0261OooO0o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.OooOOoo.contains(this.OooOo00)) {
                this.OooOOoo.remove(this.OooOo00);
                OooO0OO.this.OooOOoo(this.OooOo00);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0OO$OooO0OO, reason: collision with other inner class name */
    public class C0013OooO0OO extends AnimatorListenerAdapter {
        public final /* synthetic */ ViewGroup OooO00o;
        public final /* synthetic */ View OooO0O0;
        public final /* synthetic */ boolean OooO0OO;
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooO0Oo;
        public final /* synthetic */ OooOO0O OooO0o0;

        public C0013OooO0OO(ViewGroup viewGroup, View view, boolean z, androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, OooOO0O oooOO0O) {
            this.OooO00o = viewGroup;
            this.OooO0O0 = view;
            this.OooO0OO = z;
            this.OooO0Oo = c0261OooO0o0;
            this.OooO0o0 = oooOO0O;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.endViewTransition(this.OooO0O0);
            if (this.OooO0OO) {
                this.OooO0Oo.OooO0o0().OooO0OO(this.OooO0O0);
            }
            this.OooO0o0.OooO00o();
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animator from operation ");
                sb.append(this.OooO0Oo);
                sb.append(" has ended.");
            }
        }
    }

    public class OooO0Oo implements C2905o0o00oo0.OooO00o {
        public final /* synthetic */ Animator OooO00o;
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooO0O0;

        public OooO0Oo(Animator animator, androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0) {
            this.OooO00o = animator;
            this.OooO0O0 = c0261OooO0o0;
        }

        @Override // com.ninja.engine.C2905o0o00oo0.OooO00o
        public void onCancel() {
            this.OooO00o.end();
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animator from operation ");
                sb.append(this.OooO0O0);
                sb.append(" has been canceled.");
            }
        }
    }

    public class OooO0o implements C2905o0o00oo0.OooO00o {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ ViewGroup OooO0O0;
        public final /* synthetic */ OooOO0O OooO0OO;
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooO0Oo;

        public OooO0o(View view, ViewGroup viewGroup, OooOO0O oooOO0O, androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0) {
            this.OooO00o = view;
            this.OooO0O0 = viewGroup;
            this.OooO0OO = oooOO0O;
            this.OooO0Oo = c0261OooO0o0;
        }

        @Override // com.ninja.engine.C2905o0o00oo0.OooO00o
        public void onCancel() {
            this.OooO00o.clearAnimation();
            this.OooO0O0.endViewTransition(this.OooO00o);
            this.OooO0OO.OooO00o();
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animation from operation ");
                sb.append(this.OooO0Oo);
                sb.append(" has been cancelled.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0OO$OooO0o0, reason: case insensitive filesystem */
    public class AnimationAnimationListenerC0252OooO0o0 implements Animation.AnimationListener {
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooO00o;
        public final /* synthetic */ ViewGroup OooO0O0;
        public final /* synthetic */ View OooO0OO;
        public final /* synthetic */ OooOO0O OooO0Oo;

        /* JADX INFO: renamed from: androidx.fragment.app.OooO0OO$OooO0o0$OooO00o */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnimationAnimationListenerC0252OooO0o0 animationAnimationListenerC0252OooO0o0 = AnimationAnimationListenerC0252OooO0o0.this;
                animationAnimationListenerC0252OooO0o0.OooO0O0.endViewTransition(animationAnimationListenerC0252OooO0o0.OooO0OO);
                AnimationAnimationListenerC0252OooO0o0.this.OooO0Oo.OooO00o();
            }
        }

        public AnimationAnimationListenerC0252OooO0o0(androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, ViewGroup viewGroup, View view, OooOO0O oooOO0O) {
            this.OooO00o = c0261OooO0o0;
            this.OooO0O0 = viewGroup;
            this.OooO0OO = view;
            this.OooO0Oo = oooOO0O;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.OooO0O0.post(new OooO00o());
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animation from operation ");
                sb.append(this.OooO00o);
                sb.append(" has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Animation from operation ");
                sb.append(this.OooO00o);
                sb.append(" has reached onAnimationStart.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0OO$OooO0oO, reason: case insensitive filesystem */
    public class RunnableC0253OooO0oO implements Runnable {
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooOOoo;
        public final /* synthetic */ boolean OooOo0;
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooOo00;
        public final /* synthetic */ C2569o00ooo0o OooOo0O;

        public RunnableC0253OooO0oO(androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o1, boolean z, C2569o00ooo0o c2569o00ooo0o) {
            this.OooOOoo = c0261OooO0o0;
            this.OooOo00 = c0261OooO0o1;
            this.OooOo0 = z;
            this.OooOo0O = c2569o00ooo0o;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4222oo0O0o00.OooO00o(this.OooOOoo.OooO0o(), this.OooOo00.OooO0o(), this.OooOo0, this.OooOo0O, false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0OO$OooO0oo, reason: case insensitive filesystem */
    public class RunnableC0254OooO0oo implements Runnable {
        public final /* synthetic */ AbstractC4223oo0O0o0O OooOOoo;
        public final /* synthetic */ Rect OooOo0;
        public final /* synthetic */ View OooOo00;

        public RunnableC0254OooO0oo(AbstractC4223oo0O0o0O abstractC4223oo0O0o0O, View view, Rect rect) {
            this.OooOOoo = abstractC4223oo0O0o0O;
            this.OooOo00 = view;
            this.OooOo0 = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.OooO0oo(this.OooOo00, this.OooOo0);
        }
    }

    public class OooOO0 implements Runnable {
        public final /* synthetic */ OooOOO0 OooOOoo;
        public final /* synthetic */ androidx.fragment.app.OooOO0O.C0261OooO0o0 OooOo00;

        public OooOO0(OooOOO0 oooOOO0, androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0) {
            this.OooOOoo = oooOOO0;
            this.OooOo00 = c0261OooO0o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.OooO00o();
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Transition for operation ");
                sb.append(this.OooOo00);
                sb.append("has completed");
            }
        }
    }

    public static class OooOO0O extends C0255OooOO0o {
        public boolean OooO0OO;
        public boolean OooO0Oo;

        @InterfaceC0711Ka
        public C0256OooO0Oo.OooO00o OooO0o0;

        public OooOO0O(@InterfaceC1485da androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0, boolean z) {
            super(c0261OooO0o0, c2905o0o00oo0);
            this.OooO0Oo = false;
            this.OooO0OO = z;
        }

        @InterfaceC0711Ka
        public C0256OooO0Oo.OooO00o OooO0o0(@InterfaceC1485da Context context) {
            if (this.OooO0Oo) {
                return this.OooO0o0;
            }
            C0256OooO0Oo.OooO00o oooO00oOooO0O0 = C0256OooO0Oo.OooO0O0(context, OooO0O0().OooO0o(), OooO0O0().OooO0o0() == androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE, this.OooO0OO);
            this.OooO0o0 = oooO00oOooO0O0;
            this.OooO0Oo = true;
            return oooO00oOooO0O0;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0OO$OooOO0o, reason: case insensitive filesystem */
    public static class C0255OooOO0o {

        @InterfaceC1485da
        public final androidx.fragment.app.OooOO0O.C0261OooO0o0 OooO00o;

        @InterfaceC1485da
        public final C2905o0o00oo0 OooO0O0;

        public C0255OooOO0o(@InterfaceC1485da androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0) {
            this.OooO00o = c0261OooO0o0;
            this.OooO0O0 = c2905o0o00oo0;
        }

        public void OooO00o() {
            this.OooO00o.OooO0Oo(this.OooO0O0);
        }

        @InterfaceC1485da
        public androidx.fragment.app.OooOO0O.C0261OooO0o0 OooO0O0() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public C2905o0o00oo0 OooO0OO() {
            return this.OooO0O0;
        }

        public boolean OooO0Oo() {
            androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO oooO0OO;
            androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO oooO0OOOooO0o0 = androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.OooO0o0(this.OooO00o.OooO0o().OoooOoo);
            androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO oooO0OOOooO0o1 = this.OooO00o.OooO0o0();
            return oooO0OOOooO0o0 == oooO0OOOooO0o1 || !(oooO0OOOooO0o0 == (oooO0OO = androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE) || oooO0OOOooO0o1 == oooO0OO);
        }
    }

    public static class OooOOO0 extends C0255OooOO0o {

        @InterfaceC0711Ka
        public final Object OooO0OO;
        public final boolean OooO0Oo;

        @InterfaceC0711Ka
        public final Object OooO0o0;

        public OooOOO0(@InterfaceC1485da androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0, boolean z, boolean z2) {
            boolean zOooOOOO;
            Object objOoooOOO;
            super(c0261OooO0o0, c2905o0o00oo0);
            if (c0261OooO0o0.OooO0o0() == androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE) {
                Fragment fragmentOooO0o = c0261OooO0o0.OooO0o();
                this.OooO0OO = z ? fragmentOooO0o.OoooO0() : fragmentOooO0o.OooOo0O();
                Fragment fragmentOooO0o2 = c0261OooO0o0.OooO0o();
                zOooOOOO = z ? fragmentOooO0o2.OooOOOO() : fragmentOooO0o2.OooOO0o();
            } else {
                Fragment fragmentOooO0o3 = c0261OooO0o0.OooO0o();
                this.OooO0OO = z ? fragmentOooO0o3.OoooOO0() : fragmentOooO0o3.OooOoO();
                zOooOOOO = true;
            }
            this.OooO0Oo = zOooOOOO;
            if (z2) {
                Fragment fragmentOooO0o4 = c0261OooO0o0.OooO0o();
                objOoooOOO = z ? fragmentOooO0o4.OoooOOO() : fragmentOooO0o4.o000oOoO();
            } else {
                objOoooOOO = null;
            }
            this.OooO0o0 = objOoooOOO;
        }

        public boolean OooO() {
            return this.OooO0o0 != null;
        }

        @InterfaceC0711Ka
        public final AbstractC4223oo0O0o0O OooO0o(Object obj) {
            if (obj == null) {
                return null;
            }
            AbstractC4223oo0O0o0O abstractC4223oo0O0o0O = C4222oo0O0o00.OooO00o;
            if (abstractC4223oo0O0o0O != null && abstractC4223oo0O0o0O.OooO0o0(obj)) {
                return abstractC4223oo0O0o0O;
            }
            AbstractC4223oo0O0o0O abstractC4223oo0O0o0O2 = C4222oo0O0o00.OooO0O0;
            if (abstractC4223oo0O0o0O2 != null && abstractC4223oo0O0o0O2.OooO0o0(obj)) {
                return abstractC4223oo0O0o0O2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + OooO0O0().OooO0o() + " is not a valid framework Transition or AndroidX Transition");
        }

        @InterfaceC0711Ka
        public AbstractC4223oo0O0o0O OooO0o0() {
            AbstractC4223oo0O0o0O abstractC4223oo0O0o0OOooO0o = OooO0o(this.OooO0OO);
            AbstractC4223oo0O0o0O abstractC4223oo0O0o0OOooO0o2 = OooO0o(this.OooO0o0);
            if (abstractC4223oo0O0o0OOooO0o == null || abstractC4223oo0O0o0OOooO0o2 == null || abstractC4223oo0O0o0OOooO0o == abstractC4223oo0O0o0OOooO0o2) {
                return abstractC4223oo0O0o0OOooO0o != null ? abstractC4223oo0O0o0OOooO0o : abstractC4223oo0O0o0OOooO0o2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + OooO0O0().OooO0o() + " returned Transition " + this.OooO0OO + " which uses a different Transition  type than its shared element transition " + this.OooO0o0);
        }

        @InterfaceC0711Ka
        public Object OooO0oO() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        public Object OooO0oo() {
            return this.OooO0OO;
        }

        public boolean OooOO0() {
            return this.OooO0Oo;
        }
    }

    public OooO0OO(@InterfaceC1485da ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    @Override // androidx.fragment.app.OooOO0O
    public void OooO0o(@InterfaceC1485da List<androidx.fragment.app.OooOO0O.C0261OooO0o0> list, boolean z) {
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0 = null;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o1 = null;
        for (androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o2 : list) {
            androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO oooO0OOOooO0o0 = androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.OooO0o0(c0261OooO0o2.OooO0o().OoooOoo);
            int i = OooO00o.OooO00o[c0261OooO0o2.OooO0o0().ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                if (oooO0OOOooO0o0 == androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE && c0261OooO0o0 == null) {
                    c0261OooO0o0 = c0261OooO0o2;
                }
            } else if (i == 4 && oooO0OOOooO0o0 != androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE) {
                c0261OooO0o1 = c0261OooO0o2;
            }
        }
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Executing operations from ");
            sb.append(c0261OooO0o0);
            sb.append(" to ");
            sb.append(c0261OooO0o1);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        OooOoO0(list);
        for (androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o3 : list) {
            C2905o0o00oo0 c2905o0o00oo0 = new C2905o0o00oo0();
            c0261OooO0o3.OooOO0(c2905o0o00oo0);
            arrayList.add(new OooOO0O(c0261OooO0o3, c2905o0o00oo0, z));
            C2905o0o00oo0 c2905o0o00oo1 = new C2905o0o00oo0();
            c0261OooO0o3.OooOO0(c2905o0o00oo1);
            boolean z2 = false;
            if (z) {
                if (c0261OooO0o3 == c0261OooO0o0) {
                    z2 = true;
                }
            } else if (c0261OooO0o3 == c0261OooO0o1) {
                z2 = true;
            }
            arrayList2.add(new OooOOO0(c0261OooO0o3, c2905o0o00oo1, z, z2));
            c0261OooO0o3.OooO00o(new OooO0O0(arrayList3, c0261OooO0o3));
        }
        Map<androidx.fragment.app.OooOO0O.C0261OooO0o0, Boolean> mapOooOo = OooOo(arrayList2, arrayList3, z, c0261OooO0o0, c0261OooO0o1);
        OooOo0o(arrayList, arrayList3, mapOooOo.containsValue(Boolean.TRUE), mapOooOo);
        Iterator<androidx.fragment.app.OooOO0O.C0261OooO0o0> it = arrayList3.iterator();
        while (it.hasNext()) {
            OooOOoo(it.next());
        }
        arrayList3.clear();
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Completed executing operations from ");
            sb2.append(c0261OooO0o0);
            sb2.append(" to ");
            sb2.append(c0261OooO0o1);
        }
    }

    public void OooOOoo(@InterfaceC1485da androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0) {
        c0261OooO0o0.OooO0o0().OooO0OO(c0261OooO0o0.OooO0o().OoooOoo);
    }

    @InterfaceC1485da
    public final Map<androidx.fragment.app.OooOO0O.C0261OooO0o0, Boolean> OooOo(@InterfaceC1485da List<OooOOO0> list, @InterfaceC1485da List<androidx.fragment.app.OooOO0O.C0261OooO0o0> list2, boolean z, @InterfaceC0711Ka androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0, @InterfaceC0711Ka androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o1) {
        Iterator<OooOOO0> it;
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o2;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o3;
        View view2;
        Object objOooOO0O;
        ArrayList<View> arrayList3;
        OooO0OO oooO0OO;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o4;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o5;
        View view3;
        AbstractC1928jr abstractC1928jrOooOo0o;
        AbstractC1928jr abstractC1928jrOooOoOO;
        ArrayList<String> arrayList4;
        View view4;
        String strOooO0O0;
        ArrayList<String> arrayList5;
        OooO0OO oooO0OO2 = this;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o6 = c0261OooO0o0;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o7 = c0261OooO0o1;
        HashMap map = new HashMap();
        AbstractC4223oo0O0o0O abstractC4223oo0O0o0O = null;
        for (OooOOO0 oooOOO0 : list) {
            if (!oooOOO0.OooO0Oo()) {
                AbstractC4223oo0O0o0O abstractC4223oo0O0o0OOooO0o0 = oooOOO0.OooO0o0();
                if (abstractC4223oo0O0o0O == null) {
                    abstractC4223oo0O0o0O = abstractC4223oo0O0o0OOooO0o0;
                } else if (abstractC4223oo0O0o0OOooO0o0 != null && abstractC4223oo0O0o0O != abstractC4223oo0O0o0OOooO0o0) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + oooOOO0.OooO0O0().OooO0o() + " returned Transition " + oooOOO0.OooO0oo() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (abstractC4223oo0O0o0O == null) {
            for (OooOOO0 oooOOO1 : list) {
                map.put(oooOOO1.OooO0O0(), Boolean.FALSE);
                oooOOO1.OooO00o();
            }
            return map;
        }
        View view5 = new View(OooOOO0().getContext());
        Rect rect = new Rect();
        ArrayList<View> arrayList6 = new ArrayList<>();
        ArrayList<View> arrayList7 = new ArrayList<>();
        C2569o00ooo0o c2569o00ooo0o = new C2569o00ooo0o();
        Object obj3 = null;
        View view6 = null;
        boolean z2 = false;
        for (OooOOO0 oooOOO2 : list) {
            if (!oooOOO2.OooO() || c0261OooO0o6 == null || c0261OooO0o7 == null) {
                arrayList3 = arrayList7;
                oooO0OO = oooO0OO2;
                c0261OooO0o4 = c0261OooO0o6;
                c0261OooO0o5 = c0261OooO0o7;
                view3 = view5;
                view6 = view6;
            } else {
                Object objOooOo0o = abstractC4223oo0O0o0O.OooOo0o(abstractC4223oo0O0o0O.OooO0o(oooOOO2.OooO0oO()));
                ArrayList<String> arrayListOoooOOo = c0261OooO0o1.OooO0o().OoooOOo();
                ArrayList<String> arrayListOoooOOo2 = c0261OooO0o0.OooO0o().OoooOOo();
                ArrayList<String> arrayListOoooOo0 = c0261OooO0o0.OooO0o().OoooOo0();
                View view7 = view6;
                int i = 0;
                while (i < arrayListOoooOo0.size()) {
                    int iIndexOf = arrayListOoooOOo.indexOf(arrayListOoooOo0.get(i));
                    ArrayList<String> arrayList8 = arrayListOoooOo0;
                    if (iIndexOf != -1) {
                        arrayListOoooOOo.set(iIndexOf, arrayListOoooOOo2.get(i));
                    }
                    i++;
                    arrayListOoooOo0 = arrayList8;
                }
                ArrayList<String> arrayListOoooOo1 = c0261OooO0o1.OooO0o().OoooOo0();
                Fragment fragmentOooO0o = c0261OooO0o0.OooO0o();
                if (z == 0) {
                    abstractC1928jrOooOo0o = fragmentOooO0o.OooOoOO();
                    abstractC1928jrOooOoOO = c0261OooO0o1.OooO0o().OooOo0o();
                } else {
                    abstractC1928jrOooOo0o = fragmentOooO0o.OooOo0o();
                    abstractC1928jrOooOoOO = c0261OooO0o1.OooO0o().OooOoOO();
                }
                int size = arrayListOoooOOo.size();
                HashMap map2 = map;
                int i2 = 0;
                while (i2 < size) {
                    c2569o00ooo0o.put(arrayListOoooOOo.get(i2), arrayListOoooOo1.get(i2));
                    i2++;
                    size = size;
                    view5 = view5;
                }
                View view8 = view5;
                if (FragmentManager.o0000O(2)) {
                    Iterator<String> it2 = arrayListOoooOo1.iterator();
                    while (it2.hasNext()) {
                        String next = it2.next();
                        Iterator<String> it3 = it2;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Name: ");
                        sb.append(next);
                        it2 = it3;
                    }
                    Iterator<String> it4 = arrayListOoooOOo.iterator();
                    while (it4.hasNext()) {
                        String next2 = it4.next();
                        Iterator<String> it5 = it4;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Name: ");
                        sb2.append(next2);
                        it4 = it5;
                    }
                }
                C2569o00ooo0o<String, View> c2569o00ooo0o2 = new C2569o00ooo0o<>();
                oooO0OO2.OooOo0(c2569o00ooo0o2, c0261OooO0o0.OooO0o().OoooOoo);
                c2569o00ooo0o2.OooOOo0(arrayListOoooOOo);
                if (abstractC1928jrOooOo0o != null) {
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Executing exit callback for operation ");
                        sb3.append(c0261OooO0o6);
                    }
                    abstractC1928jrOooOo0o.OooO0Oo(arrayListOoooOOo, c2569o00ooo0o2);
                    int size2 = arrayListOoooOOo.size() - 1;
                    while (size2 >= 0) {
                        String str = arrayListOoooOOo.get(size2);
                        View view9 = c2569o00ooo0o2.get(str);
                        if (view9 == null) {
                            c2569o00ooo0o.remove(str);
                            arrayList5 = arrayListOoooOOo;
                        } else {
                            arrayList5 = arrayListOoooOOo;
                            if (!str.equals(C1864jG.oo0o0Oo(view9))) {
                                c2569o00ooo0o.put(C1864jG.oo0o0Oo(view9), (String) c2569o00ooo0o.remove(str));
                            }
                        }
                        size2--;
                        arrayListOoooOOo = arrayList5;
                    }
                    arrayList4 = arrayListOoooOOo;
                } else {
                    arrayList4 = arrayListOoooOOo;
                    c2569o00ooo0o.OooOOo0(c2569o00ooo0o2.keySet());
                }
                C2569o00ooo0o<String, View> c2569o00ooo0o3 = new C2569o00ooo0o<>();
                oooO0OO2.OooOo0(c2569o00ooo0o3, c0261OooO0o1.OooO0o().OoooOoo);
                c2569o00ooo0o3.OooOOo0(arrayListOoooOo1);
                c2569o00ooo0o3.OooOOo0(c2569o00ooo0o.values());
                if (abstractC1928jrOooOoOO != null) {
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Executing enter callback for operation ");
                        sb4.append(c0261OooO0o7);
                    }
                    abstractC1928jrOooOoOO.OooO0Oo(arrayListOoooOo1, c2569o00ooo0o3);
                    for (int size3 = arrayListOoooOo1.size() - 1; size3 >= 0; size3--) {
                        String str2 = arrayListOoooOo1.get(size3);
                        View view10 = c2569o00ooo0o3.get(str2);
                        if (view10 == null) {
                            String strOooO0O1 = C4222oo0O0o00.OooO0O0(c2569o00ooo0o, str2);
                            if (strOooO0O1 != null) {
                                c2569o00ooo0o.remove(strOooO0O1);
                            }
                        } else if (!str2.equals(C1864jG.oo0o0Oo(view10)) && (strOooO0O0 = C4222oo0O0o00.OooO0O0(c2569o00ooo0o, str2)) != null) {
                            c2569o00ooo0o.put(strOooO0O0, C1864jG.oo0o0Oo(view10));
                        }
                    }
                } else {
                    C4222oo0O0o00.OooO0Oo(c2569o00ooo0o, c2569o00ooo0o3);
                }
                oooO0OO2.OooOo0O(c2569o00ooo0o2, c2569o00ooo0o.keySet());
                oooO0OO2.OooOo0O(c2569o00ooo0o3, c2569o00ooo0o.values());
                if (c2569o00ooo0o.isEmpty()) {
                    arrayList6.clear();
                    arrayList7.clear();
                    arrayList3 = arrayList7;
                    oooO0OO = oooO0OO2;
                    c0261OooO0o4 = c0261OooO0o6;
                    view6 = view7;
                    map = map2;
                    obj3 = null;
                    c0261OooO0o5 = c0261OooO0o7;
                    view3 = view8;
                } else {
                    C4222oo0O0o00.OooO00o(c0261OooO0o1.OooO0o(), c0261OooO0o0.OooO0o(), z, c2569o00ooo0o2, true);
                    ArrayList<String> arrayList9 = arrayList4;
                    ArrayList<View> arrayList10 = arrayList7;
                    ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(OooOOO0(), new RunnableC0253OooO0oO(c0261OooO0o1, c0261OooO0o0, z, c2569o00ooo0o3));
                    arrayList6.addAll(c2569o00ooo0o2.values());
                    if (arrayList9.isEmpty()) {
                        view6 = view7;
                    } else {
                        view6 = c2569o00ooo0o2.get(arrayList9.get(0));
                        abstractC4223oo0O0o0O.OooOOo(objOooOo0o, view6);
                    }
                    arrayList3 = arrayList10;
                    arrayList3.addAll(c2569o00ooo0o3.values());
                    if (arrayListOoooOo1.isEmpty() || (view4 = c2569o00ooo0o3.get(arrayListOoooOo1.get(0))) == null) {
                        oooO0OO = this;
                    } else {
                        oooO0OO = this;
                        ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(OooOOO0(), oooO0OO.new RunnableC0254OooO0oo(abstractC4223oo0O0o0O, view4, rect));
                        z2 = true;
                    }
                    abstractC4223oo0O0o0O.OooOo0(objOooOo0o, view8, arrayList6);
                    view3 = view8;
                    abstractC4223oo0O0o0O.OooOOOo(objOooOo0o, null, null, null, null, objOooOo0o, arrayList3);
                    Boolean bool = Boolean.TRUE;
                    c0261OooO0o4 = c0261OooO0o0;
                    map = map2;
                    map.put(c0261OooO0o4, bool);
                    c0261OooO0o5 = c0261OooO0o1;
                    map.put(c0261OooO0o5, bool);
                    obj3 = objOooOo0o;
                }
            }
            arrayList6 = arrayList6;
            oooO0OO2 = oooO0OO;
            rect = rect;
            view5 = view3;
            c0261OooO0o7 = c0261OooO0o5;
            c2569o00ooo0o = c2569o00ooo0o;
            arrayList7 = arrayList3;
            c0261OooO0o6 = c0261OooO0o4;
            abstractC4223oo0O0o0O = abstractC4223oo0O0o0O;
        }
        View view11 = view6;
        C2569o00ooo0o c2569o00ooo0o4 = c2569o00ooo0o;
        ArrayList<View> arrayList11 = arrayList7;
        OooO0OO oooO0OO3 = oooO0OO2;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o8 = c0261OooO0o6;
        ArrayList<View> arrayList12 = arrayList6;
        Rect rect2 = rect;
        AbstractC4223oo0O0o0O abstractC4223oo0O0o0O2 = abstractC4223oo0O0o0O;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o9 = c0261OooO0o7;
        View view12 = view5;
        ArrayList arrayList13 = new ArrayList();
        Iterator<OooOOO0> it6 = list.iterator();
        Object obj4 = null;
        Object objOooOO0O2 = null;
        while (it6.hasNext()) {
            OooOOO0 next3 = it6.next();
            if (next3.OooO0Oo()) {
                map.put(next3.OooO0O0(), Boolean.FALSE);
                next3.OooO00o();
            } else {
                Object objOooO0o = abstractC4223oo0O0o0O2.OooO0o(next3.OooO0oo());
                androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0OooO0O0 = next3.OooO0O0();
                boolean z3 = obj3 != null && (c0261OooO0o0OooO0O0 == c0261OooO0o8 || c0261OooO0o0OooO0O0 == c0261OooO0o9);
                if (objOooO0o == null) {
                    if (!z3) {
                        map.put(c0261OooO0o0OooO0O0, Boolean.FALSE);
                        next3.OooO00o();
                    }
                    arrayList2 = arrayList11;
                    arrayList = arrayList12;
                    it = it6;
                    view = view12;
                    objOooOO0O = obj4;
                    c0261OooO0o2 = c0261OooO0o9;
                    view2 = view11;
                } else {
                    it = it6;
                    ArrayList<View> arrayList14 = new ArrayList<>();
                    Object obj5 = obj4;
                    oooO0OO3.OooOo00(arrayList14, c0261OooO0o0OooO0O0.OooO0o().OoooOoo);
                    if (z3) {
                        if (c0261OooO0o0OooO0O0 == c0261OooO0o8) {
                            arrayList14.removeAll(arrayList12);
                        } else {
                            arrayList14.removeAll(arrayList11);
                        }
                    }
                    if (arrayList14.isEmpty()) {
                        abstractC4223oo0O0o0O2.OooO00o(objOooO0o, view12);
                        arrayList2 = arrayList11;
                        arrayList = arrayList12;
                        view = view12;
                        c0261OooO0o3 = c0261OooO0o0OooO0O0;
                        obj2 = objOooOO0O2;
                        c0261OooO0o2 = c0261OooO0o9;
                        obj = obj5;
                    } else {
                        abstractC4223oo0O0o0O2.OooO0O0(objOooO0o, arrayList14);
                        view = view12;
                        obj = obj5;
                        arrayList = arrayList12;
                        obj2 = objOooOO0O2;
                        arrayList2 = arrayList11;
                        c0261OooO0o2 = c0261OooO0o9;
                        abstractC4223oo0O0o0O2.OooOOOo(objOooO0o, objOooO0o, arrayList14, null, null, null, null);
                        if (c0261OooO0o0OooO0O0.OooO0o0() == androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.GONE) {
                            c0261OooO0o3 = c0261OooO0o0OooO0O0;
                            list2.remove(c0261OooO0o3);
                            ArrayList<View> arrayList15 = new ArrayList<>(arrayList14);
                            arrayList15.remove(c0261OooO0o3.OooO0o().OoooOoo);
                            abstractC4223oo0O0o0O2.OooOOOO(objOooO0o, c0261OooO0o3.OooO0o().OoooOoo, arrayList15);
                            ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(OooOOO0(), oooO0OO3.new OooO(arrayList14));
                        } else {
                            c0261OooO0o3 = c0261OooO0o0OooO0O0;
                        }
                    }
                    if (c0261OooO0o3.OooO0o0() == androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.VISIBLE) {
                        arrayList13.addAll(arrayList14);
                        if (z2) {
                            abstractC4223oo0O0o0O2.OooOOo0(objOooO0o, rect2);
                        }
                        view2 = view11;
                    } else {
                        view2 = view11;
                        abstractC4223oo0O0o0O2.OooOOo(objOooO0o, view2);
                    }
                    map.put(c0261OooO0o3, Boolean.TRUE);
                    if (next3.OooOO0()) {
                        objOooOO0O2 = abstractC4223oo0O0o0O2.OooOO0O(obj2, objOooO0o, null);
                        objOooOO0O = obj;
                    } else {
                        objOooOO0O = abstractC4223oo0O0o0O2.OooOO0O(obj, objOooO0o, null);
                        objOooOO0O2 = obj2;
                    }
                }
                c0261OooO0o9 = c0261OooO0o2;
                obj4 = objOooOO0O;
                view11 = view2;
                view12 = view;
                arrayList12 = arrayList;
                arrayList11 = arrayList2;
                it6 = it;
            }
        }
        ArrayList<View> arrayList16 = arrayList11;
        ArrayList<View> arrayList17 = arrayList12;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o10 = c0261OooO0o9;
        Object objOooOO0 = abstractC4223oo0O0o0O2.OooOO0(objOooOO0O2, obj4, obj3);
        if (objOooOO0 == null) {
            return map;
        }
        for (OooOOO0 oooOOO3 : list) {
            if (!oooOOO3.OooO0Oo()) {
                Object objOooO0oo = oooOOO3.OooO0oo();
                androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0OooO0O1 = oooOOO3.OooO0O0();
                boolean z4 = obj3 != null && (c0261OooO0o0OooO0O1 == c0261OooO0o8 || c0261OooO0o0OooO0O1 == c0261OooO0o10);
                if (objOooO0oo != null || z4) {
                    if (C1864jG.o0000OO(OooOOO0())) {
                        abstractC4223oo0O0o0O2.OooOOoo(oooOOO3.OooO0O0().OooO0o(), objOooOO0, oooOOO3.OooO0OO(), oooO0OO3.new OooOO0(oooOOO3, c0261OooO0o0OooO0O1));
                    } else {
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("SpecialEffectsController: Container ");
                            sb5.append(OooOOO0());
                            sb5.append(" has not been laid out. Completing operation ");
                            sb5.append(c0261OooO0o0OooO0O1);
                        }
                        oooOOO3.OooO00o();
                    }
                }
            }
        }
        if (!C1864jG.o0000OO(OooOOO0())) {
            return map;
        }
        C4222oo0O0o00.OooO0o0(arrayList13, 4);
        ArrayList<String> arrayListOooOO0o = abstractC4223oo0O0o0O2.OooOO0o(arrayList16);
        if (FragmentManager.o0000O(2)) {
            for (View view13 : arrayList17) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("View: ");
                sb6.append(view13);
                sb6.append(" Name: ");
                sb6.append(C1864jG.oo0o0Oo(view13));
            }
            for (View view14 : arrayList16) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append("View: ");
                sb7.append(view14);
                sb7.append(" Name: ");
                sb7.append(C1864jG.oo0o0Oo(view14));
            }
        }
        abstractC4223oo0O0o0O2.OooO0OO(OooOOO0(), objOooOO0);
        abstractC4223oo0O0o0O2.OooOo00(OooOOO0(), arrayList17, arrayList16, arrayListOooOO0o, c2569o00ooo0o4);
        C4222oo0O0o00.OooO0o0(arrayList13, 0);
        abstractC4223oo0O0o0O2.OooOo0O(obj3, arrayList17, arrayList16);
        return map;
    }

    public void OooOo0(Map<String, View> map, @InterfaceC1485da View view) {
        String strOo0o0Oo = C1864jG.oo0o0Oo(view);
        if (strOo0o0Oo != null) {
            map.put(strOo0o0Oo, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    OooOo0(map, childAt);
                }
            }
        }
    }

    public void OooOo00(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (C4951pG.OooO0OO(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                OooOo00(arrayList, childAt);
            }
        }
    }

    public void OooOo0O(@InterfaceC1485da C2569o00ooo0o<String, View> c2569o00ooo0o, @InterfaceC1485da Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = c2569o00ooo0o.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(C1864jG.oo0o0Oo(it.next().getValue()))) {
                it.remove();
            }
        }
    }

    public final void OooOo0o(@InterfaceC1485da List<OooOO0O> list, @InterfaceC1485da List<androidx.fragment.app.OooOO0O.C0261OooO0o0> list2, boolean z, @InterfaceC1485da Map<androidx.fragment.app.OooOO0O.C0261OooO0o0, Boolean> map) {
        int i;
        StringBuilder sb;
        String str;
        boolean z2;
        C0256OooO0Oo.OooO00o oooO00oOooO0o0;
        androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0;
        ViewGroup viewGroupOooOOO0 = OooOOO0();
        Context context = viewGroupOooOOO0.getContext();
        ArrayList<OooOO0O> arrayList = new ArrayList();
        Iterator<OooOO0O> it = list.iterator();
        boolean z3 = false;
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            OooOO0O next = it.next();
            if (next.OooO0Oo() || (oooO00oOooO0o0 = next.OooO0o0(context)) == null) {
                next.OooO00o();
            } else {
                Animator animator = oooO00oOooO0o0.OooO0O0;
                if (animator == null) {
                    arrayList.add(next);
                } else {
                    androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0OooO0O0 = next.OooO0O0();
                    Fragment fragmentOooO0o = c0261OooO0o0OooO0O0.OooO0o();
                    if (Boolean.TRUE.equals(map.get(c0261OooO0o0OooO0O0))) {
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Ignoring Animator set on ");
                            sb2.append(fragmentOooO0o);
                            sb2.append(" as this Fragment was involved in a Transition.");
                        }
                        next.OooO00o();
                    } else {
                        boolean z4 = c0261OooO0o0OooO0O0.OooO0o0() == androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.GONE;
                        if (z4) {
                            list2.remove(c0261OooO0o0OooO0O0);
                        }
                        View view = fragmentOooO0o.OoooOoo;
                        viewGroupOooOOO0.startViewTransition(view);
                        animator.addListener(new C0013OooO0OO(viewGroupOooOOO0, view, z4, c0261OooO0o0OooO0O0, next));
                        animator.setTarget(view);
                        animator.start();
                        if (FragmentManager.o0000O(2)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Animator from operation ");
                            c0261OooO0o0 = c0261OooO0o0OooO0O0;
                            sb3.append(c0261OooO0o0);
                            sb3.append(" has started.");
                        } else {
                            c0261OooO0o0 = c0261OooO0o0OooO0O0;
                        }
                        next.OooO0OO().OooO0Oo(new OooO0Oo(animator, c0261OooO0o0));
                        z3 = true;
                    }
                }
            }
        }
        for (OooOO0O oooOO0O : arrayList) {
            androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0OooO0O1 = oooOO0O.OooO0O0();
            Fragment fragmentOooO0o2 = c0261OooO0o0OooO0O1.OooO0o();
            if (z) {
                if (FragmentManager.o0000O(i)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(fragmentOooO0o2);
                    str = " as Animations cannot run alongside Transitions.";
                    sb.append(str);
                }
                oooOO0O.OooO00o();
            } else if (z3) {
                if (FragmentManager.o0000O(i)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(fragmentOooO0o2);
                    str = " as Animations cannot run alongside Animators.";
                    sb.append(str);
                }
                oooOO0O.OooO00o();
            } else {
                View view2 = fragmentOooO0o2.OoooOoo;
                Animation animation = (Animation) C1827ih.OooOO0o(((C0256OooO0Oo.OooO00o) C1827ih.OooOO0o(oooOO0O.OooO0o0(context))).OooO00o);
                if (c0261OooO0o0OooO0O1.OooO0o0() != androidx.fragment.app.OooOO0O.C0261OooO0o0.OooO0OO.REMOVED) {
                    view2.startAnimation(animation);
                    oooOO0O.OooO00o();
                    z2 = z3;
                } else {
                    viewGroupOooOOO0.startViewTransition(view2);
                    C0256OooO0Oo.OooO0O0 oooO0O0 = new C0256OooO0Oo.OooO0O0(animation, viewGroupOooOOO0, view2);
                    z2 = z3;
                    oooO0O0.setAnimationListener(new AnimationAnimationListenerC0252OooO0o0(c0261OooO0o0OooO0O1, viewGroupOooOOO0, view2, oooOO0O));
                    view2.startAnimation(oooO0O0);
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Animation from operation ");
                        sb4.append(c0261OooO0o0OooO0O1);
                        sb4.append(" has started.");
                    }
                }
                oooOO0O.OooO0OO().OooO0Oo(new OooO0o(view2, viewGroupOooOOO0, oooOO0O, c0261OooO0o0OooO0O1));
                z3 = z2;
                i = 2;
            }
        }
    }

    public final void OooOoO0(@InterfaceC1485da List<androidx.fragment.app.OooOO0O.C0261OooO0o0> list) {
        Fragment fragmentOooO0o = list.get(list.size() - 1).OooO0o();
        for (androidx.fragment.app.OooOO0O.C0261OooO0o0 c0261OooO0o0 : list) {
            c0261OooO0o0.OooO0o().OooooO0.OooO0OO = fragmentOooO0o.OooooO0.OooO0OO;
            c0261OooO0o0.OooO0o().OooooO0.OooO0Oo = fragmentOooO0o.OooooO0.OooO0Oo;
            c0261OooO0o0.OooO0o().OooooO0.OooO0o0 = fragmentOooO0o.OooooO0.OooO0o0;
            c0261OooO0o0.OooO0o().OooooO0.OooO0o = fragmentOooO0o.OooooO0.OooO0o;
        }
    }
}
