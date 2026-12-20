package com.bumptech.glide;

import com.ninja.engine.InterfaceC0711Ka;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bumptech.glide.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0349OooO0Oo {
    public final Map<Class<?>, OooO0O0> OooO00o;

    /* JADX INFO: renamed from: com.bumptech.glide.OooO0Oo$OooO00o */
    public static final class OooO00o {
        public final Map<Class<?>, OooO0O0> OooO00o = new HashMap();

        public OooO00o OooO0O0(OooO0O0 oooO0O0) {
            this.OooO00o.put(oooO0O0.getClass(), oooO0O0);
            return this;
        }

        public C0349OooO0Oo OooO0OO() {
            return new C0349OooO0Oo(this);
        }

        public OooO00o OooO0Oo(OooO0O0 oooO0O0, boolean z) {
            if (z) {
                OooO0O0(oooO0O0);
            } else {
                this.OooO00o.remove(oooO0O0.getClass());
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.OooO0Oo$OooO0O0 */
    public interface OooO0O0 {
    }

    public C0349OooO0Oo(OooO00o oooO00o) {
        this.OooO00o = Collections.unmodifiableMap(new HashMap(oooO00o.OooO00o));
    }

    @InterfaceC0711Ka
    public <T extends OooO0O0> T OooO00o(Class<T> cls) {
        return (T) this.OooO00o.get(cls);
    }

    public boolean OooO0O0(Class<? extends OooO0O0> cls) {
        return this.OooO00o.containsKey(cls);
    }
}
