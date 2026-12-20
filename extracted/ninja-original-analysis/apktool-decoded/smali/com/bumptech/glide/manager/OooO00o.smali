.class public final Lcom/bumptech/glide/manager/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/manager/OooO00o$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/lifecycle/OooO0oo;",
            "Lcom/ninja/engine/Sl;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/bumptech/glide/manager/OooO00o;->OooO00o:Ljava/util/Map;

    iput-object p1, p0, Lcom/bumptech/glide/manager/OooO00o;->OooO0O0:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/lifecycle/OooO0oo;)Lcom/ninja/engine/Sl;
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO00o;->OooO00o:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/ninja/engine/Sl;

    .line 11
    .line 12
    return-object p1
.end method

.method public OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Landroidx/lifecycle/OooO0oo;Landroidx/fragment/app/FragmentManager;Z)Lcom/ninja/engine/Sl;
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p3}, Lcom/bumptech/glide/manager/OooO00o;->OooO00o(Landroidx/lifecycle/OooO0oo;)Lcom/ninja/engine/Sl;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    new-instance v0, Lcom/bumptech/glide/manager/LifecycleLifecycle;

    .line 11
    .line 12
    invoke-direct {v0, p3}, Lcom/bumptech/glide/manager/LifecycleLifecycle;-><init>(Landroidx/lifecycle/OooO0oo;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/bumptech/glide/manager/OooO00o;->OooO0O0:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    .line 16
    .line 17
    new-instance v2, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;

    .line 18
    .line 19
    invoke-direct {v2, p0, p4}, Lcom/bumptech/glide/manager/OooO00o$OooO0O0;-><init>(Lcom/bumptech/glide/manager/OooO00o;Landroidx/fragment/app/FragmentManager;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1, p2, v0, v2, p1}, Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;->OooO00o(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/O00ooooO;Lcom/ninja/engine/Ul;Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p2, p0, Lcom/bumptech/glide/manager/OooO00o;->OooO00o:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance p2, Lcom/bumptech/glide/manager/OooO00o$OooO00o;

    .line 32
    .line 33
    invoke-direct {p2, p0, p3}, Lcom/bumptech/glide/manager/OooO00o$OooO00o;-><init>(Lcom/bumptech/glide/manager/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p2}, Lcom/bumptech/glide/manager/LifecycleLifecycle;->OooO0o0(Lcom/ninja/engine/o0o00000;)V

    .line 37
    .line 38
    .line 39
    if-eqz p5, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/ninja/engine/Sl;->OooO0O0()V

    .line 42
    .line 43
    .line 44
    :cond_0
    move-object v0, p1

    .line 45
    :cond_1
    return-object v0
.end method
