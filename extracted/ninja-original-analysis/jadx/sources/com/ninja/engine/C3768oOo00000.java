package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oOo00000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3768oOo00000<E> {
    public static final int OooO = 30;
    public static final int OooO0oo = 8;
    public static final int OooOO0 = 1073741823;
    public static final int OooOO0O = 0;
    public static final long OooOO0o = 1073741823;
    public static final long OooOOO = 1152921503533105152L;
    public static final int OooOOO0 = 30;
    public static final int OooOOOO = 60;
    public static final long OooOOOo = 1152921504606846976L;
    public static final long OooOOo = 2305843009213693952L;
    public static final int OooOOo0 = 61;
    public static final int OooOOoo = 1024;
    public static final int OooOo0 = 0;
    public static final int OooOo0O = 1;
    public static final int OooOo0o = 2;
    public final int OooO00o;
    public final boolean OooO0O0;
    public final int OooO0OO;

    @InterfaceC1993ka
    public /* synthetic */ AtomicReferenceArray OooO0Oo;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _next = null;

    @InterfaceC1993ka
    private volatile /* synthetic */ long _state = 0;

    @InterfaceC1993ka
    public static final OooO00o OooO0o0 = new OooO00o(null);

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C1514dx OooOo00 = new C1514dx("REMOVE_FROZEN");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0o = AtomicReferenceFieldUpdater.newUpdater(C3768oOo00000.class, Object.class, "_next");
    public static final /* synthetic */ AtomicLongFieldUpdater OooO0oO = AtomicLongFieldUpdater.newUpdater(C3768oOo00000.class, "_state");

    /* JADX INFO: renamed from: com.ninja.engine.oOo00000$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final int OooO00o(long j) {
            return (j & C3768oOo00000.OooOOo) != 0 ? 2 : 1;
        }

        public final long OooO0O0(long j, int i) {
            return OooO0o0(j, C3768oOo00000.OooOO0o) | ((long) i);
        }

        public final long OooO0OO(long j, int i) {
            return OooO0o0(j, C3768oOo00000.OooOOO) | (((long) i) << 30);
        }

        public final <T> T OooO0Oo(long j, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, ? extends T> interfaceC4244oo0OO0oo) {
            return interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf((int) (C3768oOo00000.OooOO0o & j)), Integer.valueOf((int) ((j & C3768oOo00000.OooOOO) >> 30)));
        }

        public final long OooO0o0(long j, long j2) {
            return j & (~j2);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo00000$OooO0O0 */
    public static final class OooO0O0 {

        @InterfaceC4816oooOoo0
        public final int OooO00o;

        public OooO0O0(int i) {
            this.OooO00o = i;
        }
    }

    public C3768oOo00000(int i, boolean z) {
        this.OooO00o = i;
        this.OooO0O0 = z;
        int i2 = i - 1;
        this.OooO0OO = i2;
        this.OooO0Oo = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @InterfaceC1993ka
    public final <R> List<R> OooO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, ? extends R> interfaceC4234oo0OO00) {
        ArrayList arrayList = new ArrayList(this.OooO00o);
        long j = this._state;
        int i = (int) (OooOO0o & j);
        int i2 = (int) ((j & OooOOO) >> 30);
        while (true) {
            int i3 = this.OooO0OO;
            if ((i & i3) == (i2 & i3)) {
                return arrayList;
            }
            android.R.bool boolVar = (Object) this.OooO0Oo.get(i3 & i);
            if (boolVar != null && !(boolVar instanceof OooO0O0)) {
                arrayList.add(interfaceC4234oo0OO00.OooOoO(boolVar));
            }
            i++;
        }
    }

    public final int OooO00o(@InterfaceC1993ka E e) {
        while (true) {
            long j = this._state;
            if ((3458764513820540928L & j) != 0) {
                return OooO0o0.OooO00o(j);
            }
            int i = (int) (OooOO0o & j);
            int i2 = (int) ((OooOOO & j) >> 30);
            int i3 = this.OooO0OO;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (!this.OooO0O0 && this.OooO0Oo.get(i2 & i3) != null) {
                int i4 = this.OooO00o;
                if (i4 < 1024 || ((i2 - i) & OooOO0) > (i4 >> 1)) {
                    return 1;
                }
            } else if (OooO0oO.compareAndSet(this, j, OooO0o0.OooO0OO(j, (i2 + 1) & OooOO0))) {
                this.OooO0Oo.set(i2 & i3, e);
                C3768oOo00000<E> c3768oOo00000OooO0o0 = this;
                while ((c3768oOo00000OooO0o0._state & OooOOOo) != 0 && (c3768oOo00000OooO0o0 = c3768oOo00000OooO0o0.OooOO0O().OooO0o0(i2, e)) != null) {
                }
                return 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C3768oOo00000<E> OooO0O0(long j) {
        C3768oOo00000<E> c3768oOo00000 = new C3768oOo00000<>(this.OooO00o * 2, this.OooO0O0);
        int i = (int) (OooOO0o & j);
        int i2 = (int) ((OooOOO & j) >> 30);
        while (true) {
            int i3 = this.OooO0OO;
            if ((i & i3) == (i2 & i3)) {
                c3768oOo00000._state = OooO0o0.OooO0o0(j, OooOOOo);
                return c3768oOo00000;
            }
            Object oooO0O0 = this.OooO0Oo.get(i3 & i);
            if (oooO0O0 == null) {
                oooO0O0 = new OooO0O0(i);
            }
            c3768oOo00000.OooO0Oo.set(c3768oOo00000.OooO0OO & i, oooO0O0);
            i++;
        }
    }

    public final C3768oOo00000<E> OooO0OO(long j) {
        while (true) {
            C3768oOo00000<E> c3768oOo00000 = (C3768oOo00000) this._next;
            if (c3768oOo00000 != null) {
                return c3768oOo00000;
            }
            C0902Oooo0o.OooO00o(OooO0o, this, null, OooO0O0(j));
        }
    }

    public final boolean OooO0Oo() {
        long j;
        do {
            j = this._state;
            if ((j & OooOOo) != 0) {
                return true;
            }
            if ((OooOOOo & j) != 0) {
                return false;
            }
        } while (!OooO0oO.compareAndSet(this, j, j | OooOOo));
        return true;
    }

    public final int OooO0o() {
        long j = this._state;
        return 1073741823 & (((int) ((j & OooOOO) >> 30)) - ((int) (OooOO0o & j)));
    }

    public final C3768oOo00000<E> OooO0o0(int i, E e) {
        Object obj = this.OooO0Oo.get(this.OooO0OO & i);
        if (!(obj instanceof OooO0O0) || ((OooO0O0) obj).OooO00o != i) {
            return null;
        }
        this.OooO0Oo.set(i & this.OooO0OO, e);
        return this;
    }

    public final boolean OooO0oO() {
        return (this._state & OooOOo) != 0;
    }

    public final boolean OooO0oo() {
        long j = this._state;
        return ((int) (OooOO0o & j)) == ((int) ((j & OooOOO) >> 30));
    }

    public final long OooOO0() {
        long j;
        long j2;
        do {
            j = this._state;
            if ((j & OooOOOo) != 0) {
                return j;
            }
            j2 = j | OooOOOo;
        } while (!OooO0oO.compareAndSet(this, j, j2));
        return j2;
    }

    @InterfaceC1993ka
    public final C3768oOo00000<E> OooOO0O() {
        return OooO0OO(OooOO0());
    }

    @InterfaceC0687Ja
    public final Object OooOO0o() {
        while (true) {
            long j = this._state;
            if ((OooOOOo & j) != 0) {
                return OooOo00;
            }
            int i = (int) (OooOO0o & j);
            int i2 = (int) ((OooOOO & j) >> 30);
            int i3 = this.OooO0OO;
            if ((i2 & i3) == (i & i3)) {
                return null;
            }
            Object obj = this.OooO0Oo.get(i3 & i);
            if (obj == null) {
                if (this.OooO0O0) {
                    return null;
                }
            } else {
                if (obj instanceof OooO0O0) {
                    return null;
                }
                int i4 = (i + 1) & OooOO0;
                if (OooO0oO.compareAndSet(this, j, OooO0o0.OooO0O0(j, i4))) {
                    this.OooO0Oo.set(this.OooO0OO & i, null);
                    return obj;
                }
                if (this.OooO0O0) {
                    C3768oOo00000<E> c3768oOo00000OooOOO0 = this;
                    do {
                        c3768oOo00000OooOOO0 = c3768oOo00000OooOOO0.OooOOO0(i, i4);
                    } while (c3768oOo00000OooOOO0 != null);
                    return obj;
                }
            }
        }
    }

    public final C3768oOo00000<E> OooOOO0(int i, int i2) {
        long j;
        int i3;
        do {
            j = this._state;
            i3 = (int) (OooOO0o & j);
            if ((OooOOOo & j) != 0) {
                return OooOO0O();
            }
        } while (!OooO0oO.compareAndSet(this, j, OooO0o0.OooO0O0(j, i2)));
        this.OooO0Oo.set(i3 & this.OooO0OO, null);
        return null;
    }
}
