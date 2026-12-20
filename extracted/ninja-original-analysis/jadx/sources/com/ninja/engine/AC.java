package com.ninja.engine;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
@InterfaceC1300am(29)
public class AC extends BC {
    public static final String OooO0Oo = "TypefaceCompatApi29Impl";

    public static int OooOOo(@InterfaceC1485da FontStyle fontStyle, @InterfaceC1485da FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @InterfaceC0711Ka
    public static FontFamily OooOOo0(@InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (C4173oo00oOOO.OooO0OO oooO0OO : oooO0OOArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(oooO0OO.OooO0Oo(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(oooO0OO.OooO0o0()).setSlant(oooO0OO.OooO0o() ? 1 : 0).setTtcIndex(oooO0OO.OooO0OO()).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0O0(Context context, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0 : c4168OooO0Oo.OooO00o()) {
                try {
                    Font fontBuild = new Font.Builder(resources, c4169OooO0o0.OooO0O0()).setWeight(c4169OooO0o0.OooO0o0()).setSlant(c4169OooO0o0.OooO0o() ? 1 : 0).setTtcIndex(c4169OooO0o0.OooO0OO()).setFontVariationSettings(c4169OooO0o0.OooO0Oo()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(OooOOOo(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0Oo(Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        try {
            FontFamily fontFamilyOooOOo0 = OooOOo0(cancellationSignal, oooO0OOArr, context.getContentResolver());
            if (fontFamilyOooOOo0 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyOooOOo0).setStyle(OooOOOo(fontFamilyOooOOo0, i).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ninja.engine.BC
    public Typeface OooO0o(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0o0(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da List<C4173oo00oOOO.OooO0OO[]> list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyOooOOo0 = OooOOo0(cancellationSignal, list.get(0), contentResolver);
            if (fontFamilyOooOOo0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyOooOOo0);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamilyOooOOo1 = OooOOo0(cancellationSignal, list.get(i2), contentResolver);
                if (fontFamilyOooOOo1 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyOooOOo1);
                }
            }
            return customFallbackBuilder.setStyle(OooOOOo(fontFamilyOooOOo0, i).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ninja.engine.BC
    @InterfaceC0711Ka
    public Typeface OooO0oO(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ninja.engine.BC
    @InterfaceC1485da
    public Typeface OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    @Override // com.ninja.engine.BC
    public C4173oo00oOOO.OooO0OO OooOOO0(C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Font OooOOOo(@InterfaceC1485da FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iOooOOo = OooOOo(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iOooOOo2 = OooOOo(fontStyle, font2.getStyle());
            if (iOooOOo2 < iOooOOo) {
                font = font2;
                iOooOOo = iOooOOo2;
            }
        }
        return font;
    }
}
