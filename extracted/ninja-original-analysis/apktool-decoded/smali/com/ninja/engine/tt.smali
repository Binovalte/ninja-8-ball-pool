.class public final Lcom/ninja/engine/tt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Ll;
.implements Lcom/ninja/engine/Dt;
.implements Lcom/ninja/engine/zm;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/tt$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Ll;",
        "Lcom/ninja/engine/Dt;",
        "Lcom/ninja/engine/zm;"
    }
.end annotation


# static fields
.field public static final OooOooo:Ljava/lang/String; = "GlideRequest"

.field public static final Oooo000:Ljava/lang/String; = "Glide"

.field public static final Oooo00O:Z


# instance fields
.field public final OooO:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO00o:I

.field public final OooO0O0:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/lv;

.field public final OooO0Oo:Ljava/lang/Object;

.field public final OooO0o:Lcom/ninja/engine/Ol;

.field public final OooO0o0:Lcom/ninja/engine/Rl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Rl<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final OooO0oO:Landroid/content/Context;

.field public final OooO0oo:Lcom/bumptech/glide/OooO0OO;

.field public final OooOO0:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final OooOO0O:Lcom/ninja/engine/o0OOooO0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0OOooO0<",
            "*>;"
        }
    .end annotation
.end field

.field public final OooOO0o:I

.field public final OooOOO:Lcom/ninja/engine/Gh;

.field public final OooOOO0:I

.field public final OooOOOO:Lcom/ninja/engine/Nx;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Nx<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final OooOOOo:Ljava/util/List;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "TR;>;>;"
        }
    .end annotation
.end field

.field public final OooOOo:Ljava/util/concurrent/Executor;

.field public final OooOOo0:Lcom/ninja/engine/lB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/lB<",
            "-TR;>;"
        }
    .end annotation
.end field

.field public OooOOoo:Lcom/ninja/engine/vm;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/vm<",
            "TR;>;"
        }
    .end annotation
.end field

.field public OooOo:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOo0:J
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public volatile OooOo0O:Lcom/ninja/engine/oOo00OO;

.field public OooOo0o:Lcom/ninja/engine/tt$OooO00o;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOoO:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOoO0:Landroid/graphics/drawable/Drawable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOoOO:I
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOoo:Z
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOoo0:I
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation
.end field

.field public OooOooO:Ljava/lang/RuntimeException;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "GlideRequest"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lcom/ninja/engine/tt;->Oooo00O:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lcom/ninja/engine/o0OOooO0;IILcom/ninja/engine/Gh;Lcom/ninja/engine/Nx;Lcom/ninja/engine/Rl;Ljava/util/List;Lcom/ninja/engine/Ol;Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/lB;Ljava/util/concurrent/Executor;)V
    .locals 3
    .param p3    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p11    # Lcom/ninja/engine/Rl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p12    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/bumptech/glide/OooO0OO;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/ninja/engine/o0OOooO0<",
            "*>;II",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/Nx<",
            "TR;>;",
            "Lcom/ninja/engine/Rl<",
            "TR;>;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "TR;>;>;",
            "Lcom/ninja/engine/Ol;",
            "Lcom/ninja/engine/oOo00OO;",
            "Lcom/ninja/engine/lB<",
            "-TR;>;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    move-object v0, p0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v1, Lcom/ninja/engine/tt;->Oooo00O:Z

    if-eqz v1, :cond_0

    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-object v1, v0, Lcom/ninja/engine/tt;->OooO0O0:Ljava/lang/String;

    invoke-static {}, Lcom/ninja/engine/lv;->OooO00o()Lcom/ninja/engine/lv;

    move-result-object v1

    iput-object v1, v0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    move-object v1, p3

    iput-object v1, v0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    move-object v1, p1

    iput-object v1, v0, Lcom/ninja/engine/tt;->OooO0oO:Landroid/content/Context;

    move-object v1, p2

    iput-object v1, v0, Lcom/ninja/engine/tt;->OooO0oo:Lcom/bumptech/glide/OooO0OO;

    move-object v2, p4

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    move-object v2, p5

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    move-object v2, p6

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    move v2, p7

    iput v2, v0, Lcom/ninja/engine/tt;->OooOO0o:I

    move v2, p8

    iput v2, v0, Lcom/ninja/engine/tt;->OooOOO0:I

    move-object v2, p9

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOOO:Lcom/ninja/engine/Gh;

    move-object v2, p10

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    move-object v2, p11

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooO0o0:Lcom/ninja/engine/Rl;

    move-object v2, p12

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOOOo:Ljava/util/List;

    move-object/from16 v2, p13

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    move-object/from16 v2, p14

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOo0O:Lcom/ninja/engine/oOo00OO;

    move-object/from16 v2, p15

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOOo0:Lcom/ninja/engine/lB;

    move-object/from16 v2, p16

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOOo:Ljava/util/concurrent/Executor;

    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOOoo:Lcom/ninja/engine/tt$OooO00o;

    iput-object v2, v0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    iget-object v2, v0, Lcom/ninja/engine/tt;->OooOooO:Ljava/lang/RuntimeException;

    if-nez v2, :cond_1

    invoke-virtual {p2}, Lcom/bumptech/glide/OooO0OO;->OooO0oO()Lcom/bumptech/glide/OooO0Oo;

    move-result-object v1

    const-class v2, Lcom/bumptech/glide/OooO0O0$OooO0Oo;

    invoke-virtual {v1, v2}, Lcom/bumptech/glide/OooO0Oo;->OooO0O0(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Glide request origin trace"

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Lcom/ninja/engine/tt;->OooOooO:Ljava/lang/RuntimeException;

    :cond_1
    return-void
.end method

.method public static OooOo0o(IF)I
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    int-to-float p0, p0

    .line 7
    mul-float p1, p1, p0

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    :goto_0
    return p0
.end method

.method public static OooOoO(Landroid/content/Context;Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lcom/ninja/engine/o0OOooO0;IILcom/ninja/engine/Gh;Lcom/ninja/engine/Nx;Lcom/ninja/engine/Rl;Ljava/util/List;Lcom/ninja/engine/Ol;Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/lB;Ljava/util/concurrent/Executor;)Lcom/ninja/engine/tt;
    .locals 18
    .param p11    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/content/Context;",
            "Lcom/bumptech/glide/OooO0OO;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lcom/ninja/engine/o0OOooO0<",
            "*>;II",
            "Lcom/ninja/engine/Gh;",
            "Lcom/ninja/engine/Nx<",
            "TR;>;",
            "Lcom/ninja/engine/Rl<",
            "TR;>;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Rl<",
            "TR;>;>;",
            "Lcom/ninja/engine/Ol;",
            "Lcom/ninja/engine/oOo00OO;",
            "Lcom/ninja/engine/lB<",
            "-TR;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lcom/ninja/engine/tt<",
            "TR;>;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move-object/from16 v16, p15

    .line 1
    new-instance v17, Lcom/ninja/engine/tt;

    move-object/from16 v0, v17

    invoke-direct/range {v0 .. v16}, Lcom/ninja/engine/tt;-><init>(Landroid/content/Context;Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lcom/ninja/engine/o0OOooO0;IILcom/ninja/engine/Gh;Lcom/ninja/engine/Nx;Lcom/ninja/engine/Rl;Ljava/util/List;Lcom/ninja/engine/Ol;Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/lB;Ljava/util/concurrent/Executor;)V

    return-object v17
.end method


# virtual methods
.method public final OooO()Z
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/Ol;->OooO0oo(Lcom/ninja/engine/Ll;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public OooO00o()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 5
    .line 6
    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo0O:Lcom/ninja/engine/tt$OooO00o;

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public OooO0O0(Lcom/ninja/engine/vm;Lcom/ninja/engine/oO0oOo;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "*>;",
            "Lcom/ninja/engine/oO0oOo;",
            "Z)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/lv;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 10
    :try_start_1
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance p1, Lcom/ninja/engine/oo0o0OO0;

    .line 15
    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p3, "Expected to receive a Resource<R> with an object of "

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object p3, p0, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p3, " inside, but instead got null."

    .line 32
    .line 33
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Lcom/ninja/engine/oo0o0OO0;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/ninja/engine/tt;->OooO0OO(Lcom/ninja/engine/oo0o0OO0;)V

    .line 44
    .line 45
    .line 46
    monitor-exit v1

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_0
    invoke-interface {p1}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget-object v3, p0, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOO()Z

    .line 71
    .line 72
    .line 73
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    if-nez v3, :cond_2

    .line 75
    .line 76
    :try_start_2
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOOoo:Lcom/ninja/engine/vm;

    .line 77
    .line 78
    sget-object p2, Lcom/ninja/engine/tt$OooO00o;->OooOo0O:Lcom/ninja/engine/tt$OooO00o;

    .line 79
    .line 80
    iput-object p2, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 81
    .line 82
    const-string p2, "GlideRequest"

    .line 83
    .line 84
    iget p3, p0, Lcom/ninja/engine/tt;->OooO00o:I

    .line 85
    .line 86
    invoke-static {p2, p3}, Lcom/ninja/engine/oo0o0oOO;->OooO0oO(Ljava/lang/String;I)V

    .line 87
    .line 88
    .line 89
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 90
    iget-object p2, p0, Lcom/ninja/engine/tt;->OooOo0O:Lcom/ninja/engine/oOo00OO;

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOo00OO;->OooOO0o(Lcom/ninja/engine/vm;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :catchall_1
    move-exception p2

    .line 97
    move-object v0, p1

    .line 98
    move-object p1, p2

    .line 99
    goto :goto_3

    .line 100
    :cond_2
    :try_start_3
    invoke-virtual {p0, p1, v2, p2, p3}, Lcom/ninja/engine/tt;->OooOoo0(Lcom/ninja/engine/vm;Ljava/lang/Object;Lcom/ninja/engine/oO0oOo;Z)V

    .line 101
    .line 102
    .line 103
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 104
    return-void

    .line 105
    :cond_3
    :goto_0
    :try_start_4
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOOoo:Lcom/ninja/engine/vm;

    .line 106
    .line 107
    new-instance p2, Lcom/ninja/engine/oo0o0OO0;

    .line 108
    .line 109
    new-instance p3, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    const-string v0, "Expected to receive an object of "

    .line 115
    .line 116
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    .line 120
    .line 121
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v0, " but instead got "

    .line 125
    .line 126
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    if-eqz v2, :cond_4

    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    goto :goto_1

    .line 136
    :cond_4
    const-string v0, ""

    .line 137
    .line 138
    :goto_1
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v0, "{"

    .line 142
    .line 143
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v0, "} inside Resource{"

    .line 150
    .line 151
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v0, "}."

    .line 158
    .line 159
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    if-eqz v2, :cond_5

    .line 163
    .line 164
    const-string v0, ""

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_5
    const-string v0, " To indicate failure return a null Resource object, rather than a Resource object containing null data."

    .line 168
    .line 169
    :goto_2
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    invoke-direct {p2, p3}, Lcom/ninja/engine/oo0o0OO0;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, p2}, Lcom/ninja/engine/tt;->OooO0OO(Lcom/ninja/engine/oo0o0OO0;)V

    .line 180
    .line 181
    .line 182
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 183
    iget-object p2, p0, Lcom/ninja/engine/tt;->OooOo0O:Lcom/ninja/engine/oOo00OO;

    .line 184
    .line 185
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOo00OO;->OooOO0o(Lcom/ninja/engine/vm;)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :goto_3
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 190
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 191
    :catchall_2
    move-exception p1

    .line 192
    if-eqz v0, :cond_6

    .line 193
    .line 194
    iget-object p2, p0, Lcom/ninja/engine/tt;->OooOo0O:Lcom/ninja/engine/oOo00OO;

    .line 195
    .line 196
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oOo00OO;->OooOO0o(Lcom/ninja/engine/vm;)V

    .line 197
    .line 198
    .line 199
    :cond_6
    throw p1
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0o0OO0;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/tt;->OooOoOO(Lcom/ninja/engine/oo0o0OO0;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/Ll;)Z
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    instance-of v2, v0, Lcom/ninja/engine/tt;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    return v3

    .line 11
    :cond_0
    iget-object v2, v1, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v2

    .line 14
    :try_start_0
    iget v4, v1, Lcom/ninja/engine/tt;->OooOO0o:I

    .line 15
    .line 16
    iget v5, v1, Lcom/ninja/engine/tt;->OooOOO0:I

    .line 17
    .line 18
    iget-object v6, v1, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v7, v1, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    .line 21
    .line 22
    iget-object v8, v1, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 23
    .line 24
    iget-object v9, v1, Lcom/ninja/engine/tt;->OooOOO:Lcom/ninja/engine/Gh;

    .line 25
    .line 26
    iget-object v10, v1, Lcom/ninja/engine/tt;->OooOOOo:Ljava/util/List;

    .line 27
    .line 28
    if-eqz v10, :cond_1

    .line 29
    .line 30
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v10

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_4

    .line 37
    :cond_1
    const/4 v10, 0x0

    .line 38
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    check-cast v0, Lcom/ninja/engine/tt;

    .line 40
    .line 41
    iget-object v11, v0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 42
    .line 43
    monitor-enter v11

    .line 44
    :try_start_1
    iget v2, v0, Lcom/ninja/engine/tt;->OooOO0o:I

    .line 45
    .line 46
    iget v12, v0, Lcom/ninja/engine/tt;->OooOOO0:I

    .line 47
    .line 48
    iget-object v13, v0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v14, v0, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    .line 51
    .line 52
    iget-object v15, v0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 53
    .line 54
    iget-object v3, v0, Lcom/ninja/engine/tt;->OooOOO:Lcom/ninja/engine/Gh;

    .line 55
    .line 56
    iget-object v0, v0, Lcom/ninja/engine/tt;->OooOOOo:Ljava/util/List;

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    goto :goto_1

    .line 65
    :catchall_1
    move-exception v0

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    const/4 v0, 0x0

    .line 68
    :goto_1
    monitor-exit v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    if-ne v4, v2, :cond_3

    .line 70
    .line 71
    if-ne v5, v12, :cond_3

    .line 72
    .line 73
    invoke-static {v6, v13}, Lcom/ninja/engine/dF;->OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    invoke-virtual {v7, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-static {v8, v15}, Lcom/ninja/engine/dF;->OooO0OO(Lcom/ninja/engine/o0OOooO0;Lcom/ninja/engine/o0OOooO0;)Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_3

    .line 90
    .line 91
    if-ne v9, v3, :cond_3

    .line 92
    .line 93
    if-ne v10, v0, :cond_3

    .line 94
    .line 95
    const/4 v3, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    const/4 v3, 0x0

    .line 98
    :goto_2
    return v3

    .line 99
    :goto_3
    :try_start_2
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 100
    throw v0

    .line 101
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 102
    throw v0
.end method

.method public OooO0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->isRunning()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->clear()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
.end method

.method public OooO0o0(II)V
    .locals 24

    move-object/from16 v15, p0

    .line 1
    iget-object v0, v15, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    invoke-virtual {v0}, Lcom/ninja/engine/lv;->OooO0OO()V

    iget-object v14, v15, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    monitor-enter v14

    :try_start_0
    sget-boolean v0, Lcom/ninja/engine/tt;->Oooo00O:Z

    if-eqz v0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Got onSizeReady in "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v15, Lcom/ninja/engine/tt;->OooOo0:J

    invoke-static {v2, v3}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v15, v1}, Lcom/ninja/engine/tt;->OooOo0O(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object/from16 v23, v14

    move-object v1, v15

    goto/16 :goto_2

    :cond_0
    :goto_0
    iget-object v1, v15, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo0:Lcom/ninja/engine/tt$OooO00o;

    if-eq v1, v2, :cond_1

    monitor-exit v14

    return-void

    :cond_1
    sget-object v13, Lcom/ninja/engine/tt$OooO00o;->OooOo00:Lcom/ninja/engine/tt$OooO00o;

    iput-object v13, v15, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    iget-object v1, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v1}, Lcom/ninja/engine/o0OOooO0;->OoooOoo()F

    move-result v1

    move/from16 v2, p1

    invoke-static {v2, v1}, Lcom/ninja/engine/tt;->OooOo0o(IF)I

    move-result v2

    iput v2, v15, Lcom/ninja/engine/tt;->OooOoOO:I

    move/from16 v2, p2

    invoke-static {v2, v1}, Lcom/ninja/engine/tt;->OooOo0o(IF)I

    move-result v1

    iput v1, v15, Lcom/ninja/engine/tt;->OooOoo0:I

    if-eqz v0, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "finished setup for calling load in "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v15, Lcom/ninja/engine/tt;->OooOo0:J

    invoke-static {v2, v3}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v15, v1}, Lcom/ninja/engine/tt;->OooOo0O(Ljava/lang/String;)V

    :cond_2
    iget-object v1, v15, Lcom/ninja/engine/tt;->OooOo0O:Lcom/ninja/engine/oOo00OO;

    iget-object v2, v15, Lcom/ninja/engine/tt;->OooO0oo:Lcom/bumptech/glide/OooO0OO;

    iget-object v3, v15, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    iget-object v4, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v4}, Lcom/ninja/engine/o0OOooO0;->OoooOoO()Lcom/ninja/engine/ooooOoO;

    move-result-object v4

    iget v5, v15, Lcom/ninja/engine/tt;->OooOoOO:I

    iget v6, v15, Lcom/ninja/engine/tt;->OooOoo0:I

    iget-object v7, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v7}, Lcom/ninja/engine/o0OOooO0;->OoooOo0()Ljava/lang/Class;

    move-result-object v7

    iget-object v8, v15, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    iget-object v9, v15, Lcom/ninja/engine/tt;->OooOOO:Lcom/ninja/engine/Gh;

    iget-object v10, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v10}, Lcom/ninja/engine/o0OOooO0;->Oooo0o()Lcom/ninja/engine/oOO0oo0o;

    move-result-object v10

    iget-object v11, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v11}, Lcom/ninja/engine/o0OOooO0;->Ooooo0o()Ljava/util/Map;

    move-result-object v11

    iget-object v12, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v12}, Lcom/ninja/engine/o0OOooO0;->o00ooo()Z

    move-result v12

    move-object/from16 v16, v13

    iget-object v13, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v13}, Lcom/ninja/engine/o0OOooO0;->ooOO()Z

    move-result v13

    move/from16 v21, v0

    iget-object v0, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooO0O()Lcom/ninja/engine/Bc;

    move-result-object v0

    move-object/from16 p1, v0

    iget-object v0, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Ooooooo()Z

    move-result v0

    move/from16 p2, v0

    iget-object v0, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooooOO()Z

    move-result v0

    move/from16 v17, v0

    iget-object v0, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooooO0()Z

    move-result v0

    move/from16 v18, v0

    iget-object v0, v15, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooO0()Z

    move-result v0

    move/from16 v19, v0

    iget-object v0, v15, Lcom/ninja/engine/tt;->OooOOo:Ljava/util/concurrent/Executor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v22, v16

    move-object/from16 v23, v14

    move-object/from16 v14, p1

    move/from16 v15, p2

    move/from16 v16, v17

    move/from16 v17, v18

    move/from16 v18, v19

    move-object/from16 v19, p0

    move-object/from16 v20, v0

    :try_start_1
    invoke-virtual/range {v1 .. v20}, Lcom/ninja/engine/oOo00OO;->OooO0oO(Lcom/bumptech/glide/OooO0OO;Ljava/lang/Object;Lcom/ninja/engine/ooooOoO;IILjava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Gh;Lcom/ninja/engine/oOO0oo0o;Ljava/util/Map;ZZLcom/ninja/engine/Bc;ZZZZLcom/ninja/engine/zm;Ljava/util/concurrent/Executor;)Lcom/ninja/engine/oOo00OO$OooO0Oo;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object/from16 v1, p0

    :try_start_2
    iput-object v0, v1, Lcom/ninja/engine/tt;->OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;

    iget-object v0, v1, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    move-object/from16 v2, v22

    if-eq v0, v2, :cond_3

    const/4 v0, 0x0

    iput-object v0, v1, Lcom/ninja/engine/tt;->OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_3
    :goto_1
    if-eqz v21, :cond_4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "finished onSizeReady in "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, Lcom/ninja/engine/tt;->OooOo0:J

    invoke-static {v2, v3}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ninja/engine/tt;->OooOo0O(Ljava/lang/String;)V

    :cond_4
    monitor-exit v23

    return-void

    :catchall_2
    move-exception v0

    move-object/from16 v1, p0

    :goto_2
    monitor-exit v23
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0
.end method

.method public OooO0oO()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/lv;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 7
    .line 8
    return-object v0
.end method

.method public final OooO0oo()V
    .locals 2
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/tt;->OooOoo:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "You can\'t start or clear loads in RequestListener or Target callbacks. If you\'re trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public OooOO0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 5
    .line 6
    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo:Lcom/ninja/engine/tt$OooO00o;

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public OooOO0O()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooO0oo()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/lv;->OooO0OO()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/ninja/engine/ooo00O0;->OooO0O0()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iput-wide v1, p0, Lcom/ninja/engine/tt;->OooOo0:J

    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 19
    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget v1, p0, Lcom/ninja/engine/tt;->OooOO0o:I

    .line 23
    .line 24
    iget v2, p0, Lcom/ninja/engine/tt;->OooOOO0:I

    .line 25
    .line 26
    invoke-static {v1, v2}, Lcom/ninja/engine/dF;->OooOo(II)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    iget v1, p0, Lcom/ninja/engine/tt;->OooOO0o:I

    .line 33
    .line 34
    iput v1, p0, Lcom/ninja/engine/tt;->OooOoOO:I

    .line 35
    .line 36
    iget v1, p0, Lcom/ninja/engine/tt;->OooOOO0:I

    .line 37
    .line 38
    iput v1, p0, Lcom/ninja/engine/tt;->OooOoo0:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v1

    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOo()Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    const/4 v1, 0x5

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/4 v1, 0x3

    .line 53
    :goto_1
    new-instance v2, Lcom/ninja/engine/oo0o0OO0;

    .line 54
    .line 55
    const-string v3, "Received null model"

    .line 56
    .line 57
    invoke-direct {v2, v3}, Lcom/ninja/engine/oo0o0OO0;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v2, v1}, Lcom/ninja/engine/tt;->OooOoOO(Lcom/ninja/engine/oo0o0OO0;I)V

    .line 61
    .line 62
    .line 63
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 66
    .line 67
    sget-object v3, Lcom/ninja/engine/tt$OooO00o;->OooOo00:Lcom/ninja/engine/tt$OooO00o;

    .line 68
    .line 69
    if-eq v2, v3, :cond_8

    .line 70
    .line 71
    sget-object v4, Lcom/ninja/engine/tt$OooO00o;->OooOo0O:Lcom/ninja/engine/tt$OooO00o;

    .line 72
    .line 73
    if-ne v2, v4, :cond_3

    .line 74
    .line 75
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOOoo:Lcom/ninja/engine/vm;

    .line 76
    .line 77
    sget-object v2, Lcom/ninja/engine/oO0oOo;->OooOo0o:Lcom/ninja/engine/oO0oOo;

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    invoke-virtual {p0, v1, v2, v3}, Lcom/ninja/engine/tt;->OooO0O0(Lcom/ninja/engine/vm;Lcom/ninja/engine/oO0oOo;Z)V

    .line 81
    .line 82
    .line 83
    monitor-exit v0

    .line 84
    return-void

    .line 85
    :cond_3
    invoke-virtual {p0, v1}, Lcom/ninja/engine/tt;->OooOOOo(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const-string v1, "GlideRequest"

    .line 89
    .line 90
    invoke-static {v1}, Lcom/ninja/engine/oo0o0oOO;->OooO0O0(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    iput v1, p0, Lcom/ninja/engine/tt;->OooO00o:I

    .line 95
    .line 96
    sget-object v1, Lcom/ninja/engine/tt$OooO00o;->OooOo0:Lcom/ninja/engine/tt$OooO00o;

    .line 97
    .line 98
    iput-object v1, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 99
    .line 100
    iget v2, p0, Lcom/ninja/engine/tt;->OooOO0o:I

    .line 101
    .line 102
    iget v4, p0, Lcom/ninja/engine/tt;->OooOOO0:I

    .line 103
    .line 104
    invoke-static {v2, v4}, Lcom/ninja/engine/dF;->OooOo(II)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_4

    .line 109
    .line 110
    iget v2, p0, Lcom/ninja/engine/tt;->OooOO0o:I

    .line 111
    .line 112
    iget v4, p0, Lcom/ninja/engine/tt;->OooOOO0:I

    .line 113
    .line 114
    invoke-virtual {p0, v2, v4}, Lcom/ninja/engine/tt;->OooO0o0(II)V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 119
    .line 120
    invoke-interface {v2, p0}, Lcom/ninja/engine/Nx;->OooOOo(Lcom/ninja/engine/Dt;)V

    .line 121
    .line 122
    .line 123
    :goto_2
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 124
    .line 125
    if-eq v2, v3, :cond_5

    .line 126
    .line 127
    if-ne v2, v1, :cond_6

    .line 128
    .line 129
    :cond_5
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOO0()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_6

    .line 134
    .line 135
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOoo()Landroid/graphics/drawable/Drawable;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-interface {v1, v2}, Lcom/ninja/engine/Nx;->OooOOo0(Landroid/graphics/drawable/Drawable;)V

    .line 142
    .line 143
    .line 144
    :cond_6
    sget-boolean v1, Lcom/ninja/engine/tt;->Oooo00O:Z

    .line 145
    .line 146
    if-eqz v1, :cond_7

    .line 147
    .line 148
    new-instance v1, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    const-string v2, "finished run method in "

    .line 154
    .line 155
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-wide v2, p0, Lcom/ninja/engine/tt;->OooOo0:J

    .line 159
    .line 160
    invoke-static {v2, v3}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    .line 161
    .line 162
    .line 163
    move-result-wide v2

    .line 164
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {p0, v1}, Lcom/ninja/engine/tt;->OooOo0O(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    monitor-exit v0

    .line 175
    return-void

    .line 176
    :cond_8
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 177
    .line 178
    const-string v2, "Cannot restart a running request"

    .line 179
    .line 180
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v1

    .line 184
    :goto_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 185
    throw v1
.end method

.method public OooOO0o()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 5
    .line 6
    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo0O:Lcom/ninja/engine/tt$OooO00o;

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    monitor-exit v0

    .line 14
    return v1

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
.end method

.method public final OooOOO()Z
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/Ol;->OooO0oO(Lcom/ninja/engine/Ll;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public final OooOOO0()Z
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/Ol;->OooO(Lcom/ninja/engine/Ll;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public final OooOOOO()V
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooO0oo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/lv;->OooO0OO()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/ninja/engine/Nx;->OooO0oo(Lcom/ninja/engine/Dt;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/oOo00OO$OooO0Oo;->OooO00o()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final OooOOOo(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOOOo:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/ninja/engine/Rl;

    .line 21
    .line 22
    instance-of v2, v1, Lcom/ninja/engine/oOoOo;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    check-cast v1, Lcom/ninja/engine/oOoOo;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lcom/ninja/engine/oOoOo;->OooO0O0(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return-void
.end method

.method public final OooOOo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOoO:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Oooo()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOoO:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooO00()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooO00()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, v0}, Lcom/ninja/engine/tt;->OooOo0(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOoO:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOoO:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    return-object v0
.end method

.method public final OooOOo0()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Oooo0oo()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Oooo0oO()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Oooo0oO()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, v0}, Lcom/ninja/engine/tt;->OooOo0(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOo:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    return-object v0
.end method

.method public final OooOOoo()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->o000oOoO()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooOOO()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-lez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooOOO()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, v0}, Lcom/ninja/engine/tt;->OooOo0(I)Landroid/graphics/drawable/Drawable;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/ninja/engine/tt;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOoO0:Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    return-object v0
.end method

.method public final OooOo()V
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/Ol;->OooO0O0(Lcom/ninja/engine/Ll;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final OooOo0(I)Landroid/graphics/drawable/Drawable;
    .locals 2
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Ooooo00()Landroid/content/res/Resources$Theme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOO0O:Lcom/ninja/engine/o0OOooO0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Ooooo00()Landroid/content/res/Resources$Theme;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0oO:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO0oO:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v1, p1, v0}, Lcom/ninja/engine/oOOOOooO;->OooO00o(Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final OooOo00()Z
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/Ol;->OooO0o0()Lcom/ninja/engine/Ol;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/ninja/engine/Ol;->OooO00o()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    :goto_1
    return v0
.end method

.method public final OooOo0O(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, " this: "

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/tt;->OooO0O0:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final OooOoO0()V
    .locals 1
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0o:Lcom/ninja/engine/Ol;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lcom/ninja/engine/Ol;->OooO0OO(Lcom/ninja/engine/Ll;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final OooOoOO(Lcom/ninja/engine/oo0o0OO0;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/lv;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOooO:Ljava/lang/RuntimeException;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Lcom/ninja/engine/oo0o0OO0;->OooOO0o(Ljava/lang/Exception;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO0oo:Lcom/bumptech/glide/OooO0OO;

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/bumptech/glide/OooO0OO;->OooO0oo()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-gt v1, p2, :cond_0

    .line 21
    .line 22
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "Load failed for ["

    .line 28
    .line 29
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, "] with dimensions ["

    .line 38
    .line 39
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget v2, p0, Lcom/ninja/engine/tt;->OooOoOO:I

    .line 43
    .line 44
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, "x"

    .line 48
    .line 49
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget v2, p0, Lcom/ninja/engine/tt;->OooOoo0:I

    .line 53
    .line 54
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, "]"

    .line 58
    .line 59
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const/4 p2, 0x4

    .line 63
    if-gt v1, p2, :cond_0

    .line 64
    .line 65
    const-string p2, "Glide"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0o0OO0;->OooO0oo(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    goto :goto_4

    .line 73
    :cond_0
    :goto_0
    const/4 p2, 0x0

    .line 74
    iput-object p2, p0, Lcom/ninja/engine/tt;->OooOo00:Lcom/ninja/engine/oOo00OO$OooO0Oo;

    .line 75
    .line 76
    sget-object p2, Lcom/ninja/engine/tt$OooO00o;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 77
    .line 78
    iput-object p2, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOo()V

    .line 81
    .line 82
    .line 83
    const/4 p2, 0x1

    .line 84
    iput-boolean p2, p0, Lcom/ninja/engine/tt;->OooOoo:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    :try_start_1
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooOOOo:Ljava/util/List;

    .line 88
    .line 89
    if-eqz v2, :cond_1

    .line 90
    .line 91
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const/4 v3, 0x0

    .line 96
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-eqz v4, :cond_2

    .line 101
    .line 102
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    check-cast v4, Lcom/ninja/engine/Rl;

    .line 107
    .line 108
    iget-object v5, p0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v6, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOo00()Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    invoke-interface {v4, p1, v5, v6, v7}, Lcom/ninja/engine/Rl;->OooO00o(Lcom/ninja/engine/oo0o0OO0;Ljava/lang/Object;Lcom/ninja/engine/Nx;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    or-int/2addr v3, v4

    .line 121
    goto :goto_1

    .line 122
    :catchall_1
    move-exception p1

    .line 123
    goto :goto_3

    .line 124
    :cond_1
    const/4 v3, 0x0

    .line 125
    :cond_2
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooO0o0:Lcom/ninja/engine/Rl;

    .line 126
    .line 127
    if-eqz v2, :cond_3

    .line 128
    .line 129
    iget-object v4, p0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 130
    .line 131
    iget-object v5, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOo00()Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    invoke-interface {v2, p1, v4, v5, v6}, Lcom/ninja/engine/Rl;->OooO00o(Lcom/ninja/engine/oo0o0OO0;Ljava/lang/Object;Lcom/ninja/engine/Nx;Z)Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_3

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_3
    const/4 p2, 0x0

    .line 145
    :goto_2
    or-int p1, v3, p2

    .line 146
    .line 147
    if-nez p1, :cond_4

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOoo()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 150
    .line 151
    .line 152
    :cond_4
    :try_start_2
    iput-boolean v1, p0, Lcom/ninja/engine/tt;->OooOoo:Z

    .line 153
    .line 154
    const-string p1, "GlideRequest"

    .line 155
    .line 156
    iget p2, p0, Lcom/ninja/engine/tt;->OooO00o:I

    .line 157
    .line 158
    invoke-static {p1, p2}, Lcom/ninja/engine/oo0o0oOO;->OooO0oO(Ljava/lang/String;I)V

    .line 159
    .line 160
    .line 161
    monitor-exit v0

    .line 162
    return-void

    .line 163
    :goto_3
    iput-boolean v1, p0, Lcom/ninja/engine/tt;->OooOoo:Z

    .line 164
    .line 165
    throw p1

    .line 166
    :goto_4
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 167
    throw p1
.end method

.method public final OooOoo()V
    .locals 2
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOo()Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-nez v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOo0()Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_2
    if-nez v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOoo()Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_3
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Lcom/ninja/engine/Nx;->OooOO0o(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final OooOoo0(Lcom/ninja/engine/vm;Ljava/lang/Object;Lcom/ninja/engine/oO0oOo;Z)V
    .locals 15
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "requestLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "TR;>;TR;",
            "Lcom/ninja/engine/oO0oOo;",
            "Z)V"
        }
    .end annotation

    move-object v1, p0

    move-object/from16 v0, p3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOo00()Z

    move-result v9

    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo0O:Lcom/ninja/engine/tt$OooO00o;

    iput-object v2, v1, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    move-object/from16 v2, p1

    iput-object v2, v1, Lcom/ninja/engine/tt;->OooOOoo:Lcom/ninja/engine/vm;

    iget-object v2, v1, Lcom/ninja/engine/tt;->OooO0oo:Lcom/bumptech/glide/OooO0OO;

    invoke-virtual {v2}, Lcom/bumptech/glide/OooO0OO;->OooO0oo()I

    move-result v2

    const/4 v3, 0x3

    if-gt v2, v3, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Finished loading "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " from "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " for "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v1, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " with size ["

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v1, Lcom/ninja/engine/tt;->OooOoOO:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "x"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v1, Lcom/ninja/engine/tt;->OooOoo0:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "] in "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, v1, Lcom/ninja/engine/tt;->OooOo0:J

    invoke-static {v3, v4}, Lcom/ninja/engine/ooo00O0;->OooO00o(J)D

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v3, " ms"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOoO0()V

    const/4 v10, 0x1

    iput-boolean v10, v1, Lcom/ninja/engine/tt;->OooOoo:Z

    const/4 v11, 0x0

    :try_start_0
    iget-object v2, v1, Lcom/ninja/engine/tt;->OooOOOo:Ljava/util/List;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    const/4 v8, 0x0

    :goto_0
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Lcom/ninja/engine/Rl;

    iget-object v4, v1, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    iget-object v5, v1, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    move-object v2, v13

    move-object/from16 v3, p2

    move-object/from16 v6, p3

    move v7, v9

    invoke-interface/range {v2 .. v7}, Lcom/ninja/engine/Rl;->OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;Z)Z

    move-result v2

    or-int v14, v8, v2

    instance-of v2, v13, Lcom/ninja/engine/oOoOo;

    if-eqz v2, :cond_1

    move-object v2, v13

    check-cast v2, Lcom/ninja/engine/oOoOo;

    iget-object v4, v1, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    iget-object v5, v1, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    move-object/from16 v3, p2

    move-object/from16 v6, p3

    move v7, v9

    move/from16 v8, p4

    invoke-virtual/range {v2 .. v8}, Lcom/ninja/engine/oOoOo;->OooO0OO(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;ZZ)Z

    move-result v2

    or-int/2addr v2, v14

    move v8, v2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    move v8, v14

    goto :goto_0

    :cond_2
    const/4 v8, 0x0

    :cond_3
    iget-object v2, v1, Lcom/ninja/engine/tt;->OooO0o0:Lcom/ninja/engine/Rl;

    if-eqz v2, :cond_4

    iget-object v4, v1, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    iget-object v5, v1, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    move-object/from16 v3, p2

    move-object/from16 v6, p3

    move v7, v9

    invoke-interface/range {v2 .. v7}, Lcom/ninja/engine/Rl;->OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;Z)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_1

    :cond_4
    const/4 v10, 0x0

    :goto_1
    or-int v2, v8, v10

    if-nez v2, :cond_5

    iget-object v2, v1, Lcom/ninja/engine/tt;->OooOOo0:Lcom/ninja/engine/lB;

    invoke-interface {v2, v0, v9}, Lcom/ninja/engine/lB;->OooO00o(Lcom/ninja/engine/oO0oOo;Z)Lcom/ninja/engine/hB;

    move-result-object v0

    iget-object v2, v1, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    move-object/from16 v3, p2

    invoke-interface {v2, v3, v0}, Lcom/ninja/engine/Nx;->OooOO0O(Ljava/lang/Object;Lcom/ninja/engine/hB;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_5
    iput-boolean v11, v1, Lcom/ninja/engine/tt;->OooOoo:Z

    const-string v0, "GlideRequest"

    iget v2, v1, Lcom/ninja/engine/tt;->OooO00o:I

    invoke-static {v0, v2}, Lcom/ninja/engine/oo0o0oOO;->OooO0oO(Ljava/lang/String;I)V

    return-void

    :goto_2
    iput-boolean v11, v1, Lcom/ninja/engine/tt;->OooOoo:Z

    throw v0
.end method

.method public clear()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooO0oo()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO0OO:Lcom/ninja/engine/lv;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/lv;->OooO0OO()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 13
    .line 14
    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo:Lcom/ninja/engine/tt$OooO00o;

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOOO()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOOoo:Lcom/ninja/engine/vm;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iput-object v3, p0, Lcom/ninja/engine/tt;->OooOOoo:Lcom/ninja/engine/vm;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object v1, v3

    .line 34
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooO()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    iget-object v3, p0, Lcom/ninja/engine/tt;->OooOOOO:Lcom/ninja/engine/Nx;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/ninja/engine/tt;->OooOOoo()Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v3, v4}, Lcom/ninja/engine/Nx;->OooOo00(Landroid/graphics/drawable/Drawable;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    const-string v3, "GlideRequest"

    .line 50
    .line 51
    iget v4, p0, Lcom/ninja/engine/tt;->OooO00o:I

    .line 52
    .line 53
    invoke-static {v3, v4}, Lcom/ninja/engine/oo0o0oOO;->OooO0oO(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    iput-object v2, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 57
    .line 58
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooOo0O:Lcom/ninja/engine/oOo00OO;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOo00OO;->OooOO0o(Lcom/ninja/engine/vm;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    return-void

    .line 67
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    throw v1
.end method

.method public isRunning()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooOo0o:Lcom/ninja/engine/tt$OooO00o;

    .line 5
    .line 6
    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo00:Lcom/ninja/engine/tt$OooO00o;

    .line 7
    .line 8
    if-eq v1, v2, :cond_1

    .line 9
    .line 10
    sget-object v2, Lcom/ninja/engine/tt$OooO00o;->OooOo0:Lcom/ninja/engine/tt$OooO00o;

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 20
    :goto_1
    monitor-exit v0

    .line 21
    return v1

    .line 22
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tt;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/tt;->OooO:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/ninja/engine/tt;->OooOO0:Ljava/lang/Class;

    .line 7
    .line 8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v3, "[model="

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, ", transcodeClass="

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v1, "]"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw v1
.end method
