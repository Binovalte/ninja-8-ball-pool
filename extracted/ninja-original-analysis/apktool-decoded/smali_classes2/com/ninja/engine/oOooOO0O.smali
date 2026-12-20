.class public final Lcom/ninja/engine/oOooOO0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOooOO0;


# annotations
.annotation build Lcom/ninja/engine/oOoOo0oo;
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/attribute/BasicFileAttributes;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/attribute/BasicFileAttributes;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0OO:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/io/IOException;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Lcom/ninja/engine/oo0OO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/io/IOException;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0o0:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/io/IOException;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oOooOO0O;->OooO0o()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOooOO0O;->OooO0OO:Lcom/ninja/engine/oo0OO0oo;

    .line 10
    .line 11
    const-string v1, "onVisitFileFailed"

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOooOO0O;->OooO0oO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/oOooOO0O;->OooO0OO:Lcom/ninja/engine/oo0OO0oo;

    .line 17
    .line 18
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/attribute/BasicFileAttributes;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oOooOO0O;->OooO0o()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOooOO0O;->OooO0O0:Lcom/ninja/engine/oo0OO0oo;

    .line 10
    .line 11
    const-string v1, "onVisitFile"

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOooOO0O;->OooO0oO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/oOooOO0O;->OooO0O0:Lcom/ninja/engine/oo0OO0oo;

    .line 17
    .line 18
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/attribute/BasicFileAttributes;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oOooOO0O;->OooO0o()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOooOO0O;->OooO00o:Lcom/ninja/engine/oo0OO0oo;

    .line 10
    .line 11
    const-string v1, "onPreVisitDirectory"

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOooOO0O;->OooO0oO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/oOooOO0O;->OooO00o:Lcom/ninja/engine/oo0OO0oo;

    .line 17
    .line 18
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/io/IOException;",
            "+",
            "Ljava/nio/file/FileVisitResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/oOooOO0O;->OooO0o()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oOooOO0O;->OooO0Oo:Lcom/ninja/engine/oo0OO0oo;

    .line 10
    .line 11
    const-string v1, "onPostVisitDirectory"

    .line 12
    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/oOooOO0O;->OooO0oO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/oOooOO0O;->OooO0Oo:Lcom/ninja/engine/oo0OO0oo;

    .line 17
    .line 18
    return-void
.end method

.method public final OooO0o()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOooOO0O;->OooO0o0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "This builder was already built"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final OooO0o0()Ljava/nio/file/FileVisitor;
    .locals 5
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/nio/file/FileVisitor<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOooOO0O;->OooO0o()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/oOooOO0O;->OooO0o0:Z

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/oOooOO;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oOooOO0O;->OooO00o:Lcom/ninja/engine/oo0OO0oo;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/oOooOO0O;->OooO0O0:Lcom/ninja/engine/oo0OO0oo;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/ninja/engine/oOooOO0O;->OooO0OO:Lcom/ninja/engine/oo0OO0oo;

    .line 14
    .line 15
    iget-object v4, p0, Lcom/ninja/engine/oOooOO0O;->OooO0Oo:Lcom/ninja/engine/oo0OO0oo;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/oOooOO;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO0oo;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lcom/ninja/engine/oOO0oOo;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/FileVisitor;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public final OooO0oO(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p2, " was already defined"

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method
