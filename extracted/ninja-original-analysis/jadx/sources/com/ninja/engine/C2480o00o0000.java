package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: com.ninja.engine.o00o0000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class C2480o00o0000 {
    public static final String OooO0O0 = "AppCompatDrawableManag";
    public static final boolean OooO0OO = false;
    public static final PorterDuff.Mode OooO0Oo = PorterDuff.Mode.SRC_IN;
    public static C2480o00o0000 OooO0o0;
    public C0628Hm OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o00o0000$OooO00o */
    public class OooO00o implements C0628Hm.OooO0o {
        public final int[] OooO00o = {C5554yj.OooO0o.o0Oo0oo, C5554yj.OooO0o.o0ooOoO, C5554yj.OooO0o.OooO00o};
        public final int[] OooO0O0 = {C5554yj.OooO0o.OooOoO0, C5554yj.OooO0o.Oooooo, C5554yj.OooO0o.Oooo000, C5554yj.OooO0o.OooOoOO, C5554yj.OooO0o.OooOoo0, C5554yj.OooO0o.OooOooo, C5554yj.OooO0o.OooOooO};
        public final int[] OooO0OO = {C5554yj.OooO0o.o0ooOOo, C5554yj.OooO0o.o0OOO0o, C5554yj.OooO0o.OooOOo, C5554yj.OooO0o.oo000o, C5554yj.OooO0o.o00oO0o, C5554yj.OooO0o.o00oO0O, C5554yj.OooO0o.o0ooOO0};
        public final int[] OooO0Oo = {C5554yj.OooO0o.OoooOOo, C5554yj.OooO0o.OooOOOo, C5554yj.OooO0o.OoooOOO};
        public final int[] OooO0o0 = {C5554yj.OooO0o.o00o0O, C5554yj.OooO0o.o0OO00O};
        public final int[] OooO0o = {C5554yj.OooO0o.OooO0Oo, C5554yj.OooO0o.OooOO0, C5554yj.OooO0o.OooO0o0, C5554yj.OooO0o.OooOO0O};

        public final ColorStateList OooO(@InterfaceC1485da Context context) {
            return OooO0oo(context, Ty.OooO0Oo(context, C5554yj.OooO0O0.o000OOo));
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Code duplicated, block: B:26:0x0067 A[RETURN] */
        @Override // com.ninja.engine.C0628Hm.OooO0o
        public boolean OooO00o(@InterfaceC1485da Context context, int i, @InterfaceC1485da Drawable drawable) {
            PorterDuff.Mode mode;
            int i2;
            int iRound;
            boolean z;
            Drawable drawableMutate;
            PorterDuff.Mode mode2 = C2480o00o0000.OooO0Oo;
            if (!OooO0o(this.OooO00o, i)) {
                if (OooO0o(this.OooO0OO, i)) {
                    i2 = C5554yj.OooO0O0.o000000o;
                } else {
                    if (OooO0o(this.OooO0Oo, i)) {
                        mode2 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == C5554yj.OooO0o.Oooo0o0) {
                        mode = mode2;
                        z = true;
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                    } else if (i != C5554yj.OooO0o.OooOo00) {
                        mode = mode2;
                        i2 = 0;
                        iRound = -1;
                        z = false;
                    }
                    mode = mode2;
                    i2 = android.R.attr.colorBackground;
                    iRound = -1;
                    z = true;
                }
                if (z) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C2480o00o0000.OooO0o0(Ty.OooO0Oo(context, i2), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i2 = C5554yj.OooO0O0.o00000O0;
            mode = mode2;
            iRound = -1;
            z = true;
            if (z) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C2480o00o0000.OooO0o0(Ty.OooO0Oo(context, i2), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // com.ninja.engine.C0628Hm.OooO0o
        public PorterDuff.Mode OooO0O0(int i) {
            if (i == C5554yj.OooO0o.o00Oo0) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // com.ninja.engine.C0628Hm.OooO0o
        public Drawable OooO0OO(@InterfaceC1485da C0628Hm c0628Hm, @InterfaceC1485da Context context, int i) {
            int i2;
            if (i == C5554yj.OooO0o.OooOOo0) {
                return new LayerDrawable(new Drawable[]{c0628Hm.OooOO0(context, C5554yj.OooO0o.OooOOOo), c0628Hm.OooOO0(context, C5554yj.OooO0o.OooOOo)});
            }
            if (i == C5554yj.OooO0o.OoooOoO) {
                i2 = C5554yj.C5556OooO0o0.Oooooo;
            } else if (i == C5554yj.OooO0o.OoooOo0) {
                i2 = C5554yj.C5556OooO0o0.OoooooO;
            } else {
                if (i != C5554yj.OooO0o.OoooOoo) {
                    return null;
                }
                i2 = C5554yj.C5556OooO0o0.Ooooooo;
            }
            return OooOO0o(c0628Hm, context, i2);
        }

        @Override // com.ninja.engine.C0628Hm.OooO0o
        public ColorStateList OooO0Oo(@InterfaceC1485da Context context, int i) {
            if (i == C5554yj.OooO0o.OooOo0) {
                return C2503o00o0o0O.OooO00o(context, C5554yj.C5555OooO0Oo.OooOo0O);
            }
            if (i == C5554yj.OooO0o.o00Ooo) {
                return C2503o00o0o0O.OooO00o(context, C5554yj.C5555OooO0Oo.OooOoO0);
            }
            if (i == C5554yj.OooO0o.o00Oo0) {
                return OooOO0O(context);
            }
            if (i == C5554yj.OooO0o.OooO) {
                return OooOO0(context);
            }
            if (i == C5554yj.OooO0o.OooO0OO) {
                return OooO0oO(context);
            }
            if (i == C5554yj.OooO0o.OooO0oo) {
                return OooO(context);
            }
            if (i == C5554yj.OooO0o.Ooooooo || i == C5554yj.OooO0o.o0OoOo0) {
                return C2503o00o0o0O.OooO00o(context, C5554yj.C5555OooO0Oo.OooOo);
            }
            if (OooO0o(this.OooO0O0, i)) {
                return Ty.OooO0o(context, C5554yj.OooO0O0.o00000O0);
            }
            if (OooO0o(this.OooO0o0, i)) {
                return C2503o00o0o0O.OooO00o(context, C5554yj.C5555OooO0Oo.OooOo0);
            }
            if (OooO0o(this.OooO0o, i)) {
                return C2503o00o0o0O.OooO00o(context, C5554yj.C5555OooO0Oo.OooOo00);
            }
            if (i == C5554yj.OooO0o.Oooooo0) {
                return C2503o00o0o0O.OooO00o(context, C5554yj.C5555OooO0Oo.OooOo0o);
            }
            return null;
        }

        public final boolean OooO0o(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.ninja.engine.C0628Hm.OooO0o
        public boolean OooO0o0(@InterfaceC1485da Context context, int i, @InterfaceC1485da Drawable drawable) {
            LayerDrawable layerDrawable;
            Drawable drawableFindDrawableByLayerId;
            int i2;
            if (i == C5554yj.OooO0o.OoooooO) {
                layerDrawable = (LayerDrawable) drawable;
                OooOOO0(layerDrawable.findDrawableByLayerId(android.R.id.background), Ty.OooO0Oo(context, C5554yj.OooO0O0.o00000O0), C2480o00o0000.OooO0Oo);
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress);
                i2 = C5554yj.OooO0O0.o00000O0;
            } else {
                if (i != C5554yj.OooO0o.OoooOoO && i != C5554yj.OooO0o.OoooOo0 && i != C5554yj.OooO0o.OoooOoo) {
                    return false;
                }
                layerDrawable = (LayerDrawable) drawable;
                OooOOO0(layerDrawable.findDrawableByLayerId(android.R.id.background), Ty.OooO0OO(context, C5554yj.OooO0O0.o00000O0), C2480o00o0000.OooO0Oo);
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress);
                i2 = C5554yj.OooO0O0.o000000o;
            }
            OooOOO0(drawableFindDrawableByLayerId, Ty.OooO0Oo(context, i2), C2480o00o0000.OooO0Oo);
            OooOOO0(layerDrawable.findDrawableByLayerId(android.R.id.progress), Ty.OooO0Oo(context, C5554yj.OooO0O0.o000000o), C2480o00o0000.OooO0Oo);
            return true;
        }

        public final ColorStateList OooO0oO(@InterfaceC1485da Context context) {
            return OooO0oo(context, 0);
        }

        public final ColorStateList OooO0oo(@InterfaceC1485da Context context, @InterfaceC3158oO0000O int i) {
            int iOooO0Oo = Ty.OooO0Oo(context, C5554yj.OooO0O0.o00000);
            return new ColorStateList(new int[][]{Ty.OooO0OO, Ty.OooO0o, Ty.OooO0Oo, Ty.OooOO0}, new int[]{Ty.OooO0OO(context, C5554yj.OooO0O0.o000000O), C3179oO000o0o.OooOo0O(iOooO0Oo, i), C3179oO000o0o.OooOo0O(iOooO0Oo, i), i});
        }

        public final ColorStateList OooOO0(@InterfaceC1485da Context context) {
            return OooO0oo(context, Ty.OooO0Oo(context, C5554yj.OooO0O0.o000000O));
        }

        public final ColorStateList OooOO0O(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListOooO0o = Ty.OooO0o(context, C5554yj.OooO0O0.o00000o0);
            if (colorStateListOooO0o == null || !colorStateListOooO0o.isStateful()) {
                iArr[0] = Ty.OooO0OO;
                iArr2[0] = Ty.OooO0OO(context, C5554yj.OooO0O0.o00000o0);
                iArr[1] = Ty.OooO0oO;
                iArr2[1] = Ty.OooO0Oo(context, C5554yj.OooO0O0.o000000o);
                iArr[2] = Ty.OooOO0;
                iArr2[2] = Ty.OooO0Oo(context, C5554yj.OooO0O0.o00000o0);
            } else {
                int[] iArr3 = Ty.OooO0OO;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListOooO0o.getColorForState(iArr3, 0);
                iArr[1] = Ty.OooO0oO;
                iArr2[1] = Ty.OooO0Oo(context, C5554yj.OooO0O0.o000000o);
                iArr[2] = Ty.OooOO0;
                iArr2[2] = colorStateListOooO0o.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        public final LayerDrawable OooOO0o(@InterfaceC1485da C0628Hm c0628Hm, @InterfaceC1485da Context context, @InterfaceC3522oOO0o0oo int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableOooOO0 = c0628Hm.OooOO0(context, C5554yj.OooO0o.ooOO);
            Drawable drawableOooOO1 = c0628Hm.OooOO0(context, C5554yj.OooO0o.o00O0O);
            if ((drawableOooOO0 instanceof BitmapDrawable) && drawableOooOO0.getIntrinsicWidth() == dimensionPixelSize && drawableOooOO0.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableOooOO0;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableOooOO0.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableOooOO0.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableOooOO1 instanceof BitmapDrawable) && drawableOooOO1.getIntrinsicWidth() == dimensionPixelSize && drawableOooOO1.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableOooOO1;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableOooOO1.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableOooOO1.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        public final void OooOOO0(Drawable drawable, int i, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C2480o00o0000.OooO0Oo;
            }
            drawableMutate.setColorFilter(C2480o00o0000.OooO0o0(i, mode));
        }
    }

    public static synchronized void OooO() {
        if (OooO0o0 == null) {
            C2480o00o0000 c2480o00o0000 = new C2480o00o0000();
            OooO0o0 = c2480o00o0000;
            c2480o00o0000.OooO00o = C0628Hm.OooO0oo();
            OooO0o0.OooO00o.OooOo0(new OooO00o());
        }
    }

    public static synchronized C2480o00o0000 OooO0O0() {
        try {
            if (OooO0o0 == null) {
                OooO();
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO0o0;
    }

    public static synchronized PorterDuffColorFilter OooO0o0(int i, PorterDuff.Mode mode) {
        return C0628Hm.OooOO0o(i, mode);
    }

    public static void OooOO0(Drawable drawable, Qz qz, int[] iArr) {
        C0628Hm.OooOo0o(drawable, qz, iArr);
    }

    public synchronized Drawable OooO0OO(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        return this.OooO00o.OooOO0(context, i);
    }

    public synchronized Drawable OooO0Oo(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, boolean z) {
        return this.OooO00o.OooOO0O(context, i, z);
    }

    public synchronized ColorStateList OooO0o(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        return this.OooO00o.OooOOO0(context, i);
    }

    public synchronized void OooO0oO(@InterfaceC1485da Context context) {
        this.OooO00o.OooOOoo(context);
    }

    public synchronized Drawable OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da NF nf, @InterfaceC3612oOOOo00 int i) {
        return this.OooO00o.OooOo00(context, nf, i);
    }

    public boolean OooOO0O(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC1485da Drawable drawable) {
        return this.OooO00o.OooOo(context, i, drawable);
    }
}
