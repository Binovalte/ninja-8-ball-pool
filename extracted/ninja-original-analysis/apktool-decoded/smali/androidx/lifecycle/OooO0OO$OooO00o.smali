.class public final Landroidx/lifecycle/OooO0OO$OooO00o;
.super Landroidx/lifecycle/LiveData;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/OooO0OO;-><init>(Ljava/util/concurrent/Executor;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/lifecycle/LiveData<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOO0:Landroidx/lifecycle/OooO0OO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/OooO0OO<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/OooO0OO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/OooO0OO<",
            "TT;>;)V"
        }
    .end annotation

    iput-object p1, p0, Landroidx/lifecycle/OooO0OO$OooO00o;->OooOOO0:Landroidx/lifecycle/OooO0OO;

    invoke-direct {p0}, Landroidx/lifecycle/LiveData;-><init>()V

    return-void
.end method


# virtual methods
.method public OooOOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooO0OO$OooO00o;->OooOOO0:Landroidx/lifecycle/OooO0OO;

    invoke-virtual {v0}, Landroidx/lifecycle/OooO0OO;->OooO0o0()Ljava/util/concurrent/Executor;

    move-result-object v0

    iget-object v1, p0, Landroidx/lifecycle/OooO0OO$OooO00o;->OooOOO0:Landroidx/lifecycle/OooO0OO;

    iget-object v1, v1, Landroidx/lifecycle/OooO0OO;->OooO0o:Ljava/lang/Runnable;

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
