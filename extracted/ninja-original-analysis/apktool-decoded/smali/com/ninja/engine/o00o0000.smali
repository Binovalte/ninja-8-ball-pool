.class public final Lcom/ninja/engine/o00o0000;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0O0:Ljava/lang/String; = "AppCompatDrawableManag"

.field public static final OooO0OO:Z = false

.field public static final OooO0Oo:Landroid/graphics/PorterDuff$Mode;

.field public static OooO0o0:Lcom/ninja/engine/o00o0000;


# instance fields
.field public OooO00o:Lcom/ninja/engine/Hm;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 2
    .line 3
    sput-object v0, Lcom/ninja/engine/o00o0000;->OooO0Oo:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static declared-synchronized OooO()V
    .locals 3

    .line 1
    const-class v0, Lcom/ninja/engine/o00o0000;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o00o0000;->OooO0o0:Lcom/ninja/engine/o00o0000;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/o00o0000;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/ninja/engine/o00o0000;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/ninja/engine/o00o0000;->OooO0o0:Lcom/ninja/engine/o00o0000;

    .line 14
    .line 15
    invoke-static {}, Lcom/ninja/engine/Hm;->OooO0oo()Lcom/ninja/engine/Hm;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iput-object v2, v1, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 20
    .line 21
    sget-object v1, Lcom/ninja/engine/o00o0000;->OooO0o0:Lcom/ninja/engine/o00o0000;

    .line 22
    .line 23
    iget-object v1, v1, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 24
    .line 25
    new-instance v2, Lcom/ninja/engine/o00o0000$OooO00o;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/ninja/engine/o00o0000$OooO00o;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lcom/ninja/engine/Hm;->OooOo0(Lcom/ninja/engine/Hm$OooO0o;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit v0

    .line 39
    throw v1
.end method

.method public static synthetic OooO00o()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o00o0000;->OooO0Oo:Landroid/graphics/PorterDuff$Mode;

    .line 2
    .line 3
    return-object v0
.end method

.method public static declared-synchronized OooO0O0()Lcom/ninja/engine/o00o0000;
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/o00o0000;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o00o0000;->OooO0o0:Lcom/ninja/engine/o00o0000;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/ninja/engine/o00o0000;->OooO()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    sget-object v1, Lcom/ninja/engine/o00o0000;->OooO0o0:Lcom/ninja/engine/o00o0000;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-object v1

    .line 18
    :goto_1
    monitor-exit v0

    .line 19
    throw v1
.end method

.method public static declared-synchronized OooO0o0(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;
    .locals 1

    .line 1
    const-class v0, Lcom/ninja/engine/o00o0000;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0, p1}, Lcom/ninja/engine/Hm;->OooOO0o(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter;

    .line 5
    .line 6
    .line 7
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit v0

    .line 9
    return-object p0

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    monitor-exit v0

    .line 12
    throw p0
.end method

.method public static OooOO0(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;[I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/Hm;->OooOo0o(Landroid/graphics/drawable/Drawable;Lcom/ninja/engine/Qz;[I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public declared-synchronized OooO0OO(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Hm;->OooOO0(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public declared-synchronized OooO0Oo(Landroid/content/Context;IZ)Landroid/graphics/drawable/Drawable;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/Hm;->OooOO0O(Landroid/content/Context;IZ)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public declared-synchronized OooO0o(Landroid/content/Context;I)Landroid/content/res/ColorStateList;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/Hm;->OooOOO0(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public declared-synchronized OooO0oO(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Hm;->OooOOoo(Landroid/content/Context;)V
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
    move-exception p1

    .line 10
    monitor-exit p0

    .line 11
    throw p1
.end method

.method public declared-synchronized OooO0oo(Landroid/content/Context;Lcom/ninja/engine/NF;I)Landroid/graphics/drawable/Drawable;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/NF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 3
    .line 4
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/Hm;->OooOo00(Landroid/content/Context;Lcom/ninja/engine/NF;I)Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public OooOO0O(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;)Z
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0000;->OooO00o:Lcom/ninja/engine/Hm;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/Hm;->OooOo(Landroid/content/Context;ILandroid/graphics/drawable/Drawable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
