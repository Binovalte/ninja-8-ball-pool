.class public final Lcom/ninja/engine/Se$OooO0o0;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Se;->Oooo0oO(Ljava/nio/file/Path;Ljava/nio/file/Path;Lcom/ninja/engine/oo0OOO00;ZLcom/ninja/engine/oo0OOO00;ILjava/lang/Object;)Ljava/nio/file/Path;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OOO00<",
        "Lcom/ninja/engine/oO0OOOo;",
        "Ljava/nio/file/Path;",
        "Ljava/nio/file/Path;",
        "Lcom/ninja/engine/oO0OOo0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo00:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/Se$OooO0o0;->OooOo00:Z

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0OOOo;Ljava/nio/file/Path;Ljava/nio/file/Path;)Lcom/ninja/engine/oO0OOo0;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "src"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dst"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/ninja/engine/Se$OooO0o0;->OooOo00:Z

    .line 17
    .line 18
    invoke-interface {p1, p2, p3, v0}, Lcom/ninja/engine/oO0OOOo;->OooO00o(Ljava/nio/file/Path;Ljava/nio/file/Path;Z)Lcom/ninja/engine/oO0OOo0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0OOOo;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/ninja/engine/oOO0oOOo;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p3}, Lcom/ninja/engine/oOO0oOOo;->OooO00o(Ljava/lang/Object;)Ljava/nio/file/Path;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/Se$OooO0o0;->OooO0OO(Lcom/ninja/engine/oO0OOOo;Ljava/nio/file/Path;Ljava/nio/file/Path;)Lcom/ninja/engine/oO0OOo0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
