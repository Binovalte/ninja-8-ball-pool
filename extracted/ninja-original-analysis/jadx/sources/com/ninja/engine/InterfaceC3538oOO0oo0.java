package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3538oOO0oo0 {

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0$OooO00o */
    public interface OooO00o {
        public static final int OooO00o = 262144000;
        public static final String OooO0O0 = "image_manager_disk_cache";

        @InterfaceC0711Ka
        InterfaceC3538oOO0oo0 OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0$OooO0O0 */
    public interface OooO0O0 {
        boolean OooO00o(@InterfaceC1485da File file);
    }

    void OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO);

    void OooO0O0(InterfaceC4889ooooOoO interfaceC4889ooooOoO, OooO0O0 oooO0O0);

    @InterfaceC0711Ka
    File OooO0OO(InterfaceC4889ooooOoO interfaceC4889ooooOoO);

    void clear();
}
