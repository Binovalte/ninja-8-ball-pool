package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.o0ooo0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C3102o0ooo0o0 {
    public static final float o0OOO0o = 0.5f;
    public static final boolean o0Oo0oo = false;
    public static final String o0ooOOo = "CollapsingTextHelper";
    public static final String o0ooOoO = "…";

    @InterfaceC1485da
    public final RectF OooO;
    public final View OooO00o;
    public float OooO0O0;
    public boolean OooO0OO;
    public float OooO0Oo;
    public int OooO0o;
    public float OooO0o0;

    @InterfaceC1485da
    public final Rect OooO0oO;

    @InterfaceC1485da
    public final Rect OooO0oo;
    public ColorStateList OooOOO;
    public ColorStateList OooOOOO;
    public int OooOOOo;
    public float OooOOo;
    public float OooOOo0;
    public float OooOOoo;
    public Typeface OooOo;
    public float OooOo0;
    public float OooOo00;
    public float OooOo0O;
    public Typeface OooOo0o;
    public Typeface OooOoO;
    public Typeface OooOoO0;
    public Typeface OooOoOO;
    public Typeface OooOoo;
    public Typeface OooOoo0;
    public C2892o0o00Oo OooOooO;
    public C2892o0o00Oo OooOooo;
    public float Oooo;
    public boolean Oooo0;

    @InterfaceC0711Ka
    public CharSequence Oooo00O;

    @InterfaceC0711Ka
    public CharSequence Oooo00o;
    public boolean Oooo0OO;
    public Paint Oooo0o;

    @InterfaceC0711Ka
    public Bitmap Oooo0o0;
    public float Oooo0oO;
    public float Oooo0oo;
    public int[] OoooO;
    public float OoooO0;
    public float OoooO00;
    public int OoooO0O;
    public boolean OoooOO0;

    @InterfaceC1485da
    public final TextPaint OoooOOO;
    public TimeInterpolator OoooOOo;
    public TimeInterpolator OoooOo0;
    public float OoooOoO;
    public float OoooOoo;
    public float Ooooo00;
    public ColorStateList Ooooo0o;
    public float OooooO0;
    public float OooooOO;
    public float OooooOo;
    public float Oooooo;
    public ColorStateList Oooooo0;
    public float OoooooO;
    public float Ooooooo;

    @InterfaceC1485da
    public final TextPaint o000oOoO;
    public float o00O0O;
    public float o00Oo0;
    public CharSequence o00Ooo;

    @InterfaceC0711Ka
    public InterfaceC5254tv o00oO0O;
    public StaticLayout o0OoOo0;
    public float ooOO;
    public static final boolean o0ooOO0 = false;

    @InterfaceC1485da
    public static final Paint o0OO00O = null;
    public int OooOO0 = 16;
    public int OooOO0O = 16;
    public float OooOO0o = 15.0f;
    public float OooOOO0 = 15.0f;
    public TextUtils.TruncateAt Oooo000 = TextUtils.TruncateAt.END;
    public boolean Oooo0O0 = true;
    public int o00o0O = 1;
    public float o00ooo = 0.0f;
    public float oo000o = 1.0f;
    public int o00oO0o = C5192sv.OooOOOO;

    /* JADX INFO: renamed from: com.ninja.engine.o0ooo0o0$OooO00o */
    public class OooO00o implements C2892o0o00Oo.OooO00o {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C2892o0o00Oo.OooO00o
        public void OooO00o(Typeface typeface) {
            C3102o0ooo0o0.this.o00Oo0(typeface);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0ooo0o0$OooO0O0 */
    public class OooO0O0 implements C2892o0o00Oo.OooO00o {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.C2892o0o00Oo.OooO00o
        public void OooO00o(Typeface typeface) {
            C3102o0ooo0o0.this.o0Oo0oo(typeface);
        }
    }

    public C3102o0ooo0o0(View view) {
        this.OooO00o = view;
        TextPaint textPaint = new TextPaint(129);
        this.o000oOoO = textPaint;
        this.OoooOOO = new TextPaint(textPaint);
        this.OooO0oo = new Rect();
        this.OooO0oO = new Rect();
        this.OooO = new RectF();
        this.OooO0o0 = OooO0o0();
        OoooOoo(view.getContext().getResources().getConfiguration());
    }

    @InterfaceC3158oO0000O
    public static int OooO00o(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), Math.round((Color.red(i) * f2) + (Color.red(i2) * f)), Math.round((Color.green(i) * f2) + (Color.green(i2) * f)), Math.round((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    public static boolean OoooOO0(float f, float f2) {
        return Math.abs(f - f2) < 1.0E-5f;
    }

    public static float OoooOoO(float f, float f2, float f3, @InterfaceC0711Ka TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C2399o00O0oOo.OooO00o(f, f2, f3);
    }

    public static boolean OooooOO(@InterfaceC1485da Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    public final void OooO(float f, boolean z) {
        float f2;
        float f3;
        Typeface typeface;
        if (this.Oooo00O == null) {
            return;
        }
        float fWidth = this.OooO0oo.width();
        float fWidth2 = this.OooO0oO.width();
        if (OoooOO0(f, 1.0f)) {
            f2 = this.OooOOO0;
            f3 = this.Oooooo;
            this.Oooo0oO = 1.0f;
            typeface = this.OooOo0o;
        } else {
            float f4 = this.OooOO0o;
            float f5 = this.OoooooO;
            Typeface typeface2 = this.OooOoO;
            if (OoooOO0(f, 0.0f)) {
                this.Oooo0oO = 1.0f;
            } else {
                this.Oooo0oO = OoooOoO(this.OooOO0o, this.OooOOO0, f, this.OoooOo0) / this.OooOO0o;
            }
            float f6 = this.OooOOO0 / this.OooOO0o;
            fWidth = (z || this.OooO0OO || fWidth2 * f6 <= fWidth) ? fWidth2 : Math.min(fWidth / f6, fWidth2);
            f2 = f4;
            f3 = f5;
            typeface = typeface2;
        }
        boolean z2 = false;
        if (fWidth > 0.0f) {
            boolean z3 = this.Oooo0oo != f2;
            boolean z4 = this.Ooooooo != f3;
            boolean z5 = this.OooOoo != typeface;
            StaticLayout staticLayout = this.o0OoOo0;
            boolean z6 = z3 || z4 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || this.OoooOO0;
            this.Oooo0oo = f2;
            this.Ooooooo = f3;
            this.OooOoo = typeface;
            this.OoooOO0 = false;
            this.o000oOoO.setLinearText(this.Oooo0oO != 1.0f);
            z2 = z6;
        }
        if (this.Oooo00o == null || z2) {
            this.o000oOoO.setTextSize(this.Oooo0oo);
            this.o000oOoO.setTypeface(this.OooOoo);
            this.o000oOoO.setLetterSpacing(this.Ooooooo);
            this.Oooo0 = OooO0o(this.Oooo00O);
            StaticLayout staticLayoutOooOO0O = OooOO0O(o0000O00() ? this.o00o0O : 1, fWidth, this.Oooo0);
            this.o0OoOo0 = staticLayoutOooOO0O;
            this.Oooo00o = staticLayoutOooOO0O.getText();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    public final void OooO0O0(boolean z) {
        float fAscent;
        int i;
        float fCenterX;
        float f;
        float f2;
        StaticLayout staticLayout;
        float height;
        StaticLayout staticLayout2;
        CharSequence charSequence;
        StaticLayout staticLayout3;
        int lineCount;
        int i2;
        int i3;
        float fCenterX2;
        float f3;
        float fDescent;
        StaticLayout staticLayout4;
        OooO(1.0f, z);
        CharSequence charSequence2 = this.Oooo00o;
        if (charSequence2 != null && (staticLayout4 = this.o0OoOo0) != null) {
            this.o00Ooo = TextUtils.ellipsize(charSequence2, this.o000oOoO, staticLayout4.getWidth(), this.Oooo000);
        }
        CharSequence charSequence3 = this.o00Ooo;
        float fOoooo00 = 0.0f;
        if (charSequence3 != null) {
            this.ooOO = Ooooo00(this.o000oOoO, charSequence3);
        } else {
            this.ooOO = 0.0f;
        }
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(this.OooOO0O, this.Oooo0 ? 1 : 0);
        int i4 = iOooO0Oo & C2517o00oO00O.OooOOOO;
        if (i4 != 48) {
            if (i4 != 80) {
                this.OooOOo = this.OooO0oo.centerY() - ((this.o000oOoO.descent() - this.o000oOoO.ascent()) / 2.0f);
            } else {
                fAscent = this.OooO0oo.bottom + this.o000oOoO.ascent();
            }
            i = iOooO0Oo & C4373oo0oo0oo.OooO0Oo;
            if (i != 1) {
                if (i != 5) {
                    f2 = this.OooO0oo.left;
                } else {
                    fCenterX = this.OooO0oo.right;
                    f = this.ooOO;
                }
                this.OooOo00 = f2;
                OooO(0.0f, z);
                staticLayout = this.o0OoOo0;
                if (staticLayout != null) {
                    height = staticLayout.getHeight();
                } else {
                    height = 0.0f;
                }
                staticLayout2 = this.o0OoOo0;
                if (staticLayout2 != null || this.o00o0O <= 1) {
                    charSequence = this.Oooo00o;
                    if (charSequence != null) {
                        fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
                    }
                } else {
                    fOoooo00 = staticLayout2.getWidth();
                }
                staticLayout3 = this.o0OoOo0;
                if (staticLayout3 != null) {
                    lineCount = staticLayout3.getLineCount();
                } else {
                    lineCount = 0;
                }
                this.OooOOOo = lineCount;
                int iOooO0Oo2 = C4373oo0oo0oo.OooO0Oo(this.OooOO0, this.Oooo0 ? 1 : 0);
                i2 = iOooO0Oo2 & C2517o00oO00O.OooOOOO;
                if (i2 != 48) {
                    if (i2 != 80) {
                        fDescent = this.OooO0oO.centerY() - (height / 2.0f);
                    } else {
                        fDescent = (this.OooO0oO.bottom - height) + this.o000oOoO.descent();
                    }
                    this.OooOOo0 = fDescent;
                } else {
                    this.OooOOo0 = this.OooO0oO.top;
                }
                i3 = iOooO0Oo2 & C4373oo0oo0oo.OooO0Oo;
                if (i3 != 1) {
                    if (i3 != 5) {
                        f3 = this.OooO0oO.left;
                    } else {
                        fCenterX2 = this.OooO0oO.right;
                    }
                    this.OooOOoo = f3;
                    OooOO0();
                    o000000O(this.OooO0O0);
                }
                fCenterX2 = this.OooO0oO.centerX();
                fOoooo00 /= 2.0f;
                f3 = fCenterX2 - fOoooo00;
                this.OooOOoo = f3;
                OooOO0();
                o000000O(this.OooO0O0);
            }
            fCenterX = this.OooO0oo.centerX();
            f = this.ooOO / 2.0f;
            f2 = fCenterX - f;
            this.OooOo00 = f2;
            OooO(0.0f, z);
            staticLayout = this.o0OoOo0;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            } else {
                height = 0.0f;
            }
            staticLayout2 = this.o0OoOo0;
            if (staticLayout2 != null) {
                charSequence = this.Oooo00o;
                if (charSequence != null) {
                    fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
                }
            } else {
                charSequence = this.Oooo00o;
                if (charSequence != null) {
                    fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
                }
            }
            staticLayout3 = this.o0OoOo0;
            if (staticLayout3 != null) {
                lineCount = staticLayout3.getLineCount();
            } else {
                lineCount = 0;
            }
            this.OooOOOo = lineCount;
            int iOooO0Oo3 = C4373oo0oo0oo.OooO0Oo(this.OooOO0, this.Oooo0 ? 1 : 0);
            i2 = iOooO0Oo3 & C2517o00oO00O.OooOOOO;
            if (i2 != 48) {
                if (i2 != 80) {
                    fDescent = this.OooO0oO.centerY() - (height / 2.0f);
                } else {
                    fDescent = (this.OooO0oO.bottom - height) + this.o000oOoO.descent();
                }
                this.OooOOo0 = fDescent;
            } else {
                this.OooOOo0 = this.OooO0oO.top;
            }
            i3 = iOooO0Oo3 & C4373oo0oo0oo.OooO0Oo;
            if (i3 != 1) {
                if (i3 != 5) {
                    f3 = this.OooO0oO.left;
                } else {
                    fCenterX2 = this.OooO0oO.right;
                }
                this.OooOOoo = f3;
                OooOO0();
                o000000O(this.OooO0O0);
            }
            fCenterX2 = this.OooO0oO.centerX();
            fOoooo00 /= 2.0f;
            f3 = fCenterX2 - fOoooo00;
            this.OooOOoo = f3;
            OooOO0();
            o000000O(this.OooO0O0);
        }
        fAscent = this.OooO0oo.top;
        this.OooOOo = fAscent;
        i = iOooO0Oo & C4373oo0oo0oo.OooO0Oo;
        if (i != 1) {
            if (i != 5) {
                f2 = this.OooO0oo.left;
            } else {
                fCenterX = this.OooO0oo.right;
                f = this.ooOO;
            }
            this.OooOo00 = f2;
            OooO(0.0f, z);
            staticLayout = this.o0OoOo0;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            } else {
                height = 0.0f;
            }
            staticLayout2 = this.o0OoOo0;
            if (staticLayout2 != null) {
                charSequence = this.Oooo00o;
                if (charSequence != null) {
                    fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
                }
            } else {
                charSequence = this.Oooo00o;
                if (charSequence != null) {
                    fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
                }
            }
            staticLayout3 = this.o0OoOo0;
            if (staticLayout3 != null) {
                lineCount = staticLayout3.getLineCount();
            } else {
                lineCount = 0;
            }
            this.OooOOOo = lineCount;
            int iOooO0Oo4 = C4373oo0oo0oo.OooO0Oo(this.OooOO0, this.Oooo0 ? 1 : 0);
            i2 = iOooO0Oo4 & C2517o00oO00O.OooOOOO;
            if (i2 != 48) {
                if (i2 != 80) {
                    fDescent = this.OooO0oO.centerY() - (height / 2.0f);
                } else {
                    fDescent = (this.OooO0oO.bottom - height) + this.o000oOoO.descent();
                }
                this.OooOOo0 = fDescent;
            } else {
                this.OooOOo0 = this.OooO0oO.top;
            }
            i3 = iOooO0Oo4 & C4373oo0oo0oo.OooO0Oo;
            if (i3 != 1) {
                if (i3 != 5) {
                    f3 = this.OooO0oO.left;
                } else {
                    fCenterX2 = this.OooO0oO.right;
                }
                this.OooOOoo = f3;
                OooOO0();
                o000000O(this.OooO0O0);
            }
            fCenterX2 = this.OooO0oO.centerX();
            fOoooo00 /= 2.0f;
            f3 = fCenterX2 - fOoooo00;
            this.OooOOoo = f3;
            OooOO0();
            o000000O(this.OooO0O0);
        }
        fCenterX = this.OooO0oo.centerX();
        f = this.ooOO / 2.0f;
        f2 = fCenterX - f;
        this.OooOo00 = f2;
        OooO(0.0f, z);
        staticLayout = this.o0OoOo0;
        if (staticLayout != null) {
            height = staticLayout.getHeight();
        } else {
            height = 0.0f;
        }
        staticLayout2 = this.o0OoOo0;
        if (staticLayout2 != null) {
            charSequence = this.Oooo00o;
            if (charSequence != null) {
                fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
            }
        } else {
            charSequence = this.Oooo00o;
            if (charSequence != null) {
                fOoooo00 = Ooooo00(this.o000oOoO, charSequence);
            }
        }
        staticLayout3 = this.o0OoOo0;
        if (staticLayout3 != null) {
            lineCount = staticLayout3.getLineCount();
        } else {
            lineCount = 0;
        }
        this.OooOOOo = lineCount;
        int iOooO0Oo5 = C4373oo0oo0oo.OooO0Oo(this.OooOO0, this.Oooo0 ? 1 : 0);
        i2 = iOooO0Oo5 & C2517o00oO00O.OooOOOO;
        if (i2 != 48) {
            if (i2 != 80) {
                fDescent = this.OooO0oO.centerY() - (height / 2.0f);
            } else {
                fDescent = (this.OooO0oO.bottom - height) + this.o000oOoO.descent();
            }
            this.OooOOo0 = fDescent;
        } else {
            this.OooOOo0 = this.OooO0oO.top;
        }
        i3 = iOooO0Oo5 & C4373oo0oo0oo.OooO0Oo;
        if (i3 != 1) {
            if (i3 != 5) {
                f3 = this.OooO0oO.left;
            } else {
                fCenterX2 = this.OooO0oO.right;
            }
            this.OooOOoo = f3;
            OooOO0();
            o000000O(this.OooO0O0);
        }
        fCenterX2 = this.OooO0oO.centerX();
        fOoooo00 /= 2.0f;
        f3 = fCenterX2 - fOoooo00;
        this.OooOOoo = f3;
        OooOO0();
        o000000O(this.OooO0O0);
    }

    public final void OooO0OO() {
        OooO0oO(this.OooO0O0);
    }

    public final float OooO0Oo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        float f2 = this.OooO0o0;
        return f <= f2 ? C2399o00O0oOo.OooO0O0(1.0f, 0.0f, this.OooO0Oo, f2, f) : C2399o00O0oOo.OooO0O0(0.0f, 1.0f, f2, 1.0f, f);
    }

    public final boolean OooO0o(@InterfaceC1485da CharSequence charSequence) {
        boolean zO000oOoO = o000oOoO();
        return this.Oooo0O0 ? OoooOo0(charSequence, zO000oOoO) : zO000oOoO;
    }

    public final float OooO0o0() {
        float f = this.OooO0Oo;
        return f + ((1.0f - f) * 0.5f);
    }

    public final void OooO0oO(float f) {
        float f2;
        OoooO(f);
        if (!this.OooO0OO) {
            this.OooOo0 = OoooOoO(this.OooOOoo, this.OooOo00, f, this.OoooOOo);
            this.OooOo0O = OoooOoO(this.OooOOo0, this.OooOOo, f, this.OoooOOo);
            o000000O(f);
            f2 = f;
        } else if (f < this.OooO0o0) {
            this.OooOo0 = this.OooOOoo;
            this.OooOo0O = this.OooOOo0;
            o000000O(0.0f);
            f2 = 0.0f;
        } else {
            this.OooOo0 = this.OooOo00;
            this.OooOo0O = this.OooOOo - Math.max(0, this.OooO0o);
            o000000O(1.0f);
            f2 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C2399o00O0oOo.OooO0O0;
        Ooooooo(1.0f - OoooOoO(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        o0ooOO0(OoooOoO(1.0f, 0.0f, f, timeInterpolator));
        if (this.OooOOOO != this.OooOOO) {
            this.o000oOoO.setColor(OooO00o(OooOoO0(), OooOo0o(), f2));
        } else {
            this.o000oOoO.setColor(OooOo0o());
        }
        int i = Build.VERSION.SDK_INT;
        float f3 = this.Oooooo;
        float f4 = this.OoooooO;
        if (f3 != f4) {
            this.o000oOoO.setLetterSpacing(OoooOoO(f4, f3, f, timeInterpolator));
        } else {
            this.o000oOoO.setLetterSpacing(f3);
        }
        this.Oooo = OoooOoO(this.OooooO0, this.OoooOoO, f, null);
        this.OoooO00 = OoooOoO(this.OooooOO, this.OoooOoo, f, null);
        this.OoooO0 = OoooOoO(this.OooooOo, this.Ooooo00, f, null);
        int iOooO00o = OooO00o(OooOo(this.Oooooo0), OooOo(this.Ooooo0o), f);
        this.OoooO0O = iOooO00o;
        this.o000oOoO.setShadowLayer(this.Oooo, this.OoooO00, this.OoooO0, iOooO00o);
        if (this.OooO0OO) {
            this.o000oOoO.setAlpha((int) (OooO0Oo(f) * this.o000oOoO.getAlpha()));
            if (i >= 31) {
                TextPaint textPaint = this.o000oOoO;
                textPaint.setShadowLayer(this.Oooo, this.OoooO00, this.OoooO0, H1.OooO00o(this.OoooO0O, textPaint.getAlpha()));
            }
        }
        C1864jG.o000Oo0(this.OooO00o);
    }

    public final void OooO0oo(float f) {
        OooO(f, false);
    }

    public final void OooOO0() {
        Bitmap bitmap = this.Oooo0o0;
        if (bitmap != null) {
            bitmap.recycle();
            this.Oooo0o0 = null;
        }
    }

    public final StaticLayout OooOO0O(int i, float f, boolean z) {
        StaticLayout staticLayoutOooO00o;
        try {
            staticLayoutOooO00o = C5192sv.OooO0OO(this.Oooo00O, this.o000oOoO, (int) f).OooO0o0(this.Oooo000).OooO(z).OooO0Oo(i == 1 ? Layout.Alignment.ALIGN_NORMAL : Oooo0oO()).OooO0oo(false).OooOO0O(i).OooOO0(this.o00ooo, this.oo000o).OooO0oO(this.o00oO0o).OooOOO0(this.o00oO0O).OooO00o();
        } catch (C5192sv.OooO00o e) {
            e.getCause().getMessage();
            staticLayoutOooO00o = null;
        }
        return (StaticLayout) C1827ih.OooOO0o(staticLayoutOooO00o);
    }

    public void OooOO0o(@InterfaceC1485da Canvas canvas) {
        int iSave = canvas.save();
        if (this.Oooo00o == null || this.OooO.width() <= 0.0f || this.OooO.height() <= 0.0f) {
            return;
        }
        this.o000oOoO.setTextSize(this.Oooo0oo);
        float f = this.OooOo0;
        float f2 = this.OooOo0O;
        boolean z = this.Oooo0OO && this.Oooo0o0 != null;
        float f3 = this.Oooo0oO;
        if (f3 != 1.0f && !this.OooO0OO) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.Oooo0o0, f, f2, this.Oooo0o);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!o0000O00() || (this.OooO0OO && this.OooO0O0 <= this.OooO0o0)) {
            canvas.translate(f, f2);
            this.o0OoOo0.draw(canvas);
        } else {
            OooOOO0(canvas, this.OooOo0 - this.o0OoOo0.getLineStart(0), f2);
        }
        canvas.restoreToCount(iSave);
    }

    public final void OooOOO() {
        if (this.Oooo0o0 != null || this.OooO0oO.isEmpty() || TextUtils.isEmpty(this.Oooo00o)) {
            return;
        }
        OooO0oO(0.0f);
        int width = this.o0OoOo0.getWidth();
        int height = this.o0OoOo0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.Oooo0o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.o0OoOo0.draw(new Canvas(this.Oooo0o0));
        if (this.Oooo0o == null) {
            this.Oooo0o = new Paint(3);
        }
    }

    public final void OooOOO0(@InterfaceC1485da Canvas canvas, float f, float f2) {
        int alpha = this.o000oOoO.getAlpha();
        canvas.translate(f, f2);
        if (!this.OooO0OO) {
            this.o000oOoO.setAlpha((int) (this.o00Oo0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.o000oOoO;
                textPaint.setShadowLayer(this.Oooo, this.OoooO00, this.OoooO0, H1.OooO00o(this.OoooO0O, textPaint.getAlpha()));
            }
            this.o0OoOo0.draw(canvas);
        }
        if (!this.OooO0OO) {
            this.o000oOoO.setAlpha((int) (this.o00O0O * alpha));
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            TextPaint textPaint2 = this.o000oOoO;
            textPaint2.setShadowLayer(this.Oooo, this.OoooO00, this.OoooO0, H1.OooO00o(this.OoooO0O, textPaint2.getAlpha()));
        }
        int lineBaseline = this.o0OoOo0.getLineBaseline(0);
        CharSequence charSequence = this.o00Ooo;
        float f3 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f3, this.o000oOoO);
        if (i >= 31) {
            this.o000oOoO.setShadowLayer(this.Oooo, this.OoooO00, this.OoooO0, this.OoooO0O);
        }
        if (this.OooO0OO) {
            return;
        }
        String strTrim = this.o00Ooo.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.o000oOoO.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.o0OoOo0.getLineEnd(0), str.length()), 0.0f, f3, (Paint) this.o000oOoO);
    }

    public void OooOOOO(@InterfaceC1485da RectF rectF, int i, int i2) {
        this.Oooo0 = OooO0o(this.Oooo00O);
        rectF.left = Math.max(OooOOoo(i, i2), this.OooO0oo.left);
        rectF.top = this.OooO0oo.top;
        rectF.right = Math.min(OooOo00(rectF, i, i2), this.OooO0oo.right);
        rectF.bottom = this.OooO0oo.top + OooOOo();
    }

    public ColorStateList OooOOOo() {
        return this.OooOOOO;
    }

    public float OooOOo() {
        OoooO00(this.OoooOOO);
        return -this.OoooOOO.ascent();
    }

    public int OooOOo0() {
        return this.OooOO0O;
    }

    public final float OooOOoo(int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) - (this.ooOO / 2.0f);
        }
        if ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) {
            return this.Oooo0 ? this.OooO0oo.left : this.OooO0oo.right - this.ooOO;
        }
        return this.Oooo0 ? this.OooO0oo.right - this.ooOO : this.OooO0oo.left;
    }

    @InterfaceC3158oO0000O
    public final int OooOo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.OoooO;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public float OooOo0() {
        return this.OooOOO0;
    }

    public final float OooOo00(@InterfaceC1485da RectF rectF, int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) + (this.ooOO / 2.0f);
        }
        if ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) {
            return this.Oooo0 ? rectF.left + this.ooOO : this.OooO0oo.right;
        }
        return this.Oooo0 ? this.OooO0oo.right : rectF.left + this.ooOO;
    }

    public Typeface OooOo0O() {
        Typeface typeface = this.OooOo0o;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @InterfaceC3158oO0000O
    public int OooOo0o() {
        return OooOo(this.OooOOOO);
    }

    public int OooOoO() {
        return this.OooOOOo;
    }

    @InterfaceC3158oO0000O
    public final int OooOoO0() {
        return OooOo(this.OooOOO);
    }

    public ColorStateList OooOoOO() {
        return this.OooOOO;
    }

    public int OooOoo() {
        return this.OooOO0;
    }

    public float OooOoo0() {
        OoooO0(this.OoooOOO);
        return (-this.OoooOOO.ascent()) + this.OoooOOO.descent();
    }

    public float OooOooO() {
        OoooO0(this.OoooOOO);
        return -this.OoooOOO.ascent();
    }

    public float OooOooo() {
        return this.OooOO0o;
    }

    @InterfaceC0711Ka
    public CharSequence Oooo() {
        return this.Oooo00O;
    }

    @InterfaceC1300am(23)
    public int Oooo0() {
        return this.o00oO0o;
    }

    public Typeface Oooo000() {
        Typeface typeface = this.OooOoO;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public float Oooo00O() {
        return this.OooO0O0;
    }

    public float Oooo00o() {
        return this.OooO0o0;
    }

    public int Oooo0O0() {
        StaticLayout staticLayout = this.o0OoOo0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    @InterfaceC1300am(23)
    public float Oooo0OO() {
        return this.o0OoOo0.getSpacingAdd();
    }

    public int Oooo0o() {
        return this.o00o0O;
    }

    @InterfaceC1300am(23)
    public float Oooo0o0() {
        return this.o0OoOo0.getSpacingMultiplier();
    }

    public final Layout.Alignment Oooo0oO() {
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(this.OooOO0, this.Oooo0 ? 1 : 0) & 7;
        if (iOooO0Oo == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iOooO0Oo != 5) {
            return this.Oooo0 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.Oooo0 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    @InterfaceC0711Ka
    public TimeInterpolator Oooo0oo() {
        return this.OoooOOo;
    }

    public final void OoooO(float f) {
        if (this.OooO0OO) {
            this.OooO.set(f < this.OooO0o0 ? this.OooO0oO : this.OooO0oo);
            return;
        }
        this.OooO.left = OoooOoO(this.OooO0oO.left, this.OooO0oo.left, f, this.OoooOOo);
        this.OooO.top = OoooOoO(this.OooOOo0, this.OooOOo, f, this.OoooOOo);
        this.OooO.right = OoooOoO(this.OooO0oO.right, this.OooO0oo.right, f, this.OoooOOo);
        this.OooO.bottom = OoooOoO(this.OooO0oO.bottom, this.OooO0oo.bottom, f, this.OoooOOo);
    }

    public final void OoooO0(@InterfaceC1485da TextPaint textPaint) {
        textPaint.setTextSize(this.OooOO0o);
        textPaint.setTypeface(this.OooOoO);
        textPaint.setLetterSpacing(this.OoooooO);
    }

    public final void OoooO00(@InterfaceC1485da TextPaint textPaint) {
        textPaint.setTextSize(this.OooOOO0);
        textPaint.setTypeface(this.OooOo0o);
        textPaint.setLetterSpacing(this.Oooooo);
    }

    @InterfaceC1485da
    public TextUtils.TruncateAt OoooO0O() {
        return this.Oooo000;
    }

    public boolean OoooOOO() {
        return this.Oooo0O0;
    }

    public final boolean OoooOOo() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.OooOOOO;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.OooOOO) != null && colorStateList.isStateful());
    }

    public final boolean OoooOo0(@InterfaceC1485da CharSequence charSequence, boolean z) {
        return (z ? C5320uy.OooO0Oo : C5320uy.OooO0OO).OooO0O0(charSequence, 0, charSequence.length());
    }

    public void OoooOoo(@InterfaceC1485da Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.OooOoO0;
            if (typeface != null) {
                this.OooOo = IC.OooO0O0(configuration, typeface);
            }
            Typeface typeface2 = this.OooOoo0;
            if (typeface2 != null) {
                this.OooOoOO = IC.OooO0O0(configuration, typeface2);
            }
            Typeface typeface3 = this.OooOo;
            if (typeface3 == null) {
                typeface3 = this.OooOoO0;
            }
            this.OooOo0o = typeface3;
            Typeface typeface4 = this.OooOoOO;
            if (typeface4 == null) {
                typeface4 = this.OooOoo0;
            }
            this.OooOoO = typeface4;
            OooooO0(true);
        }
    }

    public final float Ooooo00(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void Ooooo0o() {
        OooooO0(false);
    }

    public void OooooO0(boolean z) {
        if ((this.OooO00o.getHeight() <= 0 || this.OooO00o.getWidth() <= 0) && !z) {
            return;
        }
        OooO0O0(z);
        OooO0OO();
    }

    public void OooooOo(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOOOO == colorStateList && this.OooOOO == colorStateList) {
            return;
        }
        this.OooOOOO = colorStateList;
        this.OooOOO = colorStateList;
        Ooooo0o();
    }

    public void Oooooo(@InterfaceC1485da Rect rect) {
        Oooooo0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void Oooooo0(int i, int i2, int i3, int i4) {
        if (OooooOO(this.OooO0oo, i, i2, i3, i4)) {
            return;
        }
        this.OooO0oo.set(i, i2, i3, i4);
        this.OoooOO0 = true;
    }

    public void OoooooO(int i) {
        C4991py c4991py = new C4991py(this.OooO00o.getContext(), i);
        if (c4991py.OooO() != null) {
            this.OooOOOO = c4991py.OooO();
        }
        if (c4991py.OooOO0() != 0.0f) {
            this.OooOOO0 = c4991py.OooOO0();
        }
        ColorStateList colorStateList = c4991py.OooO0OO;
        if (colorStateList != null) {
            this.Ooooo0o = colorStateList;
        }
        this.OoooOoo = c4991py.OooO0oo;
        this.Ooooo00 = c4991py.OooO;
        this.OoooOoO = c4991py.OooOO0;
        this.Oooooo = c4991py.OooOO0o;
        C2892o0o00Oo c2892o0o00Oo = this.OooOooo;
        if (c2892o0o00Oo != null) {
            c2892o0o00Oo.OooO0OO();
        }
        this.OooOooo = new C2892o0o00Oo(new OooO00o(), c4991py.OooO0o0());
        c4991py.OooO0oo(this.OooO00o.getContext(), this.OooOooo);
        Ooooo0o();
    }

    public final void Ooooooo(float f) {
        this.o00O0O = f;
        C1864jG.o000Oo0(this.OooO00o);
    }

    public void o0000(Typeface typeface) {
        boolean zO00Ooo = o00Ooo(typeface);
        boolean zO0OO00O = o0OO00O(typeface);
        if (zO00Ooo || zO0OO00O) {
            Ooooo0o();
        }
    }

    @InterfaceC1300am(23)
    public void o00000(@InterfaceC4054oo000OO(from = 0.0d) float f) {
        this.oo000o = f;
    }

    @InterfaceC1300am(23)
    public void o000000(int i) {
        this.o00oO0o = i;
    }

    public final void o000000O(float f) {
        OooO0oo(f);
        boolean z = o0ooOO0 && this.Oooo0oO != 1.0f;
        this.Oooo0OO = z;
        if (z) {
            OooOOO();
        }
        C1864jG.o000Oo0(this.OooO00o);
    }

    @InterfaceC1300am(23)
    public void o000000o(float f) {
        this.o00ooo = f;
    }

    public void o00000O(TimeInterpolator timeInterpolator) {
        this.OoooOOo = timeInterpolator;
        Ooooo0o();
    }

    public void o00000O0(int i) {
        if (i != this.o00o0O) {
            this.o00o0O = i;
            OooOO0();
            Ooooo0o();
        }
    }

    public void o00000OO(boolean z) {
        this.Oooo0O0 = z;
    }

    public final boolean o00000Oo(int[] iArr) {
        this.OoooO = iArr;
        if (!OoooOOo()) {
            return false;
        }
        Ooooo0o();
        return true;
    }

    @InterfaceC1300am(23)
    public void o00000o0(@InterfaceC0711Ka InterfaceC5254tv interfaceC5254tv) {
        if (this.o00oO0O != interfaceC5254tv) {
            this.o00oO0O = interfaceC5254tv;
            OooooO0(true);
        }
    }

    public void o00000oO(TimeInterpolator timeInterpolator) {
        this.OoooOo0 = timeInterpolator;
        Ooooo0o();
    }

    public void o00000oo(@InterfaceC1485da TextUtils.TruncateAt truncateAt) {
        this.Oooo000 = truncateAt;
        Ooooo0o();
    }

    public final boolean o0000O00() {
        return this.o00o0O > 1 && (!this.Oooo0 || this.OooO0OO) && !this.Oooo0OO;
    }

    public void o0000Ooo(@InterfaceC0711Ka CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.Oooo00O, charSequence)) {
            this.Oooo00O = charSequence;
            this.Oooo00o = null;
            OooOO0();
            Ooooo0o();
        }
    }

    public void o000OOo(float f) {
        this.OooO0Oo = f;
        this.OooO0o0 = OooO0o0();
    }

    public final boolean o000oOoO() {
        return C1864jG.Ooooo0o(this.OooO00o) == 1;
    }

    public void o00O0O(float f) {
        if (this.OooOOO0 != f) {
            this.OooOOO0 = f;
            Ooooo0o();
        }
    }

    public void o00Oo0(Typeface typeface) {
        if (o00Ooo(typeface)) {
            Ooooo0o();
        }
    }

    public final boolean o00Ooo(Typeface typeface) {
        C2892o0o00Oo c2892o0o00Oo = this.OooOooo;
        if (c2892o0o00Oo != null) {
            c2892o0o00Oo.OooO0OO();
        }
        if (this.OooOoO0 == typeface) {
            return false;
        }
        this.OooOoO0 = typeface;
        Typeface typefaceOooO0O0 = IC.OooO0O0(this.OooO00o.getContext().getResources().getConfiguration(), typeface);
        this.OooOo = typefaceOooO0O0;
        if (typefaceOooO0O0 == null) {
            typefaceOooO0O0 = this.OooOoO0;
        }
        this.OooOo0o = typefaceOooO0O0;
        return true;
    }

    public void o00o0O(int i) {
        this.OooO0o = i;
    }

    public void o00oO0O(int i) {
        C4991py c4991py = new C4991py(this.OooO00o.getContext(), i);
        if (c4991py.OooO() != null) {
            this.OooOOO = c4991py.OooO();
        }
        if (c4991py.OooOO0() != 0.0f) {
            this.OooOO0o = c4991py.OooOO0();
        }
        ColorStateList colorStateList = c4991py.OooO0OO;
        if (colorStateList != null) {
            this.Oooooo0 = colorStateList;
        }
        this.OooooOO = c4991py.OooO0oo;
        this.OooooOo = c4991py.OooO;
        this.OooooO0 = c4991py.OooOO0;
        this.OoooooO = c4991py.OooOO0o;
        C2892o0o00Oo c2892o0o00Oo = this.OooOooO;
        if (c2892o0o00Oo != null) {
            c2892o0o00Oo.OooO0OO();
        }
        this.OooOooO = new C2892o0o00Oo(new OooO0O0(), c4991py.OooO0o0());
        c4991py.OooO0oo(this.OooO00o.getContext(), this.OooOooO);
        Ooooo0o();
    }

    public void o00oO0o(float f) {
        if (this.OoooooO != f) {
            this.OoooooO = f;
            Ooooo0o();
        }
    }

    public void o00ooo(int i, int i2, int i3, int i4) {
        if (OooooOO(this.OooO0oO, i, i2, i3, i4)) {
            return;
        }
        this.OooO0oO.set(i, i2, i3, i4);
        this.OoooOO0 = true;
    }

    public void o0O0O00(boolean z) {
        this.OooO0OO = z;
    }

    public final boolean o0OO00O(Typeface typeface) {
        C2892o0o00Oo c2892o0o00Oo = this.OooOooO;
        if (c2892o0o00Oo != null) {
            c2892o0o00Oo.OooO0OO();
        }
        if (this.OooOoo0 == typeface) {
            return false;
        }
        this.OooOoo0 = typeface;
        Typeface typefaceOooO0O0 = IC.OooO0O0(this.OooO00o.getContext().getResources().getConfiguration(), typeface);
        this.OooOoOO = typefaceOooO0O0;
        if (typefaceOooO0O0 == null) {
            typefaceOooO0O0 = this.OooOoo0;
        }
        this.OooOoO = typefaceOooO0O0;
        return true;
    }

    public void o0OOO0o(float f) {
        if (this.OooOO0o != f) {
            this.OooOO0o = f;
            Ooooo0o();
        }
    }

    public void o0Oo0oo(Typeface typeface) {
        if (o0OO00O(typeface)) {
            Ooooo0o();
        }
    }

    public void o0OoOo0(ColorStateList colorStateList) {
        if (this.OooOOOO != colorStateList) {
            this.OooOOOO = colorStateList;
            Ooooo0o();
        }
    }

    public final void o0ooOO0(float f) {
        this.o00Oo0 = f;
        C1864jG.o000Oo0(this.OooO00o);
    }

    public void o0ooOOo(ColorStateList colorStateList) {
        if (this.OooOOO != colorStateList) {
            this.OooOOO = colorStateList;
            Ooooo0o();
        }
    }

    public void o0ooOoO(int i) {
        if (this.OooOO0 != i) {
            this.OooOO0 = i;
            Ooooo0o();
        }
    }

    public void oo000o(@InterfaceC1485da Rect rect) {
        o00ooo(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void oo0o0Oo(float f) {
        float fOooO0Oo = B5.OooO0Oo(f, 0.0f, 1.0f);
        if (fOooO0Oo != this.OooO0O0) {
            this.OooO0O0 = fOooO0Oo;
            OooO0OO();
        }
    }

    public void ooOO(int i) {
        if (this.OooOO0O != i) {
            this.OooOO0O = i;
            Ooooo0o();
        }
    }
}
