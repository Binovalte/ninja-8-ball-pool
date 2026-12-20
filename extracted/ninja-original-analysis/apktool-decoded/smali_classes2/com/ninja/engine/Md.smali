.class public final Lcom/ninja/engine/Md;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Ljava/nio/file/Path;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/Md;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0Oo:Ljava/util/Iterator;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "Lcom/ninja/engine/Md;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/nio/file/Path;Ljava/lang/Object;Lcom/ninja/engine/Md;)V
    .locals 1
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Md;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/Md;->OooO00o:Ljava/nio/file/Path;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/ninja/engine/Md;->OooO0O0:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/ninja/engine/Md;->OooO0OO:Lcom/ninja/engine/Md;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final OooO00o()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/ninja/engine/Md;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Md;->OooO0Oo:Ljava/util/Iterator;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Md;->OooO0O0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO()Lcom/ninja/engine/Md;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Md;->OooO0OO:Lcom/ninja/engine/Md;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo()Ljava/nio/file/Path;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Md;->OooO00o:Ljava/nio/file/Path;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o0(Ljava/util/Iterator;)V
    .locals 0
    .param p1    # Ljava/util/Iterator;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "Lcom/ninja/engine/Md;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Md;->OooO0Oo:Ljava/util/Iterator;

    .line 2
    .line 3
    return-void
.end method
