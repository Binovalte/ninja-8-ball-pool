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
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC1897jc extends AsyncTask<C5085rQ, Integer, C1823ic> {
    public C5085rQ OooO00o;
    public ProgressDialog OooO0O0;
    public InterfaceC1816iQ OooO0OO;

    public AsyncTaskC1897jc(@InterfaceC1485da C5085rQ c5085rQ, @InterfaceC0711Ka InterfaceC1816iQ interfaceC1816iQ) {
        OooO0o0(c5085rQ, interfaceC1816iQ);
    }

    @InterfaceC1485da
    public final C1823ic OooO00o() throws Throwable {
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder();
        int responseCode = -1;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) this.OooO00o.OooO0O0.openConnection();
            try {
                httpURLConnection.setRequestMethod(this.OooO00o.OooO0Oo == C5085rQ.OooO00o.POST ? "POST" : "GET");
                httpURLConnection.setConnectTimeout(5555);
                httpURLConnection.setReadTimeout(5555);
                boolean z = true;
                httpURLConnection.setDoInput(true);
                if (this.OooO00o.OooO0OO != null) {
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                    bufferedWriter.write(OooO0OO(this.OooO00o.OooO0OO));
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    outputStream.close();
                }
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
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
                    if (httpURLConnection.getHeaderField("X-xCode") != null) {
                        responseCode = Integer.parseInt(httpURLConnection.getHeaderField("X-xCode"));
                    }
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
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
                }
            } catch (Exception unused) {
                if (httpURLConnection != null) {
                    break;
                }
                sb.trimToSize();
                return new C1823ic(responseCode, null, sb.toString());
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception unused2) {
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
        }
        httpURLConnection.disconnect();
        sb.trimToSize();
        return new C1823ic(responseCode, null, sb.toString());
    }

    @Override // android.os.AsyncTask
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C1823ic doInBackground(@InterfaceC1485da C5085rQ... c5085rQArr) {
        return OooO00o();
    }

    @InterfaceC1485da
    public final String OooO0OO(@InterfaceC1485da Map<String, String> map) throws UnsupportedEncodingException {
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

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(@InterfaceC1485da C1823ic c1823ic) {
        super.onPostExecute(c1823ic);
        this.OooO0OO.OooO00o(c1823ic);
        this.OooO0O0.cancel();
    }

    public final void OooO0o0(C5085rQ c5085rQ, InterfaceC1816iQ interfaceC1816iQ) {
        this.OooO00o = c5085rQ;
        this.OooO0OO = interfaceC1816iQ;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        if (this.OooO00o.OooO00o != null) {
            ProgressDialog progressDialog = new ProgressDialog(this.OooO00o.OooO00o);
            this.OooO0O0 = progressDialog;
            progressDialog.setTitle("Connecting...");
            this.OooO0O0.setMessage("Connecting, please wait...");
            this.OooO0O0.setIndeterminate(false);
            this.OooO0O0.setCancelable(false);
            this.OooO0O0.show();
        }
    }
}
