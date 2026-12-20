.class public Lcom/bumptech/glide/OooO0OO;
.super Landroid/content/ContextWrapper;
.source "SourceFile"


# static fields
.field public static final OooOO0O:Lcom/ninja/engine/sB;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/sB<",
            "**>;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO:I

.field public final OooO00o:Lcom/ninja/engine/o00oooOO;

.field public final OooO0O0:Lcom/ninja/engine/oo0o0oO$OooO0O0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0o0oO$OooO0O0<",
            "Lcom/ninja/engine/ul;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/ooOOooO0;

.field public final OooO0Oo:Lcom/bumptech/glide/OooO00o$OooO00o;

.field public final OooO0o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/ninja/engine/sB<",
            "**>;>;"
        }
    .end annotation
.end field

.field public final OooO0o0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final OooO0oO:Lcom/ninja/engine/oOo00OO;

.field public final OooO0oo:Lcom/bumptech/glide/OooO0Oo;

.field public OooOO0:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ninja/engine/oo0Ooo0O;

    invoke-direct {v0}, Lcom/ninja/engine/oo0Ooo0O;-><init>()V

    sput-object v0, Lcom/bumptech/glide/OooO0OO;->OooOO0O:Lcom/ninja/engine/sB;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/oo0o0oO$OooO0O0;Lcom/ninja/engine/ooOOooO0;Lcom/bumptech/glide/OooO00o$OooO00o;Ljava/util/Map;Ljava/util/List;Lcom/ninja/engine/oOo00OO;Lcom/bumptech/glide/OooO0Oo;I)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o00oooOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0o0oO$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/ooOOooO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Lcom/bumptech/glide/OooO00o$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p6    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p8    # Lcom/ninja/engine/oOo00OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p9    # Lcom/bumptech/glide/OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o00oooOO;",
            "Lcom/ninja/engine/oo0o0oO$OooO0O0<",
            "Lcom/ninja/engine/ul;",
            ">;",
            "Lcom/ninja/engine/ooOOooO0;",
            "Lcom/bumptech/glide/OooO00o$OooO00o;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/ninja/engine/sB<",
            "**>;>;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lcom/ninja/engine/oOo00OO;",
            "Lcom/bumptech/glide/OooO0Oo;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lcom/bumptech/glide/OooO0OO;->OooO00o:Lcom/ninja/engine/o00oooOO;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/bumptech/glide/OooO0OO;->OooO0OO:Lcom/ninja/engine/ooOOooO0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/bumptech/glide/OooO0OO;->OooO0Oo:Lcom/bumptech/glide/OooO00o$OooO00o;

    .line 13
    .line 14
    iput-object p7, p0, Lcom/bumptech/glide/OooO0OO;->OooO0o0:Ljava/util/List;

    .line 15
    .line 16
    iput-object p6, p0, Lcom/bumptech/glide/OooO0OO;->OooO0o:Ljava/util/Map;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/bumptech/glide/OooO0OO;->OooO0oO:Lcom/ninja/engine/oOo00OO;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/bumptech/glide/OooO0OO;->OooO0oo:Lcom/bumptech/glide/OooO0Oo;

    .line 21
    .line 22
    iput p10, p0, Lcom/bumptech/glide/OooO0OO;->OooO:I

    .line 23
    .line 24
    invoke-static {p3}, Lcom/ninja/engine/oo0o0oO;->OooO00o(Lcom/ninja/engine/oo0o0oO$OooO0O0;)Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/bumptech/glide/OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/ul;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0o0oO$OooO0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/oo0o0oO$OooO0O0;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/ul;

    .line 8
    .line 9
    return-object v0
.end method

.method public OooO00o(Landroid/widget/ImageView;Ljava/lang/Class;)Lcom/ninja/engine/dH;
    .locals 1
    .param p1    # Landroid/widget/ImageView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<X:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/widget/ImageView;",
            "Ljava/lang/Class<",
            "TX;>;)",
            "Lcom/ninja/engine/dH<",
            "Landroid/widget/ImageView;",
            "TX;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0OO:Lcom/ninja/engine/ooOOooO0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/ooOOooO0;->OooO00o(Landroid/widget/ImageView;Ljava/lang/Class;)Lcom/ninja/engine/dH;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0O0()Lcom/ninja/engine/o00oooOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO00o:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0o0:Ljava/util/List;

    return-object v0
.end method

.method public declared-synchronized OooO0Oo()Lcom/ninja/engine/Vl;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooOO0:Lcom/ninja/engine/Vl;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0Oo:Lcom/bumptech/glide/OooO00o$OooO00o;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/bumptech/glide/OooO00o$OooO00o;->OooO00o()Lcom/ninja/engine/Vl;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->o00oO0O()Lcom/ninja/engine/o0OOooO0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooOO0:Lcom/ninja/engine/Vl;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooOO0:Lcom/ninja/engine/Vl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0

    .line 28
    throw v0
.end method

.method public OooO0o()Lcom/ninja/engine/oOo00OO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0oO:Lcom/ninja/engine/oOo00OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0(Ljava/lang/Class;)Lcom/ninja/engine/sB;
    .locals 4
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/ninja/engine/sB<",
            "*TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0o:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/sB;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/bumptech/glide/OooO0OO;->OooO0o:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Class;

    .line 38
    .line 39
    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/ninja/engine/sB;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    if-nez v0, :cond_2

    .line 53
    .line 54
    sget-object v0, Lcom/bumptech/glide/OooO0OO;->OooOO0O:Lcom/ninja/engine/sB;

    .line 55
    .line 56
    :cond_2
    return-object v0
.end method

.method public OooO0oO()Lcom/bumptech/glide/OooO0Oo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO0oo:Lcom/bumptech/glide/OooO0Oo;

    return-object v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/bumptech/glide/OooO0OO;->OooO:I

    return v0
.end method
