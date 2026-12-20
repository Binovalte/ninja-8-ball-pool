package com.ninja.engine;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo00Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4145oo00Oo0 {
    public final AssetManager OooO0Oo;

    @InterfaceC0711Ka
    public C4146oo00Oo00 OooO0o0;
    public final C5067r8<String> OooO00o = new C5067r8<>();
    public final Map<C5067r8<String>, Typeface> OooO0O0 = new HashMap();
    public final Map<String, Typeface> OooO0OO = new HashMap();
    public String OooO0o = ".ttf";

    public C4145oo00Oo0(Drawable.Callback callback, @InterfaceC0711Ka C4146oo00Oo00 c4146oo00Oo00) {
        AssetManager assets;
        this.OooO0o0 = c4146oo00Oo00;
        if (callback instanceof View) {
            assets = ((View) callback).getContext().getAssets();
        } else {
            C3487oOO00oo0.OooO0o0("LottieDrawable must be inside of a view for images to work.");
            assets = null;
        }
        this.OooO0Oo = assets;
    }

    public final Typeface OooO00o(String str) {
        String strOooO0O0;
        Typeface typeface = this.OooO0OO.get(str);
        if (typeface != null) {
            return typeface;
        }
        C4146oo00Oo00 c4146oo00Oo00 = this.OooO0o0;
        Typeface typefaceOooO00o = c4146oo00Oo00 != null ? c4146oo00Oo00.OooO00o(str) : null;
        C4146oo00Oo00 c4146oo00Oo01 = this.OooO0o0;
        if (c4146oo00Oo01 != null && typefaceOooO00o == null && (strOooO0O0 = c4146oo00Oo01.OooO0O0(str)) != null) {
            typefaceOooO00o = Typeface.createFromAsset(this.OooO0Oo, strOooO0O0);
        }
        if (typefaceOooO00o == null) {
            typefaceOooO00o = Typeface.createFromAsset(this.OooO0Oo, "fonts/" + str + this.OooO0o);
        }
        this.OooO0OO.put(str, typefaceOooO00o);
        return typefaceOooO00o;
    }

    public Typeface OooO0O0(String str, String str2) {
        this.OooO00o.OooO0O0(str, str2);
        Typeface typeface = this.OooO0O0.get(this.OooO00o);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceOooO0o0 = OooO0o0(OooO00o(str), str2);
        this.OooO0O0.put(this.OooO00o, typefaceOooO0o0);
        return typefaceOooO0o0;
    }

    public void OooO0OO(String str) {
        this.OooO0o = str;
    }

    public void OooO0Oo(@InterfaceC0711Ka C4146oo00Oo00 c4146oo00Oo00) {
        this.OooO0o0 = c4146oo00Oo00;
    }

    public final Typeface OooO0o0(Typeface typeface, String str) {
        int i;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i = 3;
        } else if (zContains) {
            i = 2;
        } else {
            i = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
