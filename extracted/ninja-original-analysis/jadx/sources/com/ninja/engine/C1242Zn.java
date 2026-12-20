package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.Zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
@InterfaceC5299ui
public final class C1242Zn<T> implements InterfaceC3787oOo00OOO<T>, InterfaceC3365oO0o0O {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<T> OooOOoo;

    @InterfaceC0687Ja
    private volatile Object result;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);
    public static final AtomicReferenceFieldUpdater<C1242Zn<?>, Object> OooOo0 = AtomicReferenceFieldUpdater.newUpdater(C1242Zn.class, Object.class, "result");

    /* JADX INFO: renamed from: com.ninja.engine.Zn$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }

        public static /* synthetic */ void OooO00o() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC5299ui
    public C1242Zn(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        this(interfaceC3787oOo00OOO, EnumC3369oO0o0O0o.UNDECIDED);
        C4897ooooo0.OooOOOo(interfaceC3787oOo00OOO, "delegate");
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return this.OooOOoo.OooO();
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final Object OooO00o() throws Throwable {
        Object obj = this.result;
        EnumC3369oO0o0O0o enumC3369oO0o0O0o = EnumC3369oO0o0O0o.UNDECIDED;
        if (obj == enumC3369oO0o0O0o) {
            if (C0902Oooo0o.OooO00o(OooOo0, this, enumC3369oO0o0O0o, C4721oooO00O0.OooOO0o())) {
                return C4721oooO00O0.OooOO0o();
            }
            obj = this.result;
        }
        if (obj == EnumC3369oO0o0O0o.RESUMED) {
            return C4721oooO00O0.OooOO0o();
        }
        if (obj instanceof C1241Zm.OooO0O0) {
            throw ((C1241Zm.OooO0O0) obj).OooOOoo;
        }
        return obj;
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOOoo;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC3369oO0o0O0o enumC3369oO0o0O0o = EnumC3369oO0o0O0o.UNDECIDED;
            if (obj2 == enumC3369oO0o0O0o) {
                if (C0902Oooo0o.OooO00o(OooOo0, this, enumC3369oO0o0O0o, obj)) {
                    return;
                }
            } else {
                if (obj2 != C4721oooO00O0.OooOO0o()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (C0902Oooo0o.OooO00o(OooOo0, this, C4721oooO00O0.OooOO0o(), EnumC3369oO0o0O0o.RESUMED)) {
                    this.OooOOoo.OooOo0O(obj);
                    return;
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return null;
    }

    @InterfaceC1993ka
    public String toString() {
        return "SafeContinuation for " + this.OooOOoo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1242Zn(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, @InterfaceC0687Ja Object obj) {
        C4897ooooo0.OooOOOo(interfaceC3787oOo00OOO, "delegate");
        this.OooOOoo = interfaceC3787oOo00OOO;
        this.result = obj;
    }
}
