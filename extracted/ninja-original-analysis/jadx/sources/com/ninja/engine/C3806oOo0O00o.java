package com.ninja.engine;

import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: renamed from: com.ninja.engine.oOo0O00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3806oOo0O00o<E extends Enum<E>> implements Serializable {
    public static final long OooOo0 = 0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);

    @InterfaceC1993ka
    public final Class<E> OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.oOo0O00o$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C3806oOo0O00o(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "entries");
        Class<E> cls = (Class<E>) eArr.getClass().getComponentType();
        C4897ooooo0.OooOOO0(cls);
        this.OooOOoo = cls;
    }

    public final Object OooO00o() {
        E[] enumConstants = this.OooOOoo.getEnumConstants();
        C4897ooooo0.OooOOOO(enumConstants, "getEnumConstants(...)");
        return C3805oOo0O00O.OooO0OO(enumConstants);
    }
}
