.class public final synthetic Lcom/ninja/engine/Se$OooO0o$OooO0OO;
.super Lcom/ninja/engine/oo0OOooo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Se$OooO0o;->OooO0OO(Lcom/ninja/engine/oOooOO0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0OOooo;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Ljava/nio/file/Path;",
        "Ljava/lang/Exception;",
        "Ljava/nio/file/FileVisitResult;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOoo:Ljava/nio/file/Path;

.field public final synthetic OooOoo0:Lcom/ninja/engine/oo0OOO00;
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

.field public final synthetic OooOooO:Ljava/nio/file/Path;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;)V
    .locals 6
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
    iput-object p1, p0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->OooOoo0:Lcom/ninja/engine/oo0OOO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->OooOoo:Ljava/nio/file/Path;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->OooOooO:Ljava/nio/file/Path;

    .line 6
    .line 7
    const-string v4, "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;"

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v1, 0x2

    .line 11
    const-class v2, Lcom/ninja/engine/ooooo0$OooO00o;

    .line 12
    .line 13
    const-string v3, "error"

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oo0OOooo;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oOO0oOOo;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p2, Ljava/lang/Exception;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->o000OOo(Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final o000OOo(Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;
    .locals 3
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Exception;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "p0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "p1"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->OooOoo0:Lcom/ninja/engine/oo0OOO00;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->OooOoo:Ljava/nio/file/Path;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o$OooO0OO;->OooOooO:Ljava/nio/file/Path;

    .line 16
    .line 17
    invoke-static {v0, v1, v2, p1, p2}, Lcom/ninja/engine/Se;->Oooo0(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
