package com.ninja.engine;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOoOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C3887oOoOoOo extends C3548oOO0ooOo {

    /* JADX INFO: renamed from: com.ninja.engine.oOoOoOo$OooO00o */
    public class OooO00o implements C3548oOO0ooOo.OooO0OO {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO00o(Context context, String str) {
            this.OooO00o = context;
            this.OooO0O0 = str;
        }

        @Override // com.ninja.engine.C3548oOO0ooOo.OooO0OO
        public File OooO00o() {
            File externalCacheDir = this.OooO00o.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.OooO0O0 != null ? new File(externalCacheDir, this.OooO0O0) : externalCacheDir;
        }
    }

    public C3887oOoOoOo(Context context) {
        this(context, "image_manager_disk_cache", InterfaceC3538oOO0oo0.OooO00o.OooO00o);
    }

    public C3887oOoOoOo(Context context, int i) {
        this(context, "image_manager_disk_cache", i);
    }

    public C3887oOoOoOo(Context context, String str, int i) {
        super(new OooO00o(context, str), i);
    }
}
