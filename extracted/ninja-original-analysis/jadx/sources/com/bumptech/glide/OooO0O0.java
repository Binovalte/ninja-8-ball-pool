package com.bumptech.glide;

import android.content.Context;
import android.os.Build;
import com.ninja.engine.AbstractC2528o00oOOo0;
import com.ninja.engine.AbstractC5150sB;
import com.ninja.engine.C1133Vl;
import com.ninja.engine.C1760hh;
import com.ninja.engine.C2569o00ooo0o;
import com.ninja.engine.C2736o0OOOo0O;
import com.ninja.engine.C3468oOO000oO;
import com.ninja.engine.C3784oOo00OO;
import com.ninja.engine.C4757oooO0oo0;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.H;
import com.ninja.engine.I;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1008Rl;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2573o00oooOO;
import com.ninja.engine.InterfaceC2734o0OOOo0;
import com.ninja.engine.InterfaceC3538oOO0oo0;
import com.ninja.engine.InterfaceC4323oo0o0OoO;
import com.ninja.engine.Q;
import com.ninja.engine.T5;
import com.ninja.engine.W5;
import com.ninja.engine.oO0OOO0O;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0O0 {
    public InterfaceC3538oOO0oo0.OooO00o OooO;
    public C3784oOo00OO OooO0OO;
    public InterfaceC2734o0OOOo0 OooO0Oo;
    public T5 OooO0o;
    public InterfaceC2573o00oooOO OooO0o0;
    public ExecutorServiceC4317oo0o0OOO OooO0oO;
    public ExecutorServiceC4317oo0o0OOO OooO0oo;
    public W5 OooOO0;
    public oO0OOO0O OooOO0O;

    @InterfaceC0711Ka
    public com.bumptech.glide.manager.OooO0O0.InterfaceC0045OooO0O0 OooOOO;
    public ExecutorServiceC4317oo0o0OOO OooOOOO;
    public boolean OooOOOo;

    @InterfaceC0711Ka
    public List<InterfaceC1008Rl<Object>> OooOOo0;
    public final Map<Class<?>, AbstractC5150sB<?, ?>> OooO00o = new C2569o00ooo0o();
    public final C0349OooO0Oo.OooO00o OooO0O0 = new C0349OooO0Oo.OooO00o();
    public int OooOO0o = 4;
    public com.bumptech.glide.OooO00o.InterfaceC0038OooO00o OooOOO0 = new OooO00o();

    public class OooO00o implements com.bumptech.glide.OooO00o.InterfaceC0038OooO00o {
        public OooO00o() {
        }

        @Override // com.bumptech.glide.OooO00o.InterfaceC0038OooO00o
        @InterfaceC1485da
        public C1133Vl OooO00o() {
            return new C1133Vl();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public class C0039OooO0O0 implements com.bumptech.glide.OooO00o.InterfaceC0038OooO00o {
        public final /* synthetic */ C1133Vl OooO00o;

        public C0039OooO0O0(C1133Vl c1133Vl) {
            this.OooO00o = c1133Vl;
        }

        @Override // com.bumptech.glide.OooO00o.InterfaceC0038OooO00o
        @InterfaceC1485da
        public C1133Vl OooO00o() {
            C1133Vl c1133Vl = this.OooO00o;
            return c1133Vl != null ? c1133Vl : new C1133Vl();
        }
    }

    public static final class OooO0OO implements C0349OooO0Oo.OooO0O0 {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.OooO0O0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0348OooO0Oo implements C0349OooO0Oo.OooO0O0 {
    }

    public static final class OooO0o0 implements C0349OooO0Oo.OooO0O0 {
        public final int OooO00o;

        public OooO0o0(int i) {
            this.OooO00o = i;
        }
    }

    @InterfaceC1485da
    public <T> OooO0O0 OooO(@InterfaceC1485da Class<T> cls, @InterfaceC0711Ka AbstractC5150sB<?, T> abstractC5150sB) {
        this.OooO00o.put(cls, abstractC5150sB);
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooO00o(@InterfaceC1485da InterfaceC1008Rl<Object> interfaceC1008Rl) {
        if (this.OooOOo0 == null) {
            this.OooOOo0 = new ArrayList();
        }
        this.OooOOo0.add(interfaceC1008Rl);
        return this;
    }

    @InterfaceC1485da
    public com.bumptech.glide.OooO00o OooO0O0(@InterfaceC1485da Context context, List<InterfaceC4323oo0o0OoO> list, AbstractC2528o00oOOo0 abstractC2528o00oOOo0) {
        if (this.OooO0oO == null) {
            this.OooO0oO = ExecutorServiceC4317oo0o0OOO.OooOO0o();
        }
        if (this.OooO0oo == null) {
            this.OooO0oo = ExecutorServiceC4317oo0o0OOO.OooO0oO();
        }
        if (this.OooOOOO == null) {
            this.OooOOOO = ExecutorServiceC4317oo0o0OOO.OooO0Oo();
        }
        if (this.OooOO0 == null) {
            this.OooOO0 = new W5.OooO00o(context).OooO00o();
        }
        if (this.OooOO0O == null) {
            this.OooOO0O = new C3468oOO000oO();
        }
        if (this.OooO0Oo == null) {
            int iOooO0O0 = this.OooOO0.OooO0O0();
            if (iOooO0O0 > 0) {
                this.OooO0Oo = new I(iOooO0O0);
            } else {
                this.OooO0Oo = new C2736o0OOOo0O();
            }
        }
        if (this.OooO0o0 == null) {
            this.OooO0o0 = new H(this.OooOO0.OooO00o());
        }
        if (this.OooO0o == null) {
            this.OooO0o = new Q(this.OooOO0.OooO0Oo());
        }
        if (this.OooO == null) {
            this.OooO = new C4757oooO0oo0(context);
        }
        if (this.OooO0OO == null) {
            this.OooO0OO = new C3784oOo00OO(this.OooO0o, this.OooO, this.OooO0oo, this.OooO0oO, ExecutorServiceC4317oo0o0OOO.OooOOOO(), this.OooOOOO, this.OooOOOo);
        }
        List<InterfaceC1008Rl<Object>> list2 = this.OooOOo0;
        this.OooOOo0 = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        return new com.bumptech.glide.OooO00o(context, this.OooO0OO, this.OooO0o, this.OooO0Oo, this.OooO0o0, new com.bumptech.glide.manager.OooO0O0(this.OooOOO), this.OooOO0O, this.OooOO0o, this.OooOOO0, this.OooO00o, this.OooOOo0, list, abstractC2528o00oOOo0, this.OooO0O0.OooO0OO());
    }

    @InterfaceC1485da
    public OooO0O0 OooO0OO(@InterfaceC0711Ka ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO) {
        this.OooOOOO = executorServiceC4317oo0o0OOO;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooO0Oo(@InterfaceC0711Ka InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this.OooO0o0 = interfaceC2573o00oooOO;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooO0o(@InterfaceC0711Ka oO0OOO0O oo0ooo0o) {
        this.OooOO0O = oo0ooo0o;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooO0o0(@InterfaceC0711Ka InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this.OooO0Oo = interfaceC2734o0OOOo0;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooO0oO(@InterfaceC1485da com.bumptech.glide.OooO00o.InterfaceC0038OooO00o interfaceC0038OooO00o) {
        this.OooOOO0 = (com.bumptech.glide.OooO00o.InterfaceC0038OooO00o) C1760hh.OooO0o0(interfaceC0038OooO00o);
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooO0oo(@InterfaceC0711Ka C1133Vl c1133Vl) {
        return OooO0oO(new C0039OooO0O0(c1133Vl));
    }

    @Deprecated
    public OooO0O0 OooOO0(boolean z) {
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooOO0O(@InterfaceC0711Ka InterfaceC3538oOO0oo0.OooO00o oooO00o) {
        this.OooO = oooO00o;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooOO0o(@InterfaceC0711Ka ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO) {
        this.OooO0oo = executorServiceC4317oo0o0OOO;
        return this;
    }

    public OooO0O0 OooOOO(boolean z) {
        this.OooO0O0.OooO0Oo(new OooO0OO(), z && Build.VERSION.SDK_INT >= 29);
        return this;
    }

    public OooO0O0 OooOOO0(C3784oOo00OO c3784oOo00OO) {
        this.OooO0OO = c3784oOo00OO;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooOOOO(boolean z) {
        this.OooOOOo = z;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooOOOo(int i) {
        if (i < 2 || i > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.OooOO0o = i;
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooOOo(@InterfaceC0711Ka T5 t5) {
        this.OooO0o = t5;
        return this;
    }

    public OooO0O0 OooOOo0(boolean z) {
        this.OooO0O0.OooO0Oo(new C0348OooO0Oo(), z);
        return this;
    }

    @InterfaceC1485da
    public OooO0O0 OooOOoo(@InterfaceC1485da W5.OooO00o oooO00o) {
        return OooOo00(oooO00o.OooO00o());
    }

    public void OooOo0(@InterfaceC0711Ka com.bumptech.glide.manager.OooO0O0.InterfaceC0045OooO0O0 interfaceC0045OooO0O0) {
        this.OooOOO = interfaceC0045OooO0O0;
    }

    @InterfaceC1485da
    public OooO0O0 OooOo00(@InterfaceC0711Ka W5 w5) {
        this.OooOO0 = w5;
        return this;
    }

    @Deprecated
    public OooO0O0 OooOo0O(@InterfaceC0711Ka ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO) {
        return OooOo0o(executorServiceC4317oo0o0OOO);
    }

    @InterfaceC1485da
    public OooO0O0 OooOo0o(@InterfaceC0711Ka ExecutorServiceC4317oo0o0OOO executorServiceC4317oo0o0OOO) {
        this.OooO0oO = executorServiceC4317oo0o0OOO;
        return this;
    }
}
