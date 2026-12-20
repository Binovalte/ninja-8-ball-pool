package com.ninja.engine;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.qI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5016qI implements InterfaceC0557Em<C4953pI> {
    public static final String OooO00o = "WebpEncoder";

    @Override // com.ninja.engine.InterfaceC0557Em
    public EnumC3764oOOooooO OooO00o(C0466Bc c0466Bc) {
        return EnumC3764oOOooooO.SOURCE;
    }

    @Override // com.ninja.engine.InterfaceC3767oOo0000
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(InterfaceC5371vm<C4953pI> interfaceC5371vm, File file, C0466Bc c0466Bc) throws Throwable {
        try {
            C2832o0OoOo.OooO0o(interfaceC5371vm.get().OooO0o(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable(OooO00o, 5);
            return false;
        }
    }
}
