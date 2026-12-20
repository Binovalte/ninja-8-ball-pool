package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.vA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5336vA {
    public static final int Oooo = 3;
    public static final int Oooo0 = 1000;
    public static final String Oooo00O = "TouchResponse";
    public static final boolean Oooo00o = false;
    public static final float Oooo0O0 = 1.0E-7f;
    public static final int Oooo0o = 0;
    public static final int Oooo0oO = 1;
    public static final int Oooo0oo = 2;
    public static final int OoooO = 1;
    public static final int OoooO0 = 5;
    public static final int OoooO00 = 4;
    public static final int OoooO0O = 0;
    public static final int OoooOO0 = 2;
    public static final int OoooOOO = 4;
    public static final int OoooOOo = 5;
    public static final int OoooOo0 = 6;
    public static final int OoooOoO = 1;
    public static final int OoooOoo = 2;
    public static final int Ooooo00 = 4;
    public static final int Ooooo0o = 0;
    public static final int OooooO0 = 1;
    public static final int o000oOoO = 3;
    public float OooO;
    public int OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public int OooOO0O;
    public boolean OooOO0o;
    public float OooOOO;
    public float OooOOO0;
    public boolean OooOOOO;
    public float[] OooOOOo;
    public float OooOOo;
    public int[] OooOOo0;
    public float OooOOoo;
    public float OooOo;
    public float OooOo0;
    public final C2092m7 OooOo00;
    public float OooOo0O;
    public boolean OooOo0o;
    public float OooOoO;
    public int OooOoO0;
    public float OooOoOO;
    public float OooOoo;
    public float OooOoo0;
    public float OooOooO;
    public int OooOooo;
    public int Oooo000;
    public static final float[][] Oooo0OO = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    public static final float[][] Oooo0o0 = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: com.ninja.engine.vA$OooO00o */
    public class OooO00o implements View.OnTouchListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    public C5336vA(Context context, C2092m7 c2092m7, XmlPullParser xmlPullParser) {
        this.OooO00o = 0;
        this.OooO0O0 = 0;
        this.OooO0OO = 0;
        this.OooO0Oo = -1;
        this.OooO0o0 = -1;
        this.OooO0o = -1;
        this.OooO0oO = 0.5f;
        this.OooO0oo = 0.5f;
        this.OooO = 0.5f;
        this.OooOO0 = 0.5f;
        this.OooOO0O = -1;
        this.OooOO0o = false;
        this.OooOOO0 = 0.0f;
        this.OooOOO = 1.0f;
        this.OooOOOO = false;
        this.OooOOOo = new float[2];
        this.OooOOo0 = new int[2];
        this.OooOo0 = 4.0f;
        this.OooOo0O = 1.2f;
        this.OooOo0o = true;
        this.OooOo = 1.0f;
        this.OooOoO0 = 0;
        this.OooOoO = 10.0f;
        this.OooOoOO = 10.0f;
        this.OooOoo0 = 1.0f;
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        this.OooOooo = 0;
        this.Oooo000 = 0;
        this.OooOo00 = c2092m7;
        OooO0OO(context, Xml.asAttributeSet(xmlPullParser));
    }

    public float OooO() {
        return this.OooOo0O;
    }

    public float OooO00o(float f, float f2) {
        return (f * this.OooOOO0) + (f2 * this.OooOOO);
    }

    public final void OooO0O0(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0oo) {
                this.OooO0Oo = typedArray.getResourceId(index, this.OooO0Oo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0ooO) {
                int i2 = typedArray.getInt(index, this.OooO00o);
                this.OooO00o = i2;
                float[] fArr = Oooo0OO[i2];
                this.OooO0oo = fArr[0];
                this.OooO0oO = fArr[1];
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0OO0) {
                int i3 = typedArray.getInt(index, this.OooO0O0);
                this.OooO0O0 = i3;
                float[][] fArr2 = Oooo0o0;
                if (i3 < fArr2.length) {
                    float[] fArr3 = fArr2[i3];
                    this.OooOOO0 = fArr3[0];
                    this.OooOOO = fArr3[1];
                } else {
                    this.OooOOO = Float.NaN;
                    this.OooOOO0 = Float.NaN;
                    this.OooOO0o = true;
                }
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0OoO) {
                this.OooOo0 = typedArray.getFloat(index, this.OooOo0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0Oo) {
                this.OooOo0O = typedArray.getFloat(index, this.OooOo0O);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0Ooo) {
                this.OooOo0o = typedArray.getBoolean(index, this.OooOo0o);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0OO) {
                this.OooOo = typedArray.getFloat(index, this.OooOo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0OOO) {
                this.OooOoO = typedArray.getFloat(index, this.OooOoO);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0ooo) {
                this.OooO0o0 = typedArray.getResourceId(index, this.OooO0o0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0o0) {
                this.OooO0OO = typedArray.getInt(index, this.OooO0OO);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0o00) {
                this.OooOoO0 = typedArray.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0OOo) {
                this.OooO0o = typedArray.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0o0O) {
                this.OooOO0O = typedArray.getResourceId(index, this.OooOO0O);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0oO0) {
                this.OooOoOO = typedArray.getFloat(index, this.OooOoOO);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0oO) {
                this.OooOoo0 = typedArray.getFloat(index, this.OooOoo0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0oOo) {
                this.OooOoo = typedArray.getFloat(index, this.OooOoo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0oo0) {
                this.OooOooO = typedArray.getFloat(index, this.OooOooO);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0o0o) {
                this.OooOooo = typedArray.getInt(index, this.OooOooo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0O) {
                this.Oooo000 = typedArray.getInt(index, this.Oooo000);
            }
        }
    }

    public final void OooO0OO(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0o);
        OooO0O0(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int OooO0Oo() {
        return this.OooO0Oo;
    }

    public int OooO0o() {
        return this.OooOoO0;
    }

    public int OooO0o0() {
        return this.Oooo000;
    }

    public RectF OooO0oO(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i = this.OooO0o;
        if (i == -1 || (viewFindViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public int OooO0oo() {
        return this.OooO0o;
    }

    public float OooOO0() {
        return this.OooOo0;
    }

    public boolean OooOO0O() {
        return this.OooOo0o;
    }

    public float OooOO0o(float f, float f2) {
        this.OooOo00.o000000O(this.OooO0Oo, this.OooOo00.getProgress(), this.OooO0oo, this.OooO0oO, this.OooOOOo);
        float f3 = this.OooOOO0;
        if (f3 != 0.0f) {
            float[] fArr = this.OooOOOo;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * f3) / fArr[0];
        }
        float[] fArr2 = this.OooOOOo;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.OooOOO) / fArr2[1];
    }

    public float OooOOO() {
        return this.OooOoOO;
    }

    public int OooOOO0() {
        return this.OooOooo;
    }

    public float OooOOOO() {
        return this.OooOoo0;
    }

    public float OooOOOo() {
        return this.OooOoo;
    }

    public RectF OooOOo(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i = this.OooO0o0;
        if (i == -1 || (viewFindViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public float OooOOo0() {
        return this.OooOooO;
    }

    public int OooOOoo() {
        return this.OooO0o0;
    }

    public void OooOo(float f, float f2) {
        int i;
        this.OooOOOO = false;
        float progress = this.OooOo00.getProgress();
        this.OooOo00.o000000O(this.OooO0Oo, progress, this.OooO0oo, this.OooO0oO, this.OooOOOo);
        float f3 = this.OooOOO0;
        float[] fArr = this.OooOOOo;
        float f4 = f3 != 0.0f ? (f * f3) / fArr[0] : (f2 * this.OooOOO) / fArr[1];
        if (!Float.isNaN(f4)) {
            progress += f4 / 3.0f;
        }
        if (progress == 0.0f || progress == 1.0f || (i = this.OooO0OO) == 3) {
            return;
        }
        this.OooOo00.o0000o0O(i, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f4);
    }

    public void OooOo0(MotionEvent motionEvent, C2092m7.InterfaceC2096OooO0oo interfaceC2096OooO0oo, int i, C5002q7 c5002q7) {
        int i2;
        if (this.OooOO0o) {
            OooOo0O(motionEvent, interfaceC2096OooO0oo, i, c5002q7);
            return;
        }
        interfaceC2096OooO0oo.OooO0o0(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.OooOOo = motionEvent.getRawX();
            this.OooOOoo = motionEvent.getRawY();
            this.OooOOOO = false;
            return;
        }
        if (action == 1) {
            this.OooOOOO = false;
            interfaceC2096OooO0oo.OooO0oo(1000);
            float fOooO0oO = interfaceC2096OooO0oo.OooO0oO();
            float fOooO0o = interfaceC2096OooO0oo.OooO0o();
            float progress = this.OooOo00.getProgress();
            int i3 = this.OooO0Oo;
            if (i3 != -1) {
                this.OooOo00.o000000O(i3, progress, this.OooO0oo, this.OooO0oO, this.OooOOOo);
            } else {
                float fMin = Math.min(this.OooOo00.getWidth(), this.OooOo00.getHeight());
                float[] fArr = this.OooOOOo;
                fArr[1] = this.OooOOO * fMin;
                fArr[0] = fMin * this.OooOOO0;
            }
            float f = this.OooOOO0;
            float[] fArr2 = this.OooOOOo;
            float fAbs = f != 0.0f ? fOooO0oO / fArr2[0] : fOooO0o / fArr2[1];
            float f2 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + progress : progress;
            if (f2 != 0.0f && f2 != 1.0f && (i2 = this.OooO0OO) != 3) {
                float f3 = ((double) f2) < 0.5d ? 0.0f : 1.0f;
                if (i2 == 6) {
                    if (progress + fAbs < 0.0f) {
                        fAbs = Math.abs(fAbs);
                    }
                    f3 = 1.0f;
                }
                if (this.OooO0OO == 7) {
                    if (progress + fAbs > 1.0f) {
                        fAbs = -Math.abs(fAbs);
                    }
                    f3 = 0.0f;
                }
                this.OooOo00.o0000o0O(this.OooO0OO, f3, fAbs);
                if (0.0f < progress && 1.0f > progress) {
                    return;
                }
            } else if (0.0f < f2 && 1.0f > f2) {
                return;
            }
            this.OooOo00.setState(C2092m7.EnumC2097OooOO0o.FINISHED);
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.OooOOoo;
        float rawX = motionEvent.getRawX() - this.OooOOo;
        if (Math.abs((this.OooOOO0 * rawX) + (this.OooOOO * rawY)) > this.OooOoO || this.OooOOOO) {
            float progress2 = this.OooOo00.getProgress();
            if (!this.OooOOOO) {
                this.OooOOOO = true;
                this.OooOo00.setProgress(progress2);
            }
            int i4 = this.OooO0Oo;
            if (i4 != -1) {
                this.OooOo00.o000000O(i4, progress2, this.OooO0oo, this.OooO0oO, this.OooOOOo);
            } else {
                float fMin2 = Math.min(this.OooOo00.getWidth(), this.OooOo00.getHeight());
                float[] fArr3 = this.OooOOOo;
                fArr3[1] = this.OooOOO * fMin2;
                fArr3[0] = fMin2 * this.OooOOO0;
            }
            float f4 = this.OooOOO0;
            float[] fArr4 = this.OooOOOo;
            if (Math.abs(((f4 * fArr4[0]) + (this.OooOOO * fArr4[1])) * this.OooOo) < 0.01d) {
                float[] fArr5 = this.OooOOOo;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float fMax = Math.max(Math.min(progress2 + (this.OooOOO0 != 0.0f ? rawX / this.OooOOOo[0] : rawY / this.OooOOOo[1]), 1.0f), 0.0f);
            if (this.OooO0OO == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.OooO0OO == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float progress3 = this.OooOo00.getProgress();
            if (fMax != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.OooOo00.o0OOO0o(progress3 == 0.0f);
                }
                this.OooOo00.setProgress(fMax);
                interfaceC2096OooO0oo.OooO0oo(1000);
                this.OooOo00.Ooooo0o = this.OooOOO0 != 0.0f ? interfaceC2096OooO0oo.OooO0oO() / this.OooOOOo[0] : interfaceC2096OooO0oo.OooO0o() / this.OooOOOo[1];
            } else {
                this.OooOo00.Ooooo0o = 0.0f;
            }
            this.OooOOo = motionEvent.getRawX();
            this.OooOOoo = motionEvent.getRawY();
        }
    }

    public boolean OooOo00() {
        return this.OooOOOO;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0263  */
    /* JADX WARN: Code duplicated, block: B:58:0x0287  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:91:0x0310  */
    /* JADX WARN: Code duplicated, block: B:93:0x0315  */
    public void OooOo0O(MotionEvent motionEvent, C2092m7.InterfaceC2096OooO0oo interfaceC2096OooO0oo, int i, C5002q7 c5002q7) {
        View viewFindViewById;
        float left;
        int i2;
        int i3;
        float degrees;
        float f;
        int i4;
        interfaceC2096OooO0oo.OooO0o0(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.OooOOo = motionEvent.getRawX();
            this.OooOOoo = motionEvent.getRawY();
            this.OooOOOO = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.OooOo00.getWidth() / 2.0f;
            float height = this.OooOo00.getHeight() / 2.0f;
            int i5 = this.OooOO0O;
            if (i5 != -1) {
                View viewFindViewById2 = this.OooOo00.findViewById(i5);
                this.OooOo00.getLocationOnScreen(this.OooOOo0);
                float left2 = this.OooOOo0[0] + ((viewFindViewById2.getLeft() + viewFindViewById2.getRight()) / 2.0f);
                height = ((viewFindViewById2.getTop() + viewFindViewById2.getBottom()) / 2.0f) + this.OooOOo0[1];
                width = left2;
            } else {
                int i6 = this.OooO0Oo;
                if (i6 != -1) {
                    View viewFindViewById3 = this.OooOo00.findViewById(this.OooOo00.o00000O(i6).OooOO0O());
                    if (viewFindViewById3 != null) {
                        this.OooOo00.getLocationOnScreen(this.OooOOo0);
                        width = this.OooOOo0[0] + ((viewFindViewById3.getLeft() + viewFindViewById3.getRight()) / 2.0f);
                        height = this.OooOOo0[1] + ((viewFindViewById3.getTop() + viewFindViewById3.getBottom()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            double dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
            float fAtan2 = (float) (((dAtan2 - Math.atan2(this.OooOOoo - height, this.OooOOo - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.OooOOOO) {
                float progress = this.OooOo00.getProgress();
                if (!this.OooOOOO) {
                    this.OooOOOO = true;
                    this.OooOo00.setProgress(progress);
                }
                int i7 = this.OooO0Oo;
                if (i7 != -1) {
                    this.OooOo00.o000000O(i7, progress, this.OooO0oo, this.OooO0oO, this.OooOOOo);
                    float[] fArr = this.OooOOOo;
                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                } else {
                    this.OooOOOo[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(progress + ((fAtan2 * this.OooOo) / this.OooOOOo[1]), 1.0f), 0.0f);
                float progress2 = this.OooOo00.getProgress();
                if (fMax != progress2) {
                    if (progress2 == 0.0f || progress2 == 1.0f) {
                        this.OooOo00.o0OOO0o(progress2 == 0.0f);
                    }
                    this.OooOo00.setProgress(fMax);
                    interfaceC2096OooO0oo.OooO0oo(1000);
                    float fOooO0oO = interfaceC2096OooO0oo.OooO0oO();
                    double dOooO0o = interfaceC2096OooO0oo.OooO0o();
                    double d = fOooO0oO;
                    this.OooOo00.Ooooo0o = (float) Math.toDegrees((float) ((Math.hypot(dOooO0o, d) * Math.sin(Math.atan2(dOooO0o, d) - dAtan2)) / Math.hypot(rawX, rawY)));
                } else {
                    this.OooOo00.Ooooo0o = 0.0f;
                }
                this.OooOOo = motionEvent.getRawX();
                this.OooOOoo = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.OooOOOO = false;
        interfaceC2096OooO0oo.OooO0oo(16);
        float fOooO0oO2 = interfaceC2096OooO0oo.OooO0oO();
        float fOooO0o = interfaceC2096OooO0oo.OooO0o();
        float progress3 = this.OooOo00.getProgress();
        float width2 = this.OooOo00.getWidth() / 2.0f;
        float height2 = this.OooOo00.getHeight() / 2.0f;
        int i8 = this.OooOO0O;
        if (i8 == -1) {
            int i9 = this.OooO0Oo;
            if (i9 != -1) {
                viewFindViewById = this.OooOo00.findViewById(this.OooOo00.o00000O(i9).OooOO0O());
                this.OooOo00.getLocationOnScreen(this.OooOOo0);
                left = this.OooOOo0[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
                i2 = this.OooOOo0[1];
            }
            float rawX2 = motionEvent.getRawX() - width2;
            float rawY2 = motionEvent.getRawY() - height2;
            double degrees2 = Math.toDegrees(Math.atan2(rawY2, rawX2));
            i3 = this.OooO0Oo;
            if (i3 != -1) {
                this.OooOo00.o000000O(i3, progress3, this.OooO0oo, this.OooO0oO, this.OooOOOo);
                float[] fArr2 = this.OooOOOo;
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
            } else {
                this.OooOOOo[1] = 360.0f;
            }
            degrees = ((float) (Math.toDegrees(Math.atan2(fOooO0o + rawY2, fOooO0oO2 + rawX2)) - degrees2)) * 62.5f;
            if (Float.isNaN(degrees)) {
                f = progress3;
            } else {
                f = (((degrees * 3.0f) * this.OooOo) / this.OooOOOo[1]) + progress3;
            }
            if (f == 0.0f && f != 1.0f && (i4 = this.OooO0OO) != 3) {
                float fAbs = (degrees * this.OooOo) / this.OooOOOo[1];
                float f2 = ((double) f) < 0.5d ? 0.0f : 1.0f;
                if (i4 == 6) {
                    if (progress3 + fAbs < 0.0f) {
                        fAbs = Math.abs(fAbs);
                    }
                    f2 = 1.0f;
                }
                if (this.OooO0OO == 7) {
                    if (progress3 + fAbs > 1.0f) {
                        fAbs = -Math.abs(fAbs);
                    }
                    f2 = 0.0f;
                }
                this.OooOo00.o0000o0O(this.OooO0OO, f2, fAbs * 3.0f);
                if (0.0f < progress3 && 1.0f > progress3) {
                    return;
                }
            } else if (0.0f < f && 1.0f > f) {
                return;
            }
            this.OooOo00.setState(C2092m7.EnumC2097OooOO0o.FINISHED);
        }
        viewFindViewById = this.OooOo00.findViewById(i8);
        this.OooOo00.getLocationOnScreen(this.OooOOo0);
        left = this.OooOOo0[0] + ((viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f);
        i2 = this.OooOOo0[1];
        height2 = i2 + ((viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f);
        width2 = left;
        float rawX3 = motionEvent.getRawX() - width2;
        float rawY3 = motionEvent.getRawY() - height2;
        double degrees3 = Math.toDegrees(Math.atan2(rawY3, rawX3));
        i3 = this.OooO0Oo;
        if (i3 != -1) {
            this.OooOo00.o000000O(i3, progress3, this.OooO0oo, this.OooO0oO, this.OooOOOo);
            float[] fArr3 = this.OooOOOo;
            fArr3[1] = (float) Math.toDegrees(fArr3[1]);
        } else {
            this.OooOOOo[1] = 360.0f;
        }
        degrees = ((float) (Math.toDegrees(Math.atan2(fOooO0o + rawY3, fOooO0oO2 + rawX3)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees)) {
            f = (((degrees * 3.0f) * this.OooOo) / this.OooOOOo[1]) + progress3;
        } else {
            f = progress3;
        }
        if (f == 0.0f) {
            if (0.0f < f) {
                return;
            }
        } else if (0.0f < f) {
            return;
        }
        this.OooOo00.setState(C2092m7.EnumC2097OooOO0o.FINISHED);
    }

    public void OooOo0o(float f, float f2) {
        float progress = this.OooOo00.getProgress();
        if (!this.OooOOOO) {
            this.OooOOOO = true;
            this.OooOo00.setProgress(progress);
        }
        this.OooOo00.o000000O(this.OooO0Oo, progress, this.OooO0oo, this.OooO0oO, this.OooOOOo);
        float f3 = this.OooOOO0;
        float[] fArr = this.OooOOOo;
        if (Math.abs((f3 * fArr[0]) + (this.OooOOO * fArr[1])) < 0.01d) {
            float[] fArr2 = this.OooOOOo;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f4 = this.OooOOO0;
        float fMax = Math.max(Math.min(progress + (f4 != 0.0f ? (f * f4) / this.OooOOOo[0] : (f2 * this.OooOOO) / this.OooOOOo[1]), 1.0f), 0.0f);
        if (fMax != this.OooOo00.getProgress()) {
            this.OooOo00.setProgress(fMax);
        }
    }

    public void OooOoO(int i) {
        this.Oooo000 = i;
    }

    public void OooOoO0(int i) {
        this.OooO0Oo = i;
    }

    public void OooOoOO(float f, float f2) {
        this.OooOOo = f;
        this.OooOOoo = f2;
    }

    public void OooOoo(float f) {
        this.OooOo0 = f;
    }

    public void OooOoo0(float f) {
        this.OooOo0O = f;
    }

    public void OooOooO(boolean z) {
        if (z) {
            float[][] fArr = Oooo0o0;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = Oooo0OO;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = Oooo0o0;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = Oooo0OO;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = Oooo0OO[this.OooO00o];
        this.OooO0oo = fArr5[0];
        this.OooO0oO = fArr5[1];
        int i = this.OooO0O0;
        float[][] fArr6 = Oooo0o0;
        if (i >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i];
        this.OooOOO0 = fArr7[0];
        this.OooOOO = fArr7[1];
    }

    public void OooOooo(float f, float f2) {
        this.OooO0oo = f;
        this.OooO0oO = f2;
    }

    public void Oooo000(int i) {
        this.OooO0OO = i;
    }

    public void Oooo00O(float f, float f2) {
        this.OooOOo = f;
        this.OooOOoo = f2;
        this.OooOOOO = false;
    }

    public void Oooo00o() {
        View viewFindViewById;
        int i = this.OooO0Oo;
        if (i != -1) {
            viewFindViewById = this.OooOo00.findViewById(i);
            if (viewFindViewById == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("cannot find TouchAnchorId @id/");
                sb.append(C3441oO0ooO0o.OooO(this.OooOo00.getContext(), this.OooO0Oo));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new OooO00o());
            nestedScrollView.setOnScrollChangeListener(new OooO0O0());
        }
    }

    public String toString() {
        if (Float.isNaN(this.OooOOO0)) {
            return AbstractC4893ooooOoo.OooO;
        }
        return this.OooOOO0 + " , " + this.OooOOO;
    }

    public C5336vA(C2092m7 c2092m7, C1412cc c1412cc) {
        this.OooO00o = 0;
        this.OooO0O0 = 0;
        this.OooO0OO = 0;
        this.OooO0Oo = -1;
        this.OooO0o0 = -1;
        this.OooO0o = -1;
        this.OooO0oO = 0.5f;
        this.OooO0oo = 0.5f;
        this.OooO = 0.5f;
        this.OooOO0 = 0.5f;
        this.OooOO0O = -1;
        this.OooOO0o = false;
        this.OooOOO0 = 0.0f;
        this.OooOOO = 1.0f;
        this.OooOOOO = false;
        this.OooOOOo = new float[2];
        this.OooOOo0 = new int[2];
        this.OooOo0 = 4.0f;
        this.OooOo0O = 1.2f;
        this.OooOo0o = true;
        this.OooOo = 1.0f;
        this.OooOoO0 = 0;
        this.OooOoO = 10.0f;
        this.OooOoOO = 10.0f;
        this.OooOoo0 = 1.0f;
        this.OooOoo = Float.NaN;
        this.OooOooO = Float.NaN;
        this.OooOooo = 0;
        this.Oooo000 = 0;
        this.OooOo00 = c2092m7;
        this.OooO0Oo = c1412cc.OooOOo0();
        int iOooOOo = c1412cc.OooOOo();
        this.OooO00o = iOooOOo;
        if (iOooOOo != -1) {
            float[] fArr = Oooo0OO[iOooOOo];
            this.OooO0oo = fArr[0];
            this.OooO0oO = fArr[1];
        }
        int iOooO0O0 = c1412cc.OooO0O0();
        this.OooO0O0 = iOooO0O0;
        float[][] fArr2 = Oooo0o0;
        if (iOooO0O0 < fArr2.length) {
            float[] fArr3 = fArr2[iOooO0O0];
            this.OooOOO0 = fArr3[0];
            this.OooOOO = fArr3[1];
        } else {
            this.OooOOO = Float.NaN;
            this.OooOOO0 = Float.NaN;
            this.OooOO0o = true;
        }
        this.OooOo0 = c1412cc.OooO0oO();
        this.OooOo0O = c1412cc.OooO0o();
        this.OooOo0o = c1412cc.OooO0oo();
        this.OooOo = c1412cc.OooO0OO();
        this.OooOoO = c1412cc.OooO0Oo();
        this.OooO0o0 = c1412cc.OooOOoo();
        this.OooO0OO = c1412cc.OooOO0();
        this.OooOoO0 = c1412cc.OooO();
        this.OooO0o = c1412cc.OooO0o0();
        this.OooOO0O = c1412cc.OooOO0O();
        this.OooOooo = c1412cc.OooOO0o();
        this.OooOoOO = c1412cc.OooOOO0();
        this.OooOoo0 = c1412cc.OooOOO();
        this.OooOoo = c1412cc.OooOOOO();
        this.OooOooO = c1412cc.OooOOOo();
        this.Oooo000 = c1412cc.OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.vA$OooO0O0 */
    public class OooO0O0 implements NestedScrollView.InterfaceC0228OooO0o0 {
        public OooO0O0() {
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC0228OooO0o0
        public void OooO00o(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        }
    }
}
