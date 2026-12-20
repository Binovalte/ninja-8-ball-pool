package com.ninja.engine;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.ninja.engine.AbstractC2771o0OOooO0;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0OOooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2771o0OOooO0<T extends AbstractC2771o0OOooO0<T>> implements Cloneable {
    public static final int OoooO = 2;
    public static final int OoooO0O = -1;
    public static final int OoooOO0 = 4;
    public static final int OoooOOO = 16;
    public static final int OoooOOo = 32;
    public static final int OoooOo0 = 64;
    public static final int OoooOoO = 128;
    public static final int OoooOoo = 256;
    public static final int Ooooo00 = 512;
    public static final int Ooooo0o = 1024;
    public static final int OooooO0 = 2048;
    public static final int OooooOO = 4096;
    public static final int OooooOo = 8192;
    public static final int Oooooo = 32768;
    public static final int Oooooo0 = 16384;
    public static final int OoooooO = 65536;
    public static final int Ooooooo = 131072;
    public static final int o000oOoO = 8;
    public static final int o00O0O = 1048576;
    public static final int o0OoOo0 = 262144;
    public static final int ooOO = 524288;
    public int OooOOoo;
    public int OooOo;

    @InterfaceC0711Ka
    public Drawable OooOo0o;
    public int OooOoO;

    @InterfaceC0711Ka
    public Drawable OooOoO0;
    public boolean OooOooo;
    public boolean Oooo;

    @InterfaceC0711Ka
    public Drawable Oooo00O;
    public int Oooo00o;

    @InterfaceC0711Ka
    public Resources.Theme Oooo0o;
    public boolean Oooo0o0;
    public boolean Oooo0oO;
    public boolean Oooo0oo;
    public boolean OoooO0;
    public float OooOo00 = 1.0f;

    @InterfaceC1485da
    public AbstractC3541oOO0oo0o OooOo0 = AbstractC3541oOO0oo0o.OooO0o0;

    @InterfaceC1485da
    public EnumC0594Gh OooOo0O = EnumC0594Gh.NORMAL;
    public boolean OooOoOO = true;
    public int OooOoo0 = -1;
    public int OooOoo = -1;

    @InterfaceC1485da
    public InterfaceC4889ooooOoO OooOooO = C3758oOOoooO.OooO0OO();
    public boolean Oooo000 = true;

    @InterfaceC1485da
    public C0466Bc Oooo0 = new C0466Bc();

    @InterfaceC1485da
    public Map<Class<?>, EA<?>> Oooo0O0 = new C2949o0o0o00O();

    @InterfaceC1485da
    public Class<?> Oooo0OO = Object.class;
    public boolean OoooO00 = true;

    public static boolean o00Oo0(int i, int i2) {
        return (i & i2) != 0;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOO0(@InterfaceC1485da AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0) {
        if (this.Oooo0oO) {
            return (T) clone().OooOO0(abstractC2771o0OOooO0);
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 2)) {
            this.OooOo00 = abstractC2771o0OOooO0.OooOo00;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 262144)) {
            this.Oooo0oo = abstractC2771o0OOooO0.Oooo0oo;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 1048576)) {
            this.OoooO0 = abstractC2771o0OOooO0.OoooO0;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 4)) {
            this.OooOo0 = abstractC2771o0OOooO0.OooOo0;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 8)) {
            this.OooOo0O = abstractC2771o0OOooO0.OooOo0O;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 16)) {
            this.OooOo0o = abstractC2771o0OOooO0.OooOo0o;
            this.OooOo = 0;
            this.OooOOoo &= -33;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 32)) {
            this.OooOo = abstractC2771o0OOooO0.OooOo;
            this.OooOo0o = null;
            this.OooOOoo &= -17;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 64)) {
            this.OooOoO0 = abstractC2771o0OOooO0.OooOoO0;
            this.OooOoO = 0;
            this.OooOOoo &= -129;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 128)) {
            this.OooOoO = abstractC2771o0OOooO0.OooOoO;
            this.OooOoO0 = null;
            this.OooOOoo &= -65;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 256)) {
            this.OooOoOO = abstractC2771o0OOooO0.OooOoOO;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 512)) {
            this.OooOoo = abstractC2771o0OOooO0.OooOoo;
            this.OooOoo0 = abstractC2771o0OOooO0.OooOoo0;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 1024)) {
            this.OooOooO = abstractC2771o0OOooO0.OooOooO;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 4096)) {
            this.Oooo0OO = abstractC2771o0OOooO0.Oooo0OO;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 8192)) {
            this.Oooo00O = abstractC2771o0OOooO0.Oooo00O;
            this.Oooo00o = 0;
            this.OooOOoo &= -16385;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 16384)) {
            this.Oooo00o = abstractC2771o0OOooO0.Oooo00o;
            this.Oooo00O = null;
            this.OooOOoo &= -8193;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 32768)) {
            this.Oooo0o = abstractC2771o0OOooO0.Oooo0o;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 65536)) {
            this.Oooo000 = abstractC2771o0OOooO0.Oooo000;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 131072)) {
            this.OooOooo = abstractC2771o0OOooO0.OooOooo;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 2048)) {
            this.Oooo0O0.putAll(abstractC2771o0OOooO0.Oooo0O0);
            this.OoooO00 = abstractC2771o0OOooO0.OoooO00;
        }
        if (o00Oo0(abstractC2771o0OOooO0.OooOOoo, 524288)) {
            this.Oooo = abstractC2771o0OOooO0.Oooo;
        }
        if (!this.Oooo000) {
            this.Oooo0O0.clear();
            int i = this.OooOOoo;
            this.OooOooo = false;
            this.OooOOoo = i & (-133121);
            this.OoooO00 = true;
        }
        this.OooOOoo |= abstractC2771o0OOooO0.OooOOoo;
        this.Oooo0.OooO0Oo(abstractC2771o0OOooO0.Oooo0);
        return (T) o0000Ooo();
    }

    @InterfaceC1485da
    public T OooOOOO() {
        if (this.Oooo0o0 && !this.Oooo0oO) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.Oooo0oO = true;
        return (T) o00oO0O();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOOo0() {
        return (T) o0000O0(AbstractC3591oOOOO0Oo.OooO0o0, new C2923o0o0OO0O());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOOoo() {
        return (T) o00000OO(AbstractC3591oOOOO0Oo.OooO0Oo, new C2924o0o0OO0o());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOo() {
        return (T) o00000oO(C3587oOOOO.OooOO0O, Boolean.FALSE);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOo00() {
        return (T) o0000O0(AbstractC3591oOOOO0Oo.OooO0Oo, new C3041o0oo0O0());
    }

    @Override // 
    @InterfaceC3024o0oOooo0
    /* JADX INFO: renamed from: OooOo0O, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            C0466Bc c0466Bc = new C0466Bc();
            t.Oooo0 = c0466Bc;
            c0466Bc.OooO0Oo(this.Oooo0);
            C2949o0o0o00O c2949o0o0o00O = new C2949o0o0o00O();
            t.Oooo0O0 = c2949o0o0o00O;
            c2949o0o0o00O.putAll(this.Oooo0O0);
            t.Oooo0o0 = false;
            t.Oooo0oO = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOo0o(@InterfaceC1485da Class<?> cls) {
        if (this.Oooo0oO) {
            return (T) clone().OooOo0o(cls);
        }
        this.Oooo0OO = (Class) C1760hh.OooO0o0(cls);
        this.OooOOoo |= 4096;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOoO(@InterfaceC1485da AbstractC3541oOO0oo0o abstractC3541oOO0oo0o) {
        if (this.Oooo0oO) {
            return (T) clone().OooOoO(abstractC3541oOO0oo0o);
        }
        this.OooOo0 = (AbstractC3541oOO0oo0o) C1760hh.OooO0o0(abstractC3541oOO0oo0o);
        this.OooOOoo |= 4;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOoOO() {
        return (T) o00000oO(C4325oo0o0o.OooO0O0, Boolean.TRUE);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOoo(@InterfaceC1485da AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo) {
        return (T) o00000oO(AbstractC3591oOOOO0Oo.OooO0oo, C1760hh.OooO0o0(abstractC3591oOOOO0Oo));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOoo0() {
        if (this.Oooo0oO) {
            return (T) clone().OooOoo0();
        }
        this.Oooo0O0.clear();
        int i = this.OooOOoo;
        this.OooOooo = false;
        this.Oooo000 = false;
        this.OooOOoo = (i & (-133121)) | 65536;
        this.OoooO00 = true;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOooO(@InterfaceC1485da Bitmap.CompressFormat compressFormat) {
        return (T) o00000oO(C2725o0OOOO.OooO0OO, C1760hh.OooO0o0(compressFormat));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T OooOooo(@InterfaceC4663ooOoOooO(from = 0, to = 100) int i) {
        return (T) o00000oO(C2725o0OOOO.OooO0O0, Integer.valueOf(i));
    }

    @InterfaceC0711Ka
    public final Drawable Oooo() {
        return this.Oooo00O;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo0(@InterfaceC0711Ka Drawable drawable) {
        if (this.Oooo0oO) {
            return (T) clone().Oooo0(drawable);
        }
        this.Oooo00O = drawable;
        int i = this.OooOOoo | 8192;
        this.Oooo00o = 0;
        this.OooOOoo = i & (-16385);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo000(@InterfaceC3612oOOOo00 int i) {
        if (this.Oooo0oO) {
            return (T) clone().Oooo000(i);
        }
        this.OooOo = i;
        int i2 = this.OooOOoo | 32;
        this.OooOo0o = null;
        this.OooOOoo = i2 & (-17);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo00O(@InterfaceC0711Ka Drawable drawable) {
        if (this.Oooo0oO) {
            return (T) clone().Oooo00O(drawable);
        }
        this.OooOo0o = drawable;
        int i = this.OooOOoo | 16;
        this.OooOo = 0;
        this.OooOOoo = i & (-33);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo00o(@InterfaceC3612oOOOo00 int i) {
        if (this.Oooo0oO) {
            return (T) clone().Oooo00o(i);
        }
        this.Oooo00o = i;
        int i2 = this.OooOOoo | 16384;
        this.Oooo00O = null;
        this.OooOOoo = i2 & (-8193);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo0O0() {
        return (T) o00000OO(AbstractC3591oOOOO0Oo.OooO0OO, new C3977oOooOooo());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo0OO(@InterfaceC1485da EnumC3454oO0ooooo enumC3454oO0ooooo) {
        C1760hh.OooO0o0(enumC3454oO0ooooo);
        return (T) o00000oO(C3587oOOOO.OooO0oO, enumC3454oO0ooooo).o00000oO(C4325oo0o0o.OooO00o, enumC3454oO0ooooo);
    }

    @InterfaceC1485da
    public final AbstractC3541oOO0oo0o Oooo0o() {
        return this.OooOo0;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T Oooo0o0(@InterfaceC4663ooOoOooO(from = 0) long j) {
        return (T) o00000oO(C1466dG.OooO0oO, Long.valueOf(j));
    }

    public final int Oooo0oO() {
        return this.OooOo;
    }

    @InterfaceC0711Ka
    public final Drawable Oooo0oo() {
        return this.OooOo0o;
    }

    public final int OoooO() {
        return this.OooOoo0;
    }

    public final boolean OoooO0() {
        return this.Oooo;
    }

    public final int OoooO00() {
        return this.Oooo00o;
    }

    @InterfaceC1485da
    public final C0466Bc OoooO0O() {
        return this.Oooo0;
    }

    public final int OoooOO0() {
        return this.OooOoo;
    }

    public final int OoooOOO() {
        return this.OooOoO;
    }

    @InterfaceC1485da
    public final EnumC0594Gh OoooOOo() {
        return this.OooOo0O;
    }

    @InterfaceC1485da
    public final Class<?> OoooOo0() {
        return this.Oooo0OO;
    }

    @InterfaceC1485da
    public final InterfaceC4889ooooOoO OoooOoO() {
        return this.OooOooO;
    }

    public final float OoooOoo() {
        return this.OooOo00;
    }

    @InterfaceC0711Ka
    public final Resources.Theme Ooooo00() {
        return this.Oooo0o;
    }

    @InterfaceC1485da
    public final Map<Class<?>, EA<?>> Ooooo0o() {
        return this.Oooo0O0;
    }

    public final boolean OooooO0() {
        return this.OoooO0;
    }

    public final boolean OooooOO() {
        return this.Oooo0oo;
    }

    public final boolean OooooOo() {
        return this.Oooo0oO;
    }

    public final boolean Oooooo(AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0) {
        return Float.compare(abstractC2771o0OOooO0.OooOo00, this.OooOo00) == 0 && this.OooOo == abstractC2771o0OOooO0.OooOo && C1465dF.OooO0o0(this.OooOo0o, abstractC2771o0OOooO0.OooOo0o) && this.OooOoO == abstractC2771o0OOooO0.OooOoO && C1465dF.OooO0o0(this.OooOoO0, abstractC2771o0OOooO0.OooOoO0) && this.Oooo00o == abstractC2771o0OOooO0.Oooo00o && C1465dF.OooO0o0(this.Oooo00O, abstractC2771o0OOooO0.Oooo00O) && this.OooOoOO == abstractC2771o0OOooO0.OooOoOO && this.OooOoo0 == abstractC2771o0OOooO0.OooOoo0 && this.OooOoo == abstractC2771o0OOooO0.OooOoo && this.OooOooo == abstractC2771o0OOooO0.OooOooo && this.Oooo000 == abstractC2771o0OOooO0.Oooo000 && this.Oooo0oo == abstractC2771o0OOooO0.Oooo0oo && this.Oooo == abstractC2771o0OOooO0.Oooo && this.OooOo0.equals(abstractC2771o0OOooO0.OooOo0) && this.OooOo0O == abstractC2771o0OOooO0.OooOo0O && this.Oooo0.equals(abstractC2771o0OOooO0.Oooo0) && this.Oooo0O0.equals(abstractC2771o0OOooO0.Oooo0O0) && this.Oooo0OO.equals(abstractC2771o0OOooO0.Oooo0OO) && C1465dF.OooO0o0(this.OooOooO, abstractC2771o0OOooO0.OooOooO) && C1465dF.OooO0o0(this.Oooo0o, abstractC2771o0OOooO0.Oooo0o);
    }

    public final boolean Oooooo0() {
        return o00O0O(4);
    }

    public final boolean OoooooO() {
        return this.Oooo0o0;
    }

    public final boolean Ooooooo() {
        return this.OooOoOO;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC2771o0OOooO0) {
            return Oooooo((AbstractC2771o0OOooO0) obj);
        }
        return false;
    }

    public int hashCode() {
        return C1465dF.OooOOo(this.Oooo0o, C1465dF.OooOOo(this.OooOooO, C1465dF.OooOOo(this.Oooo0OO, C1465dF.OooOOo(this.Oooo0O0, C1465dF.OooOOo(this.Oooo0, C1465dF.OooOOo(this.OooOo0O, C1465dF.OooOOo(this.OooOo0, C1465dF.OooOo00(this.Oooo, C1465dF.OooOo00(this.Oooo0oo, C1465dF.OooOo00(this.Oooo000, C1465dF.OooOo00(this.OooOooo, C1465dF.OooOOo0(this.OooOoo, C1465dF.OooOOo0(this.OooOoo0, C1465dF.OooOo00(this.OooOoOO, C1465dF.OooOOo(this.Oooo00O, C1465dF.OooOOo0(this.Oooo00o, C1465dF.OooOOo(this.OooOoO0, C1465dF.OooOOo0(this.OooOoO, C1465dF.OooOOo(this.OooOo0o, C1465dF.OooOOo0(this.OooOo, C1465dF.OooOOO(this.OooOo00)))))))))))))))))))));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.Oooo0oO) {
            return (T) clone().o0000(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.OooOo00 = f;
        this.OooOOoo |= 2;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o00000(@InterfaceC0711Ka Drawable drawable) {
        if (this.Oooo0oO) {
            return (T) clone().o00000(drawable);
        }
        this.OooOoO0 = drawable;
        int i = this.OooOOoo | 64;
        this.OooOoO = 0;
        this.OooOOoo = i & (-129);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o000000(int i) {
        return (T) o000000O(i, i);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o000000O(int i, int i2) {
        if (this.Oooo0oO) {
            return (T) clone().o000000O(i, i2);
        }
        this.OooOoo = i;
        this.OooOoo0 = i2;
        this.OooOOoo |= 512;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o000000o(@InterfaceC3612oOOOo00 int i) {
        if (this.Oooo0oO) {
            return (T) clone().o000000o(i);
        }
        this.OooOoO = i;
        int i2 = this.OooOOoo | 128;
        this.OooOoO0 = null;
        this.OooOOoo = i2 & (-65);
        return (T) o0000Ooo();
    }

    public T o00000O(@InterfaceC1485da C5293uc<?> c5293uc) {
        if (this.Oooo0oO) {
            return (T) clone().o00000O(c5293uc);
        }
        this.Oooo0.OooO0o0(c5293uc);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o00000O0(@InterfaceC1485da EnumC0594Gh enumC0594Gh) {
        if (this.Oooo0oO) {
            return (T) clone().o00000O0(enumC0594Gh);
        }
        this.OooOo0O = (EnumC0594Gh) C1760hh.OooO0o0(enumC0594Gh);
        this.OooOOoo |= 8;
        return (T) o0000Ooo();
    }

    @InterfaceC1485da
    public final T o00000OO(@InterfaceC1485da AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, @InterfaceC1485da EA<Bitmap> ea) {
        return (T) o00000Oo(abstractC3591oOOOO0Oo, ea, true);
    }

    @InterfaceC1485da
    public final T o00000Oo(@InterfaceC1485da AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, @InterfaceC1485da EA<Bitmap> ea, boolean z) {
        T t = z ? (T) o0000O0(abstractC3591oOOOO0Oo, ea) : (T) oo0o0Oo(abstractC3591oOOOO0Oo, ea);
        t.OoooO00 = true;
        return t;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public <Y> T o00000oO(@InterfaceC1485da C5293uc<Y> c5293uc, @InterfaceC1485da Y y) {
        if (this.Oooo0oO) {
            return (T) clone().o00000oO(c5293uc, y);
        }
        C1760hh.OooO0o0(c5293uc);
        C1760hh.OooO0o0(y);
        this.Oooo0.OooO0o(c5293uc, y);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o00000oo(@InterfaceC1485da InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        if (this.Oooo0oO) {
            return (T) clone().o00000oo(interfaceC4889ooooOoO);
        }
        this.OooOooO = (InterfaceC4889ooooOoO) C1760hh.OooO0o0(interfaceC4889ooooOoO);
        this.OooOOoo |= 1024;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public <Y> T o0000O(@InterfaceC1485da Class<Y> cls, @InterfaceC1485da EA<Y> ea) {
        return (T) o0000OO0(cls, ea, true);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public final T o0000O0(@InterfaceC1485da AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, @InterfaceC1485da EA<Bitmap> ea) {
        if (this.Oooo0oO) {
            return (T) clone().o0000O0(abstractC3591oOOOO0Oo, ea);
        }
        OooOoo(abstractC3591oOOOO0Oo);
        return (T) o0000O0O(ea);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000O00(boolean z) {
        if (this.Oooo0oO) {
            return (T) clone().o0000O00(true);
        }
        this.OooOoOO = !z;
        this.OooOOoo |= 256;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000O0O(@InterfaceC1485da EA<Bitmap> ea) {
        return (T) o000OO(ea, true);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000OO(@InterfaceC1485da EA<Bitmap>... eaArr) {
        if (eaArr.length > 1) {
            return (T) o000OO(new C7(eaArr), true);
        }
        return eaArr.length == 1 ? (T) o0000O0O(eaArr[0]) : (T) o0000Ooo();
    }

    @InterfaceC1485da
    public <Y> T o0000OO0(@InterfaceC1485da Class<Y> cls, @InterfaceC1485da EA<Y> ea, boolean z) {
        if (this.Oooo0oO) {
            return (T) clone().o0000OO0(cls, ea, z);
        }
        C1760hh.OooO0o0(cls);
        C1760hh.OooO0o0(ea);
        this.Oooo0O0.put(cls, ea);
        int i = this.OooOOoo;
        this.Oooo000 = true;
        this.OooOOoo = 67584 | i;
        this.OoooO00 = false;
        if (z) {
            this.OooOOoo = i | 198656;
            this.OooOooo = true;
        }
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    @Deprecated
    public T o0000OOO(@InterfaceC1485da EA<Bitmap>... eaArr) {
        return (T) o000OO(new C7(eaArr), true);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000OOo(boolean z) {
        if (this.Oooo0oO) {
            return (T) clone().o0000OOo(z);
        }
        this.OoooO0 = z;
        this.OooOOoo |= 1048576;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000Oo0(boolean z) {
        if (this.Oooo0oO) {
            return (T) clone().o0000Oo0(z);
        }
        this.Oooo0oo = z;
        this.OooOOoo |= 262144;
        return (T) o0000Ooo();
    }

    @InterfaceC1485da
    public final T o0000Ooo() {
        if (this.Oooo0o0) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) o00000o0();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000oO(@InterfaceC4663ooOoOooO(from = 0) int i) {
        return (T) o00000oO(C4505ooOO00o.OooO0O0, Integer.valueOf(i));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0000oo(@InterfaceC0711Ka Resources.Theme theme) {
        if (this.Oooo0oO) {
            return (T) clone().o0000oo(theme);
        }
        this.Oooo0o = theme;
        if (theme != null) {
            this.OooOOoo |= 32768;
            return (T) o00000oO(C0524Dm.OooO0O0, theme);
        }
        this.OooOOoo &= -32769;
        return (T) o00000O(C0524Dm.OooO0O0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public T o000OO(@InterfaceC1485da EA<Bitmap> ea, boolean z) {
        if (this.Oooo0oO) {
            return (T) clone().o000OO(ea, z);
        }
        C3616oOOOo0O c3616oOOOo0O = new C3616oOOOo0O(ea, z);
        o0000OO0(Bitmap.class, ea, z);
        o0000OO0(Drawable.class, c3616oOOOo0O, z);
        o0000OO0(BitmapDrawable.class, c3616oOOOo0O.OooO0OO(), z);
        o0000OO0(C4304oo0o00O0.class, new C4305oo0o00OO(ea), z);
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public <Y> T o000OOo(@InterfaceC1485da Class<Y> cls, @InterfaceC1485da EA<Y> ea) {
        return (T) o0000OO0(cls, ea, false);
    }

    @InterfaceC0711Ka
    public final Drawable o000oOoO() {
        return this.OooOoO0;
    }

    public final boolean o00O0O(int i) {
        return o00Oo0(this.OooOOoo, i);
    }

    public final boolean o00Ooo() {
        return o00O0O(256);
    }

    public final boolean o00o0O() {
        return this.Oooo000;
    }

    @InterfaceC1485da
    public T o00oO0O() {
        this.Oooo0o0 = true;
        return (T) o00000o0();
    }

    public final boolean o00oO0o() {
        return C1465dF.OooOo(this.OooOoo, this.OooOoo0);
    }

    public final boolean o00ooo() {
        return this.OooOooo;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0O0O00(@InterfaceC1485da EA<Bitmap> ea) {
        return (T) o000OO(ea, false);
    }

    @InterfaceC1485da
    public final T o0OO00O(@InterfaceC1485da AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, @InterfaceC1485da EA<Bitmap> ea) {
        return (T) o00000Oo(abstractC3591oOOOO0Oo, ea, false);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0OOO0o() {
        return (T) oo0o0Oo(AbstractC3591oOOOO0Oo.OooO0o0, new C3041o0oo0O0());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0Oo0oo() {
        return (T) o0OO00O(AbstractC3591oOOOO0Oo.OooO0OO, new C3977oOooOooo());
    }

    public final boolean o0OoOo0() {
        return o00O0O(8);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0ooOO0(boolean z) {
        if (this.Oooo0oO) {
            return (T) clone().o0ooOO0(z);
        }
        this.Oooo = z;
        this.OooOOoo |= 524288;
        return (T) o0000Ooo();
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0ooOOo() {
        return (T) oo0o0Oo(AbstractC3591oOOOO0Oo.OooO0o0, new C2923o0o0OO0O());
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public T o0ooOoO() {
        return (T) o0OO00O(AbstractC3591oOOOO0Oo.OooO0Oo, new C2924o0o0OO0o());
    }

    public final boolean oo000o() {
        return o00O0O(2048);
    }

    @InterfaceC1485da
    public final T oo0o0Oo(@InterfaceC1485da AbstractC3591oOOOO0Oo abstractC3591oOOOO0Oo, @InterfaceC1485da EA<Bitmap> ea) {
        if (this.Oooo0oO) {
            return (T) clone().oo0o0Oo(abstractC3591oOOOO0Oo, ea);
        }
        OooOoo(abstractC3591oOOOO0Oo);
        return (T) o000OO(ea, false);
    }

    public boolean ooOO() {
        return this.OoooO00;
    }

    public final T o00000o0() {
        return this;
    }
}
