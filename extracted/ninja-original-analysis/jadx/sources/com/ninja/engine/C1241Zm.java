package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.Zm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
@InterfaceC4818oooOoo0O
public final class C1241Zm<T> implements Serializable {

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);

    @InterfaceC0687Ja
    public final Object OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.Zm$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC4821oooOooO0(name = "failure")
        @InterfaceC4629ooOoO0
        public final <T> Object OooO00o(Throwable th) {
            C4897ooooo0.OooOOOo(th, "exception");
            return C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }

        @InterfaceC4821oooOooO0(name = "success")
        @InterfaceC4629ooOoO0
        public final <T> Object OooO0O0(T t) {
            return C1241Zm.OooO0O0(t);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Zm$OooO0O0 */
    public static final class OooO0O0 implements Serializable {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final Throwable OooOOoo;

        public OooO0O0(@InterfaceC1993ka Throwable th) {
            C4897ooooo0.OooOOOo(th, "exception");
            this.OooOOoo = th;
        }

        public boolean equals(@InterfaceC0687Ja Object obj) {
            return (obj instanceof OooO0O0) && C4897ooooo0.OooO0oO(this.OooOOoo, ((OooO0O0) obj).OooOOoo);
        }

        public int hashCode() {
            return this.OooOOoo.hashCode();
        }

        @InterfaceC1993ka
        public String toString() {
            return "Failure(" + this.OooOOoo + ')';
        }
    }

    @InterfaceC5299ui
    public /* synthetic */ C1241Zm(Object obj) {
        this.OooOOoo = obj;
    }

    public static final boolean OooO(Object obj) {
        return obj instanceof OooO0O0;
    }

    public static final /* synthetic */ C1241Zm OooO00o(Object obj) {
        return new C1241Zm(obj);
    }

    public static boolean OooO0OO(Object obj, Object obj2) {
        return (obj2 instanceof C1241Zm) && C4897ooooo0.OooO0oO(obj, ((C1241Zm) obj2).OooOO0o());
    }

    public static final boolean OooO0Oo(Object obj, Object obj2) {
        return C4897ooooo0.OooO0oO(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4629ooOoO0
    public static final T OooO0o(Object obj) {
        if (OooO(obj)) {
            return null;
        }
        return obj;
    }

    @InterfaceC0687Ja
    public static final Throwable OooO0o0(Object obj) {
        if (obj instanceof OooO0O0) {
            return ((OooO0O0) obj).OooOOoo;
        }
        return null;
    }

    public static int OooO0oo(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean OooOO0(Object obj) {
        return !(obj instanceof OooO0O0);
    }

    @InterfaceC1993ka
    public static String OooOO0O(Object obj) {
        if (obj instanceof OooO0O0) {
            return ((OooO0O0) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public final /* synthetic */ Object OooOO0o() {
        return this.OooOOoo;
    }

    public boolean equals(Object obj) {
        return OooO0OO(this.OooOOoo, obj);
    }

    public int hashCode() {
        return OooO0oo(this.OooOOoo);
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOO0O(this.OooOOoo);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <T> Object OooO0O0(@InterfaceC0687Ja Object obj) {
        return obj;
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO0oO() {
    }
}
