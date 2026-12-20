package com.app.framework.utils.compat;

import android.content.pm.PackageParser;
import android.os.Build;
import android.util.DisplayMetrics;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC1515dy;
import com.ninja.engine.InterfaceC2715o0OO0oo0;
import com.ninja.engine.InterfaceC3436oO0oo0oo;
import com.ninja.engine.InterfaceC3709oOOoOO0o;
import com.ninja.engine.InterfaceC4278oo0OoOO;
import com.ninja.engine.InterfaceC4428ooO00ooo;
import com.ninja.engine.InterfaceC4880ooooOOO0;
import com.ninja.engine.InterfaceC5170sU;
import com.ninja.engine.OooOOOO;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class PackageParserCompat {
    private static final int myUserId = 0;
    public static final int[] GIDS = new int[0];
    private static final int API_LEVEL = Build.VERSION.SDK_INT;

    public static void collectCertificates(PackageParser packageParser, PackageParser.Package r5, int i) {
        if (BuildCompat.isPie()) {
            ((InterfaceC1515dy) C2762o0OOoOO.create(InterfaceC1515dy.class, null, true)).collectCertificates(r5, true);
            return;
        }
        int i2 = API_LEVEL;
        if (i2 >= 24) {
            ((InterfaceC4880ooooOOO0) C2762o0OOoOO.create(InterfaceC4880ooooOOO0.class, null, true)).collectCertificates(r5, i);
            return;
        }
        if (i2 >= 23) {
            ((InterfaceC4278oo0OoOO) C2762o0OOoOO.create(InterfaceC4278oo0OoOO.class, packageParser, true)).collectCertificates(r5, i);
            return;
        }
        if (i2 >= 22) {
            ((OooOOOO) C2762o0OOoOO.create(OooOOOO.class, packageParser, true)).collectCertificates(r5, i);
        } else if (i2 >= 21) {
            ((InterfaceC3436oO0oo0oo) C2762o0OOoOO.create(InterfaceC3436oO0oo0oo.class, packageParser, true)).collectCertificates(r5, i);
        } else {
            ((InterfaceC5170sU) C2762o0OOoOO.create(InterfaceC5170sU.class, packageParser, false)).collectCertificates(r5, i);
        }
    }

    public static PackageParser createParser(File file) {
        int i = API_LEVEL;
        if (i >= 23) {
            return ((InterfaceC4428ooO00ooo) C2762o0OOoOO.create(InterfaceC4428ooO00ooo.class, null, false))._new();
        }
        if (i >= 22) {
            return ((InterfaceC2715o0OO0oo0) C2762o0OOoOO.create(InterfaceC2715o0OO0oo0.class, null, false))._new();
        }
        if (i >= 21) {
            return ((InterfaceC3709oOOoOO0o) C2762o0OOoOO.create(InterfaceC3709oOOoOO0o.class, null, false))._new();
        }
        return null;
    }

    public static PackageParser.Package parsePackage(PackageParser packageParser, File file, int i) {
        int i2 = API_LEVEL;
        if (i2 >= 23) {
            return ((InterfaceC4278oo0OoOO) C2762o0OOoOO.create(InterfaceC4278oo0OoOO.class, packageParser, true)).parsePackage(file, i);
        }
        if (i2 >= 22) {
            return ((OooOOOO) C2762o0OOoOO.create(OooOOOO.class, packageParser, true)).parsePackage(file, i);
        }
        return i2 >= 21 ? ((InterfaceC3436oO0oo0oo) C2762o0OOoOO.create(InterfaceC3436oO0oo0oo.class, packageParser, true)).parsePackage(file, i) : ((InterfaceC5170sU) C2762o0OOoOO.create(InterfaceC5170sU.class, packageParser, true)).parsePackage(file, null, new DisplayMetrics(), i);
    }
}
