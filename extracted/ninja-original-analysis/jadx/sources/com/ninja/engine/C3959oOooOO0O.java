package com.ninja.engine;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: renamed from: com.ninja.engine.oOooOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3878oOoOo0oo
public final class C3959oOooOO0O implements InterfaceC3956oOooOO0 {

    @InterfaceC0687Ja
    public InterfaceC4244oo0OO0oo<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> OooO00o;

    @InterfaceC0687Ja
    public InterfaceC4244oo0OO0oo<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> OooO0O0;

    @InterfaceC0687Ja
    public InterfaceC4244oo0OO0oo<? super Path, ? super IOException, ? extends FileVisitResult> OooO0OO;

    @InterfaceC0687Ja
    public InterfaceC4244oo0OO0oo<? super Path, ? super IOException, ? extends FileVisitResult> OooO0Oo;
    public boolean OooO0o0;

    @Override // com.ninja.engine.InterfaceC3956oOooOO0
    public void OooO00o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "function");
        OooO0o();
        OooO0oO(this.OooO0OO, "onVisitFileFailed");
        this.OooO0OO = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC3956oOooOO0
    public void OooO0O0(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "function");
        OooO0o();
        OooO0oO(this.OooO0O0, "onVisitFile");
        this.OooO0O0 = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC3956oOooOO0
    public void OooO0OO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "function");
        OooO0o();
        OooO0oO(this.OooO00o, "onPreVisitDirectory");
        this.OooO00o = interfaceC4244oo0OO0oo;
    }

    @Override // com.ninja.engine.InterfaceC3956oOooOO0
    public void OooO0Oo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "function");
        OooO0o();
        OooO0oO(this.OooO0Oo, "onPostVisitDirectory");
        this.OooO0Oo = interfaceC4244oo0OO0oo;
    }

    public final void OooO0o() {
        if (this.OooO0o0) {
            throw new IllegalStateException("This builder was already built");
        }
    }

    @InterfaceC1993ka
    public final FileVisitor<Path> OooO0o0() {
        OooO0o();
        this.OooO0o0 = true;
        return C3534oOO0oOo.OooO00o(new C3955oOooOO(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo));
    }

    public final void OooO0oO(Object obj, String str) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException(str + " was already defined");
    }
}
