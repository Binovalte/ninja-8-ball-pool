package com.ninja.engine;

import android.content.pm.PackageParser;
import android.util.DisplayMetrics;
import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.sU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.PackageParser")
public interface InterfaceC5170sU {
    @InterfaceC2654o0O0o00o
    Method _check_collectCertificates(PackageParser.Package r1, int i);

    @InterfaceC2654o0O0o00o
    Method _check_parsePackage(File file, String str, DisplayMetrics displayMetrics, int i);

    Void collectCertificates(PackageParser.Package r1, int i);

    PackageParser.Package parsePackage(File file, String str, DisplayMetrics displayMetrics, int i);
}
