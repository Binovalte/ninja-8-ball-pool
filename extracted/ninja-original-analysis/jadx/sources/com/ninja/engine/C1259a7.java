package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1259a7 extends C1384c7 {
    public static final int Oooo = -1;
    public static final String Oooo0oo = "FadeMove";
    public static final int OoooO = 3;
    public static final int OoooO0 = 1;
    public static final int OoooO00 = 0;
    public static final int OoooO0O = 2;
    public static final int OoooOO0 = -1;
    public int Oooo0;
    public float Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public boolean Oooo0o0;
    public int Oooo0oO;

    public C1259a7(Context context) {
        super(context);
        this.Oooo00O = 0.1f;
        this.Oooo00o = 49;
        this.Oooo0 = 50;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = true;
        this.Oooo0o = -1;
        this.Oooo0oO = -1;
    }

    private void Oooo0o(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0Oo0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0OoOO) {
                    int i2 = typedArrayObtainStyledAttributes.getInt(index, this.Oooo00o);
                    this.Oooo00o = i2;
                    this.Oooo00o = Math.max(Math.min(i2, 99), 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0Oo0o) {
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, this.Oooo0);
                    this.Oooo0 = i3;
                    this.Oooo0 = Math.max(Math.min(i3, 99), 0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0Ooo0) {
                    this.Oooo0O0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Oooo0O0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOOoOO) {
                    this.Oooo0OO = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Oooo0OO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0Oo0O) {
                    this.Oooo00O = typedArrayObtainStyledAttributes.getFloat(index, this.Oooo00O);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0OoO) {
                    this.Oooo0oO = typedArrayObtainStyledAttributes.getInt(index, this.Oooo0oO);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0o0OoOo) {
                    this.Oooo0o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.Oooo0o0);
                } else if (index == androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0oOooOO) {
                    this.Oooo0o = typedArrayObtainStyledAttributes.getResourceId(index, this.Oooo0o);
                }
            }
            int i4 = this.Oooo00o;
            int i5 = this.Oooo0;
            if (i4 == i5) {
                if (i4 > 0) {
                    this.Oooo00o = i4 - 1;
                } else {
                    this.Oooo0 = i5 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.ninja.engine.C1384c7, com.ninja.engine.InterfaceC1457d7
    public boolean OooO() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01dc  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017d, code lost:
    
        if (r14 == 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0191, code lost:
    
        if (r14 == 0.0f) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a1, code lost:
    
        if (r15 == 0.0f) goto L57;
     */
    @Override // com.ninja.engine.C1384c7, com.ninja.engine.InterfaceC1457d7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void OooO00o(C2092m7 c2092m7, HashMap<View, Z6> map) {
        AbstractC4893ooooOoo c4899ooooo000;
        AbstractC4893ooooOoo c4899ooooo001;
        AbstractC4893ooooOoo c4899ooooo002;
        int i;
        HashMap<View, Z6> map2 = map;
        View[] viewArrOooOo = OooOo((ConstraintLayout) getParent());
        if (viewArrOooOo == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(C3441oO0ooO0o.OooO0o());
            sb.append(" views = null");
            return;
        }
        AbstractC4893ooooOoo c4899ooooo003 = new C4899ooooo000();
        AbstractC4893ooooOoo c4899ooooo004 = new C4899ooooo000();
        c4899ooooo003.OooOO0("alpha", Float.valueOf(this.Oooo00O));
        c4899ooooo004.OooOO0("alpha", Float.valueOf(this.Oooo00O));
        c4899ooooo003.OooO0oo(this.Oooo00o);
        c4899ooooo004.OooO0oo(this.Oooo0);
        C4919ooooooOO c4919ooooooOO = new C4919ooooooOO();
        c4919ooooooOO.OooO0oo(this.Oooo00o);
        c4919ooooooOO.OooOoOO(0);
        c4919ooooooOO.OooOO0("percentX", 0);
        c4919ooooooOO.OooOO0("percentY", 0);
        C4919ooooooOO c4919ooooooOO2 = new C4919ooooooOO();
        c4919ooooooOO2.OooO0oo(this.Oooo0);
        c4919ooooooOO2.OooOoOO(0);
        int i2 = 1;
        c4919ooooooOO2.OooOO0("percentX", 1);
        c4919ooooooOO2.OooOO0("percentY", 1);
        AbstractC4893ooooOoo c4899ooooo005 = null;
        if (this.Oooo0O0 > 0) {
            c4899ooooo000 = new C4899ooooo000();
            c4899ooooo001 = new C4899ooooo000();
            c4899ooooo000.OooOO0("translationX", Integer.valueOf(this.Oooo0O0));
            c4899ooooo000.OooO0oo(this.Oooo0);
            c4899ooooo001.OooOO0("translationX", 0);
            c4899ooooo001.OooO0oo(this.Oooo0 - 1);
        } else {
            c4899ooooo000 = null;
            c4899ooooo001 = null;
        }
        if (this.Oooo0OO > 0) {
            c4899ooooo005 = new C4899ooooo000();
            c4899ooooo002 = new C4899ooooo000();
            c4899ooooo005.OooOO0("translationY", Integer.valueOf(this.Oooo0OO));
            c4899ooooo005.OooO0oo(this.Oooo0);
            c4899ooooo002.OooOO0("translationY", 0);
            c4899ooooo002.OooO0oo(this.Oooo0 - 1);
        } else {
            c4899ooooo002 = null;
        }
        int i3 = this.Oooo0oO;
        if (i3 == -1) {
            int[] iArr = new int[4];
            for (View view : viewArrOooOo) {
                Z6 z6 = map2.get(view);
                if (z6 != null) {
                    float fOooOo00 = z6.OooOo00() - z6.Oooo00O();
                    float fOooOo0 = z6.OooOo0() - z6.Oooo00o();
                    if (fOooOo0 < 0.0f) {
                        iArr[1] = iArr[1] + 1;
                    }
                    if (fOooOo0 > 0.0f) {
                        iArr[0] = iArr[0] + 1;
                    }
                    if (fOooOo00 > 0.0f) {
                        iArr[3] = iArr[3] + 1;
                    }
                    if (fOooOo00 < 0.0f) {
                        iArr[2] = iArr[2] + 1;
                    }
                }
            }
            int i4 = iArr[0];
            i3 = 0;
            for (int i5 = 4; i2 < i5; i5 = 4) {
                int i6 = iArr[i2];
                if (i4 < i6) {
                    i4 = i6;
                    i3 = i2;
                }
                i2++;
            }
        }
        int i7 = 0;
        while (i7 < viewArrOooOo.length) {
            Z6 z7 = map2.get(viewArrOooOo[i7]);
            if (z7 != null) {
                float fOooOo01 = z7.OooOo00() - z7.Oooo00O();
                float fOooOo1 = z7.OooOo0() - z7.Oooo00o();
                if (i3 == 0) {
                    if (fOooOo1 > 0.0f) {
                        if (this.Oooo0o0) {
                        }
                    }
                    i = this.Oooo0o;
                    if (i == -1) {
                        z7.OooO00o(c4899ooooo003);
                        z7.OooO00o(c4899ooooo004);
                        z7.OooO00o(c4919ooooooOO);
                        z7.OooO00o(c4919ooooooOO2);
                        if (this.Oooo0O0 > 0) {
                            z7.OooO00o(c4899ooooo000);
                            z7.OooO00o(c4899ooooo001);
                        }
                        if (this.Oooo0OO > 0) {
                            z7.OooO00o(c4899ooooo005);
                            z7.OooO00o(c4899ooooo002);
                        }
                    } else {
                        c2092m7.o00O0O(i, z7);
                    }
                } else if (i3 == 1) {
                    if (fOooOo1 < 0.0f) {
                        if (this.Oooo0o0) {
                        }
                    }
                    i = this.Oooo0o;
                    if (i == -1) {
                        z7.OooO00o(c4899ooooo003);
                        z7.OooO00o(c4899ooooo004);
                        z7.OooO00o(c4919ooooooOO);
                        z7.OooO00o(c4919ooooooOO2);
                        if (this.Oooo0O0 > 0) {
                            z7.OooO00o(c4899ooooo000);
                            z7.OooO00o(c4899ooooo001);
                        }
                        if (this.Oooo0OO > 0) {
                            z7.OooO00o(c4899ooooo005);
                            z7.OooO00o(c4899ooooo002);
                        }
                    } else {
                        c2092m7.o00O0O(i, z7);
                    }
                } else if (i3 == 2) {
                    if (fOooOo01 < 0.0f) {
                        if (this.Oooo0o0) {
                        }
                    }
                    i = this.Oooo0o;
                    if (i == -1) {
                        z7.OooO00o(c4899ooooo003);
                        z7.OooO00o(c4899ooooo004);
                        z7.OooO00o(c4919ooooooOO);
                        z7.OooO00o(c4919ooooooOO2);
                        if (this.Oooo0O0 > 0) {
                            z7.OooO00o(c4899ooooo000);
                            z7.OooO00o(c4899ooooo001);
                        }
                        if (this.Oooo0OO > 0) {
                            z7.OooO00o(c4899ooooo005);
                            z7.OooO00o(c4899ooooo002);
                        }
                    } else {
                        c2092m7.o00O0O(i, z7);
                    }
                } else if (i3 != 3 || fOooOo01 <= 0.0f || (this.Oooo0o0 && fOooOo1 != 0.0f)) {
                    i = this.Oooo0o;
                    if (i == -1) {
                        z7.OooO00o(c4899ooooo003);
                        z7.OooO00o(c4899ooooo004);
                        z7.OooO00o(c4919ooooooOO);
                        z7.OooO00o(c4919ooooooOO2);
                        if (this.Oooo0O0 > 0) {
                            z7.OooO00o(c4899ooooo000);
                            z7.OooO00o(c4899ooooo001);
                        }
                        if (this.Oooo0OO > 0) {
                            z7.OooO00o(c4899ooooo005);
                            z7.OooO00o(c4899ooooo002);
                        }
                    } else {
                        c2092m7.o00O0O(i, z7);
                    }
                }
            }
            i7++;
            map2 = map;
        }
    }

    public C1259a7(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Oooo00O = 0.1f;
        this.Oooo00o = 49;
        this.Oooo0 = 50;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = true;
        this.Oooo0o = -1;
        this.Oooo0oO = -1;
        Oooo0o(context, attributeSet);
    }

    public C1259a7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Oooo00O = 0.1f;
        this.Oooo00o = 49;
        this.Oooo0 = 50;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = true;
        this.Oooo0o = -1;
        this.Oooo0oO = -1;
        Oooo0o(context, attributeSet);
    }
}
