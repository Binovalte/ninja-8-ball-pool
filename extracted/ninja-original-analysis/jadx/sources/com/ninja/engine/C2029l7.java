package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.l7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2029l7 extends View implements InterfaceC4045oo0000Oo {
    public static final String o00Oo0 = "MotionLabel";
    public static final int o00Ooo = 1;
    public static final int o00o0O = 2;
    public static final int o00ooo = 3;
    public TextPaint OooOOoo;
    public float OooOo;
    public int OooOo0;
    public Path OooOo00;
    public int OooOo0O;
    public boolean OooOo0o;
    public ViewOutlineProvider OooOoO;
    public float OooOoO0;
    public RectF OooOoOO;
    public float OooOoo;
    public float OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public int Oooo;
    public Rect Oooo0;
    public float Oooo000;
    public String Oooo00O;
    public boolean Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public String Oooo0oO;
    public Layout Oooo0oo;
    public float OoooO;
    public boolean OoooO0;
    public int OoooO00;
    public float OoooO0O;
    public float OoooOO0;
    public Matrix OoooOOO;
    public Bitmap OoooOOo;
    public BitmapShader OoooOo0;
    public Matrix OoooOoO;
    public float OoooOoo;
    public float Ooooo00;
    public float Ooooo0o;
    public float OooooO0;
    public Paint OooooOO;
    public int OooooOo;
    public Paint Oooooo;
    public Rect Oooooo0;
    public float OoooooO;
    public float Ooooooo;
    public Drawable o000oOoO;
    public float o00O0O;
    public float o0OoOo0;
    public float ooOO;

    /* JADX INFO: renamed from: com.ninja.engine.l7$OooO00o */
    public class OooO00o extends ViewOutlineProvider {
        public OooO00o() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = C2029l7.this.getWidth();
            int height = C2029l7.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * C2029l7.this.OooOo) / 2.0f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.l7$OooO0O0 */
    public class OooO0O0 extends ViewOutlineProvider {
        public OooO0O0() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, C2029l7.this.getWidth(), C2029l7.this.getHeight(), C2029l7.this.OooOoO0);
        }
    }

    public C2029l7(Context context) {
        super(context);
        this.OooOOoo = new TextPaint();
        this.OooOo00 = new Path();
        this.OooOo0 = 65535;
        this.OooOo0O = 65535;
        this.OooOo0o = false;
        this.OooOo = 0.0f;
        this.OooOoO0 = Float.NaN;
        this.OooOoo0 = 48.0f;
        this.OooOoo = Float.NaN;
        this.Oooo000 = 0.0f;
        this.Oooo00O = "Hello World";
        this.Oooo00o = true;
        this.Oooo0 = new Rect();
        this.Oooo0O0 = 1;
        this.Oooo0OO = 1;
        this.Oooo0o0 = 1;
        this.Oooo0o = 1;
        this.Oooo = 8388659;
        this.OoooO00 = 0;
        this.OoooO0 = false;
        this.OoooOoo = Float.NaN;
        this.Ooooo00 = Float.NaN;
        this.Ooooo0o = 0.0f;
        this.OooooO0 = 0.0f;
        this.OooooOO = new Paint();
        this.OooooOo = 0;
        this.Ooooooo = Float.NaN;
        this.o0OoOo0 = Float.NaN;
        this.ooOO = Float.NaN;
        this.o00O0O = Float.NaN;
        OooO0oO(context, null);
    }

    private float getHorizontalOffset() {
        float f = Float.isNaN(this.OooOoo) ? 1.0f : this.OooOoo0 / this.OooOoo;
        TextPaint textPaint = this.OooOOoo;
        String str = this.Oooo00O;
        return (((((Float.isNaN(this.OoooO) ? getMeasuredWidth() : this.OoooO) - getPaddingLeft()) - getPaddingRight()) - (f * textPaint.measureText(str, 0, str.length()))) * (this.Ooooo0o + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f = Float.isNaN(this.OooOoo) ? 1.0f : this.OooOoo0 / this.OooOoo;
        Paint.FontMetrics fontMetrics = this.OooOOoo.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.OoooOO0) ? getMeasuredHeight() : this.OoooOO0) - getPaddingTop()) - getPaddingBottom();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        return (((measuredHeight - ((f2 - f3) * f)) * (1.0f - this.OooooO0)) / 2.0f) - (f * f3);
    }

    private void setUpTheme(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C5554yj.OooO0O0.o00000OO, typedValue, true);
        TextPaint textPaint = this.OooOOoo;
        int i = typedValue.data;
        this.OooOo0 = i;
        textPaint.setColor(i);
    }

    public void OooO() {
        this.Oooo0O0 = getPaddingLeft();
        this.Oooo0OO = getPaddingRight();
        this.Oooo0o0 = getPaddingTop();
        this.Oooo0o = getPaddingBottom();
        OooO0oo(this.Oooo0oO, this.OooOooo, this.OooOooO);
        this.OooOOoo.setColor(this.OooOo0);
        this.OooOOoo.setStrokeWidth(this.Oooo000);
        this.OooOOoo.setStyle(Paint.Style.FILL_AND_STROKE);
        this.OooOOoo.setFlags(128);
        setTextSize(this.OooOoo0);
        this.OooOOoo.setAntiAlias(true);
    }

    @Override // com.ninja.engine.InterfaceC4045oo0000Oo
    public void OooO00o(float f, float f2, float f3, float f4) {
        int i = (int) (f + 0.5f);
        this.OoooO0O = f - i;
        int i2 = (int) (f3 + 0.5f);
        int i3 = i2 - i;
        int i4 = (int) (f4 + 0.5f);
        int i5 = (int) (0.5f + f2);
        int i6 = i4 - i5;
        float f5 = f3 - f;
        this.OoooO = f5;
        float f6 = f4 - f2;
        this.OoooOO0 = f6;
        OooO0Oo(f, f2, f3, f4);
        if (getMeasuredHeight() != i6 || getMeasuredWidth() != i3) {
            measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
        }
        super.layout(i, i5, i2, i4);
        if (this.OoooO0) {
            if (this.Oooooo0 == null) {
                this.Oooooo = new Paint();
                this.Oooooo0 = new Rect();
                this.Oooooo.set(this.OooOOoo);
                this.OoooooO = this.Oooooo.getTextSize();
            }
            this.OoooO = f5;
            this.OoooOO0 = f6;
            Paint paint = this.Oooooo;
            String str = this.Oooo00O;
            paint.getTextBounds(str, 0, str.length(), this.Oooooo0);
            int iWidth = this.Oooooo0.width();
            float fHeight = this.Oooooo0.height() * 1.3f;
            float f7 = (f5 - this.Oooo0OO) - this.Oooo0O0;
            float f8 = (f6 - this.Oooo0o) - this.Oooo0o0;
            float f9 = iWidth;
            if (f9 * f8 > fHeight * f7) {
                this.OooOOoo.setTextSize((this.OoooooO * f7) / f9);
            } else {
                this.OooOOoo.setTextSize((this.OoooooO * f8) / fHeight);
            }
            if (this.OooOo0o || !Float.isNaN(this.OooOoo)) {
                OooO0o(Float.isNaN(this.OooOoo) ? 1.0f : this.OooOoo0 / this.OooOoo);
            }
        }
    }

    public final void OooO0Oo(float f, float f2, float f3, float f4) {
        if (this.OoooOoO == null) {
            return;
        }
        this.OoooO = f3 - f;
        this.OoooOO0 = f4 - f2;
        OooOO0O();
    }

    public void OooO0o(float f) {
        if (this.OooOo0o || f != 1.0f) {
            this.OooOo00.reset();
            String str = this.Oooo00O;
            int length = str.length();
            this.OooOOoo.getTextBounds(str, 0, length, this.Oooo0);
            this.OooOOoo.getTextPath(str, 0, length, 0.0f, 0.0f, this.OooOo00);
            if (f != 1.0f) {
                StringBuilder sb = new StringBuilder();
                sb.append(C3441oO0ooO0o.OooO0o());
                sb.append(" scale ");
                sb.append(f);
                Matrix matrix = new Matrix();
                matrix.postScale(f, f);
                this.OooOo00.transform(matrix);
            }
            Rect rect = this.Oooo0;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.Oooo00o = false;
        }
    }

    public Bitmap OooO0o0(Bitmap bitmap, int i) {
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i2 = 0; i2 < i && width >= 32 && height >= 32; i2++) {
            width /= 2;
            height /= 2;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
        }
        return bitmapCreateScaledBitmap;
    }

    public final void OooO0oO(Context context, AttributeSet attributeSet) {
        setUpTheme(context);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOOooO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo0OO) {
                    setText(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo0o) {
                    this.Oooo0oO = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOo0) {
                    this.OooOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.OooOoo);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOOooo) {
                    this.OooOoo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.OooOoo0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo00O) {
                    this.OooOooO = typedArrayObtainStyledAttributes.getInt(index, this.OooOooO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo00) {
                    this.OooOooo = typedArrayObtainStyledAttributes.getInt(index, this.OooOooo);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo0) {
                    this.OooOo0 = typedArrayObtainStyledAttributes.getColor(index, this.OooOo0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoO0) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.OooOoO0);
                    this.OooOoO0 = dimension;
                    setRound(dimension);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoO0o) {
                    float f = typedArrayObtainStyledAttributes.getFloat(index, this.OooOo);
                    this.OooOo = f;
                    setRoundPercent(f);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo0O) {
                    setGravity(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOo) {
                    this.OoooO00 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else {
                    if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOo) {
                        this.OooOo0O = typedArrayObtainStyledAttributes.getInt(index, this.OooOo0O);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOoO) {
                        this.Oooo000 = typedArrayObtainStyledAttributes.getDimension(index, this.Oooo000);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoO) {
                        this.o000oOoO = typedArrayObtainStyledAttributes.getDrawable(index);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOO0) {
                        this.Ooooooo = typedArrayObtainStyledAttributes.getFloat(index, this.Ooooooo);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOO) {
                        this.o0OoOo0 = typedArrayObtainStyledAttributes.getFloat(index, this.o0OoOo0);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoo0) {
                        this.Ooooo0o = typedArrayObtainStyledAttributes.getFloat(index, this.Ooooo0o);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoo0O) {
                        this.OooooO0 = typedArrayObtainStyledAttributes.getFloat(index, this.OooooO0);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOOO) {
                        this.o00O0O = typedArrayObtainStyledAttributes.getFloat(index, this.o00O0O);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOoOOo) {
                        this.ooOO = typedArrayObtainStyledAttributes.getFloat(index, this.ooOO);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOooOo) {
                        this.OoooOoo = typedArrayObtainStyledAttributes.getDimension(index, this.OoooOoo);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOooo0) {
                        this.Ooooo00 = typedArrayObtainStyledAttributes.getDimension(index, this.Ooooo00);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOooO) {
                        this.OooooOo = typedArrayObtainStyledAttributes.getInt(index, this.OooooOo);
                    }
                    this.OooOo0o = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        OooOO0();
        OooO();
    }

    public final void OooO0oo(String str, int i, int i2) {
        Typeface typefaceCreate;
        if (str != null) {
            typefaceCreate = Typeface.create(str, i2);
            if (typefaceCreate != null) {
                setTypeface(typefaceCreate);
                return;
            }
        } else {
            typefaceCreate = null;
        }
        if (i == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (i == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (i == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (i2 <= 0) {
            this.OooOOoo.setFakeBoldText(false);
            this.OooOOoo.setTextSkewX(0.0f);
            setTypeface(typefaceCreate);
        } else {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(i2) : Typeface.create(typefaceCreate, i2);
            setTypeface(typefaceDefaultFromStyle);
            int i3 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i2;
            this.OooOOoo.setFakeBoldText((i3 & 1) != 0);
            this.OooOOoo.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public final void OooOO0() {
        if (this.o000oOoO != null) {
            this.OoooOoO = new Matrix();
            int intrinsicWidth = this.o000oOoO.getIntrinsicWidth();
            int intrinsicHeight = this.o000oOoO.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.Ooooo00) ? 128 : (int) this.Ooooo00;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.OoooOoo) ? 128 : (int) this.OoooOoo;
            }
            if (this.OooooOo != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.OoooOOo = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.OoooOOo);
            this.o000oOoO.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.o000oOoO.setFilterBitmap(true);
            this.o000oOoO.draw(canvas);
            if (this.OooooOo != 0) {
                this.OoooOOo = OooO0o0(this.OoooOOo, 4);
            }
            Bitmap bitmap = this.OoooOOo;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.OoooOo0 = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public final void OooOO0O() {
        float f = Float.isNaN(this.Ooooooo) ? 0.0f : this.Ooooooo;
        float f2 = Float.isNaN(this.o0OoOo0) ? 0.0f : this.o0OoOo0;
        float f3 = Float.isNaN(this.ooOO) ? 1.0f : this.ooOO;
        float f4 = Float.isNaN(this.o00O0O) ? 0.0f : this.o00O0O;
        this.OoooOoO.reset();
        float width = this.OoooOOo.getWidth();
        float height = this.OoooOOo.getHeight();
        float f5 = Float.isNaN(this.Ooooo00) ? this.OoooO : this.Ooooo00;
        float f6 = Float.isNaN(this.OoooOoo) ? this.OoooOO0 : this.OoooOoo;
        float f7 = f3 * (width * f6 < height * f5 ? f5 / width : f6 / height);
        this.OoooOoO.postScale(f7, f7);
        float f8 = width * f7;
        float f9 = f5 - f8;
        float f10 = f7 * height;
        float f11 = f6 - f10;
        if (!Float.isNaN(this.OoooOoo)) {
            f11 = this.OoooOoo / 2.0f;
        }
        if (!Float.isNaN(this.Ooooo00)) {
            f9 = this.Ooooo00 / 2.0f;
        }
        this.OoooOoO.postTranslate((((f * f9) + f5) - f8) * 0.5f, (((f2 * f11) + f6) - f10) * 0.5f);
        this.OoooOoO.postRotate(f4, f5 / 2.0f, f6 / 2.0f);
        this.OoooOo0.setLocalMatrix(this.OoooOoO);
    }

    public float getRound() {
        return this.OooOoO0;
    }

    public float getRoundPercent() {
        return this.OooOo;
    }

    public float getScaleFromTextSize() {
        return this.OooOoo;
    }

    public float getTextBackgroundPanX() {
        return this.Ooooooo;
    }

    public float getTextBackgroundPanY() {
        return this.o0OoOo0;
    }

    public float getTextBackgroundRotate() {
        return this.o00O0O;
    }

    public float getTextBackgroundZoom() {
        return this.ooOO;
    }

    public int getTextOutlineColor() {
        return this.OooOo0O;
    }

    public float getTextPanX() {
        return this.Ooooo0o;
    }

    public float getTextPanY() {
        return this.OooooO0;
    }

    public float getTextureHeight() {
        return this.OoooOoo;
    }

    public float getTextureWidth() {
        return this.Ooooo00;
    }

    public Typeface getTypeface() {
        return this.OooOOoo.getTypeface();
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        boolean zIsNaN = Float.isNaN(this.OooOoo);
        float f = zIsNaN ? 1.0f : this.OooOoo0 / this.OooOoo;
        this.OoooO = i3 - i;
        this.OoooOO0 = i4 - i2;
        if (this.OoooO0) {
            if (this.Oooooo0 == null) {
                this.Oooooo = new Paint();
                this.Oooooo0 = new Rect();
                this.Oooooo.set(this.OooOOoo);
                this.OoooooO = this.Oooooo.getTextSize();
            }
            Paint paint = this.Oooooo;
            String str = this.Oooo00O;
            paint.getTextBounds(str, 0, str.length(), this.Oooooo0);
            int iWidth = this.Oooooo0.width();
            int iHeight = (int) (this.Oooooo0.height() * 1.3f);
            float f2 = (this.OoooO - this.Oooo0OO) - this.Oooo0O0;
            float f3 = (this.OoooOO0 - this.Oooo0o) - this.Oooo0o0;
            if (zIsNaN) {
                float f4 = iWidth;
                float f5 = iHeight;
                if (f4 * f3 > f5 * f2) {
                    this.OooOOoo.setTextSize((this.OoooooO * f2) / f4);
                } else {
                    this.OooOOoo.setTextSize((this.OoooooO * f3) / f5);
                }
            } else {
                float f6 = iWidth;
                float f7 = iHeight;
                f = f6 * f3 > f7 * f2 ? f2 / f6 : f3 / f7;
            }
        }
        if (this.OooOo0o || !zIsNaN) {
            OooO0Oo(i, i2, i3, i4);
            OooO0o(f);
        }
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        float f = Float.isNaN(this.OooOoo) ? 1.0f : this.OooOoo0 / this.OooOoo;
        super.onDraw(canvas);
        if (!this.OooOo0o && f == 1.0f) {
            canvas.drawText(this.Oooo00O, this.OoooO0O + this.Oooo0O0 + getHorizontalOffset(), this.Oooo0o0 + getVerticalOffset(), this.OooOOoo);
            return;
        }
        if (this.Oooo00o) {
            OooO0o(f);
        }
        if (this.OoooOOO == null) {
            this.OoooOOO = new Matrix();
        }
        if (!this.OooOo0o) {
            float horizontalOffset = this.Oooo0O0 + getHorizontalOffset();
            float verticalOffset = this.Oooo0o0 + getVerticalOffset();
            this.OoooOOO.reset();
            this.OoooOOO.preTranslate(horizontalOffset, verticalOffset);
            this.OooOo00.transform(this.OoooOOO);
            this.OooOOoo.setColor(this.OooOo0);
            this.OooOOoo.setStyle(Paint.Style.FILL_AND_STROKE);
            this.OooOOoo.setStrokeWidth(this.Oooo000);
            canvas.drawPath(this.OooOo00, this.OooOOoo);
            this.OoooOOO.reset();
            this.OoooOOO.preTranslate(-horizontalOffset, -verticalOffset);
            this.OooOo00.transform(this.OoooOOO);
            return;
        }
        this.OooooOO.set(this.OooOOoo);
        this.OoooOOO.reset();
        float horizontalOffset2 = this.Oooo0O0 + getHorizontalOffset();
        float verticalOffset2 = this.Oooo0o0 + getVerticalOffset();
        this.OoooOOO.postTranslate(horizontalOffset2, verticalOffset2);
        this.OoooOOO.preScale(f, f);
        this.OooOo00.transform(this.OoooOOO);
        if (this.OoooOo0 != null) {
            this.OooOOoo.setFilterBitmap(true);
            this.OooOOoo.setShader(this.OoooOo0);
        } else {
            this.OooOOoo.setColor(this.OooOo0);
        }
        this.OooOOoo.setStyle(Paint.Style.FILL);
        this.OooOOoo.setStrokeWidth(this.Oooo000);
        canvas.drawPath(this.OooOo00, this.OooOOoo);
        if (this.OoooOo0 != null) {
            this.OooOOoo.setShader(null);
        }
        this.OooOOoo.setColor(this.OooOo0O);
        this.OooOOoo.setStyle(Paint.Style.STROKE);
        this.OooOOoo.setStrokeWidth(this.Oooo000);
        canvas.drawPath(this.OooOo00, this.OooOOoo);
        this.OoooOOO.reset();
        this.OoooOOO.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.OooOo00.transform(this.OoooOOO);
        this.OooOOoo.set(this.OooooOO);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.OoooO0 = false;
        this.Oooo0O0 = getPaddingLeft();
        this.Oooo0OO = getPaddingRight();
        this.Oooo0o0 = getPaddingTop();
        this.Oooo0o = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.OooOOoo;
            String str = this.Oooo00O;
            textPaint.getTextBounds(str, 0, str.length(), this.Oooo0);
            if (mode != 1073741824) {
                size = (int) (this.Oooo0.width() + 0.99999f);
            }
            size += this.Oooo0O0 + this.Oooo0OO;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.OooOOoo.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.Oooo0o0 + this.Oooo0o + fontMetricsInt;
            }
        } else if (this.OoooO00 != 0) {
            this.OoooO0 = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i) {
        if ((i & C4373oo0oo0oo.OooO0Oo) == 0) {
            i |= C4373oo0oo0oo.OooO0O0;
        }
        if ((i & C2517o00oO00O.OooOOOO) == 0) {
            i |= 48;
        }
        if (i != this.Oooo) {
            invalidate();
        }
        this.Oooo = i;
        int i2 = i & C2517o00oO00O.OooOOOO;
        if (i2 == 48) {
            this.OooooO0 = -1.0f;
        } else if (i2 != 80) {
            this.OooooO0 = 0.0f;
        } else {
            this.OooooO0 = 1.0f;
        }
        int i3 = i & C4373oo0oo0oo.OooO0Oo;
        if (i3 != 3) {
            if (i3 != 5) {
                if (i3 != 8388611) {
                    if (i3 != 8388613) {
                        this.Ooooo0o = 0.0f;
                        return;
                    }
                }
            }
            this.Ooooo0o = 1.0f;
            return;
        }
        this.Ooooo0o = -1.0f;
    }

    @InterfaceC1300am(21)
    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.OooOoO0 = f;
            float f2 = this.OooOo;
            this.OooOo = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.OooOoO0 != f;
        this.OooOoO0 = f;
        if (f != 0.0f) {
            if (this.OooOo00 == null) {
                this.OooOo00 = new Path();
            }
            if (this.OooOoOO == null) {
                this.OooOoOO = new RectF();
            }
            if (this.OooOoO == null) {
                OooO0O0 oooO0O0 = new OooO0O0();
                this.OooOoO = oooO0O0;
                setOutlineProvider(oooO0O0);
            }
            setClipToOutline(true);
            this.OooOoOO.set(0.0f, 0.0f, getWidth(), getHeight());
            this.OooOo00.reset();
            Path path = this.OooOo00;
            RectF rectF = this.OooOoOO;
            float f3 = this.OooOoO0;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    @InterfaceC1300am(21)
    public void setRoundPercent(float f) {
        boolean z = this.OooOo != f;
        this.OooOo = f;
        if (f != 0.0f) {
            if (this.OooOo00 == null) {
                this.OooOo00 = new Path();
            }
            if (this.OooOoOO == null) {
                this.OooOoOO = new RectF();
            }
            if (this.OooOoO == null) {
                OooO00o oooO00o = new OooO00o();
                this.OooOoO = oooO00o;
                setOutlineProvider(oooO00o);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.OooOo) / 2.0f;
            this.OooOoOO.set(0.0f, 0.0f, width, height);
            this.OooOo00.reset();
            this.OooOo00.addRoundRect(this.OooOoOO, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.OooOoo = f;
    }

    public void setText(CharSequence charSequence) {
        this.Oooo00O = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.Ooooooo = f;
        OooOO0O();
        invalidate();
    }

    public void setTextBackgroundPanY(float f) {
        this.o0OoOo0 = f;
        OooOO0O();
        invalidate();
    }

    public void setTextBackgroundRotate(float f) {
        this.o00O0O = f;
        OooOO0O();
        invalidate();
    }

    public void setTextBackgroundZoom(float f) {
        this.ooOO = f;
        OooOO0O();
        invalidate();
    }

    public void setTextFillColor(int i) {
        this.OooOo0 = i;
        invalidate();
    }

    public void setTextOutlineColor(int i) {
        this.OooOo0O = i;
        this.OooOo0o = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.Oooo000 = f;
        this.OooOo0o = true;
        if (Float.isNaN(f)) {
            this.Oooo000 = 1.0f;
            this.OooOo0o = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.Ooooo0o = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.OooooO0 = f;
        invalidate();
    }

    public void setTextSize(float f) {
        this.OooOoo0 = f;
        TextPaint textPaint = this.OooOOoo;
        if (!Float.isNaN(this.OooOoo)) {
            f = this.OooOoo;
        }
        textPaint.setTextSize(f);
        OooO0o(Float.isNaN(this.OooOoo) ? 1.0f : this.OooOoo0 / this.OooOoo);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f) {
        this.OoooOoo = f;
        OooOO0O();
        invalidate();
    }

    public void setTextureWidth(float f) {
        this.Ooooo00 = f;
        OooOO0O();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (Objects.equals(this.OooOOoo.getTypeface(), typeface)) {
            return;
        }
        this.OooOOoo.setTypeface(typeface);
        if (this.Oooo0oo != null) {
            this.Oooo0oo = null;
            requestLayout();
            invalidate();
        }
    }

    public C2029l7(Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new TextPaint();
        this.OooOo00 = new Path();
        this.OooOo0 = 65535;
        this.OooOo0O = 65535;
        this.OooOo0o = false;
        this.OooOo = 0.0f;
        this.OooOoO0 = Float.NaN;
        this.OooOoo0 = 48.0f;
        this.OooOoo = Float.NaN;
        this.Oooo000 = 0.0f;
        this.Oooo00O = "Hello World";
        this.Oooo00o = true;
        this.Oooo0 = new Rect();
        this.Oooo0O0 = 1;
        this.Oooo0OO = 1;
        this.Oooo0o0 = 1;
        this.Oooo0o = 1;
        this.Oooo = 8388659;
        this.OoooO00 = 0;
        this.OoooO0 = false;
        this.OoooOoo = Float.NaN;
        this.Ooooo00 = Float.NaN;
        this.Ooooo0o = 0.0f;
        this.OooooO0 = 0.0f;
        this.OooooOO = new Paint();
        this.OooooOo = 0;
        this.Ooooooo = Float.NaN;
        this.o0OoOo0 = Float.NaN;
        this.ooOO = Float.NaN;
        this.o00O0O = Float.NaN;
        OooO0oO(context, attributeSet);
    }

    public C2029l7(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new TextPaint();
        this.OooOo00 = new Path();
        this.OooOo0 = 65535;
        this.OooOo0O = 65535;
        this.OooOo0o = false;
        this.OooOo = 0.0f;
        this.OooOoO0 = Float.NaN;
        this.OooOoo0 = 48.0f;
        this.OooOoo = Float.NaN;
        this.Oooo000 = 0.0f;
        this.Oooo00O = "Hello World";
        this.Oooo00o = true;
        this.Oooo0 = new Rect();
        this.Oooo0O0 = 1;
        this.Oooo0OO = 1;
        this.Oooo0o0 = 1;
        this.Oooo0o = 1;
        this.Oooo = 8388659;
        this.OoooO00 = 0;
        this.OoooO0 = false;
        this.OoooOoo = Float.NaN;
        this.Ooooo00 = Float.NaN;
        this.Ooooo0o = 0.0f;
        this.OooooO0 = 0.0f;
        this.OooooOO = new Paint();
        this.OooooOo = 0;
        this.Ooooooo = Float.NaN;
        this.o0OoOo0 = Float.NaN;
        this.ooOO = Float.NaN;
        this.o00O0O = Float.NaN;
        OooO0oO(context, attributeSet);
    }
}
