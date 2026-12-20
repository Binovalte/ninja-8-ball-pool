package com.ninja.engine;

import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3878oOoOo0oo
public final class oOO00O0O implements InterfaceC3306oO0OOOo {

    @InterfaceC1993ka
    public static final oOO00O0O OooO00o = new oOO00O0O();

    @Override // com.ninja.engine.InterfaceC3306oO0OOOo
    @InterfaceC1993ka
    public EnumC3311oO0OOo0 OooO00o(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2, boolean z) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        LinkOption[] linkOptionArrOooO00o = O0OO0.OooO00o.OooO00o(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrOooO00o, linkOptionArrOooO00o.length);
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !Files.isDirectory(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            CopyOption[] copyOptionArr = (CopyOption[]) Arrays.copyOf(linkOptionArrOooO00o, linkOptionArrOooO00o.length);
            C4897ooooo0.OooOOOO(Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return EnumC3311oO0OOo0.CONTINUE;
    }
}
