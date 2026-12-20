package com.ninja.engine;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o0O000oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2607o0O000oo extends OO0<AssetFileDescriptor> {
    public C2607o0O000oo(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public Class<AssetFileDescriptor> OooO00o() {
        return AssetFileDescriptor.class;
    }

    @Override // com.ninja.engine.OO0
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public void OooO0OO(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.ninja.engine.OO0
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor OooO0o0(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }
}
