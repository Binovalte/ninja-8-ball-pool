package com.ninja.engine;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/LinkFollowing\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,177:1\n26#2:178\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/LinkFollowing\n*L\n142#1:178\n*E\n"})
public final class O0OO0 {

    @InterfaceC1993ka
    public static final O0OO0 OooO00o = new O0OO0();

    @InterfaceC1993ka
    public static final LinkOption[] OooO0O0 = {LinkOption.NOFOLLOW_LINKS};

    @InterfaceC1993ka
    public static final LinkOption[] OooO0OO = new LinkOption[0];

    @InterfaceC1993ka
    public static final Set<FileVisitOption> OooO0Oo = C5433wq.OooOO0O();

    @InterfaceC1993ka
    public static final Set<FileVisitOption> OooO0o0 = C5375vq.OooO0o(FileVisitOption.FOLLOW_LINKS);

    @InterfaceC1993ka
    public final LinkOption[] OooO00o(boolean z) {
        return z ? OooO0OO : OooO0O0;
    }

    @InterfaceC1993ka
    public final Set<FileVisitOption> OooO0O0(boolean z) {
        return z ? OooO0o0 : OooO0Oo;
    }
}
