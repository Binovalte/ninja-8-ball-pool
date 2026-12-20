package com.ninja.engine;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: com.ninja.engine.oooO0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4742oooO0OoO extends C4738oooO0OOO {

    /* JADX INFO: renamed from: com.ninja.engine.oooO0OoO$OooO00o */
    @InterfaceC1585eu({"SMAP\nJDK8PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK8PlatformImplementations.kt\nkotlin/internal/jdk8/JDK8PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    public static final class OooO00o {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public static final Integer OooO0O0;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            OooO0O0 = num2;
        }
    }

    @Override // com.ninja.engine.C1691gg
    @InterfaceC1993ka
    public AbstractC5369vk OooO0O0() {
        return OooO0o0(34) ? new C1999kg() : super.OooO0O0();
    }

    @Override // com.ninja.engine.C1691gg
    @InterfaceC0687Ja
    public C1519e1 OooO0OO(@InterfaceC1993ka MatchResult matchResult, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(matchResult, "matchResult");
        C4897ooooo0.OooOOOo(str, "name");
        Matcher matcher = matchResult instanceof Matcher ? (Matcher) matchResult : null;
        if (matcher == null) {
            throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
        }
        C4661ooOoOoo c4661ooOoOoo = new C4661ooOoOoo(matcher.start(str), matcher.end(str) - 1);
        if (c4661ooOoOoo.OooO0O0().intValue() < 0) {
            return null;
        }
        String strGroup = matcher.group(str);
        C4897ooooo0.OooOOOO(strGroup, "group(...)");
        return new C1519e1(strGroup, c4661ooOoOoo);
    }

    public final boolean OooO0o0(int i) {
        Integer num = OooO00o.OooO0O0;
        return num == null || num.intValue() >= i;
    }
}
