.class public final Lcom/ninja/engine/o0oOo00O;
.super Lcom/ninja/engine/o0o0Ooo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o0o0Ooo0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelLimitedFlowMerge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1849#2,2:101\n*S KotlinDebug\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelLimitedFlowMerge\n*L\n95#1:101,2\n*E\n"
.end annotation


# instance fields
.field public final OooOo0O:Ljava/lang/Iterable;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Iterable;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V
    .locals 0
    .param p1    # Ljava/lang/Iterable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;>;",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2, p3, p4}, Lcom/ninja/engine/o0o0Ooo0;-><init>(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    iput-object p1, p0, Lcom/ninja/engine/o0oOo00O;->OooOo0O:Ljava/lang/Iterable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Iterable;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 2
    sget-object p2, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x2

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    sget-object p4, Lcom/ninja/engine/o0Oo0oOo;->OooOOoo:Lcom/ninja/engine/o0Oo0oOo;

    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0oOo00O;-><init>(Ljava/lang/Iterable;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 8
    .param p1    # Lcom/ninja/engine/Ph;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Ph<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p2, Lcom/ninja/engine/Zp;

    .line 2
    .line 3
    invoke-direct {p2, p1}, Lcom/ninja/engine/Zp;-><init>(Lcom/ninja/engine/Wp;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/o0oOo00O;->OooOo0O:Ljava/lang/Iterable;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/ninja/engine/oo000oO;

    .line 23
    .line 24
    new-instance v5, Lcom/ninja/engine/o0oOo00O$OooO00o;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v5, v1, p2, v2}, Lcom/ninja/engine/o0oOo00O$OooO00o;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/Zp;Lcom/ninja/engine/oOo00OOO;)V

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x3

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    move-object v2, p1

    .line 35
    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/o0OoO0Oo;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0o0OO0;Lcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/oooO;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 40
    .line 41
    return-object p1
.end method

.method public OooOO0(Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)Lcom/ninja/engine/o0o0Ooo0;
    .locals 2
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/o0Oo0oOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "I",
            "Lcom/ninja/engine/o0Oo0oOo;",
            ")",
            "Lcom/ninja/engine/o0o0Ooo0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oOo00O;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0oOo00O;->OooOo0O:Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, Lcom/ninja/engine/o0oOo00O;-><init>(Ljava/lang/Iterable;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/o0Oo0oOo;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public OooOOOO(Lcom/ninja/engine/oO0o0O0;)Lcom/ninja/engine/Vk;
    .locals 3
    .param p1    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O0;",
            ")",
            "Lcom/ninja/engine/Vk<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o0Ooo0;->OooOOoo:Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0o0Ooo0;->OooOo00:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0o0Ooo0;->OooOOO0()Lcom/ninja/engine/oo0OO0oo;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/Nh;->OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;ILcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/Vk;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
