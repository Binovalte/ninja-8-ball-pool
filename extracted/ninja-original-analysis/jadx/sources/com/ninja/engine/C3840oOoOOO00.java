package com.ninja.engine;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3840oOoOOO00 {
    public final int OooO00o;
    public int OooO0O0;

    @InterfaceC1993ka
    public final List<Exception> OooO0OO;

    @InterfaceC0687Ja
    public Path OooO0Oo;

    public C3840oOoOOO00() {
        this(0, 1, null);
    }

    public final void OooO00o(@InterfaceC1993ka Exception exc) {
        C4897ooooo0.OooOOOo(exc, "exception");
        this.OooO0O0++;
        if (this.OooO0OO.size() < this.OooO00o) {
            if (this.OooO0Oo != null) {
                C3834oOoOO0oo.OooO00o();
                Throwable thInitCause = C3963oOooOOOO.OooO00o(String.valueOf(this.OooO0Oo)).initCause(exc);
                C4897ooooo0.OooOOO(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exc = C3833oOoOO0oO.OooO00o(thInitCause);
            }
            this.OooO0OO.add(exc);
        }
    }

    public final void OooO0O0(@InterfaceC1993ka Path path) {
        C4897ooooo0.OooOOOo(path, "name");
        Path path2 = this.OooO0Oo;
        this.OooO0Oo = path2 != null ? path2.resolve(path) : null;
    }

    public final void OooO0OO(@InterfaceC1993ka Path path) {
        C4897ooooo0.OooOOOo(path, "name");
        Path path2 = this.OooO0Oo;
        if (!C4897ooooo0.OooO0oO(path, path2 != null ? path2.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Path path3 = this.OooO0Oo;
        this.OooO0Oo = path3 != null ? path3.getParent() : null;
    }

    @InterfaceC1993ka
    public final List<Exception> OooO0Oo() {
        return this.OooO0OO;
    }

    public final int OooO0o() {
        return this.OooO0O0;
    }

    @InterfaceC0687Ja
    public final Path OooO0o0() {
        return this.OooO0Oo;
    }

    public final void OooO0oO(@InterfaceC0687Ja Path path) {
        this.OooO0Oo = path;
    }

    public C3840oOoOOO00(int i) {
        this.OooO00o = i;
        this.OooO0OO = new ArrayList();
    }

    public /* synthetic */ C3840oOoOOO00(int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this((i2 & 1) != 0 ? 64 : i);
    }
}
