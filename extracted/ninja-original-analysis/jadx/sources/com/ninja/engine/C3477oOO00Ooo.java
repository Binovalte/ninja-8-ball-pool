package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.ninja.engine.oOO00Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3477oOO00Ooo implements InterfaceC2021l {

    @InterfaceC1485da
    public final HttpURLConnection OooOOoo;

    public C3477oOO00Ooo(@InterfaceC1485da HttpURLConnection httpURLConnection) {
        this.OooOOoo = httpURLConnection;
    }

    public final String OooO00o(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // com.ninja.engine.InterfaceC2021l
    @InterfaceC0711Ka
    public String OoooOoO() {
        return this.OooOOoo.getContentType();
    }

    @Override // com.ninja.engine.InterfaceC2021l
    @InterfaceC0711Ka
    public String Ooooo00() {
        try {
            if (o000OOo()) {
                return null;
            }
            return "Unable to fetch " + this.OooOOoo.getURL() + ". Failed with " + this.OooOOoo.getResponseCode() + ShellUtils.COMMAND_LINE_END + OooO00o(this.OooOOoo);
        } catch (IOException e) {
            C3487oOO00oo0.OooO0o("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // com.ninja.engine.InterfaceC2021l
    @InterfaceC1485da
    public InputStream OoooooO() throws IOException {
        return this.OooOOoo.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.OooOOoo.disconnect();
    }

    @Override // com.ninja.engine.InterfaceC2021l
    public boolean o000OOo() {
        try {
            return this.OooOOoo.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
