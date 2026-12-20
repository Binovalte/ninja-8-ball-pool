package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0o00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2898o0o00o00<T> extends InterfaceC3787oOo00OOO<T> {

    /* JADX INFO: renamed from: com.ninja.engine.o0o00o00$OooO00o */
    public static final class OooO00o {
        public static /* synthetic */ boolean OooO00o(InterfaceC2898o0o00o00 interfaceC2898o0o00o00, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return interfaceC2898o0o00o00.OooO0OO(th);
        }

        public static /* synthetic */ Object OooO0O0(InterfaceC2898o0o00o00 interfaceC2898o0o00o00, Object obj, Object obj2, int i, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i & 2) != 0) {
                obj2 = null;
            }
            return interfaceC2898o0o00o00.OooOOOo(obj, obj2);
        }
    }

    boolean OooO0OO(@InterfaceC0687Ja Throwable th);

    boolean OooO0o0();

    void OooOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00);

    boolean OooOOO0();

    @InterfaceC4717oooO0000
    @InterfaceC0687Ja
    Object OooOOOo(T t, @InterfaceC0687Ja Object obj);

    @InterfaceC4717oooO0000
    @InterfaceC0687Ja
    Object Oooo0(T t, @InterfaceC0687Ja Object obj, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00);

    @InterfaceC4717oooO0000
    @InterfaceC0687Ja
    Object Oooo0o(@InterfaceC1993ka Throwable th);

    @InterfaceC4717oooO0000
    void OoooO();

    @InterfaceC3872oOoOo0O
    void OoooO0(T t, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00);

    @InterfaceC3872oOoOo0O
    void Oooooo0(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, T t);

    boolean isCancelled();

    @InterfaceC3872oOoOo0O
    void o00O0O(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, @InterfaceC1993ka Throwable th);

    @InterfaceC4717oooO0000
    void o00oO0O(@InterfaceC1993ka Object obj);
}
