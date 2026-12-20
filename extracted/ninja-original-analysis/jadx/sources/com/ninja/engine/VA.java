package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
public abstract class VA implements Cloneable {
    public static final String OooooOO = "Transition";
    public static final int Oooooo = 1;
    public static final boolean Oooooo0 = false;
    public static final int OoooooO = 1;
    public static final int Ooooooo = 2;
    public static final int o00O0O = 4;
    public static final String o00Oo0 = "instance";
    public static final String o00Ooo = "name";
    public static final String o00o0O = "id";
    public static final String o00ooo = "itemId";
    public static final int o0OoOo0 = 3;
    public static final int ooOO = 4;
    public ArrayList<DB> Oooo0o;
    public ArrayList<DB> Oooo0o0;
    public OooOO0[] Oooo0oO;
    public AbstractC5271uB OoooOOo;
    public OooO0o OoooOo0;
    public C2569o00ooo0o<String, String> OoooOoO;
    public long Ooooo00;
    public OooO Ooooo0o;
    public long OooooO0;
    public static final Animator[] OooooOo = new Animator[0];
    public static final int[] oo000o = {2, 1, 3, 4};
    public static final AbstractC0743Ld o00oO0o = new OooO0OO();
    public static ThreadLocal<C2569o00ooo0o<Animator, C1113OooO0Oo>> o00oO0O = new ThreadLocal<>();
    public String OooOOoo = getClass().getName();
    public long OooOo00 = -1;
    public long OooOo0 = -1;
    public TimeInterpolator OooOo0O = null;
    public ArrayList<Integer> OooOo0o = new ArrayList<>();
    public ArrayList<View> OooOo = new ArrayList<>();
    public ArrayList<String> OooOoO0 = null;
    public ArrayList<Class<?>> OooOoO = null;
    public ArrayList<Integer> OooOoOO = null;
    public ArrayList<View> OooOoo0 = null;
    public ArrayList<Class<?>> OooOoo = null;
    public ArrayList<String> OooOooO = null;
    public ArrayList<Integer> OooOooo = null;
    public ArrayList<View> Oooo000 = null;
    public ArrayList<Class<?>> Oooo00O = null;
    public EB Oooo00o = new EB();
    public EB Oooo0 = new EB();
    public C5455xB Oooo0O0 = null;
    public int[] Oooo0OO = oo000o;
    public boolean Oooo0oo = false;
    public ArrayList<Animator> Oooo = new ArrayList<>();
    public Animator[] OoooO00 = OooooOo;
    public int OoooO0 = 0;
    public boolean OoooO0O = false;
    public boolean OoooO = false;
    public VA OoooOO0 = null;
    public ArrayList<OooOO0> o000oOoO = null;
    public ArrayList<Animator> OoooOOO = new ArrayList<>();
    public AbstractC0743Ld OoooOoo = o00oO0o;

    @InterfaceC1300am(34)
    public class OooO extends C5006qB implements InterfaceC5397wB, AbstractC3673oOOo0OOO.InterfaceC3680OooOOo {
        public Runnable OooO;
        public boolean OooO0Oo;
        public C0532Du OooO0o;
        public boolean OooO0o0;
        public long OooO00o = -1;
        public ArrayList<InterfaceC3798oOo00oO0<InterfaceC5397wB>> OooO0O0 = null;
        public ArrayList<InterfaceC3798oOo00oO0<InterfaceC5397wB>> OooO0OO = null;
        public InterfaceC3798oOo00oO0<InterfaceC5397wB>[] OooO0oO = null;
        public final PF OooO0oo = new PF();

        public OooO() {
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooO(@InterfaceC1485da InterfaceC3798oOo00oO0<InterfaceC5397wB> interfaceC3798oOo00oO0) {
            ArrayList<InterfaceC3798oOo00oO0<InterfaceC5397wB>> arrayList = this.OooO0O0;
            if (arrayList != null) {
                arrayList.remove(interfaceC3798oOo00oO0);
                if (this.OooO0O0.isEmpty()) {
                    this.OooO0O0 = null;
                }
            }
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
            this.OooO0o0 = true;
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooO0Oo(@InterfaceC1485da InterfaceC3798oOo00oO0<InterfaceC5397wB> interfaceC3798oOo00oO0) {
            ArrayList<InterfaceC3798oOo00oO0<InterfaceC5397wB>> arrayList = this.OooO0OO;
            if (arrayList != null) {
                arrayList.remove(interfaceC3798oOo00oO0);
            }
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooO0o(float f) {
            if (this.OooO0o != null) {
                throw new IllegalStateException("setCurrentFraction() called after animation has been started");
            }
            OooOO0((long) (f * OooOOoo()));
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public long OooO0oO() {
            return Math.min(OooOOoo(), Math.max(0L, this.OooO00o));
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public boolean OooO0oo() {
            return this.OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooOO0(long j) {
            if (this.OooO0o != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j == this.OooO00o || !OooO0oo()) {
                return;
            }
            if (!this.OooO0o0) {
                if (j != 0 || this.OooO00o <= 0) {
                    long jOooOOoo = OooOOoo();
                    if (j == jOooOOoo && this.OooO00o < jOooOOoo) {
                        j = 1 + jOooOOoo;
                    }
                } else {
                    j = -1;
                }
                long j2 = this.OooO00o;
                if (j != j2) {
                    VA.this.o00000OO(j, j2);
                    this.OooO00o = j;
                }
            }
            OooOo0O();
            this.OooO0oo.OooO00o(AnimationUtils.currentAnimationTimeMillis(), j);
        }

        @Override // com.ninja.engine.AbstractC3673oOOo0OOO.InterfaceC3680OooOOo
        public void OooOO0O(AbstractC3673oOOo0OOO abstractC3673oOOo0OOO, float f, float f2) {
            long jMax = Math.max(-1L, Math.min(OooOOoo() + 1, Math.round(f)));
            VA.this.o00000OO(jMax, this.OooO00o);
            this.OooO00o = jMax;
            OooOo0O();
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooOO0o() {
            OooOo0o();
            this.OooO0o.OooOoO(OooOOoo() + 1);
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooOOO(@InterfaceC1485da InterfaceC3798oOo00oO0<InterfaceC5397wB> interfaceC3798oOo00oO0) {
            if (this.OooO0OO == null) {
                this.OooO0OO = new ArrayList<>();
            }
            this.OooO0OO.add(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooOOO0(@InterfaceC1485da Runnable runnable) {
            this.OooO = runnable;
            OooOo0o();
            this.OooO0o.OooOoO(0.0f);
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public void OooOOOo(@InterfaceC1485da InterfaceC3798oOo00oO0<InterfaceC5397wB> interfaceC3798oOo00oO0) {
            if (OooO0oo()) {
                interfaceC3798oOo00oO0.accept(this);
                return;
            }
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new ArrayList<>();
            }
            this.OooO0O0.add(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public float OooOOo() {
            return OooO0oO() / OooOOoo();
        }

        @Override // com.ninja.engine.InterfaceC5397wB
        public long OooOOoo() {
            return VA.this.Oooooo0();
        }

        public void OooOo() {
            long j = OooOOoo() == 0 ? 1L : 0L;
            VA.this.o00000OO(j, this.OooO00o);
            this.OooO00o = j;
        }

        public final void OooOo0O() {
            ArrayList<InterfaceC3798oOo00oO0<InterfaceC5397wB>> arrayList = this.OooO0OO;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.OooO0OO.size();
            if (this.OooO0oO == null) {
                this.OooO0oO = new InterfaceC3798oOo00oO0[size];
            }
            InterfaceC3798oOo00oO0<InterfaceC5397wB>[] interfaceC3798oOo00oO0Arr = (InterfaceC3798oOo00oO0[]) this.OooO0OO.toArray(this.OooO0oO);
            this.OooO0oO = null;
            for (int i = 0; i < size; i++) {
                interfaceC3798oOo00oO0Arr[i].accept(this);
                interfaceC3798oOo00oO0Arr[i] = null;
            }
            this.OooO0oO = interfaceC3798oOo00oO0Arr;
        }

        public final void OooOo0o() {
            if (this.OooO0o != null) {
                return;
            }
            this.OooO0oo.OooO00o(AnimationUtils.currentAnimationTimeMillis(), this.OooO00o);
            this.OooO0o = new C0532Du(new C4060oo000Ooo());
            C0565Eu c0565Eu = new C0565Eu();
            c0565Eu.OooO0oO(1.0f);
            c0565Eu.OooO(200.0f);
            this.OooO0o.OooOooO(c0565Eu);
            this.OooO0o.OooOo00(this.OooO00o);
            this.OooO0o.OooO0OO(this);
            this.OooO0o.OooOo0(this.OooO0oo.OooO0O0());
            this.OooO0o.OooOOOo(OooOOoo() + 1);
            this.OooO0o.OooOOo0(-1.0f);
            this.OooO0o.OooOOo(4.0f);
            this.OooO0o.OooO0O0(new AbstractC3673oOOo0OOO.InterfaceC3681OooOOo0() { // from class: com.ninja.engine.YA
                @Override // com.ninja.engine.AbstractC3673oOOo0OOO.InterfaceC3681OooOOo0
                public final void OooO00o(AbstractC3673oOOo0OOO abstractC3673oOOo0OOO, boolean z, float f, float f2) {
                    this.OooO00o.OooOoO0(abstractC3673oOOo0OOO, z, f, f2);
                }
            });
        }

        public void OooOoO() {
            this.OooO0Oo = true;
            ArrayList<InterfaceC3798oOo00oO0<InterfaceC5397wB>> arrayList = this.OooO0O0;
            if (arrayList != null) {
                this.OooO0O0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).accept(this);
                }
            }
            OooOo0O();
        }

        public final /* synthetic */ void OooOoO0(AbstractC3673oOOo0OOO abstractC3673oOOo0OOO, boolean z, float f, float f2) {
            if (z) {
                return;
            }
            if (f >= 1.0f) {
                VA.this.o0ooOOo(OooOO0O.OooO0O0, false);
                return;
            }
            long jOooOOoo = OooOOoo();
            VA vaO0000Oo0 = ((C5455xB) VA.this).o0000Oo0(0);
            VA va = vaO0000Oo0.OoooOO0;
            vaO0000Oo0.OoooOO0 = null;
            VA.this.o00000OO(-1L, this.OooO00o);
            VA.this.o00000OO(jOooOOoo, -1L);
            this.OooO00o = jOooOOoo;
            Runnable runnable = this.OooO;
            if (runnable != null) {
                runnable.run();
            }
            VA.this.OoooOOO.clear();
            if (va != null) {
                va.o0ooOOo(OooOO0O.OooO0O0, true);
            }
        }
    }

    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ C2569o00ooo0o OooO00o;

        public OooO00o(C2569o00ooo0o c2569o00ooo0o) {
            this.OooO00o = c2569o00ooo0o;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.remove(animator);
            VA.this.Oooo.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            VA.this.Oooo.add(animator);
        }
    }

    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VA.this.OooOooo();
            animator.removeListener(this);
        }
    }

    public class OooO0OO extends AbstractC0743Ld {
        @Override // com.ninja.engine.AbstractC0743Ld
        @InterfaceC1485da
        public Path OooO00o(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.VA$OooO0Oo, reason: case insensitive filesystem */
    public static class C1113OooO0Oo {
        public View OooO00o;
        public String OooO0O0;
        public DB OooO0OO;
        public WindowId OooO0Oo;
        public Animator OooO0o;
        public VA OooO0o0;

        public C1113OooO0Oo(View view, String str, VA va, WindowId windowId, DB db, Animator animator) {
            this.OooO00o = view;
            this.OooO0O0 = str;
            this.OooO0OO = db;
            this.OooO0Oo = windowId;
            this.OooO0o0 = va;
            this.OooO0o = animator;
        }
    }

    public static abstract class OooO0o {
        @InterfaceC0711Ka
        public abstract Rect OooO00o(@InterfaceC1485da VA va);
    }

    /* JADX INFO: renamed from: com.ninja.engine.VA$OooO0o0, reason: case insensitive filesystem */
    public static class C1114OooO0o0 {
        public static <T> ArrayList<T> OooO00o(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        public static <T> ArrayList<T> OooO0O0(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.VA$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(26)
    public static class C1115OooO0oO {
        @InterfaceC3578oOOO0o0
        public static long OooO00o(Animator animator) {
            return animator.getTotalDuration();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(Animator animator, long j) {
            ((AnimatorSet) animator).setCurrentPlayTime(j);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.VA$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1116OooO0oo {
    }

    public interface OooOO0 {
        void OooO00o(@InterfaceC1485da VA va);

        void OooO0O0(@InterfaceC1485da VA va, boolean z);

        void OooO0OO(@InterfaceC1485da VA va);

        void OooO0o0(@InterfaceC1485da VA va);

        void OooOOOO(@InterfaceC1485da VA va);

        void OooOOo0(@InterfaceC1485da VA va);

        void OooOo00(@InterfaceC1485da VA va, boolean z);
    }

    public interface OooOO0O {
        public static final OooOO0O OooO00o = new OooOO0O() { // from class: com.ninja.engine.aB
            @Override // com.ninja.engine.VA.OooOO0O
            public final void OooO00o(VA.OooOO0 oooOO0, VA va, boolean z) {
                oooOO0.OooO0O0(va, z);
            }
        };
        public static final OooOO0O OooO0O0 = new OooOO0O() { // from class: com.ninja.engine.bB
            @Override // com.ninja.engine.VA.OooOO0O
            public final void OooO00o(VA.OooOO0 oooOO0, VA va, boolean z) {
                oooOO0.OooOo00(va, z);
            }
        };
        public static final OooOO0O OooO0OO = new OooOO0O() { // from class: com.ninja.engine.cB
            @Override // com.ninja.engine.VA.OooOO0O
            public final void OooO00o(VA.OooOO0 oooOO0, VA va, boolean z) {
                oooOO0.OooO0OO(va);
            }
        };
        public static final OooOO0O OooO0Oo = new OooOO0O() { // from class: com.ninja.engine.dB
            @Override // com.ninja.engine.VA.OooOO0O
            public final void OooO00o(VA.OooOO0 oooOO0, VA va, boolean z) {
                oooOO0.OooOOOO(va);
            }
        };
        public static final OooOO0O OooO0o0 = new OooOO0O() { // from class: com.ninja.engine.eB
            @Override // com.ninja.engine.VA.OooOO0O
            public final void OooO00o(VA.OooOO0 oooOO0, VA va, boolean z) {
                oooOO0.OooO00o(va);
            }
        };

        void OooO00o(@InterfaceC1485da OooOO0 oooOO0, @InterfaceC1485da VA va, boolean z);
    }

    public VA() {
    }

    public static void OooOOOO(EB eb, View view, DB db) {
        eb.OooO00o.put(view, db);
        int id = view.getId();
        if (id >= 0) {
            if (eb.OooO0O0.indexOfKey(id) >= 0) {
                eb.OooO0O0.put(id, null);
            } else {
                eb.OooO0O0.put(id, view);
            }
        }
        String strOo0o0Oo = C1864jG.oo0o0Oo(view);
        if (strOo0o0Oo != null) {
            if (eb.OooO0Oo.containsKey(strOo0o0Oo)) {
                eb.OooO0Oo.put(strOo0o0Oo, null);
            } else {
                eb.OooO0Oo.put(strOo0o0Oo, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (eb.OooO0OO.OooOOOO(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    eb.OooO0OO.OooOo00(itemIdAtPosition, view);
                    return;
                }
                View viewOooOO0 = eb.OooO0OO.OooOO0(itemIdAtPosition);
                if (viewOooOO0 != null) {
                    viewOooOO0.setHasTransientState(false);
                    eb.OooO0OO.OooOo00(itemIdAtPosition, null);
                }
            }
        }
    }

    public static boolean OooOOOo(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static <T> ArrayList<T> Oooo0O0(ArrayList<T> arrayList, T t, boolean z) {
        if (t != null) {
            return z ? C1114OooO0o0.OooO00o(arrayList, t) : C1114OooO0o0.OooO0O0(arrayList, t);
        }
        return arrayList;
    }

    public static C2569o00ooo0o<Animator, C1113OooO0Oo> OoooOoo() {
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0o = o00oO0O.get();
        if (c2569o00ooo0o != null) {
            return c2569o00ooo0o;
        }
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0o2 = new C2569o00ooo0o<>();
        o00oO0O.set(c2569o00ooo0o2);
        return c2569o00ooo0o2;
    }

    public static boolean o00O0O(int i) {
        return i >= 1 && i <= 4;
    }

    public static boolean o00Ooo(DB db, DB db2, String str) {
        Object obj = db.OooO00o.get(str);
        Object obj2 = db2.OooO00o.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static int[] o0ooOoO(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(strTrim)) {
                iArr[i] = 3;
            } else if (o00Oo0.equalsIgnoreCase(strTrim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(strTrim)) {
                iArr[i] = 2;
            } else if (o00ooo.equalsIgnoreCase(strTrim)) {
                iArr[i] = 4;
            } else {
                if (!strTrim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + strTrim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            }
            i++;
        }
        return iArr;
    }

    @InterfaceC1485da
    public VA OooO(@InterfaceC1485da Class<?> cls) {
        if (this.OooOoO == null) {
            this.OooOoO = new ArrayList<>();
        }
        this.OooOoO.add(cls);
        return this;
    }

    @InterfaceC1485da
    public VA OooO0o(@InterfaceC4558ooOOOoO int i) {
        if (i != 0) {
            this.OooOo0o.add(Integer.valueOf(i));
        }
        return this;
    }

    @InterfaceC1485da
    public VA OooO0o0(@InterfaceC1485da OooOO0 oooOO0) {
        if (this.o000oOoO == null) {
            this.o000oOoO = new ArrayList<>();
        }
        this.o000oOoO.add(oooOO0);
        return this;
    }

    @InterfaceC1485da
    public VA OooO0oO(@InterfaceC1485da View view) {
        this.OooOo.add(view);
        return this;
    }

    @InterfaceC1485da
    public VA OooOO0(@InterfaceC1485da String str) {
        if (this.OooOoO0 == null) {
            this.OooOoO0 = new ArrayList<>();
        }
        this.OooOoO0.add(str);
        return this;
    }

    public final void OooOOO(C2569o00ooo0o<View, DB> c2569o00ooo0o, C2569o00ooo0o<View, DB> c2569o00ooo0o2) {
        for (int i = 0; i < c2569o00ooo0o.size(); i++) {
            DB dbOooOOO0 = c2569o00ooo0o.OooOOO0(i);
            if (o00Oo0(dbOooOOO0.OooO0O0)) {
                this.Oooo0o0.add(dbOooOOO0);
                this.Oooo0o.add(null);
            }
        }
        for (int i2 = 0; i2 < c2569o00ooo0o2.size(); i2++) {
            DB dbOooOOO1 = c2569o00ooo0o2.OooOOO0(i2);
            if (o00Oo0(dbOooOOO1.OooO0O0)) {
                this.Oooo0o.add(dbOooOOO1);
                this.Oooo0o0.add(null);
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOo0(@InterfaceC0711Ka Animator animator) {
        if (animator == null) {
            OooOooo();
            return;
        }
        if (OoooO0() >= 0) {
            animator.setDuration(OoooO0());
        }
        if (Ooooo00() >= 0) {
            animator.setStartDelay(Ooooo00() + animator.getStartDelay());
        }
        if (OoooOO0() != null) {
            animator.setInterpolator(OoooOO0());
        }
        animator.addListener(new OooO0O0());
        animator.start();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOoo() {
        int size = this.Oooo.size();
        Animator[] animatorArr = (Animator[]) this.Oooo.toArray(this.OoooO00);
        this.OoooO00 = OooooOo;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.OoooO00 = animatorArr;
        o0ooOOo(OooOO0O.OooO0OO, false);
    }

    public void OooOo(@InterfaceC1485da ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C2569o00ooo0o<String, String> c2569o00ooo0o;
        OooOoO(z);
        if ((this.OooOo0o.size() > 0 || this.OooOo.size() > 0) && (((arrayList = this.OooOoO0) == null || arrayList.isEmpty()) && ((arrayList2 = this.OooOoO) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.OooOo0o.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.OooOo0o.get(i).intValue());
                if (viewFindViewById != null) {
                    DB db = new DB(viewFindViewById);
                    if (z) {
                        OooOo0o(db);
                    } else {
                        OooOo00(db);
                    }
                    db.OooO0OO.add(this);
                    OooOo0O(db);
                    OooOOOO(z ? this.Oooo00o : this.Oooo0, viewFindViewById, db);
                }
            }
            for (int i2 = 0; i2 < this.OooOo.size(); i2++) {
                View view = this.OooOo.get(i2);
                DB db2 = new DB(view);
                if (z) {
                    OooOo0o(db2);
                } else {
                    OooOo00(db2);
                }
                db2.OooO0OO.add(this);
                OooOo0O(db2);
                OooOOOO(z ? this.Oooo00o : this.Oooo0, view, db2);
            }
        } else {
            OooOo0(viewGroup, z);
        }
        if (z || (c2569o00ooo0o = this.OoooOoO) == null) {
            return;
        }
        int size = c2569o00ooo0o.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.Oooo00o.OooO0Oo.remove(this.OoooOoO.OooO(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.Oooo00o.OooO0Oo.put(this.OoooOoO.OooOOO0(i4), view2);
            }
        }
    }

    public final void OooOo0(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.OooOoOO;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.OooOoo0;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.OooOoo;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.OooOoo.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    DB db = new DB(view);
                    if (z) {
                        OooOo0o(db);
                    } else {
                        OooOo00(db);
                    }
                    db.OooO0OO.add(this);
                    OooOo0O(db);
                    OooOOOO(z ? this.Oooo00o : this.Oooo0, view, db);
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.OooOooo;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.Oooo000;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.Oooo00O;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.Oooo00O.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                OooOo0(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public abstract void OooOo00(@InterfaceC1485da DB db);

    public void OooOo0O(DB db) {
        String[] strArrOooO0O0;
        if (this.OoooOOo == null || db.OooO00o.isEmpty() || (strArrOooO0O0 = this.OoooOOo.OooO0O0()) == null) {
            return;
        }
        for (String str : strArrOooO0O0) {
            if (!db.OooO00o.containsKey(str)) {
                this.OoooOOo.OooO00o(db);
                return;
            }
        }
    }

    public abstract void OooOo0o(@InterfaceC1485da DB db);

    public void OooOoO(boolean z) {
        EB eb;
        if (z) {
            this.Oooo00o.OooO00o.clear();
            this.Oooo00o.OooO0O0.clear();
            eb = this.Oooo00o;
        } else {
            this.Oooo0.OooO00o.clear();
            this.Oooo0.OooO0O0.clear();
            eb = this.Oooo0;
        }
        eb.OooO0OO.OooO0Oo();
    }

    @Override // 
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOoOO, reason: merged with bridge method [inline-methods] */
    public VA clone() {
        try {
            VA va = (VA) super.clone();
            va.OoooOOO = new ArrayList<>();
            va.Oooo00o = new EB();
            va.Oooo0 = new EB();
            va.Oooo0o0 = null;
            va.Oooo0o = null;
            va.Ooooo0o = null;
            va.OoooOO0 = this;
            va.o000oOoO = null;
            return va;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void OooOoo(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da EB eb, @InterfaceC1485da EB eb2, @InterfaceC1485da ArrayList<DB> arrayList, @InterfaceC1485da ArrayList<DB> arrayList2) {
        Animator animatorOooOoo0;
        int i;
        int i2;
        View view;
        Animator animator;
        DB db;
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0oOoooOoo = OoooOoo();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z = OoooOoO().Ooooo0o != null;
        long jMin = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            DB db2 = arrayList.get(i3);
            DB db3 = arrayList2.get(i3);
            if (db2 != null && !db2.OooO0OO.contains(this)) {
                db2 = null;
            }
            if (db3 != null && !db3.OooO0OO.contains(this)) {
                db3 = null;
            }
            if (!(db2 == null && db3 == null) && ((db2 == null || db3 == null || ooOO(db2, db3)) && (animatorOooOoo0 = OooOoo0(viewGroup, db2, db3)) != null)) {
                if (db3 != null) {
                    view = db3.OooO0O0;
                    String[] strArrOooooo = Oooooo();
                    Animator animator2 = animatorOooOoo0;
                    if (strArrOooooo != null && strArrOooooo.length > 0) {
                        db = new DB(view);
                        i = size;
                        DB db4 = eb2.OooO00o.get(view);
                        if (db4 != null) {
                            int i4 = 0;
                            while (i4 < strArrOooooo.length) {
                                Map<String, Object> map = db.OooO00o;
                                int i5 = i3;
                                String str = strArrOooooo[i4];
                                map.put(str, db4.OooO00o.get(str));
                                i4++;
                                i3 = i5;
                                strArrOooooo = strArrOooooo;
                            }
                        }
                        i2 = i3;
                        int size2 = c2569o00ooo0oOoooOoo.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            C1113OooO0Oo c1113OooO0Oo = c2569o00ooo0oOoooOoo.get(c2569o00ooo0oOoooOoo.OooO(i6));
                            if (c1113OooO0Oo.OooO0OO != null && c1113OooO0Oo.OooO00o == view && c1113OooO0Oo.OooO0O0.equals(OoooOOO()) && c1113OooO0Oo.OooO0OO.equals(db)) {
                                animator2 = null;
                                break;
                            }
                        }
                    } else {
                        i = size;
                        i2 = i3;
                        db = null;
                    }
                    animator = animator2;
                } else {
                    i = size;
                    i2 = i3;
                    view = db2.OooO0O0;
                    animator = animatorOooOoo0;
                    db = null;
                }
                if (animator != null) {
                    AbstractC5271uB abstractC5271uB = this.OoooOOo;
                    if (abstractC5271uB != null) {
                        long jOooO0OO = abstractC5271uB.OooO0OO(viewGroup, this, db2, db3);
                        sparseIntArray.put(this.OoooOOO.size(), (int) jOooO0OO);
                        jMin = Math.min(jOooO0OO, jMin);
                    }
                    long j = jMin;
                    C1113OooO0Oo c1113OooO0Oo2 = new C1113OooO0Oo(view, OoooOOO(), this, viewGroup.getWindowId(), db, animator);
                    Animator animator3 = animator;
                    if (z) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator);
                        animator3 = animatorSet;
                    }
                    c2569o00ooo0oOoooOoo.put(animator3, c1113OooO0Oo2);
                    this.OoooOOO.add(animator3);
                    jMin = j;
                }
            } else {
                i = size;
                i2 = i3;
            }
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                C1113OooO0Oo c1113OooO0Oo3 = c2569o00ooo0oOoooOoo.get(this.OoooOOO.get(sparseIntArray.keyAt(i7)));
                c1113OooO0Oo3.OooO0o.setStartDelay((((long) sparseIntArray.valueAt(i7)) - jMin) + c1113OooO0Oo3.OooO0o.getStartDelay());
            }
        }
    }

    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        return null;
    }

    @InterfaceC1300am(34)
    @InterfaceC1485da
    public InterfaceC5397wB OooOooO() {
        OooO oooO = new OooO();
        this.Ooooo0o = oooO;
        OooO0o0(oooO);
        return this.Ooooo0o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOooo() {
        int i = this.OoooO0 - 1;
        this.OoooO0 = i;
        if (i == 0) {
            o0ooOOo(OooOO0O.OooO0O0, false);
            for (int i2 = 0; i2 < this.Oooo00o.OooO0OO.OooOooO(); i2++) {
                View viewOooOooo = this.Oooo00o.OooO0OO.OooOooo(i2);
                if (viewOooOooo != null) {
                    viewOooOooo.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < this.Oooo0.OooO0OO.OooOooO(); i3++) {
                View viewOooOooo2 = this.Oooo0.OooO0OO.OooOooo(i3);
                if (viewOooOooo2 != null) {
                    viewOooOooo2.setHasTransientState(false);
                }
            }
            this.OoooO = true;
        }
    }

    public final ArrayList<View> Oooo(ArrayList<View> arrayList, View view, boolean z) {
        if (view != null) {
            return z ? C1114OooO0o0.OooO00o(arrayList, view) : C1114OooO0o0.OooO0O0(arrayList, view);
        }
        return arrayList;
    }

    public final ArrayList<Integer> Oooo0(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i <= 0) {
            return arrayList;
        }
        Integer numValueOf = Integer.valueOf(i);
        return z ? C1114OooO0o0.OooO00o(arrayList, numValueOf) : C1114OooO0o0.OooO0O0(arrayList, numValueOf);
    }

    @InterfaceC1485da
    public VA Oooo000(@InterfaceC4558ooOOOoO int i, boolean z) {
        this.OooOooo = Oooo0(this.OooOooo, i, z);
        return this;
    }

    @InterfaceC1485da
    public VA Oooo00O(@InterfaceC1485da View view, boolean z) {
        this.Oooo000 = Oooo(this.Oooo000, view, z);
        return this;
    }

    @InterfaceC1485da
    public VA Oooo00o(@InterfaceC1485da Class<?> cls, boolean z) {
        this.Oooo00O = Oooo0oo(this.Oooo00O, cls, z);
        return this;
    }

    @InterfaceC1485da
    public VA Oooo0OO(@InterfaceC4558ooOOOoO int i, boolean z) {
        this.OooOoOO = Oooo0(this.OooOoOO, i, z);
        return this;
    }

    @InterfaceC1485da
    public VA Oooo0o(@InterfaceC1485da Class<?> cls, boolean z) {
        this.OooOoo = Oooo0oo(this.OooOoo, cls, z);
        return this;
    }

    @InterfaceC1485da
    public VA Oooo0o0(@InterfaceC1485da View view, boolean z) {
        this.OooOoo0 = Oooo(this.OooOoo0, view, z);
        return this;
    }

    @InterfaceC1485da
    public VA Oooo0oO(@InterfaceC1485da String str, boolean z) {
        this.OooOooO = Oooo0O0(this.OooOooO, str, z);
        return this;
    }

    public final ArrayList<Class<?>> Oooo0oo(ArrayList<Class<?>> arrayList, Class<?> cls, boolean z) {
        if (cls != null) {
            return z ? C1114OooO0o0.OooO00o(arrayList, cls) : C1114OooO0o0.OooO0O0(arrayList, cls);
        }
        return arrayList;
    }

    @InterfaceC0711Ka
    public OooO0o OoooO() {
        return this.OoooOo0;
    }

    public long OoooO0() {
        return this.OooOo0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooO00(@InterfaceC0711Ka ViewGroup viewGroup) {
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0oOoooOoo = OoooOoo();
        int size = c2569o00ooo0oOoooOoo.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        C2569o00ooo0o c2569o00ooo0o = new C2569o00ooo0o(c2569o00ooo0oOoooOoo);
        c2569o00ooo0oOoooOoo.clear();
        for (int i = size - 1; i >= 0; i--) {
            C1113OooO0Oo c1113OooO0Oo = (C1113OooO0Oo) c2569o00ooo0o.OooOOO0(i);
            if (c1113OooO0Oo.OooO00o != null && windowId.equals(c1113OooO0Oo.OooO0Oo)) {
                ((Animator) c2569o00ooo0o.OooO(i)).end();
            }
        }
    }

    @InterfaceC0711Ka
    public Rect OoooO0O() {
        OooO0o oooO0o = this.OoooOo0;
        if (oooO0o == null) {
            return null;
        }
        return oooO0o.OooO00o(this);
    }

    @InterfaceC0711Ka
    public TimeInterpolator OoooOO0() {
        return this.OooOo0O;
    }

    @InterfaceC1485da
    public String OoooOOO() {
        return this.OooOOoo;
    }

    @InterfaceC1485da
    public AbstractC0743Ld OoooOOo() {
        return this.OoooOoo;
    }

    @InterfaceC0711Ka
    public AbstractC5271uB OoooOo0() {
        return this.OoooOOo;
    }

    @InterfaceC1485da
    public final VA OoooOoO() {
        C5455xB c5455xB = this.Oooo0O0;
        return c5455xB != null ? c5455xB.OoooOoO() : this;
    }

    public long Ooooo00() {
        return this.OooOo00;
    }

    @InterfaceC1485da
    public List<Integer> Ooooo0o() {
        return this.OooOo0o;
    }

    @InterfaceC0711Ka
    public List<String> OooooO0() {
        return this.OooOoO0;
    }

    @InterfaceC0711Ka
    public List<Class<?>> OooooOO() {
        return this.OooOoO;
    }

    @InterfaceC1485da
    public List<View> OooooOo() {
        return this.OooOo;
    }

    @InterfaceC0711Ka
    public String[] Oooooo() {
        return null;
    }

    public final long Oooooo0() {
        return this.Ooooo00;
    }

    @InterfaceC0711Ka
    public DB OoooooO(@InterfaceC1485da View view, boolean z) {
        C5455xB c5455xB = this.Oooo0O0;
        if (c5455xB != null) {
            return c5455xB.OoooooO(view, z);
        }
        return (z ? this.Oooo00o : this.Oooo0).OooO00o.get(view);
    }

    public boolean Ooooooo() {
        return !this.Oooo.isEmpty();
    }

    public void o0000(@InterfaceC0711Ka AbstractC5271uB abstractC5271uB) {
        this.OoooOOo = abstractC5271uB;
    }

    public final void o00000(Animator animator, C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0o) {
        if (animator != null) {
            animator.addListener(new OooO00o(c2569o00ooo0o));
            OooOOo0(animator);
        }
    }

    @InterfaceC1485da
    public VA o000000(@InterfaceC1485da Class<?> cls) {
        ArrayList<Class<?>> arrayList = this.OooOoO;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    @InterfaceC1485da
    public VA o000000O(@InterfaceC1485da String str) {
        ArrayList<String> arrayList = this.OooOoO0;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o000000o(@InterfaceC0711Ka View view) {
        if (this.OoooO0O) {
            if (!this.OoooO) {
                int size = this.Oooo.size();
                Animator[] animatorArr = (Animator[]) this.Oooo.toArray(this.OoooO00);
                this.OoooO00 = OooooOo;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.OoooO00 = animatorArr;
                o0ooOOo(OooOO0O.OooO0o0, false);
            }
            this.OoooO0O = false;
        }
    }

    public void o00000O(boolean z) {
        this.Oooo0oo = z;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o00000O0() {
        o0000oo();
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0oOoooOoo = OoooOoo();
        for (Animator animator : this.OoooOOO) {
            if (c2569o00ooo0oOoooOoo.containsKey(animator)) {
                o0000oo();
                o00000(animator, c2569o00ooo0oOoooOoo);
            }
        }
        this.OoooOOO.clear();
        OooOooo();
    }

    @InterfaceC1300am(34)
    public void o00000OO(long j, long j2) {
        long jOooooo0 = Oooooo0();
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > jOooooo0 && j <= jOooooo0)) {
            this.OoooO = false;
            o0ooOOo(OooOO0O.OooO00o, z);
        }
        int size = this.Oooo.size();
        Animator[] animatorArr = (Animator[]) this.Oooo.toArray(this.OoooO00);
        this.OoooO00 = OooooOo;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            C1115OooO0oO.OooO0O0(animator, Math.min(Math.max(0L, j), C1115OooO0oO.OooO00o(animator)));
            i++;
            z = z;
        }
        boolean z2 = z;
        this.OoooO00 = animatorArr;
        if ((j <= jOooooo0 || j2 > jOooooo0) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > jOooooo0) {
            this.OoooO = true;
        }
        o0ooOOo(OooOO0O.OooO0O0, z2);
    }

    @InterfaceC1485da
    public VA o00000Oo(long j) {
        this.OooOo0 = j;
        return this;
    }

    public void o00000o0(@InterfaceC0711Ka OooO0o oooO0o) {
        this.OoooOo0 = oooO0o;
    }

    public void o00000oO(@InterfaceC0711Ka int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.Oooo0OO = oo000o;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!o00O0O(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (OooOOOo(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.Oooo0OO = (int[]) iArr.clone();
    }

    public void o00000oo(@InterfaceC0711Ka AbstractC0743Ld abstractC0743Ld) {
        if (abstractC0743Ld == null) {
            abstractC0743Ld = o00oO0o;
        }
        this.OoooOoo = abstractC0743Ld;
    }

    @InterfaceC1485da
    public VA o0000O00(long j) {
        this.OooOo00 = j;
        return this;
    }

    @InterfaceC1485da
    public VA o0000Ooo(@InterfaceC0711Ka TimeInterpolator timeInterpolator) {
        this.OooOo0O = timeInterpolator;
        return this;
    }

    public String o0000oO(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.OooOo0 != -1) {
            sb.append("dur(");
            sb.append(this.OooOo0);
            sb.append(") ");
        }
        if (this.OooOo00 != -1) {
            sb.append("dly(");
            sb.append(this.OooOo00);
            sb.append(") ");
        }
        if (this.OooOo0O != null) {
            sb.append("interp(");
            sb.append(this.OooOo0O);
            sb.append(") ");
        }
        if (this.OooOo0o.size() > 0 || this.OooOo.size() > 0) {
            sb.append("tgts(");
            if (this.OooOo0o.size() > 0) {
                for (int i = 0; i < this.OooOo0o.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.OooOo0o.get(i));
                }
            }
            if (this.OooOo.size() > 0) {
                for (int i2 = 0; i2 < this.OooOo.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.OooOo.get(i2));
                }
            }
            sb.append(C5333v7.OooO0Oo);
        }
        return sb.toString();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o0000oo() {
        if (this.OoooO0 == 0) {
            o0ooOOo(OooOO0O.OooO00o, false);
            this.OoooO = false;
        }
        this.OoooO0++;
    }

    @InterfaceC1485da
    public VA o000OOo(@InterfaceC1485da View view) {
        this.OooOo.remove(view);
        return this;
    }

    public DB o000oOoO(View view, boolean z) {
        C5455xB c5455xB = this.Oooo0O0;
        if (c5455xB != null) {
            return c5455xB.o000oOoO(view, z);
        }
        ArrayList<DB> arrayList = z ? this.Oooo0o0 : this.Oooo0o;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            DB db = arrayList.get(i);
            if (db == null) {
                return null;
            }
            if (db.OooO0O0 == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (z ? this.Oooo0o : this.Oooo0o0).get(i);
        }
        return null;
    }

    public boolean o00Oo0(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.OooOoOO;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.OooOoo0;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.OooOoo;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.OooOoo.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.OooOooO != null && C1864jG.oo0o0Oo(view) != null && this.OooOooO.contains(C1864jG.oo0o0Oo(view))) {
            return false;
        }
        if ((this.OooOo0o.size() == 0 && this.OooOo.size() == 0 && (((arrayList = this.OooOoO) == null || arrayList.isEmpty()) && ((arrayList2 = this.OooOoO0) == null || arrayList2.isEmpty()))) || this.OooOo0o.contains(Integer.valueOf(id)) || this.OooOo.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.OooOoO0;
        if (arrayList6 != null && arrayList6.contains(C1864jG.oo0o0Oo(view))) {
            return true;
        }
        if (this.OooOoO != null) {
            for (int i2 = 0; i2 < this.OooOoO.size(); i2++) {
                if (this.OooOoO.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o00o0O(C2569o00ooo0o<View, DB> c2569o00ooo0o, C2569o00ooo0o<View, DB> c2569o00ooo0o2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && o00Oo0(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && o00Oo0(view)) {
                DB db = c2569o00ooo0o.get(viewValueAt);
                DB db2 = c2569o00ooo0o2.get(view);
                if (db != null && db2 != null) {
                    this.Oooo0o0.add(db);
                    this.Oooo0o.add(db2);
                    c2569o00ooo0o.remove(viewValueAt);
                    c2569o00ooo0o2.remove(view);
                }
            }
        }
    }

    public final void o00oO0O(EB eb, EB eb2) {
        C2569o00ooo0o<View, DB> c2569o00ooo0o = new C2569o00ooo0o<>(eb.OooO00o);
        C2569o00ooo0o<View, DB> c2569o00ooo0o2 = new C2569o00ooo0o<>(eb2.OooO00o);
        int i = 0;
        while (true) {
            int[] iArr = this.Oooo0OO;
            if (i >= iArr.length) {
                OooOOO(c2569o00ooo0o, c2569o00ooo0o2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                o00ooo(c2569o00ooo0o, c2569o00ooo0o2);
            } else if (i2 == 2) {
                o00oO0o(c2569o00ooo0o, c2569o00ooo0o2, eb.OooO0Oo, eb2.OooO0Oo);
            } else if (i2 == 3) {
                o00o0O(c2569o00ooo0o, c2569o00ooo0o2, eb.OooO0O0, eb2.OooO0O0);
            } else if (i2 == 4) {
                oo000o(c2569o00ooo0o, c2569o00ooo0o2, eb.OooO0OO, eb2.OooO0OO);
            }
            i++;
        }
    }

    public final void o00oO0o(C2569o00ooo0o<View, DB> c2569o00ooo0o, C2569o00ooo0o<View, DB> c2569o00ooo0o2, C2569o00ooo0o<String, View> c2569o00ooo0o3, C2569o00ooo0o<String, View> c2569o00ooo0o4) {
        View view;
        int size = c2569o00ooo0o3.size();
        for (int i = 0; i < size; i++) {
            View viewOooOOO0 = c2569o00ooo0o3.OooOOO0(i);
            if (viewOooOOO0 != null && o00Oo0(viewOooOOO0) && (view = c2569o00ooo0o4.get(c2569o00ooo0o3.OooO(i))) != null && o00Oo0(view)) {
                DB db = c2569o00ooo0o.get(viewOooOOO0);
                DB db2 = c2569o00ooo0o2.get(view);
                if (db != null && db2 != null) {
                    this.Oooo0o0.add(db);
                    this.Oooo0o.add(db2);
                    c2569o00ooo0o.remove(viewOooOOO0);
                    c2569o00ooo0o2.remove(view);
                }
            }
        }
    }

    public final void o00ooo(C2569o00ooo0o<View, DB> c2569o00ooo0o, C2569o00ooo0o<View, DB> c2569o00ooo0o2) {
        DB dbRemove;
        for (int size = c2569o00ooo0o.size() - 1; size >= 0; size--) {
            View viewOooO = c2569o00ooo0o.OooO(size);
            if (viewOooO != null && o00Oo0(viewOooO) && (dbRemove = c2569o00ooo0o2.remove(viewOooO)) != null && o00Oo0(dbRemove.OooO0O0)) {
                this.Oooo0o0.add(c2569o00ooo0o.OooOO0O(size));
                this.Oooo0o.add(dbRemove);
            }
        }
    }

    @InterfaceC1485da
    public VA o0O0O00(@InterfaceC4558ooOOOoO int i) {
        if (i != 0) {
            this.OooOo0o.remove(Integer.valueOf(i));
        }
        return this;
    }

    @InterfaceC1300am(34)
    public void o0OO00O() {
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0oOoooOoo = OoooOoo();
        this.Ooooo00 = 0L;
        for (int i = 0; i < this.OoooOOO.size(); i++) {
            Animator animator = this.OoooOOO.get(i);
            C1113OooO0Oo c1113OooO0Oo = c2569o00ooo0oOoooOoo.get(animator);
            if (animator != null && c1113OooO0Oo != null) {
                if (OoooO0() >= 0) {
                    c1113OooO0Oo.OooO0o.setDuration(OoooO0());
                }
                if (Ooooo00() >= 0) {
                    c1113OooO0Oo.OooO0o.setStartDelay(Ooooo00() + c1113OooO0Oo.OooO0o.getStartDelay());
                }
                if (OoooOO0() != null) {
                    c1113OooO0Oo.OooO0o.setInterpolator(OoooOO0());
                }
                this.Oooo.add(animator);
                this.Ooooo00 = Math.max(this.Ooooo00, C1115OooO0oO.OooO00o(animator));
            }
        }
        this.OoooOOO.clear();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o0OOO0o(@InterfaceC0711Ka View view) {
        if (this.OoooO) {
            return;
        }
        int size = this.Oooo.size();
        Animator[] animatorArr = (Animator[]) this.Oooo.toArray(this.OoooO00);
        this.OoooO00 = OooooOo;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.OoooO00 = animatorArr;
        o0ooOOo(OooOO0O.OooO0Oo, false);
        this.OoooO0O = true;
    }

    public void o0Oo0oo(@InterfaceC1485da ViewGroup viewGroup) {
        C1113OooO0Oo c1113OooO0Oo;
        this.Oooo0o0 = new ArrayList<>();
        this.Oooo0o = new ArrayList<>();
        o00oO0O(this.Oooo00o, this.Oooo0);
        C2569o00ooo0o<Animator, C1113OooO0Oo> c2569o00ooo0oOoooOoo = OoooOoo();
        int size = c2569o00ooo0oOoooOoo.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorOooO = c2569o00ooo0oOoooOoo.OooO(i);
            if (animatorOooO != null && (c1113OooO0Oo = c2569o00ooo0oOoooOoo.get(animatorOooO)) != null && c1113OooO0Oo.OooO00o != null && windowId.equals(c1113OooO0Oo.OooO0Oo)) {
                DB db = c1113OooO0Oo.OooO0OO;
                View view = c1113OooO0Oo.OooO00o;
                DB dbOoooooO = OoooooO(view, true);
                DB dbO000oOoO = o000oOoO(view, true);
                if (dbOoooooO == null && dbO000oOoO == null) {
                    dbO000oOoO = this.Oooo0.OooO00o.get(view);
                }
                if ((dbOoooooO != null || dbO000oOoO != null) && c1113OooO0Oo.OooO0o0.ooOO(db, dbO000oOoO)) {
                    VA va = c1113OooO0Oo.OooO0o0;
                    if (va.OoooOoO().Ooooo0o != null) {
                        animatorOooO.cancel();
                        va.Oooo.remove(animatorOooO);
                        c2569o00ooo0oOoooOoo.remove(animatorOooO);
                        if (va.Oooo.size() == 0) {
                            va.o0ooOOo(OooOO0O.OooO0OO, false);
                            if (!va.OoooO) {
                                va.OoooO = true;
                                va.o0ooOOo(OooOO0O.OooO0O0, false);
                            }
                        }
                    } else if (animatorOooO.isRunning() || animatorOooO.isStarted()) {
                        animatorOooO.cancel();
                    } else {
                        c2569o00ooo0oOoooOoo.remove(animatorOooO);
                    }
                }
            }
        }
        OooOoo(viewGroup, this.Oooo00o, this.Oooo0, this.Oooo0o0, this.Oooo0o);
        if (this.Ooooo0o == null) {
            o00000O0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            o0OO00O();
            this.Ooooo0o.OooOo();
            this.Ooooo0o.OooOoO();
        }
    }

    public boolean o0OoOo0() {
        return false;
    }

    public final void o0ooOO0(VA va, OooOO0O oooOO0O, boolean z) {
        VA va2 = this.OoooOO0;
        if (va2 != null) {
            va2.o0ooOO0(va, oooOO0O, z);
        }
        ArrayList<OooOO0> arrayList = this.o000oOoO;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.o000oOoO.size();
        OooOO0[] oooOO0Arr = this.Oooo0oO;
        if (oooOO0Arr == null) {
            oooOO0Arr = new OooOO0[size];
        }
        this.Oooo0oO = null;
        OooOO0[] oooOO0Arr2 = (OooOO0[]) this.o000oOoO.toArray(oooOO0Arr);
        for (int i = 0; i < size; i++) {
            oooOO0O.OooO00o(oooOO0Arr2[i], va, z);
            oooOO0Arr2[i] = null;
        }
        this.Oooo0oO = oooOO0Arr2;
    }

    public void o0ooOOo(OooOO0O oooOO0O, boolean z) {
        o0ooOO0(this, oooOO0O, z);
    }

    public final void oo000o(C2569o00ooo0o<View, DB> c2569o00ooo0o, C2569o00ooo0o<View, DB> c2569o00ooo0o2, C4579ooOOoO00<View> c4579ooOOoO00, C4579ooOOoO00<View> c4579ooOOoO01) {
        View viewOooOO0;
        int iOooOooO = c4579ooOOoO00.OooOooO();
        for (int i = 0; i < iOooOooO; i++) {
            View viewOooOooo = c4579ooOOoO00.OooOooo(i);
            if (viewOooOooo != null && o00Oo0(viewOooOooo) && (viewOooOO0 = c4579ooOOoO01.OooOO0(c4579ooOOoO00.OooOOoo(i))) != null && o00Oo0(viewOooOO0)) {
                DB db = c2569o00ooo0o.get(viewOooOooo);
                DB db2 = c2569o00ooo0o2.get(viewOooOO0);
                if (db != null && db2 != null) {
                    this.Oooo0o0.add(db);
                    this.Oooo0o.add(db2);
                    c2569o00ooo0o.remove(viewOooOooo);
                    c2569o00ooo0o2.remove(viewOooOO0);
                }
            }
        }
    }

    @InterfaceC1485da
    public VA oo0o0Oo(@InterfaceC1485da OooOO0 oooOO0) {
        VA va;
        ArrayList<OooOO0> arrayList = this.o000oOoO;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(oooOO0) && (va = this.OoooOO0) != null) {
            va.oo0o0Oo(oooOO0);
        }
        if (this.o000oOoO.size() == 0) {
            this.o000oOoO = null;
        }
        return this;
    }

    public boolean ooOO(@InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db == null || db2 == null) {
            return false;
        }
        String[] strArrOooooo = Oooooo();
        if (strArrOooooo == null) {
            Iterator<String> it = db.OooO00o.keySet().iterator();
            while (it.hasNext()) {
                if (o00Ooo(db, db2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrOooooo) {
            if (!o00Ooo(db, db2, str)) {
            }
        }
        return false;
        return true;
    }

    @InterfaceC1485da
    public String toString() {
        return o0000oO("");
    }

    public VA(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO0OO);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jOooOO0O = C1666gC.OooOO0O(typedArrayObtainStyledAttributes, xmlResourceParser, InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0O0, 1, -1);
        if (jOooOO0O >= 0) {
            o00000Oo(jOooOO0O);
        }
        long jOooOO0O2 = C1666gC.OooOO0O(typedArrayObtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (jOooOO0O2 > 0) {
            o0000O00(jOooOO0O2);
        }
        int iOooOO0o = C1666gC.OooOO0o(typedArrayObtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (iOooOO0o > 0) {
            o0000Ooo(AnimationUtils.loadInterpolator(context, iOooOO0o));
        }
        String strOooOOO0 = C1666gC.OooOOO0(typedArrayObtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (strOooOOO0 != null) {
            o00000oO(o0ooOoO(strOooOOO0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
