package com.ninja.engine;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5234tb extends PB<Object> {
    public static final QB OooO0O0 = new OooO00o();
    public final C4386oo0ooo0 OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.tb$OooO00o */
    public static class OooO00o implements QB {
        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            if (c1391cC.OooO0o() == Object.class) {
                return new C5234tb(c4386oo0ooo0);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.tb$OooO0O0 */
    public static /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC4806oooOoO0O.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC4806oooOoO0O.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C5234tb(C4386oo0ooo0 c4386oo0ooo0) {
        this.OooO00o = c4386oo0ooo0;
    }

    @Override // com.ninja.engine.PB
    public void OooO(C4811oooOoOOo c4811oooOoOOo, Object obj) throws IOException {
        if (obj == null) {
            c4811oooOoOOo.OooOoOO();
            return;
        }
        PB pbOooOOo0 = this.OooO00o.OooOOo0(obj.getClass());
        if (!(pbOooOOo0 instanceof C5234tb)) {
            pbOooOOo0.OooO(c4811oooOoOOo, obj);
        } else {
            c4811oooOoOOo.OooO0Oo();
            c4811oooOoOOo.OooOO0();
        }
    }

    @Override // com.ninja.engine.PB
    public Object OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        switch (OooO0O0.OooO00o[c4797oooOOoo.OooooOo().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c4797oooOOoo.OooO00o();
                while (c4797oooOOoo.OooOOO0()) {
                    arrayList.add(OooO0o0(c4797oooOOoo));
                }
                c4797oooOOoo.OooO0oo();
                return arrayList;
            case 2:
                C2779o0Oo00O c2779o0Oo00O = new C2779o0Oo00O();
                c4797oooOOoo.OooO0O0();
                while (c4797oooOOoo.OooOOO0()) {
                    c2779o0Oo00O.put(c4797oooOOoo.OoooO0O(), OooO0o0(c4797oooOOoo));
                }
                c4797oooOOoo.OooOO0();
                return c2779o0Oo00O;
            case 3:
                return c4797oooOOoo.OoooOo0();
            case 4:
                return Double.valueOf(c4797oooOOoo.OooOoo0());
            case 5:
                return Boolean.valueOf(c4797oooOOoo.OooOoOO());
            case 6:
                c4797oooOOoo.o000oOoO();
                return null;
            default:
                throw new IllegalStateException();
        }
    }
}
