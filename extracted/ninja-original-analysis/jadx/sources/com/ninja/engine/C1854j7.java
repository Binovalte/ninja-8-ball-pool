package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1854j7 extends AbstractC1599f7 {
    public static final String OoooO0 = "KeyTimeCycle";
    public static final String OoooO00 = "KeyTimeCycle";
    public static final int OoooO0O = 3;
    public String OooOoO0;
    public int OooOoO = -1;
    public float OooOoOO = Float.NaN;
    public float OooOoo0 = Float.NaN;
    public float OooOoo = Float.NaN;
    public float OooOooO = Float.NaN;
    public float OooOooo = Float.NaN;
    public float Oooo000 = Float.NaN;
    public float Oooo00O = Float.NaN;
    public float Oooo00o = Float.NaN;
    public float Oooo0 = Float.NaN;
    public float Oooo0O0 = Float.NaN;
    public float Oooo0OO = Float.NaN;
    public float Oooo0o0 = Float.NaN;
    public int Oooo0o = 0;
    public String Oooo0oO = null;
    public float Oooo0oo = Float.NaN;
    public float Oooo = 0.0f;

    public C1854j7() {
        this.OooOO0O = 3;
        this.OooOO0o = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO(HashSet<String> hashSet) {
        if (!Float.isNaN(this.OooOoOO)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.OooOoo0)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.OooOoo)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.OooOooO)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.OooOooo)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.Oooo00O)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.Oooo00o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Oooo000)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.Oooo0)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.Oooo0O0)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.Oooo0OO)) {
            hashSet.add("translationZ");
        }
        if (this.OooOO0o.size() > 0) {
            Iterator<String> it = this.OooOO0o.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        if (i == 100) {
            this.OooO0oo = i2;
            return true;
        }
        if (i != 421) {
            return super.OooO00o(i, i2);
        }
        this.Oooo0o = i2;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        if (i == 315) {
            this.Oooo0o0 = OooOo00(Float.valueOf(f));
            return true;
        }
        if (i == 401) {
            this.OooOoO = OooOo0(Float.valueOf(f));
            return true;
        }
        if (i == 403) {
            this.OooOoOO = f;
            return true;
        }
        if (i == 416) {
            this.Oooo000 = OooOo00(Float.valueOf(f));
            return true;
        }
        if (i == 423) {
            this.Oooo0oo = OooOo00(Float.valueOf(f));
            return true;
        }
        if (i == 424) {
            this.Oooo = OooOo00(Float.valueOf(f));
            return true;
        }
        switch (i) {
            case 304:
                this.Oooo0 = OooOo00(Float.valueOf(f));
                return true;
            case 305:
                this.Oooo0O0 = OooOo00(Float.valueOf(f));
                return true;
            case 306:
                this.Oooo0OO = OooOo00(Float.valueOf(f));
                return true;
            case 307:
                this.OooOoo0 = OooOo00(Float.valueOf(f));
                return true;
            case 308:
                this.OooOooO = OooOo00(Float.valueOf(f));
                return true;
            case 309:
                this.OooOooo = OooOo00(Float.valueOf(f));
                return true;
            case 310:
                this.OooOoo = OooOo00(Float.valueOf(f));
                return true;
            case 311:
                this.Oooo00O = OooOo00(Float.valueOf(f));
                return true;
            case 312:
                this.Oooo00o = OooOo00(Float.valueOf(f));
                return true;
            default:
                return super.OooO0O0(i, f);
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i == 420) {
            this.OooOoO0 = str;
            return true;
        }
        if (i != 421) {
            return super.OooO0OO(i, str);
        }
        this.Oooo0o = 7;
        this.Oooo0oO = str;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0Oo(int i, boolean z) {
        return super.OooO0Oo(i, z);
    }

    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        return C2102mC.OooO00o(str);
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooO0oO */
    public AbstractC1599f7 clone() {
        return new C1854j7().OooO0oo(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    public void OooOo0O(HashMap<String, AbstractC5442wz> map) {
        int i;
        float f;
        for (String str : map.keySet()) {
            AbstractC5442wz abstractC5442wz = map.get(str);
            if (abstractC5442wz != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.OooOooO)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.OooOooO;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.OooOooo)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.OooOooo;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "rotationZ":
                            if (Float.isNaN(this.OooOoo)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.OooOoo;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.Oooo0)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo0;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.Oooo0O0)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo0O0;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.Oooo0OO)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo0OO;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.Oooo0o0)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo0o0;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.Oooo00O)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo00O;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.Oooo00o)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo00o;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.Oooo0OO)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo0OO;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.OooOoOO)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.OooOoOO;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        case "pathRotate":
                            if (Float.isNaN(this.Oooo000)) {
                                break;
                            } else {
                                i = this.OooO0oo;
                                f = this.Oooo000;
                                abstractC5442wz.OooO0OO(i, f, this.Oooo0oo, this.Oooo0o, this.Oooo);
                                break;
                            }
                            break;
                        default:
                            C1805iF.OooO0o("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    C3392oO0oO00o c3392oO0oO00o = this.OooOO0o.get(str.substring(7));
                    if (c3392oO0oO00o != null) {
                        ((AbstractC5442wz.OooO0O0) abstractC5442wz).OooO0oO(this.OooO0oo, c3392oO0oO00o, this.Oooo0oo, this.Oooo0o, this.Oooo);
                    }
                }
            }
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooOo0o, reason: merged with bridge method [inline-methods] */
    public C1854j7 OooO0oo(AbstractC1599f7 abstractC1599f7) {
        super.OooO0oo(abstractC1599f7);
        C1854j7 c1854j7 = (C1854j7) abstractC1599f7;
        this.OooOoO0 = c1854j7.OooOoO0;
        this.OooOoO = c1854j7.OooOoO;
        this.Oooo0o = c1854j7.Oooo0o;
        this.Oooo0oo = c1854j7.Oooo0oo;
        this.Oooo = c1854j7.Oooo;
        this.Oooo0o0 = c1854j7.Oooo0o0;
        this.OooOoOO = c1854j7.OooOoOO;
        this.OooOoo0 = c1854j7.OooOoo0;
        this.OooOoo = c1854j7.OooOoo;
        this.Oooo000 = c1854j7.Oooo000;
        this.OooOooO = c1854j7.OooOooO;
        this.OooOooo = c1854j7.OooOooo;
        this.Oooo00O = c1854j7.Oooo00O;
        this.Oooo00o = c1854j7.Oooo00o;
        this.Oooo0 = c1854j7.Oooo0;
        this.Oooo0O0 = c1854j7.Oooo0O0;
        this.Oooo0OO = c1854j7.Oooo0OO;
        return this;
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO0o(HashMap<String, AbstractC0461Au> map) {
    }
}
