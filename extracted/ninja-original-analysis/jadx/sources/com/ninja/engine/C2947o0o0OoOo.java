package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2947o0o0OoOo<E> extends AbstractC0884OooOo0o<C1736hE> implements InterfaceC2944o0o0OoO<E> {

    @InterfaceC1993ka
    public final InterfaceC2944o0o0OoO<E> OooOo0;

    public C2947o0o0OoOo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC2944o0o0OoO<E> interfaceC2944o0o0OoO, boolean z, boolean z2) {
        super(interfaceC3333oO0OoO, z, z2);
        this.OooOo0 = interfaceC2944o0o0OoO;
    }

    @Override // com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean OooO0OO(Throwable th) {
        o0ooOO0(new C4822oooOooOO(o0OOO0o(), null, this));
        return true;
    }

    @Override // com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    public final void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C4822oooOooOO(o0OOO0o(), null, this);
        }
        o0ooOO0(cancellationException);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
    public boolean OooO0o(E e) {
        return this.OooOo0.OooO0o(e);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    public boolean OooO0oO() {
        return this.OooOo0.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC3872oOoOo0O
    public void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        this.OooOo0.OooOOOO(interfaceC4234oo0OO00);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public InterfaceC0727Kp<E> OooOOo0() {
        return this.OooOo0.OooOOo0();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public InterfaceC0727Kp<C2969o0oOo0<E>> OooOo0() {
        return this.OooOo0.OooOo0();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public InterfaceC0727Kp<E> OooOo0o() {
        return this.OooOo0.OooOo0o();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public Object OooOoO() {
        return this.OooOo0.OooOoO();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC0687Ja
    public Object OooOoo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C2969o0oOo0<? extends E>> interfaceC3787oOo00OOO) {
        Object objOooOoo = this.OooOo0.OooOoo(interfaceC3787oOo00OOO);
        C4721oooO00O0.OooOO0o();
        return objOooOoo;
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @G
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
    public Object OooOooO(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
        return this.OooOo0.OooOooO(interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    public boolean Oooo() {
        return this.OooOo0.Oooo();
    }

    @InterfaceC1993ka
    public InterfaceC0758Lp<E, InterfaceC1157Wp<E>> Oooo00O() {
        return this.OooOo0.Oooo00O();
    }

    /* JADX INFO: renamed from: Oooo00o */
    public boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        return this.OooOo0.OooO0OO(th);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
    public E Oooo0oO() {
        return this.OooOo0.Oooo0oO();
    }

    @InterfaceC1993ka
    public Object Oooo0oo(E e) {
        return this.OooOo0.Oooo0oo(e);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC0687Ja
    public Object OoooO00(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
        return this.OooOo0.OoooO00(interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    public Object OoooOOo(E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return this.OooOo0.OoooOOo(e, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    public /* synthetic */ void cancel() {
        o0ooOO0(new C4822oooOooOO(o0OOO0o(), null, this));
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    public boolean isEmpty() {
        return this.OooOo0.isEmpty();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public InterfaceC2967o0oOOooo<E> iterator() {
        return this.OooOo0.iterator();
    }

    @InterfaceC1993ka
    public final InterfaceC2944o0o0OoO<E> o000Oo0o() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public void o0ooOO0(@InterfaceC1993ka Throwable th) {
        CancellationException cancellationExceptionO000O0o0 = C4779oooOOO0O.o000O0o0(this, th, null, 1, null);
        this.OooOo0.OooO0Oo(cancellationExceptionO000O0o0);
        ooOO(cancellationExceptionO000O0o0);
    }

    @InterfaceC1993ka
    public final InterfaceC2944o0o0OoO<E> OooO0oo() {
        return this;
    }
}
