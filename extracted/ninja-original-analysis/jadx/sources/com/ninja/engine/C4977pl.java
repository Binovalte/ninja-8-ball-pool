package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.pl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "RegexExtensionsJDK8Kt")
public final class C4977pl {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC0687Ja
    public static final C1519e1 OooO00o(@InterfaceC1993ka InterfaceC1593f1 interfaceC1593f1, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(interfaceC1593f1, "<this>");
        C4897ooooo0.OooOOOo(str, "name");
        InterfaceC1655g1 interfaceC1655g1 = interfaceC1593f1 instanceof InterfaceC1655g1 ? (InterfaceC1655g1) interfaceC1593f1 : null;
        if (interfaceC1655g1 != null) {
            return interfaceC1655g1.get(str);
        }
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }
}
