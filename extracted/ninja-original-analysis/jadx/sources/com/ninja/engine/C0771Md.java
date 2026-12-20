package com.ninja.engine;

import java.nio.file.Path;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.Md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0771Md {

    @InterfaceC1993ka
    public final Path OooO00o;

    @InterfaceC0687Ja
    public final Object OooO0O0;

    @InterfaceC0687Ja
    public final C0771Md OooO0OO;

    @InterfaceC0687Ja
    public Iterator<C0771Md> OooO0Oo;

    public C0771Md(@InterfaceC1993ka Path path, @InterfaceC0687Ja Object obj, @InterfaceC0687Ja C0771Md c0771Md) {
        C4897ooooo0.OooOOOo(path, "path");
        this.OooO00o = path;
        this.OooO0O0 = obj;
        this.OooO0OO = c0771Md;
    }

    @InterfaceC0687Ja
    public final Iterator<C0771Md> OooO00o() {
        return this.OooO0Oo;
    }

    @InterfaceC0687Ja
    public final Object OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC0687Ja
    public final C0771Md OooO0OO() {
        return this.OooO0OO;
    }

    @InterfaceC1993ka
    public final Path OooO0Oo() {
        return this.OooO00o;
    }

    public final void OooO0o0(@InterfaceC0687Ja Iterator<C0771Md> it) {
        this.OooO0Oo = it;
    }
}
