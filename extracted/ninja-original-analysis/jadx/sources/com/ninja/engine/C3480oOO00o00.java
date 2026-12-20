package com.ninja.engine;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.ninja.engine.oOO00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3480oOO00o00 implements InterfaceC5385w {
    @Override // com.ninja.engine.InterfaceC5385w
    @InterfaceC1485da
    public InterfaceC2021l OooO00o(@InterfaceC1485da String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C3477oOO00Ooo(httpURLConnection);
    }
}
