package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
public final class C2969o0oOo0<T> {

    @InterfaceC1993ka
    public static final OooO0O0 OooO0O0 = new OooO0O0(null);

    @InterfaceC1993ka
    public static final OooO0OO OooO0OO = new OooO0OO();

    @InterfaceC0687Ja
    public final Object OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0$OooO00o */
    public static final class OooO00o extends OooO0OO {

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Throwable OooO00o;

        public OooO00o(@InterfaceC0687Ja Throwable th) {
            this.OooO00o = th;
        }

        public boolean equals(@InterfaceC0687Ja Object obj) {
            return (obj instanceof OooO00o) && C4897ooooo0.OooO0oO(this.OooO00o, ((OooO00o) obj).OooO00o);
        }

        public int hashCode() {
            Throwable th = this.OooO00o;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // com.ninja.engine.C2969o0oOo0.OooO0OO
        @InterfaceC1993ka
        public String toString() {
            return "Closed(" + this.OooO00o + ')';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0$OooO0O0 */
    @InterfaceC4717oooO0000
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        @InterfaceC1993ka
        @InterfaceC4717oooO0000
        public final <E> Object OooO00o(@InterfaceC0687Ja Throwable th) {
            return C2969o0oOo0.OooO0OO(new OooO00o(th));
        }

        @InterfaceC1993ka
        @InterfaceC4717oooO0000
        public final <E> Object OooO0O0() {
            return C2969o0oOo0.OooO0OO(C2969o0oOo0.OooO0OO);
        }

        @InterfaceC1993ka
        @InterfaceC4717oooO0000
        public final <E> Object OooO0OO(E e) {
            return C2969o0oOo0.OooO0OO(e);
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOo0$OooO0OO */
    public static class OooO0OO {
        @InterfaceC1993ka
        public String toString() {
            return "Failed";
        }
    }

    @InterfaceC5299ui
    public /* synthetic */ C2969o0oOo0(Object obj) {
        this.OooO00o = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T OooO(Object obj) throws Throwable {
        Throwable th;
        if (!(obj instanceof OooO0OO)) {
            return obj;
        }
        if ((obj instanceof OooO00o) && (th = ((OooO00o) obj).OooO00o) != null) {
            throw th;
        }
        throw new IllegalStateException(("Trying to call 'getOrThrow' on a failed channel result: " + obj).toString());
    }

    public static final /* synthetic */ C2969o0oOo0 OooO0O0(Object obj) {
        return new C2969o0oOo0(obj);
    }

    public static boolean OooO0Oo(Object obj, Object obj2) {
        return (obj2 instanceof C2969o0oOo0) && C4897ooooo0.OooO0oO(obj, ((C2969o0oOo0) obj2).OooOOOO());
    }

    @InterfaceC0687Ja
    public static final Throwable OooO0o(Object obj) {
        OooO00o oooO00o = obj instanceof OooO00o ? (OooO00o) obj : null;
        if (oooO00o != null) {
            return oooO00o.OooO00o;
        }
        return null;
    }

    public static final boolean OooO0o0(Object obj, Object obj2) {
        return C4897ooooo0.OooO0oO(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    public static final T OooO0oo(Object obj) {
        if (obj instanceof OooO0OO) {
            return null;
        }
        return obj;
    }

    public static int OooOO0(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean OooOO0O(Object obj) {
        return obj instanceof OooO00o;
    }

    public static final boolean OooOO0o(Object obj) {
        return obj instanceof OooO0OO;
    }

    @InterfaceC1993ka
    public static String OooOOO(Object obj) {
        if (obj instanceof OooO00o) {
            return ((OooO00o) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public static final boolean OooOOO0(Object obj) {
        return !(obj instanceof OooO0OO);
    }

    public final /* synthetic */ Object OooOOOO() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        return OooO0Oo(this.OooO00o, obj);
    }

    public int hashCode() {
        return OooOO0(this.OooO00o);
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOOO(this.OooO00o);
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static <T> Object OooO0OO(@InterfaceC0687Ja Object obj) {
        return obj;
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooO0oO() {
    }
}
