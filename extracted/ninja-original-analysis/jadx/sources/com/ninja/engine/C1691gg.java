package com.ninja.engine;

import java.lang.reflect.Method;
import java.util.List;
import java.util.regex.MatchResult;

/* JADX INFO: renamed from: com.ninja.engine.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public class C1691gg {

    /* JADX INFO: renamed from: com.ninja.engine.gg$OooO00o */
    @InterfaceC1585eu({"SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations$ReflectThrowable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    public static final class OooO00o {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public static final Method OooO0O0;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public static final Method OooO0OO;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            C4897ooooo0.OooOOO0(methods);
            int length = methods.length;
            int i = 0;
            while (true) {
                method = null;
                if (i >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i];
                if (C4897ooooo0.OooO0oO(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C4897ooooo0.OooOOOO(parameterTypes, "getParameterTypes(...)");
                    if (C4897ooooo0.OooO0oO(C2585o0O000o.oOooO0Oo(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i++;
            }
            OooO0O0 = method2;
            for (Method method3 : methods) {
                if (C4897ooooo0.OooO0oO(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            OooO0OO = method;
        }
    }

    public void OooO00o(@InterfaceC1993ka Throwable th, @InterfaceC1993ka Throwable th2) {
        C4897ooooo0.OooOOOo(th, "cause");
        C4897ooooo0.OooOOOo(th2, "exception");
        Method method = OooO00o.OooO0O0;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    @InterfaceC1993ka
    public AbstractC5369vk OooO0O0() {
        return new C3922oOoo0OOo();
    }

    @InterfaceC0687Ja
    public C1519e1 OooO0OO(@InterfaceC1993ka MatchResult matchResult, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(matchResult, "matchResult");
        C4897ooooo0.OooOOOo(str, "name");
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }

    @InterfaceC1993ka
    public List<Throwable> OooO0Oo(@InterfaceC1993ka Throwable th) {
        Object objInvoke;
        List<Throwable> listOooOo00;
        C4897ooooo0.OooOOOo(th, "exception");
        Method method = OooO00o.OooO0OO;
        return (method == null || (objInvoke = method.invoke(th, null)) == null || (listOooOo00 = C2602o0O000o0.OooOo00((Throwable[]) objInvoke)) == null) ? C3114o0oooOoO.Oooo00o() : listOooOo00;
    }
}
