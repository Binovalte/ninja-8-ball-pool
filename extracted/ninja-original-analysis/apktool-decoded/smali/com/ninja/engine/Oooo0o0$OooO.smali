.class public final Lcom/ninja/engine/Oooo0o0$OooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO"
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/Oooo0o0$OooO;


# instance fields
.field public volatile OooO00o:Ljava/lang/Thread;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public volatile OooO0O0:Lcom/ninja/engine/Oooo0o0$OooO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0o0$OooO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/Oooo0o0$OooO;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/Oooo0o0$OooO;->OooO0OO:Lcom/ninja/engine/Oooo0o0$OooO;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcom/ninja/engine/Oooo0o0;->OooOoO0:Lcom/ninja/engine/Oooo0o0$OooO0O0;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/Oooo0o0$OooO0O0;->OooO0o0(Lcom/ninja/engine/Oooo0o0$OooO;Ljava/lang/Thread;)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/Oooo0o0$OooO;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/Oooo0o0;->OooOoO0:Lcom/ninja/engine/Oooo0o0$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/Oooo0o0$OooO0O0;->OooO0Oo(Lcom/ninja/engine/Oooo0o0$OooO;Lcom/ninja/engine/Oooo0o0$OooO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo0o0$OooO;->OooO00o:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/ninja/engine/Oooo0o0$OooO;->OooO00o:Ljava/lang/Thread;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/concurrent/locks/LockSupport;->unpark(Ljava/lang/Thread;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
