.class public abstract Lcom/ninja/engine/o0O00OoO;
.super Lcom/ninja/engine/kc;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/oooO0000;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/kc;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAtomic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Atomic.kt\nkotlinx/coroutines/internal/AtomicOp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _consensus:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_consensus"

    .line 4
    .line 5
    const-class v2, Lcom/ninja/engine/o0O00OoO;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/o0O00OoO;->OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/kc;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/o0oO0Ooo;->OooO00o:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/o0O00OoO;->_consensus:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract OooO(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public OooO00o()Lcom/ninja/engine/o0O00OoO;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public final OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00OoO;->_consensus:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO00o:Ljava/lang/Object;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O00OoO;->OooO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0O00OoO;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o0O00OoO;->OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public abstract OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)V
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation
.end method

.method public final OooO0o()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00OoO;->_consensus:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00OoO;->_consensus:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO00o:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    sget-object v0, Lcom/ninja/engine/o0O00OoO;->OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    .line 10
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/o0O00OoO;->_consensus:Ljava/lang/Object;

    .line 18
    .line 19
    return-object p1
.end method

.method public OooO0oO()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final OooO0oo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O00OoO;->_consensus:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0oO0Ooo;->OooO00o:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method
