package com.ninja.engine;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOo00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public final class C3794oOo00o00 implements Serializable {

    @InterfaceC0687Ja
    public final Long OooOOoo;

    @InterfaceC0687Ja
    public final String OooOo;

    @InterfaceC0687Ja
    public final String OooOo0;

    @InterfaceC0687Ja
    public final String OooOo00;

    @InterfaceC1993ka
    public final String OooOo0O;

    @InterfaceC0687Ja
    public final String OooOo0o;
    public final long OooOoO;

    @InterfaceC1993ka
    public final List<StackTraceElement> OooOoO0;

    public C3794oOo00o00(@InterfaceC1993ka C3443oO0ooOO0 c3443oO0ooOO0, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        Thread.State state;
        C3360oO0o000 c3360oO0o000 = (C3360oO0o000) interfaceC3333oO0OoO.OooO0O0(C3360oO0o000.OooOo0);
        this.OooOOoo = c3360oO0o000 != null ? Long.valueOf(c3360oO0o000.o0000OoO()) : null;
        InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo = (InterfaceC3294oO0O0ooo) interfaceC3333oO0OoO.OooO0O0(InterfaceC3294oO0O0ooo.OooO);
        this.OooOo00 = interfaceC3294oO0O0ooo != null ? interfaceC3294oO0O0ooo.toString() : null;
        C4588ooOOoOoo c4588ooOOoOoo = (C4588ooOOoOoo) interfaceC3333oO0OoO.OooO0O0(C4588ooOOoOoo.OooOo0);
        this.OooOo0 = c4588ooOOoOoo != null ? c4588ooOOoOoo.o0000OoO() : null;
        this.OooOo0O = c3443oO0ooOO0.OooO0oO();
        Thread thread = c3443oO0ooOO0.OooO0o0;
        this.OooOo0o = (thread == null || (state = thread.getState()) == null) ? null : state.toString();
        Thread thread2 = c3443oO0ooOO0.OooO0o0;
        this.OooOo = thread2 != null ? thread2.getName() : null;
        this.OooOoO0 = c3443oO0ooOO0.OooO0oo();
        this.OooOoO = c3443oO0ooOO0.OooO0O0;
    }

    @InterfaceC0687Ja
    public final Long OooO00o() {
        return this.OooOOoo;
    }

    @InterfaceC0687Ja
    public final String OooO0O0() {
        return this.OooOo00;
    }

    @InterfaceC1993ka
    public final List<StackTraceElement> OooO0OO() {
        return this.OooOoO0;
    }

    @InterfaceC0687Ja
    public final String OooO0Oo() {
        return this.OooOo;
    }

    @InterfaceC0687Ja
    public final String OooO0o() {
        return this.OooOo0;
    }

    @InterfaceC0687Ja
    public final String OooO0o0() {
        return this.OooOo0o;
    }

    public final long OooO0oO() {
        return this.OooOoO;
    }

    @InterfaceC1993ka
    public final String OooO0oo() {
        return this.OooOo0O;
    }
}
