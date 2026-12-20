package com.ninja.engine;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4590ooOOoo0 extends Property<ImageView, Matrix> {
    public final Matrix OooO00o;

    public C4590ooOOoo0() {
        super(Matrix.class, "imageMatrixProperty");
        this.OooO00o = new Matrix();
    }

    @Override // android.util.Property
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Matrix get(@InterfaceC1485da ImageView imageView) {
        this.OooO00o.set(imageView.getImageMatrix());
        return this.OooO00o;
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public void set(@InterfaceC1485da ImageView imageView, @InterfaceC1485da Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
