package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class O extends AbstractC4893ooooOoo {
    public static final String OoooOo0 = "viewTransitionOnCross";
    public static final String OoooOoO = "viewTransitionOnPositiveCross";
    public static final String OoooOoo = "viewTransitionOnNegativeCross";
    public static final String Ooooo00 = "postLayout";
    public static final String Ooooo0o = "triggerSlack";
    public static final String OooooO0 = "triggerCollisionView";
    public static final String OooooOO = "triggerCollisionId";
    public static final String OooooOo = "triggerID";
    public static final String Oooooo = "negativeCross";
    public static final String Oooooo0 = "positiveCross";
    public static final String OoooooO = "triggerReceiver";
    public static final String Ooooooo = "CROSS";
    public static final String o00O0O = "KeyTrigger";
    public static final int o0OoOo0 = 5;
    public static final String ooOO = "KeyTrigger";
    public float OooOooO = 0.1f;
    public int OooOooo;
    public int Oooo;
    public RectF Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public RectF Oooo00o;
    public HashMap<String, Method> Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public String Oooo0o0;
    public String Oooo0oO;
    public String Oooo0oo;
    public boolean OoooO;
    public View OoooO0;
    public int OoooO00;
    public boolean OoooO0O;
    public boolean OoooOO0;
    public float OoooOOO;
    public boolean OoooOOo;
    public float o000oOoO;

    public static class OooO00o {
        public static final int OooO = 10;
        public static final int OooO00o = 1;
        public static final int OooO0O0 = 2;
        public static final int OooO0OO = 4;
        public static final int OooO0Oo = 5;
        public static final int OooO0o = 7;
        public static final int OooO0o0 = 6;
        public static final int OooO0oO = 8;
        public static final int OooO0oo = 9;
        public static final int OooOO0 = 11;
        public static final int OooOO0O = 12;
        public static final int OooOO0o = 13;
        public static SparseIntArray OooOOO = null;
        public static final int OooOOO0 = 14;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOOO = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOoO, 8);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOOo, 4);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOo0, 1);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOo, 2);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOO0, 7);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOo00, 6);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0ooOOoo, 5);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOOO, 9);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOOO, 10);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOo0O, 11);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOo0o, 12);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOo, 13);
            OooOOO.append(androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOoO0, 14);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x009b  */
        public static void OooO00o(O o, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (OooOOO.get(index)) {
                    case 1:
                        o.Oooo0oO = typedArray.getString(index);
                        break;
                    case 2:
                        o.Oooo0oo = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        StringBuilder sb = new StringBuilder();
                        sb.append("unused attribute 0x");
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(OooOOO.get(index));
                        break;
                    case 4:
                        o.Oooo0o0 = typedArray.getString(index);
                        break;
                    case 5:
                        o.OooOooO = typedArray.getFloat(index, o.OooOooO);
                        break;
                    case 6:
                        o.Oooo = typedArray.getResourceId(index, o.Oooo);
                        break;
                    case 7:
                        if (C2092m7.o000Oo00) {
                            int resourceId = typedArray.getResourceId(index, o.OooO0O0);
                            o.OooO0O0 = resourceId;
                            if (resourceId == -1) {
                                o.OooO0OO = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            o.OooO0OO = typedArray.getString(index);
                        } else {
                            o.OooO0O0 = typedArray.getResourceId(index, o.OooO0O0);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, o.OooO00o);
                        o.OooO00o = integer;
                        o.o000oOoO = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        o.OoooO00 = typedArray.getResourceId(index, o.OoooO00);
                        break;
                    case 10:
                        o.OoooOOo = typedArray.getBoolean(index, o.OoooOOo);
                        break;
                    case 11:
                        o.Oooo0o = typedArray.getResourceId(index, o.Oooo0o);
                        break;
                    case 12:
                        o.Oooo00O = typedArray.getResourceId(index, o.Oooo00O);
                        break;
                    case 13:
                        o.OooOooo = typedArray.getResourceId(index, o.OooOooo);
                        break;
                    case 14:
                        o.Oooo000 = typedArray.getResourceId(index, o.Oooo000);
                        break;
                }
            }
        }
    }

    public O() {
        int i = AbstractC4893ooooOoo.OooO0o;
        this.OooOooo = i;
        this.Oooo000 = i;
        this.Oooo00O = i;
        this.Oooo00o = new RectF();
        this.Oooo0 = new RectF();
        this.Oooo0O0 = new HashMap<>();
        this.Oooo0OO = -1;
        this.Oooo0o0 = null;
        int i2 = AbstractC4893ooooOoo.OooO0o;
        this.Oooo0o = i2;
        this.Oooo0oO = null;
        this.Oooo0oo = null;
        this.Oooo = i2;
        this.OoooO00 = i2;
        this.OoooO0 = null;
        this.OoooO0O = true;
        this.OoooO = true;
        this.OoooOO0 = true;
        this.o000oOoO = Float.NaN;
        this.OoooOOo = false;
        this.OooO0Oo = 5;
        this.OooO0o0 = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    /* JADX INFO: renamed from: OooO0O0 */
    public AbstractC4893ooooOoo clone() {
        return new O().OooO0OO(this);
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public AbstractC4893ooooOoo OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        super.OooO0OO(abstractC4893ooooOoo);
        O o = (O) abstractC4893ooooOoo;
        this.Oooo0OO = o.Oooo0OO;
        this.Oooo0o0 = o.Oooo0o0;
        this.Oooo0o = o.Oooo0o;
        this.Oooo0oO = o.Oooo0oO;
        this.Oooo0oo = o.Oooo0oo;
        this.Oooo = o.Oooo;
        this.OoooO00 = o.OoooO00;
        this.OoooO0 = o.OoooO0;
        this.OooOooO = o.OooOooO;
        this.OoooO0O = o.OoooO0O;
        this.OoooO = o.OoooO;
        this.OoooOO0 = o.OoooOO0;
        this.o000oOoO = o.o000oOoO;
        this.OoooOOO = o.OoooOOO;
        this.OoooOOo = o.OoooOOo;
        this.Oooo00o = o.Oooo00o;
        this.Oooo0 = o.Oooo0;
        this.Oooo0O0 = o.Oooo0O0;
        return this;
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0o(Context context, AttributeSet attributeSet) {
        OooO00o.OooO00o(this, context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.OooOO0O.OooO0OO.o0OoOO), context);
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooOO0(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "positiveCross":
                this.Oooo0oo = obj.toString();
                break;
            case "viewTransitionOnPositiveCross":
                this.Oooo000 = OooOOO(obj);
                break;
            case "triggerCollisionId":
                this.OoooO00 = OooOOO(obj);
                break;
            case "triggerID":
                this.Oooo = OooOOO(obj);
                break;
            case "negativeCross":
                this.Oooo0oO = obj.toString();
                break;
            case "triggerCollisionView":
                this.OoooO0 = (View) obj;
                break;
            case "viewTransitionOnNegativeCross":
                this.OooOooo = OooOOO(obj);
                break;
            case "CROSS":
                this.Oooo0o0 = obj.toString();
                break;
            case "triggerSlack":
                this.OooOooO = OooOOO0(obj);
                break;
            case "viewTransitionOnCross":
                this.Oooo00O = OooOOO(obj);
                break;
            case "postLayout":
                this.OoooOOo = OooOO0o(obj);
                break;
            case "triggerReceiver":
                this.Oooo0o = OooOOO(obj);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    public void OooOoOO(float f, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        boolean z4;
        boolean z5;
        float f4;
        float f5;
        boolean z6;
        if (this.OoooO00 != AbstractC4893ooooOoo.OooO0o) {
            if (this.OoooO0 == null) {
                this.OoooO0 = ((ViewGroup) view.getParent()).findViewById(this.OoooO00);
            }
            OooOooo(this.Oooo00o, this.OoooO0, this.OoooOOo);
            OooOooo(this.Oooo0, view, this.OoooOOo);
            if (this.Oooo00o.intersect(this.Oooo0)) {
                if (this.OoooO0O) {
                    this.OoooO0O = false;
                    z = true;
                } else {
                    z = false;
                }
                if (this.OoooOO0) {
                    this.OoooOO0 = false;
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.OoooO = true;
                z5 = z6;
                z3 = false;
            } else {
                if (this.OoooO0O) {
                    z = false;
                } else {
                    this.OoooO0O = true;
                    z = true;
                }
                if (this.OoooO) {
                    this.OoooO = false;
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.OoooOO0 = true;
                z5 = false;
            }
        } else {
            if (this.OoooO0O) {
                float f6 = this.o000oOoO;
                if ((f - f6) * (this.OoooOOO - f6) < 0.0f) {
                    this.OoooO0O = false;
                    z = true;
                }
                if (this.OoooO) {
                    f4 = this.o000oOoO;
                    f5 = f - f4;
                    if ((this.OoooOOO - f4) * f5 >= 0.0f && f5 < 0.0f) {
                        this.OoooO = false;
                        z2 = true;
                    }
                    if (this.OoooOO0) {
                        f2 = this.o000oOoO;
                        f3 = f - f2;
                        if ((this.OoooOOO - f2) * f3 < 0.0f || f3 <= 0.0f) {
                            z4 = false;
                        } else {
                            this.OoooOO0 = false;
                            z4 = true;
                        }
                        boolean z7 = z2;
                        z5 = z4;
                        z3 = z7;
                    } else {
                        if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                            this.OoooOO0 = true;
                        }
                        z3 = z2;
                        z5 = false;
                    }
                } else if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                    this.OoooO = true;
                }
                z2 = false;
                if (this.OoooOO0) {
                    f2 = this.o000oOoO;
                    f3 = f - f2;
                    if ((this.OoooOOO - f2) * f3 < 0.0f) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    boolean z8 = z2;
                    z5 = z4;
                    z3 = z8;
                } else {
                    if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                        this.OoooOO0 = true;
                    }
                    z3 = z2;
                    z5 = false;
                }
            } else if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                this.OoooO0O = true;
            }
            z = false;
            if (this.OoooO) {
                f4 = this.o000oOoO;
                f5 = f - f4;
                if ((this.OoooOOO - f4) * f5 >= 0.0f) {
                }
                if (this.OoooOO0) {
                    f2 = this.o000oOoO;
                    f3 = f - f2;
                    if ((this.OoooOOO - f2) * f3 < 0.0f) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    boolean z9 = z2;
                    z5 = z4;
                    z3 = z9;
                } else {
                    if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                        this.OoooOO0 = true;
                    }
                    z3 = z2;
                    z5 = false;
                }
            } else if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                this.OoooO = true;
            }
            z2 = false;
            if (this.OoooOO0) {
                f2 = this.o000oOoO;
                f3 = f - f2;
                if ((this.OoooOOO - f2) * f3 < 0.0f) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                boolean z10 = z2;
                z5 = z4;
                z3 = z10;
            } else {
                if (Math.abs(f - this.o000oOoO) > this.OooOooO) {
                    this.OoooOO0 = true;
                }
                z3 = z2;
                z5 = false;
            }
        }
        this.OoooOOO = f;
        if (z3 || z || z5) {
            ((C2092m7) view.getParent()).o000000(this.Oooo, z5, f);
        }
        View viewFindViewById = this.Oooo0o == AbstractC4893ooooOoo.OooO0o ? view : ((C2092m7) view.getParent()).findViewById(this.Oooo0o);
        if (z3) {
            String str = this.Oooo0oO;
            if (str != null) {
                OooOoo0(str, viewFindViewById);
            }
            if (this.OooOooo != AbstractC4893ooooOoo.OooO0o) {
                ((C2092m7) view.getParent()).o000O0O(this.OooOooo, viewFindViewById);
            }
        }
        if (z5) {
            String str2 = this.Oooo0oo;
            if (str2 != null) {
                OooOoo0(str2, viewFindViewById);
            }
            if (this.Oooo000 != AbstractC4893ooooOoo.OooO0o) {
                ((C2092m7) view.getParent()).o000O0O(this.Oooo000, viewFindViewById);
            }
        }
        if (z) {
            String str3 = this.Oooo0o0;
            if (str3 != null) {
                OooOoo0(str3, viewFindViewById);
            }
            if (this.Oooo00O != AbstractC4893ooooOoo.OooO0o) {
                ((C2092m7) view.getParent()).o000O0O(this.Oooo00O, viewFindViewById);
            }
        }
    }

    public final void OooOoo(String str, View view) {
        boolean z = str.length() == 1;
        if (!z) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.OooO0o0.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooO0o0.get(str2);
                if (oooO0O0 != null) {
                    oooO0O0.OooO00o(view);
                }
            }
        }
    }

    public final void OooOoo0(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            OooOoo(str, view);
            return;
        }
        if (this.Oooo0O0.containsKey(str)) {
            method = this.Oooo0O0.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.Oooo0O0.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.Oooo0O0.put(str, null);
                StringBuilder sb = new StringBuilder();
                sb.append("Could not find method \"");
                sb.append(str);
                sb.append("\"on class ");
                sb.append(view.getClass().getSimpleName());
                sb.append(" ");
                sb.append(C3441oO0ooO0o.OooOO0O(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Exception in call \"");
            sb2.append(this.Oooo0o0);
            sb2.append("\"on class ");
            sb2.append(view.getClass().getSimpleName());
            sb2.append(" ");
            sb2.append(C3441oO0ooO0o.OooOO0O(view));
        }
    }

    public int OooOooO() {
        return this.Oooo0OO;
    }

    public final void OooOooo(RectF rectF, View view, boolean z) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO00o(HashMap<String, YG> map) {
    }

    @Override // com.ninja.engine.AbstractC4893ooooOoo
    public void OooO0Oo(HashSet<String> hashSet) {
    }
}
