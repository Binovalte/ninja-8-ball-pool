package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ninja.engine.C1864jG;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0286OooO0oo extends OooOo {
    public static final boolean OooOoO = false;
    public static TimeInterpolator OooOoOO;
    public ArrayList<RecyclerView.AbstractC0333Oooo00o> OooOOOO = new ArrayList<>();
    public ArrayList<RecyclerView.AbstractC0333Oooo00o> OooOOOo = new ArrayList<>();
    public ArrayList<OooOO0> OooOOo0 = new ArrayList<>();
    public ArrayList<OooO> OooOOo = new ArrayList<>();
    public ArrayList<ArrayList<RecyclerView.AbstractC0333Oooo00o>> OooOOoo = new ArrayList<>();
    public ArrayList<ArrayList<OooOO0>> OooOo00 = new ArrayList<>();
    public ArrayList<ArrayList<OooO>> OooOo0 = new ArrayList<>();
    public ArrayList<RecyclerView.AbstractC0333Oooo00o> OooOo0O = new ArrayList<>();
    public ArrayList<RecyclerView.AbstractC0333Oooo00o> OooOo0o = new ArrayList<>();
    public ArrayList<RecyclerView.AbstractC0333Oooo00o> OooOo = new ArrayList<>();
    public ArrayList<RecyclerView.AbstractC0333Oooo00o> OooOoO0 = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO */
    public static class OooO {
        public RecyclerView.AbstractC0333Oooo00o OooO00o;
        public RecyclerView.AbstractC0333Oooo00o OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;

        public OooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2) {
            this.OooO00o = abstractC0333Oooo00o;
            this.OooO0O0 = abstractC0333Oooo00o2;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.OooO00o + ", newHolder=" + this.OooO0O0 + ", fromX=" + this.OooO0OO + ", fromY=" + this.OooO0Oo + ", toX=" + this.OooO0o0 + ", toY=" + this.OooO0o + '}';
        }

        public OooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2, int i, int i2, int i3, int i4) {
            this(abstractC0333Oooo00o, abstractC0333Oooo00o2);
            this.OooO0OO = i;
            this.OooO0Oo = i2;
            this.OooO0o0 = i3;
            this.OooO0o = i4;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ ArrayList OooOOoo;

        public OooO00o(ArrayList arrayList) {
            this.OooOOoo = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (OooOO0 oooOO0 : this.OooOOoo) {
                C0286OooO0oo.this.Ooooo00(oooOO0.OooO00o, oooOO0.OooO0O0, oooOO0.OooO0OO, oooOO0.OooO0Oo, oooOO0.OooO0o0);
            }
            this.OooOOoo.clear();
            C0286OooO0oo.this.OooOo00.remove(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ ArrayList OooOOoo;

        public OooO0O0(ArrayList arrayList) {
            this.OooOOoo = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.OooOOoo.iterator();
            while (it.hasNext()) {
                C0286OooO0oo.this.OoooOoo((OooO) it.next());
            }
            this.OooOOoo.clear();
            C0286OooO0oo.this.OooOo0.remove(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0OO */
    public class OooO0OO implements Runnable {
        public final /* synthetic */ ArrayList OooOOoo;

        public OooO0OO(ArrayList arrayList) {
            this.OooOOoo = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.OooOOoo.iterator();
            while (it.hasNext()) {
                C0286OooO0oo.this.OoooOoO((RecyclerView.AbstractC0333Oooo00o) it.next());
            }
            this.OooOOoo.clear();
            C0286OooO0oo.this.OooOOoo.remove(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0Oo, reason: case insensitive filesystem */
    public class C0287OooO0Oo extends AnimatorListenerAdapter {
        public final /* synthetic */ RecyclerView.AbstractC0333Oooo00o OooO00o;
        public final /* synthetic */ ViewPropertyAnimator OooO0O0;
        public final /* synthetic */ View OooO0OO;

        public C0287OooO0Oo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.OooO00o = abstractC0333Oooo00o;
            this.OooO0O0 = viewPropertyAnimator;
            this.OooO0OO = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0O0.setListener(null);
            this.OooO0OO.setAlpha(1.0f);
            C0286OooO0oo.this.Oooo0oO(this.OooO00o);
            C0286OooO0oo.this.OooOo.remove(this.OooO00o);
            C0286OooO0oo.this.OooooOO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0286OooO0oo.this.Oooo0oo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0o */
    public class OooO0o extends AnimatorListenerAdapter {
        public final /* synthetic */ RecyclerView.AbstractC0333Oooo00o OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ View OooO0OO;
        public final /* synthetic */ int OooO0Oo;
        public final /* synthetic */ ViewPropertyAnimator OooO0o0;

        public OooO0o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.OooO00o = abstractC0333Oooo00o;
            this.OooO0O0 = i;
            this.OooO0OO = view;
            this.OooO0Oo = i2;
            this.OooO0o0 = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.OooO0O0 != 0) {
                this.OooO0OO.setTranslationX(0.0f);
            }
            if (this.OooO0Oo != 0) {
                this.OooO0OO.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0o0.setListener(null);
            C0286OooO0oo.this.Oooo0o0(this.OooO00o);
            C0286OooO0oo.this.OooOo0o.remove(this.OooO00o);
            C0286OooO0oo.this.OooooOO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0286OooO0oo.this.Oooo0o(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0o0, reason: case insensitive filesystem */
    public class C0288OooO0o0 extends AnimatorListenerAdapter {
        public final /* synthetic */ RecyclerView.AbstractC0333Oooo00o OooO00o;
        public final /* synthetic */ View OooO0O0;
        public final /* synthetic */ ViewPropertyAnimator OooO0OO;

        public C0288OooO0o0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.OooO00o = abstractC0333Oooo00o;
            this.OooO0O0 = view;
            this.OooO0OO = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO0O0.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0OO.setListener(null);
            C0286OooO0oo.this.Oooo00o(this.OooO00o);
            C0286OooO0oo.this.OooOo0O.remove(this.OooO00o);
            C0286OooO0oo.this.OooooOO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0286OooO0oo.this.Oooo0(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0oO, reason: case insensitive filesystem */
    public class C0289OooO0oO extends AnimatorListenerAdapter {
        public final /* synthetic */ OooO OooO00o;
        public final /* synthetic */ ViewPropertyAnimator OooO0O0;
        public final /* synthetic */ View OooO0OO;

        public C0289OooO0oO(OooO oooO, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.OooO00o = oooO;
            this.OooO0O0 = viewPropertyAnimator;
            this.OooO0OO = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0O0.setListener(null);
            this.OooO0OO.setAlpha(1.0f);
            this.OooO0OO.setTranslationX(0.0f);
            this.OooO0OO.setTranslationY(0.0f);
            C0286OooO0oo.this.Oooo0O0(this.OooO00o.OooO00o, true);
            C0286OooO0oo.this.OooOoO0.remove(this.OooO00o.OooO00o);
            C0286OooO0oo.this.OooooOO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0286OooO0oo.this.Oooo0OO(this.OooO00o.OooO00o, true);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooO0oo, reason: collision with other inner class name */
    public class C0030OooO0oo extends AnimatorListenerAdapter {
        public final /* synthetic */ OooO OooO00o;
        public final /* synthetic */ ViewPropertyAnimator OooO0O0;
        public final /* synthetic */ View OooO0OO;

        public C0030OooO0oo(OooO oooO, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.OooO00o = oooO;
            this.OooO0O0 = viewPropertyAnimator;
            this.OooO0OO = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0O0.setListener(null);
            this.OooO0OO.setAlpha(1.0f);
            this.OooO0OO.setTranslationX(0.0f);
            this.OooO0OO.setTranslationY(0.0f);
            C0286OooO0oo.this.Oooo0O0(this.OooO00o.OooO0O0, false);
            C0286OooO0oo.this.OooOoO0.remove(this.OooO00o.OooO0O0);
            C0286OooO0oo.this.OooooOO();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0286OooO0oo.this.Oooo0OO(this.OooO00o.OooO0O0, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0oo$OooOO0 */
    public static class OooOO0 {
        public RecyclerView.AbstractC0333Oooo00o OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o0;

        public OooOO0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, int i3, int i4) {
            this.OooO00o = abstractC0333Oooo00o;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
            this.OooO0o0 = i4;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooO0oO(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da List<Object> list) {
        return !list.isEmpty() || super.OooO0oO(abstractC0333Oooo00o, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    @SuppressLint({"UnknownNullness"})
    public void OooOO0O(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        View view = abstractC0333Oooo00o.OooO00o;
        view.animate().cancel();
        int size = this.OooOOo0.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.OooOOo0.get(size).OooO00o == abstractC0333Oooo00o) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                Oooo0o0(abstractC0333Oooo00o);
                this.OooOOo0.remove(size);
            }
        }
        OooooOo(this.OooOOo, abstractC0333Oooo00o);
        if (this.OooOOOO.remove(abstractC0333Oooo00o)) {
            view.setAlpha(1.0f);
            Oooo0oO(abstractC0333Oooo00o);
        }
        if (this.OooOOOo.remove(abstractC0333Oooo00o)) {
            view.setAlpha(1.0f);
            Oooo00o(abstractC0333Oooo00o);
        }
        for (int size2 = this.OooOo0.size() - 1; size2 >= 0; size2--) {
            ArrayList<OooO> arrayList = this.OooOo0.get(size2);
            OooooOo(arrayList, abstractC0333Oooo00o);
            if (arrayList.isEmpty()) {
                this.OooOo0.remove(size2);
            }
        }
        for (int size3 = this.OooOo00.size() - 1; size3 >= 0; size3--) {
            ArrayList<OooOO0> arrayList2 = this.OooOo00.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).OooO00o == abstractC0333Oooo00o) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    Oooo0o0(abstractC0333Oooo00o);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.OooOo00.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.OooOOoo.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0333Oooo00o> arrayList3 = this.OooOOoo.get(size5);
            if (arrayList3.remove(abstractC0333Oooo00o)) {
                view.setAlpha(1.0f);
                Oooo00o(abstractC0333Oooo00o);
                if (arrayList3.isEmpty()) {
                    this.OooOOoo.remove(size5);
                }
            }
        }
        this.OooOo.remove(abstractC0333Oooo00o);
        this.OooOo0O.remove(abstractC0333Oooo00o);
        this.OooOoO0.remove(abstractC0333Oooo00o);
        this.OooOo0o.remove(abstractC0333Oooo00o);
        OooooOO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public void OooOO0o() {
        int size = this.OooOOo0.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            OooOO0 oooOO0 = this.OooOOo0.get(size);
            View view = oooOO0.OooO00o.OooO00o;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            Oooo0o0(oooOO0.OooO00o);
            this.OooOOo0.remove(size);
        }
        for (int size2 = this.OooOOOO.size() - 1; size2 >= 0; size2--) {
            Oooo0oO(this.OooOOOO.get(size2));
            this.OooOOOO.remove(size2);
        }
        int size3 = this.OooOOOo.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = this.OooOOOo.get(size3);
            abstractC0333Oooo00o.OooO00o.setAlpha(1.0f);
            Oooo00o(abstractC0333Oooo00o);
            this.OooOOOo.remove(size3);
        }
        for (int size4 = this.OooOOo.size() - 1; size4 >= 0; size4--) {
            Oooooo0(this.OooOOo.get(size4));
        }
        this.OooOOo.clear();
        if (OooOOo0()) {
            for (int size5 = this.OooOo00.size() - 1; size5 >= 0; size5--) {
                ArrayList<OooOO0> arrayList = this.OooOo00.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    OooOO0 oooOO1 = arrayList.get(size6);
                    View view2 = oooOO1.OooO00o.OooO00o;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    Oooo0o0(oooOO1.OooO00o);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.OooOo00.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.OooOOoo.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0333Oooo00o> arrayList2 = this.OooOOoo.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2 = arrayList2.get(size8);
                    abstractC0333Oooo00o2.OooO00o.setAlpha(1.0f);
                    Oooo00o(abstractC0333Oooo00o2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.OooOOoo.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.OooOo0.size() - 1; size9 >= 0; size9--) {
                ArrayList<OooO> arrayList3 = this.OooOo0.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    Oooooo0(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.OooOo0.remove(arrayList3);
                    }
                }
            }
            OooooO0(this.OooOo);
            OooooO0(this.OooOo0o);
            OooooO0(this.OooOo0O);
            OooooO0(this.OooOoO0);
            OooOO0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooOOo0() {
        return (this.OooOOOo.isEmpty() && this.OooOOo.isEmpty() && this.OooOOo0.isEmpty() && this.OooOOOO.isEmpty() && this.OooOo0o.isEmpty() && this.OooOo.isEmpty() && this.OooOo0O.isEmpty() && this.OooOoO0.isEmpty() && this.OooOo00.isEmpty() && this.OooOOoo.isEmpty() && this.OooOo0.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public void OooOo() {
        boolean z = !this.OooOOOO.isEmpty();
        boolean z2 = !this.OooOOo0.isEmpty();
        boolean z3 = !this.OooOOo.isEmpty();
        boolean z4 = !this.OooOOOo.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC0333Oooo00o> it = this.OooOOOO.iterator();
            while (it.hasNext()) {
                Ooooo0o(it.next());
            }
            this.OooOOOO.clear();
            if (z2) {
                ArrayList<OooOO0> arrayList = new ArrayList<>();
                arrayList.addAll(this.OooOOo0);
                this.OooOo00.add(arrayList);
                this.OooOOo0.clear();
                OooO00o oooO00o = new OooO00o(arrayList);
                if (z) {
                    C1864jG.o000O0(arrayList.get(0).OooO00o.OooO00o, oooO00o, OooOOOo());
                } else {
                    oooO00o.run();
                }
            }
            if (z3) {
                ArrayList<OooO> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.OooOOo);
                this.OooOo0.add(arrayList2);
                this.OooOOo.clear();
                OooO0O0 oooO0O0 = new OooO0O0(arrayList2);
                if (z) {
                    C1864jG.o000O0(arrayList2.get(0).OooO00o.OooO00o, oooO0O0, OooOOOo());
                } else {
                    oooO0O0.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.AbstractC0333Oooo00o> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.OooOOOo);
                this.OooOOoo.add(arrayList3);
                this.OooOOOo.clear();
                OooO0OO oooO0OO = new OooO0OO(arrayList3);
                if (z || z2 || z3) {
                    C1864jG.o000O0(arrayList3.get(0).OooO00o, oooO0OO, (z ? OooOOOo() : 0L) + Math.max(z2 ? OooOOOO() : 0L, z3 ? OooOOO() : 0L));
                } else {
                    oooO0OO.run();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.OooOo
    @SuppressLint({"UnknownNullness"})
    public boolean OooOooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooooO(abstractC0333Oooo00o);
        abstractC0333Oooo00o.OooO00o.setAlpha(0.0f);
        this.OooOOOo.add(abstractC0333Oooo00o);
        return true;
    }

    @Override // androidx.recyclerview.widget.OooOo
    @SuppressLint({"UnknownNullness"})
    public boolean OooOooo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2, int i, int i2, int i3, int i4) {
        if (abstractC0333Oooo00o == abstractC0333Oooo00o2) {
            return Oooo000(abstractC0333Oooo00o, i, i2, i3, i4);
        }
        float translationX = abstractC0333Oooo00o.OooO00o.getTranslationX();
        float translationY = abstractC0333Oooo00o.OooO00o.getTranslationY();
        float alpha = abstractC0333Oooo00o.OooO00o.getAlpha();
        OoooooO(abstractC0333Oooo00o);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        abstractC0333Oooo00o.OooO00o.setTranslationX(translationX);
        abstractC0333Oooo00o.OooO00o.setTranslationY(translationY);
        abstractC0333Oooo00o.OooO00o.setAlpha(alpha);
        if (abstractC0333Oooo00o2 != null) {
            OoooooO(abstractC0333Oooo00o2);
            abstractC0333Oooo00o2.OooO00o.setTranslationX(-i5);
            abstractC0333Oooo00o2.OooO00o.setTranslationY(-i6);
            abstractC0333Oooo00o2.OooO00o.setAlpha(0.0f);
        }
        this.OooOOo.add(new OooO(abstractC0333Oooo00o, abstractC0333Oooo00o2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.OooOo
    @SuppressLint({"UnknownNullness"})
    public boolean Oooo000(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, int i3, int i4) {
        View view = abstractC0333Oooo00o.OooO00o;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) abstractC0333Oooo00o.OooO00o.getTranslationY());
        OoooooO(abstractC0333Oooo00o);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            Oooo0o0(abstractC0333Oooo00o);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.OooOOo0.add(new OooOO0(abstractC0333Oooo00o, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.OooOo
    @SuppressLint({"UnknownNullness"})
    public boolean Oooo00O(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooooO(abstractC0333Oooo00o);
        this.OooOOOO.add(abstractC0333Oooo00o);
        return true;
    }

    public void OoooOoO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        View view = abstractC0333Oooo00o.OooO00o;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.OooOo0O.add(abstractC0333Oooo00o);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(OooOOO0()).setListener(new C0288OooO0o0(abstractC0333Oooo00o, view, viewPropertyAnimatorAnimate)).start();
    }

    public void OoooOoo(OooO oooO) {
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = oooO.OooO00o;
        View view = abstractC0333Oooo00o == null ? null : abstractC0333Oooo00o.OooO00o;
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2 = oooO.OooO0O0;
        View view2 = abstractC0333Oooo00o2 != null ? abstractC0333Oooo00o2.OooO00o : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(OooOOO());
            this.OooOoO0.add(oooO.OooO00o);
            duration.translationX(oooO.OooO0o0 - oooO.OooO0OO);
            duration.translationY(oooO.OooO0o - oooO.OooO0Oo);
            duration.alpha(0.0f).setListener(new C0289OooO0oO(oooO, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.OooOoO0.add(oooO.OooO0O0);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(OooOOO()).alpha(1.0f).setListener(new C0030OooO0oo(oooO, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public void Ooooo00(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, int i3, int i4) {
        View view = abstractC0333Oooo00o.OooO00o;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.OooOo0o.add(abstractC0333Oooo00o);
        viewPropertyAnimatorAnimate.setDuration(OooOOOO()).setListener(new OooO0o(abstractC0333Oooo00o, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }

    public final void Ooooo0o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        View view = abstractC0333Oooo00o.OooO00o;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.OooOo.add(abstractC0333Oooo00o);
        viewPropertyAnimatorAnimate.setDuration(OooOOOo()).alpha(0.0f).setListener(new C0287OooO0Oo(abstractC0333Oooo00o, viewPropertyAnimatorAnimate, view)).start();
    }

    public void OooooO0(List<RecyclerView.AbstractC0333Oooo00o> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).OooO00o.animate().cancel();
        }
    }

    public void OooooOO() {
        if (OooOOo0()) {
            return;
        }
        OooOO0();
    }

    public final void OooooOo(List<OooO> list, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        for (int size = list.size() - 1; size >= 0; size--) {
            OooO oooO = list.get(size);
            if (Oooooo(oooO, abstractC0333Oooo00o) && oooO.OooO00o == null && oooO.OooO0O0 == null) {
                list.remove(oooO);
            }
        }
    }

    public final boolean Oooooo(OooO oooO, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        boolean z = false;
        if (oooO.OooO0O0 == abstractC0333Oooo00o) {
            oooO.OooO0O0 = null;
        } else {
            if (oooO.OooO00o != abstractC0333Oooo00o) {
                return false;
            }
            oooO.OooO00o = null;
            z = true;
        }
        abstractC0333Oooo00o.OooO00o.setAlpha(1.0f);
        abstractC0333Oooo00o.OooO00o.setTranslationX(0.0f);
        abstractC0333Oooo00o.OooO00o.setTranslationY(0.0f);
        Oooo0O0(abstractC0333Oooo00o, z);
        return true;
    }

    public final void Oooooo0(OooO oooO) {
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = oooO.OooO00o;
        if (abstractC0333Oooo00o != null) {
            Oooooo(oooO, abstractC0333Oooo00o);
        }
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2 = oooO.OooO0O0;
        if (abstractC0333Oooo00o2 != null) {
            Oooooo(oooO, abstractC0333Oooo00o2);
        }
    }

    public final void OoooooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        if (OooOoOO == null) {
            OooOoOO = new ValueAnimator().getInterpolator();
        }
        abstractC0333Oooo00o.OooO00o.animate().setInterpolator(OooOoOO);
        OooOO0O(abstractC0333Oooo00o);
    }
}
