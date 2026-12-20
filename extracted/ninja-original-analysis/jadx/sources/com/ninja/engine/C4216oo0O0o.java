package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C4216oo0O0o extends AbstractC4223oo0O0o0O {

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o$OooO00o */
    public class OooO00o extends VA.OooO0o {
        public final /* synthetic */ Rect OooO00o;

        public OooO00o(Rect rect) {
            this.OooO00o = rect;
        }

        @Override // com.ninja.engine.VA.OooO0o
        public Rect OooO00o(@InterfaceC1485da VA va) {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o$OooO0OO */
    public class OooO0OO extends C5006qB {
        public final /* synthetic */ Object OooO00o;
        public final /* synthetic */ ArrayList OooO0O0;
        public final /* synthetic */ Object OooO0OO;
        public final /* synthetic */ ArrayList OooO0Oo;
        public final /* synthetic */ ArrayList OooO0o;
        public final /* synthetic */ Object OooO0o0;

        public OooO0OO(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.OooO00o = obj;
            this.OooO0O0 = arrayList;
            this.OooO0OO = obj2;
            this.OooO0Oo = arrayList2;
            this.OooO0o0 = obj3;
            this.OooO0o = arrayList3;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
            Object obj = this.OooO00o;
            if (obj != null) {
                C4216oo0O0o.this.OooOOO(obj, this.OooO0O0, null);
            }
            Object obj2 = this.OooO0OO;
            if (obj2 != null) {
                C4216oo0O0o.this.OooOOO(obj2, this.OooO0Oo, null);
            }
            Object obj3 = this.OooO0o0;
            if (obj3 != null) {
                C4216oo0O0o.this.OooOOO(obj3, this.OooO0o, null);
            }
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            va.oo0o0Oo(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o$OooO0o0, reason: case insensitive filesystem */
    public class C4218OooO0o0 extends VA.OooO0o {
        public final /* synthetic */ Rect OooO00o;

        public C4218OooO0o0(Rect rect) {
            this.OooO00o = rect;
        }

        @Override // com.ninja.engine.VA.OooO0o
        public Rect OooO00o(@InterfaceC1485da VA va) {
            Rect rect = this.OooO00o;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.OooO00o;
        }
    }

    public static boolean OooOoo0(VA va) {
        return (AbstractC4223oo0O0o0O.OooO(va.Ooooo0o()) && AbstractC4223oo0O0o0O.OooO(va.OooooO0()) && AbstractC4223oo0O0o0O.OooO(va.OooooOO())) ? false : true;
    }

    public static /* synthetic */ void OooOooo(Runnable runnable, VA va, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            va.OooOOoo();
            runnable2.run();
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooO00o(@InterfaceC1485da Object obj, @InterfaceC1485da View view) {
        if (obj != null) {
            ((VA) obj).OooO0oO(view);
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooO0O0(@InterfaceC1485da Object obj, @InterfaceC1485da ArrayList<View> arrayList) {
        VA va = (VA) obj;
        if (va == null) {
            return;
        }
        int i = 0;
        if (va instanceof C5455xB) {
            C5455xB c5455xB = (C5455xB) va;
            int iO0000Oo = c5455xB.o0000Oo();
            while (i < iO0000Oo) {
                OooO0O0(c5455xB.o0000Oo0(i), arrayList);
                i++;
            }
            return;
        }
        if (OooOoo0(va) || !AbstractC4223oo0O0o0O.OooO(va.OooooOo())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            va.OooO0oO(arrayList.get(i));
            i++;
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooO0OO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka Object obj) {
        C5070rB.OooO0O0(viewGroup, (VA) obj);
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    @InterfaceC0711Ka
    public Object OooO0o(@InterfaceC0711Ka Object obj) {
        if (obj != null) {
            return ((VA) obj).clone();
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public boolean OooO0o0(@InterfaceC1485da Object obj) {
        return obj instanceof VA;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    @InterfaceC0711Ka
    public Object OooOO0(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka Object obj2, @InterfaceC0711Ka Object obj3) {
        VA vaO0000ooO = (VA) obj;
        VA va = (VA) obj2;
        VA va2 = (VA) obj3;
        if (vaO0000ooO != null && va != null) {
            vaO0000ooO = new C5455xB().o0000OO(vaO0000ooO).o0000OO(va).o0000ooO(1);
        } else if (vaO0000ooO == null) {
            vaO0000ooO = va != null ? va : null;
        }
        if (va2 == null) {
            return vaO0000ooO;
        }
        C5455xB c5455xB = new C5455xB();
        if (vaO0000ooO != null) {
            c5455xB.o0000OO(vaO0000ooO);
        }
        c5455xB.o0000OO(va2);
        return c5455xB;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    @InterfaceC1485da
    public Object OooOO0O(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka Object obj2, @InterfaceC0711Ka Object obj3) {
        C5455xB c5455xB = new C5455xB();
        if (obj != null) {
            c5455xB.o0000OO((VA) obj);
        }
        if (obj2 != null) {
            c5455xB.o0000OO((VA) obj2);
        }
        if (obj3 != null) {
            c5455xB.o0000OO((VA) obj3);
        }
        return c5455xB;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOO(@InterfaceC1485da Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        VA va = (VA) obj;
        int i = 0;
        if (va instanceof C5455xB) {
            C5455xB c5455xB = (C5455xB) va;
            int iO0000Oo = c5455xB.o0000Oo();
            while (i < iO0000Oo) {
                OooOOO(c5455xB.o0000Oo0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (OooOoo0(va)) {
            return;
        }
        List<View> listOooooOo = va.OooooOo();
        if (listOooooOo.size() == arrayList.size() && listOooooOo.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                va.OooO0oO(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                va.o000OOo(arrayList.get(size2));
            }
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOO0(@InterfaceC1485da Object obj, @InterfaceC1485da View view) {
        if (obj != null) {
            ((VA) obj).o000OOo(view);
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOOO(@InterfaceC1485da Object obj, @InterfaceC1485da View view, @InterfaceC1485da ArrayList<View> arrayList) {
        ((VA) obj).OooO0o0(new OooO0O0(view, arrayList));
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOOo(@InterfaceC1485da Object obj, @InterfaceC0711Ka Object obj2, @InterfaceC0711Ka ArrayList<View> arrayList, @InterfaceC0711Ka Object obj3, @InterfaceC0711Ka ArrayList<View> arrayList2, @InterfaceC0711Ka Object obj4, @InterfaceC0711Ka ArrayList<View> arrayList3) {
        ((VA) obj).OooO0o0(new OooO0OO(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOo(@InterfaceC1485da Object obj, @InterfaceC0711Ka View view) {
        if (view != null) {
            Rect rect = new Rect();
            OooO0oo(view, rect);
            ((VA) obj).o00000o0(new OooO00o(rect));
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOo0(@InterfaceC1485da Object obj, @InterfaceC1485da Rect rect) {
        if (obj != null) {
            ((VA) obj).o00000o0(new C4218OooO0o0(rect));
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOoo(@InterfaceC1485da Fragment fragment, @InterfaceC1485da Object obj, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0, @InterfaceC1485da Runnable runnable) {
        Oooo00O(fragment, obj, c2905o0o00oo0, null, runnable);
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOo0(@InterfaceC1485da Object obj, @InterfaceC1485da View view, @InterfaceC1485da ArrayList<View> arrayList) {
        C5455xB c5455xB = (C5455xB) obj;
        List<View> listOooooOo = c5455xB.OooooOo();
        listOooooOo.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC4223oo0O0o0O.OooO0Oo(listOooooOo, arrayList.get(i));
        }
        listOooooOo.add(view);
        arrayList.add(view);
        OooO0O0(c5455xB, arrayList);
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOo0O(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka ArrayList<View> arrayList, @InterfaceC0711Ka ArrayList<View> arrayList2) {
        C5455xB c5455xB = (C5455xB) obj;
        if (c5455xB != null) {
            c5455xB.OooooOo().clear();
            c5455xB.OooooOo().addAll(arrayList2);
            OooOOO(c5455xB, arrayList, arrayList2);
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    @InterfaceC0711Ka
    public Object OooOo0o(@InterfaceC0711Ka Object obj) {
        if (obj == null) {
            return null;
        }
        C5455xB c5455xB = new C5455xB();
        c5455xB.o0000OO((VA) obj);
        return c5455xB;
    }

    public void OooOoO(@InterfaceC1485da Object obj, @InterfaceC1485da Runnable runnable) {
        ((InterfaceC5397wB) obj).OooOOO0(runnable);
    }

    public void OooOoO0(@InterfaceC1485da Object obj) {
        ((InterfaceC5397wB) obj).OooOO0o();
    }

    @InterfaceC0711Ka
    public Object OooOoOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da Object obj) {
        return C5070rB.OooO0Oo(viewGroup, (VA) obj);
    }

    public boolean OooOoo() {
        return true;
    }

    public boolean OooOooO(@InterfaceC1485da Object obj) {
        boolean zO0OoOo0 = ((VA) obj).o0OoOo0();
        if (!zO0OoOo0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Predictive back not available for AndroidX Transition ");
            sb.append(obj);
            sb.append(". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zO0OoOo0;
    }

    public void Oooo000(@InterfaceC1485da Object obj, float f) {
        InterfaceC5397wB interfaceC5397wB = (InterfaceC5397wB) obj;
        if (interfaceC5397wB.OooO0oo()) {
            long jOooOOoo = (long) (f * interfaceC5397wB.OooOOoo());
            if (jOooOOoo == 0) {
                jOooOOoo = 1;
            }
            if (jOooOOoo == interfaceC5397wB.OooOOoo()) {
                jOooOOoo = interfaceC5397wB.OooOOoo() - 1;
            }
            interfaceC5397wB.OooOO0(jOooOOoo);
        }
    }

    public void Oooo00O(@InterfaceC1485da Fragment fragment, @InterfaceC1485da Object obj, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0, @InterfaceC0711Ka final Runnable runnable, @InterfaceC1485da final Runnable runnable2) {
        final VA va = (VA) obj;
        c2905o0o00oo0.OooO0Oo(new C2905o0o00oo0.OooO00o() { // from class: com.ninja.engine.oo0O0o0o
            @Override // com.ninja.engine.C2905o0o00oo0.OooO00o
            public final void onCancel() {
                C4216oo0O0o.OooOooo(runnable, va, runnable2);
            }
        });
        va.OooO0o0(new C4217OooO0Oo(runnable2));
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o$OooO0O0 */
    public class OooO0O0 implements VA.OooOO0 {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ ArrayList OooO0O0;

        public OooO0O0(View view, ArrayList arrayList) {
            this.OooO00o = view;
            this.OooO0O0 = arrayList;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
            va.oo0o0Oo(this);
            va.OooO0o0(this);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            va.oo0o0Oo(this);
            this.OooO00o.setVisibility(8);
            int size = this.OooO0O0.size();
            for (int i = 0; i < size; i++) {
                ((View) this.OooO0O0.get(i)).setVisibility(0);
            }
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o$OooO0Oo, reason: case insensitive filesystem */
    public class C4217OooO0Oo implements VA.OooOO0 {
        public final /* synthetic */ Runnable OooO00o;

        public C4217OooO0Oo(Runnable runnable) {
            this.OooO00o = runnable;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            this.OooO00o.run();
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
        }
    }
}
