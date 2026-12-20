.class public final Landroidx/recyclerview/widget/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/OooO0OO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/recyclerview/widget/OooO$OooO0o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/OooO$OooO0o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/OooO$OooO0o;)V
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/OooO$OooO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Ljava/util/concurrent/Executor;",
            "Landroidx/recyclerview/widget/OooO$OooO0o<",
            "TT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0OO;->OooO00o:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0OO;->OooO0O0:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Landroidx/recyclerview/widget/OooO0OO;->OooO0OO:Landroidx/recyclerview/widget/OooO$OooO0o;

    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0OO;->OooO0O0:Ljava/util/concurrent/Executor;

    return-object v0
.end method

.method public OooO0O0()Landroidx/recyclerview/widget/OooO$OooO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/recyclerview/widget/OooO$OooO0o<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0OO;->OooO0OO:Landroidx/recyclerview/widget/OooO$OooO0o;

    return-object v0
.end method

.method public OooO0OO()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0OO;->OooO00o:Ljava/util/concurrent/Executor;

    return-object v0
.end method
