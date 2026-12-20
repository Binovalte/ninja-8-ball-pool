package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1928jr {
    public static final int OooO0O0 = 1048576;
    public static final String OooO0OO = "sharedElement:snapshot:bitmap";
    public static final String OooO0Oo = "sharedElement:snapshot:imageScaleType";
    public static final String OooO0o0 = "sharedElement:snapshot:imageMatrix";
    public Matrix OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.jr$OooO00o */
    public interface OooO00o {
        void OooO00o();
    }

    public static Bitmap OooO00o(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        float fMin = Math.min(1.0f, 1048576.0f / (intrinsicWidth * intrinsicHeight));
        if ((drawable instanceof BitmapDrawable) && fMin == 1.0f) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int i = (int) (intrinsicWidth * fMin);
        int i2 = (int) (intrinsicHeight * fMin);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect bounds = drawable.getBounds();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(canvas);
        drawable.setBounds(i3, i4, i5, i6);
        return bitmapCreateBitmap;
    }

    public Parcelable OooO0O0(View view, Matrix matrix, RectF rectF) {
        Bitmap bitmapOooO00o;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Drawable drawable = imageView.getDrawable();
            Drawable background = imageView.getBackground();
            if (drawable != null && background == null && (bitmapOooO00o = OooO00o(drawable)) != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(OooO0OO, bitmapOooO00o);
                bundle.putString(OooO0Oo, imageView.getScaleType().toString());
                if (imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
                    float[] fArr = new float[9];
                    imageView.getImageMatrix().getValues(fArr);
                    bundle.putFloatArray(OooO0o0, fArr);
                }
                return bundle;
            }
        }
        int iRound = Math.round(rectF.width());
        int iRound2 = Math.round(rectF.height());
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
        int i = (int) (iRound * fMin);
        int i2 = (int) (iRound2 * fMin);
        if (this.OooO00o == null) {
            this.OooO00o = new Matrix();
        }
        this.OooO00o.set(matrix);
        this.OooO00o.postTranslate(-rectF.left, -rectF.top);
        this.OooO00o.postScale(fMin, fMin);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.concat(this.OooO00o);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public View OooO0OO(Context context, Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            if (!(parcelable instanceof Bitmap)) {
                return null;
            }
            ImageView imageView = new ImageView(context);
            imageView.setImageBitmap((Bitmap) parcelable);
            return imageView;
        }
        Bundle bundle = (Bundle) parcelable;
        Bitmap bitmap = (Bitmap) bundle.getParcelable(OooO0OO);
        if (bitmap == null) {
            return null;
        }
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageBitmap(bitmap);
        imageView2.setScaleType(ImageView.ScaleType.valueOf(bundle.getString(OooO0Oo)));
        if (imageView2.getScaleType() != ImageView.ScaleType.MATRIX) {
            return imageView2;
        }
        float[] floatArray = bundle.getFloatArray(OooO0o0);
        Matrix matrix = new Matrix();
        matrix.setValues(floatArray);
        imageView2.setImageMatrix(matrix);
        return imageView2;
    }

    public void OooO0oo(List<String> list, List<View> list2, OooO00o oooO00o) {
        oooO00o.OooO00o();
    }

    public void OooO0o0(List<View> list) {
    }

    public void OooO0Oo(List<String> list, Map<String, View> map) {
    }

    public void OooO0o(List<String> list, List<View> list2, List<View> list3) {
    }

    public void OooO0oO(List<String> list, List<View> list2, List<View> list3) {
    }
}
