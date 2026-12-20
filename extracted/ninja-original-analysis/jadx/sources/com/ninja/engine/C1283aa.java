package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1283aa extends OooOo implements InterfaceC4709oooO {

    @InterfaceC1993ka
    public static final String OooOo0 = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited";

    @InterfaceC1993ka
    public static final C1283aa OooOo00 = new C1283aa();

    public C1283aa() {
        super(InterfaceC4709oooO.OooOO0O);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean OooO0OO(Throwable th) {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public boolean OooO0o0() {
        return true;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public boolean OooOOO0() {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public InterfaceC1367bq<InterfaceC4709oooO> OooOoOO() {
        return C1775hq.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public oOOO0OO0 Oooo0O0(boolean z, boolean z2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        return C1346ba.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public CancellationException OoooO0O() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public oOOO0OO0 OoooOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        return C1346ba.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public InterfaceC4709oooO OooooOo(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        return InterfaceC4709oooO.OooO00o.OooO(this, interfaceC4709oooO);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public Object Oooooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        OooO0Oo(null);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public boolean isCancelled() {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public InterfaceC3030o0oo00O o00o0O(@InterfaceC1993ka InterfaceC3033o0oo00Oo interfaceC3033o0oo00Oo) {
        return C1346ba.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public InterfaceC0702Jp o0Oo0oo() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public boolean start() {
        return false;
    }

    @InterfaceC1993ka
    public String toString() {
        return "NonCancellable";
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public static /* synthetic */ void o0000OOo() {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public static /* synthetic */ void o0000Oo() {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public static /* synthetic */ void o0000Oo0() {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public static /* synthetic */ void o0000OoO() {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = OooOo0)
    public static /* synthetic */ void o0000o0() {
    }
}
