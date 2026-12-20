package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0o0Oo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2939o0o0Oo00 extends C1384c7 {
    public static final boolean OoooOoo = false;
    public static final String Ooooo00 = "Carousel";
    public static final int Ooooo0o = 1;
    public static final int OooooO0 = 2;
    public int Oooo;
    public int Oooo0;
    public OooO0O0 Oooo00O;
    public final ArrayList<View> Oooo00o;
    public int Oooo0O0;
    public C2092m7 Oooo0OO;
    public boolean Oooo0o;
    public int Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public int OoooO;
    public float OoooO0;
    public int OoooO00;
    public int OoooO0O;
    public int OoooOO0;
    public int OoooOOO;
    public int OoooOOo;
    public int OoooOo0;
    public Runnable OoooOoO;
    public float o000oOoO;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo00$OooO00o */
    public class OooO00o implements Runnable {

        /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo00$OooO00o$OooO00o, reason: collision with other inner class name */
        public class RunnableC0090OooO00o implements Runnable {
            public final /* synthetic */ float OooOOoo;

            public RunnableC0090OooO00o(float f) {
                this.OooOOoo = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                C2939o0o0Oo00.this.Oooo0OO.o0000o0O(5, 1.0f, this.OooOOoo);
            }
        }

        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2939o0o0Oo00.this.Oooo0OO.setProgress(0.0f);
            C2939o0o0Oo00.this.OooooO0();
            C2939o0o0Oo00.this.Oooo00O.OooO00o(C2939o0o0Oo00.this.Oooo0O0);
            float velocity = C2939o0o0Oo00.this.Oooo0OO.getVelocity();
            if (C2939o0o0Oo00.this.OoooOO0 != 2 || velocity <= C2939o0o0Oo00.this.o000oOoO || C2939o0o0Oo00.this.Oooo0O0 >= C2939o0o0Oo00.this.Oooo00O.count() - 1) {
                return;
            }
            float f = velocity * C2939o0o0Oo00.this.OoooO0;
            if (C2939o0o0Oo00.this.Oooo0O0 != 0 || C2939o0o0Oo00.this.Oooo0 <= C2939o0o0Oo00.this.Oooo0O0) {
                if (C2939o0o0Oo00.this.Oooo0O0 != C2939o0o0Oo00.this.Oooo00O.count() - 1 || C2939o0o0Oo00.this.Oooo0 >= C2939o0o0Oo00.this.Oooo0O0) {
                    C2939o0o0Oo00.this.Oooo0OO.post(new RunnableC0090OooO00o(f));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo00$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(int i);

        void OooO0O0(View view, int i);

        int count();
    }

    public C2939o0o0Oo00(Context context) {
        super(context);
        this.Oooo00O = null;
        this.Oooo00o = new ArrayList<>();
        this.Oooo0 = 0;
        this.Oooo0O0 = 0;
        this.Oooo0o0 = -1;
        this.Oooo0o = false;
        this.Oooo0oO = -1;
        this.Oooo0oo = -1;
        this.Oooo = -1;
        this.OoooO00 = -1;
        this.OoooO0 = 0.9f;
        this.OoooO0O = 0;
        this.OoooO = 4;
        this.OoooOO0 = 1;
        this.o000oOoO = 2.0f;
        this.OoooOOO = -1;
        this.OoooOOo = 200;
        this.OoooOo0 = -1;
        this.OoooOoO = new OooO00o();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // com.ninja.engine.C1384c7, com.ninja.engine.C2092m7.OooOO0O
    public void OooO0Oo(C2092m7 c2092m7, int i) {
        int i2;
        int i3 = this.Oooo0O0;
        this.Oooo0 = i3;
        if (i != this.OoooO00) {
            if (i == this.Oooo) {
                i2 = i3 - 1;
            }
            if (this.Oooo0o) {
                if (this.Oooo0O0 >= this.Oooo00O.count()) {
                    this.Oooo0O0 = 0;
                }
                if (this.Oooo0O0 < 0) {
                    this.Oooo0O0 = this.Oooo00O.count() - 1;
                }
            } else {
                if (this.Oooo0O0 >= this.Oooo00O.count()) {
                    this.Oooo0O0 = this.Oooo00O.count() - 1;
                }
                if (this.Oooo0O0 < 0) {
                    this.Oooo0O0 = 0;
                }
            }
            if (this.Oooo0 != this.Oooo0O0) {
                this.Oooo0OO.post(this.OoooOoO);
            }
        }
        i2 = i3 + 1;
        this.Oooo0O0 = i2;
        if (this.Oooo0o) {
            if (this.Oooo0O0 >= this.Oooo00O.count()) {
                this.Oooo0O0 = 0;
            }
            if (this.Oooo0O0 < 0) {
                this.Oooo0O0 = this.Oooo00O.count() - 1;
            }
        } else {
            if (this.Oooo0O0 >= this.Oooo00O.count()) {
                this.Oooo0O0 = this.Oooo00O.count() - 1;
            }
            if (this.Oooo0O0 < 0) {
                this.Oooo0O0 = 0;
            }
        }
        if (this.Oooo0 != this.Oooo0O0) {
            this.Oooo0OO.post(this.OoooOoO);
        }
    }

    @Override // com.ninja.engine.C1384c7, com.ninja.engine.C2092m7.OooOO0O
    public void OooOO0O(C2092m7 c2092m7, int i, int i2, float f) {
        this.OoooOo0 = i;
    }

    public final boolean OoooOOO(int i, boolean z) {
        C2092m7 c2092m7;
        C5002q7.OooO0O0 oooO0O0O00000OO;
        if (i == -1 || (c2092m7 = this.Oooo0OO) == null || (oooO0O0O00000OO = c2092m7.o00000OO(i)) == null || z == oooO0O0O00000OO.Oooo0OO()) {
            return false;
        }
        oooO0O0O00000OO.Oooo(z);
        return true;
    }

    public final void OoooOOo(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO00o);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO0o0) {
                    this.Oooo0o0 = typedArrayObtainStyledAttributes.getResourceId(index, this.Oooo0o0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO0OO) {
                    this.Oooo0oO = typedArrayObtainStyledAttributes.getResourceId(index, this.Oooo0oO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO0o) {
                    this.Oooo0oo = typedArrayObtainStyledAttributes.getResourceId(index, this.Oooo0oo);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO0Oo) {
                    this.OoooO = typedArrayObtainStyledAttributes.getInt(index, this.OoooO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO) {
                    this.Oooo = typedArrayObtainStyledAttributes.getResourceId(index, this.Oooo);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO0oo) {
                    this.OoooO00 = typedArrayObtainStyledAttributes.getResourceId(index, this.OoooO00);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooOO0O) {
                    this.OoooO0 = typedArrayObtainStyledAttributes.getFloat(index, this.OoooO0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooOO0) {
                    this.OoooOO0 = typedArrayObtainStyledAttributes.getInt(index, this.OoooOO0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooOO0o) {
                    this.o000oOoO = typedArrayObtainStyledAttributes.getFloat(index, this.o000oOoO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.OooO0oO) {
                    this.Oooo0o = typedArrayObtainStyledAttributes.getBoolean(index, this.Oooo0o);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public boolean OoooOo0() {
        return this.Oooo0o;
    }

    public void OoooOoO(int i) {
        this.Oooo0O0 = Math.max(0, Math.min(getCount() - 1, i));
        Ooooo00();
    }

    public final /* synthetic */ void OoooOoo() {
        C2092m7 c2092m7;
        int i;
        this.Oooo0OO.setTransitionDuration(this.OoooOOo);
        if (this.OoooOOO < this.Oooo0O0) {
            c2092m7 = this.Oooo0OO;
            i = this.Oooo;
        } else {
            c2092m7 = this.Oooo0OO;
            i = this.OoooO00;
        }
        c2092m7.o0000ooO(i, this.OoooOOo);
    }

    public void Ooooo00() {
        int size = this.Oooo00o.size();
        for (int i = 0; i < size; i++) {
            View view = this.Oooo00o.get(i);
            if (this.Oooo00O.count() == 0) {
                OooooOo(view, this.OoooO);
            } else {
                OooooOo(view, 0);
            }
        }
        this.Oooo0OO.o0000OO0();
        OooooO0();
    }

    public void Ooooo0o(int i, int i2) {
        C2092m7 c2092m7;
        int i3;
        this.OoooOOO = Math.max(0, Math.min(getCount() - 1, i));
        int iMax = Math.max(0, i2);
        this.OoooOOo = iMax;
        this.Oooo0OO.setTransitionDuration(iMax);
        if (i < this.Oooo0O0) {
            c2092m7 = this.Oooo0OO;
            i3 = this.Oooo;
        } else {
            c2092m7 = this.Oooo0OO;
            i3 = this.OoooO00;
        }
        c2092m7.o0000ooO(i3, this.OoooOOo);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008b A[PHI: r4
      0x008b: PHI (r4v5 int) = (r4v3 int), (r4v3 int), (r4v8 int) binds: [B:41:0x009d, B:26:0x0063, B:34:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    public final void OooooO0() {
        OooO0O0 oooO0O0 = this.Oooo00O;
        if (oooO0O0 == null || this.Oooo0OO == null || oooO0O0.count() == 0) {
            return;
        }
        int size = this.Oooo00o.size();
        for (int i = 0; i < size; i++) {
            View view = this.Oooo00o.get(i);
            int iCount = (this.Oooo0O0 + i) - this.OoooO0O;
            if (this.Oooo0o) {
                if (iCount < 0) {
                    int i2 = this.OoooO;
                    if (i2 != 4) {
                        OooooOo(view, i2);
                    } else {
                        OooooOo(view, 0);
                    }
                    if (iCount % this.Oooo00O.count() == 0) {
                        this.Oooo00O.OooO0O0(view, 0);
                    } else {
                        OooO0O0 oooO0O1 = this.Oooo00O;
                        oooO0O1.OooO0O0(view, oooO0O1.count() + (iCount % this.Oooo00O.count()));
                    }
                } else {
                    if (iCount < this.Oooo00O.count()) {
                        OooooOo(view, 0);
                    } else {
                        if (iCount == this.Oooo00O.count()) {
                            iCount = 0;
                        } else if (iCount > this.Oooo00O.count()) {
                            iCount %= this.Oooo00O.count();
                        }
                        int i3 = this.OoooO;
                        if (i3 != 4) {
                            OooooOo(view, i3);
                        } else {
                            OooooOo(view, 0);
                        }
                    }
                    this.Oooo00O.OooO0O0(view, iCount);
                }
            } else if (iCount >= 0 && iCount < this.Oooo00O.count()) {
                OooooOo(view, 0);
                this.Oooo00O.OooO0O0(view, iCount);
            } else {
                OooooOo(view, this.OoooO);
            }
        }
        int i4 = this.OoooOOO;
        if (i4 != -1 && i4 != this.Oooo0O0) {
            this.Oooo0OO.post(new Runnable() { // from class: com.ninja.engine.o0o0O0O
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OoooOoo();
                }
            });
        } else if (i4 == this.Oooo0O0) {
            this.OoooOOO = -1;
        }
        if (this.Oooo0oO == -1 || this.Oooo0oo == -1 || this.Oooo0o) {
            return;
        }
        int iCount2 = this.Oooo00O.count();
        if (this.Oooo0O0 == 0) {
            OoooOOO(this.Oooo0oO, false);
        } else {
            OoooOOO(this.Oooo0oO, true);
            this.Oooo0OO.setTransition(this.Oooo0oO);
        }
        if (this.Oooo0O0 == iCount2 - 1) {
            OoooOOO(this.Oooo0oo, false);
        } else {
            OoooOOO(this.Oooo0oo, true);
            this.Oooo0OO.setTransition(this.Oooo0oo);
        }
    }

    public final boolean OooooOO(int i, View view, int i2) {
        androidx.constraintlayout.widget.OooO0o.OooO00o oooO00oO0OoOo0;
        androidx.constraintlayout.widget.OooO0o oooO0oO000000o = this.Oooo0OO.o000000o(i);
        if (oooO0oO000000o == null || (oooO00oO0OoOo0 = oooO0oO000000o.o0OoOo0(view.getId())) == null) {
            return false;
        }
        oooO00oO0OoOo0.OooO0OO.OooO0OO = 1;
        view.setVisibility(i2);
        return true;
    }

    public final boolean OooooOo(View view, int i) {
        C2092m7 c2092m7 = this.Oooo0OO;
        if (c2092m7 == null) {
            return false;
        }
        boolean zOooooOO = false;
        for (int i2 : c2092m7.getConstraintSetIds()) {
            zOooooOO |= OooooOO(i2, view, i);
        }
        return zOooooOO;
    }

    public int getCount() {
        OooO0O0 oooO0O0 = this.Oooo00O;
        if (oooO0O0 != null) {
            return oooO0O0.count();
        }
        return 0;
    }

    public int getCurrentIndex() {
        return this.Oooo0O0;
    }

    public final void o000oOoO(boolean z) {
        Iterator<C5002q7.OooO0O0> it = this.Oooo0OO.getDefinedTransitions().iterator();
        while (it.hasNext()) {
            it.next().Oooo(z);
        }
    }

    @Override // androidx.constraintlayout.widget.OooO0OO, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof C2092m7) {
            C2092m7 c2092m7 = (C2092m7) getParent();
            this.Oooo00o.clear();
            for (int i = 0; i < this.OooOo00; i++) {
                int i2 = this.OooOOoo[i];
                View viewOooOo0o = c2092m7.OooOo0o(i2);
                if (this.Oooo0o0 == i2) {
                    this.OoooO0O = i;
                }
                this.Oooo00o.add(viewOooOo0o);
            }
            this.Oooo0OO = c2092m7;
            if (this.OoooOO0 == 2) {
                C5002q7.OooO0O0 oooO0O0O00000OO = c2092m7.o00000OO(this.Oooo0oo);
                if (oooO0O0O00000OO != null) {
                    oooO0O0O00000OO.OoooO(5);
                }
                C5002q7.OooO0O0 oooO0O0O00000OO2 = this.Oooo0OO.o00000OO(this.Oooo0oO);
                if (oooO0O0O00000OO2 != null) {
                    oooO0O0O00000OO2.OoooO(5);
                }
            }
            OooooO0();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Oooo00o.clear();
    }

    public void setAdapter(OooO0O0 oooO0O0) {
        this.Oooo00O = oooO0O0;
    }

    public void setInfinite(boolean z) {
        this.Oooo0o = z;
    }

    public C2939o0o0Oo00(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Oooo00O = null;
        this.Oooo00o = new ArrayList<>();
        this.Oooo0 = 0;
        this.Oooo0O0 = 0;
        this.Oooo0o0 = -1;
        this.Oooo0o = false;
        this.Oooo0oO = -1;
        this.Oooo0oo = -1;
        this.Oooo = -1;
        this.OoooO00 = -1;
        this.OoooO0 = 0.9f;
        this.OoooO0O = 0;
        this.OoooO = 4;
        this.OoooOO0 = 1;
        this.o000oOoO = 2.0f;
        this.OoooOOO = -1;
        this.OoooOOo = 200;
        this.OoooOo0 = -1;
        this.OoooOoO = new OooO00o();
        OoooOOo(context, attributeSet);
    }

    public C2939o0o0Oo00(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Oooo00O = null;
        this.Oooo00o = new ArrayList<>();
        this.Oooo0 = 0;
        this.Oooo0O0 = 0;
        this.Oooo0o0 = -1;
        this.Oooo0o = false;
        this.Oooo0oO = -1;
        this.Oooo0oo = -1;
        this.Oooo = -1;
        this.OoooO00 = -1;
        this.OoooO0 = 0.9f;
        this.OoooO0O = 0;
        this.OoooO = 4;
        this.OoooOO0 = 1;
        this.o000oOoO = 2.0f;
        this.OoooOOO = -1;
        this.OoooOOo = 200;
        this.OoooOo0 = -1;
        this.OoooOoO = new OooO00o();
        OoooOOo(context, attributeSet);
    }
}
