package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.ooOOooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4597ooOOooO0 {
    @InterfaceC1485da
    public <Z> AbstractC1471dH<ImageView, Z> OooO00o(@InterfaceC1485da ImageView imageView, @InterfaceC1485da Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new o0OOOOOO(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C3609oOOOOooo(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
