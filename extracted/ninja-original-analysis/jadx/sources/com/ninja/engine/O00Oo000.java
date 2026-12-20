package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public class O00Oo000 {

    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[O00Oo0O0.values().length];
            try {
                iArr[O00Oo0O0.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O00Oo0O0.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O00Oo0O0.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            OooO00o = iArr;
        }
    }

    @InterfaceC1993ka
    public static <T> O00O0O0<T> OooO00o(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "initializer");
        return new C1718gx(interfaceC4236oo0OO00o, null, 2, null);
    }

    @InterfaceC1993ka
    public static final <T> O00O0O0<T> OooO0O0(@InterfaceC1993ka O00Oo0O0 o00Oo0O0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(o00Oo0O0, "mode");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "initializer");
        int i = OooO00o.OooO00o[o00Oo0O0.ordinal()];
        if (i == 1) {
            return new C1718gx(interfaceC4236oo0OO00o, null, 2, null);
        }
        if (i == 2) {
            return new Cdo(interfaceC4236oo0OO00o);
        }
        if (i == 3) {
            return new C5216tE(interfaceC4236oo0OO00o);
        }
        throw new Y9();
    }

    @InterfaceC1993ka
    public static final <T> O00O0O0<T> OooO0OO(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "initializer");
        return new C1718gx(interfaceC4236oo0OO00o, obj);
    }
}
