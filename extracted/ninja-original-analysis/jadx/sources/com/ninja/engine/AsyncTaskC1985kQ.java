package com.ninja.engine;

import android.app.ProgressDialog;
import android.os.AsyncTask;
import com.app.framework.utils.ShellUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.ninja.engine.kQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class AsyncTaskC1985kQ extends AsyncTask<C5085rQ, Integer, C1823ic> {
    public C5085rQ OooO00o;
    public InterfaceC1816iQ OooO0O0;
    public ProgressDialog OooO0OO;
    public File OooO0Oo;

    public AsyncTaskC1985kQ(C5085rQ c5085rQ, File file, InterfaceC1816iQ interfaceC1816iQ) {
        OooO0o0(c5085rQ, interfaceC1816iQ, file);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f1 A[PHI: r6
      0x00f1: PHI (r6v6 int) = (r6v5 int), (r6v8 int), (r6v8 int) binds: [B:18:0x005d, B:22:0x006f, B:24:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r17v6, types: [java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.net.HttpURLConnection, java.net.URLConnection, javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @InterfaceC1485da
    public final C1823ic OooO00o(@InterfaceC1485da URL url, Map<String, String> map, @InterfaceC1485da C5085rQ.OooO00o oooO00o) throws Throwable {
        ?? r7;
        ?? r8;
        ?? r17;
        StringBuilder sb;
        boolean z = true;
        StringBuilder sb2 = new StringBuilder();
        int responseCode = -1;
        try {
            r8 = (HttpsURLConnection) url.openConnection();
            try {
                r8.setRequestMethod(oooO00o == C5085rQ.OooO00o.POST ? "POST" : "GET");
                r8.setConnectTimeout(33333);
                r8.setDoInput(true);
                r8.setDoOutput(true);
                OutputStream outputStream = r8.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                if (map != null) {
                    try {
                        try {
                            bufferedWriter.write(OooO0OO(map));
                        } catch (Throwable th) {
                            th = th;
                            r7 = r8;
                            if (r7 != 0) {
                                r7.disconnect();
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                    }
                }
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
                responseCode = r8.getResponseCode();
                if (responseCode == 200) {
                    try {
                        try {
                            if (r8.getHeaderField("X-xCode") == null) {
                                r17 = r8;
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(r17.getInputStream()));
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (z) {
                                        z = false;
                                    } else {
                                        sb2.append(ShellUtils.COMMAND_LINE_END);
                                    }
                                    sb2.append(line);
                                }
                            } else {
                                responseCode = Integer.parseInt(r8.getHeaderField("X-xCode"));
                                if (responseCode == 999) {
                                    String headerField = r8.getHeaderField("X-xF");
                                    long j = Integer.parseInt(r8.getHeaderField("X-xSz"));
                                    if (headerField != null) {
                                        File file = new File(this.OooO0Oo, headerField);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                        file.createNewFile();
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        InputStream inputStream = r8.getInputStream();
                                        byte[] bArr = new byte[C5090ra.OooOOO.OoooOo0];
                                        long j2 = 0;
                                        r8 = r8;
                                        try {
                                            while (true) {
                                                int i = inputStream.read(bArr);
                                                if (i <= 0) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i);
                                                ?? r18 = r8;
                                                j2 += (long) i;
                                                publishProgress(Integer.valueOf((int) ((j2 * 100.0f) / j)));
                                                r8 = r18;
                                                e.printStackTrace();
                                                if (r8 != 0) {
                                                    r8.disconnect();
                                                }
                                                return new C1823ic(responseCode, null, sb2.toString());
                                            }
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                            inputStream.close();
                                            sb2 = sb;
                                        } catch (Exception e2) {
                                            e = e2;
                                            r8 = r17;
                                            sb2 = sb;
                                            e.printStackTrace();
                                            if (r8 != 0) {
                                                r8.disconnect();
                                            }
                                        }
                                        r17 = r8;
                                        sb = new StringBuilder(headerField);
                                    } else {
                                        r17 = r8;
                                    }
                                } else {
                                    r17 = r8;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            r8 = url;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r7 = url;
                        if (r7 != 0) {
                            r7.disconnect();
                        }
                        throw th;
                    }
                } else {
                    r17 = r8;
                }
                r17.disconnect();
            } catch (Exception e4) {
                e = e4;
            } catch (Throwable th3) {
                th = th3;
                url = r8;
            }
        } catch (Exception e5) {
            e = e5;
            r8 = 0;
        } catch (Throwable th4) {
            th = th4;
            r7 = 0;
        }
        return new C1823ic(responseCode, null, sb2.toString());
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C1823ic doInBackground(@InterfaceC1485da C5085rQ... c5085rQArr) {
        C5085rQ c5085rQ = this.OooO00o;
        return OooO00o(c5085rQ.OooO0O0, c5085rQ.OooO0OO, c5085rQ.OooO0Oo);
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
    public void onPostExecute(C1823ic c1823ic) {
        super.onPostExecute(c1823ic);
        ProgressDialog progressDialog = this.OooO0OO;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
        this.OooO0O0.OooO00o(c1823ic);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public void onProgressUpdate(@InterfaceC1485da Integer... numArr) {
        super.onProgressUpdate(numArr);
        this.OooO0OO.setProgress(numArr[0].intValue());
    }

    public final void OooO0o0(C5085rQ c5085rQ, InterfaceC1816iQ interfaceC1816iQ, File file) {
        this.OooO00o = c5085rQ;
        this.OooO0O0 = interfaceC1816iQ;
        this.OooO0Oo = file;
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        if (this.OooO00o.OooO00o != null) {
            ProgressDialog progressDialog = new ProgressDialog(this.OooO00o.OooO00o);
            this.OooO0OO = progressDialog;
            progressDialog.setProgressStyle(1);
            this.OooO0OO.setMax(100);
            this.OooO0OO.setTitle("Updating...");
            this.OooO0OO.setMessage("Updating, please wait...");
            this.OooO0OO.setIndeterminate(false);
            this.OooO0OO.setCancelable(false);
            this.OooO0OO.show();
        }
    }
}
