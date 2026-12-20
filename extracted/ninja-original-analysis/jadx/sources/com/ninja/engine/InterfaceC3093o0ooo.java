package com.ninja.engine;

import android.content.pm.PackageParser;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.o0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.content.pm.PackageParser")
public interface InterfaceC3093o0ooo {
    @InterfaceC4258oo0OOoo
    PackageParser _new();

    @InterfaceC2653o0O0o00O
    void collectCertificates(PackageParser.Package r1, int i);

    @InterfaceC2653o0O0o00O
    PackageParser.Package parsePackage(File file, int i);
}
