package com.ninja.engine;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oo0o00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4303oo0o00O implements InterfaceC0557Em<C4304oo0o00O0> {
    public static final String OooO00o = "GifEncoder";

    @Override // com.ninja.engine.InterfaceC0557Em
    @InterfaceC1485da
    public EnumC3764oOOooooO OooO00o(@InterfaceC1485da C0466Bc c0466Bc) {
        return EnumC3764oOOooooO.SOURCE;
    }

    @Override // com.ninja.engine.InterfaceC3767oOo0000
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da InterfaceC5371vm<C4304oo0o00O0> interfaceC5371vm, @InterfaceC1485da File file, @InterfaceC1485da C0466Bc c0466Bc) throws Throwable {
        try {
            C2832o0OoOo.OooO0o(interfaceC5371vm.get().OooO0o(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable(OooO00o, 5);
            return false;
        }
    }
}
