package com.ninja.engine;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.ninja.engine.AbstractC3673oOOo0OOO;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3673oOOo0OOO<T extends AbstractC3673oOOo0OOO<T>> implements C2396o00O0oOO.OooO0O0 {
    public static final float OooOoOO = 1.0f;
    public static final float OooOoo = 0.00390625f;
    public static final float OooOoo0 = 0.1f;
    public static final float OooOooO = 0.002f;
    public static final float OooOooo = Float.MAX_VALUE;
    public static final float Oooo000 = 0.75f;
    public long OooO;
    public float OooO00o;
    public float OooO0O0;
    public boolean OooO0OO;
    public final Object OooO0Oo;
    public boolean OooO0o;
    public final AbstractC4246oo0OOOO OooO0o0;
    public float OooO0oO;
    public float OooO0oo;
    public float OooOO0;
    public final ArrayList<InterfaceC3681OooOOo0> OooOO0O;
    public final ArrayList<InterfaceC3680OooOOo> OooOO0o;
    public static final AbstractC3682OooOOoo OooOOO0 = new C3676OooO0oO("translationX");
    public static final AbstractC3682OooOOoo OooOOO = new C3677OooO0oo("translationY");
    public static final AbstractC3682OooOOoo OooOOOO = new OooO("translationZ");
    public static final AbstractC3682OooOOoo OooOOOo = new OooOO0("scaleX");
    public static final AbstractC3682OooOOoo OooOOo0 = new OooOO0O("scaleY");
    public static final AbstractC3682OooOOoo OooOOo = new C3678OooOO0o(AbstractC4893ooooOoo.OooO);
    public static final AbstractC3682OooOOoo OooOOoo = new OooOOO0("rotationX");
    public static final AbstractC3682OooOOoo OooOo00 = new OooOOO("rotationY");
    public static final AbstractC3682OooOOoo OooOo0 = new OooOOOO("x");
    public static final AbstractC3682OooOOoo OooOo0O = new OooO00o("y");
    public static final AbstractC3682OooOOoo OooOo0o = new OooO0O0("z");
    public static final AbstractC3682OooOOoo OooOo = new OooO0OO("alpha");
    public static final AbstractC3682OooOOoo OooOoO0 = new C3674OooO0Oo("scrollX");
    public static final AbstractC3682OooOOoo OooOoO = new C3675OooO0o0("scrollY");

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO */
    public static class OooO extends AbstractC3682OooOOoo {
        public OooO(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return C1864jG.o000000(view);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            C1864jG.o00O00oO(view, f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO00o */
    public static class OooO00o extends AbstractC3682OooOOoo {
        public OooO00o(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getY();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setY(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0O0 */
    public static class OooO0O0 extends AbstractC3682OooOOoo {
        public OooO0O0(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return C1864jG.o00000O(view);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            C1864jG.o00O0O0(view, f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0OO */
    public static class OooO0OO extends AbstractC3682OooOOoo {
        public OooO0OO(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getAlpha();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setAlpha(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0Oo, reason: case insensitive filesystem */
    public static class C3674OooO0Oo extends AbstractC3682OooOOoo {
        public C3674OooO0Oo(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getScrollX();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0o */
    public class OooO0o extends AbstractC4246oo0OOOO {
        public final /* synthetic */ C4060oo000Ooo OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(String str, C4060oo000Ooo c4060oo000Ooo) {
            super(str);
            this.OooO0O0 = c4060oo000Ooo;
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        public float OooO0O0(Object obj) {
            return this.OooO0O0.OooO00o();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        public void OooO0OO(Object obj, float f) {
            this.OooO0O0.OooO0O0(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0o0, reason: case insensitive filesystem */
    public static class C3675OooO0o0 extends AbstractC3682OooOOoo {
        public C3675OooO0o0(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getScrollY();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0oO, reason: case insensitive filesystem */
    public static class C3676OooO0oO extends AbstractC3682OooOOoo {
        public C3676OooO0oO(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getTranslationX();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setTranslationX(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooO0oo, reason: case insensitive filesystem */
    public static class C3677OooO0oo extends AbstractC3682OooOOoo {
        public C3677OooO0oo(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getTranslationY();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setTranslationY(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOO0 */
    public static class OooOO0 extends AbstractC3682OooOOoo {
        public OooOO0(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getScaleX();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setScaleX(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOO0O */
    public static class OooOO0O extends AbstractC3682OooOOoo {
        public OooOO0O(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getScaleY();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setScaleY(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOO0o, reason: case insensitive filesystem */
    public static class C3678OooOO0o extends AbstractC3682OooOOoo {
        public C3678OooOO0o(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getRotation();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setRotation(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOO */
    public static class OooOOO extends AbstractC3682OooOOoo {
        public OooOOO(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getRotationY();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setRotationY(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOO0 */
    public static class OooOOO0 extends AbstractC3682OooOOoo {
        public OooOOO0(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getRotationX();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setRotationX(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOOO */
    public static class OooOOOO extends AbstractC3682OooOOoo {
        public OooOOOO(String str) {
            super(str, null);
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public float OooO0O0(View view) {
            return view.getX();
        }

        @Override // com.ninja.engine.AbstractC4246oo0OOOO
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public void OooO0OO(View view, float f) {
            view.setX(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOOo, reason: case insensitive filesystem */
    public static class C3679OooOOOo {
        public float OooO00o;
        public float OooO0O0;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOo, reason: case insensitive filesystem */
    public interface InterfaceC3680OooOOo {
        void OooOO0O(AbstractC3673oOOo0OOO abstractC3673oOOo0OOO, float f, float f2);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOo0, reason: case insensitive filesystem */
    public interface InterfaceC3681OooOOo0 {
        void OooO00o(AbstractC3673oOOo0OOO abstractC3673oOOo0OOO, boolean z, float f, float f2);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOo0OOO$OooOOoo, reason: case insensitive filesystem */
    public static abstract class AbstractC3682OooOOoo extends AbstractC4246oo0OOOO<View> {
        public AbstractC3682OooOOoo(String str) {
            super(str);
        }

        public /* synthetic */ AbstractC3682OooOOoo(String str, C3676OooO0oO c3676OooO0oO) {
            this(str);
        }
    }

    public AbstractC3673oOOo0OOO(C4060oo000Ooo c4060oo000Ooo) {
        this.OooO00o = 0.0f;
        this.OooO0O0 = Float.MAX_VALUE;
        this.OooO0OO = false;
        this.OooO0o = false;
        this.OooO0oO = Float.MAX_VALUE;
        this.OooO0oo = -Float.MAX_VALUE;
        this.OooO = 0L;
        this.OooOO0O = new ArrayList<>();
        this.OooOO0o = new ArrayList<>();
        this.OooO0Oo = null;
        this.OooO0o0 = new OooO0o("FloatValueHolder", c4060oo000Ooo);
        this.OooOO0 = 1.0f;
    }

    public static <T> void OooOOO(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public static <T> void OooOOO0(ArrayList<T> arrayList, T t) {
        int iIndexOf = arrayList.indexOf(t);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public float OooO() {
        return this.OooOO0 * 0.75f;
    }

    @Override // com.ninja.engine.C2396o00O0oOO.OooO0O0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooO00o(long j) {
        long j2 = this.OooO;
        if (j2 == 0) {
            this.OooO = j;
            OooOOoo(this.OooO0O0);
            return false;
        }
        this.OooO = j;
        boolean zOooOoO0 = OooOoO0(j - j2);
        float fMin = Math.min(this.OooO0O0, this.OooO0oO);
        this.OooO0O0 = fMin;
        float fMax = Math.max(fMin, this.OooO0oo);
        this.OooO0O0 = fMax;
        OooOOoo(fMax);
        if (zOooOoO0) {
            OooO0o0(false);
        }
        return zOooOoO0;
    }

    public T OooO0O0(InterfaceC3681OooOOo0 interfaceC3681OooOOo0) {
        if (!this.OooOO0O.contains(interfaceC3681OooOOo0)) {
            this.OooOO0O.add(interfaceC3681OooOOo0);
        }
        return this;
    }

    public T OooO0OO(InterfaceC3680OooOOo interfaceC3680OooOOo) {
        if (OooOO0O()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.OooOO0o.contains(interfaceC3680OooOOo)) {
            this.OooOO0o.add(interfaceC3680OooOOo);
        }
        return this;
    }

    public void OooO0Oo() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.OooO0o) {
            OooO0o0(true);
        }
    }

    public abstract float OooO0o(float f, float f2);

    public final void OooO0o0(boolean z) {
        this.OooO0o = false;
        C2396o00O0oOO.OooO0o0().OooO0oo(this);
        this.OooO = 0L;
        this.OooO0OO = false;
        for (int i = 0; i < this.OooOO0O.size(); i++) {
            if (this.OooOO0O.get(i) != null) {
                this.OooOO0O.get(i).OooO00o(this, z, this.OooO0O0, this.OooO00o);
            }
        }
        OooOOO(this.OooOO0O);
    }

    public float OooO0oO() {
        return this.OooOO0;
    }

    public final float OooO0oo() {
        return this.OooO0o0.OooO0O0(this.OooO0Oo);
    }

    public abstract boolean OooOO0(float f, float f2);

    public boolean OooOO0O() {
        return this.OooO0o;
    }

    public void OooOO0o(InterfaceC3681OooOOo0 interfaceC3681OooOOo0) {
        OooOOO0(this.OooOO0O, interfaceC3681OooOOo0);
    }

    public void OooOOOO(InterfaceC3680OooOOo interfaceC3680OooOOo) {
        OooOOO0(this.OooOO0o, interfaceC3680OooOOo);
    }

    public T OooOOOo(float f) {
        this.OooO0oO = f;
        return this;
    }

    public T OooOOo(@InterfaceC4054oo000OO(from = 0.0d, fromInclusive = false) float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.OooOO0 = f;
        OooOo0O(f * 0.75f);
        return this;
    }

    public T OooOOo0(float f) {
        this.OooO0oo = f;
        return this;
    }

    public void OooOOoo(float f) {
        this.OooO0o0.OooO0OO(this.OooO0Oo, f);
        for (int i = 0; i < this.OooOO0o.size(); i++) {
            if (this.OooOO0o.get(i) != null) {
                this.OooOO0o.get(i).OooOO0O(this, this.OooO0O0, this.OooO00o);
            }
        }
        OooOOO(this.OooOO0o);
    }

    public final void OooOo() {
        if (this.OooO0o) {
            return;
        }
        this.OooO0o = true;
        if (!this.OooO0OO) {
            this.OooO0O0 = OooO0oo();
        }
        float f = this.OooO0O0;
        if (f > this.OooO0oO || f < this.OooO0oo) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C2396o00O0oOO.OooO0o0().OooO00o(this, 0L);
    }

    public T OooOo0(float f) {
        this.OooO00o = f;
        return this;
    }

    public T OooOo00(float f) {
        this.OooO0O0 = f;
        this.OooO0OO = true;
        return this;
    }

    public abstract void OooOo0O(float f);

    public void OooOo0o() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.OooO0o) {
            return;
        }
        OooOo();
    }

    public abstract boolean OooOoO0(long j);

    public <K> AbstractC3673oOOo0OOO(K k, AbstractC4246oo0OOOO<K> abstractC4246oo0OOOO) {
        float f;
        this.OooO00o = 0.0f;
        this.OooO0O0 = Float.MAX_VALUE;
        this.OooO0OO = false;
        this.OooO0o = false;
        this.OooO0oO = Float.MAX_VALUE;
        this.OooO0oo = -Float.MAX_VALUE;
        this.OooO = 0L;
        this.OooOO0O = new ArrayList<>();
        this.OooOO0o = new ArrayList<>();
        this.OooO0Oo = k;
        this.OooO0o0 = abstractC4246oo0OOOO;
        if (abstractC4246oo0OOOO == OooOOo || abstractC4246oo0OOOO == OooOOoo || abstractC4246oo0OOOO == OooOo00) {
            f = 0.1f;
        } else {
            if (abstractC4246oo0OOOO == OooOo || abstractC4246oo0OOOO == OooOOOo || abstractC4246oo0OOOO == OooOOo0) {
                this.OooOO0 = 0.00390625f;
                return;
            }
            f = 1.0f;
        }
        this.OooOO0 = f;
    }
}
