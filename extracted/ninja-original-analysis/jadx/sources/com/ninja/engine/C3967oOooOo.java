package com.ninja.engine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,473:1\n1#2:474\n1284#3,3:475\n*S KotlinDebug\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n*L\n347#1:475,3\n*E\n"})
public class C3967oOooOo extends C3968oOooOo0 {

    /* JADX INFO: renamed from: com.ninja.engine.oOooOo$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4244oo0OO0oo {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(2);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Void Ooooo00(@InterfaceC1993ka File file, @InterfaceC1993ka IOException iOException) throws IOException {
            C4897ooooo0.OooOOOo(file, "<anonymous parameter 0>");
            C4897ooooo0.OooOOOo(iOException, "exception");
            throw iOException;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOo$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4244oo0OO0oo<File, IOException, C1736hE> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<File, IOException, EnumC0943Pb> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super File, ? super IOException, ? extends EnumC0943Pb> interfaceC4244oo0OO0oo) {
            super(2);
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        public final void OooO0OO(@InterfaceC1993ka File file, @InterfaceC1993ka IOException iOException) throws C2154my {
            C4897ooooo0.OooOOOo(file, "f");
            C4897ooooo0.OooOOOo(iOException, "e");
            if (this.OooOo00.Ooooo00(file, iOException) == EnumC0943Pb.TERMINATE) {
                throw new C2154my(file);
            }
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ C1736hE Ooooo00(File file, IOException iOException) throws C2154my {
            OooO0OO(file, iOException);
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC1993ka
    public static final File Oooo(@InterfaceC1993ka File file, @InterfaceC1993ka File file2, boolean z, int i) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "target");
        if (!file.exists()) {
            throw new W9(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists()) {
            if (!z) {
                throw new C3943oOooO000(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new C3943oOooO000(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (!file.isDirectory()) {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    C2846o0Ooo00.OooOO0O(fileInputStream, fileOutputStream, i);
                    C3078o0ooO0oo.OooO00o(fileOutputStream, null);
                    C3078o0ooO0oo.OooO00o(fileInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C3078o0ooO0oo.OooO00o(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    C3078o0ooO0oo.OooO00o(fileInputStream, th3);
                    throw th4;
                }
            }
        } else if (!file2.mkdirs()) {
            throw new C3940oOooO(file, file2, "Failed to create target directory.");
        }
        return file2;
    }

    public static final boolean Oooo0oO(@InterfaceC1993ka File file, @InterfaceC1993ka File file2, boolean z, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super File, ? super IOException, ? extends EnumC0943Pb> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "target");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "onError");
        if (!file.exists()) {
            return interfaceC4244oo0OO0oo.Ooooo00(file, new W9(file, null, "The source file doesn't exist.", 2, null)) != EnumC0943Pb.TERMINATE;
        }
        try {
            for (File file3 : C3968oOooOo0.Oooo0o(file).OooOO0O(new OooO0O0(interfaceC4244oo0OO0oo))) {
                if (file3.exists()) {
                    File file4 = new File(file2, o00Oo0(file3, file));
                    if (file4.exists() && (!file3.isDirectory() || !file4.isDirectory())) {
                        if (z) {
                            if (file4.isDirectory()) {
                                if (!o000oOoO(file4)) {
                                }
                            } else if (!file4.delete()) {
                            }
                        }
                        if (interfaceC4244oo0OO0oo.Ooooo00(file4, new C3943oOooO000(file3, file4, "The destination file already exists.")) == EnumC0943Pb.TERMINATE) {
                            return false;
                        }
                    }
                    if (file3.isDirectory()) {
                        file4.mkdirs();
                    } else if (OoooO00(file3, file4, z, 0, 4, null).length() != file3.length() && interfaceC4244oo0OO0oo.Ooooo00(file3, new IOException("Source file wasn't copied completely, length of destination file differs.")) == EnumC0943Pb.TERMINATE) {
                        return false;
                    }
                } else if (interfaceC4244oo0OO0oo.Ooooo00(file3, new W9(file3, null, "The source file doesn't exist.", 2, null)) == EnumC0943Pb.TERMINATE) {
                    return false;
                }
            }
            return true;
        } catch (C2154my unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean Oooo0oo(File file, File file2, boolean z, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            interfaceC4244oo0OO0oo = OooO00o.OooOo00;
        }
        return Oooo0oO(file, file2, z, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Avoid creating temporary files in the default temp location with this function due to too wide permissions on the newly created file. Use kotlin.io.path.createTempFile instead or resort to java.io.File.createTempFile.")
    public static final File OoooO(@InterfaceC1993ka String str, @InterfaceC0687Ja String str2, @InterfaceC0687Ja File file) throws IOException {
        C4897ooooo0.OooOOOo(str, "prefix");
        File fileCreateTempFile = File.createTempFile(str, str2, file);
        C4897ooooo0.OooOOOO(fileCreateTempFile, "createTempFile(...)");
        return fileCreateTempFile;
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Avoid creating temporary directories in the default temp location with this function due to too wide permissions on the newly created directory. Use kotlin.io.path.createTempDirectory instead.")
    public static final File OoooO0(@InterfaceC1993ka String str, @InterfaceC0687Ja String str2, @InterfaceC0687Ja File file) throws IOException {
        C4897ooooo0.OooOOOo(str, "prefix");
        File fileCreateTempFile = File.createTempFile(str, str2, file);
        fileCreateTempFile.delete();
        if (fileCreateTempFile.mkdir()) {
            C4897ooooo0.OooOOO0(fileCreateTempFile);
            return fileCreateTempFile;
        }
        throw new IOException("Unable to create temporary directory " + fileCreateTempFile + '.');
    }

    public static /* synthetic */ File OoooO00(File file, File file2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 8192;
        }
        return Oooo(file, file2, z, i);
    }

    public static /* synthetic */ File OoooO0O(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "tmp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return OoooO0(str, str2, file);
    }

    public static /* synthetic */ File OoooOO0(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "tmp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return OoooO(str, str2, file);
    }

    public static final boolean OoooOOO(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "other");
        C3952oOooO0o0 c3952oOooO0o0OooO0o = C3964oOooOOOo.OooO0o(file);
        C3952oOooO0o0 c3952oOooO0o0OooO0o2 = C3964oOooOOOo.OooO0o(file2);
        if (c3952oOooO0o0OooO0o2.OooO()) {
            return C4897ooooo0.OooO0oO(file, file2);
        }
        int iOooO0oo = c3952oOooO0o0OooO0o.OooO0oo() - c3952oOooO0o0OooO0o2.OooO0oo();
        if (iOooO0oo < 0) {
            return false;
        }
        return c3952oOooO0o0OooO0o.OooO0oO().subList(iOooO0oo, c3952oOooO0o0OooO0o.OooO0oo()).equals(c3952oOooO0o0OooO0o2.OooO0oO());
    }

    public static final boolean OoooOOo(@InterfaceC1993ka File file, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(str, "other");
        return OoooOOO(file, new File(str));
    }

    @InterfaceC1993ka
    public static final String OoooOo0(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        String name = file.getName();
        C4897ooooo0.OooOOOO(name, "getName(...)");
        return C5051qw.o00oOO(name, '.', "");
    }

    @InterfaceC1993ka
    public static final String OoooOoO(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        char c = File.separatorChar;
        String path = file.getPath();
        C4897ooooo0.OooOOOO(path, "getPath(...)");
        return c != '/' ? C4989pw.o000oo00(path, c, '/', false, 4, null) : path;
    }

    @InterfaceC1993ka
    public static final String OoooOoo(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        String name = file.getName();
        C4897ooooo0.OooOOOO(name, "getName(...)");
        return C5051qw.o00oOoO(name, ".", null, 2, null);
    }

    @InterfaceC1993ka
    public static final File Ooooo00(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C3952oOooO0o0 c3952oOooO0o0OooO0o = C3964oOooOOOo.OooO0o(file);
        File fileOooO0o0 = c3952oOooO0o0OooO0o.OooO0o0();
        List<File> listOooooO0 = OooooO0(c3952oOooO0o0OooO0o.OooO0oO());
        String str = File.separator;
        C4897ooooo0.OooOOOO(str, "separator");
        return OoooooO(fileOooO0o0, C3124o0ooooo0.o00OO00o(listOooooO0, str, null, null, 0, null, null, 62, null));
    }

    public static final C3952oOooO0o0 Ooooo0o(C3952oOooO0o0 c3952oOooO0o0) {
        return new C3952oOooO0o0(c3952oOooO0o0.OooO0o0(), OooooO0(c3952oOooO0o0.OooO0oO()));
    }

    public static final List<File> OooooO0(List<? extends File> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (!C4897ooooo0.OooO0oO(name, ".")) {
                if (!C4897ooooo0.OooO0oO(name, "..") || arrayList.isEmpty() || C4897ooooo0.OooO0oO(((File) C3124o0ooooo0.o00OO0O(arrayList)).getName(), "..")) {
                    arrayList.add(file);
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final File OooooOO(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "base");
        return new File(o00Oo0(file, file2));
    }

    @InterfaceC0687Ja
    public static final File OooooOo(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "base");
        String strO00Ooo = o00Ooo(file, file2);
        if (strO00Ooo != null) {
            return new File(strO00Ooo);
        }
        return null;
    }

    @InterfaceC1993ka
    public static final File Oooooo(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "relative");
        if (C3964oOooOOOo.OooO0Oo(file2)) {
            return file2;
        }
        String string = file.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!C5051qw.o00oOOo(string, c, false, 2, null)) {
                return new File(string + c + file2);
            }
        }
        return new File(string + file2);
    }

    @InterfaceC1993ka
    public static final File Oooooo0(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "base");
        String strO00Ooo = o00Ooo(file, file2);
        return strO00Ooo != null ? new File(strO00Ooo) : file;
    }

    @InterfaceC1993ka
    public static final File OoooooO(@InterfaceC1993ka File file, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(str, "relative");
        return Oooooo(file, new File(str));
    }

    @InterfaceC1993ka
    public static final File Ooooooo(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "relative");
        C3952oOooO0o0 c3952oOooO0o0OooO0o = C3964oOooOOOo.OooO0o(file);
        return Oooooo(Oooooo(c3952oOooO0o0OooO0o.OooO0o0(), c3952oOooO0o0OooO0o.OooO0oo() == 0 ? new File("..") : c3952oOooO0o0OooO0o.OooOO0(0, c3952oOooO0o0OooO0o.OooO0oo() - 1)), file2);
    }

    public static final boolean o000oOoO(@InterfaceC1993ka File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        while (true) {
            boolean z = true;
            for (File file2 : C3968oOooOo0.Oooo0o0(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static final boolean o00O0O(@InterfaceC1993ka File file, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(str, "other");
        return ooOO(file, new File(str));
    }

    @InterfaceC1993ka
    public static final String o00Oo0(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "base");
        String strO00Ooo = o00Ooo(file, file2);
        if (strO00Ooo != null) {
            return strO00Ooo;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + file2 + '.');
    }

    public static final String o00Ooo(File file, File file2) throws IOException {
        C3952oOooO0o0 c3952oOooO0o0Ooooo0o = Ooooo0o(C3964oOooOOOo.OooO0o(file));
        C3952oOooO0o0 c3952oOooO0o0Ooooo0o2 = Ooooo0o(C3964oOooOOOo.OooO0o(file2));
        if (!C4897ooooo0.OooO0oO(c3952oOooO0o0Ooooo0o.OooO0o0(), c3952oOooO0o0Ooooo0o2.OooO0o0())) {
            return null;
        }
        int iOooO0oo = c3952oOooO0o0Ooooo0o2.OooO0oo();
        int iOooO0oo2 = c3952oOooO0o0Ooooo0o.OooO0oo();
        int iMin = Math.min(iOooO0oo2, iOooO0oo);
        int i = 0;
        while (i < iMin && C4897ooooo0.OooO0oO(c3952oOooO0o0Ooooo0o.OooO0oO().get(i), c3952oOooO0o0Ooooo0o2.OooO0oO().get(i))) {
            i++;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = iOooO0oo - 1;
        if (i <= i2) {
            while (!C4897ooooo0.OooO0oO(c3952oOooO0o0Ooooo0o2.OooO0oO().get(i2).getName(), "..")) {
                sb.append("..");
                if (i2 != i) {
                    sb.append(File.separatorChar);
                }
                if (i2 != i) {
                    i2--;
                }
            }
            return null;
        }
        if (i < iOooO0oo2) {
            if (i < iOooO0oo) {
                sb.append(File.separatorChar);
            }
            List listO000o0o0 = C3124o0ooooo0.o000o0o0(c3952oOooO0o0Ooooo0o.OooO0oO(), i);
            String str = File.separator;
            C4897ooooo0.OooOOOO(str, "separator");
            C3124o0ooooo0.o00O(listO000o0o0, sb, (str & 2) != 0 ? ", " : str, (str & 4) != 0 ? "" : null, (str & 8) == 0 ? null : "", (str & 16) != 0 ? -1 : 0, (str & 32) != 0 ? "..." : null, (str & 64) != 0 ? null : null);
        }
        return sb.toString();
    }

    @InterfaceC1993ka
    public static final File o0OoOo0(@InterfaceC1993ka File file, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(str, "relative");
        return Ooooooo(file, new File(str));
    }

    public static final boolean ooOO(@InterfaceC1993ka File file, @InterfaceC1993ka File file2) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(file2, "other");
        C3952oOooO0o0 c3952oOooO0o0OooO0o = C3964oOooOOOo.OooO0o(file);
        C3952oOooO0o0 c3952oOooO0o0OooO0o2 = C3964oOooOOOo.OooO0o(file2);
        if (C4897ooooo0.OooO0oO(c3952oOooO0o0OooO0o.OooO0o0(), c3952oOooO0o0OooO0o2.OooO0o0()) && c3952oOooO0o0OooO0o.OooO0oo() >= c3952oOooO0o0OooO0o2.OooO0oo()) {
            return c3952oOooO0o0OooO0o.OooO0oO().subList(0, c3952oOooO0o0OooO0o2.OooO0oo()).equals(c3952oOooO0o0OooO0o2.OooO0oO());
        }
        return false;
    }
}
