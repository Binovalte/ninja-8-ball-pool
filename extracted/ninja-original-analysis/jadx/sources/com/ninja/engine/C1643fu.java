package com.ninja.engine;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1643fu implements InterfaceC3416oO0oOo0O, InterfaceC3416oO0oOo0O.OooO00o {
    public static final String OooOoO = "SourceGenerator";
    public final C3153oO<?> OooOOoo;
    public volatile G6.OooO00o<?> OooOo;
    public volatile int OooOo0;
    public final InterfaceC3416oO0oOo0O.OooO00o OooOo00;
    public volatile C3411oO0oOOoO OooOo0O;
    public volatile Object OooOo0o;
    public volatile C3412oO0oOOoo OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.fu$OooO00o */
    public class OooO00o implements InterfaceC3414oO0oOo0.OooO00o<Object> {
        public final /* synthetic */ G6.OooO00o OooOOoo;

        public OooO00o(G6.OooO00o oooO00o) {
            this.OooOOoo = oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
        public void OooO0OO(@InterfaceC1485da Exception exc) {
            if (C1643fu.this.OooO0oO(this.OooOOoo)) {
                C1643fu.this.OooO(this.OooOOoo, exc);
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
        public void OooO0o0(@InterfaceC0711Ka Object obj) {
            if (C1643fu.this.OooO0oO(this.OooOOoo)) {
                C1643fu.this.OooO0oo(this.OooOOoo, obj);
            }
        }
    }

    public C1643fu(C3153oO<?> c3153oO, InterfaceC3416oO0oOo0O.OooO00o oooO00o) {
        this.OooOOoo = c3153oO;
        this.OooOo00 = oooO00o;
    }

    public void OooO(G6.OooO00o<?> oooO00o, @InterfaceC1485da Exception exc) {
        InterfaceC3416oO0oOo0O.OooO00o oooO00o2 = this.OooOo00;
        C3412oO0oOOoo c3412oO0oOOoo = this.OooOoO0;
        InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0 = oooO00o.OooO0OO;
        oooO00o2.OooO0OO(c3412oO0oOOoo, exc, interfaceC3414oO0oOo0, interfaceC3414oO0oOo0.OooO0Oo());
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O
    public boolean OooO00o() {
        if (this.OooOo0o != null) {
            Object obj = this.OooOo0o;
            this.OooOo0o = null;
            try {
                if (!OooO0O0(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable(OooOoO, 3);
            }
        }
        if (this.OooOo0O != null && this.OooOo0O.OooO00o()) {
            return true;
        }
        this.OooOo0O = null;
        this.OooOo = null;
        boolean z = false;
        while (!z && OooO0o()) {
            List<G6.OooO00o<?>> listOooO0oO = this.OooOOoo.OooO0oO();
            int i = this.OooOo0;
            this.OooOo0 = i + 1;
            this.OooOo = listOooO0oO.get(i);
            if (this.OooOo != null && (this.OooOOoo.OooO0o0().OooO0OO(this.OooOo.OooO0OO.OooO0Oo()) || this.OooOOoo.OooOo0(this.OooOo.OooO0OO.OooO00o()))) {
                OooOO0(this.OooOo);
                z = true;
            }
        }
        return z;
    }

    public final boolean OooO0O0(Object obj) throws Throwable {
        long jOooO0O0 = C4699ooo00O0.OooO0O0();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.OooO00o<T> oooO00oOooOOOO = this.OooOOoo.OooOOOO(obj);
            Object objOooO0OO = oooO00oOooOOOO.OooO0OO();
            InterfaceC3767oOo0000<X> interfaceC3767oOo0000OooOOo0 = this.OooOOoo.OooOOo0(objOooO0OO);
            C3415oO0oOo00 c3415oO0oOo00 = new C3415oO0oOo00(interfaceC3767oOo0000OooOOo0, objOooO0OO, this.OooOOoo.OooOO0O());
            C3412oO0oOOoo c3412oO0oOOoo = new C3412oO0oOOoo(this.OooOo.OooO00o, this.OooOOoo.OooOOOo());
            InterfaceC3538oOO0oo0 interfaceC3538oOO0oo0OooO0Oo = this.OooOOoo.OooO0Oo();
            interfaceC3538oOO0oo0OooO0Oo.OooO0O0(c3412oO0oOOoo, c3415oO0oOo00);
            if (Log.isLoggable(OooOoO, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Finished encoding source to cache, key: ");
                sb.append(c3412oO0oOOoo);
                sb.append(", data: ");
                sb.append(obj);
                sb.append(", encoder: ");
                sb.append(interfaceC3767oOo0000OooOOo0);
                sb.append(", duration: ");
                sb.append(C4699ooo00O0.OooO00o(jOooO0O0));
            }
            if (interfaceC3538oOO0oo0OooO0Oo.OooO0OO(c3412oO0oOOoo) != null) {
                this.OooOoO0 = c3412oO0oOOoo;
                this.OooOo0O = new C3411oO0oOOoO(Collections.singletonList(this.OooOo.OooO00o), this.OooOOoo, this);
                this.OooOo.OooO0OO.OooO0O0();
                return true;
            }
            if (Log.isLoggable(OooOoO, 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Attempt to write: ");
                sb2.append(this.OooOoO0);
                sb2.append(", data: ");
                sb2.append(obj);
                sb2.append(" to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.OooOo00.OooO0o0(this.OooOo.OooO00o, oooO00oOooOOOO.OooO0OO(), this.OooOo.OooO0OO, this.OooOo.OooO0OO.OooO0Oo(), this.OooOo.OooO00o);
                return false;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.OooOo.OooO0OO.OooO0O0();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O.OooO00o
    public void OooO0OO(InterfaceC4889ooooOoO interfaceC4889ooooOoO, Exception exc, InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0, EnumC3413oO0oOo enumC3413oO0oOo) {
        this.OooOo00.OooO0OO(interfaceC4889ooooOoO, exc, interfaceC3414oO0oOo0, this.OooOo.OooO0OO.OooO0Oo());
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O.OooO00o
    public void OooO0Oo() {
        throw new UnsupportedOperationException();
    }

    public final boolean OooO0o() {
        return this.OooOo0 < this.OooOOoo.OooO0oO().size();
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O.OooO00o
    public void OooO0o0(InterfaceC4889ooooOoO interfaceC4889ooooOoO, Object obj, InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0, EnumC3413oO0oOo enumC3413oO0oOo, InterfaceC4889ooooOoO interfaceC4889ooooOoO2) {
        this.OooOo00.OooO0o0(interfaceC4889ooooOoO, obj, interfaceC3414oO0oOo0, this.OooOo.OooO0OO.OooO0Oo(), interfaceC4889ooooOoO);
    }

    public boolean OooO0oO(G6.OooO00o<?> oooO00o) {
        G6.OooO00o<?> oooO00o2 = this.OooOo;
        return oooO00o2 != null && oooO00o2 == oooO00o;
    }

    public void OooO0oo(G6.OooO00o<?> oooO00o, Object obj) {
        AbstractC3541oOO0oo0o abstractC3541oOO0oo0oOooO0o0 = this.OooOOoo.OooO0o0();
        if (obj != null && abstractC3541oOO0oo0oOooO0o0.OooO0OO(oooO00o.OooO0OO.OooO0Oo())) {
            this.OooOo0o = obj;
            this.OooOo00.OooO0Oo();
        } else {
            InterfaceC3416oO0oOo0O.OooO00o oooO00o2 = this.OooOo00;
            InterfaceC4889ooooOoO interfaceC4889ooooOoO = oooO00o.OooO00o;
            InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0 = oooO00o.OooO0OO;
            oooO00o2.OooO0o0(interfaceC4889ooooOoO, obj, interfaceC3414oO0oOo0, interfaceC3414oO0oOo0.OooO0Oo(), this.OooOoO0);
        }
    }

    public final void OooOO0(G6.OooO00o<?> oooO00o) {
        this.OooOo.OooO0OO.OooO0o(this.OooOOoo.OooOO0o(), new OooO00o(oooO00o));
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O
    public void cancel() {
        G6.OooO00o<?> oooO00o = this.OooOo;
        if (oooO00o != null) {
            oooO00o.OooO0OO.cancel();
        }
    }
}
