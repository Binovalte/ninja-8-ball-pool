package com.bumptech.glide.integration.webp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.OooO0O0;
import com.ninja.engine.C2386o00O0o;
import com.ninja.engine.C2723o0OOO0oO;
import com.ninja.engine.C2825o0OoOOO0;
import com.ninja.engine.C2829o0OoOOo0;
import com.ninja.engine.C2842o0OoOoo0;
import com.ninja.engine.C3147oI;
import com.ninja.engine.C4953pI;
import com.ninja.engine.C5016qI;
import com.ninja.engine.C5302ul;
import com.ninja.engine.C5633zv;
import com.ninja.engine.Cv;
import com.ninja.engine.InterfaceC2573o00oooOO;
import com.ninja.engine.InterfaceC2734o0OOOo0;
import com.ninja.engine.InterfaceC4323oo0o0OoO;
import com.ninja.engine.Iv;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class WebpGlideModule implements InterfaceC4323oo0o0OoO {
    @Override // com.ninja.engine.InterfaceC4323oo0o0OoO, com.ninja.engine.InterfaceC2545o00oo00O
    public void OooO00o(Context context, OooO0O0 oooO0O0) {
    }

    @Override // com.ninja.engine.InterfaceC4323oo0o0OoO, com.ninja.engine.InterfaceC5244tl
    public void OooO0O0(Context context, com.bumptech.glide.OooO00o oooO00o, C5302ul c5302ul) {
        Resources resources = context.getResources();
        InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0OooO0oo = oooO00o.OooO0oo();
        InterfaceC2573o00oooOO interfaceC2573o00oooOOOooO0oO = oooO00o.OooO0oO();
        C3147oI c3147oI = new C3147oI(c5302ul.OooO0oO(), resources.getDisplayMetrics(), interfaceC2734o0OOOo0OooO0oo, interfaceC2573o00oooOOOooO0oO);
        C2386o00O0o c2386o00O0o = new C2386o00O0o(interfaceC2573o00oooOOOooO0oO, interfaceC2734o0OOOo0OooO0oo);
        C2829o0OoOOo0 c2829o0OoOOo0 = new C2829o0OoOOo0(c3147oI);
        Cv cv = new Cv(c3147oI, interfaceC2573o00oooOOOooO0oO);
        C2842o0OoOoo0 c2842o0OoOoo0 = new C2842o0OoOoo0(context, interfaceC2573o00oooOOOooO0oO, interfaceC2734o0OOOo0OooO0oo);
        c5302ul.OooOOoo(C5302ul.OooOOO0, ByteBuffer.class, Bitmap.class, c2829o0OoOOo0).OooOOoo(C5302ul.OooOOO0, InputStream.class, Bitmap.class, cv).OooOOoo(C5302ul.OooOOO, ByteBuffer.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, c2829o0OoOOo0)).OooOOoo(C5302ul.OooOOO, InputStream.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, cv)).OooOOoo(C5302ul.OooOOO0, ByteBuffer.class, Bitmap.class, new C2825o0OoOOO0(c2386o00O0o)).OooOOoo(C5302ul.OooOOO0, InputStream.class, Bitmap.class, new C5633zv(c2386o00O0o)).OooOOo(ByteBuffer.class, C4953pI.class, c2842o0OoOoo0).OooOOo(InputStream.class, C4953pI.class, new Iv(c2842o0OoOoo0, interfaceC2573o00oooOOOooO0oO)).OooOOOo(C4953pI.class, new C5016qI());
    }
}
