.class public Lcom/ninja/engine/OoO00$OooO0O0;
.super Lcom/ninja/engine/OoO00$OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OoO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/ninja/engine/OoO00;",
        ">",
        "Lcom/ninja/engine/OoO00$OooO00o;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,671:1\n1#2:672\n*E\n"
.end annotation


# static fields
.field public static final synthetic OooO0Oo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private volatile synthetic _affectedNode:Ljava/lang/Object;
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
    const-string v1, "_affectedNode"

    .line 4
    .line 5
    const-class v2, Lcom/ninja/engine/OoO00$OooO0O0;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OoO00;",
            "TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/OoO00$OooO00o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0O0;->_affectedNode:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO()Lcom/ninja/engine/OoO00;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/ninja/engine/OoO00;->o0ooOO0(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0oO(Lcom/ninja/engine/OoO00$OooO0Oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0Oo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object p1, p1, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 5
    .line 6
    invoke-static {v0, p0, v1, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooO0oo()Lcom/ninja/engine/OoO00;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0O0;->_affectedNode:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    return-object v0
.end method

.method public OooOO0o(Lcom/ninja/engine/OoO00;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    if-eq p2, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    return p1
.end method

.method public OooOOO(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    sget-object v0, Lcom/ninja/engine/OoO00;->OooOo00:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 4
    .line 5
    invoke-static {v0, p2, p2, p1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 9
    .line 10
    sget-object p2, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 13
    .line 14
    invoke-static {p2, p1, p1, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 18
    .line 19
    return-object p1
.end method

.method public final OooOOO0(Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;
    .locals 1
    .param p1    # Lcom/ninja/engine/kc;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0O0;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/OoO00;->oo000o(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/kc;)Lcom/ninja/engine/OoO00;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
