package com.ninja.engine;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4585ooOOoOo {
    public final List<ImageHeaderParser> OooO00o = new ArrayList();

    public synchronized void OooO00o(@InterfaceC1485da ImageHeaderParser imageHeaderParser) {
        this.OooO00o.add(imageHeaderParser);
    }

    @InterfaceC1485da
    public synchronized List<ImageHeaderParser> OooO0O0() {
        return this.OooO00o;
    }
}
