package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class OOOOO0O extends C4533ooOOO000 implements InterfaceC3096o0ooo00O<Long>, InterfaceC2197nc<Long> {

    @InterfaceC1993ka
    public static final OooO00o OooOo0o = new OooO00o(null);

    @InterfaceC1993ka
    public static final OOOOO0O OooOo = new OOOOO0O(1, 0);

    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1993ka
        public final OOOOO0O OooO00o() {
            return OOOOO0O.OooOo;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public OOOOO0O(long j, long j2) {
        super(j, j2, 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public /* bridge */ /* synthetic */ boolean OooO00o(Comparable comparable) {
        return OooOOO0(((Number) comparable).longValue());
    }

    @Override // com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOO, reason: merged with bridge method [inline-methods] */
    public Long OooO0o0() {
        if (OooO() != Long.MAX_VALUE) {
            return Long.valueOf(OooO() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString());
    }

    public boolean OooOOO0(long j) {
        return OooO0oo() <= j && j <= OooO();
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public Long OooO0oO() {
        return Long.valueOf(OooO());
    }

    @Override // com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOo0, reason: merged with bridge method [inline-methods] */
    public Long OooO0O0() {
        return Long.valueOf(OooO0oo());
    }

    @Override // com.ninja.engine.C4533ooOOO000
    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof OOOOO0O) {
            if (!isEmpty() || !((OOOOO0O) obj).isEmpty()) {
                OOOOO0O ooooo0o = (OOOOO0O) obj;
                if (OooO0oo() != ooooo0o.OooO0oo() || OooO() != ooooo0o.OooO()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ninja.engine.C4533ooOOO000
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (OooO0oo() ^ (OooO0oo() >>> 32))) + (OooO() ^ (OooO() >>> 32)));
    }

    @Override // com.ninja.engine.C4533ooOOO000, com.ninja.engine.InterfaceC3096o0ooo00O, com.ninja.engine.InterfaceC2197nc
    public boolean isEmpty() {
        return OooO0oo() > OooO();
    }

    @Override // com.ninja.engine.C4533ooOOO000
    @InterfaceC1993ka
    public String toString() {
        return OooO0oo() + ".." + OooO();
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC3495oOO0O0o(message = "Can throw an exception when it's impossible to represent the value with Long type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    public static /* synthetic */ void OooOOOO() {
    }
}
