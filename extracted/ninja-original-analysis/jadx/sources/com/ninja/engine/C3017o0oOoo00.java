package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3017o0oOoo00<E> extends AbstractC0884OooOo0o<C1736hE> implements InterfaceC0950Ph<E>, InterfaceC2792o0Oo0OOO<E> {

    @InterfaceC1993ka
    public final InterfaceC2792o0Oo0OOO<E> OooOo0;

    public C3017o0oOoo00(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC2792o0Oo0OOO<E> interfaceC2792o0Oo0OOO, boolean z) {
        super(interfaceC3333oO0OoO, false, z);
        this.OooOo0 = interfaceC2792o0Oo0OOO;
        o0000OO((InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O));
    }

    @Override // com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean OooO0OO(Throwable th) {
        if (th == null) {
            th = new C4822oooOooOO(o0OOO0o(), null, this);
        }
        o0ooOO0(th);
        return true;
    }

    @Override // com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    public final void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C4822oooOooOO(o0OOO0o(), null, this);
        }
        o0ooOO0(cancellationException);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
    public boolean OooO0o(E e) {
        return this.OooOo0.OooO0o(e);
    }

    @Override // com.ninja.engine.AbstractC0884OooOo0o, com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    public boolean OooO0o0() {
        return super.OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC3872oOoOo0O
    public void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        this.OooOo0.OooOOOO(interfaceC4234oo0OO00);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    public boolean Oooo() {
        return this.OooOo0.Oooo();
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public InterfaceC0758Lp<E, InterfaceC1157Wp<E>> Oooo00O() {
        return this.OooOo0.Oooo00O();
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    /* JADX INFO: renamed from: Oooo00o */
    public boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        boolean zOooO0OO = this.OooOo0.OooO0OO(th);
        start();
        return zOooO0OO;
    }

    @InterfaceC1993ka
    public InterfaceC1132Vk<E> Oooo0o0() {
        return this.OooOo0.Oooo0o0();
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public Object Oooo0oo(E e) {
        return this.OooOo0.Oooo0oo(e);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC0687Ja
    public Object OoooOOo(E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return this.OooOo0.OoooOOo(e, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.AbstractC0884OooOo0o
    public void o000OOoO(@InterfaceC1993ka Throwable th, boolean z) {
        if (this.OooOo0.OooO0OO(th) || z) {
            return;
        }
        C3361oO0o0000.OooO0O0(OooO(), th);
    }

    @Override // com.ninja.engine.AbstractC0884OooOo0o
    /* JADX INFO: renamed from: o000Oo, reason: merged with bridge method [inline-methods] */
    public void o000Oo00(@InterfaceC1993ka C1736hE c1736hE) {
        InterfaceC1157Wp.OooO00o.OooO00o(this.OooOo0, null, 1, null);
    }

    @InterfaceC1993ka
    public final InterfaceC2792o0Oo0OOO<E> o000Oo0o() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public void o0ooOO0(@InterfaceC1993ka Throwable th) {
        CancellationException cancellationExceptionO000O0o0 = C4779oooOOO0O.o000O0o0(this, th, null, 1, null);
        this.OooOo0.OooO0Oo(cancellationExceptionO000O0o0);
        ooOO(cancellationExceptionO000O0o0);
    }

    @Override // com.ninja.engine.InterfaceC0950Ph
    @InterfaceC1993ka
    public InterfaceC1157Wp<E> OooO0oo() {
        return this;
    }
}
