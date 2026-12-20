package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3841oOoOOO0O {
    public static final String OooO0O0(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }
}
