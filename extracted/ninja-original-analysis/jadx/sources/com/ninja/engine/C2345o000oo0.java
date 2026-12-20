package com.ninja.engine;

import android.annotation.SuppressLint;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import sun.misc.Signal;
import sun.misc.SignalHandler;

/* JADX INFO: renamed from: com.ninja.engine.o000oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"all"})
@IgnoreJRERequirement
public final class C2345o000oo0 {

    @InterfaceC1993ka
    public static final C2345o000oo0 OooO00o = new C2345o000oo0();
    public static final boolean OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o000oo0$OooO00o */
    public static final class OooO00o implements ClassFileTransformer {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        @InterfaceC0687Ja
        public byte[] OooO00o(@InterfaceC1993ka ClassLoader classLoader, @InterfaceC1993ka String str, @InterfaceC0687Ja Class<?> cls, @InterfaceC1993ka ProtectionDomain protectionDomain, @InterfaceC0687Ja byte[] bArr) {
            if (!C4897ooooo0.OooO0oO(str, "kotlin/coroutines/jvm/internal/DebugProbesKt")) {
                return null;
            }
            C2343o000oOoo.OooO00o.OooO0O0(true);
            return C2846o0Ooo00.OooOOOo(classLoader.getResourceAsStream("DebugProbesKt.bin"));
        }
    }

    static {
        Object objOooO0O0;
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            String property = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            objOooO0O0 = C1241Zm.OooO0O0(property != null ? Boolean.valueOf(Boolean.parseBoolean(property)) : null);
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        Boolean bool = (Boolean) (C1241Zm.OooO(objOooO0O0) ? null : objOooO0O0);
        OooO0O0 = bool != null ? bool.booleanValue() : C3446oO0oooOO.OooO00o.OooOo0();
    }

    public static final void OooO0OO(Signal signal) {
        C3446oO0oooOO c3446oO0oooOO = C3446oO0oooOO.OooO00o;
        if (c3446oO0oooOO.OooOoO()) {
            c3446oO0oooOO.OooO0o(System.out);
        } else {
            System.out.println((Object) "Cannot perform coroutines dump, debug probes are disabled");
        }
    }

    @InterfaceC4832oooo000O
    public static final void OooO0Oo(@InterfaceC0687Ja String str, @InterfaceC1993ka Instrumentation instrumentation) {
        C2343o000oOoo.OooO00o.OooO0O0(true);
        instrumentation.addTransformer(OooO00o.OooO00o);
        C3446oO0oooOO c3446oO0oooOO = C3446oO0oooOO.OooO00o;
        c3446oO0oooOO.Oooo0OO(OooO0O0);
        c3446oO0oooOO.OooOo();
        OooO00o.OooO0O0();
    }

    public final void OooO0O0() {
        try {
            Signal.handle(new Signal("TRAP"), new SignalHandler() { // from class: com.ninja.engine.o000oo00
                public final void OooO00o(Signal signal) {
                    C2345o000oo0.OooO0OO(signal);
                }
            });
        } catch (Throwable unused) {
        }
    }
}
