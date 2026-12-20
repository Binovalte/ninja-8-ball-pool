.class public final synthetic Lcom/ninja/engine/Se$OooO0o$OooO00o;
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
        "Ljava/nio/file/attribute/BasicFileAttributes;",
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
            "Lcom/ninja/engine/oO0OOOo;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Lcom/ninja/engine/oO0OOo0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOooO:Ljava/nio/file/Path;

.field public final synthetic OooOooo:Lcom/ninja/engine/oo0OOO00;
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


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oO0OOOo;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "+",
            "Lcom/ninja/engine/oO0OOo0;",
            ">;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/lang/Exception;",
            "+",
            "Lcom/ninja/engine/Qb;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOoo0:Lcom/ninja/engine/oo0OOO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOoo:Ljava/nio/file/Path;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOooO:Ljava/nio/file/Path;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOooo:Lcom/ninja/engine/oo0OOO00;

    .line 8
    .line 9
    const-string v4, "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;"

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v1, 0x2

    .line 13
    const-class v2, Lcom/ninja/engine/ooooo0$OooO00o;

    .line 14
    .line 15
    const-string v3, "copy"

    .line 16
    .line 17
    move-object v0, p0

    .line 18
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oo0OOooo;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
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
    invoke-static {p2}, Lcom/ninja/engine/Ue;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/attribute/BasicFileAttributes;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Se$OooO0o$OooO00o;->o000OOo(Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final o000OOo(Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;
    .locals 7
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/nio/file/attribute/BasicFileAttributes;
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
    iget-object v1, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOoo0:Lcom/ninja/engine/oo0OOO00;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOoo:Ljava/nio/file/Path;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOooO:Ljava/nio/file/Path;

    .line 16
    .line 17
    iget-object v4, p0, Lcom/ninja/engine/Se$OooO0o$OooO00o;->OooOooo:Lcom/ninja/engine/oo0OOO00;

    .line 18
    .line 19
    move-object v5, p1

    .line 20
    move-object v6, p2

    .line 21
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/Se;->Oooo00o(Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
