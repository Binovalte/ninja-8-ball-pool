package com.ninja.engine;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import com.app.framework.utils.ShellUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.ninja.engine.Ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC1063Ta extends AsyncTask<C5085rQ, Integer, C1823ic> {
    public boolean OooO00o = false;
    public C5085rQ OooO0O0;
    public ProgressDialog OooO0OO;
    public InterfaceC1816iQ OooO0Oo;

    public AsyncTaskC1063Ta(@InterfaceC1485da C5085rQ c5085rQ, @InterfaceC1485da InterfaceC1816iQ interfaceC1816iQ) {
        OooO0o(c5085rQ, interfaceC1816iQ);
    }

    public AsyncTaskC1063Ta OooO00o(boolean z) {
        this.OooO00o = z;
        return this;
    }

    @InterfaceC1485da
    public final C1823ic OooO0O0() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        int responseCode;
        StringBuilder sb = new StringBuilder();
        int i = -1;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            if (this.OooO00o) {
                OooO0oO("URI: " + this.OooO0O0.OooO0O0.toString());
            }
            httpsURLConnection = (HttpsURLConnection) this.OooO0O0.OooO0O0.openConnection();
            try {
                try {
                    C5085rQ.OooO00o oooO00o = this.OooO0O0.OooO0Oo;
                    C5085rQ.OooO00o oooO00o2 = C5085rQ.OooO00o.POST;
                    httpsURLConnection.setRequestMethod(oooO00o == oooO00o2 ? "POST" : "GET");
                    if (this.OooO00o) {
                        OooO0oO("Method: " + (this.OooO0O0.OooO0Oo == oooO00o2 ? "POST" : "GET"));
                    }
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    boolean z = true;
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpsURLConnection.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                    String strOooO0Oo = OooO0Oo(this.OooO0O0.OooO0OO);
                    if (this.OooO00o) {
                        OooO0oO("Params: " + strOooO0Oo);
                    }
                    bufferedWriter.write(strOooO0Oo);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStream.close();
                    responseCode = httpsURLConnection.getResponseCode();
                    try {
                        if (this.OooO00o) {
                            OooO0oO("RCode: " + responseCode);
                        }
                        if (responseCode != 200) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getErrorStream()));
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (z) {
                                    z = false;
                                } else {
                                    sb.append(ShellUtils.COMMAND_LINE_END);
                                }
                                sb.append(line);
                            }
                        } else {
                            int headerFieldInt = httpsURLConnection.getHeaderFieldInt("X-xCode", -1);
                            if (headerFieldInt != -1) {
                                try {
                                    if (this.OooO00o) {
                                        OooO0oO("xCode: " + headerFieldInt);
                                    }
                                    i = headerFieldInt;
                                } catch (Exception unused) {
                                    i = headerFieldInt;
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    responseCode = i;
                                }
                            } else {
                                i = responseCode;
                            }
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                            while (true) {
                                String line2 = bufferedReader2.readLine();
                                if (line2 == null) {
                                    break;
                                }
                                if (z) {
                                    z = false;
                                } else {
                                    sb.append(ShellUtils.COMMAND_LINE_END);
                                }
                                sb.append(line2);
                            }
                            responseCode = i;
                        }
                        httpsURLConnection.disconnect();
                    } catch (Exception unused2) {
                        i = responseCode;
                    }
                } catch (Exception unused3) {
                }
            } catch (Throwable th) {
                th = th;
                httpsURLConnection2 = httpsURLConnection;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception unused4) {
            httpsURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
        }
        sb.trimToSize();
        if (this.OooO00o) {
            OooO0oO("Body: " + sb.toString());
        }
        return new C1823ic(responseCode, null, sb.toString());
    }

    @Override // android.os.AsyncTask
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public C1823ic doInBackground(@InterfaceC1485da C5085rQ... c5085rQArr) {
        return OooO0O0();
    }

    @InterfaceC1485da
    public final String OooO0Oo(@InterfaceC0711Ka Map<String, String> map) throws UnsupportedEncodingException {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (z) {
                z = false;
            } else {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(entry.getKey(), InterfaceC4889ooooOoO.OooO00o));
            sb.append("=");
            sb.append(URLEncoder.encode(entry.getValue(), InterfaceC4889ooooOoO.OooO00o));
        }
        return sb.toString();
    }

    public final void OooO0o(C5085rQ c5085rQ, InterfaceC1816iQ interfaceC1816iQ) {
        this.OooO0O0 = c5085rQ;
        this.OooO0Oo = interfaceC1816iQ;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(@InterfaceC1485da C1823ic c1823ic) {
        super.onPostExecute(c1823ic);
        this.OooO0Oo.OooO00o(c1823ic);
        ProgressDialog progressDialog = this.OooO0OO;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        if (this.OooO0O0.OooO00o != null) {
            ProgressDialog progressDialog = new ProgressDialog(this.OooO0O0.OooO00o);
            this.OooO0OO = progressDialog;
            progressDialog.setTitle("Connecting...");
            this.OooO0OO.setMessage("Connecting, please wait...");
            this.OooO0OO.setIndeterminate(false);
            this.OooO0OO.setCancelable(false);
            this.OooO0OO.show();
        }
    }

    public final void OooO0oO(String str) {
    }
}
