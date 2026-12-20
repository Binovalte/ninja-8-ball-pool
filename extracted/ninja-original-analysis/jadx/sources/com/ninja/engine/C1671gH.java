package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.gH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1671gH {
    public static final String OooOo = "ViewTransition";
    public static final String OooOoO = "KeyFrameSet";
    public static final String OooOoO0 = "ViewTransition";
    public static final String OooOoOO = "ConstraintOverride";
    public static final String OooOoo = "CustomMethod";
    public static final String OooOoo0 = "CustomAttribute";
    public static final int OooOooO = -1;
    public static final int OooOooo = 1;
    public static final int Oooo = 1;
    public static final int Oooo0 = 5;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 3;
    public static final int Oooo00o = 4;
    public static final int Oooo0O0 = 0;
    public static final int Oooo0OO = 1;
    public static final int Oooo0o = -1;
    public static final int Oooo0o0 = 2;
    public static final int Oooo0oO = -2;
    public static final int Oooo0oo = 0;
    public static final int OoooO = 5;
    public static final int OoooO0 = 3;
    public static final int OoooO00 = 2;
    public static final int OoooO0O = 4;
    public static final int OoooOO0 = 6;
    public androidx.constraintlayout.widget.OooO0o OooO00o;
    public int OooO0O0;
    public int OooO0o;
    public C4905oooooOO OooO0oO;
    public androidx.constraintlayout.widget.OooO0o.OooO00o OooO0oo;
    public int OooOO0O;
    public String OooOO0o;
    public Context OooOOOo;
    public int OooO0OO = -1;
    public boolean OooO0Oo = false;
    public int OooO0o0 = 0;
    public int OooO = -1;
    public int OooOO0 = -1;
    public int OooOOO0 = 0;
    public String OooOOO = null;
    public int OooOOOO = -1;
    public int OooOOo0 = -1;
    public int OooOOo = -1;
    public int OooOOoo = -1;
    public int OooOo00 = -1;
    public int OooOo0 = -1;
    public int OooOo0O = -1;
    public int OooOo0o = -1;

    /* JADX INFO: renamed from: com.ninja.engine.gH$OooO00o */
    public class OooO00o implements Interpolator {
        public final /* synthetic */ C3699oOOoO OooO00o;

        public OooO00o(C3699oOOoO c3699oOOoO) {
            this.OooO00o = c3699oOOoO;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.OooO00o.OooO00o(f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.gH$OooO0O0 */
    public static class OooO0O0 {
        public Interpolator OooO;
        public final int OooO00o;
        public final int OooO0O0;
        public long OooO0OO;
        public Z6 OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public C1807iH OooO0oo;
        public float OooOO0O;
        public float OooOO0o;
        public long OooOOO0;
        public boolean OooOOOO;
        public C4898ooooo00 OooO0oO = new C4898ooooo00();
        public boolean OooOO0 = false;
        public Rect OooOOO = new Rect();

        public OooO0O0(C1807iH c1807iH, Z6 z6, int i, int i2, int i3, Interpolator interpolator, int i4, int i5) {
            this.OooOOOO = false;
            this.OooO0oo = c1807iH;
            this.OooO0Oo = z6;
            this.OooO0o0 = i;
            this.OooO0o = i2;
            long jNanoTime = System.nanoTime();
            this.OooO0OO = jNanoTime;
            this.OooOOO0 = jNanoTime;
            this.OooO0oo.OooO0OO(this);
            this.OooO = interpolator;
            this.OooO00o = i4;
            this.OooO0O0 = i5;
            if (i3 == 3) {
                this.OooOOOO = true;
            }
            this.OooOO0o = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            OooO00o();
        }

        public void OooO00o() {
            if (this.OooOO0) {
                OooO0OO();
            } else {
                OooO0O0();
            }
        }

        public void OooO0O0() {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.OooOOO0;
            this.OooOOO0 = jNanoTime;
            float f = this.OooOO0O + (((float) (j * 1.0E-6d)) * this.OooOO0o);
            this.OooOO0O = f;
            if (f >= 1.0f) {
                this.OooOO0O = 1.0f;
            }
            Interpolator interpolator = this.OooO;
            float interpolation = interpolator == null ? this.OooOO0O : interpolator.getInterpolation(this.OooOO0O);
            Z6 z6 = this.OooO0Oo;
            boolean zOooo0o0 = z6.Oooo0o0(z6.OooO0O0, interpolation, jNanoTime, this.OooO0oO);
            if (this.OooOO0O >= 1.0f) {
                if (this.OooO00o != -1) {
                    this.OooO0Oo.Oooo0O0().setTag(this.OooO00o, Long.valueOf(System.nanoTime()));
                }
                if (this.OooO0O0 != -1) {
                    this.OooO0Oo.Oooo0O0().setTag(this.OooO0O0, null);
                }
                if (!this.OooOOOO) {
                    this.OooO0oo.OooOO0O(this);
                }
            }
            if (this.OooOO0O < 1.0f || zOooo0o0) {
                this.OooO0oo.OooO0oO();
            }
        }

        public void OooO0OO() {
            long jNanoTime = System.nanoTime();
            long j = jNanoTime - this.OooOOO0;
            this.OooOOO0 = jNanoTime;
            float f = this.OooOO0O - (((float) (j * 1.0E-6d)) * this.OooOO0o);
            this.OooOO0O = f;
            if (f < 0.0f) {
                this.OooOO0O = 0.0f;
            }
            Interpolator interpolator = this.OooO;
            float interpolation = interpolator == null ? this.OooOO0O : interpolator.getInterpolation(this.OooOO0O);
            Z6 z6 = this.OooO0Oo;
            boolean zOooo0o0 = z6.Oooo0o0(z6.OooO0O0, interpolation, jNanoTime, this.OooO0oO);
            if (this.OooOO0O <= 0.0f) {
                if (this.OooO00o != -1) {
                    this.OooO0Oo.Oooo0O0().setTag(this.OooO00o, Long.valueOf(System.nanoTime()));
                }
                if (this.OooO0O0 != -1) {
                    this.OooO0Oo.Oooo0O0().setTag(this.OooO0O0, null);
                }
                this.OooO0oo.OooOO0O(this);
            }
            if (this.OooOO0O > 0.0f || zOooo0o0) {
                this.OooO0oo.OooO0oO();
            }
        }

        public void OooO0Oo(int i, float f, float f2) {
            if (i == 1) {
                if (this.OooOO0) {
                    return;
                }
                OooO0o0(true);
            } else {
                if (i != 2) {
                    return;
                }
                this.OooO0Oo.Oooo0O0().getHitRect(this.OooOOO);
                if (this.OooOOO.contains((int) f, (int) f2) || this.OooOO0) {
                    return;
                }
                OooO0o0(true);
            }
        }

        public void OooO0o0(boolean z) {
            int i;
            this.OooOO0 = z;
            if (z && (i = this.OooO0o) != -1) {
                this.OooOO0o = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            }
            this.OooO0oo.OooO0oO();
            this.OooOOO0 = System.nanoTime();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C1671gH(Context context, XmlPullParser xmlPullParser) {
        byte b;
        this.OooOOOo = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals(OooOoOO)) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                b = -1;
                            } else {
                                b = 1;
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        OooOOO(context, xmlPullParser);
                    } else if (b == 1) {
                        this.OooO0oO = new C4905oooooOO(context, xmlPullParser);
                    } else if (b == 2) {
                        this.OooO0oo = androidx.constraintlayout.widget.OooO0o.OooOo0o(context, xmlPullParser);
                    } else if (b == 3 || b == 4) {
                        androidx.constraintlayout.widget.OooO0O0.OooOOo0(context, xmlPullParser, this.OooO0oo.OooO0oO);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(C3441oO0ooO0o.OooO0o());
                        sb.append(" unknown tag ");
                        sb.append(name);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(".xml:");
                        sb2.append(xmlPullParser.getLineNumber());
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public int OooO() {
        return this.OooOo0O;
    }

    public void OooO0O0(C1807iH c1807iH, C2092m7 c2092m7, View view) {
        Z6 z6 = new Z6(view);
        z6.OoooO0(view);
        this.OooO0oO.OooO00o(z6);
        z6.OoooOoo(c2092m7.getWidth(), c2092m7.getHeight(), this.OooO, System.nanoTime());
        new OooO0O0(c1807iH, z6, this.OooO, this.OooOO0, this.OooO0OO, OooO0o(c2092m7.getContext()), this.OooOOo0, this.OooOOo);
    }

    public void OooO0OO(C1807iH c1807iH, C2092m7 c2092m7, int i, androidx.constraintlayout.widget.OooO0o oooO0o, final View... viewArr) {
        if (this.OooO0Oo) {
            return;
        }
        int i2 = this.OooO0o;
        if (i2 == 2) {
            OooO0O0(c1807iH, c2092m7, viewArr[0]);
            return;
        }
        if (i2 == 1) {
            for (int i3 : c2092m7.getConstraintSetIds()) {
                if (i3 != i) {
                    androidx.constraintlayout.widget.OooO0o oooO0oO000000o = c2092m7.o000000o(i3);
                    for (View view : viewArr) {
                        androidx.constraintlayout.widget.OooO0o.OooO00o oooO00oO0OoOo0 = oooO0oO000000o.o0OoOo0(view.getId());
                        androidx.constraintlayout.widget.OooO0o.OooO00o oooO00o = this.OooO0oo;
                        if (oooO00o != null) {
                            oooO00o.OooO0oo(oooO00oO0OoOo0);
                            oooO00oO0OoOo0.OooO0oO.putAll(this.OooO0oo.OooO0oO);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.OooO0o oooO0o2 = new androidx.constraintlayout.widget.OooO0o();
        oooO0o2.Oooo0(oooO0o);
        for (View view2 : viewArr) {
            androidx.constraintlayout.widget.OooO0o.OooO00o oooO00oO0OoOo1 = oooO0o2.o0OoOo0(view2.getId());
            androidx.constraintlayout.widget.OooO0o.OooO00o oooO00o2 = this.OooO0oo;
            if (oooO00o2 != null) {
                oooO00o2.OooO0oo(oooO00oO0OoOo1);
                oooO00oO0OoOo1.OooO0oO.putAll(this.OooO0oo.OooO0oO);
            }
        }
        c2092m7.o000O0o(i, oooO0o2);
        c2092m7.o000O0o(androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0000oOO, oooO0o);
        c2092m7.Oooo0O0(androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0000oOO, -1, -1);
        C5002q7.OooO0O0 oooO0O0 = new C5002q7.OooO0O0(-1, c2092m7.OoooOoO, androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0000oOO, i);
        for (View view3 : viewArr) {
            OooOo0O(oooO0O0, view3);
        }
        c2092m7.setTransition(oooO0O0);
        c2092m7.o0000oO0(new Runnable() { // from class: com.ninja.engine.fH
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooOO0o(viewArr);
            }
        });
    }

    public boolean OooO0Oo(View view) {
        int i = this.OooOOoo;
        boolean z = i == -1 || view.getTag(i) != null;
        int i2 = this.OooOo00;
        return z && (i2 == -1 || view.getTag(i2) == null);
    }

    public Interpolator OooO0o(Context context) {
        int i = this.OooOOO0;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, this.OooOOOO);
        }
        if (i == -1) {
            return new OooO00o(C3699oOOoO.OooO0OO(this.OooOOO));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int OooO0o0() {
        return this.OooO0O0;
    }

    public int OooO0oO() {
        return this.OooOo0;
    }

    public int OooO0oo() {
        return this.OooOo0o;
    }

    public int OooOO0() {
        return this.OooO0OO;
    }

    public boolean OooOO0O() {
        return !this.OooO0Oo;
    }

    public final /* synthetic */ void OooOO0o(View[] viewArr) {
        if (this.OooOOo0 != -1) {
            for (View view : viewArr) {
                view.setTag(this.OooOOo0, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.OooOOo != -1) {
            for (View view2 : viewArr) {
                view2.setTag(this.OooOOo, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public final void OooOOO(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO000O0O);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0Ooooo) {
                this.OooO0O0 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0O0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0Oo0oo) {
                if (C2092m7.o000Oo00) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOO0O);
                    this.OooOO0O = resourceId;
                    if (resourceId == -1) {
                        this.OooOO0o = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.OooOO0o = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.OooOO0O = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOO0O);
                }
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OO0oo) {
                this.OooO0OO = typedArrayObtainStyledAttributes.getInt(index, this.OooO0OO);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OoOoO) {
                this.OooO0Oo = typedArrayObtainStyledAttributes.getBoolean(index, this.OooO0Oo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OOooO) {
                this.OooO0o0 = typedArrayObtainStyledAttributes.getInt(index, this.OooO0o0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OoOO0) {
                this.OooO = typedArrayObtainStyledAttributes.getInt(index, this.OooO);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.ooOOOOoo) {
                this.OooOO0 = typedArrayObtainStyledAttributes.getInt(index, this.OooOO0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OOo0o) {
                this.OooO0o = typedArrayObtainStyledAttributes.getInt(index, this.OooO0o);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OOoO0) {
                int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.OooOOOO = resourceId2;
                    if (resourceId2 != -1) {
                        this.OooOOO0 = -2;
                    }
                } else if (i2 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.OooOOO = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.OooOOO0 = -1;
                    } else {
                        this.OooOOOO = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.OooOOO0 = -2;
                    }
                } else {
                    this.OooOOO0 = typedArrayObtainStyledAttributes.getInteger(index, this.OooOOO0);
                }
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO000OOo) {
                this.OooOOo0 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOo0);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO000O) {
                this.OooOOo = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OoOOO) {
                this.OooOOoo = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOoo);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0OOooo) {
                this.OooOo00 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo00);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0o0o) {
                this.OooOo0O = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo0O);
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO000O0o) {
                this.OooOo0 = typedArrayObtainStyledAttributes.getInteger(index, this.OooOo0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean OooOOO0(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.OooOO0O == -1 && this.OooOO0o == null) || !OooO0Oo(view)) {
            return false;
        }
        if (view.getId() == this.OooOO0O) {
            return true;
        }
        return this.OooOO0o != null && (view.getLayoutParams() instanceof ConstraintLayout.OooO0O0) && (str = ((ConstraintLayout.OooO0O0) view.getLayoutParams()).Ooooo0o) != null && str.matches(this.OooOO0o);
    }

    public void OooOOOO(boolean z) {
        this.OooO0Oo = !z;
    }

    public void OooOOOo(int i) {
        this.OooO0O0 = i;
    }

    public void OooOOo(int i) {
        this.OooOo0o = i;
    }

    public void OooOOo0(int i) {
        this.OooOo0 = i;
    }

    public void OooOOoo(int i) {
        this.OooOo0O = i;
    }

    public boolean OooOo0(int i) {
        int i2 = this.OooO0OO;
        if (i2 == 1) {
            return i == 0;
        }
        if (i2 == 2) {
            return i == 1;
        }
        return i2 == 3 && i == 0;
    }

    public void OooOo00(int i) {
        this.OooO0OO = i;
    }

    public final void OooOo0O(C5002q7.OooO0O0 oooO0O0, View view) {
        int i = this.OooO;
        if (i != -1) {
            oooO0O0.Oooo0oo(i);
        }
        oooO0O0.OoooOO0(this.OooO0o0);
        oooO0O0.OoooO00(this.OooOOO0, this.OooOOO, this.OooOOOO);
        int id = view.getId();
        C4905oooooOO c4905oooooOO = this.OooO0oO;
        if (c4905oooooOO != null) {
            ArrayList<AbstractC4893ooooOoo> arrayListOooO0Oo = c4905oooooOO.OooO0Oo(-1);
            C4905oooooOO c4905oooooOO2 = new C4905oooooOO();
            Iterator<AbstractC4893ooooOoo> it = arrayListOooO0Oo.iterator();
            while (it.hasNext()) {
                c4905oooooOO2.OooO0OO(it.next().clone().OooOO0O(id));
            }
            oooO0O0.OooOo00(c4905oooooOO2);
        }
    }

    public String toString() {
        return "ViewTransition(" + C3441oO0ooO0o.OooO(this.OooOOOo, this.OooO0O0) + C5333v7.OooO0Oo;
    }
}
