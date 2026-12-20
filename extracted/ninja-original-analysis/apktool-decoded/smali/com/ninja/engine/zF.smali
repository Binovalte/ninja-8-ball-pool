.class public Lcom/ninja/engine/zF;
.super Lcom/ninja/engine/o0OO00OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "A:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o0OO00OO<",
        "TK;TA;>;"
    }
.end annotation


# instance fields
.field public final OooO:Lcom/ninja/engine/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/m<",
            "TA;>;"
        }
    .end annotation
.end field

.field public final OooOO0:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TA;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/F;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/F<",
            "TA;>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/zF;-><init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/F;Ljava/lang/Object;)V
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/F<",
            "TA;>;TA;)V"
        }
    .end annotation

    .line 2
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ninja/engine/o0OO00OO;-><init>(Ljava/util/List;)V

    new-instance v0, Lcom/ninja/engine/m;

    invoke-direct {v0}, Lcom/ninja/engine/m;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/zF;->OooO:Lcom/ninja/engine/m;

    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO00OO;->OooOOO(Lcom/ninja/engine/F;)V

    iput-object p2, p0, Lcom/ninja/engine/zF;->OooOO0:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/O0;F)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/O0<",
            "TK;>;F)TA;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/zF;->OooO0oo()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0OO()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00OO;->OooO0o0:Lcom/ninja/engine/F;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/ninja/engine/zF;->OooOO0:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00OO;->OooO0o()F

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00OO;->OooO0o()F

    .line 10
    .line 11
    .line 12
    move-result v6

    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO00OO;->OooO0o()F

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v3, v4

    .line 20
    invoke-virtual/range {v0 .. v7}, Lcom/ninja/engine/F;->OooO0O0(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public OooOO0O()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00OO;->OooO0o0:Lcom/ninja/engine/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/ninja/engine/o0OO00OO;->OooOO0O()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooOOO0(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0OO00OO;->OooO0Oo:F

    .line 2
    .line 3
    return-void
.end method
