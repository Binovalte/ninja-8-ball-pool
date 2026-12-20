package com.ninja.engine;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class F6<A, B> {
    public static final int OooO0O0 = 250;
    public final J<OooO0O0<A>, B> OooO00o;

    public class OooO00o extends J<OooO0O0<A>, B> {
        public OooO00o(long j) {
            super(j);
        }

        @Override // com.ninja.engine.J
        /* JADX INFO: renamed from: OooOOo, reason: merged with bridge method [inline-methods] */
        public void OooOOO(@InterfaceC1485da OooO0O0<A> oooO0O0, @InterfaceC0711Ka B b) {
            oooO0O0.OooO0OO();
        }
    }

    @PH
    public static final class OooO0O0<A> {
        public static final Queue<OooO0O0<?>> OooO0Oo = C1465dF.OooO0oO(0);
        public int OooO00o;
        public int OooO0O0;
        public A OooO0OO;

        public static <A> OooO0O0<A> OooO00o(A a, int i, int i2) {
            OooO0O0<A> oooO0O0;
            Queue<OooO0O0<?>> queue = OooO0Oo;
            synchronized (queue) {
                oooO0O0 = (OooO0O0) queue.poll();
            }
            if (oooO0O0 == null) {
                oooO0O0 = new OooO0O0<>();
            }
            oooO0O0.OooO0O0(a, i, i2);
            return oooO0O0;
        }

        public final void OooO0O0(A a, int i, int i2) {
            this.OooO0OO = a;
            this.OooO0O0 = i;
            this.OooO00o = i2;
        }

        public void OooO0OO() {
            Queue<OooO0O0<?>> queue = OooO0Oo;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof OooO0O0)) {
                return false;
            }
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            return this.OooO0O0 == oooO0O0.OooO0O0 && this.OooO00o == oooO0O0.OooO00o && this.OooO0OO.equals(oooO0O0.OooO0OO);
        }

        public int hashCode() {
            return (((this.OooO00o * 31) + this.OooO0O0) * 31) + this.OooO0OO.hashCode();
        }
    }

    public F6() {
        this(250L);
    }

    public void OooO00o() {
        this.OooO00o.OooO0O0();
    }

    @InterfaceC0711Ka
    public B OooO0O0(A a, int i, int i2) {
        OooO0O0<A> oooO0O0OooO00o = OooO0O0.OooO00o(a, i, i2);
        B bOooOO0O = this.OooO00o.OooOO0O(oooO0O0OooO00o);
        oooO0O0OooO00o.OooO0OO();
        return bOooOO0O;
    }

    public void OooO0OO(A a, int i, int i2, B b) {
        this.OooO00o.OooOOOO(OooO0O0.OooO00o(a, i, i2), b);
    }

    public F6(long j) {
        this.OooO00o = new OooO00o(j);
    }
}
