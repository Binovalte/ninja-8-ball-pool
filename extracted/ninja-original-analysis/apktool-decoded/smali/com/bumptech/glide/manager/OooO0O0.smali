.class public Lcom/bumptech/glide/manager/OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

.field public static final OooO0oo:Ljava/lang/String; = "com.bumptech.glide.manager"
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field


# instance fields
.field public volatile OooO0OO:Lcom/ninja/engine/Sl;

.field public final OooO0Oo:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

.field public final OooO0o:Lcom/ninja/engine/oo0O0oOO;

.field public final OooO0o0:Lcom/ninja/engine/o00ooo0o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00ooo0o<",
            "Landroid/view/View;",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0oO:Lcom/bumptech/glide/manager/OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/bumptech/glide/manager/OooO0O0$OooO00o;

    invoke-direct {v0}, Lcom/bumptech/glide/manager/OooO0O0$OooO00o;-><init>()V

    sput-object v0, Lcom/bumptech/glide/manager/OooO0O0;->OooO:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v0}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    iput-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lcom/bumptech/glide/manager/OooO0O0;->OooO:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    :goto_0
    iput-object p1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0Oo:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    new-instance v0, Lcom/bumptech/glide/manager/OooO00o;

    invoke-direct {v0, p1}, Lcom/bumptech/glide/manager/OooO00o;-><init>(Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;)V

    iput-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oO:Lcom/bumptech/glide/manager/OooO00o;

    invoke-static {}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0O0()Lcom/ninja/engine/oo0O0oOO;

    move-result-object p1

    iput-object p1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o:Lcom/ninja/engine/oo0O0oOO;

    return-void
.end method

.method public static OooO00o(Landroid/app/Activity;)V
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/TargetApi;
        value = 0x11
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    move-result p0

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "You cannot start a load for a destroyed activity"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static OooO0O0()Lcom/ninja/engine/oo0O0oOO;
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/ooO00o0O;->OooO0oO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-boolean v0, Lcom/ninja/engine/ooO00o0O;->OooO0o:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/oOooOoo;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/ninja/engine/oOooOoo;-><init>()V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    :goto_0
    new-instance v0, Lcom/ninja/engine/oOOO0o0o;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/ninja/engine/oOOO0o0o;-><init>()V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static OooO0OO(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    instance-of v0, p0, Landroid/app/Activity;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/app/Activity;

    return-object p0

    :cond_0
    instance-of v0, p0, Landroid/content/ContextWrapper;

    if-eqz v0, :cond_1

    check-cast p0, Landroid/content/ContextWrapper;

    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static OooO0Oo(Ljava/util/Collection;Ljava/util/Map;)V
    .locals 2
    .param p0    # Ljava/util/Collection;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->Oooooo()Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->Oooooo()Landroid/view/View;

    move-result-object v1

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OooOOo()Landroidx/fragment/app/FragmentManager;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o00000O()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0Oo(Ljava/util/Collection;Ljava/util/Map;)V

    goto :goto_0

    :cond_3
    return-void
.end method

.method public static OooOOO0(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method


# virtual methods
.method public OooO(Landroid/view/View;)Lcom/ninja/engine/Sl;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooOo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "Unable to obtain a request manager for a view without a Context"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO(Landroid/content/Context;)Landroid/app/Activity;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    instance-of v1, v0, Lcom/ninja/engine/oo0O0000;

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    check-cast v0, Lcom/ninja/engine/oo0O0000;

    .line 48
    .line 49
    invoke-virtual {p0, p1, v0}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o0(Landroid/view/View;Lcom/ninja/engine/oo0O0000;)Landroidx/fragment/app/Fragment;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooOO0(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/Sl;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-virtual {p0, v0}, Lcom/bumptech/glide/manager/OooO0O0;->OooOO0O(Lcom/ninja/engine/oo0O0000;)Lcom/ninja/engine/Sl;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :goto_1
    return-object p1
.end method

.method public OooO0o(Landroid/app/Activity;)Lcom/ninja/engine/Sl;
    .locals 0
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final OooO0o0(Landroid/view/View;Lcom/ninja/engine/oo0O0000;)Landroidx/fragment/app/Fragment;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0O0000;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/gt;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/ninja/engine/oo0O0000;->Oooooo()Landroidx/fragment/app/FragmentManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o00000O()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0Oo(Ljava/util/Collection;Ljava/util/Map;)V

    .line 17
    .line 18
    .line 19
    const v0, 0x1020002

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    instance-of v1, v1, Landroid/view/View;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroid/view/View;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    :goto_1
    iget-object p1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o0:Lcom/ninja/engine/o00ooo0o;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/ninja/engine/gt;->clear()V

    .line 62
    .line 63
    .line 64
    return-object v0
.end method

.method public OooO0oO(Landroid/app/Fragment;)Lcom/ninja/engine/Sl;
    .locals 1
    .param p1    # Landroid/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/TargetApi;
        value = 0x11
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v0, "You cannot start a load on a fragment before it is attached"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/dF;->OooOo0O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p1, Landroid/app/Application;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    instance-of v0, p1, Lcom/ninja/engine/oo0O0000;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcom/ninja/engine/oo0O0000;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooOO0O(Lcom/ninja/engine/oo0O0000;)Lcom/ninja/engine/Sl;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    instance-of v0, p1, Landroid/content/ContextWrapper;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    move-object v0, p1

    .line 29
    check-cast v0, Landroid/content/ContextWrapper;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooOO0o(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    return-object p1

    .line 55
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    const-string v0, "You cannot start a load on a null Context"

    .line 58
    .line 59
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public OooOO0(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/Sl;
    .locals 8
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "You cannot start a load on a fragment before it is attached or after it is destroyed"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/ninja/engine/dF;->OooOo0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooOO0O()Lcom/ninja/engine/oo0O0000;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o:Lcom/ninja/engine/oo0O0oOO;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooOO0O()Lcom/ninja/engine/oo0O0000;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v0, v1}, Lcom/ninja/engine/oo0O0oOO;->OooO00o(Landroid/app/Activity;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooOOo()Landroidx/fragment/app/FragmentManager;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    iget-object v2, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oO:Lcom/bumptech/glide/manager/OooO00o;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o0OO00O()Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    invoke-virtual/range {v2 .. v7}, Lcom/bumptech/glide/manager/OooO00o;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Landroidx/lifecycle/OooO0oo;Landroidx/fragment/app/FragmentManager;Z)Lcom/ninja/engine/Sl;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/oo0O0000;)Lcom/ninja/engine/Sl;
    .locals 7
    .param p1    # Lcom/ninja/engine/oo0O0000;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooOo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooO00o(Landroid/app/Activity;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0o:Lcom/ninja/engine/oo0O0oOO;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0O0oOO;->OooO00o(Landroid/app/Activity;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Lcom/bumptech/glide/manager/OooO0O0;->OooOOO0(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object v1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oO:Lcom/bumptech/glide/manager/OooO00o;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroidx/activity/ComponentActivity;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O0000;->Oooooo()Landroidx/fragment/app/FragmentManager;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    move-object v2, p1

    .line 47
    invoke-virtual/range {v1 .. v6}, Lcom/bumptech/glide/manager/OooO00o;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Landroidx/lifecycle/OooO0oo;Landroidx/fragment/app/FragmentManager;Z)Lcom/ninja/engine/Sl;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public final OooOO0o(Landroid/content/Context;)Lcom/ninja/engine/Sl;
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO:Lcom/ninja/engine/Sl;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO:Lcom/ninja/engine/Sl;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0Oo:Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    .line 19
    .line 20
    new-instance v2, Lcom/ninja/engine/o00oOoo0;

    .line 21
    .line 22
    invoke-direct {v2}, Lcom/ninja/engine/o00oOoo0;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v3, Lcom/ninja/engine/oOOooo0o;

    .line 26
    .line 27
    invoke-direct {v3}, Lcom/ninja/engine/oOOooo0o;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {v1, v0, v2, v3, p1}, Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;->OooO00o(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/O00ooooO;Lcom/ninja/engine/Ul;Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO:Lcom/ninja/engine/Sl;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    monitor-exit p0

    .line 44
    goto :goto_2

    .line 45
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1

    .line 47
    :cond_1
    :goto_2
    iget-object p1, p0, Lcom/bumptech/glide/manager/OooO0O0;->OooO0OO:Lcom/ninja/engine/Sl;

    .line 48
    .line 49
    return-object p1
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 p1, 0x0

    return p1
.end method
