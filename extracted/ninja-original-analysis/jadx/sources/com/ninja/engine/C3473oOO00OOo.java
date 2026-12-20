package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oOO00OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3473oOO00OOo implements InterfaceC4504ooOO00Oo {
    public URLConnection OooOOoo;

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public InputStream OooO00o() {
        URLConnection uRLConnection = this.OooOOoo;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getErrorStream();
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public String OooO0O0(String str) {
        return this.OooOOoo.getHeaderField(str);
    }

    public final void OooO0OO(C3636oOOOoo00 c3636oOOOoo00) {
        HashMap<String, List<String>> mapOooOo0O = c3636oOOOoo00.OooOo0O();
        if (mapOooOo0O != null) {
            for (Map.Entry<String, List<String>> entry : mapOooOo0O.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value != null) {
                    Iterator<String> it = value.iterator();
                    while (it.hasNext()) {
                        this.OooOOoo.addRequestProperty(key, it.next());
                    }
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public void OooO0oo(C3636oOOOoo00 c3636oOOOoo00) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(c3636oOOOoo00.OooOooo()).openConnection();
        this.OooOOoo = uRLConnectionOpenConnection;
        uRLConnectionOpenConnection.setReadTimeout(c3636oOOOoo00.OooOoO0());
        this.OooOOoo.setConnectTimeout(c3636oOOOoo00.OooOOOO());
        this.OooOOoo.addRequestProperty(C3217oO00o.OooO0O0, String.format(Locale.ENGLISH, "bytes=%d-", Long.valueOf(c3636oOOOoo00.OooOOoo())));
        this.OooOOoo.addRequestProperty("User-Agent", c3636oOOOoo00.Oooo000());
        OooO0OO(c3636oOOOoo00);
        this.OooOOoo.connect();
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public Map<String, List<String>> OooOO0O() {
        return this.OooOOoo.getHeaderFields();
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
    public InterfaceC4504ooOO00Oo clone() {
        return new C3473oOO00OOo();
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public InputStream OooOOO0() throws IOException {
        return this.OooOOoo.getInputStream();
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public int OooOOo() throws IOException {
        URLConnection uRLConnection = this.OooOOoo;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public long OooOoO0() {
        try {
            return Long.parseLong(this.OooOOoo.getHeaderField("Content-Length"));
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // com.ninja.engine.InterfaceC4504ooOO00Oo
    public void close() {
    }
}
