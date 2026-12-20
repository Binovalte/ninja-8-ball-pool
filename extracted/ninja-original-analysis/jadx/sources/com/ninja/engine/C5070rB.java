package com.ninja.engine;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.rB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5070rB {
    public static final String OooO0OO = "TransitionManager";
    public C2569o00ooo0o<C5626zo, VA> OooO00o = new C2569o00ooo0o<>();
    public C2569o00ooo0o<C5626zo, C2569o00ooo0o<C5626zo, VA>> OooO0O0 = new C2569o00ooo0o<>();
    public static VA OooO0Oo = new C2623o0O0O0O();
    public static ThreadLocal<WeakReference<C2569o00ooo0o<ViewGroup, ArrayList<VA>>>> OooO0o0 = new ThreadLocal<>();
    public static ArrayList<ViewGroup> OooO0o = new ArrayList<>();

    public static void OooO(@InterfaceC1485da C5626zo c5626zo) {
        OooO0OO(c5626zo, OooO0Oo);
    }

    public static void OooO00o(@InterfaceC1485da ViewGroup viewGroup) {
        OooO0O0(viewGroup, null);
    }

    public static void OooO0O0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka VA va) {
        if (OooO0o.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        OooO0o.add(viewGroup);
        if (va == null) {
            va = OooO0Oo;
        }
        VA vaClone = va.clone();
        OooOO0o(viewGroup, vaClone);
        C5626zo.OooO0oO(viewGroup, null);
        OooOO0O(viewGroup, vaClone);
    }

    public static void OooO0OO(C5626zo c5626zo, VA va) {
        ViewGroup viewGroupOooO0o0 = c5626zo.OooO0o0();
        if (OooO0o.contains(viewGroupOooO0o0)) {
            return;
        }
        C5626zo c5626zoOooO0OO = C5626zo.OooO0OO(viewGroupOooO0o0);
        if (va == null) {
            if (c5626zoOooO0OO != null) {
                c5626zoOooO0OO.OooO0O0();
            }
            c5626zo.OooO00o();
            return;
        }
        OooO0o.add(viewGroupOooO0o0);
        VA vaClone = va.clone();
        if (c5626zoOooO0OO != null && c5626zoOooO0OO.OooO0o()) {
            vaClone.o00000O(true);
        }
        OooOO0o(viewGroupOooO0o0, vaClone);
        c5626zo.OooO00o();
        OooOO0O(viewGroupOooO0o0, vaClone);
    }

    @InterfaceC0711Ka
    public static InterfaceC5397wB OooO0Oo(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da VA va) {
        if (OooO0o.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!va.o0OoOo0()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        OooO0o.add(viewGroup);
        VA vaClone = va.clone();
        C5455xB c5455xB = new C5455xB();
        c5455xB.o0000OO(vaClone);
        OooOO0o(viewGroup, c5455xB);
        C5626zo.OooO0oO(viewGroup, null);
        OooOO0O(viewGroup, c5455xB);
        viewGroup.invalidate();
        return c5455xB.OooOooO();
    }

    public static void OooO0o(@InterfaceC0711Ka ViewGroup viewGroup) {
        OooO0o.remove(viewGroup);
        ArrayList<VA> arrayList = OooO0oO().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((VA) arrayList2.get(size)).OoooO00(viewGroup);
        }
    }

    @InterfaceC0711Ka
    public static InterfaceC5397wB OooO0o0(@InterfaceC1485da C5626zo c5626zo, @InterfaceC1485da VA va) {
        ViewGroup viewGroupOooO0o0 = c5626zo.OooO0o0();
        if (!va.o0OoOo0()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        if (OooO0o.contains(viewGroupOooO0o0)) {
            return null;
        }
        C5626zo c5626zoOooO0OO = C5626zo.OooO0OO(viewGroupOooO0o0);
        if (!viewGroupOooO0o0.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            if (c5626zoOooO0OO != null) {
                c5626zoOooO0OO.OooO0O0();
            }
            c5626zo.OooO00o();
            return null;
        }
        OooO0o.add(viewGroupOooO0o0);
        VA vaClone = va.clone();
        C5455xB c5455xB = new C5455xB();
        c5455xB.o0000OO(vaClone);
        if (c5626zoOooO0OO != null && c5626zoOooO0OO.OooO0o()) {
            c5455xB.o00000O(true);
        }
        OooOO0o(viewGroupOooO0o0, c5455xB);
        c5626zo.OooO00o();
        OooOO0O(viewGroupOooO0o0, c5455xB);
        return c5455xB.OooOooO();
    }

    @PH
    public static C2569o00ooo0o<ViewGroup, ArrayList<VA>> OooO0oO() {
        C2569o00ooo0o<ViewGroup, ArrayList<VA>> c2569o00ooo0o;
        WeakReference<C2569o00ooo0o<ViewGroup, ArrayList<VA>>> weakReference = OooO0o0.get();
        if (weakReference != null && (c2569o00ooo0o = weakReference.get()) != null) {
            return c2569o00ooo0o;
        }
        C2569o00ooo0o<ViewGroup, ArrayList<VA>> c2569o00ooo0o2 = new C2569o00ooo0o<>();
        OooO0o0.set(new WeakReference<>(c2569o00ooo0o2));
        return c2569o00ooo0o2;
    }

    public static void OooOO0(@InterfaceC1485da C5626zo c5626zo, @InterfaceC0711Ka VA va) {
        OooO0OO(c5626zo, va);
    }

    public static void OooOO0O(ViewGroup viewGroup, VA va) {
        if (va == null || viewGroup == null) {
            return;
        }
        OooO00o oooO00o = new OooO00o(va, viewGroup);
        viewGroup.addOnAttachStateChangeListener(oooO00o);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(oooO00o);
    }

    public static void OooOO0o(ViewGroup viewGroup, VA va) {
        ArrayList<VA> arrayList = OooO0oO().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<VA> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().o0OOO0o(viewGroup);
            }
        }
        if (va != null) {
            va.OooOo(viewGroup, true);
        }
        C5626zo c5626zoOooO0OO = C5626zo.OooO0OO(viewGroup);
        if (c5626zoOooO0OO != null) {
            c5626zoOooO0OO.OooO0O0();
        }
    }

    public final VA OooO0oo(C5626zo c5626zo) {
        C2569o00ooo0o<C5626zo, VA> c2569o00ooo0o;
        VA va;
        C5626zo c5626zoOooO0OO = C5626zo.OooO0OO(c5626zo.OooO0o0());
        if (c5626zoOooO0OO != null && (c2569o00ooo0o = this.OooO0O0.get(c5626zo)) != null && (va = c2569o00ooo0o.get(c5626zoOooO0OO)) != null) {
            return va;
        }
        VA va2 = this.OooO00o.get(c5626zo);
        return va2 != null ? va2 : OooO0Oo;
    }

    public void OooOOO(@InterfaceC1485da C5626zo c5626zo, @InterfaceC0711Ka VA va) {
        this.OooO00o.put(c5626zo, va);
    }

    public void OooOOO0(@InterfaceC1485da C5626zo c5626zo, @InterfaceC1485da C5626zo c5626zo2, @InterfaceC0711Ka VA va) {
        C2569o00ooo0o<C5626zo, VA> c2569o00ooo0o = this.OooO0O0.get(c5626zo2);
        if (c2569o00ooo0o == null) {
            c2569o00ooo0o = new C2569o00ooo0o<>();
            this.OooO0O0.put(c5626zo2, c2569o00ooo0o);
        }
        c2569o00ooo0o.put(c5626zo, va);
    }

    public void OooOOOO(@InterfaceC1485da C5626zo c5626zo) {
        OooO0OO(c5626zo, OooO0oo(c5626zo));
    }

    /* JADX INFO: renamed from: com.ninja.engine.rB$OooO00o */
    public static class OooO00o implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        public VA OooOOoo;
        public ViewGroup OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.rB$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0141OooO00o extends C5006qB {
            public final /* synthetic */ C2569o00ooo0o OooO00o;

            public C0141OooO00o(C2569o00ooo0o c2569o00ooo0o) {
                this.OooO00o = c2569o00ooo0o;
            }

            @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
            public void OooOOo0(@InterfaceC1485da VA va) {
                ((ArrayList) this.OooO00o.get(OooO00o.this.OooOo00)).remove(va);
                va.oo0o0Oo(this);
            }
        }

        public OooO00o(VA va, ViewGroup viewGroup) {
            this.OooOOoo = va;
            this.OooOo00 = viewGroup;
        }

        public final void OooO00o() {
            this.OooOo00.getViewTreeObserver().removeOnPreDrawListener(this);
            this.OooOo00.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            OooO00o();
            if (!C5070rB.OooO0o.remove(this.OooOo00)) {
                return true;
            }
            C2569o00ooo0o<ViewGroup, ArrayList<VA>> c2569o00ooo0oOooO0oO = C5070rB.OooO0oO();
            ArrayList<VA> arrayList = c2569o00ooo0oOooO0oO.get(this.OooOo00);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c2569o00ooo0oOooO0oO.put(this.OooOo00, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.OooOOoo);
            this.OooOOoo.OooO0o0(new C0141OooO00o(c2569o00ooo0oOooO0oO));
            this.OooOOoo.OooOo(this.OooOo00, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((VA) it.next()).o000000o(this.OooOo00);
                }
            }
            this.OooOOoo.o0Oo0oo(this.OooOo00);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            OooO00o();
            C5070rB.OooO0o.remove(this.OooOo00);
            ArrayList<VA> arrayList = C5070rB.OooO0oO().get(this.OooOo00);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<VA> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().o000000o(this.OooOo00);
                }
            }
            this.OooOOoo.OooOoO(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
