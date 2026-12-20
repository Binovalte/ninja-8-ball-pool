package com.ninja.engine;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.Ht, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0638Ht extends KH {
    public static final String o000000o = "android:slide:screenPosition";
    public int o000OOo;
    public InterfaceC0641OooO0oO o0O0O00;
    public static final TimeInterpolator o000000 = new DecelerateInterpolator();
    public static final TimeInterpolator o000000O = new AccelerateInterpolator();
    public static final InterfaceC0641OooO0oO o00000 = new OooO00o();
    public static final InterfaceC0641OooO0oO o00000O0 = new OooO0O0();
    public static final InterfaceC0641OooO0oO o00000O = new OooO0OO();
    public static final InterfaceC0641OooO0oO o00000OO = new C0639OooO0Oo();
    public static final InterfaceC0641OooO0oO o00000Oo = new C0640OooO0o0();
    public static final InterfaceC0641OooO0oO o00000o0 = new OooO0o();

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO */
    public static abstract class OooO implements InterfaceC0641OooO0oO {
        public OooO() {
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO0O0(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        public /* synthetic */ OooO(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO00o */
    public class OooO00o extends AbstractC0642OooO0oo {
        public OooO00o() {
            super(null);
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO0O0(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0O0 */
    public class OooO0O0 extends AbstractC0642OooO0oo {
        public OooO0O0() {
            super(null);
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO0O0(ViewGroup viewGroup, View view) {
            int layoutDirection = viewGroup.getLayoutDirection();
            float translationX = view.getTranslationX();
            float width = viewGroup.getWidth();
            return layoutDirection == 1 ? translationX + width : translationX - width;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0OO */
    public class OooO0OO extends OooO {
        public OooO0OO() {
            super(null);
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO00o(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0Oo, reason: case insensitive filesystem */
    public class C0639OooO0Oo extends AbstractC0642OooO0oo {
        public C0639OooO0Oo() {
            super(null);
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO0O0(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0o */
    public class OooO0o extends OooO {
        public OooO0o() {
            super(null);
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO00o(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0o0, reason: case insensitive filesystem */
    public class C0640OooO0o0 extends AbstractC0642OooO0oo {
        public C0640OooO0o0() {
            super(null);
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO0O0(ViewGroup viewGroup, View view) {
            int layoutDirection = viewGroup.getLayoutDirection();
            float translationX = view.getTranslationX();
            float width = viewGroup.getWidth();
            return layoutDirection == 1 ? translationX - width : translationX + width;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC0641OooO0oO {
        float OooO00o(ViewGroup viewGroup, View view);

        float OooO0O0(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractC0642OooO0oo implements InterfaceC0641OooO0oO {
        public AbstractC0642OooO0oo() {
        }

        @Override // com.ninja.engine.C0638Ht.InterfaceC0641OooO0oO
        public float OooO00o(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        public /* synthetic */ AbstractC0642OooO0oo(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ht$OooOO0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0 {
    }

    public C0638Ht() {
        this.o0O0O00 = o00000o0;
        this.o000OOo = 80;
        o0000OoO(80);
    }

    private void o0000O0(DB db) {
        int[] iArr = new int[2];
        db.OooO0O0.getLocationOnScreen(iArr);
        db.OooO00o.put(o000000o, iArr);
    }

    @Override // com.ninja.engine.KH, com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        super.OooOo00(db);
        o0000O0(db);
    }

    @Override // com.ninja.engine.KH, com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        super.OooOo0o(db);
        o0000O0(db);
    }

    @Override // com.ninja.engine.KH
    @InterfaceC0711Ka
    public Animator o0000OO0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db2 == null) {
            return null;
        }
        int[] iArr = (int[]) db2.OooO00o.get(o000000o);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return FB.OooO00o(view, db2, iArr[0], iArr[1], this.o0O0O00.OooO0O0(viewGroup, view), this.o0O0O00.OooO00o(viewGroup, view), translationX, translationY, o000000, this);
    }

    @Override // com.ninja.engine.KH
    @InterfaceC0711Ka
    public Animator o0000OOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db == null) {
            return null;
        }
        int[] iArr = (int[]) db.OooO00o.get(o000000o);
        return FB.OooO00o(view, db, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.o0O0O00.OooO0O0(viewGroup, view), this.o0O0O00.OooO00o(viewGroup, view), o000000O, this);
    }

    public int o0000Oo() {
        return this.o000OOo;
    }

    public void o0000OoO(int i) {
        InterfaceC0641OooO0oO interfaceC0641OooO0oO;
        if (i == 3) {
            interfaceC0641OooO0oO = o00000;
        } else if (i == 5) {
            interfaceC0641OooO0oO = o00000OO;
        } else if (i == 48) {
            interfaceC0641OooO0oO = o00000O;
        } else if (i == 80) {
            interfaceC0641OooO0oO = o00000o0;
        } else if (i == 8388611) {
            interfaceC0641OooO0oO = o00000O0;
        } else {
            if (i != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            interfaceC0641OooO0oO = o00000Oo;
        }
        this.o0O0O00 = interfaceC0641OooO0oO;
        this.o000OOo = i;
        C1140Vs c1140Vs = new C1140Vs();
        c1140Vs.OooOO0O(i);
        o0000(c1140Vs);
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C0638Ht(int i) {
        this.o0O0O00 = o00000o0;
        this.o000OOo = 80;
        o0000OoO(i);
    }

    public C0638Ht(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0O0O00 = o00000o0;
        this.o000OOo = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO0oo);
        int iOooOO0O = C1666gC.OooOO0O(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        o0000OoO(iOooOO0O);
    }
}
