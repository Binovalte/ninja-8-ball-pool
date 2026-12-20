package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oOOoo0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3741oOOoo0oo {

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo0oo$OooO00o */
    @InterfaceC1300am(34)
    public static class OooO00o {
        @InterfaceC1485da
        @InterfaceC3578oOOO0o0
        public static Set<int[]> OooO00o() {
            return OooO0O0.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOoo0oo$OooO0O0 */
    public static class OooO0O0 {
        @InterfaceC1485da
        @SuppressLint({"BanUncheckedReflection"})
        public static Set<int[]> OooO00o() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (objInvoke == null) {
                    return Collections.emptySet();
                }
                Set<int[]> set = (Set) objInvoke;
                Iterator<int[]> it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.emptySet();
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.emptySet();
            }
        }
    }

    @InterfaceC1485da
    public static Set<int[]> OooO00o() {
        return Build.VERSION.SDK_INT >= 34 ? OooO00o.OooO00o() : OooO0O0.OooO00o();
    }
}
