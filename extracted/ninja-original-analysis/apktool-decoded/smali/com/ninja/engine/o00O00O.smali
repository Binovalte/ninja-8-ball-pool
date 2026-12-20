.class public Lcom/ninja/engine/o00O00O;
.super Lcom/ninja/engine/o0O0oooO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0O0oooO<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x64

    .line 1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ninja/engine/o0O0oooO;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/O0<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0O0oooO;-><init>(Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o0OO00OO;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0OO00OO<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOoo0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0O0oooO;->OooO00o:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/ooOoo0;-><init>(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic OooO0O0()Ljava/util/List;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0O0oooO;->OooO0O0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooO0OO()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0O0oooO;->OooO0OO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0O0oooO;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
