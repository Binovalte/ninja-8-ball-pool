package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.ninja.engine.o0o00ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2907o0o00ooo {
    public static /* synthetic */ void OooO(Canvas canvas, float f, float f2, float f3, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO00o(@InterfaceC1993ka Canvas canvas, float f, float f2, float f3, float f4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0O0(@InterfaceC1993ka Canvas canvas, int i, int i2, int i3, int i4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.clipRect(i, i2, i3, i4);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0OO(@InterfaceC1993ka Canvas canvas, @InterfaceC1993ka Path path, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0Oo(@InterfaceC1993ka Canvas canvas, @InterfaceC1993ka Rect rect, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0o(@InterfaceC1993ka Canvas canvas, @InterfaceC1993ka Matrix matrix, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0o0(@InterfaceC1993ka Canvas canvas, @InterfaceC1993ka RectF rectF, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooO0oO(Canvas canvas, Matrix matrix, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            matrix = new Matrix();
        }
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooO0oo(@InterfaceC1993ka Canvas canvas, float f, float f2, float f3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooOO0(@InterfaceC1993ka Canvas canvas, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooOO0O(@InterfaceC1993ka Canvas canvas, float f, float f2, float f3, float f4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooOO0o(Canvas canvas, float f, float f2, float f3, float f4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooOOO(Canvas canvas, float f, float f2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooOOO0(@InterfaceC1993ka Canvas canvas, float f, float f2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.skew(f, f2);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static final void OooOOOO(@InterfaceC1993ka Canvas canvas, float f, float f2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Canvas, C1736hE> interfaceC4234oo0OO00) {
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooOOOo(Canvas canvas, float f, float f2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            interfaceC4234oo0OO00.OooOoO(canvas);
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            canvas.restoreToCount(iSave);
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
