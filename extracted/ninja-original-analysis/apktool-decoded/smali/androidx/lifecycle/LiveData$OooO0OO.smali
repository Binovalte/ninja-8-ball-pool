.class public abstract Landroidx/lifecycle/LiveData$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/xb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/xb<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public OooOo0:I

.field public OooOo00:Z

.field public final synthetic OooOo0O:Landroidx/lifecycle/LiveData;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/xb<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo0O:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo0:I

    .line 8
    .line 9
    iput-object p2, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOOoo:Lcom/ninja/engine/xb;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0o0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo00:Z

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo00:Z

    iget-object v0, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo0O:Landroidx/lifecycle/LiveData;

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, -0x1

    :goto_0
    invoke-virtual {v0, p1}, Landroidx/lifecycle/LiveData;->OooO0OO(I)V

    iget-boolean p1, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo00:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, Landroidx/lifecycle/LiveData$OooO0OO;->OooOo0O:Landroidx/lifecycle/LiveData;

    invoke-virtual {p1, p0}, Landroidx/lifecycle/LiveData;->OooO0o0(Landroidx/lifecycle/LiveData$OooO0OO;)V

    :cond_2
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/O0O000O;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public abstract OooO0oo()Z
.end method
