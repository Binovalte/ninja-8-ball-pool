package com.ninja.engine;

import com.android.volley.DefaultRetryPolicy;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.ooOO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4505ooOO00o implements G6<C4334oo0o0oo0, InputStream> {
    public static final C5293uc<Integer> OooO0O0 = C5293uc.OooO0oO("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf(DefaultRetryPolicy.DEFAULT_TIMEOUT_MS));

    @InterfaceC0711Ka
    public final F6<C4334oo0o0oo0, C4334oo0o0oo0> OooO00o;

    public C4505ooOO00o() {
        this(null);
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<InputStream> OooO0O0(@InterfaceC1485da C4334oo0o0oo0 c4334oo0o0oo0, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        F6<C4334oo0o0oo0, C4334oo0o0oo0> f6 = this.OooO00o;
        if (f6 != null) {
            C4334oo0o0oo0 c4334oo0o0oo0OooO0O0 = f6.OooO0O0(c4334oo0o0oo0, 0, 0);
            if (c4334oo0o0oo0OooO0O0 == null) {
                this.OooO00o.OooO0OO(c4334oo0o0oo0, 0, 0, c4334oo0o0oo0);
            } else {
                c4334oo0o0oo0 = c4334oo0o0oo0OooO0O0;
            }
        }
        return new G6.OooO00o<>(c4334oo0o0oo0, new C4498ooOO0(c4334oo0o0oo0, ((Integer) c0466Bc.OooO0OO(OooO0O0)).intValue()));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da C4334oo0o0oo0 c4334oo0o0oo0) {
        return true;
    }

    public C4505ooOO00o(@InterfaceC0711Ka F6<C4334oo0o0oo0, C4334oo0o0oo0> f6) {
        this.OooO00o = f6;
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOO00o$OooO00o */
    public static class OooO00o implements H6<C4334oo0o0oo0, InputStream> {
        public final F6<C4334oo0o0oo0, C4334oo0o0oo0> OooO00o = new F6<>(500);

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<C4334oo0o0oo0, InputStream> OooO0o0(B7 b7) {
            return new C4505ooOO00o(this.OooO00o);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
