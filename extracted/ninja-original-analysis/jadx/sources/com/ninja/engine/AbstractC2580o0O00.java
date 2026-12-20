package com.ninja.engine;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.o0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2580o0O00<T> implements InterfaceC3414oO0oOo0<T> {
    public static final String OooOo0O = "AssetPathFetcher";
    public final String OooOOoo;
    public T OooOo0;
    public final AssetManager OooOo00;

    public AbstractC2580o0O00(AssetManager assetManager, String str) {
        this.OooOo00 = assetManager;
        this.OooOOoo = str;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0O0() {
        T t = this.OooOo0;
        if (t == null) {
            return;
        }
        try {
            OooO0OO(t);
        } catch (IOException unused) {
        }
    }

    public abstract void OooO0OO(T t) throws IOException;

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public EnumC3413oO0oOo OooO0Oo() {
        return EnumC3413oO0oOo.LOCAL;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super T> oooO00o) {
        try {
            T tOooO0o0 = OooO0o0(this.OooOo00, this.OooOOoo);
            this.OooOo0 = tOooO0o0;
            oooO00o.OooO0o0(tOooO0o0);
        } catch (IOException e) {
            Log.isLoggable(OooOo0O, 3);
            oooO00o.OooO0OO(e);
        }
    }

    public abstract T OooO0o0(AssetManager assetManager, String str) throws IOException;

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void cancel() {
    }
}
