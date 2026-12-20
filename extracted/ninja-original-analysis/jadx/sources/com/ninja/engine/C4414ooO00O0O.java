package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.ooO00O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4414ooO00O0O extends AbstractC4450ooO0OOoO implements oOO0O00O {

    @InterfaceC1993ka
    public final C4414ooO00O0O OooOo;

    @InterfaceC1993ka
    public final Handler OooOo0;

    @InterfaceC0687Ja
    public final String OooOo0O;
    public final boolean OooOo0o;

    @InterfaceC0687Ja
    private volatile C4414ooO00O0O _immediate;

    /* JADX INFO: renamed from: com.ninja.engine.ooO00O0O$OooO00o */
    public static final class OooO00o implements Runnable {
        public final /* synthetic */ InterfaceC2898o0o00o00 OooOOoo;
        public final /* synthetic */ C4414ooO00O0O OooOo00;

        public OooO00o(InterfaceC2898o0o00o00 interfaceC2898o0o00o00, C4414ooO00O0O c4414ooO00O0O) {
            this.OooOOoo = interfaceC2898o0o00o00;
            this.OooOo00 = c4414ooO00O0O;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.Oooooo0(this.OooOo00, C1736hE.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooO00O0O$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ Runnable OooOo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(Runnable runnable) {
            super(1);
            this.OooOo0 = runnable;
        }

        public final void OooO0OO(@InterfaceC0687Ja Throwable th) {
            C4414ooO00O0O.this.OooOo0.removeCallbacks(this.OooOo0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    public C4414ooO00O0O(@InterfaceC1993ka Handler handler, @InterfaceC0687Ja String str) {
        this(handler, str, false);
    }

    public static final void o0000ooO(C4414ooO00O0O c4414ooO00O0O, Runnable runnable) {
        c4414ooO00O0O.OooOo0.removeCallbacks(runnable);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof C4414ooO00O0O) && ((C4414ooO00O0O) obj).OooOo0 == this.OooOo0;
    }

    public int hashCode() {
        return System.identityHashCode(this.OooOo0);
    }

    @Override // com.ninja.engine.oOO0O00O
    public void o0000(long j, @InterfaceC1993ka InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
        OooO00o oooO00o = new OooO00o(interfaceC2898o0o00o00, this);
        if (this.OooOo0.postDelayed(oooO00o, C0555Ek.OooOoo(j, 4611686018427387903L))) {
            interfaceC2898o0o00o00.OooOOO(new OooO0O0(oooO00o));
        } else {
            o0000oOo(interfaceC2898o0o00o00.OooO(), oooO00o);
        }
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public void o0000OOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Runnable runnable) {
        if (this.OooOo0.post(runnable)) {
            return;
        }
        o0000oOo(interfaceC3333oO0OoO, runnable);
    }

    @Override // com.ninja.engine.AbstractC3343oO0Ooo
    public boolean o0000Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return (this.OooOo0o && C4897ooooo0.OooO0oO(Looper.myLooper(), this.OooOo0.getLooper())) ? false : true;
    }

    public final void o0000oOo(InterfaceC3333oO0OoO interfaceC3333oO0OoO, Runnable runnable) {
        C4775oooOO0oo.OooO0o(interfaceC3333oO0OoO, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C3564oOOO00Oo.OooO0OO().o0000OOo(interfaceC3333oO0OoO, runnable);
    }

    @Override // com.ninja.engine.AbstractC2157n0
    @InterfaceC1993ka
    /* JADX INFO: renamed from: o0000oo0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C4414ooO00O0O o0000o0O() {
        return this.OooOo;
    }

    @Override // com.ninja.engine.AbstractC4450ooO0OOoO, com.ninja.engine.oOO0O00O
    @InterfaceC1993ka
    public oOOO0OO0 oo0o0Oo(long j, @InterfaceC1993ka final Runnable runnable, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        if (this.OooOo0.postDelayed(runnable, C0555Ek.OooOoo(j, 4611686018427387903L))) {
            return new oOOO0OO0() { // from class: com.ninja.engine.ooO00O00
                @Override // com.ninja.engine.oOOO0OO0
                public final void OooO0Oo() {
                    C4414ooO00O0O.o0000ooO(this.OooOOoo, runnable);
                }
            };
        }
        o0000oOo(interfaceC3333oO0OoO, runnable);
        return C1346ba.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC2157n0, com.ninja.engine.AbstractC3343oO0Ooo
    @InterfaceC1993ka
    public String toString() {
        String strO0000o0o = o0000o0o();
        if (strO0000o0o != null) {
            return strO0000o0o;
        }
        String string = this.OooOo0O;
        if (string == null) {
            string = this.OooOo0.toString();
        }
        if (!this.OooOo0o) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ C4414ooO00O0O(Handler handler, String str, int i, C3469oOO000oo c3469oOO000oo) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public C4414ooO00O0O(Handler handler, String str, boolean z) {
        super(null);
        this.OooOo0 = handler;
        this.OooOo0O = str;
        this.OooOo0o = z;
        this._immediate = z ? this : null;
        C4414ooO00O0O c4414ooO00O0O = this._immediate;
        if (c4414ooO00O0O == null) {
            c4414ooO00O0O = new C4414ooO00O0O(handler, str, true);
            this._immediate = c4414ooO00O0O;
        }
        this.OooOo = c4414ooO00O0O;
    }
}
