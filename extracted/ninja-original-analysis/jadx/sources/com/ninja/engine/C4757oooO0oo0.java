package com.ninja.engine;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oooO0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4757oooO0oo0 extends C3548oOO0ooOo {

    /* JADX INFO: renamed from: com.ninja.engine.oooO0oo0$OooO00o */
    public class OooO00o implements C3548oOO0ooOo.OooO0OO {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO00o(Context context, String str) {
            this.OooO00o = context;
            this.OooO0O0 = str;
        }

        @Override // com.ninja.engine.C3548oOO0ooOo.OooO0OO
        public File OooO00o() {
            File cacheDir = this.OooO00o.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.OooO0O0 != null ? new File(cacheDir, this.OooO0O0) : cacheDir;
        }
    }

    public C4757oooO0oo0(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C4757oooO0oo0(Context context, long j) {
        this(context, "image_manager_disk_cache", j);
    }

    public C4757oooO0oo0(Context context, String str, long j) {
        super(new OooO00o(context, str), j);
    }
}
