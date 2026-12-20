package com.ninja.engine;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: renamed from: com.ninja.engine.oOooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3955oOooOO extends SimpleFileVisitor<Path> {

    @InterfaceC0687Ja
    public final InterfaceC4244oo0OO0oo<Path, BasicFileAttributes, FileVisitResult> OooO00o;

    @InterfaceC0687Ja
    public final InterfaceC4244oo0OO0oo<Path, BasicFileAttributes, FileVisitResult> OooO0O0;

    @InterfaceC0687Ja
    public final InterfaceC4244oo0OO0oo<Path, IOException, FileVisitResult> OooO0OO;

    @InterfaceC0687Ja
    public final InterfaceC4244oo0OO0oo<Path, IOException, FileVisitResult> OooO0Oo;

    /* JADX WARN: Multi-variable type inference failed */
    public C3955oOooOO(@InterfaceC0687Ja InterfaceC4244oo0OO0oo<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC4244oo0OO0oo, @InterfaceC0687Ja InterfaceC4244oo0OO0oo<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC4244oo0OO0oo2, @InterfaceC0687Ja InterfaceC4244oo0OO0oo<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC4244oo0OO0oo3, @InterfaceC0687Ja InterfaceC4244oo0OO0oo<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC4244oo0OO0oo4) {
        this.OooO00o = interfaceC4244oo0OO0oo;
        this.OooO0O0 = interfaceC4244oo0OO0oo2;
        this.OooO0OO = interfaceC4244oo0OO0oo3;
        this.OooO0Oo = interfaceC4244oo0OO0oo4;
    }

    @InterfaceC1993ka
    public FileVisitResult OooO00o(@InterfaceC1993ka Path path, @InterfaceC0687Ja IOException iOException) throws IOException {
        FileVisitResult fileVisitResultOooO00o;
        C4897ooooo0.OooOOOo(path, "dir");
        InterfaceC4244oo0OO0oo<Path, IOException, FileVisitResult> interfaceC4244oo0OO0oo = this.OooO0Oo;
        if (interfaceC4244oo0OO0oo != null && (fileVisitResultOooO00o = C3960oOooOO0o.OooO00o(interfaceC4244oo0OO0oo.Ooooo00(path, iOException))) != null) {
            return fileVisitResultOooO00o;
        }
        FileVisitResult fileVisitResultPostVisitDirectory = super.postVisitDirectory(path, iOException);
        C4897ooooo0.OooOOOO(fileVisitResultPostVisitDirectory, "postVisitDirectory(...)");
        return fileVisitResultPostVisitDirectory;
    }

    @InterfaceC1993ka
    public FileVisitResult OooO0O0(@InterfaceC1993ka Path path, @InterfaceC1993ka BasicFileAttributes basicFileAttributes) throws IOException {
        FileVisitResult fileVisitResultOooO00o;
        C4897ooooo0.OooOOOo(path, "dir");
        C4897ooooo0.OooOOOo(basicFileAttributes, "attrs");
        InterfaceC4244oo0OO0oo<Path, BasicFileAttributes, FileVisitResult> interfaceC4244oo0OO0oo = this.OooO00o;
        if (interfaceC4244oo0OO0oo != null && (fileVisitResultOooO00o = C3960oOooOO0o.OooO00o(interfaceC4244oo0OO0oo.Ooooo00(path, basicFileAttributes))) != null) {
            return fileVisitResultOooO00o;
        }
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(path, basicFileAttributes);
        C4897ooooo0.OooOOOO(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @InterfaceC1993ka
    public FileVisitResult OooO0OO(@InterfaceC1993ka Path path, @InterfaceC1993ka BasicFileAttributes basicFileAttributes) throws IOException {
        FileVisitResult fileVisitResultOooO00o;
        C4897ooooo0.OooOOOo(path, "file");
        C4897ooooo0.OooOOOo(basicFileAttributes, "attrs");
        InterfaceC4244oo0OO0oo<Path, BasicFileAttributes, FileVisitResult> interfaceC4244oo0OO0oo = this.OooO0O0;
        if (interfaceC4244oo0OO0oo != null && (fileVisitResultOooO00o = C3960oOooOO0o.OooO00o(interfaceC4244oo0OO0oo.Ooooo00(path, basicFileAttributes))) != null) {
            return fileVisitResultOooO00o;
        }
        FileVisitResult fileVisitResultVisitFile = super.visitFile(path, basicFileAttributes);
        C4897ooooo0.OooOOOO(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }

    @InterfaceC1993ka
    public FileVisitResult OooO0Oo(@InterfaceC1993ka Path path, @InterfaceC1993ka IOException iOException) throws IOException {
        FileVisitResult fileVisitResultOooO00o;
        C4897ooooo0.OooOOOo(path, "file");
        C4897ooooo0.OooOOOo(iOException, "exc");
        InterfaceC4244oo0OO0oo<Path, IOException, FileVisitResult> interfaceC4244oo0OO0oo = this.OooO0OO;
        if (interfaceC4244oo0OO0oo != null && (fileVisitResultOooO00o = C3960oOooOO0o.OooO00o(interfaceC4244oo0OO0oo.Ooooo00(path, iOException))) != null) {
            return fileVisitResultOooO00o;
        }
        FileVisitResult fileVisitResultVisitFileFailed = super.visitFileFailed(path, iOException);
        C4897ooooo0.OooOOOO(fileVisitResultVisitFileFailed, "visitFileFailed(...)");
        return fileVisitResultVisitFileFailed;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        return OooO00o(C3533oOO0oOOo.OooO00o(obj), iOException);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return OooO0O0(C3533oOO0oOOo.OooO00o(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return OooO0OO(C3533oOO0oOOo.OooO00o(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
        return OooO0Oo(C3533oOO0oOOo.OooO00o(obj), iOException);
    }
}
