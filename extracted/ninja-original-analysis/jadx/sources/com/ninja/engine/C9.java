package com.ninja.engine;

import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class C9 {

    @InterfaceC1485da
    public final B9 OooO00o;

    @InterfaceC1485da
    public final InterfaceC5385w OooO0O0;

    public C9(@InterfaceC1485da B9 b9, @InterfaceC1485da InterfaceC5385w interfaceC5385w) {
        this.OooO00o = b9;
        this.OooO0O0 = interfaceC5385w;
    }

    @InterfaceC1612fK
    @InterfaceC0711Ka
    public final C1517e OooO00o(@InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
        Pair<EnumC3947oOooO0OO, InputStream> pairOooO0O0;
        if (str2 == null || (pairOooO0O0 = this.OooO00o.OooO0O0(str)) == null) {
            return null;
        }
        EnumC3947oOooO0OO enumC3947oOooO0OO = (EnumC3947oOooO0OO) pairOooO0O0.first;
        InputStream inputStream = (InputStream) pairOooO0O0.second;
        C<C1517e> cOooOoo0 = enumC3947oOooO0OO == EnumC3947oOooO0OO.ZIP ? C1649g.OooOoo0(new ZipInputStream(inputStream), str) : C1649g.OooOO0O(inputStream, str);
        if (cOooOoo0.OooO0O0() != null) {
            return cOooOoo0.OooO0O0();
        }
        return null;
    }

    @InterfaceC1485da
    @InterfaceC1612fK
    public final C<C1517e> OooO0O0(@InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
        C3487oOO00oo0.OooO00o("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC2021l interfaceC2021lOooO00o = this.OooO0O0.OooO00o(str);
                if (!interfaceC2021lOooO00o.o000OOo()) {
                    C<C1517e> c = new C<>(new IllegalArgumentException(interfaceC2021lOooO00o.Ooooo00()));
                    try {
                        interfaceC2021lOooO00o.close();
                    } catch (IOException e) {
                        C3487oOO00oo0.OooO0o("LottieFetchResult close failed ", e);
                    }
                    return c;
                }
                C<C1517e> cOooO0Oo = OooO0Oo(str, interfaceC2021lOooO00o.OoooooO(), interfaceC2021lOooO00o.OoooOoO(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(cOooO0Oo.OooO0O0() != null);
                C3487oOO00oo0.OooO00o(sb.toString());
                try {
                    interfaceC2021lOooO00o.close();
                } catch (IOException e2) {
                    C3487oOO00oo0.OooO0o("LottieFetchResult close failed ", e2);
                }
                return cOooO0Oo;
            } catch (Exception e3) {
                C<C1517e> c2 = new C<>(e3);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e4) {
                        C3487oOO00oo0.OooO0o("LottieFetchResult close failed ", e4);
                    }
                }
                return c2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    C3487oOO00oo0.OooO0o("LottieFetchResult close failed ", e5);
                }
            }
            throw th;
        }
    }

    @InterfaceC1485da
    @InterfaceC1612fK
    public C<C1517e> OooO0OO(@InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
        C1517e c1517eOooO00o = OooO00o(str, str2);
        if (c1517eOooO00o != null) {
            return new C<>(c1517eOooO00o);
        }
        C3487oOO00oo0.OooO00o("Animation for " + str + " not found in cache. Fetching from network.");
        return OooO0O0(str, str2);
    }

    @InterfaceC1485da
    public final C<C1517e> OooO0Oo(@InterfaceC1485da String str, @InterfaceC1485da InputStream inputStream, @InterfaceC0711Ka String str2, @InterfaceC0711Ka String str3) throws IOException {
        EnumC3947oOooO0OO enumC3947oOooO0OO;
        C<C1517e> cOooO0o;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str.split("\\?")[0].endsWith(".lottie")) {
            C3487oOO00oo0.OooO00o("Handling zip response.");
            enumC3947oOooO0OO = EnumC3947oOooO0OO.ZIP;
            cOooO0o = OooO0o(str, inputStream, str3);
        } else {
            C3487oOO00oo0.OooO00o("Received json response.");
            enumC3947oOooO0OO = EnumC3947oOooO0OO.JSON;
            cOooO0o = OooO0o0(str, inputStream, str3);
        }
        if (str3 != null && cOooO0o.OooO0O0() != null) {
            this.OooO00o.OooO0o(str, enumC3947oOooO0OO);
        }
        return cOooO0o;
    }

    @InterfaceC1485da
    public final C<C1517e> OooO0o(@InterfaceC1485da String str, @InterfaceC1485da InputStream inputStream, @InterfaceC0711Ka String str2) throws IOException {
        return str2 == null ? C1649g.OooOoo0(new ZipInputStream(inputStream), null) : C1649g.OooOoo0(new ZipInputStream(new FileInputStream(this.OooO00o.OooO0oO(str, inputStream, EnumC3947oOooO0OO.ZIP))), str);
    }

    @InterfaceC1485da
    public final C<C1517e> OooO0o0(@InterfaceC1485da String str, @InterfaceC1485da InputStream inputStream, @InterfaceC0711Ka String str2) throws IOException {
        return str2 == null ? C1649g.OooOO0O(inputStream, null) : C1649g.OooOO0O(new FileInputStream(new File(this.OooO00o.OooO0oO(str, inputStream, EnumC3947oOooO0OO.JSON).getAbsolutePath())), str);
    }
}
