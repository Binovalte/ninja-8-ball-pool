package com.ninja.engine;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.gB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1665gB implements InterfaceC1967kC {
    public static final boolean OooOoO = false;
    public static final int OooOoOO = 0;
    public static final int OooOoo = 2;
    public static final int OooOoo0 = 1;
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final int Oooo0 = 5;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 3;
    public static final int Oooo00o = 4;
    public static final int Oooo0O0 = 6;
    public static final int Oooo0OO = -1;
    public static final int Oooo0o0 = -2;
    public final InterfaceC3330oO0Oo0o0 OooOOo;
    public int OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public boolean OooOoO0;
    public HashMap<Integer, HashMap<String, OooO00o>> OooO0oo = new HashMap<>();
    public HashMap<String, OooO0OO> OooO = new HashMap<>();
    public C1734hC OooOO0 = new C1734hC();
    public int OooOO0O = 0;
    public String OooOO0o = null;
    public C3699oOOoO OooOOO0 = null;
    public int OooOOO = 0;
    public int OooOOOO = 400;
    public float OooOOOo = 0.0f;
    public OooO0O0 OooOOo0 = null;

    /* JADX INFO: renamed from: com.ninja.engine.gB$OooO00o */
    public static class OooO00o {
        public int OooO00o;
        public String OooO0O0;
        public int OooO0OO;
        public float OooO0Oo;
        public float OooO0o0;

        public OooO00o(String str, int i, int i2, float f, float f2) {
            this.OooO0O0 = str;
            this.OooO00o = i;
            this.OooO0OO = i2;
            this.OooO0Oo = f;
            this.OooO0o0 = f2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.gB$OooO0O0 */
    public static class OooO0O0 {
        public static final int OooOo = 3;
        public static final int OooOo0 = 0;
        public static final int OooOo0O = 1;
        public static final int OooOo0o = 2;
        public static final int OooOoO = 5;
        public static final int OooOoO0 = 4;
        public static final int OooOoOO = 6;
        public static final int OooOooO = 0;
        public static final int OooOooo = 1;
        public static final int Oooo = 0;
        public static final int Oooo0 = 5;
        public static final int Oooo000 = 2;
        public static final int Oooo00O = 3;
        public static final int Oooo00o = 4;
        public static final int Oooo0O0 = 6;
        public static final int Oooo0OO = 7;
        public static final int Oooo0o = 0;
        public static final int Oooo0oO = 1;
        public static final int OoooO = 4;
        public static final int OoooO0 = 2;
        public static final int OoooO00 = 1;
        public static final int OoooO0O = 3;
        public static final int OoooOO0 = 5;
        public static final int OoooOOO = 7;
        public static final int OoooOo0 = 0;
        public static final int OoooOoO = 1;
        public static final int OoooOoo = 2;
        public static final int Ooooo00 = 3;
        public static final int o000oOoO = 6;
        public String OooO00o;
        public int OooO0O0;
        public InterfaceC5438wv OooO0OO;
        public String OooO0Oo;
        public String OooO0o0;
        public long OooOo00;
        public static final String[] OooOoo0 = {"top", "left", "right", "bottom", "middle", "start", "end"};
        public static final float[][] OooOoo = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
        public static final String[] Oooo0o0 = {"up", "down", "left", "right", "start", "end", "clockwise", "anticlockwise"};
        public static final String[] Oooo0oo = {"velocity", "spring"};
        public static final String[] OoooOOo = {"autocomplete", "toStart", "toEnd", "stop", C3699oOOoO.OooO, "decelerateComplete", "neverCompleteStart", "neverCompleteEnd"};
        public static final String[] Ooooo0o = {C3699oOOoO.OooOOO, "bounceStart", "bounceEnd", "bounceBoth"};
        public static final float[][] OooooO0 = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
        public boolean OooO0o = true;
        public int OooO0oO = 0;
        public float OooO0oo = 1.0f;
        public float OooO = 10.0f;
        public int OooOO0 = 0;
        public float OooOO0O = 4.0f;
        public float OooOO0o = 1.2f;
        public int OooOOO0 = 0;
        public float OooOOO = 1.0f;
        public float OooOOOO = 400.0f;
        public float OooOOOo = 10.0f;
        public float OooOOo0 = 0.01f;
        public float OooOOo = 0.0f;
        public int OooOOoo = 0;

        public void OooO(String str) {
            this.OooO00o = str;
        }

        public void OooO00o(float f, float f2, long j, float f3) {
            C0586Fu c0586Fu;
            C5574yv c5574yv;
            C5574yv.OooO00o oooO00o;
            this.OooOo00 = j;
            float fAbs = Math.abs(f2);
            float f4 = this.OooOO0O;
            if (fAbs > f4) {
                f2 = Math.signum(f2) * f4;
            }
            float f5 = f2;
            float fOooO0O0 = OooO0O0(f, f5, f3);
            this.OooOOo = fOooO0O0;
            if (fOooO0O0 == f) {
                this.OooO0OO = null;
                return;
            }
            if (this.OooOOO0 == 4 && this.OooOO0 == 0) {
                InterfaceC5438wv interfaceC5438wv = this.OooO0OO;
                if (interfaceC5438wv instanceof C5574yv.OooO00o) {
                    oooO00o = (C5574yv.OooO00o) interfaceC5438wv;
                } else {
                    oooO00o = new C5574yv.OooO00o();
                    this.OooO0OO = oooO00o;
                }
                oooO00o.OooO0o0(f, this.OooOOo, f5);
                return;
            }
            if (this.OooOO0 == 0) {
                InterfaceC5438wv interfaceC5438wv2 = this.OooO0OO;
                if (interfaceC5438wv2 instanceof C5574yv) {
                    c5574yv = (C5574yv) interfaceC5438wv2;
                } else {
                    c5574yv = new C5574yv();
                    this.OooO0OO = c5574yv;
                }
                c5574yv.OooO0o(f, this.OooOOo, f5, f3, this.OooOO0o, this.OooOO0O);
                return;
            }
            InterfaceC5438wv interfaceC5438wv3 = this.OooO0OO;
            if (interfaceC5438wv3 instanceof C0586Fu) {
                c0586Fu = (C0586Fu) interfaceC5438wv3;
            } else {
                c0586Fu = new C0586Fu();
                this.OooO0OO = c0586Fu;
            }
            c0586Fu.OooO0oo(f, this.OooOOo, f5, this.OooOOO, this.OooOOOO, this.OooOOOo, this.OooOOo0, this.OooOOoo);
        }

        public float OooO0O0(float f, float f2, float f3) {
            float fAbs = (((Math.abs(f2) * 0.5f) * f2) / this.OooOO0o) + f;
            switch (this.OooOOO0) {
                case 1:
                    return f >= 1.0f ? 1.0f : 0.0f;
                case 2:
                    return f <= 0.0f ? 0.0f : 1.0f;
                case 3:
                    return Float.NaN;
                case 4:
                    return Math.max(0.0f, Math.min(1.0f, fAbs));
                case 5:
                    if (fAbs <= 0.2f || fAbs >= 0.8f) {
                        return fAbs > 0.5f ? 1.0f : 0.0f;
                    }
                    return fAbs;
                case 6:
                    return 1.0f;
                case 7:
                    return 0.0f;
                default:
                    return ((double) fAbs) > 0.5d ? 1.0f : 0.0f;
            }
        }

        public float[] OooO0OO() {
            return OooooO0[this.OooO0oO];
        }

        public float OooO0Oo() {
            return this.OooO0oo;
        }

        public float OooO0o(long j) {
            return this.OooO0OO.OooO0Oo() ? this.OooOOo : this.OooO0OO.getInterpolation((j - this.OooOo00) * 1.0E-9f);
        }

        public float[] OooO0o0() {
            return OooOoo[this.OooO0O0];
        }

        public boolean OooO0oO(float f) {
            InterfaceC5438wv interfaceC5438wv;
            return (this.OooOOO0 == 3 || (interfaceC5438wv = this.OooO0OO) == null || interfaceC5438wv.OooO0Oo()) ? false : true;
        }

        public void OooO0oo() {
            PrintStream printStream;
            StringBuilder sb;
            if (this.OooOO0 == 0) {
                printStream = System.out;
                printStream.println("velocity = " + this.OooO0OO.OooO00o());
                printStream.println("mMaxAcceleration = " + this.OooOO0o);
                sb = new StringBuilder();
                sb.append("mMaxVelocity = ");
                sb.append(this.OooOO0O);
            } else {
                printStream = System.out;
                printStream.println("mSpringMass          = " + this.OooOOO);
                printStream.println("mSpringStiffness     = " + this.OooOOOO);
                printStream.println("mSpringDamping       = " + this.OooOOOo);
                printStream.println("mSpringStopThreshold = " + this.OooOOo0);
                sb = new StringBuilder();
                sb.append("mSpringBoundary      = ");
                sb.append(this.OooOOoo);
            }
            printStream.println(sb.toString());
        }

        public void OooOO0(int i) {
            this.OooO0O0 = i;
        }

        public void OooOO0O(int i) {
            this.OooOO0 = i;
        }

        public void OooOO0o(int i) {
            this.OooO0oO = i;
            this.OooO0o = i < 2;
        }

        public void OooOOO(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooO = f;
        }

        public void OooOOO0(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooO0oo = f;
        }

        public void OooOOOO(String str) {
            this.OooO0o0 = str;
        }

        public void OooOOOo(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooOO0o = f;
        }

        public void OooOOo(int i) {
            this.OooOOO0 = i;
        }

        public void OooOOo0(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooOO0O = f;
        }

        public void OooOOoo(String str) {
            this.OooO0Oo = str;
        }

        public void OooOo(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooOOo0 = f;
        }

        public void OooOo0(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooOOOo = f;
        }

        public void OooOo00(int i) {
            this.OooOOoo = i;
        }

        public void OooOo0O(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooOOO = f;
        }

        public void OooOo0o(float f) {
            if (Float.isNaN(f)) {
                return;
            }
            this.OooOOOO = f;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.gB$OooO0OO */
    public static class OooO0OO {
        public U6 OooO0Oo;
        public boolean OooO0o0 = true;
        public C4898ooooo00 OooO = new C4898ooooo00();
        public int OooOO0 = -1;
        public int OooOO0O = -1;
        public CI OooO00o = new CI();
        public CI OooO0O0 = new CI();
        public CI OooO0OO = new CI();
        public C5393w7 OooO0o = new C5393w7(this.OooO00o);
        public C5393w7 OooO0oO = new C5393w7(this.OooO0O0);
        public C5393w7 OooO0oo = new C5393w7(this.OooO0OO);

        public OooO0OO() {
            U6 u6 = new U6(this.OooO0o);
            this.OooO0Oo = u6;
            u6.OooooO0(this.OooO0o);
            this.OooO0Oo.OoooOo0(this.OooO0oO);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void OooO(C3243oO00oOO0 c3243oO00oOO0, int i) {
            if (i != 0) {
                if (i == 1) {
                    this.OooO0O0.Oooo000(c3243oO00oOO0);
                    this.OooO0Oo.OoooOo0(this.OooO0oO);
                }
                this.OooOO0O = -1;
            }
            this.OooO00o.Oooo000(c3243oO00oOO0);
            C5393w7 c5393w7 = this.OooO0o;
            c5393w7.Ooooo0o(c5393w7);
            this.OooO0Oo.OooooO0(this.OooO0o);
            this.OooO0o0 = true;
            this.OooOO0O = -1;
        }

        public CI OooO00o(int i) {
            if (i == 0) {
                return this.OooO00o;
            }
            return i == 1 ? this.OooO0O0 : this.OooO0OO;
        }

        public String OooO0O0() {
            return this.OooO0Oo.OooOOOo();
        }

        public void OooO0OO(int i, int i2, float f, C1665gB c1665gB) {
            this.OooOO0 = i2;
            this.OooOO0O = i;
            if (this.OooO0o0) {
                this.OooO0Oo.Oooooo(i, i2, 1.0f, System.nanoTime());
                this.OooO0o0 = false;
            }
            CI.OooOOOo(i, i2, this.OooO0OO, this.OooO00o, this.OooO0O0, c1665gB, f);
            this.OooO0OO.OooOOo0 = f;
            this.OooO0Oo.OoooO0(this.OooO0oo, f, System.nanoTime(), this.OooO);
        }

        public void OooO0Oo(C1734hC c1734hC) {
            C1661g7 c1661g7 = new C1661g7();
            c1734hC.OooO0oO(c1661g7);
            this.OooO0Oo.OooO0o(c1661g7);
        }

        public void OooO0o(C1734hC c1734hC) {
            C1729h7 c1729h7 = new C1729h7();
            c1734hC.OooO0oO(c1729h7);
            this.OooO0Oo.OooO0o(c1729h7);
        }

        public void OooO0o0(C1734hC c1734hC, C3392oO0oO00o[] c3392oO0oO00oArr) {
            C1661g7 c1661g7 = new C1661g7();
            c1734hC.OooO0oO(c1661g7);
            if (c3392oO0oO00oArr != null) {
                for (int i = 0; i < c3392oO0oO00oArr.length; i++) {
                    c1661g7.OooOO0o.put(c3392oO0oO00oArr[i].OooOO0O(), c3392oO0oO00oArr[i]);
                }
            }
            this.OooO0Oo.OooO0o(c1661g7);
        }

        public void OooO0oO(C1734hC c1734hC) {
            C1797i7 c1797i7 = new C1797i7();
            c1734hC.OooO0oO(c1797i7);
            this.OooO0Oo.OooO0o(c1797i7);
        }

        public void OooO0oo(OooO0OO oooO0OO) {
            this.OooO0Oo.Ooooooo(oooO0OO.OooO0Oo);
        }
    }

    public C1665gB(@InterfaceC1485da InterfaceC3330oO0Oo0o0 interfaceC3330oO0Oo0o0) {
        this.OooOOo = interfaceC3330oO0Oo0o0;
    }

    public static InterfaceC4725oooO00o0 Oooo0o0(int i, final String str) {
        switch (i) {
            case -1:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.NA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.Ooooo00(str, f);
                    }
                };
            case 0:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.OA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.Ooooo0o(f);
                    }
                };
            case 1:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.PA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.OooooO0(f);
                    }
                };
            case 2:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.QA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.OooooOO(f);
                    }
                };
            case 3:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.RA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.OooooOo(f);
                    }
                };
            case 4:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.UA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.OoooooO(f);
                    }
                };
            case 5:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.TA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.Oooooo(f);
                    }
                };
            case 6:
                return new InterfaceC4725oooO00o0() { // from class: com.ninja.engine.SA
                    @Override // com.ninja.engine.InterfaceC4725oooO00o0
                    public final float getInterpolation(float f) {
                        return C1665gB.Oooooo0(f);
                    }
                };
            default:
                return null;
        }
    }

    public static /* synthetic */ float Ooooo00(String str, float f) {
        return (float) C3699oOOoO.OooO0OO(str).OooO00o(f);
    }

    public static /* synthetic */ float Ooooo0o(float f) {
        return (float) C3699oOOoO.OooO0OO(C3699oOOoO.OooOO0O).OooO00o(f);
    }

    public static /* synthetic */ float OooooO0(float f) {
        return (float) C3699oOOoO.OooO0OO(C3699oOOoO.OooOO0).OooO00o(f);
    }

    public static /* synthetic */ float OooooOO(float f) {
        return (float) C3699oOOoO.OooO0OO(C3699oOOoO.OooO).OooO00o(f);
    }

    public static /* synthetic */ float OooooOo(float f) {
        return (float) C3699oOOoO.OooO0OO(C3699oOOoO.OooOO0o).OooO00o(f);
    }

    public static /* synthetic */ float Oooooo(float f) {
        return (float) C3699oOOoO.OooO0OO(C3699oOOoO.OooOOO).OooO00o(f);
    }

    public static /* synthetic */ float Oooooo0(float f) {
        return (float) C3699oOOoO.OooO0OO(C3699oOOoO.OooOOO0).OooO00o(f);
    }

    public static /* synthetic */ float OoooooO(float f) {
        return (float) C3699oOOoO.OooO0OO("spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)").OooO00o(f);
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        if (i != 706) {
            return false;
        }
        this.OooOOOo = f;
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i != 705) {
            return false;
        }
        this.OooOO0o = str;
        this.OooOOO0 = C3699oOOoO.OooO0OO(str);
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public boolean OooO0Oo(int i, boolean z) {
        return false;
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        return 0;
    }

    public void OooOOO(int i, String str, String str2, int i2) {
        OoooOO0(str, null, i).OooO00o(i).OooO0OO(str2, i2);
    }

    public void OooOOOO(int i, String str, String str2, float f) {
        OoooOO0(str, null, i).OooO00o(i).OooO0Oo(str2, f);
    }

    public void OooOOOo(String str, C1734hC c1734hC) {
        OoooOO0(str, null, 0).OooO0Oo(c1734hC);
    }

    public void OooOOo(String str, C1734hC c1734hC) {
        OoooOO0(str, null, 0).OooO0o(c1734hC);
    }

    public void OooOOo0(String str, C1734hC c1734hC, C3392oO0oO00o[] c3392oO0oO00oArr) {
        OoooOO0(str, null, 0).OooO0o0(c1734hC, c3392oO0oO00oArr);
    }

    public void OooOOoo(String str, int i, int i2, float f, float f2) {
        C1734hC c1734hC = new C1734hC();
        c1734hC.OooO0O0(InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOo, 2);
        c1734hC.OooO0O0(100, i);
        c1734hC.OooO00o(InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO, f);
        c1734hC.OooO00o(InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOO, f2);
        OoooOO0(str, null, 0).OooO0oO(c1734hC);
        OooO00o oooO00o = new OooO00o(str, i, i2, f, f2);
        HashMap<String, OooO00o> map = this.OooO0oo.get(Integer.valueOf(i));
        if (map == null) {
            map = new HashMap<>();
            this.OooO0oo.put(Integer.valueOf(i), map);
        }
        map.put(str, oooO00o);
    }

    public boolean OooOo(String str) {
        return this.OooO.containsKey(str);
    }

    public void OooOo0() {
        float fMin;
        float fMax;
        float f = this.OooOOOo;
        if (f == 0.0f) {
            return;
        }
        boolean z = ((double) f) < 0.0d;
        float fAbs = Math.abs(f);
        Iterator<String> it = this.OooO.keySet().iterator();
        do {
            fMin = Float.MAX_VALUE;
            fMax = -3.4028235E38f;
            if (!it.hasNext()) {
                Iterator<String> it2 = this.OooO.keySet().iterator();
                while (it2.hasNext()) {
                    U6 u6 = this.OooO.get(it2.next()).OooO0Oo;
                    float fOooOoO0 = u6.OooOoO0() + u6.OooOoO();
                    fMin = Math.min(fMin, fOooOoO0);
                    fMax = Math.max(fMax, fOooOoO0);
                }
                Iterator<String> it3 = this.OooO.keySet().iterator();
                while (it3.hasNext()) {
                    U6 u7 = this.OooO.get(it3.next()).OooO0Oo;
                    float fOooOoO1 = u7.OooOoO0() + u7.OooOoO();
                    float f2 = fMax - fMin;
                    float f3 = fAbs - (((fOooOoO1 - fMin) * fAbs) / f2);
                    if (z) {
                        f3 = fAbs - (((fMax - fOooOoO1) / f2) * fAbs);
                    }
                    u7.Ooooo0o(1.0f / (1.0f - fAbs));
                    u7.Ooooo00(f3);
                }
                return;
            }
        } while (Float.isNaN(this.OooO.get(it.next()).OooO0Oo.Oooo000()));
        Iterator<String> it4 = this.OooO.keySet().iterator();
        while (it4.hasNext()) {
            float fOooo000 = this.OooO.get(it4.next()).OooO0Oo.Oooo000();
            if (!Float.isNaN(fOooo000)) {
                fMin = Math.min(fMin, fOooo000);
                fMax = Math.max(fMax, fOooo000);
            }
        }
        Iterator<String> it5 = this.OooO.keySet().iterator();
        while (it5.hasNext()) {
            U6 u8 = this.OooO.get(it5.next()).OooO0Oo;
            float fOooo001 = u8.Oooo000();
            if (!Float.isNaN(fOooo001)) {
                float f4 = 1.0f / (1.0f - fAbs);
                float f5 = fMax - fMin;
                float f6 = fAbs - (((fOooo001 - fMin) * fAbs) / f5);
                if (z) {
                    f6 = fAbs - (((fMax - fOooo001) / f5) * fAbs);
                }
                u8.Ooooo0o(f4);
                u8.Ooooo00(f6);
            }
        }
    }

    public void OooOo00(String str, C1734hC c1734hC) {
        OoooOO0(str, null, 0).OooO0oO(c1734hC);
    }

    public final void OooOo0O(float f) {
        int i = this.OooOOoo;
        this.OooOo0o = (int) (i + 0.5f + ((this.OooOo0 - i) * f));
        int i2 = this.OooOo00;
        this.OooOo = (int) (i2 + 0.5f + ((this.OooOo0O - i2) * f));
    }

    public void OooOo0o() {
        this.OooO.clear();
    }

    public float OooOoO(float f, int i, int i2, float f2, float f3) {
        float fAbs;
        Iterator<OooO0OO> it = this.OooO.values().iterator();
        OooO0OO next = it.hasNext() ? it.next() : null;
        OooO0O0 oooO0O0 = this.OooOOo0;
        if (oooO0O0 == null || next == null) {
            if (next != null) {
                return (-f3) / next.OooOO0;
            }
            return 1.0f;
        }
        String str = oooO0O0.OooO00o;
        if (str == null) {
            float[] fArrOooO0OO = oooO0O0.OooO0OO();
            int i3 = next.OooOO0;
            float f4 = i3;
            float f5 = i3;
            float f6 = fArrOooO0OO[0];
            fAbs = f6 != 0.0f ? (f2 * Math.abs(f6)) / f4 : (f3 * Math.abs(fArrOooO0OO[1])) / f5;
        } else {
            OooO0OO oooO0OO = this.OooO.get(str);
            float[] fArrOooO0OO2 = this.OooOOo0.OooO0OO();
            float[] fArrOooO0o0 = this.OooOOo0.OooO0o0();
            float[] fArr = new float[2];
            oooO0OO.OooO0OO(i, i2, f, this);
            oooO0OO.OooO0Oo.OooOo0(f, fArrOooO0o0[0], fArrOooO0o0[1], fArr);
            float f7 = fArrOooO0OO2[0];
            fAbs = f7 != 0.0f ? (f2 * Math.abs(f7)) / fArr[0] : (f3 * Math.abs(fArrOooO0OO2[1])) / fArr[1];
        }
        return fAbs * this.OooOOo0.OooO0Oo();
    }

    public OooO0O0 OooOoO0() {
        OooO0O0 oooO0O0 = new OooO0O0();
        this.OooOOo0 = oooO0O0;
        return oooO0O0;
    }

    public void OooOoOO(CI ci, float[] fArr, float[] fArr2, float[] fArr3) {
        OooO00o oooO00o;
        int i = 0;
        for (int i2 = 0; i2 <= 100; i2++) {
            HashMap<String, OooO00o> map = this.OooO0oo.get(Integer.valueOf(i2));
            if (map != null && (oooO00o = map.get(ci.OooO00o.OooOOOO)) != null) {
                fArr[i] = oooO00o.OooO0Oo;
                fArr2[i] = oooO00o.OooO0o0;
                fArr3[i] = oooO00o.OooO00o;
                i++;
            }
        }
    }

    public OooO00o OooOoo(String str, int i) {
        OooO00o oooO00o;
        while (i >= 0) {
            HashMap<String, OooO00o> map = this.OooO0oo.get(Integer.valueOf(i));
            if (map != null && (oooO00o = map.get(str)) != null) {
                return oooO00o;
            }
            i--;
        }
        return null;
    }

    public OooO00o OooOoo0(String str, int i) {
        OooO00o oooO00o;
        while (i <= 100) {
            HashMap<String, OooO00o> map = this.OooO0oo.get(Integer.valueOf(i));
            if (map != null && (oooO00o = map.get(str)) != null) {
                return oooO00o;
            }
            i++;
        }
        return null;
    }

    public int OooOooO() {
        return this.OooOOO;
    }

    public CI OooOooo(C3243oO00oOO0 c3243oO00oOO0) {
        return OoooOO0(c3243oO00oOO0.OooOOOO, null, 1).OooO0O0;
    }

    public float[] Oooo(String str) {
        float[] fArr = new float[124];
        this.OooO.get(str).OooO0Oo.OooOO0O(fArr, 62);
        return fArr;
    }

    public int Oooo0() {
        return this.OooOo;
    }

    public CI Oooo000(String str) {
        OooO0OO oooO0OO = this.OooO.get(str);
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OooO0O0;
    }

    public CI Oooo00O(C3243oO00oOO0 c3243oO00oOO0) {
        return OoooOO0(c3243oO00oOO0.OooOOOO, null, 2).OooO0OO;
    }

    public CI Oooo00o(String str) {
        OooO0OO oooO0OO = this.OooO.get(str);
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OooO0OO;
    }

    public int Oooo0O0() {
        return this.OooOo0o;
    }

    public InterfaceC4725oooO00o0 Oooo0OO() {
        return Oooo0o0(this.OooOO0O, this.OooOO0o);
    }

    public int Oooo0o(String str, float[] fArr, int[] iArr, int[] iArr2) {
        return this.OooO.get(str).OooO0Oo.OooOO0(fArr, iArr, iArr2);
    }

    public U6 Oooo0oO(String str) {
        return OoooOO0(str, null, 0).OooO0Oo;
    }

    public int Oooo0oo(CI ci) {
        int i = 0;
        for (int i2 = 0; i2 <= 100; i2++) {
            HashMap<String, OooO00o> map = this.OooO0oo.get(Integer.valueOf(i2));
            if (map != null && map.get(ci.OooO00o.OooOOOO) != null) {
                i++;
            }
        }
        return i;
    }

    public final OooO0OO OoooO(String str) {
        return this.OooO.get(str);
    }

    public CI OoooO0(String str) {
        OooO0OO oooO0OO = this.OooO.get(str);
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OooO00o;
    }

    public CI OoooO00(C3243oO00oOO0 c3243oO00oOO0) {
        return OoooOO0(c3243oO00oOO0.OooOOOO, null, 0).OooO00o;
    }

    public float OoooO0O(long j) {
        OooO0O0 oooO0O0 = this.OooOOo0;
        if (oooO0O0 != null) {
            return oooO0O0.OooO0o(j);
        }
        return 0.0f;
    }

    public OooO0OO OoooOO0(String str, C3243oO00oOO0 c3243oO00oOO0, int i) {
        OooO0OO oooO0OO = this.OooO.get(str);
        if (oooO0OO == null) {
            oooO0OO = new OooO0OO();
            this.OooOO0.OooO0oO(oooO0OO.OooO0Oo);
            oooO0OO.OooO0o.Ooooo0o(oooO0OO.OooO0Oo);
            this.OooO.put(str, oooO0OO);
            if (c3243oO00oOO0 != null) {
                oooO0OO.OooO(c3243oO00oOO0, i);
            }
        }
        return oooO0OO;
    }

    public boolean OoooOOO() {
        return this.OooO0oo.size() > 0;
    }

    public void OoooOOo(int i, int i2, float f) {
        if (this.OooOoO0) {
            OooOo0O(f);
        }
        C3699oOOoO c3699oOOoO = this.OooOOO0;
        if (c3699oOOoO != null) {
            f = (float) c3699oOOoO.OooO00o(f);
        }
        Iterator<String> it = this.OooO.keySet().iterator();
        while (it.hasNext()) {
            this.OooO.get(it.next()).OooO0OO(i, i2, f, this);
        }
    }

    public boolean OoooOo0() {
        return this.OooO.isEmpty();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OoooOoO(float f, float f2) {
        OooO0O0 oooO0O0 = this.OooOOo0;
        if (oooO0O0 == null) {
            return false;
        }
        String str = oooO0O0.OooO0o0;
        if (str == null) {
            return true;
        }
        OooO0OO oooO0OO = this.OooO.get(str);
        if (oooO0OO == null) {
            System.err.println("mLimitBoundsTo target is null");
            return false;
        }
        CI ciOooO00o = oooO0OO.OooO00o(2);
        return f >= ((float) ciOooO00o.OooO0O0) && f < ((float) ciOooO00o.OooO0Oo) && f2 >= ((float) ciOooO00o.OooO0OO) && f2 < ((float) ciOooO00o.OooO0o0);
    }

    public boolean OoooOoo(float f) {
        return this.OooOOo0.OooO0oO(f);
    }

    public void Ooooooo() {
        this.OooOOo0 = null;
        this.OooOO0.OooO0oo();
    }

    public boolean o000oOoO() {
        return this.OooOOo0 != null;
    }

    public void o00O0O(C3242oO00oOO c3242oO00oOO, int i) {
        C3243oO00oOO0.OooO0O0[] oooO0O0Arr = c3242oO00oOO.Ooooo00;
        C3243oO00oOO0.OooO0O0 oooO0O0 = oooO0O0Arr[0];
        C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
        boolean z = oooO0O0 == oooO0O1;
        this.OooOoO0 = z;
        this.OooOoO0 = z | (oooO0O0Arr[1] == oooO0O1);
        int iO00O0O = c3242oO00oOO.o00O0O();
        if (i == 0) {
            this.OooOOoo = iO00O0O;
            this.OooOo0o = iO00O0O;
            int iOooOooO = c3242oO00oOO.OooOooO();
            this.OooOo00 = iOooOooO;
            this.OooOo = iOooOooO;
        } else {
            this.OooOo0 = iO00O0O;
            this.OooOo0O = c3242oO00oOO.OooOooO();
        }
        ArrayList<C3243oO00oOO0> arrayListO000ooO0 = c3242oO00oOO.o000ooO0();
        int size = arrayListO000ooO0.size();
        OooO0OO[] oooO0OOArr = new OooO0OO[size];
        for (int i2 = 0; i2 < size; i2++) {
            C3243oO00oOO0 c3243oO00oOO0 = arrayListO000ooO0.get(i2);
            OooO0OO oooO0OOOoooOO0 = OoooOO0(c3243oO00oOO0.OooOOOO, null, i);
            oooO0OOArr[i2] = oooO0OOOoooOO0;
            oooO0OOOoooOO0.OooO(c3243oO00oOO0, i);
            String strOooO0O0 = oooO0OOOoooOO0.OooO0O0();
            if (strOooO0O0 != null) {
                oooO0OOOoooOO0.OooO0oo(OoooOO0(strOooO0O0, null, i));
            }
        }
        OooOo0();
    }

    public void o0OoOo0(float f, long j, float f2, float f3) {
        OooO0O0 oooO0O0 = this.OooOOo0;
        if (oooO0O0 != null) {
            OooO0OO oooO0OO = this.OooO.get(oooO0O0.OooO00o);
            float[] fArr = new float[2];
            float[] fArrOooO0OO = this.OooOOo0.OooO0OO();
            float[] fArrOooO0o0 = this.OooOOo0.OooO0o0();
            oooO0OO.OooO0Oo.OooOo0(f, fArrOooO0o0[0], fArrOooO0o0[1], fArr);
            if (Math.abs((fArrOooO0OO[0] * fArr[0]) + (fArrOooO0OO[1] * fArr[1])) < 0.01d) {
                fArr[0] = 0.01f;
                fArr[1] = 0.01f;
            }
            this.OooOOo0.OooO00o(f, (fArrOooO0OO[0] != 0.0f ? f2 / fArr[0] : f3 / fArr[1]) * this.OooOOo0.OooO0Oo(), j, this.OooOOOO * 0.001f);
        }
    }

    public void ooOO(C1734hC c1734hC) {
        c1734hC.OooO0o(this.OooOO0);
        c1734hC.OooO0oO(this);
    }
}
