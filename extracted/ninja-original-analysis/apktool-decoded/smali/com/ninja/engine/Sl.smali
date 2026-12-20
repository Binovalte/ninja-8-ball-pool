.class public Lcom/ninja/engine/Sl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks2;
.implements Lcom/ninja/engine/o0o00000;
.implements Lcom/ninja/engine/K6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Sl$OooO0OO;,
        Lcom/ninja/engine/Sl$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/content/ComponentCallbacks2;",
        "Lcom/ninja/engine/o0o00000;",
        "Lcom/ninja/engine/K6<",
        "Lcom/ninja/engine/Ml<",
        "Landroid/graphics/drawable/Drawable;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final OooOooo:Lcom/ninja/engine/Vl;

.field public static final Oooo000:Lcom/ninja/engine/Vl;

.field public static final Oooo00O:Lcom/ninja/engine/Vl;


# instance fields
.field public final OooOOoo:Lcom/bumptech/glide/OooO00o;

.field public final OooOo:Lcom/ninja/engine/Px;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field

.field public final OooOo0:Lcom/ninja/engine/O00ooooO;

.field public final OooOo00:Landroid/content/Context;

.field public final OooOo0O:Lcom/ninja/engine/Wl;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field

.field public final OooOo0o:Lcom/ninja/engine/Ul;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field

.field public final OooOoO:Lcom/ninja/engine/oO00o0oO;

.field public final OooOoO0:Ljava/lang/Runnable;

.field public final OooOoOO:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public OooOoo:Z

.field public OooOoo0:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field

.field public OooOooO:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Vl;->o0000o0o(Ljava/lang/Class;)Lcom/ninja/engine/Vl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->o00oO0O()Lcom/ninja/engine/o0OOooO0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/Sl;->OooOooo:Lcom/ninja/engine/Vl;

    .line 14
    .line 15
    const-class v0, Lcom/ninja/engine/oo0o00O0;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/ninja/engine/Vl;->o0000o0o(Ljava/lang/Class;)Lcom/ninja/engine/Vl;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->o00oO0O()Lcom/ninja/engine/o0OOooO0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 26
    .line 27
    sput-object v0, Lcom/ninja/engine/Sl;->Oooo000:Lcom/ninja/engine/Vl;

    .line 28
    .line 29
    sget-object v0, Lcom/ninja/engine/oOO0oo0o;->OooO0OO:Lcom/ninja/engine/oOO0oo0o;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/ninja/engine/Vl;->o0000o(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/Vl;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Lcom/ninja/engine/Gh;->OooOo0O:Lcom/ninja/engine/Gh;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->o00000O0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/o0OOooO0;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 49
    .line 50
    sput-object v0, Lcom/ninja/engine/Sl;->Oooo00O:Lcom/ninja/engine/Vl;

    .line 51
    .line 52
    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/O00ooooO;Lcom/ninja/engine/Ul;Landroid/content/Context;)V
    .locals 7
    .param p1    # Lcom/bumptech/glide/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/O00ooooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Ul;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v4, Lcom/ninja/engine/Wl;

    invoke-direct {v4}, Lcom/ninja/engine/Wl;-><init>()V

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooO()Lcom/ninja/engine/oO0OOO0O;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v6, p4

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/Sl;-><init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/O00ooooO;Lcom/ninja/engine/Ul;Lcom/ninja/engine/Wl;Lcom/ninja/engine/oO0OOO0O;Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/O00ooooO;Lcom/ninja/engine/Ul;Lcom/ninja/engine/Wl;Lcom/ninja/engine/oO0OOO0O;Landroid/content/Context;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/Px;

    invoke-direct {v0}, Lcom/ninja/engine/Px;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    new-instance v0, Lcom/ninja/engine/Sl$OooO00o;

    invoke-direct {v0, p0}, Lcom/ninja/engine/Sl$OooO00o;-><init>(Lcom/ninja/engine/Sl;)V

    iput-object v0, p0, Lcom/ninja/engine/Sl;->OooOoO0:Ljava/lang/Runnable;

    iput-object p1, p0, Lcom/ninja/engine/Sl;->OooOOoo:Lcom/bumptech/glide/OooO00o;

    iput-object p2, p0, Lcom/ninja/engine/Sl;->OooOo0:Lcom/ninja/engine/O00ooooO;

    iput-object p3, p0, Lcom/ninja/engine/Sl;->OooOo0o:Lcom/ninja/engine/Ul;

    iput-object p4, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    iput-object p6, p0, Lcom/ninja/engine/Sl;->OooOo00:Landroid/content/Context;

    invoke-virtual {p6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    new-instance p6, Lcom/ninja/engine/Sl$OooO0OO;

    invoke-direct {p6, p0, p4}, Lcom/ninja/engine/Sl$OooO0OO;-><init>(Lcom/ninja/engine/Sl;Lcom/ninja/engine/Wl;)V

    invoke-interface {p5, p3, p6}, Lcom/ninja/engine/oO0OOO0O;->OooO00o(Landroid/content/Context;Lcom/ninja/engine/oO00o0oO$OooO00o;)Lcom/ninja/engine/oO00o0oO;

    move-result-object p3

    iput-object p3, p0, Lcom/ninja/engine/Sl;->OooOoO:Lcom/ninja/engine/oO00o0oO;

    invoke-virtual {p1, p0}, Lcom/bumptech/glide/OooO00o;->OooOo0o(Lcom/ninja/engine/Sl;)V

    invoke-static {}, Lcom/ninja/engine/dF;->OooOo0()Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-static {v0}, Lcom/ninja/engine/dF;->OooOoO0(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    invoke-interface {p2, p0}, Lcom/ninja/engine/O00ooooO;->OooO0o0(Lcom/ninja/engine/o0o00000;)V

    :goto_0
    invoke-interface {p2, p3}, Lcom/ninja/engine/O00ooooO;->OooO0o0(Lcom/ninja/engine/o0o00000;)V

    new-instance p2, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooOO0O()Lcom/bumptech/glide/OooO0OO;

    move-result-object p3

    invoke-virtual {p3}, Lcom/bumptech/glide/OooO0OO;->OooO0OO()Ljava/util/List;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    iput-object p2, p0, Lcom/ninja/engine/Sl;->OooOoOO:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooOO0O()Lcom/bumptech/glide/OooO0OO;

    move-result-object p1

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO0OO;->OooO0Oo()Lcom/ninja/engine/Vl;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Ooooo0o(Lcom/ninja/engine/Vl;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Landroid/graphics/Bitmap;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Oooo0o0(Landroid/graphics/Bitmap;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO00o(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/Sl;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Rl<",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/Sl;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOoOO:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public declared-synchronized OooO0O0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OoooOo0()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/Px;->OooO0O0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    monitor-exit p0

    .line 14
    throw v0
.end method

.method public bridge synthetic OooO0OO(Ljava/net/URL;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/net/URL;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->OoooO0O(Ljava/net/URL;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0Oo(Landroid/net/Uri;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Oooo0oO(Landroid/net/Uri;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o(Ljava/io/File;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Oooo0oo(Ljava/io/File;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o0([B)Ljava/lang/Object;
    .locals 0
    .param p1    # [B
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->OoooO([B)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0oO(Landroid/graphics/drawable/Drawable;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Oooo0o(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public declared-synchronized OooOO0()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Px;->OooOO0()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOooo()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/Wl;->OooO0OO()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0:Lcom/ninja/engine/O00ooooO;

    .line 16
    .line 17
    invoke-interface {v0, p0}, Lcom/ninja/engine/O00ooooO;->OooO0o(Lcom/ninja/engine/o0o00000;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0:Lcom/ninja/engine/O00ooooO;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/Sl;->OooOoO:Lcom/ninja/engine/oO00o0oO;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lcom/ninja/engine/O00ooooO;->OooO0o(Lcom/ninja/engine/o0o00000;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOoO0:Ljava/lang/Runnable;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/ninja/engine/dF;->OooOoO(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOOoo:Lcom/bumptech/glide/OooO00o;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/OooO00o;->OooOoo(Lcom/ninja/engine/Sl;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    monitor-exit p0

    .line 41
    throw v0
.end method

.method public bridge synthetic OooOOO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->OoooO00(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public declared-synchronized OooOOO0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Px;->OooOOO0()V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/ninja/engine/Sl;->OooOooO:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOooo()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OoooOOO()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :goto_0
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit p0

    .line 23
    throw v0
.end method

.method public bridge synthetic OooOOOo(Ljava/lang/Integer;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation

        .annotation build Lcom/ninja/engine/Ka;
        .end annotation

        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Oooo(Ljava/lang/Integer;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo()Lcom/ninja/engine/Ml;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Sl;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/Ml;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/Sl;->OooOooo:Lcom/ninja/engine/Vl;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic OooOo0(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->OoooO0(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public declared-synchronized OooOo0O(Lcom/ninja/engine/Vl;)Lcom/ninja/engine/Sl;
    .locals 0
    .param p1    # Lcom/ninja/engine/Vl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Oooooo0(Lcom/ninja/engine/Vl;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-object p0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    monitor-exit p0

    .line 9
    throw p1
.end method

.method public OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/Ml;
    .locals 3
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ResourceType:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TResourceType;>;)",
            "Lcom/ninja/engine/Ml<",
            "TResourceType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Sl;->OooOOoo:Lcom/bumptech/glide/OooO00o;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/Sl;->OooOo00:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1, v2}, Lcom/ninja/engine/Ml;-><init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/Sl;Ljava/lang/Class;Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public OooOoO()Lcom/ninja/engine/Ml;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Ml<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Sl;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/Ml;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {v1}, Lcom/ninja/engine/Vl;->o000O0o0(Z)Lcom/ninja/engine/Vl;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public OooOoO0()Lcom/ninja/engine/Ml;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Sl;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/Ml;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOoOO()Lcom/ninja/engine/Ml;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Ml<",
            "Lcom/ninja/engine/oo0o00O0;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/ninja/engine/oo0o00O0;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Sl;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/Ml;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/Sl;->Oooo000:Lcom/ninja/engine/Vl;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public OooOoo(Lcom/ninja/engine/Nx;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Nx;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Nx<",
            "*>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->OooooOo(Lcom/ninja/engine/Nx;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooOoo0(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/Sl$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/Sl$OooO0O0;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public declared-synchronized OooOooO()Lcom/ninja/engine/Sl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/ninja/engine/Sl;->OooOooO:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-object p0

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0

    .line 9
    throw v0
.end method

.method public final declared-synchronized OooOooo()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Px;->OooO0OO()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Lcom/ninja/engine/Nx;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/ninja/engine/Px;->OooO00o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit p0

    .line 38
    throw v0
.end method

.method public Oooo(Ljava/lang/Integer;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation

        .annotation build Lcom/ninja/engine/Ka;
        .end annotation

        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000OO00(Ljava/lang/Integer;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public declared-synchronized Oooo0()Lcom/ninja/engine/Vl;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOoo0:Lcom/ninja/engine/Vl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public Oooo000(Ljava/lang/Object;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->Oooo00O()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o0OoO0o(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Oooo00O()Lcom/ninja/engine/Ml;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Ml<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/ninja/engine/Sl;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/Ml;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/ninja/engine/Sl;->Oooo00O:Lcom/ninja/engine/Vl;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public Oooo00o()Ljava/util/List;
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
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOoOO:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public Oooo0O0(Ljava/lang/Class;)Lcom/ninja/engine/sB;
    .locals 1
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
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOOoo:Lcom/bumptech/glide/OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/OooO00o;->OooOO0O()Lcom/bumptech/glide/OooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/OooO0OO;->OooO0o0(Ljava/lang/Class;)Lcom/ninja/engine/sB;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public declared-synchronized Oooo0OO()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Wl;->OooO0Oo()Z

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public Oooo0o(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000O0oO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Oooo0o0(Landroid/graphics/Bitmap;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000O0o0(Landroid/graphics/Bitmap;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Oooo0oO(Landroid/net/Uri;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000O0oo(Landroid/net/Uri;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Oooo0oo(Ljava/io/File;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000O(Ljava/io/File;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OoooO([B)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # [B
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000OOo0([B)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OoooO0(Ljava/lang/String;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000OO0o(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OoooO00(Ljava/lang/Object;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o0OoO0o(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OoooO0O(Ljava/net/URL;)Lcom/ninja/engine/Ml;
    .locals 1
    .param p1    # Ljava/net/URL;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            ")",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOoO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o000OOO(Ljava/net/URL;)Lcom/ninja/engine/Ml;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public declared-synchronized OoooOO0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Wl;->OooO0o0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized OoooOOO()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Wl;->OooO0o()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized OoooOOo()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OoooOOO()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0o:Lcom/ninja/engine/Ul;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/ninja/engine/Ul;->OooO00o()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/ninja/engine/Sl;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/ninja/engine/Sl;->OoooOOO()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit p0

    .line 36
    throw v0
.end method

.method public declared-synchronized OoooOo0()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/ninja/engine/Wl;->OooO0oo()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized OoooOoO()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OoooOo0()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0o:Lcom/ninja/engine/Ul;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/ninja/engine/Ul;->OooO00o()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/ninja/engine/Sl;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/ninja/engine/Sl;->OoooOo0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit p0

    .line 39
    throw v0
.end method

.method public declared-synchronized OoooOoo(Lcom/ninja/engine/Vl;)Lcom/ninja/engine/Sl;
    .locals 0
    .param p1    # Lcom/ninja/engine/Vl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->Ooooo0o(Lcom/ninja/engine/Vl;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-object p0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    monitor-exit p0

    .line 9
    throw p1
.end method

.method public Ooooo00(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/Sl;->OooOoo:Z

    .line 2
    .line 3
    return-void
.end method

.method public declared-synchronized Ooooo0o(Lcom/ninja/engine/Vl;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Vl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lcom/ninja/engine/o0OOooO0;->OooOo0O()Lcom/ninja/engine/o0OOooO0;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    check-cast p1, Lcom/ninja/engine/Vl;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/ninja/engine/Vl;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/Sl;->OooOoo0:Lcom/ninja/engine/Vl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    monitor-exit p0

    .line 20
    throw p1
.end method

.method public declared-synchronized OooooO0(Lcom/ninja/engine/Nx;Lcom/ninja/engine/Ll;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Nx;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Ll;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Nx<",
            "*>;",
            "Lcom/ninja/engine/Ll;",
            ")V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Px;->OooO0Oo(Lcom/ninja/engine/Nx;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Wl;->OooO(Lcom/ninja/engine/Ll;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public declared-synchronized OooooOO(Lcom/ninja/engine/Nx;)Z
    .locals 3
    .param p1    # Lcom/ninja/engine/Nx;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Nx<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-interface {p1}, Lcom/ninja/engine/Nx;->OooOOoo()Lcom/ninja/engine/Ll;

    .line 3
    .line 4
    .line 5
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :cond_0
    :try_start_1
    iget-object v2, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 12
    .line 13
    invoke-virtual {v2, v0}, Lcom/ninja/engine/Wl;->OooO0O0(Lcom/ninja/engine/Ll;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo:Lcom/ninja/engine/Px;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Px;->OooO0o0(Lcom/ninja/engine/Nx;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-interface {p1, v0}, Lcom/ninja/engine/Nx;->OooOOOO(Lcom/ninja/engine/Ll;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return v1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    monitor-exit p0

    .line 33
    const/4 p1, 0x0

    .line 34
    return p1

    .line 35
    :goto_0
    monitor-exit p0

    .line 36
    throw p1
.end method

.method public final OooooOo(Lcom/ninja/engine/Nx;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Nx;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Nx<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Sl;->OooooOO(Lcom/ninja/engine/Nx;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p1}, Lcom/ninja/engine/Nx;->OooOOoo()Lcom/ninja/engine/Ll;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOOoo:Lcom/bumptech/glide/OooO00o;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/bumptech/glide/OooO00o;->OooOo(Lcom/ninja/engine/Nx;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p1, v0}, Lcom/ninja/engine/Nx;->OooOOOO(Lcom/ninja/engine/Ll;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1}, Lcom/ninja/engine/Ll;->clear()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final declared-synchronized Oooooo0(Lcom/ninja/engine/Vl;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Vl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOoo0:Lcom/ninja/engine/Vl;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOO0(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/o0OOooO0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/ninja/engine/Vl;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/Sl;->OooOoo0:Lcom/ninja/engine/Vl;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public declared-synchronized o000oOoO()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OoooOO0()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Sl;->OooOo0o:Lcom/ninja/engine/Ul;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/ninja/engine/Ul;->OooO00o()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/ninja/engine/Sl;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/ninja/engine/Sl;->OoooOO0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit p0

    .line 36
    throw v0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onLowMemory()V
    .locals 0

    .line 1
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 1

    .line 1
    const/16 v0, 0x3c

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/ninja/engine/Sl;->OooOoo:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->o000oOoO()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public declared-synchronized toString()Ljava/lang/String;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, "{tracker="

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/Sl;->OooOo0O:Lcom/ninja/engine/Wl;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, ", treeNode="

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/Sl;->OooOo0o:Lcom/ninja/engine/Ul;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, "}"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    monitor-exit p0

    .line 44
    return-object v0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    monitor-exit p0

    .line 47
    throw v0
.end method
