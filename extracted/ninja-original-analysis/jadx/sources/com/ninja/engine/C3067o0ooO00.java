package com.ninja.engine;

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: com.ninja.engine.o0ooO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@IgnoreJRERequirement
public final class C3067o0ooO00 extends AbstractC3380oO0o0o0O {

    @InterfaceC1993ka
    public static final C3067o0ooO00 OooO00o = new C3067o0ooO00();

    @InterfaceC1993ka
    public static final OooO00o OooO0O0 = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.o0ooO00$OooO00o */
    public static final class OooO00o extends ClassValue<InterfaceC4234oo0OO00<? super Throwable, ? extends Throwable>> {
        @Override // java.lang.ClassValue
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public InterfaceC4234oo0OO00<Throwable, Throwable> computeValue(@InterfaceC0687Ja Class<?> cls) {
            if (cls != null) {
                return C3836oOoOOO0.OooO0O0(cls);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<out kotlin.Throwable>");
        }
    }

    @Override // com.ninja.engine.AbstractC3380oO0o0o0O
    @InterfaceC1993ka
    public InterfaceC4234oo0OO00<Throwable, Throwable> OooO00o(@InterfaceC1993ka Class<? extends Throwable> cls) {
        return (InterfaceC4234oo0OO00) OooO0O0.get(cls);
    }
}
