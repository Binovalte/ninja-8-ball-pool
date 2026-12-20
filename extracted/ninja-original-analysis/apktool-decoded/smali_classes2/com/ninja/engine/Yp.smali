.class public final Lcom/ninja/engine/Yp;
.super Lcom/ninja/engine/Xp;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Xp<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final OooOo:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TE;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;Lcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0o00o00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TE;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Xp;-><init>(Ljava/lang/Object;Lcom/ninja/engine/o0o00o00;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/ninja/engine/Yp;->OooOo:Lcom/ninja/engine/oo0OO00;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public o0000()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/OoO00;->o0000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/Yp;->o0000OOo()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public o0000OOo()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Yp;->OooOo:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/Xp;->o0000OO0()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/ninja/engine/Xp;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 8
    .line 9
    invoke-interface {v2}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/ec;->OooO0O0(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oO0OoO;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
