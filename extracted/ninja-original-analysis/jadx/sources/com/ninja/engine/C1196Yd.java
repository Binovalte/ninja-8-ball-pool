package com.ninja.engine;

import java.nio.file.Path;
import java.nio.file.Paths;

/* JADX INFO: renamed from: com.ninja.engine.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1196Yd {

    @InterfaceC1993ka
    public static final C1196Yd OooO00o = new C1196Yd();
    public static final Path OooO0O0 = Paths.get("", new String[0]);
    public static final Path OooO0OO = Paths.get("..", new String[0]);

    @InterfaceC1993ka
    public final Path OooO00o(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        C4897ooooo0.OooOOOo(path, "path");
        C4897ooooo0.OooOOOo(path2, "base");
        Path pathNormalize = path2.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i = 0; i < iMin; i++) {
            Path name = pathNormalize.getName(i);
            Path path3 = OooO0OO;
            if (!C4897ooooo0.OooO0oO(name, path3)) {
                break;
            }
            if (!C4897ooooo0.OooO0oO(pathNormalize2.getName(i), path3)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (C4897ooooo0.OooO0oO(pathNormalize2, pathNormalize) || !C4897ooooo0.OooO0oO(pathNormalize, OooO0O0)) {
            String string = pathRelativize.toString();
            String separator = pathRelativize.getFileSystem().getSeparator();
            C4897ooooo0.OooOOOO(separator, "getSeparator(...)");
            pathNormalize2 = C4989pw.o000OOoO(string, separator, false, 2, null) ? pathRelativize.getFileSystem().getPath(C5193sw.o0O00O0(string, pathRelativize.getFileSystem().getSeparator().length()), new String[0]) : pathRelativize;
        }
        C4897ooooo0.OooOOO0(pathNormalize2);
        return pathNormalize2;
    }
}
