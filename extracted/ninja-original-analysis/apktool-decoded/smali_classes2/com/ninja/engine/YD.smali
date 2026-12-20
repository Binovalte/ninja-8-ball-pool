.class public final Lcom/ninja/engine/YD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Hp;


# annotations
.annotation build Lcom/ninja/engine/ui;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Hp<",
        "TR;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectUnbiased.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1849#2,2:71\n*S KotlinDebug\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl\n*L\n46#1:71,2\n*E\n"
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/Ip;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ip<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final OooOo00:Ljava/util/ArrayList;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/Ip;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcom/ninja/engine/Ip;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/YD;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final OooO00o()Ljava/util/ArrayList;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0()Lcom/ninja/engine/Ip;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Ip<",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ip;->o0000o0O(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooO0Oo()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Ip;->Oooo0O0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/ninja/engine/oo0OO00o;

    .line 31
    .line 32
    invoke-interface {v1}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    iget-object v1, p0, Lcom/ninja/engine/YD;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lcom/ninja/engine/Ip;->o0000o0O(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOOoo:Lcom/ninja/engine/Ip;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/ninja/engine/Ip;->o0000o0()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method

.method public OooO0oO(Lcom/ninja/engine/Jp;Lcom/ninja/engine/oo0OO00;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Jp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Jp;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/YD$OooO00o;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/ninja/engine/YD$OooO00o;-><init>(Lcom/ninja/engine/Jp;Lcom/ninja/engine/YD;Lcom/ninja/engine/oo0OO00;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooO0oo(Lcom/ninja/engine/Kp;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Kp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Q:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Kp<",
            "+TQ;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TQ;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/YD$OooO0O0;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/ninja/engine/YD$OooO0O0;-><init>(Lcom/ninja/engine/Kp;Lcom/ninja/engine/YD;Lcom/ninja/engine/oo0OO0oo;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooo00O(Lcom/ninja/engine/Lp;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Lp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Ljava/lang/Object;",
            "Q:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Lp<",
            "-TP;+TQ;>;TP;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TQ;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/YD$OooO0OO;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2, p3}, Lcom/ninja/engine/YD$OooO0OO;-><init>(Lcom/ninja/engine/Lp;Lcom/ninja/engine/YD;Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Oooo0oo(Lcom/ninja/engine/Lp;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Lp;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Ljava/lang/Object;",
            "Q:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Lp<",
            "-TP;+TQ;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TQ;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/Hp$OooO00o;->OooO00o(Lcom/ninja/engine/Hp;Lcom/ninja/engine/Lp;Lcom/ninja/engine/oo0OO0oo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooooOo(JLcom/ninja/engine/oo0OO00;)V
    .locals 2
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YD;->OooOo00:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/YD$OooO0Oo;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/ninja/engine/YD$OooO0Oo;-><init>(Lcom/ninja/engine/YD;JLcom/ninja/engine/oo0OO00;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
