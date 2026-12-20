package com.ninja.engine;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.app.framework.utils.ShellUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Iy extends AbstractC2699o0OO00oo {
    public final StringBuilder OooOooO;
    public final RectF OooOooo;

    @InterfaceC0711Ka
    public o0OO00OO<Integer, Integer> Oooo;
    public final Map<C4149oo00Oo0o, List<C3254oO00ooOO>> Oooo0;
    public final Matrix Oooo000;
    public final Paint Oooo00O;
    public final Paint Oooo00o;
    public final C4579ooOOoO00<String> Oooo0O0;
    public final Hy Oooo0OO;
    public final C1517e Oooo0o;
    public final C1937k Oooo0o0;

    @InterfaceC0711Ka
    public o0OO00OO<Integer, Integer> Oooo0oO;

    @InterfaceC0711Ka
    public o0OO00OO<Integer, Integer> Oooo0oo;

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> OoooO;

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> OoooO0;

    @InterfaceC0711Ka
    public o0OO00OO<Integer, Integer> OoooO00;

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> OoooO0O;

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> OoooOO0;

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> OoooOOO;

    @InterfaceC0711Ka
    public o0OO00OO<Float, Float> o000oOoO;

    public class OooO00o extends Paint {
        public OooO00o(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    public class OooO0O0 extends Paint {
        public OooO0O0(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    public static /* synthetic */ class OooO0OO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C3599oOOOOO.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[C3599oOOOOO.OooO00o.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C3599oOOOOO.OooO00o.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C3599oOOOOO.OooO00o.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Iy(C1937k c1937k, O00O00 o00o00) {
        C2366o00O000o c2366o00O000o;
        C2366o00O000o c2366o00O000o2;
        C2364o00O000 c2364o00O000;
        C2364o00O000 c2364o00O001;
        super(c1937k, o00o00);
        this.OooOooO = new StringBuilder(2);
        this.OooOooo = new RectF();
        this.Oooo000 = new Matrix();
        this.Oooo00O = new OooO00o(1);
        this.Oooo00o = new OooO0O0(1);
        this.Oooo0 = new HashMap();
        this.Oooo0O0 = new C4579ooOOoO00<>();
        this.Oooo0o0 = c1937k;
        this.Oooo0o = o00o00.OooO00o();
        Hy hyOooO00o = o00o00.OooOOo0().OooO00o();
        this.Oooo0OO = hyOooO00o;
        hyOooO00o.OooO00o(this);
        OooOO0(hyOooO00o);
        C2362o00O0 c2362o00O0OooOOo = o00o00.OooOOo();
        if (c2362o00O0OooOOo != null && (c2364o00O001 = c2362o00O0OooOOo.OooO00o) != null) {
            o0OO00OO<Integer, Integer> o0oo00ooOooO00o = c2364o00O001.OooO00o();
            this.Oooo0oO = o0oo00ooOooO00o;
            o0oo00ooOooO00o.OooO00o(this);
            OooOO0(this.Oooo0oO);
        }
        if (c2362o00O0OooOOo != null && (c2364o00O000 = c2362o00O0OooOOo.OooO0O0) != null) {
            o0OO00OO<Integer, Integer> o0oo00ooOooO00o2 = c2364o00O000.OooO00o();
            this.Oooo = o0oo00ooOooO00o2;
            o0oo00ooOooO00o2.OooO00o(this);
            OooOO0(this.Oooo);
        }
        if (c2362o00O0OooOOo != null && (c2366o00O000o2 = c2362o00O0OooOOo.OooO0OO) != null) {
            o0OO00OO<Float, Float> o0oo00ooOooO00o3 = c2366o00O000o2.OooO00o();
            this.OoooO0 = o0oo00ooOooO00o3;
            o0oo00ooOooO00o3.OooO00o(this);
            OooOO0(this.OoooO0);
        }
        if (c2362o00O0OooOOo == null || (c2366o00O000o = c2362o00O0OooOOo.OooO0Oo) == null) {
            return;
        }
        o0OO00OO<Float, Float> o0oo00ooOooO00o4 = c2366o00O000o.OooO00o();
        this.OoooO = o0oo00ooOooO00o4;
        o0oo00ooOooO00o4.OooO00o(this);
        OooOO0(this.OoooO);
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC3646oOOOooO0
    public void OooO0OO(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0OO(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.Oooo0o.OooO0O0().width(), this.Oooo0o.OooO0O0().height());
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo, com.ninja.engine.InterfaceC4916oooooo0O
    public <T> void OooO0o0(T t, @InterfaceC0711Ka F<T> f) {
        o0OO00OO<?, ?> o0oo00oo;
        super.OooO0o0(t, f);
        if (t == InterfaceC5509y.OooO00o) {
            o0OO00OO<Integer, Integer> o0oo00oo2 = this.Oooo0oo;
            if (o0oo00oo2 != null) {
                OooOooO(o0oo00oo2);
            }
            if (f == null) {
                this.Oooo0oo = null;
                return;
            }
            C5595zF c5595zF = new C5595zF(f);
            this.Oooo0oo = c5595zF;
            c5595zF.OooO00o(this);
            o0oo00oo = this.Oooo0oo;
        } else if (t == InterfaceC5509y.OooO0O0) {
            o0OO00OO<Integer, Integer> o0oo00oo3 = this.OoooO00;
            if (o0oo00oo3 != null) {
                OooOooO(o0oo00oo3);
            }
            if (f == null) {
                this.OoooO00 = null;
                return;
            }
            C5595zF c5595zF2 = new C5595zF(f);
            this.OoooO00 = c5595zF2;
            c5595zF2.OooO00o(this);
            o0oo00oo = this.OoooO00;
        } else if (t == InterfaceC5509y.OooOOo0) {
            o0OO00OO<Float, Float> o0oo00oo4 = this.OoooO0O;
            if (o0oo00oo4 != null) {
                OooOooO(o0oo00oo4);
            }
            if (f == null) {
                this.OoooO0O = null;
                return;
            }
            C5595zF c5595zF3 = new C5595zF(f);
            this.OoooO0O = c5595zF3;
            c5595zF3.OooO00o(this);
            o0oo00oo = this.OoooO0O;
        } else if (t == InterfaceC5509y.OooOOo) {
            o0OO00OO<Float, Float> o0oo00oo5 = this.OoooOO0;
            if (o0oo00oo5 != null) {
                OooOooO(o0oo00oo5);
            }
            if (f == null) {
                this.OoooOO0 = null;
                return;
            }
            C5595zF c5595zF4 = new C5595zF(f);
            this.OoooOO0 = c5595zF4;
            c5595zF4.OooO00o(this);
            o0oo00oo = this.OoooOO0;
        } else {
            if (t != InterfaceC5509y.OooOooO) {
                return;
            }
            o0OO00OO<Float, Float> o0oo00oo6 = this.OoooOOO;
            if (o0oo00oo6 != null) {
                OooOooO(o0oo00oo6);
            }
            if (f == null) {
                this.OoooOOO = null;
                return;
            }
            C5595zF c5595zF5 = new C5595zF(f);
            this.OoooOOO = c5595zF5;
            c5595zF5.OooO00o(this);
            o0oo00oo = this.OoooOOO;
        }
        OooOO0(o0oo00oo);
    }

    @Override // com.ninja.engine.AbstractC2699o0OO00oo
    public void OooOo0(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.Oooo0o0.o00000OO()) {
            canvas.concat(matrix);
        }
        C3599oOOOOO c3599oOOOOOOooO0oo = this.Oooo0OO.OooO0oo();
        C4143oo00OOoo c4143oo00OOoo = this.Oooo0o.OooO0oO().get(c3599oOOOOOOooO0oo.OooO0O0);
        if (c4143oo00OOoo == null) {
            canvas.restore();
            return;
        }
        o0OO00OO<Integer, Integer> o0oo00oo = this.Oooo0oo;
        if (o0oo00oo == null && (o0oo00oo = this.Oooo0oO) == null) {
            this.Oooo00O.setColor(c3599oOOOOOOooO0oo.OooO0oo);
        } else {
            this.Oooo00O.setColor(o0oo00oo.OooO0oo().intValue());
        }
        o0OO00OO<Integer, Integer> o0oo00oo2 = this.OoooO00;
        if (o0oo00oo2 == null && (o0oo00oo2 = this.Oooo) == null) {
            this.Oooo00o.setColor(c3599oOOOOOOooO0oo.OooO);
        } else {
            this.Oooo00o.setColor(o0oo00oo2.OooO0oo().intValue());
        }
        int iIntValue = ((this.OooOo0O.OooO0oo() == null ? 100 : this.OooOo0O.OooO0oo().OooO0oo().intValue()) * 255) / 100;
        this.Oooo00O.setAlpha(iIntValue);
        this.Oooo00o.setAlpha(iIntValue);
        o0OO00OO<Float, Float> o0oo00oo3 = this.OoooO0O;
        if (o0oo00oo3 == null && (o0oo00oo3 = this.OoooO0) == null) {
            this.Oooo00o.setStrokeWidth(c3599oOOOOOOooO0oo.OooOO0 * C1862jF.OooO0o0() * C1862jF.OooO0oO(matrix));
        } else {
            this.Oooo00o.setStrokeWidth(o0oo00oo3.OooO0oo().floatValue());
        }
        if (this.Oooo0o0.o00000OO()) {
            OoooO(c3599oOOOOOOooO0oo, matrix, c4143oo00OOoo, canvas);
        } else {
            OoooOO0(c3599oOOOOOOooO0oo, c4143oo00OOoo, matrix, canvas);
        }
        canvas.restore();
    }

    public final void Oooo(String str, C3599oOOOOO c3599oOOOOO, Canvas canvas) {
        Paint paint;
        if (c3599oOOOOO.OooOO0O) {
            Oooo0oO(str, this.Oooo00O, canvas);
            paint = this.Oooo00o;
        } else {
            Oooo0oO(str, this.Oooo00o, canvas);
            paint = this.Oooo00O;
        }
        Oooo0oO(str, paint, canvas);
    }

    public final String Oooo0o(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!OoooOo0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.Oooo0O0.OooO0o(j)) {
            return this.Oooo0O0.OooOO0(j);
        }
        this.OooOooO.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.OooOooO.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.OooOooO.toString();
        this.Oooo0O0.OooOo00(j, string);
        return string;
    }

    public final void Oooo0o0(C3599oOOOOO.OooO00o oooO00o, Canvas canvas, float f) {
        float f2;
        int i = OooO0OO.OooO00o[oooO00o.ordinal()];
        if (i == 2) {
            f2 = -f;
        } else if (i != 3) {
            return;
        } else {
            f2 = (-f) / 2.0f;
        }
        canvas.translate(f2, 0.0f);
    }

    public final void Oooo0oO(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void Oooo0oo(C4149oo00Oo0o c4149oo00Oo0o, Matrix matrix, float f, C3599oOOOOO c3599oOOOOO, Canvas canvas) {
        Paint paint;
        List<C3254oO00ooOO> listO000oOoO = o000oOoO(c4149oo00Oo0o);
        for (int i = 0; i < listO000oOoO.size(); i++) {
            Path pathOooO0oO = listO000oOoO.get(i).OooO0oO();
            pathOooO0oO.computeBounds(this.OooOooo, false);
            this.Oooo000.set(matrix);
            this.Oooo000.preTranslate(0.0f, (-c3599oOOOOO.OooO0oO) * C1862jF.OooO0o0());
            this.Oooo000.preScale(f, f);
            pathOooO0oO.transform(this.Oooo000);
            if (c3599oOOOOO.OooOO0O) {
                OoooO0(pathOooO0oO, this.Oooo00O, canvas);
                paint = this.Oooo00o;
            } else {
                OoooO0(pathOooO0oO, this.Oooo00o, canvas);
                paint = this.Oooo00O;
            }
            OoooO0(pathOooO0oO, paint, canvas);
        }
    }

    public final void OoooO(C3599oOOOOO c3599oOOOOO, Matrix matrix, C4143oo00OOoo c4143oo00OOoo, Canvas canvas) {
        o0OO00OO<Float, Float> o0oo00oo = this.OoooOOO;
        float fFloatValue = ((o0oo00oo == null && (o0oo00oo = this.o000oOoO) == null) ? c3599oOOOOO.OooO0OO : o0oo00oo.OooO0oo().floatValue()) / 100.0f;
        float fOooO0oO = C1862jF.OooO0oO(matrix);
        String str = c3599oOOOOO.OooO00o;
        float fOooO0o0 = c3599oOOOOO.OooO0o * C1862jF.OooO0o0();
        List<String> listOoooOOo = OoooOOo(str);
        int size = listOoooOOo.size();
        for (int i = 0; i < size; i++) {
            String str2 = listOoooOOo.get(i);
            float fOoooOOO = OoooOOO(str2, c4143oo00OOoo, fFloatValue, fOooO0oO);
            canvas.save();
            Oooo0o0(c3599oOOOOO.OooO0Oo, canvas, fOoooOOO);
            canvas.translate(0.0f, (i * fOooO0o0) - (((size - 1) * fOooO0o0) / 2.0f));
            OoooO0O(str2, c3599oOOOOO, matrix, c4143oo00OOoo, canvas, fOooO0oO, fFloatValue);
            canvas.restore();
        }
    }

    public final void OoooO0(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void OoooO00(String str, C3599oOOOOO c3599oOOOOO, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strOooo0o = Oooo0o(str, length);
            length += strOooo0o.length();
            Oooo(strOooo0o, c3599oOOOOO, canvas);
            canvas.translate(this.Oooo00O.measureText(strOooo0o) + f, 0.0f);
        }
    }

    public final void OoooO0O(String str, C3599oOOOOO c3599oOOOOO, Matrix matrix, C4143oo00OOoo c4143oo00OOoo, Canvas canvas, float f, float f2) {
        for (int i = 0; i < str.length(); i++) {
            C4149oo00Oo0o c4149oo00Oo0oOooOO0 = this.Oooo0o.OooO0OO().OooOO0(C4149oo00Oo0o.OooO0o0(str.charAt(i), c4143oo00OOoo.OooO0O0(), c4143oo00OOoo.OooO0Oo()));
            if (c4149oo00Oo0oOooOO0 != null) {
                Oooo0oo(c4149oo00Oo0oOooOO0, matrix, f2, c3599oOOOOO, canvas);
                float fOooO0Oo = ((float) c4149oo00Oo0oOooOO0.OooO0Oo()) * f2 * C1862jF.OooO0o0() * f;
                float fFloatValue = c3599oOOOOO.OooO0o0 / 10.0f;
                o0OO00OO<Float, Float> o0oo00oo = this.OoooOO0;
                if (o0oo00oo != null || (o0oo00oo = this.OoooO) != null) {
                    fFloatValue += o0oo00oo.OooO0oo().floatValue();
                }
                canvas.translate(fOooO0Oo + (fFloatValue * f), 0.0f);
            }
        }
    }

    public final void OoooOO0(C3599oOOOOO c3599oOOOOO, C4143oo00OOoo c4143oo00OOoo, Matrix matrix, Canvas canvas) {
        C1862jF.OooO0oO(matrix);
        Typeface typefaceOooo0oo = this.Oooo0o0.Oooo0oo(c4143oo00OOoo.OooO0O0(), c4143oo00OOoo.OooO0Oo());
        if (typefaceOooo0oo == null) {
            return;
        }
        String strOooO0O0 = c3599oOOOOO.OooO00o;
        C5199sy c5199syOooo0oO = this.Oooo0o0.Oooo0oO();
        if (c5199syOooo0oO != null) {
            strOooO0O0 = c5199syOooo0oO.OooO0O0(strOooO0O0);
        }
        this.Oooo00O.setTypeface(typefaceOooo0oo);
        o0OO00OO<Float, Float> o0oo00oo = this.OoooOOO;
        float fFloatValue = (o0oo00oo == null && (o0oo00oo = this.o000oOoO) == null) ? c3599oOOOOO.OooO0OO : o0oo00oo.OooO0oo().floatValue();
        this.Oooo00O.setTextSize(C1862jF.OooO0o0() * fFloatValue);
        this.Oooo00o.setTypeface(this.Oooo00O.getTypeface());
        this.Oooo00o.setTextSize(this.Oooo00O.getTextSize());
        float fOooO0o0 = c3599oOOOOO.OooO0o * C1862jF.OooO0o0();
        float fFloatValue2 = c3599oOOOOO.OooO0o0 / 10.0f;
        o0OO00OO<Float, Float> o0oo00oo2 = this.OoooOO0;
        if (o0oo00oo2 != null || (o0oo00oo2 = this.OoooO) != null) {
            fFloatValue2 += o0oo00oo2.OooO0oo().floatValue();
        }
        float fOooO0o1 = ((fFloatValue2 * C1862jF.OooO0o0()) * fFloatValue) / 100.0f;
        List<String> listOoooOOo = OoooOOo(strOooO0O0);
        int size = listOoooOOo.size();
        for (int i = 0; i < size; i++) {
            String str = listOoooOOo.get(i);
            float fMeasureText = this.Oooo00o.measureText(str) + ((str.length() - 1) * fOooO0o1);
            canvas.save();
            Oooo0o0(c3599oOOOOO.OooO0Oo, canvas, fMeasureText);
            canvas.translate(0.0f, (i * fOooO0o0) - (((size - 1) * fOooO0o0) / 2.0f));
            OoooO00(str, c3599oOOOOO, canvas, fOooO0o1);
            canvas.restore();
        }
    }

    public final float OoooOOO(String str, C4143oo00OOoo c4143oo00OOoo, float f, float f2) {
        float fOooO0Oo = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            C4149oo00Oo0o c4149oo00Oo0oOooOO0 = this.Oooo0o.OooO0OO().OooOO0(C4149oo00Oo0o.OooO0o0(str.charAt(i), c4143oo00OOoo.OooO0O0(), c4143oo00OOoo.OooO0Oo()));
            if (c4149oo00Oo0oOooOO0 != null) {
                fOooO0Oo = (float) (((double) fOooO0Oo) + (c4149oo00Oo0oOooOO0.OooO0Oo() * ((double) f) * ((double) C1862jF.OooO0o0()) * ((double) f2)));
            }
        }
        return fOooO0Oo;
    }

    public final List<String> OoooOOo(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll(ShellUtils.COMMAND_LINE_END, "\r").split("\r"));
    }

    public final boolean OoooOo0(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 19;
    }

    public final List<C3254oO00ooOO> o000oOoO(C4149oo00Oo0o c4149oo00Oo0o) {
        if (this.Oooo0.containsKey(c4149oo00Oo0o)) {
            return this.Oooo0.get(c4149oo00Oo0o);
        }
        List<C0963Pq> listOooO00o = c4149oo00Oo0o.OooO00o();
        int size = listOooO00o.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new C3254oO00ooOO(this.Oooo0o0, this, listOooO00o.get(i)));
        }
        this.Oooo0.put(c4149oo00Oo0o, arrayList);
        return arrayList;
    }
}
