package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Picture;

/* JADX INFO: renamed from: com.ninja.engine.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1416cg {
    @InterfaceC1993ka
    public static final Picture OooO00o(@InterfaceC1993ka Picture picture, int i, int i2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        try {
            interfaceC4234oo0OO00.OooOoO(canvasBeginRecording);
            return picture;
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            picture.endRecording();
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
