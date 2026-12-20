package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: renamed from: com.ninja.engine.o00o0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2495o00o0OOO {
    public static final int[] OooO0OO = {android.R.attr.indeterminateDrawable, android.R.attr.progressDrawable};
    public final ProgressBar OooO00o;
    public Bitmap OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o00o0OOO$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static void OooO00o(LayerDrawable layerDrawable, LayerDrawable layerDrawable2, int i) {
            layerDrawable2.setLayerGravity(i, layerDrawable.getLayerGravity(i));
            layerDrawable2.setLayerWidth(i, layerDrawable.getLayerWidth(i));
            layerDrawable2.setLayerHeight(i, layerDrawable.getLayerHeight(i));
            layerDrawable2.setLayerInsetLeft(i, layerDrawable.getLayerInsetLeft(i));
            layerDrawable2.setLayerInsetRight(i, layerDrawable.getLayerInsetRight(i));
            layerDrawable2.setLayerInsetTop(i, layerDrawable.getLayerInsetTop(i));
            layerDrawable2.setLayerInsetBottom(i, layerDrawable.getLayerInsetBottom(i));
            layerDrawable2.setLayerInsetStart(i, layerDrawable.getLayerInsetStart(i));
            layerDrawable2.setLayerInsetEnd(i, layerDrawable.getLayerInsetEnd(i));
        }
    }

    public C2495o00o0OOO(ProgressBar progressBar) {
        this.OooO00o = progressBar;
    }

    public final Shape OooO00o() {
        return new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null);
    }

    public Bitmap OooO0O0() {
        return this.OooO0O0;
    }

    public void OooO0OO(AttributeSet attributeSet, int i) {
        Sz szOooo00O = Sz.Oooo00O(this.OooO00o.getContext(), attributeSet, OooO0OO, i, 0);
        Drawable drawableOooO = szOooo00O.OooO(0);
        if (drawableOooO != null) {
            this.OooO00o.setIndeterminateDrawable(OooO0o0(drawableOooO));
        }
        Drawable drawableOooO2 = szOooo00O.OooO(1);
        if (drawableOooO2 != null) {
            this.OooO00o.setProgressDrawable(OooO0Oo(drawableOooO2, false));
        }
        szOooo00O.Oooo0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @PH
    public Drawable OooO0Oo(Drawable drawable, boolean z) {
        if (drawable instanceof InterfaceC1674gK) {
            InterfaceC1674gK interfaceC1674gK = (InterfaceC1674gK) drawable;
            Drawable drawableOooO0O0 = interfaceC1674gK.OooO0O0();
            if (drawableOooO0O0 != null) {
                interfaceC1674gK.OooO00o(OooO0Oo(drawableOooO0O0, z));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = OooO0Oo(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    if (Build.VERSION.SDK_INT >= 23) {
                        OooO00o.OooO00o(layerDrawable, layerDrawable2, i2);
                    }
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.OooO0O0 == null) {
                    this.OooO0O0 = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(OooO00o());
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public final Drawable OooO0o0(Drawable drawable) {
        if (!(drawable instanceof AnimationDrawable)) {
            return drawable;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        AnimationDrawable animationDrawable2 = new AnimationDrawable();
        animationDrawable2.setOneShot(animationDrawable.isOneShot());
        for (int i = 0; i < numberOfFrames; i++) {
            Drawable drawableOooO0Oo = OooO0Oo(animationDrawable.getFrame(i), true);
            drawableOooO0Oo.setLevel(10000);
            animationDrawable2.addFrame(drawableOooO0Oo, animationDrawable.getDuration(i));
        }
        animationDrawable2.setLevel(10000);
        return animationDrawable2;
    }
}
