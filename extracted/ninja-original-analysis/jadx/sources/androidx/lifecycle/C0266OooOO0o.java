package androidx.lifecycle;

import android.annotation.SuppressLint;
import com.ninja.engine.C1363bo;
import com.ninja.engine.C2549o00oo0Oo;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C3927oOoo0o0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC2874o0o0000O;
import com.ninja.engine.InterfaceC3495oOO0O0o;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O0O000O;
import com.ninja.engine.PH;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.OooOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0266OooOO0o extends AbstractC0265OooO0oo {

    @InterfaceC1993ka
    public static final OooO00o OooOO0 = new OooO00o(null);

    @InterfaceC1993ka
    public ArrayList<AbstractC0265OooO0oo.OooO0O0> OooO;
    public final boolean OooO0O0;

    @InterfaceC1993ka
    public C3927oOoo0o0<InterfaceC2874o0o0000O, OooO0O0> OooO0OO;

    @InterfaceC1993ka
    public AbstractC0265OooO0oo.OooO0O0 OooO0Oo;
    public int OooO0o;

    @InterfaceC1993ka
    public final WeakReference<O0O000O> OooO0o0;
    public boolean OooO0oO;
    public boolean OooO0oo;

    /* JADX INFO: renamed from: androidx.lifecycle.OooOO0o$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @PH
        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C0266OooOO0o OooO00o(@InterfaceC1993ka O0O000O o0o000o) {
            C4897ooooo0.OooOOOo(o0o000o, "owner");
            return new C0266OooOO0o(o0o000o, false, null);
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final AbstractC0265OooO0oo.OooO0O0 OooO0O0(@InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC0687Ja AbstractC0265OooO0oo.OooO0O0 oooO0O1) {
            C4897ooooo0.OooOOOo(oooO0O0, "state1");
            return (oooO0O1 == null || oooO0O1.compareTo(oooO0O0) >= 0) ? oooO0O0 : oooO0O1;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOO0o$OooO0O0 */
    public static final class OooO0O0 {

        @InterfaceC1993ka
        public AbstractC0265OooO0oo.OooO0O0 OooO00o;

        @InterfaceC1993ka
        public OooOO0O OooO0O0;

        public OooO0O0(@InterfaceC0687Ja InterfaceC2874o0o0000O interfaceC2874o0o0000O, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            C4897ooooo0.OooOOOo(oooO0O0, "initialState");
            C4897ooooo0.OooOOO0(interfaceC2874o0o0000O);
            this.OooO0O0 = OooOOO0.OooO0o(interfaceC2874o0o0000O);
            this.OooO00o = oooO0O0;
        }

        public final void OooO00o(@InterfaceC0687Ja O0O000O o0o000o, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o oooO00o) {
            C4897ooooo0.OooOOOo(oooO00o, C5090ra.o00000O);
            AbstractC0265OooO0oo.OooO0O0 oooO0O0OooO0o = oooO00o.OooO0o();
            this.OooO00o = C0266OooOO0o.OooOO0.OooO0O0(this.OooO00o, oooO0O0OooO0o);
            OooOO0O oooOO0O = this.OooO0O0;
            C4897ooooo0.OooOOO0(o0o000o);
            oooOO0O.OooO0Oo(o0o000o, oooO00o);
            this.OooO00o = oooO0O0OooO0o;
        }

        @InterfaceC1993ka
        public final OooOO0O OooO0O0() {
            return this.OooO0O0;
        }

        @InterfaceC1993ka
        public final AbstractC0265OooO0oo.OooO0O0 OooO0OO() {
            return this.OooO00o;
        }

        public final void OooO0Oo(@InterfaceC1993ka OooOO0O oooOO0O) {
            C4897ooooo0.OooOOOo(oooOO0O, "<set-?>");
            this.OooO0O0 = oooOO0O;
        }

        public final void OooO0o0(@InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            C4897ooooo0.OooOOOo(oooO0O0, "<set-?>");
            this.OooO00o = oooO0O0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0266OooOO0o(@InterfaceC1993ka O0O000O o0o000o) {
        this(o0o000o, true);
        C4897ooooo0.OooOOOo(o0o000o, "provider");
    }

    @PH
    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C0266OooOO0o OooO0oo(@InterfaceC1993ka O0O000O o0o000o) {
        return OooOO0.OooO00o(o0o000o);
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final AbstractC0265OooO0oo.OooO0O0 OooOOOO(@InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC0687Ja AbstractC0265OooO0oo.OooO0O0 oooO0O1) {
        return OooOO0.OooO0O0(oooO0O0, oooO0O1);
    }

    @SuppressLint({"RestrictedApi"})
    public final void OooO(String str) {
        if (!this.OooO0O0 || C2549o00oo0Oo.OooO0oo().OooO0OO()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    @Override // androidx.lifecycle.AbstractC0265OooO0oo
    public void OooO00o(@InterfaceC1993ka InterfaceC2874o0o0000O interfaceC2874o0o0000O) {
        O0O000O o0o000o;
        C4897ooooo0.OooOOOo(interfaceC2874o0o0000O, "observer");
        OooO("addObserver");
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = this.OooO0Oo;
        AbstractC0265OooO0oo.OooO0O0 oooO0O1 = AbstractC0265OooO0oo.OooO0O0.DESTROYED;
        if (oooO0O0 != oooO0O1) {
            oooO0O1 = AbstractC0265OooO0oo.OooO0O0.INITIALIZED;
        }
        OooO0O0 oooO0O2 = new OooO0O0(interfaceC2874o0o0000O, oooO0O1);
        if (this.OooO0OO.OooO0oO(interfaceC2874o0o0000O, oooO0O2) == null && (o0o000o = this.OooO0o0.get()) != null) {
            boolean z = this.OooO0o != 0 || this.OooO0oO;
            AbstractC0265OooO0oo.OooO0O0 oooO0O0OooO0oO = OooO0oO(interfaceC2874o0o0000O);
            this.OooO0o++;
            while (oooO0O2.OooO0OO().compareTo(oooO0O0OooO0oO) < 0 && this.OooO0OO.contains(interfaceC2874o0o0000O)) {
                OooOOo(oooO0O2.OooO0OO());
                AbstractC0265OooO0oo.OooO00o oooO00oOooO0OO = AbstractC0265OooO0oo.OooO00o.Companion.OooO0OO(oooO0O2.OooO0OO());
                if (oooO00oOooO0OO == null) {
                    throw new IllegalStateException("no event up from " + oooO0O2.OooO0OO());
                }
                oooO0O2.OooO00o(o0o000o, oooO00oOooO0OO);
                OooOOo0();
                oooO0O0OooO0oO = OooO0oO(interfaceC2874o0o0000O);
            }
            if (!z) {
                OooOo00();
            }
            this.OooO0o--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0265OooO0oo
    @InterfaceC1993ka
    public AbstractC0265OooO0oo.OooO0O0 OooO0O0() {
        return this.OooO0Oo;
    }

    @Override // androidx.lifecycle.AbstractC0265OooO0oo
    public void OooO0Oo(@InterfaceC1993ka InterfaceC2874o0o0000O interfaceC2874o0o0000O) {
        C4897ooooo0.OooOOOo(interfaceC2874o0o0000O, "observer");
        OooO("removeObserver");
        this.OooO0OO.OooO0oo(interfaceC2874o0o0000O);
    }

    public final void OooO0o(O0O000O o0o000o) {
        Iterator<Map.Entry<InterfaceC2874o0o0000O, OooO0O0>> itOooO00o = this.OooO0OO.OooO00o();
        C4897ooooo0.OooOOOO(itOooO00o, "observerMap.descendingIterator()");
        while (itOooO00o.hasNext() && !this.OooO0oo) {
            Map.Entry<InterfaceC2874o0o0000O, OooO0O0> next = itOooO00o.next();
            C4897ooooo0.OooOOOO(next, "next()");
            InterfaceC2874o0o0000O key = next.getKey();
            OooO0O0 value = next.getValue();
            while (value.OooO0OO().compareTo(this.OooO0Oo) > 0 && !this.OooO0oo && this.OooO0OO.contains(key)) {
                AbstractC0265OooO0oo.OooO00o OooO00o2 = AbstractC0265OooO0oo.OooO00o.Companion.OooO00o(value.OooO0OO());
                if (OooO00o2 == null) {
                    throw new IllegalStateException("no event down from " + value.OooO0OO());
                }
                OooOOo(OooO00o2.OooO0o());
                value.OooO00o(o0o000o, OooO00o2);
                OooOOo0();
            }
        }
    }

    public final AbstractC0265OooO0oo.OooO0O0 OooO0oO(InterfaceC2874o0o0000O interfaceC2874o0o0000O) {
        OooO0O0 value;
        Map.Entry<InterfaceC2874o0o0000O, OooO0O0> entryOooO = this.OooO0OO.OooO(interfaceC2874o0o0000O);
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = null;
        AbstractC0265OooO0oo.OooO0O0 oooO0O0OooO0OO = (entryOooO == null || (value = entryOooO.getValue()) == null) ? null : value.OooO0OO();
        if (!this.OooO.isEmpty()) {
            ArrayList<AbstractC0265OooO0oo.OooO0O0> arrayList = this.OooO;
            oooO0O0 = arrayList.get(arrayList.size() - 1);
        }
        OooO00o oooO00o = OooOO0;
        return oooO00o.OooO0O0(oooO00o.OooO0O0(this.OooO0Oo, oooO0O0OooO0OO), oooO0O0);
    }

    public final void OooOO0(O0O000O o0o000o) {
        C1363bo<InterfaceC2874o0o0000O, OooO0O0>.C1364OooO0Oo c1364OooO0OoOooO0Oo = this.OooO0OO.OooO0Oo();
        C4897ooooo0.OooOOOO(c1364OooO0OoOooO0Oo, "observerMap.iteratorWithAdditions()");
        while (c1364OooO0OoOooO0Oo.hasNext() && !this.OooO0oo) {
            Map.Entry next = c1364OooO0OoOooO0Oo.next();
            InterfaceC2874o0o0000O interfaceC2874o0o0000O = (InterfaceC2874o0o0000O) next.getKey();
            OooO0O0 oooO0O0 = (OooO0O0) next.getValue();
            while (oooO0O0.OooO0OO().compareTo(this.OooO0Oo) < 0 && !this.OooO0oo && this.OooO0OO.contains(interfaceC2874o0o0000O)) {
                OooOOo(oooO0O0.OooO0OO());
                AbstractC0265OooO0oo.OooO00o oooO00oOooO0OO = AbstractC0265OooO0oo.OooO00o.Companion.OooO0OO(oooO0O0.OooO0OO());
                if (oooO00oOooO0OO == null) {
                    throw new IllegalStateException("no event up from " + oooO0O0.OooO0OO());
                }
                oooO0O0.OooO00o(o0o000o, oooO00oOooO0OO);
                OooOOo0();
            }
        }
    }

    public int OooOO0O() {
        OooO("getObserverCount");
        return this.OooO0OO.size();
    }

    public void OooOO0o(@InterfaceC1993ka AbstractC0265OooO0oo.OooO00o oooO00o) {
        C4897ooooo0.OooOOOo(oooO00o, C5090ra.o00000O);
        OooO("handleLifecycleEvent");
        OooOOOo(oooO00o.OooO0o());
    }

    @InterfaceC3495oOO0O0o(message = "Override [currentState].")
    @InterfaceC5202t0
    public void OooOOO(@InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        C4897ooooo0.OooOOOo(oooO0O0, "state");
        OooO("markState");
        OooOOoo(oooO0O0);
    }

    public final boolean OooOOO0() {
        if (this.OooO0OO.size() == 0) {
            return true;
        }
        Map.Entry<InterfaceC2874o0o0000O, OooO0O0> entryOooO0O0 = this.OooO0OO.OooO0O0();
        C4897ooooo0.OooOOO0(entryOooO0O0);
        AbstractC0265OooO0oo.OooO0O0 oooO0O0OooO0OO = entryOooO0O0.getValue().OooO0OO();
        Map.Entry<InterfaceC2874o0o0000O, OooO0O0> entryOooO0o0 = this.OooO0OO.OooO0o0();
        C4897ooooo0.OooOOO0(entryOooO0o0);
        AbstractC0265OooO0oo.OooO0O0 oooO0O0OooO0OO2 = entryOooO0o0.getValue().OooO0OO();
        return oooO0O0OooO0OO == oooO0O0OooO0OO2 && this.OooO0Oo == oooO0O0OooO0OO2;
    }

    public final void OooOOOo(AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        AbstractC0265OooO0oo.OooO0O0 oooO0O1 = this.OooO0Oo;
        if (oooO0O1 == oooO0O0) {
            return;
        }
        if (oooO0O1 == AbstractC0265OooO0oo.OooO0O0.INITIALIZED && oooO0O0 == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.OooO0Oo + " in component " + this.OooO0o0.get()).toString());
        }
        this.OooO0Oo = oooO0O0;
        if (this.OooO0oO || this.OooO0o != 0) {
            this.OooO0oo = true;
            return;
        }
        this.OooO0oO = true;
        OooOo00();
        this.OooO0oO = false;
        if (this.OooO0Oo == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            this.OooO0OO = new C3927oOoo0o0<>();
        }
    }

    public final void OooOOo(AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        this.OooO.add(oooO0O0);
    }

    public final void OooOOo0() {
        ArrayList<AbstractC0265OooO0oo.OooO0O0> arrayList = this.OooO;
        arrayList.remove(arrayList.size() - 1);
    }

    public void OooOOoo(@InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        C4897ooooo0.OooOOOo(oooO0O0, "state");
        OooO("setCurrentState");
        OooOOOo(oooO0O0);
    }

    public final void OooOo00() {
        O0O000O o0o000o = this.OooO0o0.get();
        if (o0o000o == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            boolean zOooOOO0 = OooOOO0();
            this.OooO0oo = false;
            if (zOooOOO0) {
                return;
            }
            AbstractC0265OooO0oo.OooO0O0 oooO0O0 = this.OooO0Oo;
            Map.Entry<InterfaceC2874o0o0000O, OooO0O0> entryOooO0O0 = this.OooO0OO.OooO0O0();
            C4897ooooo0.OooOOO0(entryOooO0O0);
            if (oooO0O0.compareTo(entryOooO0O0.getValue().OooO0OO()) < 0) {
                OooO0o(o0o000o);
            }
            Map.Entry<InterfaceC2874o0o0000O, OooO0O0> entryOooO0o0 = this.OooO0OO.OooO0o0();
            if (!this.OooO0oo && entryOooO0o0 != null && this.OooO0Oo.compareTo(entryOooO0o0.getValue().OooO0OO()) > 0) {
                OooOO0(o0o000o);
            }
        }
    }

    public C0266OooOO0o(O0O000O o0o000o, boolean z) {
        this.OooO0O0 = z;
        this.OooO0OO = new C3927oOoo0o0<>();
        this.OooO0Oo = AbstractC0265OooO0oo.OooO0O0.INITIALIZED;
        this.OooO = new ArrayList<>();
        this.OooO0o0 = new WeakReference<>(o0o000o);
    }

    public /* synthetic */ C0266OooOO0o(O0O000O o0o000o, boolean z, C3469oOO000oo c3469oOO000oo) {
        this(o0o000o, z);
    }
}
