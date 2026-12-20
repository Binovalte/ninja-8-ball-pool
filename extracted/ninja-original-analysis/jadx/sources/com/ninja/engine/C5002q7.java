package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5002q7 {
    public static final int OooOo = 0;
    public static final String OooOo0 = "MotionScene";
    public static final boolean OooOo0O = false;
    public static final int OooOo0o = 8;
    public static final int OooOoO = -1;
    public static final int OooOoO0 = 1;
    public static final int OooOoOO = -2;
    public static final boolean OooOoo = false;
    public static final int OooOoo0 = -1;
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final String Oooo = "ViewTransition";
    public static final String Oooo0 = "OnSwipe";
    public static final int Oooo000 = 2;
    public static final String Oooo00O = "MotionScene";
    public static final String Oooo00o = "Transition";
    public static final String Oooo0O0 = "OnClick";
    public static final String Oooo0OO = "StateSet";
    public static final String Oooo0o = "include";
    public static final String Oooo0o0 = "Include";
    public static final String Oooo0oO = "KeyFrameSet";
    public static final String Oooo0oo = "ConstraintSet";
    public static final int OoooO = 3;
    public static final int OoooO0 = 1;
    public static final int OoooO00 = 0;
    public static final int OoooO0O = 2;
    public static final int OoooOO0 = 4;
    public static final int OoooOOO = 6;
    public static final int o000oOoO = 5;
    public final C2092m7 OooO00o;
    public MotionEvent OooOOO0;
    public C2092m7.InterfaceC2096OooO0oo OooOOOo;
    public final C1807iH OooOOo;
    public boolean OooOOo0;
    public float OooOOoo;
    public float OooOo00;
    public androidx.constraintlayout.widget.OooOOO OooO0O0 = null;
    public OooO0O0 OooO0OO = null;
    public boolean OooO0Oo = false;
    public ArrayList<OooO0O0> OooO0o0 = new ArrayList<>();
    public OooO0O0 OooO0o = null;
    public ArrayList<OooO0O0> OooO0oO = new ArrayList<>();
    public SparseArray<androidx.constraintlayout.widget.OooO0o> OooO0oo = new SparseArray<>();
    public HashMap<String, Integer> OooO = new HashMap<>();
    public SparseIntArray OooOO0 = new SparseIntArray();
    public int OooOO0O = 400;
    public int OooOO0o = 0;
    public boolean OooOOO = false;
    public boolean OooOOOO = false;

    /* JADX INFO: renamed from: com.ninja.engine.q7$OooO00o */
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

    /* JADX INFO: renamed from: com.ninja.engine.q7$OooO0O0 */
    public static class OooO0O0 {
        public static final int OooOOoo = 0;
        public static final int OooOo = 1;
        public static final int OooOo0 = 2;
        public static final int OooOo00 = 1;
        public static final int OooOo0O = 3;
        public static final int OooOo0o = 4;
        public static final int OooOoO = 4;
        public static final int OooOoO0 = 2;
        public static final int OooOoOO = -2;
        public static final int OooOoo = 0;
        public static final int OooOoo0 = -1;
        public static final int OooOooO = 1;
        public static final int OooOooo = 2;
        public static final int Oooo0 = 6;
        public static final int Oooo000 = 3;
        public static final int Oooo00O = 4;
        public static final int Oooo00o = 5;
        public float OooO;
        public int OooO00o;
        public boolean OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public String OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public int OooO0oo;
        public final C5002q7 OooOO0;
        public ArrayList<C4905oooooOO> OooOO0O;
        public C5336vA OooOO0o;
        public int OooOOO;
        public ArrayList<OooO00o> OooOOO0;
        public boolean OooOOOO;
        public int OooOOOo;
        public int OooOOo;
        public int OooOOo0;

        /* JADX INFO: renamed from: com.ninja.engine.q7$OooO0O0$OooO00o */
        public static class OooO00o implements View.OnClickListener {
            public static final int OooOo = 16;
            public static final int OooOo0O = 1;
            public static final int OooOo0o = 17;
            public static final int OooOoO = 4096;
            public static final int OooOoO0 = 256;
            public final OooO0O0 OooOOoo;
            public int OooOo0;
            public int OooOo00;

            public OooO00o(Context context, OooO0O0 oooO0O0, XmlPullParser xmlPullParser) {
                this.OooOo00 = -1;
                this.OooOo0 = 17;
                this.OooOOoo = oooO0O0;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0O0);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i);
                    if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0O0o) {
                        this.OooOo00 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo00);
                    } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo0O0O) {
                        this.OooOo0 = typedArrayObtainStyledAttributes.getInt(index, this.OooOo0);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public void OooO00o(C2092m7 c2092m7, int i, OooO0O0 oooO0O0) {
                int i2 = this.OooOo00;
                View viewFindViewById = c2092m7;
                if (i2 != -1) {
                    viewFindViewById = c2092m7.findViewById(i2);
                }
                if (viewFindViewById == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("OnClick could not find id ");
                    sb.append(this.OooOo00);
                    return;
                }
                int i3 = oooO0O0.OooO0Oo;
                int i4 = oooO0O0.OooO0OO;
                if (i3 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i5 = this.OooOo0;
                boolean z = false;
                boolean z2 = ((i5 & 1) != 0 && i == i3) | ((i5 & 1) != 0 && i == i3) | ((i5 & 256) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
                if ((i5 & 4096) != 0 && i == i4) {
                    z = true;
                }
                if (z2 || z) {
                    viewFindViewById.setOnClickListener(this);
                }
            }

            public boolean OooO0O0(OooO0O0 oooO0O0, C2092m7 c2092m7) {
                OooO0O0 oooO0O1 = this.OooOOoo;
                if (oooO0O1 == oooO0O0) {
                    return true;
                }
                int i = oooO0O1.OooO0OO;
                int i2 = this.OooOOoo.OooO0Oo;
                int i3 = c2092m7.OooooOO;
                if (i2 == -1) {
                    return i3 != i;
                }
                return i3 == i2 || i3 == i;
            }

            public void OooO0OO(C2092m7 c2092m7) {
                int i = this.OooOo00;
                if (i == -1) {
                    return;
                }
                View viewFindViewById = c2092m7.findViewById(i);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(" (*)  could not find id ");
                sb.append(this.OooOo00);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                float f;
                C2092m7 c2092m7 = this.OooOOoo.OooOO0.OooO00o;
                if (c2092m7.o0000()) {
                    if (this.OooOOoo.OooO0Oo == -1) {
                        int currentState = c2092m7.getCurrentState();
                        if (currentState == -1) {
                            c2092m7.o0000oo0(this.OooOOoo.OooO0OO);
                            return;
                        }
                        OooO0O0 oooO0O0 = new OooO0O0(this.OooOOoo.OooOO0, this.OooOOoo);
                        oooO0O0.OooO0Oo = currentState;
                        oooO0O0.OooO0OO = this.OooOOoo.OooO0OO;
                        c2092m7.setTransition(oooO0O0);
                        c2092m7.o0000o();
                        return;
                    }
                    OooO0O0 oooO0O1 = this.OooOOoo.OooOO0.OooO0OO;
                    int i = this.OooOo0;
                    boolean z = false;
                    boolean z2 = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    boolean z3 = ((i & 16) == 0 && (i & 4096) == 0) ? false : true;
                    if (z2 && z3) {
                        OooO0O0 oooO0O2 = this.OooOOoo.OooOO0.OooO0OO;
                        OooO0O0 oooO0O3 = this.OooOOoo;
                        if (oooO0O2 != oooO0O3) {
                            c2092m7.setTransition(oooO0O3);
                        }
                        if (c2092m7.getCurrentState() != c2092m7.getEndState() && c2092m7.getProgress() <= 0.5f) {
                            z = z2;
                            z3 = false;
                        }
                    } else {
                        z = z2;
                    }
                    if (OooO0O0(oooO0O1, c2092m7)) {
                        if (z && (this.OooOo0 & 1) != 0) {
                            c2092m7.setTransition(this.OooOOoo);
                            c2092m7.o0000o();
                            return;
                        }
                        if (z3 && (this.OooOo0 & 16) != 0) {
                            c2092m7.setTransition(this.OooOOoo);
                            c2092m7.o0000oOO();
                            return;
                        }
                        if (z && (this.OooOo0 & 256) != 0) {
                            c2092m7.setTransition(this.OooOOoo);
                            f = 1.0f;
                        } else {
                            if (!z3 || (this.OooOo0 & 4096) == 0) {
                                return;
                            }
                            c2092m7.setTransition(this.OooOOoo);
                            f = 0.0f;
                        }
                        c2092m7.setProgress(f);
                    }
                }
            }

            public OooO00o(OooO0O0 oooO0O0, int i, int i2) {
                this.OooOOoo = oooO0O0;
                this.OooOo00 = i;
                this.OooOo0 = i2;
            }
        }

        public OooO0O0(int i, C5002q7 c5002q7, int i2, int i3) {
            this.OooO00o = -1;
            this.OooO0O0 = false;
            this.OooO0OO = -1;
            this.OooO0Oo = -1;
            this.OooO0o0 = 0;
            this.OooO0o = null;
            this.OooO0oO = -1;
            this.OooO0oo = 400;
            this.OooO = 0.0f;
            this.OooOO0O = new ArrayList<>();
            this.OooOO0o = null;
            this.OooOOO0 = new ArrayList<>();
            this.OooOOO = 0;
            this.OooOOOO = false;
            this.OooOOOo = -1;
            this.OooOOo0 = 0;
            this.OooOOo = 0;
            this.OooO00o = i;
            this.OooOO0 = c5002q7;
            this.OooO0Oo = i2;
            this.OooO0OO = i3;
            this.OooO0oo = c5002q7.OooOO0O;
            this.OooOOo0 = c5002q7.OooOO0o;
        }

        public final void OooOo(C5002q7 c5002q7, Context context, TypedArray typedArray) {
            androidx.constraintlayout.widget.OooO0o oooO0o;
            SparseArray sparseArray;
            int i;
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.ooo0Oo0) {
                    this.OooO0OO = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.OooO0OO);
                    if ("layout".equals(resourceTypeName)) {
                        oooO0o = new androidx.constraintlayout.widget.OooO0o();
                        oooO0o.o0Oo0oo(context, this.OooO0OO);
                        sparseArray = c5002q7.OooO0oo;
                        i = this.OooO0OO;
                        sparseArray.append(i, oooO0o);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.OooO0OO = c5002q7.Ooooo00(context, this.OooO0OO);
                    }
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooooo) {
                    this.OooO0Oo = typedArray.getResourceId(index, this.OooO0Oo);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.OooO0Oo);
                    if ("layout".equals(resourceTypeName2)) {
                        oooO0o = new androidx.constraintlayout.widget.OooO0o();
                        oooO0o.o0Oo0oo(context, this.OooO0Oo);
                        sparseArray = c5002q7.OooO0oo;
                        i = this.OooO0Oo;
                        sparseArray.append(i, oooO0o);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.OooO0Oo = c5002q7.Ooooo00(context, this.OooO0Oo);
                    }
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o) {
                    int i3 = typedArray.peekValue(index).type;
                    if (i3 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.OooO0oO = resourceId;
                        if (resourceId != -1) {
                            this.OooO0o0 = -2;
                        }
                    } else if (i3 == 3) {
                        String string = typedArray.getString(index);
                        this.OooO0o = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.OooO0oO = typedArray.getResourceId(index, -1);
                                this.OooO0o0 = -2;
                            } else {
                                this.OooO0o0 = -1;
                            }
                        }
                    } else {
                        this.OooO0o0 = typedArray.getInteger(index, this.OooO0o0);
                    }
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oooooO) {
                    int i4 = typedArray.getInt(index, this.OooO0oo);
                    this.OooO0oo = i4;
                    if (i4 < 8) {
                        this.OooO0oo = 8;
                    }
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO00000o) {
                    this.OooO = typedArray.getFloat(index, this.OooO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooooo0) {
                    this.OooOOO = typedArray.getInteger(index, this.OooOOO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooooOo) {
                    this.OooO00o = typedArray.getResourceId(index, this.OooO00o);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0000O) {
                    this.OooOOOO = typedArray.getBoolean(index, this.OooOOOO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO00000) {
                    this.OooOOOo = typedArray.getInteger(index, -1);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oooooo) {
                    this.OooOOo0 = typedArray.getInteger(index, 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO0000Oo) {
                    this.OooOOo = typedArray.getInteger(index, 0);
                }
            }
            if (this.OooO0Oo == -1) {
                this.OooO0O0 = true;
            }
        }

        public void OooOo0(int i, int i2) {
            for (OooO00o oooO00o : this.OooOOO0) {
                if (oooO00o.OooOo00 == i) {
                    oooO00o.OooOo0 = i2;
                    return;
                }
            }
            this.OooOOO0.add(new OooO00o(this, i, i2));
        }

        public void OooOo00(C4905oooooOO c4905oooooOO) {
            this.OooOO0O.add(c4905oooooOO);
        }

        public void OooOo0O(Context context, XmlPullParser xmlPullParser) {
            this.OooOOO0.add(new OooO00o(context, this, xmlPullParser));
        }

        public String OooOo0o(Context context) {
            String resourceEntryName = this.OooO0Oo == -1 ? "null" : context.getResources().getResourceEntryName(this.OooO0Oo);
            if (this.OooO0OO == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.OooO0OO);
        }

        public int OooOoO() {
            return this.OooOOO;
        }

        public final void OooOoO0(C5002q7 c5002q7, Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooooO0);
            OooOo(c5002q7, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public int OooOoOO() {
            return this.OooO0oo;
        }

        public int OooOoo() {
            return this.OooO00o;
        }

        public int OooOoo0() {
            return this.OooO0OO;
        }

        public List<C4905oooooOO> OooOooO() {
            return this.OooOO0O;
        }

        public int OooOooo() {
            return this.OooOOo0;
        }

        public void Oooo(boolean z) {
            this.OooOOOO = !z;
        }

        public int Oooo0() {
            return this.OooO0Oo;
        }

        public List<OooO00o> Oooo000() {
            return this.OooOOO0;
        }

        public int Oooo00O() {
            return this.OooOOOo;
        }

        public float Oooo00o() {
            return this.OooO;
        }

        public C5336vA Oooo0O0() {
            return this.OooOO0o;
        }

        public boolean Oooo0OO() {
            return !this.OooOOOO;
        }

        public void Oooo0o(int i) {
            OooO00o next;
            Iterator<OooO00o> it = this.OooOOO0.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.OooOo00 != i);
            if (next != null) {
                this.OooOOO0.remove(next);
            }
        }

        public boolean Oooo0o0(int i) {
            return (i & this.OooOOo) != 0;
        }

        public void Oooo0oO(int i) {
            this.OooOOO = i;
        }

        public void Oooo0oo(int i) {
            this.OooO0oo = Math.max(i, 8);
        }

        public void OoooO(int i) {
            C5336vA c5336vAOooo0O0 = Oooo0O0();
            if (c5336vAOooo0O0 != null) {
                c5336vAOooo0O0.Oooo000(i);
            }
        }

        public void OoooO0(int i) {
            this.OooOOo0 = i;
        }

        public void OoooO00(int i, String str, int i2) {
            this.OooO0o0 = i;
            this.OooO0o = str;
            this.OooO0oO = i2;
        }

        public void OoooO0O(C1412cc c1412cc) {
            this.OooOO0o = c1412cc == null ? null : new C5336vA(this.OooOO0.OooO00o, c1412cc);
        }

        public void OoooOO0(int i) {
            this.OooOOOo = i;
        }

        public void OoooOOO(int i) {
            this.OooOOo = i;
        }

        public void o000oOoO(float f) {
            this.OooO = f;
        }

        public OooO0O0(C5002q7 c5002q7, Context context, XmlPullParser xmlPullParser) {
            this.OooO00o = -1;
            this.OooO0O0 = false;
            this.OooO0OO = -1;
            this.OooO0Oo = -1;
            this.OooO0o0 = 0;
            this.OooO0o = null;
            this.OooO0oO = -1;
            this.OooO0oo = 400;
            this.OooO = 0.0f;
            this.OooOO0O = new ArrayList<>();
            this.OooOO0o = null;
            this.OooOOO0 = new ArrayList<>();
            this.OooOOO = 0;
            this.OooOOOO = false;
            this.OooOOOo = -1;
            this.OooOOo0 = 0;
            this.OooOOo = 0;
            this.OooO0oo = c5002q7.OooOO0O;
            this.OooOOo0 = c5002q7.OooOO0o;
            this.OooOO0 = c5002q7;
            OooOoO0(c5002q7, context, Xml.asAttributeSet(xmlPullParser));
        }

        public OooO0O0(C5002q7 c5002q7, OooO0O0 oooO0O0) {
            this.OooO00o = -1;
            this.OooO0O0 = false;
            this.OooO0OO = -1;
            this.OooO0Oo = -1;
            this.OooO0o0 = 0;
            this.OooO0o = null;
            this.OooO0oO = -1;
            this.OooO0oo = 400;
            this.OooO = 0.0f;
            this.OooOO0O = new ArrayList<>();
            this.OooOO0o = null;
            this.OooOOO0 = new ArrayList<>();
            this.OooOOO = 0;
            this.OooOOOO = false;
            this.OooOOOo = -1;
            this.OooOOo0 = 0;
            this.OooOOo = 0;
            this.OooOO0 = c5002q7;
            this.OooO0oo = c5002q7.OooOO0O;
            if (oooO0O0 != null) {
                this.OooOOOo = oooO0O0.OooOOOo;
                this.OooO0o0 = oooO0O0.OooO0o0;
                this.OooO0o = oooO0O0.OooO0o;
                this.OooO0oO = oooO0O0.OooO0oO;
                this.OooO0oo = oooO0O0.OooO0oo;
                this.OooOO0O = oooO0O0.OooOO0O;
                this.OooO = oooO0O0.OooO;
                this.OooOOo0 = oooO0O0.OooOOo0;
            }
        }
    }

    public C5002q7(Context context, C2092m7 c2092m7, int i) {
        this.OooO00o = c2092m7;
        this.OooOOo = new C1807iH(c2092m7);
        OoooOOO(context, i);
        this.OooO0oo.put(androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0ooOO0, new androidx.constraintlayout.widget.OooO0o());
        this.OooO.put("motion_base", Integer.valueOf(androidx.constraintlayout.widget.OooOO0O.OooO0O0.o0ooOO0));
    }

    public static String OooOoOO(Context context, int i, XmlPullParser xmlPullParser) {
        return ".(" + C3441oO0ooO0o.OooO(context, i) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    public static String oo000o(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf(47);
        return iIndexOf < 0 ? str : str.substring(iIndexOf + 1);
    }

    public boolean OooO(C2092m7 c2092m7, int i) {
        OooO0O0 oooO0O0;
        if (OoooOO0() || this.OooO0Oo) {
            return false;
        }
        for (OooO0O0 oooO0O1 : this.OooO0o0) {
            if (oooO0O1.OooOOO != 0 && ((oooO0O0 = this.OooO0OO) != oooO0O1 || !oooO0O0.Oooo0o0(2))) {
                if (i == oooO0O1.OooO0Oo && (oooO0O1.OooOOO == 4 || oooO0O1.OooOOO == 2)) {
                    C2092m7.EnumC2097OooOO0o enumC2097OooOO0o = C2092m7.EnumC2097OooOO0o.FINISHED;
                    c2092m7.setState(enumC2097OooOO0o);
                    c2092m7.setTransition(oooO0O1);
                    if (oooO0O1.OooOOO == 4) {
                        c2092m7.o0000o();
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.SETUP);
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.MOVING);
                    } else {
                        c2092m7.setProgress(1.0f);
                        c2092m7.o0Oo0oo(true);
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.SETUP);
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.MOVING);
                        c2092m7.setState(enumC2097OooOO0o);
                        c2092m7.o0000O0O();
                    }
                    return true;
                }
                if (i == oooO0O1.OooO0OO && (oooO0O1.OooOOO == 3 || oooO0O1.OooOOO == 1)) {
                    C2092m7.EnumC2097OooOO0o enumC2097OooOO0o2 = C2092m7.EnumC2097OooOO0o.FINISHED;
                    c2092m7.setState(enumC2097OooOO0o2);
                    c2092m7.setTransition(oooO0O1);
                    if (oooO0O1.OooOOO == 3) {
                        c2092m7.o0000oOO();
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.SETUP);
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.MOVING);
                    } else {
                        c2092m7.setProgress(0.0f);
                        c2092m7.o0Oo0oo(true);
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.SETUP);
                        c2092m7.setState(C2092m7.EnumC2097OooOO0o.MOVING);
                        c2092m7.setState(enumC2097OooOO0o2);
                        c2092m7.o0000O0O();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void OooO0o(C2092m7 c2092m7, int i) {
        for (OooO0O0 oooO0O0 : this.OooO0o0) {
            if (oooO0O0.OooOOO0.size() > 0) {
                Iterator it = oooO0O0.OooOOO0.iterator();
                while (it.hasNext()) {
                    ((OooO0O0.OooO00o) it.next()).OooO0OO(c2092m7);
                }
            }
        }
        for (OooO0O0 oooO0O1 : this.OooO0oO) {
            if (oooO0O1.OooOOO0.size() > 0) {
                Iterator it2 = oooO0O1.OooOOO0.iterator();
                while (it2.hasNext()) {
                    ((OooO0O0.OooO00o) it2.next()).OooO0OO(c2092m7);
                }
            }
        }
        for (OooO0O0 oooO0O2 : this.OooO0o0) {
            if (oooO0O2.OooOOO0.size() > 0) {
                Iterator it3 = oooO0O2.OooOOO0.iterator();
                while (it3.hasNext()) {
                    ((OooO0O0.OooO00o) it3.next()).OooO00o(c2092m7, i, oooO0O2);
                }
            }
        }
        for (OooO0O0 oooO0O3 : this.OooO0oO) {
            if (oooO0O3.OooOOO0.size() > 0) {
                Iterator it4 = oooO0O3.OooOOO0.iterator();
                while (it4.hasNext()) {
                    ((OooO0O0.OooO00o) it4.next()).OooO00o(c2092m7, i, oooO0O3);
                }
            }
        }
    }

    public void OooO0oO(OooO0O0 oooO0O0) {
        int iOooOo0o = OooOo0o(oooO0O0);
        if (iOooOo0o == -1) {
            this.OooO0o0.add(oooO0O0);
        } else {
            this.OooO0o0.set(iOooOo0o, oooO0O0);
        }
    }

    public boolean OooO0oo(int i, Z6 z6) {
        return this.OooOOo.OooO0o0(i, z6);
    }

    public OooO0O0 OooOO0(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.OooO0OO;
        }
        List<OooO0O0> listOoooO0 = OoooO0(i);
        RectF rectF = new RectF();
        float f3 = 0.0f;
        OooO0O0 oooO0O0 = null;
        for (OooO0O0 oooO0O1 : listOoooO0) {
            if (!oooO0O1.OooOOOO && oooO0O1.OooOO0o != null) {
                oooO0O1.OooOO0o.OooOooO(this.OooOOo0);
                RectF rectFOooOOo = oooO0O1.OooOO0o.OooOOo(this.OooO00o, rectF);
                if (rectFOooOOo == null || motionEvent == null || rectFOooOOo.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFOooO0oO = oooO0O1.OooOO0o.OooO0oO(this.OooO00o, rectF);
                    if (rectFOooO0oO == null || motionEvent == null || rectFOooO0oO.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fOooO00o = oooO0O1.OooOO0o.OooO00o(f, f2);
                        if (oooO0O1.OooOO0o.OooOO0o && motionEvent != null) {
                            float x = motionEvent.getX() - oooO0O1.OooOO0o.OooO;
                            float y = motionEvent.getY() - oooO0O1.OooOO0o.OooOO0;
                            fOooO00o = ((float) (Math.atan2(f2 + y, f + x) - Math.atan2(x, y))) * 10.0f;
                        }
                        float f4 = fOooO00o * (oooO0O1.OooO0OO == i ? -1.0f : 1.1f);
                        if (f4 > f3) {
                            oooO0O0 = oooO0O1;
                            f3 = f4;
                        }
                    }
                }
            }
        }
        return oooO0O0;
    }

    public void OooOO0O(boolean z) {
        this.OooO0Oo = z;
    }

    public void OooOO0o(int i, boolean z) {
        this.OooOOo.OooO0o(i, z);
    }

    public int OooOOO() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0;
        }
        return this.OooO0OO.OooOO0o.OooO0o0();
    }

    public int OooOOO0() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            return oooO0O0.OooOOOo;
        }
        return -1;
    }

    public androidx.constraintlayout.widget.OooO0o OooOOOO(int i) {
        return OooOOOo(i, -1, -1);
    }

    public androidx.constraintlayout.widget.OooO0o OooOOOo(int i, int i2, int i3) {
        androidx.constraintlayout.widget.OooO0o oooO0o;
        int iOooO0o0;
        androidx.constraintlayout.widget.OooOOO oooOOO = this.OooO0O0;
        if (oooOOO != null && (iOooO0o0 = oooOOO.OooO0o0(i, i2, i3)) != -1) {
            i = iOooO0o0;
        }
        if (this.OooO0oo.get(i) == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Warning could not find ConstraintSet id/");
            sb.append(C3441oO0ooO0o.OooO(this.OooO00o.getContext(), i));
            sb.append(" In MotionScene");
            SparseArray<androidx.constraintlayout.widget.OooO0o> sparseArray = this.OooO0oo;
            oooO0o = sparseArray.get(sparseArray.keyAt(0));
        } else {
            oooO0o = this.OooO0oo.get(i);
        }
        return oooO0o;
    }

    public int[] OooOOo() {
        int size = this.OooO0oo.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.OooO0oo.keyAt(i);
        }
        return iArr;
    }

    public androidx.constraintlayout.widget.OooO0o OooOOo0(Context context, String str) {
        for (int i = 0; i < this.OooO0oo.size(); i++) {
            int iKeyAt = this.OooO0oo.keyAt(i);
            if (str.equals(context.getResources().getResourceName(iKeyAt))) {
                return this.OooO0oo.get(iKeyAt);
            }
        }
        return null;
    }

    public ArrayList<OooO0O0> OooOOoo() {
        return this.OooO0o0;
    }

    public Interpolator OooOo() {
        int i = this.OooO0OO.OooO0o0;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this.OooO00o.getContext(), this.OooO0OO.OooO0oO);
        }
        if (i == -1) {
            return new OooO00o(C3699oOOoO.OooO0OO(this.OooO0OO.OooO0o));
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

    public int OooOo0() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null) {
            return -1;
        }
        return oooO0O0.OooO0OO;
    }

    public int OooOo00() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        return oooO0O0 != null ? oooO0O0.OooO0oo : this.OooOO0O;
    }

    public final int OooOo0O(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    public final int OooOo0o(OooO0O0 oooO0O0) {
        int i = oooO0O0.OooO00o;
        if (i == -1) {
            throw new IllegalArgumentException("The transition must have an id");
        }
        for (int i2 = 0; i2 < this.OooO0o0.size(); i2++) {
            if (this.OooO0o0.get(i2).OooO00o == i) {
                return i2;
            }
        }
        return -1;
    }

    public void OooOoO(Z6 z6) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            Iterator it = oooO0O0.OooOO0O.iterator();
            while (it.hasNext()) {
                ((C4905oooooOO) it.next()).OooO0O0(z6);
            }
        } else {
            OooO0O0 oooO0O1 = this.OooO0o;
            if (oooO0O1 != null) {
                Iterator it2 = oooO0O1.OooOO0O.iterator();
                while (it2.hasNext()) {
                    ((C4905oooooOO) it2.next()).OooO0O0(z6);
                }
            }
        }
    }

    public AbstractC4893ooooOoo OooOoO0(Context context, int i, int i2, int i3) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null) {
            return null;
        }
        for (C4905oooooOO c4905oooooOO : oooO0O0.OooOO0O) {
            for (Integer num : c4905oooooOO.OooO0o0()) {
                if (i2 == num.intValue()) {
                    for (AbstractC4893ooooOoo abstractC4893ooooOoo : c4905oooooOO.OooO0Oo(num.intValue())) {
                        if (abstractC4893ooooOoo.OooO00o == i3 && abstractC4893ooooOoo.OooO0Oo == i) {
                            return abstractC4893ooooOoo;
                        }
                    }
                }
            }
        }
        return null;
    }

    public float OooOoo() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooO();
    }

    public int[] OooOoo0(String... strArr) {
        int size = this.OooO0oo.size();
        int[] iArr = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            androidx.constraintlayout.widget.OooO0o oooO0oValueAt = this.OooO0oo.valueAt(i2);
            int iKeyAt = this.OooO0oo.keyAt(i2);
            if (oooO0oValueAt.o0O0O00(strArr)) {
                oooO0oValueAt.o00oO0o();
                iArr[i] = iKeyAt;
                i++;
            }
        }
        return Arrays.copyOf(iArr, i);
    }

    public float OooOooO() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooOO0();
    }

    public boolean OooOooo() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return false;
        }
        return this.OooO0OO.OooOO0o.OooOO0O();
    }

    public OooO0O0 Oooo(int i) {
        for (OooO0O0 oooO0O0 : this.OooO0o0) {
            if (oooO0O0.OooO00o == i) {
                return oooO0O0;
            }
        }
        return null;
    }

    public int Oooo0() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0;
        }
        return this.OooO0OO.OooOO0o.OooOOO0();
    }

    public float Oooo000(View view, int i) {
        return 0.0f;
    }

    public float Oooo00O(float f, float f2) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooOO0o(f, f2);
    }

    public final int Oooo00o(int i) {
        int iOooO0o0;
        androidx.constraintlayout.widget.OooOOO oooOOO = this.OooO0O0;
        return (oooOOO == null || (iOooO0o0 = oooOOO.OooO0o0(i, -1, -1)) == -1) ? i : iOooO0o0;
    }

    public float Oooo0O0() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooOOO();
    }

    public float Oooo0OO() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooOOOO();
    }

    public float Oooo0o() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooOOo0();
    }

    public float Oooo0o0() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return 0.0f;
        }
        return this.OooO0OO.OooOO0o.OooOOOo();
    }

    public float Oooo0oO() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            return oooO0O0.OooO;
        }
        return 0.0f;
    }

    public int Oooo0oo() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null) {
            return -1;
        }
        return oooO0O0.OooO0Oo;
    }

    public boolean OoooO(View view, int i) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null) {
            return false;
        }
        Iterator it = oooO0O0.OooOO0O.iterator();
        while (it.hasNext()) {
            Iterator<AbstractC4893ooooOoo> it2 = ((C4905oooooOO) it.next()).OooO0Oo(view.getId()).iterator();
            while (it2.hasNext()) {
                if (it2.next().OooO00o == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<OooO0O0> OoooO0(int i) {
        int iOooo00o = Oooo00o(i);
        ArrayList arrayList = new ArrayList();
        for (OooO0O0 oooO0O0 : this.OooO0o0) {
            if (oooO0O0.OooO0Oo == iOooo00o || oooO0O0.OooO0OO == iOooo00o) {
                arrayList.add(oooO0O0);
            }
        }
        return arrayList;
    }

    public int OoooO00(int i) {
        Iterator<OooO0O0> it = this.OooO0o0.iterator();
        while (it.hasNext()) {
            if (it.next().OooO0Oo == i) {
                return 0;
            }
        }
        return 1;
    }

    public final boolean OoooO0O(int i) {
        int i2 = this.OooOO0.get(i);
        int size = this.OooOO0.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            int i3 = size - 1;
            if (size < 0) {
                return true;
            }
            i2 = this.OooOO0.get(i2);
            size = i3;
        }
        return false;
    }

    public final boolean OoooOO0() {
        return this.OooOOOo != null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    public final void OoooOOO(Context context, int i) {
        StringBuilder sb;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            int eventType = xml.getEventType();
            OooO0O0 oooO0O0 = null;
            while (true) {
                if (eventType == 1) {
                    return;
                }
                if (eventType == 2) {
                    switch (xml.getName()) {
                        case "MotionScene":
                            OooooO0(context, xml);
                            break;
                        case "Transition":
                            ArrayList<OooO0O0> arrayList = this.OooO0o0;
                            oooO0O0 = new OooO0O0(this, context, xml);
                            arrayList.add(oooO0O0);
                            if (this.OooO0OO == null && !oooO0O0.OooO0O0) {
                                this.OooO0OO = oooO0O0;
                                if (oooO0O0.OooOO0o != null) {
                                    this.OooO0OO.OooOO0o.OooOooO(this.OooOOo0);
                                }
                            }
                            if (!oooO0O0.OooO0O0) {
                                break;
                            } else {
                                if (oooO0O0.OooO0OO == -1) {
                                    this.OooO0o = oooO0O0;
                                } else {
                                    this.OooO0oO.add(oooO0O0);
                                }
                                this.OooO0o0.remove(oooO0O0);
                                break;
                            }
                            break;
                        case "OnSwipe":
                            if (oooO0O0 == null) {
                                String resourceEntryName = context.getResources().getResourceEntryName(i);
                                int lineNumber = xml.getLineNumber();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(" OnSwipe (");
                                sb2.append(resourceEntryName);
                                sb2.append(".xml:");
                                sb2.append(lineNumber);
                                sb2.append(C5333v7.OooO0Oo);
                            }
                            if (oooO0O0 == null) {
                                break;
                            } else {
                                oooO0O0.OooOO0o = new C5336vA(context, this.OooO00o, xml);
                                break;
                            }
                            break;
                        case "OnClick":
                            if (oooO0O0 != null && !this.OooO00o.isInEditMode()) {
                                oooO0O0.OooOo0O(context, xml);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "StateSet":
                            this.OooO0O0 = new androidx.constraintlayout.widget.OooOOO(context, xml);
                            break;
                        case "ConstraintSet":
                            OoooOoo(context, xml);
                            break;
                        case "include":
                        case "Include":
                            Ooooo0o(context, xml);
                            break;
                        case "KeyFrameSet":
                            C4905oooooOO c4905oooooOO = new C4905oooooOO(context, xml);
                            if (oooO0O0 == null) {
                                break;
                            } else {
                                oooO0O0.OooOO0O.add(c4905oooooOO);
                                break;
                            }
                            break;
                        case "ViewTransition":
                            this.OooOOo.OooO0O0(new C1671gH(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException unused) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
        } catch (XmlPullParserException unused2) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
        }
    }

    public int OoooOOo(String str) {
        Integer num = this.OooO.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String OoooOo0(int i) {
        for (Map.Entry<String, Integer> entry : this.OooO.entrySet()) {
            Integer value = entry.getValue();
            if (value != null && value.intValue() == i) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final int OoooOoo(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.OooO0o oooO0o = new androidx.constraintlayout.widget.OooO0o();
        oooO0o.o0000OoO(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int iOooOo0O = -1;
        int iOooOo0O2 = -1;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            attributeName.hashCode();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iOooOo0O2 = OooOo0O(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        oooO0o.OooO0o0 = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.hashCode();
                        switch (attributeValue) {
                            case "x_left":
                                oooO0o.OooO0o0 = 4;
                                break;
                            case "left":
                                oooO0o.OooO0o0 = 2;
                                break;
                            case "none":
                                oooO0o.OooO0o0 = 0;
                                break;
                            case "right":
                                oooO0o.OooO0o0 = 1;
                                break;
                            case "x_right":
                                oooO0o.OooO0o0 = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iOooOo0O = OooOo0O(context, attributeValue);
                    this.OooO.put(oo000o(attributeValue), Integer.valueOf(iOooOo0O));
                    oooO0o.OooO0O0 = C3441oO0ooO0o.OooO(context, iOooOo0O);
                    break;
                case "stateLabels":
                    oooO0o.o000O00(attributeValue);
                    break;
            }
        }
        if (iOooOo0O != -1) {
            if (this.OooO00o.o0ooOoO != 0) {
                oooO0o.o000OO00(true);
            }
            oooO0o.o0OO00O(context, xmlPullParser);
            if (iOooOo0O2 != -1) {
                this.OooOO0.put(iOooOo0O, iOooOo0O2);
            }
            this.OooO0oo.put(iOooOo0O, oooO0o);
        }
        return iOooOo0O;
    }

    public final int Ooooo00(Context context, int i) {
        StringBuilder sb;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return OoooOoo(context, xml);
                }
            }
            return -1;
        } catch (IOException unused) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
            return -1;
        } catch (XmlPullParserException unused2) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
            return -1;
        }
    }

    public final void Ooooo0o(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO000Oo0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.oO000Oo) {
                Ooooo00(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void OooooO0(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00OO);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00Oo) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.OooOO0O);
                this.OooOO0O = i2;
                if (i2 < 8) {
                    this.OooOO0O = 8;
                }
            } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oo00o0) {
                this.OooOO0o = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void OooooOO(float f, float f2) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return;
        }
        this.OooO0OO.OooOO0o.OooOo0o(f, f2);
    }

    public void OooooOo(float f, float f2) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return;
        }
        this.OooO0OO.OooOO0o.OooOo(f, f2);
    }

    public final void Oooooo(int i, C2092m7 c2092m7) {
        androidx.constraintlayout.widget.OooO0o oooO0o = this.OooO0oo.get(i);
        oooO0o.OooO0OO = oooO0o.OooO0O0;
        int i2 = this.OooOO0.get(i);
        if (i2 > 0) {
            Oooooo(i2, c2092m7);
            androidx.constraintlayout.widget.OooO0o oooO0o2 = this.OooO0oo.get(i2);
            if (oooO0o2 == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("ERROR! invalid deriveConstraintsFrom: @id/");
                sb.append(C3441oO0ooO0o.OooO(this.OooO00o.getContext(), i2));
                return;
            } else {
                oooO0o.OooO0OO += "/" + oooO0o2.OooO0OO;
                oooO0o.o0000Ooo(oooO0o2);
            }
        } else {
            oooO0o.OooO0OO += "  layout";
            oooO0o.o00000o0(c2092m7);
        }
        oooO0o.OooOOo0(oooO0o);
    }

    public void Oooooo0(MotionEvent motionEvent, int i, C2092m7 c2092m7) {
        C2092m7.InterfaceC2096OooO0oo interfaceC2096OooO0oo;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.OooOOOo == null) {
            this.OooOOOo = this.OooO00o.o0000O0();
        }
        this.OooOOOo.OooO0o0(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.OooOOoo = motionEvent.getRawX();
                this.OooOo00 = motionEvent.getRawY();
                this.OooOOO0 = motionEvent;
                this.OooOOO = false;
                if (this.OooO0OO.OooOO0o != null) {
                    RectF rectFOooO0oO = this.OooO0OO.OooOO0o.OooO0oO(this.OooO00o, rectF);
                    if (rectFOooO0oO != null && !rectFOooO0oO.contains(this.OooOOO0.getX(), this.OooOOO0.getY())) {
                        this.OooOOO0 = null;
                        this.OooOOO = true;
                        return;
                    }
                    RectF rectFOooOOo = this.OooO0OO.OooOO0o.OooOOo(this.OooO00o, rectF);
                    if (rectFOooOOo == null || rectFOooOOo.contains(this.OooOOO0.getX(), this.OooOOO0.getY())) {
                        this.OooOOOO = false;
                    } else {
                        this.OooOOOO = true;
                    }
                    this.OooO0OO.OooOO0o.OooOoOO(this.OooOOoo, this.OooOo00);
                    return;
                }
                return;
            }
            if (action == 2 && !this.OooOOO) {
                float rawY = motionEvent.getRawY() - this.OooOo00;
                float rawX = motionEvent.getRawX() - this.OooOOoo;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.OooOOO0) == null) {
                    return;
                }
                OooO0O0 oooO0O0OooOO0 = OooOO0(i, rawX, rawY, motionEvent2);
                if (oooO0O0OooOO0 != null) {
                    c2092m7.setTransition(oooO0O0OooOO0);
                    RectF rectFOooOOo2 = this.OooO0OO.OooOO0o.OooOOo(this.OooO00o, rectF);
                    if (rectFOooOOo2 != null && !rectFOooOOo2.contains(this.OooOOO0.getX(), this.OooOOO0.getY())) {
                        z = true;
                    }
                    this.OooOOOO = z;
                    this.OooO0OO.OooOO0o.Oooo00O(this.OooOOoo, this.OooOo00);
                }
            }
        }
        if (this.OooOOO) {
            return;
        }
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null && oooO0O0.OooOO0o != null && !this.OooOOOO) {
            this.OooO0OO.OooOO0o.OooOo0(motionEvent, this.OooOOOo, i, this);
        }
        this.OooOOoo = motionEvent.getRawX();
        this.OooOo00 = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (interfaceC2096OooO0oo = this.OooOOOo) == null) {
            return;
        }
        interfaceC2096OooO0oo.OooO00o();
        this.OooOOOo = null;
        int i2 = c2092m7.OooooOO;
        if (i2 != -1) {
            OooO(c2092m7, i2);
        }
    }

    public void OoooooO(C2092m7 c2092m7) {
        for (int i = 0; i < this.OooO0oo.size(); i++) {
            int iKeyAt = this.OooO0oo.keyAt(i);
            if (OoooO0O(iKeyAt)) {
                return;
            }
            Oooooo(iKeyAt, c2092m7);
        }
    }

    public void Ooooooo(OooO0O0 oooO0O0) {
        int iOooOo0o = OooOo0o(oooO0O0);
        if (iOooOo0o != -1) {
            this.OooO0o0.remove(iOooOo0o);
        }
    }

    public boolean o000oOoO(int i) {
        return this.OooOOo.OooO0oo(i);
    }

    public void o00O0O(View view, int i, String str, Object obj) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null) {
            return;
        }
        Iterator it = oooO0O0.OooOO0O.iterator();
        while (it.hasNext()) {
            Iterator<AbstractC4893ooooOoo> it2 = ((C4905oooooOO) it.next()).OooO0Oo(view.getId()).iterator();
            while (it2.hasNext()) {
                if (it2.next().OooO00o == i && obj != null) {
                }
            }
        }
    }

    public void o00Oo0(boolean z) {
        this.OooOOo0 = z;
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return;
        }
        this.OooO0OO.OooOO0o.OooOooO(this.OooOOo0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    public void o00Ooo(int i, int i2) {
        int iOooO0o0;
        int iOooO0o1;
        OooO0O0 oooO0O0;
        Iterator<OooO0O0> it;
        OooO0O0 oooO0O1;
        OooO0O0 oooO0O2;
        OooO0O0 next;
        androidx.constraintlayout.widget.OooOOO oooOOO = this.OooO0O0;
        if (oooOOO != null) {
            iOooO0o0 = oooOOO.OooO0o0(i, -1, -1);
            if (iOooO0o0 == -1) {
                iOooO0o0 = i;
            }
            iOooO0o1 = this.OooO0O0.OooO0o0(i2, -1, -1);
            if (iOooO0o1 == -1) {
            }
            oooO0O0 = this.OooO0OO;
            if (oooO0O0 == null && oooO0O0.OooO0OO == i2 && this.OooO0OO.OooO0Oo == i) {
                return;
            }
            it = this.OooO0o0.iterator();
            while (true) {
                if (it.hasNext()) {
                    oooO0O1 = this.OooO0o;
                    for (OooO0O0 oooO0O3 : this.OooO0oO) {
                        if (oooO0O3.OooO0OO == i2) {
                            oooO0O1 = oooO0O3;
                        }
                    }
                    oooO0O2 = new OooO0O0(this, oooO0O1);
                    oooO0O2.OooO0Oo = iOooO0o0;
                    oooO0O2.OooO0OO = iOooO0o1;
                    if (iOooO0o0 != -1) {
                        this.OooO0o0.add(oooO0O2);
                    }
                    this.OooO0OO = oooO0O2;
                    return;
                }
                next = it.next();
                if ((next.OooO0OO != iOooO0o1 && next.OooO0Oo == iOooO0o0) || (next.OooO0OO == i2 && next.OooO0Oo == i)) {
                    break;
                }
            }
            this.OooO0OO = next;
            if (next != null || next.OooOO0o == null) {
            }
            this.OooO0OO.OooOO0o.OooOooO(this.OooOOo0);
            return;
        }
        iOooO0o0 = i;
        iOooO0o1 = i2;
        oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null) {
        }
        it = this.OooO0o0.iterator();
        while (true) {
            if (it.hasNext()) {
                oooO0O1 = this.OooO0o;
                while (r3.hasNext()) {
                    if (oooO0O3.OooO0OO == i2) {
                        oooO0O1 = oooO0O3;
                    }
                }
                oooO0O2 = new OooO0O0(this, oooO0O1);
                oooO0O2.OooO0Oo = iOooO0o0;
                oooO0O2.OooO0OO = iOooO0o1;
                if (iOooO0o0 != -1) {
                    this.OooO0o0.add(oooO0O2);
                }
                this.OooO0OO = oooO0O2;
                return;
            }
            next = it.next();
            if (next.OooO0OO != iOooO0o1) {
            }
        }
        this.OooO0OO = next;
        if (next != null) {
        }
    }

    public void o00o0O(OooO0O0 oooO0O0) {
        this.OooO0OO = oooO0O0;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return;
        }
        this.OooO0OO.OooOO0o.OooOooO(this.OooOOo0);
    }

    public boolean o00oO0O(C2092m7 c2092m7) {
        return c2092m7 == this.OooO00o && c2092m7.OoooOoO == this;
    }

    public boolean o00oO0o() {
        Iterator<OooO0O0> it = this.OooO0o0.iterator();
        while (it.hasNext()) {
            if (it.next().OooOO0o != null) {
                return true;
            }
        }
        OooO0O0 oooO0O0 = this.OooO0OO;
        return (oooO0O0 == null || oooO0O0.OooOO0o == null) ? false : true;
    }

    public void o00ooo() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 == null || oooO0O0.OooOO0o == null) {
            return;
        }
        this.OooO0OO.OooOO0o.Oooo00o();
    }

    public void o0OoOo0(int i, androidx.constraintlayout.widget.OooO0o oooO0o) {
        this.OooO0oo.put(i, oooO0o);
    }

    public void o0ooOO0(int i, View... viewArr) {
        this.OooOOo.OooOOO0(i, viewArr);
    }

    public void ooOO(int i) {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            oooO0O0.Oooo0oo(i);
        } else {
            this.OooOO0O = i;
        }
    }

    public C5002q7(C2092m7 c2092m7) {
        this.OooO00o = c2092m7;
        this.OooOOo = new C1807iH(c2092m7);
    }

    public void OoooOoO(boolean z, int i, int i2, int i3, int i4) {
    }
}
