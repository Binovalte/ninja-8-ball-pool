package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.ninja.engine.C0524Dm;
import com.ninja.engine.C0752Lm;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C5333v7;
import com.ninja.engine.C5360vb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.PH;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    public static final String OooOO0O = "IconCompat";
    public static final int OooOO0o = -1;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 3;
    public static final int OooOOOo = 4;
    public static final int OooOOo = 6;
    public static final int OooOOo0 = 5;
    public static final float OooOOoo = 0.25f;
    public static final int OooOo = 61;
    public static final float OooOo0 = 0.9166667f;
    public static final float OooOo00 = 0.6666667f;
    public static final float OooOo0O = 0.010416667f;
    public static final float OooOo0o = 0.020833334f;

    @PH
    public static final String OooOoO = "type";
    public static final int OooOoO0 = 30;

    @PH
    public static final String OooOoOO = "obj";

    @PH
    public static final String OooOoo = "int2";

    @PH
    public static final String OooOoo0 = "int1";

    @PH
    public static final String OooOooO = "tint_list";

    @PH
    public static final String OooOooo = "tint_mode";

    @PH
    public static final String Oooo000 = "string1";
    public static final PorterDuff.Mode Oooo00O = PorterDuff.Mode.SRC_IN;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public String OooO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public int OooO00o;
    public Object OooO0O0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public byte[] OooO0OO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public Parcelable OooO0Oo;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public int OooO0o;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public int OooO0o0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public ColorStateList OooO0oO;
    public PorterDuff.Mode OooO0oo;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public String OooOO0;

    @InterfaceC1300am(23)
    public static class OooO00o {
        @InterfaceC0711Ka
        public static IconCompat OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da Icon icon) {
            int iOooO0o0 = OooO0o0(icon);
            if (iOooO0o0 == 2) {
                String strOooO0Oo = OooO0Oo(icon);
                try {
                    return IconCompat.OooOOo(IconCompat.OooOo0O(context, strOooO0Oo), strOooO0Oo, OooO0OO(icon));
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            }
            if (iOooO0o0 == 4) {
                return IconCompat.OooOOO(OooO0o(icon));
            }
            if (iOooO0o0 == 6) {
                return IconCompat.OooOO0O(OooO0o(icon));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.OooO0O0 = icon;
            return iconCompat;
        }

        public static IconCompat OooO0O0(@InterfaceC1485da Object obj) {
            C1827ih.OooOO0o(obj);
            int iOooO0o0 = OooO0o0(obj);
            if (iOooO0o0 == 2) {
                return IconCompat.OooOOo(null, OooO0Oo(obj), OooO0OO(obj));
            }
            if (iOooO0o0 == 4) {
                return IconCompat.OooOOO(OooO0o(obj));
            }
            if (iOooO0o0 == 6) {
                return IconCompat.OooOO0O(OooO0o(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.OooO0O0 = obj;
            return iconCompat;
        }

        @InterfaceC3612oOOOo00
        @InterfaceC4558ooOOOoO
        public static int OooO0OO(@InterfaceC1485da Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return OooO0OO.OooO00o(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }

        @InterfaceC0711Ka
        public static String OooO0Oo(@InterfaceC1485da Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return OooO0OO.OooO0O0(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        @InterfaceC0711Ka
        public static Uri OooO0o(@InterfaceC1485da Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return OooO0OO.OooO0Oo(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        public static int OooO0o0(@InterfaceC1485da Object obj) {
            StringBuilder sb;
            if (Build.VERSION.SDK_INT >= 28) {
                return OooO0OO.OooO0OO(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException unused) {
                sb = new StringBuilder();
                sb.append("Unable to get icon type ");
                sb.append(obj);
                return -1;
            } catch (NoSuchMethodException unused2) {
                sb = new StringBuilder();
                sb.append("Unable to get icon type ");
                sb.append(obj);
                return -1;
            } catch (InvocationTargetException unused3) {
                sb = new StringBuilder();
                sb.append("Unable to get icon type ");
                sb.append(obj);
                return -1;
            }
        }

        public static Drawable OooO0oO(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
        public static Icon OooO0oo(IconCompat iconCompat, Context context) {
            Bitmap bitmapOooO;
            Icon iconCreateWithResource;
            Bitmap bitmapDecodeStream;
            ColorStateList colorStateList;
            PorterDuff.Mode mode;
            switch (iconCompat.OooO00o) {
                case -1:
                    return (Icon) iconCompat.OooO0O0;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    bitmapOooO = (Bitmap) iconCompat.OooO0O0;
                    iconCreateWithResource = Icon.createWithBitmap(bitmapOooO);
                    colorStateList = iconCompat.OooO0oO;
                    if (colorStateList != null) {
                        iconCreateWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.OooO0oo;
                    if (mode != IconCompat.Oooo00O) {
                        iconCreateWithResource.setTintMode(mode);
                    }
                    return iconCreateWithResource;
                case 2:
                    iconCreateWithResource = Icon.createWithResource(iconCompat.OooOo0(), iconCompat.OooO0o0);
                    colorStateList = iconCompat.OooO0oO;
                    if (colorStateList != null) {
                        iconCreateWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.OooO0oo;
                    if (mode != IconCompat.Oooo00O) {
                        iconCreateWithResource.setTintMode(mode);
                    }
                    return iconCreateWithResource;
                case 3:
                    iconCreateWithResource = Icon.createWithData((byte[]) iconCompat.OooO0O0, iconCompat.OooO0o0, iconCompat.OooO0o);
                    colorStateList = iconCompat.OooO0oO;
                    if (colorStateList != null) {
                        iconCreateWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.OooO0oo;
                    if (mode != IconCompat.Oooo00O) {
                        iconCreateWithResource.setTintMode(mode);
                    }
                    return iconCreateWithResource;
                case 4:
                    iconCreateWithResource = Icon.createWithContentUri((String) iconCompat.OooO0O0);
                    colorStateList = iconCompat.OooO0oO;
                    if (colorStateList != null) {
                        iconCreateWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.OooO0oo;
                    if (mode != IconCompat.Oooo00O) {
                        iconCreateWithResource.setTintMode(mode);
                    }
                    return iconCreateWithResource;
                case 5:
                    if (Build.VERSION.SDK_INT >= 26) {
                        bitmapDecodeStream = (Bitmap) iconCompat.OooO0O0;
                        iconCreateWithResource = OooO0O0.OooO0O0(bitmapDecodeStream);
                        colorStateList = iconCompat.OooO0oO;
                        if (colorStateList != null) {
                            iconCreateWithResource.setTintList(colorStateList);
                        }
                        mode = iconCompat.OooO0oo;
                        if (mode != IconCompat.Oooo00O) {
                            iconCreateWithResource.setTintMode(mode);
                        }
                        return iconCreateWithResource;
                    }
                    bitmapDecodeStream = (Bitmap) iconCompat.OooO0O0;
                    bitmapOooO = IconCompat.OooO(bitmapDecodeStream, false);
                    iconCreateWithResource = Icon.createWithBitmap(bitmapOooO);
                    colorStateList = iconCompat.OooO0oO;
                    if (colorStateList != null) {
                        iconCreateWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.OooO0oo;
                    if (mode != IconCompat.Oooo00O) {
                        iconCreateWithResource.setTintMode(mode);
                    }
                    return iconCreateWithResource;
                case 6:
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 30) {
                        iconCreateWithResource = C0225OooO0Oo.OooO00o(iconCompat.OooOo());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.OooOo());
                        }
                        InputStream inputStreamOooOoO0 = iconCompat.OooOoO0(context);
                        if (inputStreamOooOoO0 == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.OooOo());
                        }
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOooOoO0);
                        if (i >= 26) {
                            iconCreateWithResource = OooO0O0.OooO0O0(bitmapDecodeStream);
                        } else {
                            bitmapOooO = IconCompat.OooO(bitmapDecodeStream, false);
                            iconCreateWithResource = Icon.createWithBitmap(bitmapOooO);
                        }
                    }
                    colorStateList = iconCompat.OooO0oO;
                    if (colorStateList != null) {
                        iconCreateWithResource.setTintList(colorStateList);
                    }
                    mode = iconCompat.OooO0oo;
                    if (mode != IconCompat.Oooo00O) {
                        iconCreateWithResource.setTintMode(mode);
                    }
                    return iconCreateWithResource;
            }
        }
    }

    @InterfaceC1300am(26)
    public static class OooO0O0 {
        public static Drawable OooO00o(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        public static Icon OooO0O0(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    @InterfaceC1300am(28)
    public static class OooO0OO {
        public static int OooO00o(Object obj) {
            return ((Icon) obj).getResId();
        }

        public static String OooO0O0(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        public static int OooO0OO(Object obj) {
            return ((Icon) obj).getType();
        }

        public static Uri OooO0Oo(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C0225OooO0Oo {
        public static Icon OooO00o(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0226OooO0o0 {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public IconCompat() {
        this.OooO00o = -1;
        this.OooO0OO = null;
        this.OooO0Oo = null;
        this.OooO0o0 = 0;
        this.OooO0o = 0;
        this.OooO0oO = null;
        this.OooO0oo = Oooo00O;
        this.OooO = null;
    }

    @PH
    public static Bitmap OooO(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(C1864jG.OooOoO0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    @InterfaceC1300am(23)
    @InterfaceC0711Ka
    public static IconCompat OooO0o(@InterfaceC1485da Context context, @InterfaceC1485da Icon icon) {
        C1827ih.OooOO0o(icon);
        return OooO00o.OooO00o(context, icon);
    }

    @InterfaceC0711Ka
    public static IconCompat OooO0o0(@InterfaceC1485da Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.OooO0o0 = bundle.getInt(OooOoo0);
        iconCompat.OooO0o = bundle.getInt(OooOoo);
        iconCompat.OooOO0 = bundle.getString(Oooo000);
        if (bundle.containsKey(OooOooO)) {
            iconCompat.OooO0oO = (ColorStateList) bundle.getParcelable(OooOooO);
        }
        if (bundle.containsKey(OooOooo)) {
            iconCompat.OooO0oo = PorterDuff.Mode.valueOf(bundle.getString(OooOooo));
        }
        switch (i) {
            case -1:
            case 1:
            case 5:
                iconCompat.OooO0O0 = bundle.getParcelable(OooOoOO);
                return iconCompat;
            case 0:
            default:
                StringBuilder sb = new StringBuilder();
                sb.append("Unknown type ");
                sb.append(i);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.OooO0O0 = bundle.getString(OooOoOO);
                return iconCompat;
            case 3:
                iconCompat.OooO0O0 = bundle.getByteArray(OooOoOO);
                return iconCompat;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(23)
    @InterfaceC0711Ka
    public static IconCompat OooO0oO(@InterfaceC1485da Icon icon) {
        return OooO00o.OooO0O0(icon);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(23)
    @InterfaceC0711Ka
    public static IconCompat OooO0oo(@InterfaceC1485da Icon icon) {
        if (OooO00o.OooO0o0(icon) == 2 && OooO00o.OooO0OO(icon) == 0) {
            return null;
        }
        return OooO00o.OooO0O0(icon);
    }

    @InterfaceC1485da
    public static IconCompat OooOO0(@InterfaceC1485da Bitmap bitmap) {
        C5360vb.OooO0Oo(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.OooO0O0 = bitmap;
        return iconCompat;
    }

    @InterfaceC1485da
    public static IconCompat OooOO0O(@InterfaceC1485da Uri uri) {
        C5360vb.OooO0Oo(uri);
        return OooOO0o(uri.toString());
    }

    @InterfaceC1485da
    public static IconCompat OooOO0o(@InterfaceC1485da String str) {
        C5360vb.OooO0Oo(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.OooO0O0 = str;
        return iconCompat;
    }

    @InterfaceC1485da
    public static IconCompat OooOOO(@InterfaceC1485da Uri uri) {
        C5360vb.OooO0Oo(uri);
        return OooOOOO(uri.toString());
    }

    @InterfaceC1485da
    public static IconCompat OooOOO0(@InterfaceC1485da Bitmap bitmap) {
        C5360vb.OooO0Oo(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.OooO0O0 = bitmap;
        return iconCompat;
    }

    @InterfaceC1485da
    public static IconCompat OooOOOO(@InterfaceC1485da String str) {
        C5360vb.OooO0Oo(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.OooO0O0 = str;
        return iconCompat;
    }

    @InterfaceC1485da
    public static IconCompat OooOOOo(@InterfaceC1485da byte[] bArr, int i, int i2) {
        C5360vb.OooO0Oo(bArr);
        IconCompat iconCompat = new IconCompat(3);
        iconCompat.OooO0O0 = bArr;
        iconCompat.OooO0o0 = i;
        iconCompat.OooO0o = i2;
        return iconCompat;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1485da
    public static IconCompat OooOOo(@InterfaceC0711Ka Resources resources, @InterfaceC1485da String str, @InterfaceC3612oOOOo00 int i) {
        C5360vb.OooO0Oo(str);
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.OooO0o0 = i;
        if (resources != null) {
            try {
                iconCompat.OooO0O0 = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.OooO0O0 = str;
        }
        iconCompat.OooOO0 = str;
        return iconCompat;
    }

    @InterfaceC1485da
    public static IconCompat OooOOo0(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        C5360vb.OooO0Oo(context);
        return OooOOo(context.getResources(), context.getPackageName(), i);
    }

    public static Resources OooOo0O(Context context, String str) {
        if (C0524Dm.OooO0OO.equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            String.format("Unable to find pkg=%s for icon", str);
            return null;
        }
    }

    public static String Oooo00o(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void OooO00o() {
        Parcelable parcelable;
        this.OooO0oo = PorterDuff.Mode.valueOf(this.OooO);
        switch (this.OooO00o) {
            case -1:
                parcelable = this.OooO0Oo;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.OooO0Oo;
                if (parcelable == null) {
                    byte[] bArr = this.OooO0OO;
                    this.OooO0O0 = bArr;
                    this.OooO00o = 3;
                    this.OooO0o0 = 0;
                    this.OooO0o = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.OooO0OO, Charset.forName("UTF-16"));
                this.OooO0O0 = str;
                if (this.OooO00o == 2 && this.OooOO0 == null) {
                    this.OooOO0 = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.OooO0O0 = this.OooO0OO;
                return;
        }
        this.OooO0O0 = parcelable;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void OooO0O0(boolean z) {
        this.OooO = this.OooO0oo.name();
        switch (this.OooO00o) {
            case -1:
                if (z) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z) {
                    Bitmap bitmap = (Bitmap) this.OooO0O0;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.OooO0OO = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.OooO0OO = ((String) this.OooO0O0).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.OooO0OO = (byte[]) this.OooO0O0;
                return;
            case 4:
            case 6:
                this.OooO0OO = this.OooO0O0.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.OooO0Oo = (Parcelable) this.OooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooO0OO(@InterfaceC1485da Intent intent, @InterfaceC0711Ka Drawable drawable, @InterfaceC1485da Context context) {
        Bitmap bitmapCopy;
        OooO0Oo(context);
        int i = this.OooO00o;
        if (i == 1) {
            bitmapCopy = (Bitmap) this.OooO0O0;
            if (drawable != null) {
                bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), true);
            }
        } else if (i == 2) {
            try {
                Context contextCreatePackageContext = context.createPackageContext(OooOo0(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(contextCreatePackageContext, this.OooO0o0));
                    return;
                }
                Drawable drawableOooOO0o = C3284oO0O0oO.OooOO0o(contextCreatePackageContext, this.OooO0o0);
                if (drawableOooOO0o.getIntrinsicWidth() <= 0 || drawableOooOO0o.getIntrinsicHeight() <= 0) {
                    int launcherLargeIconSize = ((ActivityManager) contextCreatePackageContext.getSystemService(androidx.appcompat.widget.OooO0O0.OooOOo)).getLauncherLargeIconSize();
                    bitmapCopy = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCopy = Bitmap.createBitmap(drawableOooOO0o.getIntrinsicWidth(), drawableOooOO0o.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                }
                drawableOooOO0o.setBounds(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                drawableOooOO0o.draw(new Canvas(bitmapCopy));
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalArgumentException("Can't find package " + this.OooO0O0, e);
            }
        } else {
            if (i != 5) {
                throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
            bitmapCopy = OooO((Bitmap) this.OooO0O0, true);
        }
        if (drawable != null) {
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmapCopy));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmapCopy);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooO0Oo(@InterfaceC1485da Context context) {
        Object obj;
        if (this.OooO00o != 2 || (obj = this.OooO0O0) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(":")) {
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                return;
            }
            String strOooOo0 = OooOo0();
            int identifier = OooOo0O(context, strOooOo0).getIdentifier(str4, str3, str5);
            if (this.OooO0o0 != identifier) {
                StringBuilder sb = new StringBuilder();
                sb.append("Id has changed for ");
                sb.append(strOooOo0);
                sb.append(" ");
                sb.append(str);
                this.OooO0o0 = identifier;
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public Bitmap OooOOoo() {
        int i = this.OooO00o;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.OooO0O0;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i == 1) {
            return (Bitmap) this.OooO0O0;
        }
        if (i == 5) {
            return OooO((Bitmap) this.OooO0O0, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    @InterfaceC1485da
    public Uri OooOo() {
        int i = this.OooO00o;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0o(this.OooO0O0);
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.OooO0O0);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @InterfaceC1485da
    public String OooOo0() {
        int i = this.OooO00o;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0Oo(this.OooO0O0);
        }
        if (i == 2) {
            String str = this.OooOO0;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.OooO0O0).split(":", -1)[0] : this.OooOO0;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    @InterfaceC3612oOOOo00
    public int OooOo00() {
        int i = this.OooO00o;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0OO(this.OooO0O0);
        }
        if (i == 2) {
            return this.OooO0o0;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public int OooOo0o() {
        int i = this.OooO00o;
        return (i != -1 || Build.VERSION.SDK_INT < 23) ? i : OooO00o.OooO0o0(this.OooO0O0);
    }

    @InterfaceC0711Ka
    public Drawable OooOoO(@InterfaceC1485da Context context) {
        OooO0Oo(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0oO(Oooo00O(context), context);
        }
        Drawable drawableOooOoOO = OooOoOO(context);
        if (drawableOooOoOO != null && (this.OooO0oO != null || this.OooO0oo != Oooo00O)) {
            drawableOooOoOO.mutate();
            C3603oOOOOoO.OooOOOO(drawableOooOoOO, this.OooO0oO);
            C3603oOOOOoO.OooOOOo(drawableOooOoOO, this.OooO0oo);
        }
        return drawableOooOoOO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC0711Ka
    public InputStream OooOoO0(@InterfaceC1485da Context context) {
        StringBuilder sb;
        String str;
        Uri uriOooOo = OooOo();
        String scheme = uriOooOo.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriOooOo);
            } catch (Exception unused) {
                sb = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.OooO0O0));
            } catch (FileNotFoundException unused2) {
                sb = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb.append(str);
        sb.append(uriOooOo);
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Drawable OooOoOO(Context context) {
        switch (this.OooO00o) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.OooO0O0);
            case 2:
                String strOooOo0 = OooOo0();
                if (TextUtils.isEmpty(strOooOo0)) {
                    strOooOo0 = context.getPackageName();
                }
                try {
                    return C0752Lm.OooO0oO(OooOo0O(context, strOooOo0), this.OooO0o0, context.getTheme());
                } catch (RuntimeException unused) {
                    String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.OooO0o0), this.OooO0O0);
                }
                break;
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.OooO0O0, this.OooO0o0, this.OooO0o));
            case 4:
                InputStream inputStreamOooOoO0 = OooOoO0(context);
                if (inputStreamOooOoO0 != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamOooOoO0));
                }
                return null;
            case 5:
                return new BitmapDrawable(context.getResources(), OooO((Bitmap) this.OooO0O0, false));
            case 6:
                InputStream inputStreamOooOoO1 = OooOoO0(context);
                if (inputStreamOooOoO1 != null) {
                    return Build.VERSION.SDK_INT >= 26 ? OooO0O0.OooO00o(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamOooOoO1))) : new BitmapDrawable(context.getResources(), OooO(BitmapFactory.decodeStream(inputStreamOooOoO1), false));
                }
                return null;
            default:
                return null;
        }
    }

    @InterfaceC1485da
    public IconCompat OooOoo(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooO0oO = colorStateList;
        return this;
    }

    @InterfaceC1485da
    public IconCompat OooOoo0(@InterfaceC3158oO0000O int i) {
        return OooOoo(ColorStateList.valueOf(i));
    }

    @InterfaceC1485da
    public IconCompat OooOooO(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooO0oo = mode;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    @InterfaceC1485da
    public Bundle OooOooo() {
        Parcelable parcelable;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        Bundle bundle = new Bundle();
        switch (this.OooO00o) {
            case -1:
                parcelable = (Parcelable) this.OooO0O0;
                bundle.putParcelable(OooOoOO, parcelable);
                bundle.putInt("type", this.OooO00o);
                bundle.putInt(OooOoo0, this.OooO0o0);
                bundle.putInt(OooOoo, this.OooO0o);
                bundle.putString(Oooo000, this.OooOO0);
                colorStateList = this.OooO0oO;
                if (colorStateList != null) {
                    bundle.putParcelable(OooOooO, colorStateList);
                }
                mode = this.OooO0oo;
                if (mode != Oooo00O) {
                    bundle.putString(OooOooo, mode.name());
                }
                return bundle;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                parcelable = (Bitmap) this.OooO0O0;
                bundle.putParcelable(OooOoOO, parcelable);
                bundle.putInt("type", this.OooO00o);
                bundle.putInt(OooOoo0, this.OooO0o0);
                bundle.putInt(OooOoo, this.OooO0o);
                bundle.putString(Oooo000, this.OooOO0);
                colorStateList = this.OooO0oO;
                if (colorStateList != null) {
                    bundle.putParcelable(OooOooO, colorStateList);
                }
                mode = this.OooO0oo;
                if (mode != Oooo00O) {
                    bundle.putString(OooOooo, mode.name());
                }
                return bundle;
            case 2:
            case 4:
            case 6:
                bundle.putString(OooOoOO, (String) this.OooO0O0);
                bundle.putInt("type", this.OooO00o);
                bundle.putInt(OooOoo0, this.OooO0o0);
                bundle.putInt(OooOoo, this.OooO0o);
                bundle.putString(Oooo000, this.OooOO0);
                colorStateList = this.OooO0oO;
                if (colorStateList != null) {
                    bundle.putParcelable(OooOooO, colorStateList);
                }
                mode = this.OooO0oo;
                if (mode != Oooo00O) {
                    bundle.putString(OooOooo, mode.name());
                }
                return bundle;
            case 3:
                bundle.putByteArray(OooOoOO, (byte[]) this.OooO0O0);
                bundle.putInt("type", this.OooO00o);
                bundle.putInt(OooOoo0, this.OooO0o0);
                bundle.putInt(OooOoo, this.OooO0o);
                bundle.putString(Oooo000, this.OooOO0);
                colorStateList = this.OooO0oO;
                if (colorStateList != null) {
                    bundle.putParcelable(OooOooO, colorStateList);
                }
                mode = this.OooO0oo;
                if (mode != Oooo00O) {
                    bundle.putString(OooOooo, mode.name());
                }
                return bundle;
        }
    }

    @InterfaceC1300am(23)
    @InterfaceC1485da
    @Deprecated
    public Icon Oooo000() {
        return Oooo00O(null);
    }

    @InterfaceC1300am(23)
    @InterfaceC1485da
    public Icon Oooo00O(@InterfaceC0711Ka Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return OooO00o.OooO0oo(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    @InterfaceC1485da
    public String toString() {
        int height;
        if (this.OooO00o == -1) {
            return String.valueOf(this.OooO0O0);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(Oooo00o(this.OooO00o));
        switch (this.OooO00o) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.OooO0O0).getWidth());
                sb.append("x");
                height = ((Bitmap) this.OooO0O0).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.OooOO0);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(OooOo00())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.OooO0o0);
                if (this.OooO0o != 0) {
                    sb.append(" off=");
                    height = this.OooO0o;
                    sb.append(height);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.OooO0O0);
                break;
        }
        if (this.OooO0oO != null) {
            sb.append(" tint=");
            sb.append(this.OooO0oO);
        }
        if (this.OooO0oo != Oooo00O) {
            sb.append(" mode=");
            sb.append(this.OooO0oo);
        }
        sb.append(C5333v7.OooO0Oo);
        return sb.toString();
    }

    public IconCompat(int i) {
        this.OooO0OO = null;
        this.OooO0Oo = null;
        this.OooO0o0 = 0;
        this.OooO0o = 0;
        this.OooO0oO = null;
        this.OooO0oo = Oooo00O;
        this.OooO = null;
        this.OooO00o = i;
    }
}
