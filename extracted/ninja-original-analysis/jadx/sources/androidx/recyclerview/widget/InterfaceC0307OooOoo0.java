package androidx.recyclerview.widget;

import com.ninja.engine.C4579ooOOoO00;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0307OooOoo0 {

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO00o */
    public static class OooO00o implements InterfaceC0307OooOoo0 {
        public long OooO00o = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0031OooO00o implements InterfaceC0308OooO0Oo {
            public final C4579ooOOoO00<Long> OooO00o = new C4579ooOOoO00<>();

            public C0031OooO00o() {
            }

            @Override // androidx.recyclerview.widget.InterfaceC0307OooOoo0.InterfaceC0308OooO0Oo
            public long OooO00o(long j) {
                Long lOooOO0 = this.OooO00o.OooOO0(j);
                if (lOooOO0 == null) {
                    lOooOO0 = Long.valueOf(OooO00o.this.OooO0O0());
                    this.OooO00o.OooOo00(j, lOooOO0);
                }
                return lOooOO0.longValue();
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC0307OooOoo0
        @InterfaceC1485da
        public InterfaceC0308OooO0Oo OooO00o() {
            return new C0031OooO00o();
        }

        public long OooO0O0() {
            long j = this.OooO00o;
            this.OooO00o = 1 + j;
            return j;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO0O0 */
    public static class OooO0O0 implements InterfaceC0307OooOoo0 {
        public final InterfaceC0308OooO0Oo OooO00o = new OooO00o();

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO0O0$OooO00o */
        public class OooO00o implements InterfaceC0308OooO0Oo {
            public OooO00o() {
            }

            @Override // androidx.recyclerview.widget.InterfaceC0307OooOoo0.InterfaceC0308OooO0Oo
            public long OooO00o(long j) {
                return -1L;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC0307OooOoo0
        @InterfaceC1485da
        public InterfaceC0308OooO0Oo OooO00o() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO0OO */
    public static class OooO0OO implements InterfaceC0307OooOoo0 {
        public final InterfaceC0308OooO0Oo OooO00o = new OooO00o();

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO0OO$OooO00o */
        public class OooO00o implements InterfaceC0308OooO0Oo {
            public OooO00o() {
            }

            @Override // androidx.recyclerview.widget.InterfaceC0307OooOoo0.InterfaceC0308OooO0Oo
            public long OooO00o(long j) {
                return j;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC0307OooOoo0
        @InterfaceC1485da
        public InterfaceC0308OooO0Oo OooO00o() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo0$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0308OooO0Oo {
        long OooO00o(long j);
    }

    @InterfaceC1485da
    InterfaceC0308OooO0Oo OooO00o();
}
