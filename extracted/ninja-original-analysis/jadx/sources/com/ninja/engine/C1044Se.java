package com.ninja.engine;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPathRecursiveFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,430:1\n346#1,2:434\n354#1:436\n354#1:437\n348#1,4:438\n346#1,2:442\n354#1:444\n348#1,4:445\n354#1:449\n346#1,6:450\n346#1,2:456\n354#1:458\n348#1,4:459\n1#2:431\n1855#3,2:432\n*S KotlinDebug\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n*L\n362#1:434,2\n371#1:436\n374#1:437\n362#1:438,4\n382#1:442,2\n383#1:444\n382#1:445,4\n394#1:449\n402#1:450,6\n420#1:456,2\n421#1:458\n420#1:459,4\n284#1:432,2\n*E\n"})
public class C1044Se extends C5175se {

    /* JADX INFO: renamed from: com.ninja.engine.Se$OooO00o */
    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[EnumC3311oO0OOo0.values().length];
            try {
                iArr[EnumC3311oO0OOo0.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3311oO0OOo0.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3311oO0OOo0.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            OooO00o = iArr;
            int[] iArr2 = new int[EnumC0972Qb.values().length];
            try {
                iArr2[EnumC0972Qb.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC0972Qb.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            OooO0O0 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4245oo0OOO00 {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(3);
        }

        @InterfaceC1993ka
        public final Void OooO0OO(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2, @InterfaceC1993ka Exception exc) throws Exception {
            C4897ooooo0.OooOOOo(path, "<anonymous parameter 0>");
            C4897ooooo0.OooOOOo(path2, "<anonymous parameter 1>");
            C4897ooooo0.OooOOOo(exc, "exception");
            throw exc;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object obj, Object obj2, Object obj3) {
            return OooO0OO(C3533oOO0oOOo.OooO00o(obj), C3533oOO0oOOo.OooO00o(obj2), (Exception) obj3);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4245oo0OOO00<InterfaceC3306oO0OOOo, Path, Path, EnumC3311oO0OOo0> {
        public final /* synthetic */ boolean OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(boolean z) {
            super(3);
            this.OooOo00 = z;
        }

        @InterfaceC1993ka
        public final EnumC3311oO0OOo0 OooO0OO(@InterfaceC1993ka InterfaceC3306oO0OOOo interfaceC3306oO0OOOo, @InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) throws IOException {
            C4897ooooo0.OooOOOo(interfaceC3306oO0OOOo, "$this$copyToRecursively");
            C4897ooooo0.OooOOOo(path, "src");
            C4897ooooo0.OooOOOo(path2, "dst");
            LinkOption[] linkOptionArrOooO00o = O0OO0.OooO00o.OooO00o(this.OooOo00);
            boolean zIsDirectory = Files.isDirectory(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
            LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrOooO00o, linkOptionArrOooO00o.length);
            if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
                if (zIsDirectory) {
                    C1044Se.OoooO0(path2);
                }
                C0511Cu c0511Cu = new C0511Cu(2);
                c0511Cu.OooO0O0(linkOptionArrOooO00o);
                c0511Cu.OooO00o(StandardCopyOption.REPLACE_EXISTING);
                CopyOption[] copyOptionArr = (CopyOption[]) c0511Cu.OooO0Oo(new CopyOption[c0511Cu.OooO0OO()]);
                C4897ooooo0.OooOOOO(Files.copy(path, path2, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
            }
            return EnumC3311oO0OOo0.CONTINUE;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ EnumC3311oO0OOo0 OooOo0o(InterfaceC3306oO0OOOo interfaceC3306oO0OOOo, Path path, Path path2) {
            return OooO0OO(interfaceC3306oO0OOOo, C3533oOO0oOOo.OooO00o(path), C3533oOO0oOOo.OooO00o(path2));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1045OooO0Oo extends O000OO0O implements InterfaceC4245oo0OOO00 {
        public static final C1045OooO0Oo OooOo00 = new C1045OooO0Oo();

        public C1045OooO0Oo() {
            super(3);
        }

        @InterfaceC1993ka
        public final Void OooO0OO(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2, @InterfaceC1993ka Exception exc) throws Exception {
            C4897ooooo0.OooOOOo(path, "<anonymous parameter 0>");
            C4897ooooo0.OooOOOo(path2, "<anonymous parameter 1>");
            C4897ooooo0.OooOOOo(exc, "exception");
            throw exc;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(Object obj, Object obj2, Object obj3) {
            return OooO0OO(C3533oOO0oOOo.OooO00o(obj), C3533oOO0oOOo.OooO00o(obj2), (Exception) obj3);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0o */
    public static final class OooO0o extends O000OO0O implements InterfaceC4234oo0OO00<InterfaceC3956oOooOO0, C1736hE> {
        public final /* synthetic */ Path OooOo0;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC3306oO0OOOo, Path, Path, EnumC3311oO0OOo0> OooOo00;
        public final /* synthetic */ Path OooOo0O;
        public final /* synthetic */ InterfaceC4245oo0OOO00<Path, Path, Exception, EnumC0972Qb> OooOo0o;

        /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0o$OooO00o */
        public /* synthetic */ class OooO00o extends C4260oo0OOooo implements InterfaceC4244oo0OO0oo<Path, BasicFileAttributes, FileVisitResult> {
            public final /* synthetic */ Path OooOoo;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC3306oO0OOOo, Path, Path, EnumC3311oO0OOo0> OooOoo0;
            public final /* synthetic */ Path OooOooO;
            public final /* synthetic */ InterfaceC4245oo0OOO00<Path, Path, Exception, EnumC0972Qb> OooOooo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4245oo0OOO00<? super InterfaceC3306oO0OOOo, ? super Path, ? super Path, ? extends EnumC3311oO0OOo0> interfaceC4245oo0OOO00, Path path, Path path2, InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO01) {
                super(2, C4897ooooo0.OooO00o.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
                this.OooOoo0 = interfaceC4245oo0OOO00;
                this.OooOoo = path;
                this.OooOooO = path2;
                this.OooOooo = interfaceC4245oo0OOO01;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ FileVisitResult Ooooo00(Path path, BasicFileAttributes basicFileAttributes) {
                return o000OOo(C3533oOO0oOOo.OooO00o(path), C1097Ue.OooO00o(basicFileAttributes));
            }

            @InterfaceC1993ka
            public final FileVisitResult o000OOo(@InterfaceC1993ka Path path, @InterfaceC1993ka BasicFileAttributes basicFileAttributes) {
                C4897ooooo0.OooOOOo(path, "p0");
                C4897ooooo0.OooOOOo(basicFileAttributes, "p1");
                return C1044Se.Oooo0o(this.OooOoo0, this.OooOoo, this.OooOooO, this.OooOooo, path, basicFileAttributes);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0o$OooO0O0 */
        public /* synthetic */ class OooO0O0 extends C4260oo0OOooo implements InterfaceC4244oo0OO0oo<Path, BasicFileAttributes, FileVisitResult> {
            public final /* synthetic */ Path OooOoo;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC3306oO0OOOo, Path, Path, EnumC3311oO0OOo0> OooOoo0;
            public final /* synthetic */ Path OooOooO;
            public final /* synthetic */ InterfaceC4245oo0OOO00<Path, Path, Exception, EnumC0972Qb> OooOooo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4245oo0OOO00<? super InterfaceC3306oO0OOOo, ? super Path, ? super Path, ? extends EnumC3311oO0OOo0> interfaceC4245oo0OOO00, Path path, Path path2, InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO01) {
                super(2, C4897ooooo0.OooO00o.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
                this.OooOoo0 = interfaceC4245oo0OOO00;
                this.OooOoo = path;
                this.OooOooO = path2;
                this.OooOooo = interfaceC4245oo0OOO01;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ FileVisitResult Ooooo00(Path path, BasicFileAttributes basicFileAttributes) {
                return o000OOo(C3533oOO0oOOo.OooO00o(path), C1097Ue.OooO00o(basicFileAttributes));
            }

            @InterfaceC1993ka
            public final FileVisitResult o000OOo(@InterfaceC1993ka Path path, @InterfaceC1993ka BasicFileAttributes basicFileAttributes) {
                C4897ooooo0.OooOOOo(path, "p0");
                C4897ooooo0.OooOOOo(basicFileAttributes, "p1");
                return C1044Se.Oooo0o(this.OooOoo0, this.OooOoo, this.OooOooO, this.OooOooo, path, basicFileAttributes);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0o$OooO0OO */
        public /* synthetic */ class OooO0OO extends C4260oo0OOooo implements InterfaceC4244oo0OO0oo<Path, Exception, FileVisitResult> {
            public final /* synthetic */ Path OooOoo;
            public final /* synthetic */ InterfaceC4245oo0OOO00<Path, Path, Exception, EnumC0972Qb> OooOoo0;
            public final /* synthetic */ Path OooOooO;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0OO(InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO00, Path path, Path path2) {
                super(2, C4897ooooo0.OooO00o.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
                this.OooOoo0 = interfaceC4245oo0OOO00;
                this.OooOoo = path;
                this.OooOooO = path2;
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ FileVisitResult Ooooo00(Path path, Exception exc) {
                return o000OOo(C3533oOO0oOOo.OooO00o(path), exc);
            }

            @InterfaceC1993ka
            public final FileVisitResult o000OOo(@InterfaceC1993ka Path path, @InterfaceC1993ka Exception exc) {
                C4897ooooo0.OooOOOo(path, "p0");
                C4897ooooo0.OooOOOo(exc, "p1");
                return C1044Se.OoooO00(this.OooOoo0, this.OooOoo, this.OooOooO, path, exc);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0o$OooO0Oo, reason: case insensitive filesystem */
        public static final class C1046OooO0Oo extends O000OO0O implements InterfaceC4244oo0OO0oo<Path, IOException, FileVisitResult> {
            public final /* synthetic */ Path OooOo0;
            public final /* synthetic */ InterfaceC4245oo0OOO00<Path, Path, Exception, EnumC0972Qb> OooOo00;
            public final /* synthetic */ Path OooOo0O;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1046OooO0Oo(InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO00, Path path, Path path2) {
                super(2);
                this.OooOo00 = interfaceC4245oo0OOO00;
                this.OooOo0 = path;
                this.OooOo0O = path2;
            }

            @InterfaceC1993ka
            public final FileVisitResult OooO0OO(@InterfaceC1993ka Path path, @InterfaceC0687Ja IOException iOException) {
                C4897ooooo0.OooOOOo(path, "directory");
                return iOException == null ? FileVisitResult.CONTINUE : C1044Se.OoooO00(this.OooOo00, this.OooOo0, this.OooOo0O, path, iOException);
            }

            @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
            public /* bridge */ /* synthetic */ FileVisitResult Ooooo00(Path path, IOException iOException) {
                return OooO0OO(C3533oOO0oOOo.OooO00o(path), iOException);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC4245oo0OOO00<? super InterfaceC3306oO0OOOo, ? super Path, ? super Path, ? extends EnumC3311oO0OOo0> interfaceC4245oo0OOO00, Path path, Path path2, InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO01) {
            super(1);
            this.OooOo00 = interfaceC4245oo0OOO00;
            this.OooOo0 = path;
            this.OooOo0O = path2;
            this.OooOo0o = interfaceC4245oo0OOO01;
        }

        public final void OooO0OO(@InterfaceC1993ka InterfaceC3956oOooOO0 interfaceC3956oOooOO0) {
            C4897ooooo0.OooOOOo(interfaceC3956oOooOO0, "$this$visitFileTree");
            interfaceC3956oOooOO0.OooO0OO(new OooO00o(this.OooOo00, this.OooOo0, this.OooOo0O, this.OooOo0o));
            interfaceC3956oOooOO0.OooO0O0(new OooO0O0(this.OooOo00, this.OooOo0, this.OooOo0O, this.OooOo0o));
            interfaceC3956oOooOO0.OooO00o(new OooO0OO(this.OooOo0o, this.OooOo0, this.OooOo0O));
            interfaceC3956oOooOO0.OooO0Oo(new C1046OooO0Oo(this.OooOo0o, this.OooOo0, this.OooOo0O));
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(InterfaceC3956oOooOO0 interfaceC3956oOooOO0) {
            OooO0OO(interfaceC3956oOooOO0);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Se$OooO0o0, reason: case insensitive filesystem */
    public static final class C1047OooO0o0 extends O000OO0O implements InterfaceC4245oo0OOO00<InterfaceC3306oO0OOOo, Path, Path, EnumC3311oO0OOo0> {
        public final /* synthetic */ boolean OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1047OooO0o0(boolean z) {
            super(3);
            this.OooOo00 = z;
        }

        @InterfaceC1993ka
        public final EnumC3311oO0OOo0 OooO0OO(@InterfaceC1993ka InterfaceC3306oO0OOOo interfaceC3306oO0OOOo, @InterfaceC1993ka Path path, @InterfaceC1993ka Path path2) {
            C4897ooooo0.OooOOOo(interfaceC3306oO0OOOo, "$this$null");
            C4897ooooo0.OooOOOo(path, "src");
            C4897ooooo0.OooOOOo(path2, "dst");
            return interfaceC3306oO0OOOo.OooO00o(path, path2, this.OooOo00);
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ EnumC3311oO0OOo0 OooOo0o(InterfaceC3306oO0OOOo interfaceC3306oO0OOOo, Path path, Path path2) {
            return OooO0OO(interfaceC3306oO0OOOo, C3533oOO0oOOo.OooO00o(path), C3533oOO0oOOo.OooO00o(path2));
        }
    }

    public static final Path Oooo(Path path, Path path2, Path path3) {
        Path pathResolve = path2.resolve(C0549Ef.o000O0o(path3, path).toString());
        C4897ooooo0.OooOOOO(pathResolve, "resolve(...)");
        return pathResolve;
    }

    public static final void Oooo0O0(C3840oOoOOO00 c3840oOoOOO00, InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        try {
            interfaceC4236oo0OO00o.OooOO0O();
        } catch (Exception e) {
            c3840oOoOOO00.OooO00o(e);
        }
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC3878oOoOo0oo
    public static final Path Oooo0OO(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO00, boolean z, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super InterfaceC3306oO0OOOo, ? super Path, ? super Path, ? extends EnumC3311oO0OOo0> interfaceC4245oo0OOO01) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "onError");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO01, "copyAction");
        LinkOption[] linkOptionArrOooO00o = O0OO0.OooO00o.OooO00o(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrOooO00o, linkOptionArrOooO00o.length);
        if (!Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            C0691Je.OooO00o();
            throw C0620He.OooO00o(path.toString(), path2.toString(), "The source file doesn't exist.");
        }
        boolean zStartsWith = false;
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z || !Files.isSymbolicLink(path))) {
            boolean z2 = Files.exists(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(path2);
            if (!z2 || !Files.isSameFile(path, path2)) {
                if (C4897ooooo0.OooO0oO(path.getFileSystem(), path2.getFileSystem())) {
                    if (z2) {
                        zStartsWith = path2.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]));
                    } else {
                        Path parent = path2.getParent();
                        if (parent != null && Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) {
                            zStartsWith = true;
                        }
                    }
                }
                if (zStartsWith) {
                    C3834oOoOO0oo.OooO00o();
                    throw C0654Ie.OooO00o(path.toString(), path2.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                }
            }
        }
        C0549Ef.o000O0oo(path, 0, z, new OooO0o(interfaceC4245oo0OOO01, path, path2, interfaceC4245oo0OOO00), 1, null);
        return path2;
    }

    public static final FileVisitResult Oooo0o(InterfaceC4245oo0OOO00<? super InterfaceC3306oO0OOOo, ? super Path, ? super Path, ? extends EnumC3311oO0OOo0> interfaceC4245oo0OOO00, Path path, Path path2, InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO01, Path path3, BasicFileAttributes basicFileAttributes) {
        try {
            return OoooOo0(interfaceC4245oo0OOO00.OooOo0o(oOO00O0O.OooO00o, path3, Oooo(path, path2, path3)));
        } catch (Exception e) {
            return OoooO00(interfaceC4245oo0OOO01, path, path2, path3, e);
        }
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC1993ka
    @InterfaceC3878oOoOo0oo
    public static final Path Oooo0o0(@InterfaceC1993ka Path path, @InterfaceC1993ka Path path2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO00, boolean z, boolean z2) {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(path2, "target");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "onError");
        return z2 ? Oooo0OO(path, path2, interfaceC4245oo0OOO00, z, new OooO0OO(z)) : Oooo0oO(path, path2, interfaceC4245oo0OOO00, z, null, 8, null);
    }

    public static /* synthetic */ Path Oooo0oO(Path path, Path path2, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, boolean z, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO01, int i, Object obj) {
        if ((i & 2) != 0) {
            interfaceC4245oo0OOO00 = C1045OooO0Oo.OooOo00;
        }
        if ((i & 8) != 0) {
            interfaceC4245oo0OOO01 = new C1047OooO0o0(z);
        }
        return Oooo0OO(path, path2, interfaceC4245oo0OOO00, z, interfaceC4245oo0OOO01);
    }

    public static /* synthetic */ Path Oooo0oo(Path path, Path path2, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            interfaceC4245oo0OOO00 = OooO0O0.OooOo00;
        }
        return Oooo0o0(path, path2, interfaceC4245oo0OOO00, z, z2);
    }

    public static final void OoooO(SecureDirectoryStream<Path> secureDirectoryStream, Path path, C3840oOoOOO00 c3840oOoOOO00) {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e) {
                c3840oOoOOO00.OooO00o(e);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream != null) {
            try {
                SecureDirectoryStream secureDirectoryStreamOooO00o = C0772Me.OooO00o(secureDirectoryStreamNewDirectoryStream);
                Iterator it = secureDirectoryStreamOooO00o.iterator();
                while (it.hasNext()) {
                    Path fileName = C3533oOO0oOOo.OooO00o(it.next()).getFileName();
                    C4897ooooo0.OooOOOO(fileName, "getFileName(...)");
                    OoooOO0(secureDirectoryStreamOooO00o, fileName, c3840oOoOOO00);
                }
                C1736hE c1736hE = C1736hE.OooO00o;
                C3078o0ooO0oo.OooO00o(secureDirectoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C3078o0ooO0oo.OooO00o(secureDirectoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }

    @InterfaceC5048qt(version = "1.8")
    @InterfaceC3878oOoOo0oo
    public static final void OoooO0(@InterfaceC1993ka Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        List<Exception> listOoooO0O = OoooO0O(path);
        if (!listOoooO0O.isEmpty()) {
            FileSystemException fileSystemExceptionOooO00o = C3963oOooOOOO.OooO00o("Failed to delete one or more files. See suppressed exceptions for details.");
            Iterator<T> it = listOoooO0O.iterator();
            while (it.hasNext()) {
                C3844oOoOOOO0.OooO00o(fileSystemExceptionOooO00o, (Exception) it.next());
            }
            throw fileSystemExceptionOooO00o;
        }
    }

    public static final FileVisitResult OoooO00(InterfaceC4245oo0OOO00<? super Path, ? super Path, ? super Exception, ? extends EnumC0972Qb> interfaceC4245oo0OOO00, Path path, Path path2, Path path3, Exception exc) {
        return OoooOoO(interfaceC4245oo0OOO00.OooOo0o(path3, Oooo(path, path2, path3), exc));
    }

    public static final List<Exception> OoooO0O(Path path) throws IOException {
        DirectoryStream directoryStreamNewDirectoryStream;
        boolean z = false;
        boolean z2 = true;
        C3840oOoOOO00 c3840oOoOOO00 = new C3840oOoOOO00(0, 1, null);
        Path parent = path.getParent();
        if (parent != null) {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    DirectoryStream directoryStreamOooO00o = C0715Ke.OooO00o(directoryStreamNewDirectoryStream);
                    if (C0744Le.OooO00o(directoryStreamOooO00o)) {
                        c3840oOoOOO00.OooO0oO(parent);
                        SecureDirectoryStream secureDirectoryStreamOooO00o = C0772Me.OooO00o(directoryStreamOooO00o);
                        Path fileName = path.getFileName();
                        C4897ooooo0.OooOOOO(fileName, "getFileName(...)");
                        OoooOO0(secureDirectoryStreamOooO00o, fileName, c3840oOoOOO00);
                    } else {
                        z = true;
                    }
                    C1736hE c1736hE = C1736hE.OooO00o;
                    C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
                    z2 = z;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                        throw th2;
                    }
                }
            }
        }
        if (z2) {
            OoooOOO(path, c3840oOoOOO00);
        }
        return c3840oOoOOO00.OooO0Oo();
    }

    public static final void OoooOO0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, C3840oOoOOO00 c3840oOoOOO00) {
        c3840oOoOOO00.OooO0O0(path);
        try {
            try {
                if (OoooOOo(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
                    int iOooO0o = c3840oOoOOO00.OooO0o();
                    OoooO(secureDirectoryStream, path, c3840oOoOOO00);
                    if (iOooO0o == c3840oOoOOO00.OooO0o()) {
                        secureDirectoryStream.deleteDirectory(path);
                    }
                    c3840oOoOOO00.OooO0OO(path);
                }
                secureDirectoryStream.deleteFile(path);
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (NoSuchFileException unused) {
            }
        } catch (Exception e) {
            c3840oOoOOO00.OooO00o(e);
        }
        c3840oOoOOO00.OooO0OO(path);
    }

    public static final void OoooOOO(Path path, C3840oOoOOO00 c3840oOoOOO00) {
        try {
            if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                int iOooO0o = c3840oOoOOO00.OooO0o();
                o000oOoO(path, c3840oOoOOO00);
                if (iOooO0o != c3840oOoOOO00.OooO0o()) {
                    return;
                }
            }
            Files.deleteIfExists(path);
        } catch (Exception e) {
            c3840oOoOOO00.OooO00o(e);
        }
    }

    public static final boolean OoooOOo(SecureDirectoryStream<Path> secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(C0445Ae.OooO00o(secureDirectoryStream.getFileAttributeView(path, C5549ye.OooO00o(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @InterfaceC3878oOoOo0oo
    public static final FileVisitResult OoooOo0(EnumC3311oO0OOo0 enumC3311oO0OOo0) {
        int i = OooO00o.OooO00o[enumC3311oO0OOo0.ordinal()];
        if (i == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new Y9();
    }

    @InterfaceC3878oOoOo0oo
    public static final FileVisitResult OoooOoO(EnumC0972Qb enumC0972Qb) {
        int i = OooO00o.OooO0O0[enumC0972Qb.ordinal()];
        if (i == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new Y9();
    }

    public static final <R> R OoooOoo(InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } catch (NoSuchFileException unused) {
            return null;
        }
    }

    public static final void o000oOoO(Path path, C3840oOoOOO00 c3840oOoOOO00) {
        DirectoryStream directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e) {
                c3840oOoOOO00.OooO00o(e);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream != null) {
            try {
                Iterator it = C0715Ke.OooO00o(directoryStreamNewDirectoryStream).iterator();
                while (it.hasNext()) {
                    Path pathOooO00o = C3533oOO0oOOo.OooO00o(it.next());
                    C4897ooooo0.OooOOO0(pathOooO00o);
                    OoooOOO(pathOooO00o, c3840oOoOOO00);
                }
                C1736hE c1736hE = C1736hE.OooO00o;
                C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C3078o0ooO0oo.OooO00o(directoryStreamNewDirectoryStream, th);
                    throw th2;
                }
            }
        }
    }
}
