package com.ninja.engine;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3378oO0o0o0 {

    @InterfaceC1993ka
    public final Map<OooO0O0<?>, Object> OooO00o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0o0$OooO00o */
    public static final class OooO00o extends AbstractC3378oO0o0o0 {

        @InterfaceC1993ka
        public static final OooO00o OooO0O0 = new OooO00o();

        @Override // com.ninja.engine.AbstractC3378oO0o0o0
        @InterfaceC0687Ja
        public <T> T OooO00o(@InterfaceC1993ka OooO0O0<T> oooO0O0) {
            C4897ooooo0.OooOOOo(oooO0O0, C1167Xf.OooOO0);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0o0$OooO0O0 */
    public interface OooO0O0<T> {
    }

    @InterfaceC0687Ja
    public abstract <T> T OooO00o(@InterfaceC1993ka OooO0O0<T> oooO0O0);

    @InterfaceC1993ka
    public final Map<OooO0O0<?>, Object> OooO0O0() {
        return this.OooO00o;
    }
}
