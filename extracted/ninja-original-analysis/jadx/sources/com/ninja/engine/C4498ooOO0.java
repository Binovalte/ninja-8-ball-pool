package com.ninja.engine;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.ooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4498ooOO0 implements InterfaceC3414oO0oOo0<InputStream> {
    public static final int OooOoO = 5;
    public static final String OooOoO0 = "HttpUrlFetcher";

    @PH
    public static final String OooOoOO = "Location";

    @PH
    public static final int OooOoo = -1;

    @PH
    public static final OooO0O0 OooOoo0 = new OooO00o();
    public final C4334oo0o0oo0 OooOOoo;
    public volatile boolean OooOo;
    public final OooO0O0 OooOo0;
    public final int OooOo00;
    public HttpURLConnection OooOo0O;
    public InputStream OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.ooOO0$OooO00o */
    public static class OooO00o implements OooO0O0 {
        @Override // com.ninja.engine.C4498ooOO0.OooO0O0
        public HttpURLConnection OooO00o(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOO0$OooO0O0 */
    public interface OooO0O0 {
        HttpURLConnection OooO00o(URL url) throws IOException;
    }

    public C4498ooOO0(C4334oo0o0oo0 c4334oo0o0oo0, int i) {
        this(c4334oo0o0oo0, i, OooOoo0);
    }

    public static boolean OooO(int i) {
        return i / 100 == 3;
    }

    public static int OooO0o0(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            Log.isLoggable(OooOoO0, 3);
            return -1;
        }
    }

    public static boolean OooO0oo(int i) {
        return i / 100 == 2;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public Class<InputStream> OooO00o() {
        return InputStream.class;
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0O0() {
        InputStream inputStream = this.OooOo0o;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.OooOo0O;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.OooOo0O = null;
    }

    public final HttpURLConnection OooO0OO(URL url, Map<String, String> map) throws C4506ooOO00o0 {
        try {
            HttpURLConnection httpURLConnectionOooO00o = this.OooOo0.OooO00o(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionOooO00o.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionOooO00o.setConnectTimeout(this.OooOo00);
            httpURLConnectionOooO00o.setReadTimeout(this.OooOo00);
            httpURLConnectionOooO00o.setUseCaches(false);
            httpURLConnectionOooO00o.setDoInput(true);
            httpURLConnectionOooO00o.setInstanceFollowRedirects(false);
            return httpURLConnectionOooO00o;
        } catch (IOException e) {
            throw new C4506ooOO00o0("URL.openConnection threw", 0, e);
        }
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public EnumC3413oO0oOo OooO0Oo() {
        return EnumC3413oO0oOo.REMOTE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super InputStream> oooO00o) {
        StringBuilder sb;
        String str = OooOoO0;
        long jOooO0O0 = C4699ooo00O0.OooO0O0();
        try {
            try {
                oooO00o.OooO0o0(OooOO0(this.OooOOoo.OooO(), 0, null, this.OooOOoo.OooO0o0()));
                str = str;
                if (Log.isLoggable(OooOoO0, 2)) {
                    sb = new StringBuilder();
                    sb.append("Finished http url fetcher fetch in ");
                    double dOooO00o = C4699ooo00O0.OooO00o(jOooO0O0);
                    sb.append(dOooO00o);
                    str = dOooO00o;
                }
            } catch (IOException e) {
                Log.isLoggable(OooOoO0, 3);
                oooO00o.OooO0OO(e);
                str = str;
                if (Log.isLoggable(OooOoO0, 2)) {
                    sb = new StringBuilder();
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable(str, 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(C4699ooo00O0.OooO00o(jOooO0O0));
            }
            throw th;
        }
    }

    public final InputStream OooO0oO(HttpURLConnection httpURLConnection) throws C4506ooOO00o0 {
        InputStream inputStream;
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                inputStream = C3272oO0O00oo.OooO0O0(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable(OooOoO0, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Got non empty content encoding: ");
                    sb.append(httpURLConnection.getContentEncoding());
                }
                inputStream = httpURLConnection.getInputStream();
            }
            this.OooOo0o = inputStream;
            return this.OooOo0o;
        } catch (IOException e) {
            throw new C4506ooOO00o0("Failed to obtain InputStream", OooO0o0(httpURLConnection), e);
        }
    }

    public final InputStream OooOO0(URL url, int i, URL url2, Map<String, String> map) throws C4506ooOO00o0 {
        if (i >= 5) {
            throw new C4506ooOO00o0("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new C4506ooOO00o0("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionOooO0OO = OooO0OO(url, map);
        this.OooOo0O = httpURLConnectionOooO0OO;
        try {
            httpURLConnectionOooO0OO.connect();
            this.OooOo0o = this.OooOo0O.getInputStream();
            if (this.OooOo) {
                return null;
            }
            int iOooO0o0 = OooO0o0(this.OooOo0O);
            if (OooO0oo(iOooO0o0)) {
                return OooO0oO(this.OooOo0O);
            }
            if (!OooO(iOooO0o0)) {
                if (iOooO0o0 == -1) {
                    throw new C4506ooOO00o0(iOooO0o0);
                }
                try {
                    throw new C4506ooOO00o0(this.OooOo0O.getResponseMessage(), iOooO0o0);
                } catch (IOException e) {
                    throw new C4506ooOO00o0("Failed to get a response message", iOooO0o0, e);
                }
            }
            String headerField = this.OooOo0O.getHeaderField(OooOoOO);
            if (TextUtils.isEmpty(headerField)) {
                throw new C4506ooOO00o0("Received empty or null redirect url", iOooO0o0);
            }
            try {
                URL url3 = new URL(url, headerField);
                OooO0O0();
                return OooOO0(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new C4506ooOO00o0("Bad redirect url: " + headerField, iOooO0o0, e2);
            }
        } catch (IOException e3) {
            throw new C4506ooOO00o0("Failed to connect or obtain data", OooO0o0(this.OooOo0O), e3);
        }
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    public void cancel() {
        this.OooOo = true;
    }

    @PH
    public C4498ooOO0(C4334oo0o0oo0 c4334oo0o0oo0, int i, OooO0O0 oooO0O0) {
        this.OooOOoo = c4334oo0o0oo0;
        this.OooOo00 = i;
        this.OooOo0 = oooO0O0;
    }
}
