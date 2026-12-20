.class public abstract Lcom/ninja/engine/oO0OOOoo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<N:",
        "Lcom/ninja/engine/oO0OOOoo<",
        "TN;>;>",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n106#1,7:243\n1#2:250\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n114#1:243,7\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field public static final synthetic OooO0O0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _next:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field private volatile synthetic _prev:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "_next"

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/oO0OOOoo;

    .line 4
    .line 5
    const-class v2, Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/oO0OOOoo;->OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    const-string v0, "_prev"

    .line 14
    .line 15
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/ninja/engine/oO0OOOoo;->OooO0O0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0OOOoo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OOOoo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oO0OOOoo;->_next:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/oO0OOOoo;->_prev:Ljava/lang/Object;

    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic OooO00o(Lcom/ninja/engine/oO0OOOoo;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO0o0()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final OooO()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO0Oo()Lcom/ninja/engine/oO0OOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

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

.method public final OooO0O0()V
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0OOOoo;->OooO0O0:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->lazySet(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final OooO0OO()Lcom/ninja/engine/oO0OOOoo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO0o()Lcom/ninja/engine/oO0OOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOOoo;->OooO0oO()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lcom/ninja/engine/oO0OOOoo;->_prev:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lcom/ninja/engine/oO0OOOoo;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/oO0OOOoo;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO00o(Lcom/ninja/engine/oO0OOOoo;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    check-cast v0, Lcom/ninja/engine/oO0OOOoo;

    .line 14
    .line 15
    return-object v0
.end method

.method public final OooO0o()Lcom/ninja/engine/oO0OOOoo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OOOoo;->_prev:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/oO0OOOoo;

    .line 4
    .line 5
    return-object v0
.end method

.method public final OooO0o0()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OOOoo;->_next:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract OooO0oO()Z
.end method

.method public final OooO0oo()Lcom/ninja/engine/oO0OOOoo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO0Oo()Lcom/ninja/engine/oO0OOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOOoo;->OooO0oO()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOOoo;->OooO0Oo()Lcom/ninja/engine/oO0OOOoo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object v0
.end method

.method public final OooOO0()Z
    .locals 3

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0OOOoo;->OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-static {v0, p0, v1, v2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final OooOO0O(Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/oO0OOOoo;
    .locals 2
    .param p1    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00o;",
            ")TN;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO00o(Lcom/ninja/engine/oO0OOOoo;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/oO00o0;->OooO00o()Lcom/ninja/engine/dx;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/oO0OOOoo;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public final OooOO0o()V
    .locals 2

    .line 1
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO0OO()Lcom/ninja/engine/oO0OOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/oO0OOOoo;->OooO0oo()Lcom/ninja/engine/oO0OOOoo;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v0, v1, Lcom/ninja/engine/oO0OOOoo;->_prev:Ljava/lang/Object;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iput-object v1, v0, Lcom/ninja/engine/oO0OOOoo;->_next:Ljava/lang/Object;

    .line 14
    .line 15
    :cond_1
    invoke-virtual {v1}, Lcom/ninja/engine/oO0OOOoo;->OooO0oO()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/ninja/engine/oO0OOOoo;->OooO0oO()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final OooOOO0(Lcom/ninja/engine/oO0OOOoo;)Z
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0OOOoo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0OOOoo;->OooO00o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method
