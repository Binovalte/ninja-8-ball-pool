package com.ninja.engine;

import java.io.IOException;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPathUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1174:1\n26#2:1175\n26#2:1179\n1#3:1176\n1855#4,2:1177\n*S KotlinDebug\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n*L\n221#1:1175\n616#1:1179\n440#1:1177,2\n*E\n"})
public class C0549Ef extends C1044Se {
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path Ooooo00(String str) {
        C4897ooooo0.OooOOOo(str, "path");
        Path path = Paths.get(str, new String[0]);
        C4897ooooo0.OooOOOO(path, "get(...)");
        return path;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path Ooooo0o(String str, String... strArr) {
        C4897ooooo0.OooOOOo(str, "base");
        C4897ooooo0.OooOOOo(strArr, "subpaths");
        Path path = Paths.get(str, (String[]) Arrays.copyOf(strArr, strArr.length));
        C4897ooooo0.OooOOOO(path, "get(...)");
        return path;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OooooO0(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        Path absolutePath = path.toAbsolutePath();
        C4897ooooo0.OooOOOO(absolutePath, "toAbsolutePath(...)");
        return absolutePath;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final String OooooOO(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return path.toAbsolutePath().toString();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OooooOo(Path path, Path path2, boolean z) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C4897ooooo0.OooOOOO(pathCopy, "copy(...)");
        return pathCopy;
    }

    public static /* synthetic */ Path Oooooo(Path path, Path path2, boolean z, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            z = false;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C4897ooooo0.OooOOOO(pathCopy, "copy(...)");
        return pathCopy;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path Oooooo0(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        C4897ooooo0.OooOOOo(copyOptionArr, "options");
        Path pathCopy = Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C4897ooooo0.OooOOOO(pathCopy, "copy(...)");
        return pathCopy;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OoooooO(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateDirectories = Files.createDirectories(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateDirectories, "createDirectories(...)");
        return pathCreateDirectories;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path Ooooooo(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateDirectory = Files.createDirectory(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateDirectory, "createDirectory(...)");
        return pathCreateDirectory;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final /* synthetic */ <A extends BasicFileAttributes> A o000(Path path, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0o);
        BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) C1564ee.OooO00o(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        C4897ooooo0.OooOOOO(attributes, "readAttributes(...)");
        return (A) C1097Ue.OooO00o(attributes);
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    @InterfaceC3878oOoOo0oo
    public static final FileVisitor<Path> o00000(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3956oOooOO0, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        C3959oOooOO0O c3959oOooOO0O = new C3959oOooOO0O();
        interfaceC4234oo0OO00.OooOoO(c3959oOooOO0O);
        return c3959oOooOO0O.OooO0o0();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final /* synthetic */ <V extends FileAttributeView> V o000000(Path path, LinkOption... linkOptionArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0oO0);
        return (V) Files.getFileAttributeView(path, C0517Df.OooO00o(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final long o000000O(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.size(path);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final FileStore o000000o(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        FileStore fileStore = Files.getFileStore(path);
        C4897ooooo0.OooOOOO(fileStore, "getFileStore(...)");
        return fileStore;
    }

    public static /* synthetic */ void o00000O(Path path, String str, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "*";
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "glob");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream directoryStreamOooO00o = C0715Ke.OooO00o(directoryStreamNewDirectoryStream);
            C4897ooooo0.OooOOO0(directoryStreamOooO00o);
            Iterator it = directoryStreamOooO00o.iterator();
            while (it.hasNext()) {
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            C4631ooOoO000.OooO0OO(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final void o00000O0(Path path, String str, InterfaceC4234oo0OO00<? super Path, C1736hE> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "glob");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream directoryStreamOooO00o = C0715Ke.OooO00o(directoryStreamNewDirectoryStream);
            C4897ooooo0.OooOOO0(directoryStreamOooO00o);
            Iterator it = directoryStreamOooO00o.iterator();
            while (it.hasNext()) {
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            C4631ooOoO000.OooO0OO(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Object o00000OO(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "attribute");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        return Files.getAttribute(path, str, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @InterfaceC1993ka
    public static final String o00000Oo(@InterfaceC1993ka Path path) {
        String string;
        String strO00oOO;
        C4897ooooo0.OooOOOo(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null || (strO00oOO = C5051qw.o00oOO(string, '.', "")) == null) ? "" : strO00oOO;
    }

    @InterfaceC1993ka
    public static final String o00000oo(@InterfaceC1993ka Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        String separator = path.getFileSystem().getSeparator();
        if (C4897ooooo0.OooO0oO(separator, "/")) {
            return path.toString();
        }
        String string = path.toString();
        C4897ooooo0.OooOOO0(separator);
        return C4989pw.o000oo0(string, separator, "/", false, 4, null);
    }

    public static final String o0000O(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return path.toString();
    }

    @InterfaceC1993ka
    public static final String o0000O0(@InterfaceC1993ka Path path) {
        String string;
        String strO00oOoO;
        C4897ooooo0.OooOOOo(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null || (strO00oOoO = C5051qw.o00oOoO(string, ".", null, 2, null)) == null) ? "" : strO00oOoO;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final FileTime o0000O00(Path path, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        FileTime lastModifiedTime = Files.getLastModifiedTime(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        C4897ooooo0.OooOOOO(lastModifiedTime, "getLastModifiedTime(...)");
        return lastModifiedTime;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Set<PosixFilePermission> o0000OO(Path path, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        C4897ooooo0.OooOOOO(posixFilePermissions, "getPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000OOO(Path path, LinkOption... linkOptionArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        return Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000OOo(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.isExecutable(path);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000Oo(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.isReadable(path);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000Oo0(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.isHidden(path);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000OoO(Path path, LinkOption... linkOptionArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        return Files.isRegularFile(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    public static final String o0000Ooo(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return o00000oo(path);
    }

    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final List<Path> o0000o(@InterfaceC1993ka Path path, @InterfaceC1993ka String str) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "glob");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream directoryStreamOooO00o = C0715Ke.OooO00o(directoryStreamNewDirectoryStream);
            C4897ooooo0.OooOOO0(directoryStreamOooO00o);
            List<Path> listO00ooOO = C3124o0ooooo0.o00ooOO(directoryStreamOooO00o);
            C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
            return listO00ooOO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000o0(Path path, Path path2) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "other");
        return Files.isSameFile(path, path2);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000o0O(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.isSymbolicLink(path);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000o0o(Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.isWritable(path);
    }

    public static /* synthetic */ List o0000oO0(Path path, String str, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "*";
        }
        return o0000o(path, str);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o0000oOO(Path path, Path path2, boolean z) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C4897ooooo0.OooOOOO(pathMove, "move(...)");
        return pathMove;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o0000oOo(Path path, Path path2, CopyOption... copyOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        C4897ooooo0.OooOOOo(copyOptionArr, "options");
        Path pathMove = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C4897ooooo0.OooOOOO(pathMove, "move(...)");
        return pathMove;
    }

    @InterfaceC1993ka
    public static final String o0000oo(@InterfaceC1993ka Path path) {
        C4897ooooo0.OooOOOo(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }

    public static /* synthetic */ Path o0000oo0(Path path, Path path2, boolean z, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            z = false;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        CopyOption[] copyOptionArr = z ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C4897ooooo0.OooOOOO(pathMove, "move(...)");
        return pathMove;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0000ooO(Path path, LinkOption... linkOptionArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        return Files.notExists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    public static /* synthetic */ void o000O(Path path, FileVisitor fileVisitor, int i, boolean z, int i2, Object obj) throws IOException {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        o000O0oO(path, fileVisitor, i, z);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o000O0(Path path, Set<? extends PosixFilePermission> set) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(set, "value");
        Path posixFilePermissions = Files.setPosixFilePermissions(path, set);
        C4897ooooo0.OooOOOO(posixFilePermissions, "setPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o000O00(Path path, FileTime fileTime) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(fileTime, "value");
        Path lastModifiedTime = Files.setLastModifiedTime(path, fileTime);
        C4897ooooo0.OooOOOO(lastModifiedTime, "setLastModifiedTime(...)");
        return lastModifiedTime;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Map<String, Object> o000O000(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "attributes");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        Map<String, Object> attributes = Files.readAttributes(path, str, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        C4897ooooo0.OooOOOO(attributes, "readAttributes(...)");
        return attributes;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o000O00O(Path path, UserPrincipal userPrincipal) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(userPrincipal, "value");
        Path owner = Files.setOwner(path, userPrincipal);
        C4897ooooo0.OooOOOO(owner, "setOwner(...)");
        return owner;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final Path o000O0O(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "base");
        Path pathO000Ooo = o000Ooo(path, path2);
        return pathO000Ooo == null ? path : pathO000Ooo;
    }

    public static /* synthetic */ Object o000O0O0(Path path, String str, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "*";
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "glob");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream directoryStreamOooO00o = C0715Ke.OooO00o(directoryStreamNewDirectoryStream);
            C4897ooooo0.OooOOO0(directoryStreamOooO00o);
            Object objOooOoO = interfaceC4234oo0OO00.OooOoO(C3124o0ooooo0.o000O0o0(directoryStreamOooO00o));
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return objOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o000O0Oo(URI uri) {
        C4897ooooo0.OooOOOo(uri, "<this>");
        Path path = Paths.get(uri);
        C4897ooooo0.OooOOOO(path, "get(...)");
        return path;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final Path o000O0o(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "base");
        try {
            return C1196Yd.OooO00o.OooO00o(path, path2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage() + "\nthis path: " + path + "\nbase path: " + path2, e);
        }
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC3878oOoOo0oo
    public static final void o000O0o0(@InterfaceC1993ka Path path, int i, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3956oOooOO0, C1736hE> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "builderAction");
        o000O0oO(path, o00000(interfaceC4234oo0OO00), i, z);
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC3878oOoOo0oo
    public static final void o000O0oO(@InterfaceC1993ka Path path, @InterfaceC1993ka FileVisitor<Path> fileVisitor, int i, boolean z) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(fileVisitor, "visitor");
        Files.walkFileTree(path, z ? C5375vq.OooO0o(FileVisitOption.FOLLOW_LINKS) : C5433wq.OooOO0O(), i, fileVisitor);
    }

    public static /* synthetic */ void o000O0oo(Path path, int i, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        o000O0o0(path, i, z, interfaceC4234oo0OO00);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final UserPrincipal o000OO(Path path, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        return Files.getOwner(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    @InterfaceC3878oOoOo0oo
    public static final InterfaceC1367bq<Path> o000OO00(@InterfaceC1993ka Path path, @InterfaceC1993ka EnumC1899je... enumC1899jeArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(enumC1899jeArr, "options");
        return new C1489de(path, enumC1899jeArr);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final <T> T o000OO0O(Path path, String str, InterfaceC4234oo0OO00<? super InterfaceC1367bq<? extends Path>, ? extends T> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "glob");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream directoryStreamOooO00o = C0715Ke.OooO00o(directoryStreamNewDirectoryStream);
            C4897ooooo0.OooOOO0(directoryStreamOooO00o);
            T tOooOoO = interfaceC4234oo0OO00.OooOoO(C3124o0ooooo0.o000O0o0(directoryStreamOooO00o));
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
            } else if (directoryStreamNewDirectoryStream != null) {
                directoryStreamNewDirectoryStream.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return tOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                } else if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final /* synthetic */ <V extends FileAttributeView> V o000OOo(Path path, LinkOption... linkOptionArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0oO0);
        FileAttributeView fileAttributeView = Files.getFileAttributeView(path, C0517Df.OooO00o(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        if (fileAttributeView != null) {
            return (V) C1166Xe.OooO00o(fileAttributeView);
        }
        C4897ooooo0.OooOoO0(4, C3854oOoOOo0o.o00o0oO0);
        o0O0O00(path, C0517Df.OooO00o());
        throw new O000000O();
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o000Oo0(Path path, String str, Object obj, LinkOption... linkOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "attribute");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        Path attribute = Files.setAttribute(path, str, obj, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
        C4897ooooo0.OooOOOO(attribute, "setAttribute(...)");
        return attribute;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o000OoO(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        Path symbolicLink = Files.readSymbolicLink(path);
        C4897ooooo0.OooOOOO(symbolicLink, "readSymbolicLink(...)");
        return symbolicLink;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final Path o000Ooo(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "base");
        try {
            return C1196Yd.OooO00o.OooO00o(path, path2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @InterfaceC5048qt(version = "1.9")
    @InterfaceC1993ka
    public static final Path o00O0O(@InterfaceC1993ka Path path, @InterfaceC1993ka FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path parent = path.getParent();
        if (parent != null && !Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
            try {
                FileAttribute[] fileAttributeArr2 = (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length);
                C4897ooooo0.OooOOOO(Files.createDirectories(parent, (FileAttribute[]) Arrays.copyOf(fileAttributeArr2, fileAttributeArr2.length)), "createDirectories(...)");
            } catch (FileAlreadyExistsException e) {
                if (!Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                    throw e;
                }
            }
        }
        return path;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o00Oo0(Path path, Path path2, FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateSymbolicLink = Files.createSymbolicLink(path, path2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateSymbolicLink, "createSymbolicLink(...)");
        return pathCreateSymbolicLink;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o00Ooo(String str, FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final Path o00o0O(@InterfaceC0687Ja Path path, @InterfaceC0687Ja String str, @InterfaceC1993ka FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateTempDirectory = path != null ? Files.createTempDirectory(path, str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length)) : Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final Path o00oO0O(@InterfaceC0687Ja Path path, @InterfaceC0687Ja String str, @InterfaceC0687Ja String str2, @InterfaceC1993ka FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateTempFile = path != null ? Files.createTempFile(path, str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length)) : Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o00oO0o(String str, String str2, FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    public static /* synthetic */ Path o00ooo(String str, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = null;
        }
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final Void o0O0O00(@InterfaceC1993ka Path path, @InterfaceC1993ka Class<?> cls) {
        C4897ooooo0.OooOOOo(path, "path");
        C4897ooooo0.OooOOOo(cls, "attributeViewClass");
        throw new UnsupportedOperationException("The desired attribute view type " + cls + " is not available for the file " + path + '.');
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o0OO00O(Path path, Path path2) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "other");
        Path pathResolve = path.resolve(path2);
        C4897ooooo0.OooOOOO(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean o0OOO0o(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        return Files.deleteIfExists(path);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o0Oo0oo(Path path, String str) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(str, "other");
        Path pathResolve = path.resolve(str);
        C4897ooooo0.OooOOOO(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path o0OoOo0(Path path, FileAttribute<?>... fileAttributeArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateFile = Files.createFile(path, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateFile, "createFile(...)");
        return pathCreateFile;
    }

    public static /* synthetic */ Path o0ooOO0(String str, String str2, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        C4897ooooo0.OooOOOo(fileAttributeArr, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length));
        C4897ooooo0.OooOOOO(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    public static /* synthetic */ Path o0ooOOo(Path path, String str, String str2, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return o00oO0O(path, str, str2, fileAttributeArr);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final void o0ooOoO(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        Files.delete(path);
    }

    public static /* synthetic */ Path oo000o(Path path, String str, FileAttribute[] fileAttributeArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str = null;
        }
        return o00o0O(path, str, fileAttributeArr);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final boolean oo0o0Oo(Path path, LinkOption... linkOptionArr) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(linkOptionArr, "options");
        return Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path ooOO(Path path, Path path2) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        Path pathCreateLink = Files.createLink(path, path2);
        C4897ooooo0.OooOOOO(pathCreateLink, "createLink(...)");
        return pathCreateLink;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static /* synthetic */ void o0000(Path path) {
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static /* synthetic */ void o00000o0(Path path) {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use invariantSeparatorsPathString property instead.", replaceWith = @InterfaceC0661Il(expression = "invariantSeparatorsPathString", imports = {}))
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC3878oOoOo0oo
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void o00000oO(Path path) {
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static /* synthetic */ void o0000O0O(Path path) {
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static /* synthetic */ void o0000OO0(Path path) {
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static /* synthetic */ void o0000oO(Path path) {
    }
}
