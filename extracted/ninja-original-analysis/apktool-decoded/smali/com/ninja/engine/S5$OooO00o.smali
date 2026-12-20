.class public Lcom/ninja/engine/S5$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/xb;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/S5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/xb<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Landroidx/lifecycle/LiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/xb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/xb<",
            "-TV;>;"
        }
    .end annotation
.end field

.field public OooO0OO:I


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "TV;>;",
            "Lcom/ninja/engine/xb<",
            "-TV;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO0OO:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/S5$OooO00o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/ninja/engine/S5$OooO00o;->OooO0O0:Lcom/ninja/engine/xb;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/LiveData;->OooOO0o(Lcom/ninja/engine/xb;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO0OO:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/S5$OooO00o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/lifecycle/LiveData;->OooO0oO()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->OooO0oO()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO0OO:I

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO0O0:Lcom/ninja/engine/xb;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/ninja/engine/xb;->OooO0O0(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/S5$OooO00o;->OooO00o:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/LiveData;->OooOOOo(Lcom/ninja/engine/xb;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
