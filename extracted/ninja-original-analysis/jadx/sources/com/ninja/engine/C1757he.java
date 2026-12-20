package com.ninja.engine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1757he {
    public static final boolean OooO0OO(C0771Md c0771Md) {
        for (C0771Md c0771MdOooO0OO = c0771Md.OooO0OO(); c0771MdOooO0OO != null; c0771MdOooO0OO = c0771MdOooO0OO.OooO0OO()) {
            if (c0771MdOooO0OO.OooO0O0() == null || c0771Md.OooO0O0() == null) {
                try {
                    if (Files.isSameFile(c0771MdOooO0OO.OooO0Oo(), c0771Md.OooO0Oo())) {
                        return true;
                    }
                } catch (IOException | SecurityException unused) {
                    continue;
                }
            } else if (C4897ooooo0.OooO0oO(c0771MdOooO0OO.OooO0O0(), c0771Md.OooO0O0())) {
                return true;
            }
        }
        return false;
    }

    public static final Object OooO0Oo(Path path, LinkOption[] linkOptionArr) {
        try {
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length);
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) C1564ee.OooO00o(), (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length));
            C4897ooooo0.OooOOOO(attributes, "readAttributes(...)");
            return attributes.fileKey();
        } catch (Throwable unused) {
            return null;
        }
    }
}
