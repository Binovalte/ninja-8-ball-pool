package com.ninja.engine;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.Fk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0576Fk extends AbstractC3582oOOO0oO0 {
    public File OooO0OO;

    public C0576Fk(@InterfaceC0711Ka AbstractC3582oOOO0oO0 abstractC3582oOOO0oO0, File file) {
        super(abstractC3582oOOO0oO0);
        this.OooO0OO = file;
    }

    public static String OooOo(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iLastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    public static boolean OooOo0o(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zOooOo0o = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zOooOo0o &= OooOo0o(file2);
                }
                if (!file2.delete()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to delete ");
                    sb.append(file2);
                    zOooOo0o = false;
                }
            }
        }
        return zOooOo0o;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO00o() {
        return this.OooO0OO.canRead();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0O0() {
        return this.OooO0OO.canWrite();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public AbstractC3582oOOO0oO0 OooO0OO(String str) {
        File file = new File(this.OooO0OO, str);
        if (file.isDirectory() || file.mkdir()) {
            return new C0576Fk(this, file);
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public AbstractC3582oOOO0oO0 OooO0Oo(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.OooO0OO, str2);
        try {
            file.createNewFile();
            return new C0576Fk(this, file);
        } catch (IOException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to createFile: ");
            sb.append(e);
            return null;
        }
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0o() {
        return this.OooO0OO.exists();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0o0() {
        OooOo0o(this.OooO0OO);
        return this.OooO0OO.delete();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public String OooOO0O() {
        return this.OooO0OO.getName();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public Uri OooOOO() {
        return Uri.fromFile(this.OooO0OO);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public String OooOOO0() {
        if (this.OooO0OO.isDirectory()) {
            return null;
        }
        return OooOo(this.OooO0OO.getName());
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOOO() {
        return this.OooO0OO.isDirectory();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOo() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOo0() {
        return this.OooO0OO.isFile();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public long OooOOoo() {
        return this.OooO0OO.lastModified();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public AbstractC3582oOOO0oO0[] OooOo0() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = this.OooO0OO.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                arrayList.add(new C0576Fk(this, file));
            }
        }
        return (AbstractC3582oOOO0oO0[]) arrayList.toArray(new AbstractC3582oOOO0oO0[arrayList.size()]);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public long OooOo00() {
        return this.OooO0OO.length();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOo0O(String str) {
        File file = new File(this.OooO0OO.getParentFile(), str);
        if (!this.OooO0OO.renameTo(file)) {
            return false;
        }
        this.OooO0OO = file;
        return true;
    }
}
