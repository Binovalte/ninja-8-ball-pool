package com.ninja.engine;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class Av extends AbstractC2580o0O00<InputStream> {
    public Av(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public Class<InputStream> OooO00o() {
        return InputStream.class;
    }

    @Override // com.ninja.engine.AbstractC2580o0O00
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public void OooO0OO(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.ninja.engine.AbstractC2580o0O00
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public InputStream OooO0o0(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
