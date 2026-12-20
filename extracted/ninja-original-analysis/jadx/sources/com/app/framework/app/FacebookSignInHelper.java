package com.app.framework.app;

import android.net.Uri;
import android.util.Base64;
import com.app.framework.core.env.BEnvironment;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.C5090ra;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FacebookSignInHelper {
    private static final String FB_APP_ID = "165073083517174";
    private static final String GAME_PACKAGE = "com.miniclip.eightballpool";
    private static final String PREFS_FILE = "com.facebook.AccessTokenManager.SharedPreferences";
    private static final String PREFS_KEY = "com.facebook.AccessTokenManager.CachedAccessToken";
    private static final String TAG = "FBSignInHelper";

    private static JSONObject buildAccessTokenJson(String str, String str2, long j, long j2, long j3, Collection<String> collection) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 3);
        jSONObject.put("token", str);
        jSONObject.put("appID", "165073083517174");
        jSONObject.put("userID", str2);
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("permissions", jSONArray);
        jSONObject.put("declinedPermissions", new JSONArray());
        jSONObject.put("expiredPermissions", new JSONArray());
        jSONObject.put("tokenSource", "WEB_VIEW");
        jSONObject.put("expirationTime", j);
        jSONObject.put("lastRefreshTime", j2);
        jSONObject.put("dataAccessExpirationTime", j3);
        jSONObject.put("graph_domain", "facebook");
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void cacheTokenFromRedirect(Uri uri, int i) {
        byte b;
        try {
            String fragment = uri.getFragment();
            if (fragment == null) {
                fragment = uri.getQuery();
            }
            if (fragment == null) {
                uri.toString();
                return;
            }
            String[] strArrSplit = fragment.split("&");
            int length = strArrSplit.length;
            String strExtractUserIdFromSignedRequest = null;
            int i2 = 0;
            long j = 5183944;
            String str = null;
            int i3 = 0;
            long j2 = 0;
            while (i3 < length) {
                String str2 = strArrSplit[i3];
                int iIndexOf = str2.indexOf(61);
                if (iIndexOf >= 1) {
                    String strSubstring = str2.substring(i2, iIndexOf);
                    String strDecode = Uri.decode(str2.substring(iIndexOf + 1));
                    switch (strSubstring.hashCode()) {
                        case -1938933922:
                            if (!strSubstring.equals("access_token")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case -833810928:
                            if (!strSubstring.equals("expires_in")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case -147132913:
                            if (!strSubstring.equals("user_id")) {
                                b = -1;
                            } else {
                                b = 1;
                            }
                            break;
                        case -29832777:
                            if (!strSubstring.equals("data_access_expiration_time")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        case 1991322732:
                            if (!strSubstring.equals("signed_request")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        str = strDecode;
                    } else if (b == 1) {
                        strExtractUserIdFromSignedRequest = strDecode;
                    } else if (b == 2) {
                        j = Long.parseLong(strDecode);
                    } else if (b == 3) {
                        try {
                            j2 = Long.parseLong(strDecode);
                        } catch (Exception unused) {
                        }
                    } else if (b == 4 && strExtractUserIdFromSignedRequest == null) {
                        strExtractUserIdFromSignedRequest = extractUserIdFromSignedRequest(strDecode);
                    }
                }
                i3++;
                i2 = 0;
            }
            if (str == null) {
                return;
            }
            String str3 = strExtractUserIdFromSignedRequest == null ? C3819oOoO0oo.OooO00o : strExtractUserIdFromSignedRequest;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j3 = (j * 1000) + jCurrentTimeMillis;
            writeToVirtualPrefs(buildAccessTokenJson(str, str3, j3, jCurrentTimeMillis, j2 > 0 ? j2 * 1000 : j3, Arrays.asList("public_profile", C5090ra.o00000O0)).toString(), i);
        } catch (Exception unused2) {
        }
    }

    private static String extractUserIdFromSignedRequest(String str) {
        try {
            String[] strArrSplit = str.split("\\.", 2);
            if (strArrSplit.length < 2) {
                return null;
            }
            return new JSONObject(new String(Base64.decode(strArrSplit[1].replace('-', '+').replace('_', '/'), 0), StandardCharsets.UTF_8)).optString("user_id", null);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    private static void writeToVirtualPrefs(String str, int i) throws IOException {
        File file = new File(BEnvironment.getDataDir("com.miniclip.eightballpool", i), "shared_prefs");
        if (!file.exists() && !file.mkdirs()) {
            file.toString();
        }
        File file2 = new File(file, "com.facebook.AccessTokenManager.SharedPreferences.xml");
        String str2 = "<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\n<map>\n    <string name=\"com.facebook.AccessTokenManager.CachedAccessToken\">" + str.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;") + "</string>\n</map>\n";
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2), StandardCharsets.UTF_8);
        try {
            outputStreamWriter.write(str2);
            outputStreamWriter.close();
            file2.getAbsolutePath();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
