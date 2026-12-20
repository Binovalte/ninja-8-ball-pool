package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4330oo0o0oO {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo0o0oO$OooO00o */
    public class OooO00o<T> implements OooO0O0<T> {
        public volatile T OooO00o;
        public final /* synthetic */ OooO0O0 OooO0O0;

        public OooO00o(OooO0O0 oooO0O0) {
            this.OooO0O0 = oooO0O0;
        }

        @Override // com.ninja.engine.C4330oo0o0oO.OooO0O0
        public T get() {
            if (this.OooO00o == null) {
                synchronized (this) {
                    try {
                        if (this.OooO00o == null) {
                            this.OooO00o = (T) C1760hh.OooO0o0(this.OooO0O0.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o0oO$OooO0O0 */
    public interface OooO0O0<T> {
        T get();
    }

    public static <T> OooO0O0<T> OooO00o(OooO0O0<T> oooO0O0) {
        return new OooO00o(oooO0O0);
    }
}
