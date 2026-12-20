.class public final Lcom/ninja/engine/Se$OooO0o$OooO0Oo;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Se$OooO0o;->OooO0OO(Lcom/ninja/engine/oOooOO0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Ljava/nio/file/Path;",
        "Ljava/io/IOException;",
        "Ljava/nio/file/FileVisitResult;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Ljava/nio/file/Path;

.field public final synthetic OooOo00:Lcom/ninja/engine/oo0OOO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOO00<",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Ljava/lang/Exception;",
            "Lcom/ninja/engine/Qb;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0O:Ljava/nio/file/Path;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/lang/Exception;",
            "+",
            "Lcom/ninja/engine/Qb;",
            ">;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooOo0:Ljava/nio/file/Path;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooOo0O:Ljava/nio/file/Path;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO0OO(Ljava/nio/file/Path;Ljava/io/IOException;)Ljava/nio/file/FileVisitResult;
    .locals 3
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/io/IOException;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "directory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/ninja/engine/ve;->OooO00o()Ljava/nio/file/FileVisitResult;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooOo00:Lcom/ninja/engine/oo0OOO00;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooOo0:Ljava/nio/file/Path;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooOo0O:Ljava/nio/file/Path;

    .line 18
    .line 19
    invoke-static {v0, v1, v2, p1, p2}, Lcom/ninja/engine/Se;->Oooo0(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oOO0oOOo;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p2, Ljava/io/IOException;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Se$OooO0o$OooO0Oo;->OooO0OO(Ljava/nio/file/Path;Ljava/io/IOException;)Ljava/nio/file/FileVisitResult;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
