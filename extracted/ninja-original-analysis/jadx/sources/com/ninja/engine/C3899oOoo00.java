package com.ninja.engine;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOoo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3899oOoo00 {
    public static final String OooO00o = "FactoryPools";
    public static final int OooO0O0 = 20;
    public static final InterfaceC3902OooO0oO<Object> OooO0OO = new OooO00o();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO0O0 */
    public class OooO0O0<T> implements InterfaceC3900OooO0Oo<List<T>> {
        @Override // com.ninja.engine.C3899oOoo00.InterfaceC3900OooO0Oo
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public List<T> OooO00o() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO0OO */
    public class OooO0OO<T> implements InterfaceC3902OooO0oO<List<T>> {
        @Override // com.ninja.engine.C3899oOoo00.InterfaceC3902OooO0oO
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(@InterfaceC1485da List<T> list) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC3900OooO0Oo<T> {
        T OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO0o */
    public interface OooO0o {
        @InterfaceC1485da
        AbstractC2079lv OooO0o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO0o0, reason: case insensitive filesystem */
    public static final class C3901OooO0o0<T> implements C0447Ag.OooO00o<T> {
        public final InterfaceC3900OooO0Oo<T> OooO00o;
        public final InterfaceC3902OooO0oO<T> OooO0O0;
        public final C0447Ag.OooO00o<T> OooO0OO;

        public C3901OooO0o0(@InterfaceC1485da C0447Ag.OooO00o<T> oooO00o, @InterfaceC1485da InterfaceC3900OooO0Oo<T> interfaceC3900OooO0Oo, @InterfaceC1485da InterfaceC3902OooO0oO<T> interfaceC3902OooO0oO) {
            this.OooO0OO = oooO00o;
            this.OooO00o = interfaceC3900OooO0Oo;
            this.OooO0O0 = interfaceC3902OooO0oO;
        }

        @Override // com.ninja.engine.C0447Ag.OooO00o
        public boolean OooO00o(@InterfaceC1485da T t) {
            if (t instanceof OooO0o) {
                ((OooO0o) t).OooO0o().OooO0O0(true);
            }
            this.OooO0O0.OooO00o(t);
            return this.OooO0OO.OooO00o(t);
        }

        @Override // com.ninja.engine.C0447Ag.OooO00o
        public T OooO0O0() {
            T tOooO0O0 = this.OooO0OO.OooO0O0();
            if (tOooO0O0 == null) {
                tOooO0O0 = this.OooO00o.OooO00o();
                if (Log.isLoggable(C3899oOoo00.OooO00o, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Created new ");
                    sb.append(tOooO0O0.getClass());
                }
            }
            if (tOooO0O0 instanceof OooO0o) {
                ((OooO0o) tOooO0O0).OooO0o().OooO0O0(false);
            }
            return tOooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC3902OooO0oO<T> {
        void OooO00o(@InterfaceC1485da T t);
    }

    @InterfaceC1485da
    public static <T extends OooO0o> C0447Ag.OooO00o<T> OooO00o(@InterfaceC1485da C0447Ag.OooO00o<T> oooO00o, @InterfaceC1485da InterfaceC3900OooO0Oo<T> interfaceC3900OooO0Oo) {
        return OooO0O0(oooO00o, interfaceC3900OooO0Oo, OooO0OO());
    }

    @InterfaceC1485da
    public static <T> C0447Ag.OooO00o<T> OooO0O0(@InterfaceC1485da C0447Ag.OooO00o<T> oooO00o, @InterfaceC1485da InterfaceC3900OooO0Oo<T> interfaceC3900OooO0Oo, @InterfaceC1485da InterfaceC3902OooO0oO<T> interfaceC3902OooO0oO) {
        return new C3901OooO0o0(oooO00o, interfaceC3900OooO0Oo, interfaceC3902OooO0oO);
    }

    @InterfaceC1485da
    public static <T> InterfaceC3902OooO0oO<T> OooO0OO() {
        return (InterfaceC3902OooO0oO<T>) OooO0OO;
    }

    @InterfaceC1485da
    public static <T extends OooO0o> C0447Ag.OooO00o<T> OooO0Oo(int i, @InterfaceC1485da InterfaceC3900OooO0Oo<T> interfaceC3900OooO0Oo) {
        return OooO00o(new C0447Ag.OooO0O0(i), interfaceC3900OooO0Oo);
    }

    @InterfaceC1485da
    public static <T extends OooO0o> C0447Ag.OooO00o<T> OooO0o(int i, @InterfaceC1485da InterfaceC3900OooO0Oo<T> interfaceC3900OooO0Oo, @InterfaceC1485da InterfaceC3902OooO0oO<T> interfaceC3902OooO0oO) {
        return OooO0O0(new C0447Ag.OooO0OO(i), interfaceC3900OooO0Oo, interfaceC3902OooO0oO);
    }

    @InterfaceC1485da
    public static <T extends OooO0o> C0447Ag.OooO00o<T> OooO0o0(int i, @InterfaceC1485da InterfaceC3900OooO0Oo<T> interfaceC3900OooO0Oo) {
        return OooO00o(new C0447Ag.OooO0OO(i), interfaceC3900OooO0Oo);
    }

    @InterfaceC1485da
    public static <T> C0447Ag.OooO00o<List<T>> OooO0oO() {
        return OooO0oo(20);
    }

    @InterfaceC1485da
    public static <T> C0447Ag.OooO00o<List<T>> OooO0oo(int i) {
        return OooO0O0(new C0447Ag.OooO0OO(i), new OooO0O0(), new OooO0OO());
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00$OooO00o */
    public class OooO00o implements InterfaceC3902OooO0oO<Object> {
        @Override // com.ninja.engine.C3899oOoo00.InterfaceC3902OooO0oO
        public void OooO00o(@InterfaceC1485da Object obj) {
        }
    }
}
