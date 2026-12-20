package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.ninja.engine.AbstractC1471dH;
import com.ninja.engine.AbstractC5150sB;
import com.ninja.engine.C1133Vl;
import com.ninja.engine.C3784oOo00OO;
import com.ninja.engine.C4288oo0Ooo0O;
import com.ninja.engine.C4330oo0o0oO;
import com.ninja.engine.C4597ooOOooO0;
import com.ninja.engine.C5302ul;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1008Rl;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2573o00oooOO;
import com.ninja.engine.InterfaceC4385oo0ooo;
import com.ninja.engine.PH;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OooO0OO extends ContextWrapper {

    @PH
    public static final AbstractC5150sB<?, ?> OooOO0O = new C4288oo0Ooo0O();
    public final int OooO;
    public final InterfaceC2573o00oooOO OooO00o;
    public final C4330oo0o0oO.OooO0O0<C5302ul> OooO0O0;
    public final C4597ooOOooO0 OooO0OO;
    public final OooO00o.InterfaceC0038OooO00o OooO0Oo;
    public final Map<Class<?>, AbstractC5150sB<?, ?>> OooO0o;
    public final List<InterfaceC1008Rl<Object>> OooO0o0;
    public final C3784oOo00OO OooO0oO;
    public final C0349OooO0Oo OooO0oo;

    @InterfaceC4385oo0ooo("this")
    @InterfaceC0711Ka
    public C1133Vl OooOO0;

    public OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC2573o00oooOO interfaceC2573o00oooOO, @InterfaceC1485da C4330oo0o0oO.OooO0O0<C5302ul> oooO0O0, @InterfaceC1485da C4597ooOOooO0 c4597ooOOooO0, @InterfaceC1485da OooO00o.InterfaceC0038OooO00o interfaceC0038OooO00o, @InterfaceC1485da Map<Class<?>, AbstractC5150sB<?, ?>> map, @InterfaceC1485da List<InterfaceC1008Rl<Object>> list, @InterfaceC1485da C3784oOo00OO c3784oOo00OO, @InterfaceC1485da C0349OooO0Oo c0349OooO0Oo, int i) {
        super(context.getApplicationContext());
        this.OooO00o = interfaceC2573o00oooOO;
        this.OooO0OO = c4597ooOOooO0;
        this.OooO0Oo = interfaceC0038OooO00o;
        this.OooO0o0 = list;
        this.OooO0o = map;
        this.OooO0oO = c3784oOo00OO;
        this.OooO0oo = c0349OooO0Oo;
        this.OooO = i;
        this.OooO0O0 = C4330oo0o0oO.OooO00o(oooO0O0);
    }

    @InterfaceC1485da
    public C5302ul OooO() {
        return this.OooO0O0.get();
    }

    @InterfaceC1485da
    public <X> AbstractC1471dH<ImageView, X> OooO00o(@InterfaceC1485da ImageView imageView, @InterfaceC1485da Class<X> cls) {
        return this.OooO0OO.OooO00o(imageView, cls);
    }

    @InterfaceC1485da
    public InterfaceC2573o00oooOO OooO0O0() {
        return this.OooO00o;
    }

    public List<InterfaceC1008Rl<Object>> OooO0OO() {
        return this.OooO0o0;
    }

    public synchronized C1133Vl OooO0Oo() {
        try {
            if (this.OooOO0 == null) {
                this.OooOO0 = this.OooO0Oo.OooO00o().o00oO0O();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.OooOO0;
    }

    @InterfaceC1485da
    public C3784oOo00OO OooO0o() {
        return this.OooO0oO;
    }

    @InterfaceC1485da
    public <T> AbstractC5150sB<?, T> OooO0o0(@InterfaceC1485da Class<T> cls) {
        AbstractC5150sB<?, T> abstractC5150sB = (AbstractC5150sB) this.OooO0o.get(cls);
        if (abstractC5150sB == null) {
            for (Map.Entry<Class<?>, AbstractC5150sB<?, ?>> entry : this.OooO0o.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC5150sB = (AbstractC5150sB) entry.getValue();
                }
            }
        }
        return abstractC5150sB == null ? (AbstractC5150sB<?, T>) OooOO0O : abstractC5150sB;
    }

    public C0349OooO0Oo OooO0oO() {
        return this.OooO0oo;
    }

    public int OooO0oo() {
        return this.OooO;
    }
}
