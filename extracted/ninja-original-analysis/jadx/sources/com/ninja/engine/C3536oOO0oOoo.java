package com.ninja.engine;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/DirectoryEntriesReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class C3536oOO0oOoo extends SimpleFileVisitor<Path> {
    public final boolean OooO00o;

    @InterfaceC0687Ja
    public C0771Md OooO0O0;

    @InterfaceC1993ka
    public C2559o00ooOO0<C0771Md> OooO0OO = new C2559o00ooOO0<>();

    public C3536oOO0oOoo(boolean z) {
        this.OooO00o = z;
    }

    public final boolean OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public FileVisitResult OooO0O0(@InterfaceC1993ka Path path, @InterfaceC1993ka BasicFileAttributes basicFileAttributes) throws IOException {
        C4897ooooo0.OooOOOo(path, "dir");
        C4897ooooo0.OooOOOo(basicFileAttributes, "attrs");
        this.OooO0OO.add(new C0771Md(path, basicFileAttributes.fileKey(), this.OooO0O0));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        C4897ooooo0.OooOOOO(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @InterfaceC1993ka
    public final List<C0771Md> OooO0OO(@InterfaceC1993ka C0771Md c0771Md) throws IOException {
        C4897ooooo0.OooOOOo(c0771Md, "directoryNode");
        this.OooO0O0 = c0771Md;
        Files.walkFileTree(c0771Md.OooO0Oo(), O0OO0.OooO00o.OooO0O0(this.OooO00o), 1, C3534oOO0oOo.OooO00o(this));
        this.OooO0OO.removeFirst();
        C2559o00ooOO0<C0771Md> c2559o00ooOO0 = this.OooO0OO;
        this.OooO0OO = new C2559o00ooOO0<>();
        return c2559o00ooOO0;
    }

    @InterfaceC1993ka
    public FileVisitResult OooO0Oo(@InterfaceC1993ka Path path, @InterfaceC1993ka BasicFileAttributes basicFileAttributes) throws IOException {
        C4897ooooo0.OooOOOo(path, "file");
        C4897ooooo0.OooOOOo(basicFileAttributes, "attrs");
        this.OooO0OO.add(new C0771Md(path, null, this.OooO0O0));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(path, basicFileAttributes);
        C4897ooooo0.OooOOOO(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return OooO0O0(C3533oOO0oOOo.OooO00o(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return OooO0Oo(C3533oOO0oOOo.OooO00o(obj), basicFileAttributes);
    }
}
