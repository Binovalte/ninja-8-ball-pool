package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.net.URL;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4329oo0o0o0o extends ComponentCallbacks2C1054Sl {
    public C4329oo0o0o0o(@InterfaceC1485da com.bumptech.glide.OooO00o oooO00o, @InterfaceC1485da O00ooooO o00ooooO, @InterfaceC1485da InterfaceC1104Ul interfaceC1104Ul, @InterfaceC1485da Context context) {
        super(oooO00o, o00ooooO, interfaceC1104Ul, context);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    public void Ooooo0o(@InterfaceC1485da C1133Vl c1133Vl) {
        if (!(c1133Vl instanceof C4326oo0o0o0)) {
            c1133Vl = new C4326oo0o0o0().OooOO0(c1133Vl);
        }
        super.Ooooo0o(c1133Vl);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooooo, reason: merged with bridge method [inline-methods] */
    public C4329oo0o0o0o OooO00o(InterfaceC1008Rl<Object> interfaceC1008Rl) {
        return (C4329oo0o0o0o) super.OooO00o(interfaceC1008Rl);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooooO, reason: merged with bridge method [inline-methods] */
    public synchronized C4329oo0o0o0o OooOo0O(@InterfaceC1485da C1133Vl c1133Vl) {
        return (C4329oo0o0o0o) super.OooOo0O(c1133Vl);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Ooooooo, reason: merged with bridge method [inline-methods] */
    public <ResourceType> C4328oo0o0o0O<ResourceType> OooOo0o(@InterfaceC1485da Class<ResourceType> cls) {
        return new C4328oo0o0o0O<>(this.OooOOoo, this, cls, this.OooOo00);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00O0O, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<File> OooOoO() {
        return (C4328oo0o0o0O) super.OooOoO();
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00Oo0, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<C4304oo0o00O0> OooOoOO() {
        return (C4328oo0o0o0O) super.OooOoOO();
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00Ooo, reason: merged with bridge method [inline-methods] */
    public synchronized C4329oo0o0o0o OooOooO() {
        return (C4329oo0o0o0o) super.OooOooO();
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00o0O, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<File> Oooo000(@InterfaceC0711Ka Object obj) {
        return (C4328oo0o0o0O) super.Oooo000(obj);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00oO0O, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooO0Oo(@InterfaceC0711Ka Uri uri) {
        return (C4328oo0o0o0O) super.OooO0Oo(uri);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00oO0o, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooO0oO(@InterfaceC0711Ka Drawable drawable) {
        return (C4328oo0o0o0O) super.OooO0oO(drawable);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00ooo, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<File> Oooo00O() {
        return (C4328oo0o0o0O) super.Oooo00O();
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OO00O, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooO0o0(@InterfaceC0711Ka byte[] bArr) {
        return (C4328oo0o0o0O) super.OooO0o0(bArr);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OOO0o, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooOo0(@InterfaceC0711Ka String str) {
        return (C4328oo0o0o0O) super.OooOo0(str);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @Deprecated
    /* JADX INFO: renamed from: o0Oo0oo, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooO0OO(@InterfaceC0711Ka URL url) {
        return (C4328oo0o0o0O) super.OooO0OO(url);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OoOo0, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Bitmap> OooOo() {
        return (C4328oo0o0o0O) super.OooOo();
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0ooOO0, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooO0o(@InterfaceC0711Ka File file) {
        return (C4328oo0o0o0O) super.OooO0o(file);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0ooOOo, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooOOOo(@InterfaceC0598Gk @InterfaceC3612oOOOo00 @InterfaceC0711Ka Integer num) {
        return (C4328oo0o0o0O) super.OooOOOo(num);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0ooOoO, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooOOO(@InterfaceC0711Ka Object obj) {
        return (C4328oo0o0o0O) super.OooOOO(obj);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: oo000o, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooO(@InterfaceC0711Ka Bitmap bitmap) {
        return (C4328oo0o0o0O) super.OooO(bitmap);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC1485da
    /* JADX INFO: renamed from: oo0o0Oo, reason: merged with bridge method [inline-methods] */
    public synchronized C4329oo0o0o0o OoooOoo(@InterfaceC1485da C1133Vl c1133Vl) {
        return (C4329oo0o0o0o) super.OoooOoo(c1133Vl);
    }

    @Override // com.ninja.engine.ComponentCallbacks2C1054Sl
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: ooOO, reason: merged with bridge method [inline-methods] */
    public C4328oo0o0o0O<Drawable> OooOoO0() {
        return (C4328oo0o0o0O) super.OooOoO0();
    }
}
