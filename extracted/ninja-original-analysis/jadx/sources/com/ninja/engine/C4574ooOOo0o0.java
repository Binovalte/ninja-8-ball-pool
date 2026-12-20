package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.ooOOo0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4574ooOOo0o0 {
    public static final Object OooO0o0 = new Object();
    public final Context OooO00o;
    public final String OooO0O0;

    @InterfaceC0711Ka
    public InterfaceC4572ooOOo0Oo OooO0OO;
    public final Map<String, C2156n> OooO0Oo;

    public C4574ooOOo0o0(Context context, String str, InterfaceC4572ooOOo0Oo interfaceC4572ooOOo0Oo, Map<String, C2156n> map) {
        this.OooO00o = context;
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.OooO0O0 = str;
        } else {
            this.OooO0O0 = str + '/';
        }
        this.OooO0Oo = map;
        OooO0Oo(interfaceC4572ooOOo0Oo);
    }

    @InterfaceC0711Ka
    public Bitmap OooO00o(String str) {
        String str2;
        Bitmap bitmapOooOOO0;
        C2156n c2156n = this.OooO0Oo.get(str);
        if (c2156n == null) {
            return null;
        }
        Bitmap bitmapOooO00o = c2156n.OooO00o();
        if (bitmapOooO00o != null) {
            return bitmapOooO00o;
        }
        InterfaceC4572ooOOo0Oo interfaceC4572ooOOo0Oo = this.OooO0OO;
        if (interfaceC4572ooOOo0Oo != null) {
            Bitmap bitmapOooO00o2 = interfaceC4572ooOOo0Oo.OooO00o(c2156n);
            if (bitmapOooO00o2 != null) {
                OooO0OO(str, bitmapOooO00o2);
            }
            return bitmapOooO00o2;
        }
        String strOooO0OO = c2156n.OooO0OO();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strOooO0OO.startsWith("data:") && strOooO0OO.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strOooO0OO.substring(strOooO0OO.indexOf(44) + 1), 0);
                bitmapOooOOO0 = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                return OooO0OO(str, bitmapOooOOO0);
            } catch (IllegalArgumentException e) {
                e = e;
                str2 = "data URL did not have correct base64 format.";
                C3487oOO00oo0.OooO0o(str2, e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.OooO0O0)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                bitmapOooOOO0 = C1862jF.OooOOO0(BitmapFactory.decodeStream(this.OooO00o.getAssets().open(this.OooO0O0 + strOooO0OO), null, options), c2156n.OooO0o(), c2156n.OooO0Oo());
                return OooO0OO(str, bitmapOooOOO0);
            } catch (IllegalArgumentException e2) {
                e = e2;
                str2 = "Unable to decode image.";
                C3487oOO00oo0.OooO0o(str2, e);
                return null;
            }
        } catch (IOException e3) {
            e = e3;
            str2 = "Unable to open asset.";
        }
    }

    public boolean OooO0O0(Context context) {
        return (context == null && this.OooO00o == null) || this.OooO00o.equals(context);
    }

    public final Bitmap OooO0OO(String str, @InterfaceC0711Ka Bitmap bitmap) {
        synchronized (OooO0o0) {
            this.OooO0Oo.get(str).OooO0oo(bitmap);
        }
        return bitmap;
    }

    public void OooO0Oo(@InterfaceC0711Ka InterfaceC4572ooOOo0Oo interfaceC4572ooOOo0Oo) {
        this.OooO0OO = interfaceC4572ooOOo0Oo;
    }

    @InterfaceC0711Ka
    public Bitmap OooO0o0(String str, @InterfaceC0711Ka Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapOooO00o = this.OooO0Oo.get(str).OooO00o();
            OooO0OO(str, bitmap);
            return bitmapOooO00o;
        }
        C2156n c2156n = this.OooO0Oo.get(str);
        Bitmap bitmapOooO00o2 = c2156n.OooO00o();
        c2156n.OooO0oo(null);
        return bitmapOooO00o2;
    }

    public C4574ooOOo0o0(Drawable.Callback callback, String str, InterfaceC4572ooOOo0Oo interfaceC4572ooOOo0Oo, Map<String, C2156n> map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            str = str + '/';
        }
        this.OooO0O0 = str;
        if (callback instanceof View) {
            this.OooO00o = ((View) callback).getContext();
            this.OooO0Oo = map;
            OooO0Oo(interfaceC4572ooOOo0Oo);
        } else {
            C3487oOO00oo0.OooO0o0("LottieDrawable must be inside of a view for images to work.");
            this.OooO0Oo = new HashMap();
            this.OooO00o = null;
        }
    }
}
