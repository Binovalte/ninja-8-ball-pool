package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.Ml, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0783Ml<TranscodeType> extends AbstractC2771o0OOooO0<C0783Ml<TranscodeType>> implements Cloneable, K6<C0783Ml<TranscodeType>> {
    public static final C1133Vl o0O0O00 = new C1133Vl().OooOoO(AbstractC3541oOO0oo0o.OooO0OO).o00000O0(EnumC0594Gh.LOW).o0000O00(true);
    public final Context o00Oo0;
    public final ComponentCallbacks2C1054Sl o00Ooo;
    public final Class<TranscodeType> o00o0O;

    @InterfaceC0711Ka
    public Object o00oO0O;

    @InterfaceC1485da
    public AbstractC5150sB<?, ? super TranscodeType> o00oO0o;
    public final com.bumptech.glide.OooO00o o00ooo;
    public boolean o0OO00O;

    @InterfaceC0711Ka
    public Float o0OOO0o;
    public boolean o0Oo0oo;

    @InterfaceC0711Ka
    public List<InterfaceC1008Rl<TranscodeType>> o0ooOO0;

    @InterfaceC0711Ka
    public C0783Ml<TranscodeType> o0ooOOo;

    @InterfaceC0711Ka
    public C0783Ml<TranscodeType> o0ooOoO;
    public final com.bumptech.glide.OooO0OO oo000o;
    public boolean oo0o0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.Ml$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[EnumC0594Gh.values().length];
            OooO0O0 = iArr;
            try {
                iArr[EnumC0594Gh.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0O0[EnumC0594Gh.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO0O0[EnumC0594Gh.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO0O0[EnumC0594Gh.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            OooO00o = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                OooO00o[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                OooO00o[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public C0783Ml(@InterfaceC1485da com.bumptech.glide.OooO00o oooO00o, ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl, Class<TranscodeType> cls, Context context) {
        this.o0Oo0oo = true;
        this.o00ooo = oooO00o;
        this.o00Ooo = componentCallbacks2C1054Sl;
        this.o00o0O = cls;
        this.o00Oo0 = context;
        this.o00oO0o = componentCallbacks2C1054Sl.Oooo0O0(cls);
        this.oo000o = oooO00o.OooOO0O();
        o000O0O(componentCallbacks2C1054Sl.Oooo00o());
        OooOO0(componentCallbacks2C1054Sl.Oooo0());
    }

    @Override // com.ninja.engine.AbstractC2771o0OOooO0
    public boolean equals(Object obj) {
        if (!(obj instanceof C0783Ml)) {
            return false;
        }
        C0783Ml c0783Ml = (C0783Ml) obj;
        return super.equals(c0783Ml) && Objects.equals(this.o00o0O, c0783Ml.o00o0O) && this.o00oO0o.equals(c0783Ml.o00oO0o) && Objects.equals(this.o00oO0O, c0783Ml.o00oO0O) && Objects.equals(this.o0ooOO0, c0783Ml.o0ooOO0) && Objects.equals(this.o0ooOOo, c0783Ml.o0ooOOo) && Objects.equals(this.o0ooOoO, c0783Ml.o0ooOoO) && Objects.equals(this.o0OOO0o, c0783Ml.o0OOO0o) && this.o0Oo0oo == c0783Ml.o0Oo0oo && this.o0OO00O == c0783Ml.o0OO00O;
    }

    @Override // com.ninja.engine.AbstractC2771o0OOooO0
    public int hashCode() {
        return C1465dF.OooOo00(this.o0OO00O, C1465dF.OooOo00(this.o0Oo0oo, C1465dF.OooOOo(this.o0OOO0o, C1465dF.OooOOo(this.o0ooOoO, C1465dF.OooOOo(this.o0ooOOo, C1465dF.OooOOo(this.o0ooOO0, C1465dF.OooOOo(this.o00oO0O, C1465dF.OooOOo(this.o00oO0o, C1465dF.OooOOo(this.o00o0O, super.hashCode())))))))));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o000(Object obj) {
        return o0000ooO(obj == null ? null : o0000oOO().OooOOO(obj));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o0000Oo(@InterfaceC0711Ka InterfaceC1008Rl<TranscodeType> interfaceC1008Rl) {
        if (OooooOo()) {
            return clone().o0000Oo(interfaceC1008Rl);
        }
        if (interfaceC1008Rl != null) {
            if (this.o0ooOO0 == null) {
                this.o0ooOO0 = new ArrayList();
            }
            this.o0ooOO0.add(interfaceC1008Rl);
        }
        return o0000Ooo();
    }

    @Override // com.ninja.engine.AbstractC2771o0OOooO0
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000OoO, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooOO0(@InterfaceC1485da AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0) {
        C1760hh.OooO0o0(abstractC2771o0OOooO0);
        return (C0783Ml) super.OooOO0(abstractC2771o0OOooO0);
    }

    public final InterfaceC0751Ll o0000o(Object obj, Nx<TranscodeType> nx, InterfaceC1008Rl<TranscodeType> interfaceC1008Rl, @InterfaceC0711Ka InterfaceC0849Ol interfaceC0849Ol, AbstractC5150sB<?, ? super TranscodeType> abstractC5150sB, EnumC0594Gh enumC0594Gh, int i, int i2, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, Executor executor) {
        C0783Ml<TranscodeType> c0783Ml = this.o0ooOOo;
        if (c0783Ml == null) {
            if (this.o0OOO0o == null) {
                return o000Oo0O(obj, nx, interfaceC1008Rl, abstractC2771o0OOooO0, interfaceC0849Ol, abstractC5150sB, enumC0594Gh, i, i2, executor);
            }
            C5056qz c5056qz = new C5056qz(obj, interfaceC0849Ol);
            c5056qz.OooOOOo(o000Oo0O(obj, nx, interfaceC1008Rl, abstractC2771o0OOooO0, c5056qz, abstractC5150sB, enumC0594Gh, i, i2, executor), o000Oo0O(obj, nx, interfaceC1008Rl, abstractC2771o0OOooO0.clone().o0000(this.o0OOO0o.floatValue()), c5056qz, abstractC5150sB, o000Ooo(enumC0594Gh), i, i2, executor));
            return c5056qz;
        }
        if (this.oo0o0Oo) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC5150sB<?, ? super TranscodeType> abstractC5150sB2 = c0783Ml.o0Oo0oo ? abstractC5150sB : c0783Ml.o00oO0o;
        EnumC0594Gh enumC0594GhOoooOOo = c0783Ml.o0OoOo0() ? this.o0ooOOo.OoooOOo() : o000Ooo(enumC0594Gh);
        int iOoooOO0 = this.o0ooOOo.OoooOO0();
        int iOoooO = this.o0ooOOo.OoooO();
        if (C1465dF.OooOo(i, i2) && !this.o0ooOOo.o00oO0o()) {
            iOoooOO0 = abstractC2771o0OOooO0.OoooOO0();
            iOoooO = abstractC2771o0OOooO0.OoooO();
        }
        C5056qz c5056qz2 = new C5056qz(obj, interfaceC0849Ol);
        InterfaceC0751Ll interfaceC0751LlO000Oo0O = o000Oo0O(obj, nx, interfaceC1008Rl, abstractC2771o0OOooO0, c5056qz2, abstractC5150sB, enumC0594Gh, i, i2, executor);
        this.oo0o0Oo = true;
        C0783Ml<TranscodeType> c0783Ml2 = this.o0ooOOo;
        InterfaceC0751Ll interfaceC0751LlO0000o0o = c0783Ml2.o0000o0o(obj, nx, interfaceC1008Rl, c5056qz2, abstractC5150sB2, enumC0594GhOoooOOo, iOoooOO0, iOoooO, c0783Ml2, executor);
        this.oo0o0Oo = false;
        c5056qz2.OooOOOo(interfaceC0751LlO000Oo0O, interfaceC0751LlO0000o0o);
        return c5056qz2;
    }

    public final C0783Ml<TranscodeType> o0000o0(C0783Ml<TranscodeType> c0783Ml) {
        return c0783Ml.o0000oo(this.o00Oo0.getTheme()).o00000oo(C2353o000ooo0.OooO0OO(this.o00Oo0));
    }

    public final InterfaceC0751Ll o0000o0O(Nx<TranscodeType> nx, @InterfaceC0711Ka InterfaceC1008Rl<TranscodeType> interfaceC1008Rl, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, Executor executor) {
        return o0000o0o(new Object(), nx, interfaceC1008Rl, null, this.o00oO0o, abstractC2771o0OOooO0.OoooOOo(), abstractC2771o0OOooO0.OoooOO0(), abstractC2771o0OOooO0.OoooO(), abstractC2771o0OOooO0, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC0751Ll o0000o0o(Object obj, Nx<TranscodeType> nx, @InterfaceC0711Ka InterfaceC1008Rl<TranscodeType> interfaceC1008Rl, @InterfaceC0711Ka InterfaceC0849Ol interfaceC0849Ol, AbstractC5150sB<?, ? super TranscodeType> abstractC5150sB, EnumC0594Gh enumC0594Gh, int i, int i2, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, Executor executor) {
        InterfaceC0849Ol interfaceC0849Ol2;
        InterfaceC0849Ol c3821oOoO0ooo;
        if (this.o0ooOoO != null) {
            c3821oOoO0ooo = new C3821oOoO0ooo(obj, interfaceC0849Ol);
            interfaceC0849Ol2 = c3821oOoO0ooo;
        } else {
            interfaceC0849Ol2 = null;
            c3821oOoO0ooo = interfaceC0849Ol;
        }
        InterfaceC0751Ll interfaceC0751LlO0000o = o0000o(obj, nx, interfaceC1008Rl, c3821oOoO0ooo, abstractC5150sB, enumC0594Gh, i, i2, abstractC2771o0OOooO0, executor);
        if (interfaceC0849Ol2 == null) {
            return interfaceC0751LlO0000o;
        }
        int iOoooOO0 = this.o0ooOoO.OoooOO0();
        int iOoooO = this.o0ooOoO.OoooO();
        if (C1465dF.OooOo(i, i2) && !this.o0ooOoO.o00oO0o()) {
            iOoooOO0 = abstractC2771o0OOooO0.OoooOO0();
            iOoooO = abstractC2771o0OOooO0.OoooO();
        }
        C0783Ml<TranscodeType> c0783Ml = this.o0ooOoO;
        C3821oOoO0ooo c3821oOoO0ooo2 = interfaceC0849Ol2;
        c3821oOoO0ooo2.OooOOo0(interfaceC0751LlO0000o, c0783Ml.o0000o0o(obj, nx, interfaceC1008Rl, c3821oOoO0ooo2, c0783Ml.o00oO0o, c0783Ml.OoooOOo(), iOoooOO0, iOoooO, this.o0ooOoO, executor));
        return c3821oOoO0ooo2;
    }

    @Override // com.ninja.engine.AbstractC2771o0OOooO0
    @InterfaceC3024o0oOooo0
    /* JADX INFO: renamed from: o0000oO0, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> clone() {
        C0783Ml<TranscodeType> c0783Ml = (C0783Ml) super.clone();
        c0783Ml.o00oO0o = c0783Ml.o00oO0o.clone();
        if (c0783Ml.o0ooOO0 != null) {
            c0783Ml.o0ooOO0 = new ArrayList(c0783Ml.o0ooOO0);
        }
        C0783Ml<TranscodeType> c0783Ml2 = c0783Ml.o0ooOOo;
        if (c0783Ml2 != null) {
            c0783Ml.o0ooOOo = c0783Ml2.clone();
        }
        C0783Ml<TranscodeType> c0783Ml3 = c0783Ml.o0ooOoO;
        if (c0783Ml3 != null) {
            c0783Ml.o0ooOoO = c0783Ml3.clone();
        }
        return c0783Ml;
    }

    public final C0783Ml<TranscodeType> o0000oOO() {
        return clone().o0000ooO(null).o000OooO(null);
    }

    @InterfaceC3024o0oOooo0
    @Deprecated
    public InterfaceFutureC4263oo0Oo00<File> o0000oOo(int i, int i2) {
        return o000O000().o000OoOo(i, i2);
    }

    @InterfaceC3024o0oOooo0
    @Deprecated
    public <Y extends Nx<File>> Y o0000oo0(@InterfaceC1485da Y y) {
        return (Y) o000O000().o000O00(y);
    }

    @InterfaceC1485da
    public C0783Ml<TranscodeType> o0000ooO(@InterfaceC0711Ka C0783Ml<TranscodeType> c0783Ml) {
        if (OooooOo()) {
            return clone().o0000ooO(c0783Ml);
        }
        this.o0ooOoO = c0783Ml;
        return o0000Ooo();
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000O, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooO0o(@InterfaceC0711Ka File file) {
        return o000OOoO(file);
    }

    @InterfaceC1485da
    public <Y extends Nx<TranscodeType>> Y o000O0(@InterfaceC1485da Y y, @InterfaceC0711Ka InterfaceC1008Rl<TranscodeType> interfaceC1008Rl, Executor executor) {
        return (Y) o000O00O(y, interfaceC1008Rl, this, executor);
    }

    @InterfaceC1485da
    public <Y extends Nx<TranscodeType>> Y o000O00(@InterfaceC1485da Y y) {
        return (Y) o000O0(y, null, C3852oOoOOo00.OooO0O0());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<File> o000O000() {
        return new C0783Ml(File.class, this).OooOO0(o0O0O00);
    }

    public final <Y extends Nx<TranscodeType>> Y o000O00O(@InterfaceC1485da Y y, @InterfaceC0711Ka InterfaceC1008Rl<TranscodeType> interfaceC1008Rl, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, Executor executor) {
        C1760hh.OooO0o0(y);
        if (!this.o0OO00O) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC0751Ll interfaceC0751LlO0000o0O = o0000o0O(y, interfaceC1008Rl, abstractC2771o0OOooO0, executor);
        InterfaceC0751Ll interfaceC0751LlOooOOoo = y.OooOOoo();
        if (interfaceC0751LlO0000o0O.OooO0Oo(interfaceC0751LlOooOOoo) && !o000OO0O(abstractC2771o0OOooO0, interfaceC0751LlOooOOoo)) {
            if (!((InterfaceC0751Ll) C1760hh.OooO0o0(interfaceC0751LlOooOOoo)).isRunning()) {
                interfaceC0751LlOooOOoo.OooOO0O();
            }
            return y;
        }
        this.o00Ooo.OooOoo(y);
        y.OooOOOO(interfaceC0751LlO0000o0O);
        this.o00Ooo.OooooO0(y, interfaceC0751LlO0000o0O);
        return y;
    }

    @SuppressLint({"CheckResult"})
    public final void o000O0O(List<InterfaceC1008Rl<Object>> list) {
        Iterator<InterfaceC1008Rl<Object>> it = list.iterator();
        while (it.hasNext()) {
            o0000Oo((InterfaceC1008Rl) it.next());
        }
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o000O0O0(@InterfaceC0711Ka InterfaceC1008Rl<TranscodeType> interfaceC1008Rl) {
        if (OooooOo()) {
            return clone().o000O0O0(interfaceC1008Rl);
        }
        this.o0ooOO0 = null;
        return o0000Oo(interfaceC1008Rl);
    }

    @InterfaceC1485da
    public AbstractC1471dH<ImageView, TranscodeType> o000O0Oo(@InterfaceC1485da ImageView imageView) {
        AbstractC2771o0OOooO0 abstractC2771o0OOooO0O0ooOOo;
        C1465dF.OooO0O0();
        C1760hh.OooO0o0(imageView);
        if (!oo000o() && o00o0O() && imageView.getScaleType() != null) {
            switch (OooO00o.OooO00o[imageView.getScaleType().ordinal()]) {
                case 1:
                    abstractC2771o0OOooO0O0ooOOo = clone().o0ooOOo();
                    break;
                case 2:
                case 6:
                    abstractC2771o0OOooO0O0ooOOo = clone().o0ooOoO();
                    break;
                case 3:
                case 4:
                case 5:
                    abstractC2771o0OOooO0O0ooOOo = clone().o0Oo0oo();
                    break;
                default:
                    abstractC2771o0OOooO0O0ooOOo = this;
                    break;
            }
        } else {
            abstractC2771o0OOooO0O0ooOOo = this;
        }
        return (AbstractC1471dH) o000O00O(this.oo000o.OooO00o(imageView, this.o00o0O), null, abstractC2771o0OOooO0O0ooOOo, C3852oOoOOo00.OooO0O0());
    }

    public ComponentCallbacks2C1054Sl o000O0o() {
        return this.o00Ooo;
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000O0o0, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooO(@InterfaceC0711Ka Bitmap bitmap) {
        return o000OOoO(bitmap).OooOO0(C1133Vl.o0000o(AbstractC3541oOO0oo0o.OooO0O0));
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000O0oO, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooO0oO(@InterfaceC0711Ka Drawable drawable) {
        return o000OOoO(drawable).OooOO0(C1133Vl.o0000o(AbstractC3541oOO0oo0o.OooO0O0));
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000O0oo, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooO0Oo(@InterfaceC0711Ka Uri uri) {
        return o000Oo00(uri, o000OOoO(uri));
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000OO00, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooOOOo(@InterfaceC0598Gk @InterfaceC3612oOOOo00 @InterfaceC0711Ka Integer num) {
        return o0000o0(o000OOoO(num));
    }

    public final boolean o000OO0O(AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, InterfaceC0751Ll interfaceC0751Ll) {
        return !abstractC2771o0OOooO0.Ooooooo() && interfaceC0751Ll.OooOO0o();
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000OO0o, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooOo0(@InterfaceC0711Ka String str) {
        return o000OOoO(str);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @Deprecated
    /* JADX INFO: renamed from: o000OOO, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooO0OO(@InterfaceC0711Ka URL url) {
        return o000OOoO(url);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000OOo0, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooO0o0(@InterfaceC0711Ka byte[] bArr) {
        C0783Ml<TranscodeType> c0783MlO000OOoO = o000OOoO(bArr);
        if (!c0783MlO000OOoO.Oooooo0()) {
            c0783MlO000OOoO = c0783MlO000OOoO.OooOO0(C1133Vl.o0000o(AbstractC3541oOO0oo0o.OooO0O0));
        }
        return !c0783MlO000OOoO.o00Ooo() ? c0783MlO000OOoO.OooOO0(C1133Vl.o000O0o0(true)) : c0783MlO000OOoO;
    }

    @InterfaceC1485da
    public final C0783Ml<TranscodeType> o000OOoO(@InterfaceC0711Ka Object obj) {
        if (OooooOo()) {
            return clone().o000OOoO(obj);
        }
        this.o00oO0O = obj;
        this.o0OO00O = true;
        return o0000Ooo();
    }

    @InterfaceC1485da
    public Nx<TranscodeType> o000Oo(int i, int i2) {
        return o000O00(C5366vh.OooO0OO(this.o00Ooo, i, i2));
    }

    @Deprecated
    public InterfaceFutureC4263oo0Oo00<TranscodeType> o000Oo0(int i, int i2) {
        return o000OoOo(i, i2);
    }

    public final C0783Ml<TranscodeType> o000Oo00(@InterfaceC0711Ka Uri uri, C0783Ml<TranscodeType> c0783Ml) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? c0783Ml : o0000o0(c0783Ml);
    }

    public final InterfaceC0751Ll o000Oo0O(Object obj, Nx<TranscodeType> nx, InterfaceC1008Rl<TranscodeType> interfaceC1008Rl, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, InterfaceC0849Ol interfaceC0849Ol, AbstractC5150sB<?, ? super TranscodeType> abstractC5150sB, EnumC0594Gh enumC0594Gh, int i, int i2, Executor executor) {
        Context context = this.o00Oo0;
        com.bumptech.glide.OooO0OO oooO0OO = this.oo000o;
        return C5252tt.OooOoO(context, oooO0OO, obj, this.o00oO0O, this.o00o0O, abstractC2771o0OOooO0, i, i2, enumC0594Gh, nx, interfaceC1008Rl, this.o0ooOO0, interfaceC0849Ol, oooO0OO.OooO0o(), abstractC5150sB.OooO0o0(), executor);
    }

    @InterfaceC1485da
    public Nx<TranscodeType> o000Oo0o() {
        return o000Oo(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public Object o000OoO() {
        return this.o00oO0O;
    }

    @InterfaceC1485da
    public InterfaceFutureC4263oo0Oo00<TranscodeType> o000OoOO() {
        return o000OoOo(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @InterfaceC1485da
    public InterfaceFutureC4263oo0Oo00<TranscodeType> o000OoOo(int i, int i2) {
        C0982Ql c0982Ql = new C0982Ql(i, i2);
        return (InterfaceFutureC4263oo0Oo00) o000O0(c0982Ql, c0982Ql, C3852oOoOOo00.OooO00o());
    }

    @InterfaceC1485da
    public final EnumC0594Gh o000Ooo(@InterfaceC1485da EnumC0594Gh enumC0594Gh) {
        int i = OooO00o.OooO0O0[enumC0594Gh.ordinal()];
        if (i == 1) {
            return EnumC0594Gh.NORMAL;
        }
        if (i == 2) {
            return EnumC0594Gh.HIGH;
        }
        if (i == 3 || i == 4) {
            return EnumC0594Gh.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + OoooOOo());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    @Deprecated
    public C0783Ml<TranscodeType> o000Ooo0(float f) {
        if (OooooOo()) {
            return clone().o000Ooo0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.o0OOO0o = Float.valueOf(f);
        return o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o000OooO(@InterfaceC0711Ka C0783Ml<TranscodeType> c0783Ml) {
        if (OooooOo()) {
            return clone().o000OooO(c0783Ml);
        }
        this.o0ooOOo = c0783Ml;
        return o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o000Oooo(@InterfaceC0711Ka List<C0783Ml<TranscodeType>> list) {
        C0783Ml<TranscodeType> c0783MlO000OooO = null;
        if (list == null || list.isEmpty()) {
            return o000OooO(null);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            C0783Ml<TranscodeType> c0783Ml = list.get(size);
            if (c0783Ml != null) {
                c0783MlO000OooO = c0783MlO000OooO == null ? c0783Ml : c0783Ml.o000OooO(c0783MlO000OooO);
            }
        }
        return o000OooO(c0783MlO000OooO);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o000o00(@InterfaceC1485da AbstractC5150sB<?, ? super TranscodeType> abstractC5150sB) {
        if (OooooOo()) {
            return clone().o000o00(abstractC5150sB);
        }
        this.o00oO0o = (AbstractC5150sB) C1760hh.OooO0o0(abstractC5150sB);
        this.o0Oo0oo = false;
        return o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<TranscodeType> o000o000(@InterfaceC0711Ka C0783Ml<TranscodeType>... c0783MlArr) {
        return (c0783MlArr == null || c0783MlArr.length == 0) ? o000OooO(null) : o000Oooo(Arrays.asList(c0783MlArr));
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OoO0o, reason: merged with bridge method [inline-methods] */
    public C0783Ml<TranscodeType> OooOOO(@InterfaceC0711Ka Object obj) {
        return o000OOoO(obj);
    }

    @SuppressLint({"CheckResult"})
    public C0783Ml(Class<TranscodeType> cls, C0783Ml<?> c0783Ml) {
        this(c0783Ml.o00ooo, c0783Ml.o00Ooo, cls, c0783Ml.o00Oo0);
        this.o00oO0O = c0783Ml.o00oO0O;
        this.o0OO00O = c0783Ml.o0OO00O;
        OooOO0(c0783Ml);
    }
}
