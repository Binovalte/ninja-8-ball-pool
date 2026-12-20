package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0447Ag {

    /* JADX INFO: renamed from: com.ninja.engine.Ag$OooO00o */
    public interface OooO00o<T> {
        boolean OooO00o(@InterfaceC1993ka T t);

        @InterfaceC0687Ja
        T OooO0O0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ag$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pools.kt\nandroidx/core/util/Pools$SimplePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    public static class OooO0O0<T> implements OooO00o<T> {

        @InterfaceC1993ka
        public final Object[] OooO00o;
        public int OooO0O0;

        public OooO0O0(@InterfaceC4663ooOoOooO(from = 1) int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0".toString());
            }
            this.OooO00o = new Object[i];
        }

        @Override // com.ninja.engine.C0447Ag.OooO00o
        public boolean OooO00o(@InterfaceC1993ka T t) {
            C4897ooooo0.OooOOOo(t, VA.o00Oo0);
            if (!(!OooO0OO(t))) {
                throw new IllegalStateException("Already in the pool!".toString());
            }
            int i = this.OooO0O0;
            Object[] objArr = this.OooO00o;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.OooO0O0 = i + 1;
            return true;
        }

        @Override // com.ninja.engine.C0447Ag.OooO00o
        @InterfaceC0687Ja
        public T OooO0O0() {
            int i = this.OooO0O0;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            T t = (T) this.OooO00o[i2];
            C4897ooooo0.OooOOO(t, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.OooO00o[i2] = null;
            this.OooO0O0--;
            return t;
        }

        public final boolean OooO0OO(T t) {
            int i = this.OooO0O0;
            for (int i2 = 0; i2 < i; i2++) {
                if (this.OooO00o[i2] == t) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ag$OooO0OO */
    public static class OooO0OO<T> extends OooO0O0<T> {

        @InterfaceC1993ka
        public final Object OooO0OO;

        public OooO0OO(int i) {
            super(i);
            this.OooO0OO = new Object();
        }

        @Override // com.ninja.engine.C0447Ag.OooO0O0, com.ninja.engine.C0447Ag.OooO00o
        public boolean OooO00o(@InterfaceC1993ka T t) {
            boolean zOooO00o;
            C4897ooooo0.OooOOOo(t, VA.o00Oo0);
            synchronized (this.OooO0OO) {
                zOooO00o = super.OooO00o(t);
            }
            return zOooO00o;
        }

        @Override // com.ninja.engine.C0447Ag.OooO0O0, com.ninja.engine.C0447Ag.OooO00o
        @InterfaceC0687Ja
        public T OooO0O0() {
            T t;
            synchronized (this.OooO0OO) {
                t = (T) super.OooO0O0();
            }
            return t;
        }
    }
}
