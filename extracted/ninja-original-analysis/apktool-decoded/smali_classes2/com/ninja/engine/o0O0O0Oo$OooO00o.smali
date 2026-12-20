.class public final Lcom/ninja/engine/o0O0O0Oo$OooO00o;
.super Lcom/ninja/engine/oooOOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0O0O0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$AwaitAllNode\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,127:1\n11328#2:128\n11663#2,3:129\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$AwaitAllNode\n*L\n121#1:128\n121#1:129,3\n*E\n"
.end annotation


# instance fields
.field public OooOo:Lcom/ninja/engine/oOOO0OO0;

.field public final OooOo0o:Lcom/ninja/engine/o0o00o00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0o00o00<",
            "Ljava/util/List<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoO0:Lcom/ninja/engine/o0O0O0Oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0O0O0Oo<",
            "TT;>;"
        }
    .end annotation
.end field

.field private volatile synthetic _disposer:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0O0O0Oo;Lcom/ninja/engine/o0o00o00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0O0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o00<",
            "-",
            "Ljava/util/List<",
            "+TT;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOoO0:Lcom/ninja/engine/o0O0O0Oo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/oooOOO0;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->_disposer:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->o0000O(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method

.method public o0000O(Ljava/lang/Throwable;)V
    .locals 5
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/o0o00o00;->Oooo0o(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/ninja/engine/o0o00o00;->o00oO0O(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->o0000OOO()Lcom/ninja/engine/o0O0O0Oo$OooO0O0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/ninja/engine/o0O0O0Oo$OooO0O0;->OooO0Oo()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOoO0:Lcom/ninja/engine/o0O0O0Oo;

    .line 27
    .line 28
    sget-object v0, Lcom/ninja/engine/o0O0O0Oo;->OooO0O0:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    iget-object p1, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOo0o:Lcom/ninja/engine/o0o00o00;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOoO0:Lcom/ninja/engine/o0O0O0Oo;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/ninja/engine/o0O0O0Oo;->OooO00o(Lcom/ninja/engine/o0O0O0Oo;)[Lcom/ninja/engine/oOO0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Ljava/util/ArrayList;

    .line 45
    .line 46
    array-length v2, v0

    .line 47
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 48
    .line 49
    .line 50
    array-length v2, v0

    .line 51
    const/4 v3, 0x0

    .line 52
    :goto_0
    if-ge v3, v2, :cond_1

    .line 53
    .line 54
    aget-object v4, v0, v3

    .line 55
    .line 56
    invoke-interface {v4}, Lcom/ninja/engine/oOO0;->OooOOo()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    sget-object v0, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 67
    .line 68
    invoke-static {v1}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_1
    return-void
.end method

.method public final o0000OOO()Lcom/ninja/engine/o0O0O0Oo$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0O0O0Oo<",
            "TT;>.OooO0O0;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->_disposer:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/ninja/engine/o0O0O0Oo$OooO0O0;

    .line 4
    .line 5
    return-object v0
.end method

.method public final o0000OOo()Lcom/ninja/engine/oOOO0OO0;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const-string v0, "handle"

    .line 7
    .line 8
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0
.end method

.method public final o0000Oo(Lcom/ninja/engine/oOOO0OO0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOO0OO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->OooOo:Lcom/ninja/engine/oOOO0OO0;

    .line 2
    .line 3
    return-void
.end method

.method public final o0000Oo0(Lcom/ninja/engine/o0O0O0Oo$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0O0Oo$OooO0O0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O0O0Oo<",
            "TT;>.OooO0O0;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O0O0Oo$OooO00o;->_disposer:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
