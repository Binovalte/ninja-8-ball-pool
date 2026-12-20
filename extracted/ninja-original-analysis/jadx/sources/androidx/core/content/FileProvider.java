package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.C5360vb;
import com.ninja.engine.EK;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC4385oo0ooo;
import com.ninja.engine.PH;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    public static final String OooOo = "android.support.FILE_PROVIDER_PATHS";
    public static final String OooOoO = "files-path";
    public static final String OooOoO0 = "root-path";
    public static final String OooOoOO = "cache-path";
    public static final String OooOoo = "external-files-path";
    public static final String OooOoo0 = "external-path";
    public static final String OooOooO = "external-cache-path";
    public static final String OooOooo = "external-media-path";
    public static final String Oooo000 = "name";
    public static final String Oooo00O = "path";
    public static final String Oooo00o = "displayName";

    @InterfaceC1485da
    public final Object OooOOoo;

    @InterfaceC4385oo0ooo("mLock")
    @InterfaceC0711Ka
    public OooO0O0 OooOo0;

    @InterfaceC4385oo0ooo("mLock")
    public String OooOo00;
    public final int OooOo0O;
    public static final String[] OooOo0o = {"_display_name", "_size"};
    public static final File Oooo0 = new File("/");

    @InterfaceC4385oo0ooo("sCache")
    public static final HashMap<String, OooO0O0> Oooo0O0 = new HashMap<>();

    @InterfaceC1300am(21)
    public static class OooO00o {
        public static File[] OooO00o(Context context) {
            return context.getExternalMediaDirs();
        }
    }

    public interface OooO0O0 {
        File getFileForUri(Uri uri);

        Uri getUriForFile(File file);
    }

    public static class OooO0OO implements OooO0O0 {
        public final String OooO00o;
        public final HashMap<String, File> OooO0O0 = new HashMap<>();

        public OooO0OO(String str) {
            this.OooO00o = str;
        }

        public void OooO00o(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.OooO0O0.put(str, file.getCanonicalFile());
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
            }
        }

        public final boolean OooO0O0(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
            String strOooOO0o = FileProvider.OooOO0o(str);
            String strOooOO0o2 = FileProvider.OooOO0o(str2);
            if (!strOooOO0o.equals(strOooOO0o2)) {
                if (!strOooOO0o.startsWith(strOooOO0o2 + '/')) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.content.FileProvider.OooO0O0
        public File getFileForUri(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.OooO0O0.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (OooO0O0(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // androidx.core.content.FileProvider.OooO0O0
        public Uri getUriForFile(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.OooO0O0.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (OooO0O0(canonicalPath, path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = entry.getValue().getPath();
                boolean zEndsWith = path2.endsWith("/");
                int length = path2.length();
                if (!zEndsWith) {
                    length++;
                }
                return new Uri.Builder().scheme("content").authority(this.OooO00o).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(canonicalPath.substring(length), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }
    }

    public FileProvider() {
        this(0);
    }

    @InterfaceC1485da
    @SuppressLint({"StreamFiles"})
    public static Uri OooO(@InterfaceC1485da Context context, @InterfaceC1485da String str, @InterfaceC1485da File file, @InterfaceC1485da String str2) {
        return OooO0oo(context, str, file).buildUpon().appendQueryParameter(Oooo00o, str2).build();
    }

    public static File OooO0O0(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    public static Object[] OooO0OO(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    public static String[] OooO0Oo(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    @PH
    public static XmlResourceParser OooO0o0(Context context, String str, @InterfaceC0711Ka ProviderInfo providerInfo, int i) {
        if (providerInfo == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        if (providerInfo.metaData == null && i != 0) {
            Bundle bundle = new Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt(OooOo, i);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), OooOo);
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    }

    public static OooO0O0 OooO0oO(Context context, String str, int i) {
        OooO0O0 oooO0O0OooOO0O;
        HashMap<String, OooO0O0> map = Oooo0O0;
        synchronized (map) {
            try {
                oooO0O0OooOO0O = map.get(str);
                if (oooO0O0OooOO0O == null) {
                    try {
                        try {
                            oooO0O0OooOO0O = OooOO0O(context, str, i);
                            map.put(str, oooO0O0OooOO0O);
                        } catch (IOException e) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                        }
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0O0OooOO0O;
    }

    public static Uri OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da String str, @InterfaceC1485da File file) {
        return OooO0oO(context, str, 0).getUriForFile(file);
    }

    public static int OooOO0(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    public static OooO0O0 OooOO0O(Context context, String str, int i) throws XmlPullParserException, IOException {
        OooO0OO oooO0OO = new OooO0OO(str);
        XmlResourceParser xmlResourceParserOooO0o0 = OooO0o0(context, str, context.getPackageManager().resolveContentProvider(str, 128), i);
        while (true) {
            int next = xmlResourceParserOooO0o0.next();
            if (next == 1) {
                return oooO0OO;
            }
            if (next == 2) {
                String name = xmlResourceParserOooO0o0.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserOooO0o0.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserOooO0o0.getAttributeValue(null, "path");
                if (OooOoO0.equals(name)) {
                    externalStorageDirectory = Oooo0;
                } else if (OooOoO.equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if (OooOoOO.equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if (OooOoo0.equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if (OooOoo.equals(name)) {
                    File[] fileArrOooOOO = C3284oO0O0oO.OooOOO(context, null);
                    if (fileArrOooOOO.length > 0) {
                        externalStorageDirectory = fileArrOooOOO[0];
                    }
                } else if (OooOooO.equals(name)) {
                    File[] fileArrOooOOO0 = C3284oO0O0oO.OooOOO0(context);
                    if (fileArrOooOOO0.length > 0) {
                        externalStorageDirectory = fileArrOooOOO0[0];
                    }
                } else if (OooOooo.equals(name)) {
                    File[] fileArrOooO00o = OooO00o.OooO00o(context);
                    if (fileArrOooO00o.length > 0) {
                        externalStorageDirectory = fileArrOooO00o[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    oooO0OO.OooO00o(attributeValue, OooO0O0(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    @InterfaceC1485da
    public static String OooOO0o(@InterfaceC1485da String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    @InterfaceC1485da
    public final OooO0O0 OooO0o() {
        OooO0O0 oooO0O0;
        synchronized (this.OooOOoo) {
            try {
                C5360vb.OooO0o0(this.OooOo00, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                if (this.OooOo0 == null) {
                    this.OooOo0 = OooO0oO(getContext(), this.OooOo00, this.OooOo0O);
                }
                oooO0O0 = this.OooOo0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0O0;
    }

    @Override // android.content.ContentProvider
    @InterfaceC2877o0o000O0
    public void attachInfo(@InterfaceC1485da Context context, @InterfaceC1485da ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority.split(";")[0];
        synchronized (this.OooOOoo) {
            this.OooOo00 = str;
        }
        HashMap<String, OooO0O0> map = Oooo0O0;
        synchronized (map) {
            map.remove(str);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@InterfaceC1485da Uri uri, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr) {
        return OooO0o().getFileForUri(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public String getType(@InterfaceC1485da Uri uri) {
        File fileForUri = OooO0o().getFileForUri(uri);
        int iLastIndexOf = fileForUri.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileForUri.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    @InterfaceC0711Ka
    public String getTypeAnonymous(@InterfaceC1485da Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(@InterfaceC1485da Uri uri, @InterfaceC1485da ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public ParcelFileDescriptor openFile(@InterfaceC1485da Uri uri, @InterfaceC1485da String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(OooO0o().getFileForUri(uri), OooOO0(str));
    }

    @Override // android.content.ContentProvider
    @InterfaceC1485da
    public Cursor query(@InterfaceC1485da Uri uri, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr2, @InterfaceC0711Ka String str2) {
        int i;
        File fileForUri = OooO0o().getFileForUri(uri);
        String queryParameter = uri.getQueryParameter(Oooo00o);
        if (strArr == null) {
            strArr = OooOo0o;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = queryParameter == null ? fileForUri.getName() : queryParameter;
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i2] = "_size";
                    i = i2 + 1;
                    objArr[i2] = Long.valueOf(fileForUri.length());
                }
            }
            i2 = i;
        }
        String[] strArrOooO0Oo = OooO0Oo(strArr3, i2);
        Object[] objArrOooO0OO = OooO0OO(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrOooO0Oo, 1);
        matrixCursor.addRow(objArrOooO0OO);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(@InterfaceC1485da Uri uri, @InterfaceC1485da ContentValues contentValues, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    public FileProvider(@EK int i) {
        this.OooOOoo = new Object();
        this.OooOo0O = i;
    }
}
