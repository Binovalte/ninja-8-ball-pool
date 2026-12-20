.class public Lcom/ninja/engine/r6$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/iz$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/r6;->OooO0O0(Lcom/ninja/engine/iz$OooO00o;)Lcom/ninja/engine/iz$OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/iz$OooO00o<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final OooO:I = 0x3

.field public static final OooO0oO:I = 0x1

.field public static final OooO0oo:I = 0x2

.field public static final OooOO0:I = 0x4


# instance fields
.field public final OooO00o:Lcom/ninja/engine/r6$OooO0OO;

.field public final OooO0O0:Ljava/util/concurrent/Executor;

.field public OooO0OO:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public OooO0Oo:Ljava/lang/Runnable;

.field public final synthetic OooO0o:Lcom/ninja/engine/r6;

.field public final synthetic OooO0o0:Lcom/ninja/engine/iz$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/r6;Lcom/ninja/engine/iz$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0o:Lcom/ninja/engine/r6;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0:Lcom/ninja/engine/iz$OooO00o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/ninja/engine/r6$OooO0OO;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/ninja/engine/r6$OooO0OO;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 14
    .line 15
    sget-object p1, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0OO:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 26
    .line 27
    new-instance p1, Lcom/ninja/engine/r6$OooO0O0$OooO00o;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lcom/ninja/engine/r6$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/r6$OooO0O0;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0Oo:Ljava/lang/Runnable;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public OooO00o(IIIII)V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v6, 0x0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move v5, p5

    .line 8
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0(IIIIIILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO0O0;->OooO0oO(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/uz$OooO00o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/uz$OooO00o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO(IILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO0O0;->OooO0o(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public OooO0OO(II)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o(III)Lcom/ninja/engine/r6$OooO0Oo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO0O0;->OooO0o(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0Oo(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v0, p1, v1}, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO(IILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO0O0;->OooO0oO(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final OooO0o(Lcom/ninja/engine/r6$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/r6$OooO0OO;->OooO0OO(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooO0o0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0OO:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0O0:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO0Oo:Ljava/lang/Runnable;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final OooO0oO(Lcom/ninja/engine/r6$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO0O0;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/r6$OooO0OO;->OooO0Oo(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/r6$OooO0O0;->OooO0o0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
