package com.ninja.engine;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOooOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nFilePathComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1549#2:149\n1620#2,3:150\n*S KotlinDebug\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n*L\n133#1:149\n133#1:150,3\n*E\n"})
public class C3964oOooOOOo {
    @InterfaceC1993ka
    public static final File OooO00o(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        return new File(OooO0OO(file));
    }

    public static final int OooO0O0(String str) {
        int iO00OO0O0;
        char c = File.separatorChar;
        int iO00OO0O1 = C5051qw.o00OO0O0(str, c, 0, false, 4, null);
        if (iO00OO0O1 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iO00OO0O0 = C5051qw.o00OO0O0(str, c, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iO00OO0O2 = C5051qw.o00OO0O0(str, c, iO00OO0O0 + 1, false, 4, null);
            return iO00OO0O2 >= 0 ? iO00OO0O2 + 1 : str.length();
        }
        if (iO00OO0O1 > 0 && str.charAt(iO00OO0O1 - 1) == ':') {
            return iO00OO0O1 + 1;
        }
        if (iO00OO0O1 == -1 && C5051qw.o00oOOo(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    @InterfaceC1993ka
    public static final String OooO0OO(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        String path = file.getPath();
        C4897ooooo0.OooOOOO(path, "getPath(...)");
        String path2 = file.getPath();
        C4897ooooo0.OooOOOO(path2, "getPath(...)");
        String strSubstring = path.substring(0, OooO0O0(path2));
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean OooO0Oo(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        String path = file.getPath();
        C4897ooooo0.OooOOOO(path, "getPath(...)");
        return OooO0O0(path) > 0;
    }

    @InterfaceC1993ka
    public static final C3952oOooO0o0 OooO0o(@InterfaceC1993ka File file) {
        List listOooo00o;
        C4897ooooo0.OooOOOo(file, "<this>");
        String path = file.getPath();
        C4897ooooo0.OooOOO0(path);
        int iOooO0O0 = OooO0O0(path);
        String strSubstring = path.substring(0, iOooO0O0);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iOooO0O0);
        C4897ooooo0.OooOOOO(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            listOooo00o = C3114o0oooOoO.Oooo00o();
        } else {
            List listO00o0Oo = C5051qw.o00o0Oo(strSubstring2, new char[]{File.separatorChar}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(listO00o0Oo, 10));
            Iterator it = listO00o0Oo.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            listOooo00o = arrayList;
        }
        return new C3952oOooO0o0(new File(strSubstring), listOooo00o);
    }

    @InterfaceC1993ka
    public static final File OooO0o0(@InterfaceC1993ka File file, int i, int i2) {
        C4897ooooo0.OooOOOo(file, "<this>");
        return OooO0o(file).OooOO0(i, i2);
    }
}
