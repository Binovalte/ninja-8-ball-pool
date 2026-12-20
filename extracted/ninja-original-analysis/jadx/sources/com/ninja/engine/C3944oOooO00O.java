package com.ninja.engine;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oOooO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3944oOooO00O extends AbstractC2580o0O00<AssetFileDescriptor> {
    public C3944oOooO00O(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public Class<AssetFileDescriptor> OooO00o() {
        return AssetFileDescriptor.class;
    }

    @Override // com.ninja.engine.AbstractC2580o0O00
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public void OooO0OO(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.ninja.engine.AbstractC2580o0O00
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor OooO0o0(AssetManager assetManager, String str) throws IOException {
        return assetManager.openFd(str);
    }
}
