package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2726o0OOOO0 implements InterfaceC0699Jm<Bitmap, BitmapDrawable> {
    public final Resources OooO00o;

    public C2726o0OOOO0(@InterfaceC1485da Context context) {
        this(context.getResources());
    }

    @Override // com.ninja.engine.InterfaceC0699Jm
    @InterfaceC0711Ka
    public InterfaceC5371vm<BitmapDrawable> OooO00o(@InterfaceC1485da InterfaceC5371vm<Bitmap> interfaceC5371vm, @InterfaceC1485da C0466Bc c0466Bc) {
        return O00O0O0O.OooO0oO(this.OooO00o, interfaceC5371vm);
    }

    public C2726o0OOOO0(@InterfaceC1485da Resources resources) {
        this.OooO00o = (Resources) C1760hh.OooO0o0(resources);
    }

    @Deprecated
    public C2726o0OOOO0(@InterfaceC1485da Resources resources, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0) {
        this(resources);
    }
}
