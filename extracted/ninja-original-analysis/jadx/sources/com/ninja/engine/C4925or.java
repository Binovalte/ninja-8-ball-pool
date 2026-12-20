package com.ninja.engine;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.ninja.engine.or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C4925or {

    /* JADX INFO: renamed from: com.ninja.engine.or$OooO00o */
    @Deprecated
    public static final class OooO00o {
        public static OooO00o OooO0O0;
        public final C0139OooO00o OooO00o = new C0139OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.or$OooO00o$OooO00o, reason: collision with other inner class name */
        public static class C0139OooO00o {
            public void OooO00o(@InterfaceC1485da SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        @Deprecated
        public static OooO00o OooO0O0() {
            if (OooO0O0 == null) {
                OooO0O0 = new OooO00o();
            }
            return OooO0O0;
        }

        @Deprecated
        public void OooO00o(@InterfaceC1485da SharedPreferences.Editor editor) {
            this.OooO00o.OooO00o(editor);
        }
    }
}
