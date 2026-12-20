package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Path;

/* JADX INFO: renamed from: com.ninja.engine.Kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/core/graphics/PathKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n39#1:64\n1#2:63\n1#2:65\n*S KotlinDebug\n*F\n+ 1 Path.kt\nandroidx/core/graphics/PathKt\n*L\n48#1:64\n48#1:65\n*E\n"})
@SuppressLint({"ClassVerificationFailure"})
public final class C0714Kd {
    @InterfaceC1993ka
    public static final Path OooO00o(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        Path path3 = new Path();
        path3.op(path, path2, Path.Op.INTERSECT);
        return path3;
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public static final Iterable<C1227Zd> OooO0O0(@InterfaceC1993ka Path path, float f) {
        return C1825ie.OooO0O0(path, f);
    }

    public static /* synthetic */ Iterable OooO0OO(Path path, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.5f;
        }
        return OooO0O0(path, f);
    }

    @InterfaceC1993ka
    public static final Path OooO0Oo(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.DIFFERENCE);
        return path3;
    }

    @InterfaceC1993ka
    public static final Path OooO0o(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.UNION);
        return path3;
    }

    @InterfaceC1993ka
    public static final Path OooO0o0(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.UNION);
        return path3;
    }

    @InterfaceC1993ka
    public static final Path OooO0oO(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        Path path3 = new Path(path);
        path3.op(path2, Path.Op.XOR);
        return path3;
    }
}
