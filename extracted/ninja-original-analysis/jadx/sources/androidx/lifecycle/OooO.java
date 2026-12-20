package androidx.lifecycle;

import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.C3552oOO0oooo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4709oooO;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O0O000O;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLifecycleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleController.kt\nandroidx/lifecycle/LifecycleController\n*L\n1#1,70:1\n57#1,3:71\n57#1,3:74\n*S KotlinDebug\n*F\n+ 1 LifecycleController.kt\nandroidx/lifecycle/LifecycleController\n*L\n49#1:71,3\n36#1:74,3\n*E\n"})
@InterfaceC5202t0
public final class OooO {

    @InterfaceC1993ka
    public final AbstractC0265OooO0oo OooO00o;

    @InterfaceC1993ka
    public final AbstractC0265OooO0oo.OooO0O0 OooO0O0;

    @InterfaceC1993ka
    public final C3552oOO0oooo OooO0OO;

    @InterfaceC1993ka
    public final OooOO0O OooO0Oo;

    public OooO(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka C3552oOO0oooo c3552oOO0oooo, @InterfaceC1993ka final InterfaceC4709oooO interfaceC4709oooO) {
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
        C4897ooooo0.OooOOOo(oooO0O0, "minState");
        C4897ooooo0.OooOOOo(c3552oOO0oooo, "dispatchQueue");
        C4897ooooo0.OooOOOo(interfaceC4709oooO, "parentJob");
        this.OooO00o = abstractC0265OooO0oo;
        this.OooO0O0 = oooO0O0;
        this.OooO0OO = c3552oOO0oooo;
        OooOO0O oooOO0O = new OooOO0O() { // from class: com.ninja.engine.O0O
            @Override // androidx.lifecycle.OooOO0O
            public final void OooO0Oo(O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o) {
                androidx.lifecycle.OooO.OooO0Oo(this.OooOOoo, interfaceC4709oooO, o0o000o, oooO00o);
            }
        };
        this.OooO0Oo = oooOO0O;
        if (abstractC0265OooO0oo.OooO0O0() != AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            abstractC0265OooO0oo.OooO00o(oooOO0O);
        } else {
            InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
            OooO0O0();
        }
    }

    public static final void OooO0Oo(OooO oooO, InterfaceC4709oooO interfaceC4709oooO, O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o) {
        C4897ooooo0.OooOOOo(oooO, "this$0");
        C4897ooooo0.OooOOOo(interfaceC4709oooO, "$parentJob");
        C4897ooooo0.OooOOOo(o0o000o, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(oooO00o, "<anonymous parameter 1>");
        if (o0o000o.OooO00o().OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
            oooO.OooO0O0();
            return;
        }
        int iCompareTo = o0o000o.OooO00o().OooO0O0().compareTo(oooO.OooO0O0);
        C3552oOO0oooo c3552oOO0oooo = oooO.OooO0OO;
        if (iCompareTo < 0) {
            c3552oOO0oooo.OooO0oo();
        } else {
            c3552oOO0oooo.OooO();
        }
    }

    @InterfaceC5202t0
    public final void OooO0O0() {
        this.OooO00o.OooO0Oo(this.OooO0Oo);
        this.OooO0OO.OooO0oO();
    }

    public final void OooO0OO(InterfaceC4709oooO interfaceC4709oooO) {
        InterfaceC4709oooO.OooO00o.OooO0O0(interfaceC4709oooO, null, 1, null);
        OooO0O0();
    }
}
