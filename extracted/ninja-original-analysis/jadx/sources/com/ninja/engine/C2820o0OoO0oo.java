package com.ninja.engine;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* JADX INFO: renamed from: com.ninja.engine.o0OoO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C2820o0OoO0oo {

    @InterfaceC1993ka
    public static final C2820o0OoO0oo OooO00o = new C2820o0OoO0oo();

    @InterfaceC4832oooo000O
    public static final void OooO00o(@InterfaceC1993ka Bundle bundle, @InterfaceC1993ka String str, @InterfaceC0687Ja Size size) {
        bundle.putSize(str, size);
    }

    @InterfaceC4832oooo000O
    public static final void OooO0O0(@InterfaceC1993ka Bundle bundle, @InterfaceC1993ka String str, @InterfaceC0687Ja SizeF sizeF) {
        bundle.putSizeF(str, sizeF);
    }
}
