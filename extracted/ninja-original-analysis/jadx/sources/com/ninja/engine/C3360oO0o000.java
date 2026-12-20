package com.ninja.engine;

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: com.ninja.engine.oO0o000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@IgnoreJRERequirement
public final class C3360oO0o000 extends OooOo implements Vy<String> {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);
    public final long OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o000$OooO00o */
    public static final class OooO00o implements InterfaceC3333oO0OoO.OooO0OO<C3360oO0o000> {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C3360oO0o000(long j) {
        super(OooOo0);
        this.OooOo00 = j;
    }

    public static /* synthetic */ C3360oO0o000 o0000Oo(C3360oO0o000 c3360oO0o000, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c3360oO0o000.OooOo00;
        }
        return c3360oO0o000.o0000Oo0(j);
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3360oO0o000) && this.OooOo00 == ((C3360oO0o000) obj).OooOo00;
    }

    public int hashCode() {
        return C4038oo00000.OooO00o(this.OooOo00);
    }

    public final long o0000OOo() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final C3360oO0o000 o0000Oo0(long j) {
        return new C3360oO0o000(j);
    }

    public final long o0000OoO() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.Vy
    /* JADX INFO: renamed from: o0000o0, reason: merged with bridge method [inline-methods] */
    public void o00000oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka String str) {
        Thread.currentThread().setName(str);
    }

    @Override // com.ninja.engine.Vy
    @InterfaceC1993ka
    /* JADX INFO: renamed from: o0000o0O, reason: merged with bridge method [inline-methods] */
    public String o0000O(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        String strO0000OoO;
        C4588ooOOoOoo c4588ooOOoOoo = (C4588ooOOoOoo) interfaceC3333oO0OoO.OooO0O0(C4588ooOOoOoo.OooOo0);
        if (c4588ooOOoOoo == null || (strO0000OoO = c4588ooOOoOoo.o0000OoO()) == null) {
            strO0000OoO = "coroutine";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int iO00OOOO = C5051qw.o00OOOO(name, C3344oO0Ooo0.OooO00o, 0, false, 6, null);
        if (iO00OOOO < 0) {
            iO00OOOO = name.length();
        }
        StringBuilder sb = new StringBuilder(strO0000OoO.length() + iO00OOOO + 10);
        String strSubstring = name.substring(0, iO00OOOO);
        C4897ooooo0.OooOOOO(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append(C3344oO0Ooo0.OooO00o);
        sb.append(strO0000OoO);
        sb.append('#');
        sb.append(this.OooOo00);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder(capacity).…builderAction).toString()");
        threadCurrentThread.setName(string);
        return name;
    }

    @InterfaceC1993ka
    public String toString() {
        return "CoroutineId(" + this.OooOo00 + ')';
    }
}
