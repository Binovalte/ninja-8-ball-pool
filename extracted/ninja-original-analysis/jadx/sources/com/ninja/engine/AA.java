package com.ninja.engine;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class AA {
    @InterfaceC3495oOO0O0o(message = "Use androidx.tracing.Trace instead", replaceWith = @InterfaceC0661Il(expression = "trace(sectionName, block)", imports = {"androidx.tracing.trace"}))
    public static final <T> T OooO00o(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        Trace.beginSection(str);
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            Trace.endSection();
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
