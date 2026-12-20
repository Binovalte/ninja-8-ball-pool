.class public Lcom/ninja/engine/F;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/o0OO00OO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OO00OO<",
            "**>;"
        }
    .end annotation
.end field

.field public OooO0OO:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/m;

    invoke-direct {v0}, Lcom/ninja/engine/m;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/F;->OooO00o:Lcom/ninja/engine/m;

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/F;->OooO0OO:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/m;

    invoke-direct {v0}, Lcom/ninja/engine/m;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/F;->OooO00o:Lcom/ninja/engine/m;

    iput-object p1, p0, Lcom/ninja/engine/F;->OooO0OO:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/m;)Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/m<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/F;->OooO0OO:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p1
.end method

.method public final OooO0O0(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;
    .locals 8
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFTT;TT;FFF)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/F;->OooO00o:Lcom/ninja/engine/m;

    .line 2
    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    move v6, p6

    .line 9
    move v7, p7

    .line 10
    invoke-virtual/range {v0 .. v7}, Lcom/ninja/engine/m;->OooO0oo(FFLjava/lang/Object;Ljava/lang/Object;FFF)Lcom/ninja/engine/m;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/ninja/engine/F;->OooO00o(Lcom/ninja/engine/m;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final OooO0OO(Lcom/ninja/engine/o0OO00OO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OO00OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OO00OO<",
            "**>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/F;->OooO0O0:Lcom/ninja/engine/o0OO00OO;

    .line 2
    .line 3
    return-void
.end method

.method public final OooO0Oo(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/F;->OooO0OO:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/F;->OooO0O0:Lcom/ninja/engine/o0OO00OO;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/o0OO00OO;->OooOO0O()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
