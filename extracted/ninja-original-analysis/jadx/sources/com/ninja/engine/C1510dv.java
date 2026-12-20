package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.dv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1510dv {
    public static final int OooOO0O = -1;
    public static final int OooOO0o = 0;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static final Integer OooOOOO = 0;
    public ArrayList<C3243oO00oOO0> OooO;
    public InterfaceC3330oO0Oo0o0 OooO00o;
    public final C3350oO0OooOo OooO0o;
    public int OooO0oO;
    public ArrayList<Object> OooO0oo;
    public boolean OooOO0;
    public boolean OooO0O0 = true;
    public HashMap<Object, InterfaceC1831il> OooO0OO = new HashMap<>();
    public HashMap<Object, C4445ooO0OO0o> OooO0Oo = new HashMap<>();
    public HashMap<String, ArrayList<String>> OooO0o0 = new HashMap<>();

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.ninja.engine.dv$OooO00o, still in use, count: 1, list:
      (r0v0 com.ninja.engine.dv$OooO00o) from 0x0044: INVOKE 
      (wrap java.util.Map<java.lang.String, com.ninja.engine.dv$OooO00o>:0x0040: SGET  A[WRAPPED] (LINE:65) com.ninja.engine.dv.OooO00o.OooOo0O java.util.Map)
      ("spread")
      (r0v0 com.ninja.engine.dv$OooO00o)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:69)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.ninja.engine.dv$OooO00o */
    public static final class OooO00o {
        SPREAD,
        SPREAD_INSIDE,
        PACKED;

        public static Map<String, OooO00o> OooOo0O = new HashMap();
        public static Map<String, Integer> OooOo0o = new HashMap();

        static {
            OooOo0O.put("packed", new OooO00o());
            OooOo0O.put("spread_inside", new OooO00o());
            OooOo0O.put("spread", new OooO00o());
            OooOo0o.put("packed", 2);
            OooOo0o.put("spread_inside", 1);
            OooOo0o.put("spread", 0);
        }

        public OooO00o() {
            super(str, i);
        }

        public static OooO00o OooO0Oo(String str) {
            if (OooOo0O.containsKey(str)) {
                return OooOo0O.get(str);
            }
            return null;
        }

        public static int OooO0o0(String str) {
            if (OooOo0o.containsKey(str)) {
                return OooOo0o.get(str).intValue();
            }
            return -1;
        }

        public static OooO00o valueOf(String str) {
            return (OooO00o) Enum.valueOf(OooO00o.class, str);
        }

        public static OooO00o[] values() {
            return (OooO00o[]) OooOo.clone();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dv$OooO0O0 */
    public enum OooO0O0 {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        TOP_TO_BASELINE,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BOTTOM_TO_BASELINE,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    /* JADX INFO: renamed from: com.ninja.engine.dv$OooO0OO */
    public enum OooO0OO {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* JADX INFO: renamed from: com.ninja.engine.dv$OooO0Oo, reason: case insensitive filesystem */
    public enum EnumC1511OooO0Oo {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        HORIZONTAL_FLOW,
        VERTICAL_FLOW,
        GRID,
        ROW,
        COLUMN,
        FLOW
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.ninja.engine.dv$OooO0o0, still in use, count: 1, list:
      (r0v0 com.ninja.engine.dv$OooO0o0) from 0x0036: INVOKE 
      (wrap java.util.Map<java.lang.String, com.ninja.engine.dv$OooO0o0>:0x0032: SGET  A[WRAPPED] (LINE:51) com.ninja.engine.dv.OooO0o0.OooOo0O java.util.Map)
      ("none")
      (r0v0 com.ninja.engine.dv$OooO0o0)
     INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:55)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.ninja.engine.dv$OooO0o0, reason: case insensitive filesystem */
    public static final class EnumC1512OooO0o0 {
        NONE,
        CHAIN,
        ALIGNED;

        public static Map<String, EnumC1512OooO0o0> OooOo0O = new HashMap();
        public static Map<String, Integer> OooOo0o = new HashMap();

        static {
            OooOo0O.put("none", new EnumC1512OooO0o0());
            OooOo0O.put("chain", new EnumC1512OooO0o0());
            OooOo0O.put("aligned", new EnumC1512OooO0o0());
            OooOo0o.put("none", 0);
            OooOo0o.put("chain", 3);
            OooOo0o.put("aligned", 2);
        }

        public EnumC1512OooO0o0() {
            super(str, i);
        }

        public static EnumC1512OooO0o0 OooO0Oo(String str) {
            if (OooOo0O.containsKey(str)) {
                return OooOo0O.get(str);
            }
            return null;
        }

        public static int OooO0o0(String str) {
            if (OooOo0o.containsKey(str)) {
                return OooOo0o.get(str).intValue();
            }
            return -1;
        }

        public static EnumC1512OooO0o0 valueOf(String str) {
            return (EnumC1512OooO0o0) Enum.valueOf(EnumC1512OooO0o0.class, str);
        }

        public static EnumC1512OooO0o0[] values() {
            return (EnumC1512OooO0o0[]) OooOo.clone();
        }
    }

    public C1510dv() {
        C3350oO0OooOo c3350oO0OooOo = new C3350oO0OooOo(this);
        this.OooO0o = c3350oO0OooOo;
        this.OooO0oO = 0;
        this.OooO0oo = new ArrayList<>();
        this.OooO = new ArrayList<>();
        this.OooOO0 = true;
        Integer num = OooOOOO;
        c3350oO0OooOo.OooO0O0(num);
        this.OooO0OO.put(num, c3350oO0OooOo);
    }

    public final String OooO() {
        StringBuilder sb = new StringBuilder();
        sb.append("__HELPER_KEY_");
        int i = this.OooO0oO;
        this.OooO0oO = i + 1;
        sb.append(i);
        sb.append("__");
        return sb.toString();
    }

    public void OooO00o(C3242oO00oOO c3242oO00oOO) {
        C4445ooO0OO0o c4445ooO0OO0o;
        C4447ooO0OOO0 c4447ooO0OOO0O0000oo;
        C3243oO00oOO0 c3243oO00oOO0OooO00o;
        C4447ooO0OOO0 c4447ooO0OOO0O0000oo2;
        c3242oO00oOO.o000ooo();
        this.OooO0o.OoooOo0().OooO00o(this, c3242oO00oOO, 0);
        this.OooO0o.Oooo00O().OooO00o(this, c3242oO00oOO, 1);
        for (Object obj : this.OooO0Oo.keySet()) {
            C4447ooO0OOO0 c4447ooO0OOO0O0000oo3 = this.OooO0Oo.get(obj).o0000oo();
            if (c4447ooO0OOO0O0000oo3 != null) {
                InterfaceC1831il interfaceC1831ilOooO0o = this.OooO0OO.get(obj);
                if (interfaceC1831ilOooO0o == null) {
                    interfaceC1831ilOooO0o = OooO0o(obj);
                }
                interfaceC1831ilOooO0o.OooO0Oo(c4447ooO0OOO0O0000oo3);
            }
        }
        for (Object obj2 : this.OooO0OO.keySet()) {
            InterfaceC1831il interfaceC1831il = this.OooO0OO.get(obj2);
            if (interfaceC1831il != this.OooO0o && (interfaceC1831il.OooO0OO() instanceof C4445ooO0OO0o) && (c4447ooO0OOO0O0000oo2 = ((C4445ooO0OO0o) interfaceC1831il.OooO0OO()).o0000oo()) != null) {
                InterfaceC1831il interfaceC1831ilOooO0o2 = this.OooO0OO.get(obj2);
                if (interfaceC1831ilOooO0o2 == null) {
                    interfaceC1831ilOooO0o2 = OooO0o(obj2);
                }
                interfaceC1831ilOooO0o2.OooO0Oo(c4447ooO0OOO0O0000oo2);
            }
        }
        Iterator<Object> it = this.OooO0OO.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC1831il interfaceC1831il2 = this.OooO0OO.get(it.next());
            if (interfaceC1831il2 != this.OooO0o) {
                C3243oO00oOO0 c3243oO00oOO0OooO00o2 = interfaceC1831il2.OooO00o();
                c3243oO00oOO0OooO00o2.o0000oOo(interfaceC1831il2.getKey().toString());
                c3243oO00oOO0OooO00o2.o000o000(null);
                if (interfaceC1831il2.OooO0OO() instanceof C4396oo0oooo0) {
                    interfaceC1831il2.apply();
                }
                c3242oO00oOO.OooO0OO(c3243oO00oOO0OooO00o2);
            } else {
                interfaceC1831il2.OooO0Oo(c3242oO00oOO);
            }
        }
        Iterator<Object> it2 = this.OooO0Oo.keySet().iterator();
        while (it2.hasNext()) {
            C4445ooO0OO0o c4445ooO0OO0o2 = this.OooO0Oo.get(it2.next());
            if (c4445ooO0OO0o2.o0000oo() != null) {
                Iterator<Object> it3 = c4445ooO0OO0o2.o00Ooo.iterator();
                while (it3.hasNext()) {
                    c4445ooO0OO0o2.o0000oo().OooO0OO(this.OooO0OO.get(it3.next()).OooO00o());
                }
            }
            c4445ooO0OO0o2.apply();
        }
        Iterator<Object> it4 = this.OooO0OO.keySet().iterator();
        while (it4.hasNext()) {
            InterfaceC1831il interfaceC1831il3 = this.OooO0OO.get(it4.next());
            if (interfaceC1831il3 != this.OooO0o && (interfaceC1831il3.OooO0OO() instanceof C4445ooO0OO0o) && (c4447ooO0OOO0O0000oo = (c4445ooO0OO0o = (C4445ooO0OO0o) interfaceC1831il3.OooO0OO()).o0000oo()) != null) {
                for (Object obj3 : c4445ooO0OO0o.o00Ooo) {
                    InterfaceC1831il interfaceC1831il4 = this.OooO0OO.get(obj3);
                    if (interfaceC1831il4 != null) {
                        c3243oO00oOO0OooO00o = interfaceC1831il4.OooO00o();
                    } else if (obj3 instanceof InterfaceC1831il) {
                        c3243oO00oOO0OooO00o = ((InterfaceC1831il) obj3).OooO00o();
                    } else {
                        System.out.println("couldn't find reference for " + obj3);
                    }
                    c4447ooO0OOO0O0000oo.OooO0OO(c3243oO00oOO0OooO00o);
                }
                interfaceC1831il3.apply();
            }
        }
        for (Object obj4 : this.OooO0OO.keySet()) {
            InterfaceC1831il interfaceC1831il5 = this.OooO0OO.get(obj4);
            interfaceC1831il5.apply();
            C3243oO00oOO0 c3243oO00oOO0OooO00o3 = interfaceC1831il5.OooO00o();
            if (c3243oO00oOO0OooO00o3 != null && obj4 != null) {
                c3243oO00oOO0OooO00o3.OooOOOO = obj4.toString();
            }
        }
    }

    public C2674o0O0oo OooO0O0(Object obj, OooO0OO oooO0OO) {
        C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(obj);
        if (c3350oO0OooOoOooO0o.OooO0OO() == null || !(c3350oO0OooOoOooO0o.OooO0OO() instanceof C2674o0O0oo)) {
            C2674o0O0oo c2674o0O0oo = new C2674o0O0oo(this);
            c2674o0O0oo.o0000O0O(oooO0OO);
            c3350oO0OooOoOooO0o.o00oO0o(c2674o0O0oo);
        }
        return (C2674o0O0oo) c3350oO0OooOoOooO0o.OooO0OO();
    }

    public void OooO0OO(Object obj) {
        this.OooO0oo.add(obj);
        this.OooOO0 = true;
    }

    public C2348o000oo0o OooO0Oo(Object... objArr) {
        C2348o000oo0o c2348o000oo0o = (C2348o000oo0o) OooOo0(null, EnumC1511OooO0Oo.ALIGN_HORIZONTALLY);
        c2348o000oo0o.o0000(objArr);
        return c2348o000oo0o;
    }

    public C3350oO0OooOo OooO0o(Object obj) {
        InterfaceC1831il interfaceC1831ilOooO0oo = this.OooO0OO.get(obj);
        if (interfaceC1831ilOooO0oo == null) {
            interfaceC1831ilOooO0oo = OooO0oo(obj);
            this.OooO0OO.put(obj, interfaceC1831ilOooO0oo);
            interfaceC1831ilOooO0oo.OooO0O0(obj);
        }
        if (interfaceC1831ilOooO0oo instanceof C3350oO0OooOo) {
            return (C3350oO0OooOo) interfaceC1831ilOooO0oo;
        }
        return null;
    }

    public C2344o000oo OooO0o0(Object... objArr) {
        C2344o000oo c2344o000oo = (C2344o000oo) OooOo0(null, EnumC1511OooO0Oo.ALIGN_VERTICALLY);
        c2344o000oo.o0000(objArr);
        return c2344o000oo;
    }

    public int OooO0oO(Object obj) {
        if (obj instanceof Float) {
            return Math.round(((Float) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public C3350oO0OooOo OooO0oo(Object obj) {
        return new C3350oO0OooOo(this);
    }

    public void OooOO0() {
        for (Object obj : this.OooO0OO.keySet()) {
            C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(obj);
            if (c3350oO0OooOoOooO0o instanceof C3350oO0OooOo) {
                c3350oO0OooOoOooO0o.o0OO00O(obj);
            }
        }
    }

    public InterfaceC3330oO0Oo0o0 OooOO0O() {
        return this.OooO00o;
    }

    public C4141oo00OOo OooOO0o(Object obj, boolean z) {
        C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(obj);
        if (c3350oO0OooOoOooO0o.OooO0OO() == null || !(c3350oO0OooOoOooO0o.OooO0OO() instanceof C4141oo00OOo)) {
            c3350oO0OooOoOooO0o.o00oO0o(z ? new C4141oo00OOo(this, EnumC1511OooO0Oo.VERTICAL_FLOW) : new C4141oo00OOo(this, EnumC1511OooO0Oo.HORIZONTAL_FLOW));
        }
        return (C4141oo00OOo) c3350oO0OooOoOooO0o.OooO0OO();
    }

    public C4141oo00OOo OooOOO() {
        return (C4141oo00OOo) OooOo0(null, EnumC1511OooO0Oo.HORIZONTAL_FLOW);
    }

    @InterfaceC1485da
    public C4700ooo0O0oo OooOOO0(@InterfaceC1485da Object obj, @InterfaceC1485da String str) {
        C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(obj);
        if (c3350oO0OooOoOooO0o.OooO0OO() == null || !(c3350oO0OooOoOooO0o.OooO0OO() instanceof C4700ooo0O0oo)) {
            EnumC1511OooO0Oo enumC1511OooO0Oo = EnumC1511OooO0Oo.GRID;
            if (str.charAt(0) == 'r') {
                enumC1511OooO0Oo = EnumC1511OooO0Oo.ROW;
            } else if (str.charAt(0) == 'c') {
                enumC1511OooO0Oo = EnumC1511OooO0Oo.COLUMN;
            }
            c3350oO0OooOoOooO0o.o00oO0o(new C4700ooo0O0oo(this, enumC1511OooO0Oo));
        }
        return (C4700ooo0O0oo) c3350oO0OooOoOooO0o.OooO0OO();
    }

    public C4141oo00OOo OooOOOO(Object... objArr) {
        C4141oo00OOo c4141oo00OOo = (C4141oo00OOo) OooOo0(null, EnumC1511OooO0Oo.HORIZONTAL_FLOW);
        c4141oo00OOo.o0000(objArr);
        return c4141oo00OOo;
    }

    public ArrayList<String> OooOOOo(String str) {
        if (this.OooO0o0.containsKey(str)) {
            return this.OooO0o0.get(str);
        }
        return null;
    }

    public C4141oo00OOo OooOOo(Object... objArr) {
        C4141oo00OOo c4141oo00OOo = (C4141oo00OOo) OooOo0(null, EnumC1511OooO0Oo.VERTICAL_FLOW);
        c4141oo00OOo.o0000(objArr);
        return c4141oo00OOo;
    }

    public C4141oo00OOo OooOOo0() {
        return (C4141oo00OOo) OooOo0(null, EnumC1511OooO0Oo.VERTICAL_FLOW);
    }

    public C4396oo0oooo0 OooOOoo(Object obj, int i) {
        C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(obj);
        if (c3350oO0OooOoOooO0o.OooO0OO() == null || !(c3350oO0OooOoOooO0o.OooO0OO() instanceof C4396oo0oooo0)) {
            C4396oo0oooo0 c4396oo0oooo0 = new C4396oo0oooo0(this);
            c4396oo0oooo0.OooO0oo(i);
            c4396oo0oooo0.OooO0O0(obj);
            c3350oO0OooOoOooO0o.o00oO0o(c4396oo0oooo0);
        }
        return (C4396oo0oooo0) c3350oO0OooOoOooO0o.OooO0OO();
    }

    public C4396oo0oooo0 OooOo(Object obj) {
        return OooOOoo(obj, 0);
    }

    public C4445ooO0OO0o OooOo0(Object obj, EnumC1511OooO0Oo enumC1511OooO0Oo) {
        C4445ooO0OO0o c4499ooOO00;
        if (obj == null) {
            obj = OooO();
        }
        C4445ooO0OO0o c4141oo00OOo = this.OooO0Oo.get(obj);
        if (c4141oo00OOo == null) {
            switch (enumC1511OooO0Oo) {
                case HORIZONTAL_CHAIN:
                    c4499ooOO00 = new C4499ooOO00(this);
                    c4141oo00OOo = c4499ooOO00;
                    break;
                case VERTICAL_CHAIN:
                    c4499ooOO00 = new YF(this);
                    c4141oo00OOo = c4499ooOO00;
                    break;
                case ALIGN_HORIZONTALLY:
                    c4499ooOO00 = new C2348o000oo0o(this);
                    c4141oo00OOo = c4499ooOO00;
                    break;
                case ALIGN_VERTICALLY:
                    c4499ooOO00 = new C2344o000oo(this);
                    c4141oo00OOo = c4499ooOO00;
                    break;
                case BARRIER:
                    c4499ooOO00 = new C2674o0O0oo(this);
                    c4141oo00OOo = c4499ooOO00;
                    break;
                case LAYER:
                default:
                    c4141oo00OOo = new C4445ooO0OO0o(this, enumC1511OooO0Oo);
                    break;
                case HORIZONTAL_FLOW:
                case VERTICAL_FLOW:
                    c4141oo00OOo = new C4141oo00OOo(this, enumC1511OooO0Oo);
                    break;
                case GRID:
                case ROW:
                case COLUMN:
                    c4141oo00OOo = new C4700ooo0O0oo(this, enumC1511OooO0Oo);
                    break;
            }
            c4141oo00OOo.OooO0O0(obj);
            this.OooO0Oo.put(obj, c4141oo00OOo);
        }
        return c4141oo00OOo;
    }

    public C1510dv OooOo00(C3524oOO0oO0 c3524oOO0oO0) {
        return Oooo00o(c3524oOO0oO0);
    }

    public C4499ooOO00 OooOo0O() {
        return (C4499ooOO00) OooOo0(null, EnumC1511OooO0Oo.HORIZONTAL_CHAIN);
    }

    public C4499ooOO00 OooOo0o(Object... objArr) {
        C4499ooOO00 c4499ooOO00 = (C4499ooOO00) OooOo0(null, EnumC1511OooO0Oo.HORIZONTAL_CHAIN);
        c4499ooOO00.o0000(objArr);
        return c4499ooOO00;
    }

    @Deprecated
    public boolean OooOoO() {
        return this.OooO0O0;
    }

    public boolean OooOoO0(C3243oO00oOO0 c3243oO00oOO0) {
        if (this.OooOO0) {
            this.OooO.clear();
            Iterator<Object> it = this.OooO0oo.iterator();
            while (it.hasNext()) {
                C3243oO00oOO0 c3243oO00oOO0OooO00o = this.OooO0OO.get(it.next()).OooO00o();
                if (c3243oO00oOO0OooO00o != null) {
                    this.OooO.add(c3243oO00oOO0OooO00o);
                }
            }
            this.OooOO0 = false;
        }
        return this.OooO.contains(c3243oO00oOO0);
    }

    public boolean OooOoOO() {
        return !this.OooO0O0;
    }

    public InterfaceC1831il OooOoo(Object obj) {
        return this.OooO0OO.get(obj);
    }

    public void OooOoo0(Object obj, Object obj2) {
        C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(obj);
        if (c3350oO0OooOoOooO0o != null) {
            c3350oO0OooOoOooO0o.o0OO00O(obj2);
        }
    }

    public void OooOooO() {
        Iterator<Object> it = this.OooO0OO.keySet().iterator();
        while (it.hasNext()) {
            this.OooO0OO.get(it.next()).OooO00o().o0000oo();
        }
        this.OooO0OO.clear();
        this.OooO0OO.put(OooOOOO, this.OooO0o);
        this.OooO0Oo.clear();
        this.OooO0o0.clear();
        this.OooO0oo.clear();
        this.OooOO0 = true;
    }

    public boolean OooOooo(int i) {
        return this.OooO0o.Oooo00O().OooOO0O(i);
    }

    public C1510dv Oooo(C3524oOO0oO0 c3524oOO0oO0) {
        return Oooo0o0(c3524oOO0oO0);
    }

    @Deprecated
    public void Oooo0(boolean z) {
        this.OooO0O0 = z;
    }

    public boolean Oooo000(int i) {
        return this.OooO0o.OoooOo0().OooOO0O(i);
    }

    public void Oooo00O(InterfaceC3330oO0Oo0o0 interfaceC3330oO0Oo0o0) {
        this.OooO00o = interfaceC3330oO0Oo0o0;
    }

    public C1510dv Oooo00o(C3524oOO0oO0 c3524oOO0oO0) {
        this.OooO0o.o00oO0O(c3524oOO0oO0);
        return this;
    }

    public void Oooo0O0(boolean z) {
        this.OooO0O0 = !z;
    }

    public void Oooo0OO(String str, String str2) {
        ArrayList<String> arrayList;
        C3350oO0OooOo c3350oO0OooOoOooO0o = OooO0o(str);
        if (c3350oO0OooOoOooO0o instanceof C3350oO0OooOo) {
            c3350oO0OooOoOooO0o.o0ooOoO(str2);
            if (this.OooO0o0.containsKey(str2)) {
                arrayList = this.OooO0o0.get(str2);
            } else {
                arrayList = new ArrayList<>();
                this.OooO0o0.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    public YF Oooo0o() {
        return (YF) OooOo0(null, EnumC1511OooO0Oo.VERTICAL_CHAIN);
    }

    public C1510dv Oooo0o0(C3524oOO0oO0 c3524oOO0oO0) {
        this.OooO0o.oo0o0Oo(c3524oOO0oO0);
        return this;
    }

    public YF Oooo0oO(Object... objArr) {
        YF yf = (YF) OooOo0(null, EnumC1511OooO0Oo.VERTICAL_CHAIN);
        yf.o0000(objArr);
        return yf;
    }

    public C4396oo0oooo0 Oooo0oo(Object obj) {
        return OooOOoo(obj, 1);
    }
}
