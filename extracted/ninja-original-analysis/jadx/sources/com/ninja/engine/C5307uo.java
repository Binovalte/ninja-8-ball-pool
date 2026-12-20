package com.ninja.engine;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.uo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5307uo extends C3631oOOOoOo {
    public final int OooOo0;
    public final int OooOo00;

    public C5307uo(@InterfaceC1485da Drawable drawable, int i, int i2) {
        super(drawable);
        this.OooOo00 = i;
        this.OooOo0 = i2;
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooOo00;
    }
}
