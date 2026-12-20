package com.ninja.engine;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ninja.engine.Sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacks2C1054Sl implements ComponentCallbacks2, InterfaceC2873o0o00000, K6<C0783Ml<Drawable>> {
    public static final C1133Vl OooOooo = C1133Vl.o0000o0o(Bitmap.class).o00oO0O();
    public static final C1133Vl Oooo000 = C1133Vl.o0000o0o(C4304oo0o00O0.class).o00oO0O();
    public static final C1133Vl Oooo00O = C1133Vl.o0000o(AbstractC3541oOO0oo0o.OooO0OO).o00000O0(EnumC0594Gh.LOW).o0000O00(true);
    public final com.bumptech.glide.OooO00o OooOOoo;

    @InterfaceC4385oo0ooo("this")
    public final Px OooOo;
    public final O00ooooO OooOo0;
    public final Context OooOo00;

    @InterfaceC4385oo0ooo("this")
    public final C1153Wl OooOo0O;

    @InterfaceC4385oo0ooo("this")
    public final InterfaceC1104Ul OooOo0o;
    public final InterfaceC3233oO00o0oO OooOoO;
    public final Runnable OooOoO0;
    public final CopyOnWriteArrayList<InterfaceC1008Rl<Object>> OooOoOO;
    public boolean OooOoo;

    @InterfaceC4385oo0ooo("this")
    public C1133Vl OooOoo0;
    public boolean OooOooO;

    /* JADX INFO: renamed from: com.ninja.engine.Sl$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl = ComponentCallbacks2C1054Sl.this;
            componentCallbacks2C1054Sl.OooOo0.OooO0o0(componentCallbacks2C1054Sl);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Sl$OooO0OO */
    public class OooO0OO implements InterfaceC3233oO00o0oO.OooO00o {

        @InterfaceC4385oo0ooo("RequestManager.this")
        public final C1153Wl OooO00o;

        public OooO0OO(C1153Wl c1153Wl) {
            this.OooO00o = c1153Wl;
        }

        @Override // com.ninja.engine.InterfaceC3233oO00o0oO.OooO00o
        public void OooO00o(boolean z) {
            if (z) {
                synchronized (ComponentCallbacks2C1054Sl.this) {
                    this.OooO00o.OooO0oO();
                }
            }
        }
    }

    public ComponentCallbacks2C1054Sl(@InterfaceC1485da com.bumptech.glide.OooO00o oooO00o, @InterfaceC1485da O00ooooO o00ooooO, @InterfaceC1485da InterfaceC1104Ul interfaceC1104Ul, @InterfaceC1485da Context context) {
        this(oooO00o, o00ooooO, interfaceC1104Ul, new C1153Wl(), oooO00o.OooO(), context);
    }

    public ComponentCallbacks2C1054Sl OooO00o(InterfaceC1008Rl<Object> interfaceC1008Rl) {
        this.OooOoOO.add(interfaceC1008Rl);
        return this;
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public synchronized void OooO0O0() {
        OoooOo0();
        this.OooOo.OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public synchronized void OooOO0() {
        this.OooOo.OooOO0();
        OooOooo();
        this.OooOo0O.OooO0OO();
        this.OooOo0.OooO0o(this);
        this.OooOo0.OooO0o(this.OooOoO);
        C1465dF.OooOoO(this.OooOoO0);
        this.OooOOoo.OooOoo(this);
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public synchronized void OooOOO0() {
        try {
            this.OooOo.OooOOO0();
            if (this.OooOooO) {
                OooOooo();
            } else {
                OoooOOO();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<Bitmap> OooOo() {
        return OooOo0o(Bitmap.class).OooOO0(OooOooo);
    }

    @InterfaceC1485da
    public synchronized ComponentCallbacks2C1054Sl OooOo0O(@InterfaceC1485da C1133Vl c1133Vl) {
        Oooooo0(c1133Vl);
        return this;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public <ResourceType> C0783Ml<ResourceType> OooOo0o(@InterfaceC1485da Class<ResourceType> cls) {
        return new C0783Ml<>(this.OooOOoo, this, cls, this.OooOo00);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<File> OooOoO() {
        return OooOo0o(File.class).OooOO0(C1133Vl.o000O0o0(true));
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<Drawable> OooOoO0() {
        return OooOo0o(Drawable.class);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<C4304oo0o00O0> OooOoOO() {
        return OooOo0o(C4304oo0o00O0.class).OooOO0(Oooo000);
    }

    public void OooOoo(@InterfaceC0711Ka Nx<?> nx) {
        if (nx == null) {
            return;
        }
        OooooOo(nx);
    }

    public void OooOoo0(@InterfaceC1485da View view) {
        OooOoo(new OooO0O0(view));
    }

    @InterfaceC1485da
    public synchronized ComponentCallbacks2C1054Sl OooOooO() {
        this.OooOooO = true;
        return this;
    }

    public final synchronized void OooOooo() {
        try {
            Iterator<Nx<?>> it = this.OooOo.OooO0OO().iterator();
            while (it.hasNext()) {
                OooOoo(it.next());
            }
            this.OooOo.OooO00o();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooOOOo(@InterfaceC0598Gk @InterfaceC3612oOOOo00 @InterfaceC0711Ka Integer num) {
        return OooOoO0().OooOOOo(num);
    }

    public synchronized C1133Vl Oooo0() {
        return this.OooOoo0;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<File> Oooo000(@InterfaceC0711Ka Object obj) {
        return Oooo00O().OooOOO(obj);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    public C0783Ml<File> Oooo00O() {
        return OooOo0o(File.class).OooOO0(Oooo00O);
    }

    public List<InterfaceC1008Rl<Object>> Oooo00o() {
        return this.OooOoOO;
    }

    @InterfaceC1485da
    public <T> AbstractC5150sB<?, T> Oooo0O0(Class<T> cls) {
        return this.OooOOoo.OooOO0O().OooO0o0(cls);
    }

    public synchronized boolean Oooo0OO() {
        return this.OooOo0O.OooO0Oo();
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0o, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooO0oO(@InterfaceC0711Ka Drawable drawable) {
        return OooOoO0().OooO0oO(drawable);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0o0, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooO(@InterfaceC0711Ka Bitmap bitmap) {
        return OooOoO0().OooO(bitmap);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0oO, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooO0Oo(@InterfaceC0711Ka Uri uri) {
        return OooOoO0().OooO0Oo(uri);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooO0o(@InterfaceC0711Ka File file) {
        return OooOoO0().OooO0o(file);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooO, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooO0o0(@InterfaceC0711Ka byte[] bArr) {
        return OooOoO0().OooO0o0(bArr);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooO0, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooOo0(@InterfaceC0711Ka String str) {
        return OooOoO0().OooOo0(str);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooO00, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooOOO(@InterfaceC0711Ka Object obj) {
        return OooOoO0().OooOOO(obj);
    }

    @Override // com.ninja.engine.K6
    @InterfaceC3024o0oOooo0
    @Deprecated
    /* JADX INFO: renamed from: OoooO0O, reason: merged with bridge method [inline-methods] */
    public C0783Ml<Drawable> OooO0OO(@InterfaceC0711Ka URL url) {
        return OooOoO0().OooO0OO(url);
    }

    public synchronized void OoooOO0() {
        this.OooOo0O.OooO0o0();
    }

    public synchronized void OoooOOO() {
        this.OooOo0O.OooO0o();
    }

    public synchronized void OoooOOo() {
        OoooOOO();
        Iterator<ComponentCallbacks2C1054Sl> it = this.OooOo0o.OooO00o().iterator();
        while (it.hasNext()) {
            it.next().OoooOOO();
        }
    }

    public synchronized void OoooOo0() {
        this.OooOo0O.OooO0oo();
    }

    public synchronized void OoooOoO() {
        C1465dF.OooO0O0();
        OoooOo0();
        Iterator<ComponentCallbacks2C1054Sl> it = this.OooOo0o.OooO00o().iterator();
        while (it.hasNext()) {
            it.next().OoooOo0();
        }
    }

    @InterfaceC1485da
    public synchronized ComponentCallbacks2C1054Sl OoooOoo(@InterfaceC1485da C1133Vl c1133Vl) {
        Ooooo0o(c1133Vl);
        return this;
    }

    public void Ooooo00(boolean z) {
        this.OooOoo = z;
    }

    public synchronized void Ooooo0o(@InterfaceC1485da C1133Vl c1133Vl) {
        this.OooOoo0 = c1133Vl.clone().OooOOOO();
    }

    public synchronized void OooooO0(@InterfaceC1485da Nx<?> nx, @InterfaceC1485da InterfaceC0751Ll interfaceC0751Ll) {
        this.OooOo.OooO0Oo(nx);
        this.OooOo0O.OooO(interfaceC0751Ll);
    }

    public synchronized boolean OooooOO(@InterfaceC1485da Nx<?> nx) {
        InterfaceC0751Ll interfaceC0751LlOooOOoo = nx.OooOOoo();
        if (interfaceC0751LlOooOOoo == null) {
            return true;
        }
        if (!this.OooOo0O.OooO0O0(interfaceC0751LlOooOOoo)) {
            return false;
        }
        this.OooOo.OooO0o0(nx);
        nx.OooOOOO(null);
        return true;
    }

    public final void OooooOo(@InterfaceC1485da Nx<?> nx) {
        boolean zOooooOO = OooooOO(nx);
        InterfaceC0751Ll interfaceC0751LlOooOOoo = nx.OooOOoo();
        if (zOooooOO || this.OooOOoo.OooOo(nx) || interfaceC0751LlOooOOoo == null) {
            return;
        }
        nx.OooOOOO(null);
        interfaceC0751LlOooOOoo.clear();
    }

    public final synchronized void Oooooo0(@InterfaceC1485da C1133Vl c1133Vl) {
        this.OooOoo0 = this.OooOoo0.OooOO0(c1133Vl);
    }

    public synchronized void o000oOoO() {
        OoooOO0();
        Iterator<ComponentCallbacks2C1054Sl> it = this.OooOo0o.OooO00o().iterator();
        while (it.hasNext()) {
            it.next().OoooOO0();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.OooOoo) {
            o000oOoO();
        }
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.OooOo0O + ", treeNode=" + this.OooOo0o + "}";
    }

    public ComponentCallbacks2C1054Sl(com.bumptech.glide.OooO00o oooO00o, O00ooooO o00ooooO, InterfaceC1104Ul interfaceC1104Ul, C1153Wl c1153Wl, oO0OOO0O oo0ooo0o, Context context) {
        this.OooOo = new Px();
        OooO00o oooO00o2 = new OooO00o();
        this.OooOoO0 = oooO00o2;
        this.OooOOoo = oooO00o;
        this.OooOo0 = o00ooooO;
        this.OooOo0o = interfaceC1104Ul;
        this.OooOo0O = c1153Wl;
        this.OooOo00 = context;
        InterfaceC3233oO00o0oO interfaceC3233oO00o0oOOooO00o = oo0ooo0o.OooO00o(context.getApplicationContext(), new OooO0OO(c1153Wl));
        this.OooOoO = interfaceC3233oO00o0oOOooO00o;
        oooO00o.OooOo0o(this);
        if (C1465dF.OooOo0()) {
            C1465dF.OooOoO0(oooO00o2);
        } else {
            o00ooooO.OooO0o0(this);
        }
        o00ooooO.OooO0o0(interfaceC3233oO00o0oOOooO00o);
        this.OooOoOO = new CopyOnWriteArrayList<>(oooO00o.OooOO0O().OooO0OO());
        Ooooo0o(oooO00o.OooOO0O().OooO0Oo());
    }

    /* JADX INFO: renamed from: com.ninja.engine.Sl$OooO0O0 */
    public static class OooO0O0 extends AbstractC3389oO0oO0<View, Object> {
        public OooO0O0(@InterfaceC1485da View view) {
            super(view);
        }

        @Override // com.ninja.engine.AbstractC3389oO0oO0
        public void OooO0oO(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
        }

        @Override // com.ninja.engine.Nx
        public void OooOO0O(@InterfaceC1485da Object obj, @InterfaceC0711Ka InterfaceC1733hB<? super Object> interfaceC1733hB) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
