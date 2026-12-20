.class public Lcom/bumptech/glide/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/OooO00o$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOooO:Ljava/lang/String; = "image_manager_disk_cache"

.field public static final OooOooo:Ljava/lang/String; = "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

.field public static final Oooo000:Ljava/lang/String; = "Glide"

.field public static volatile Oooo00O:Lcom/bumptech/glide/OooO00o;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "Glide.class"
    .end annotation
.end field

.field public static volatile Oooo00o:Z


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oOo00OO;

.field public final OooOo:Lcom/bumptech/glide/manager/OooO0O0;

.field public final OooOo0:Lcom/ninja/engine/T5;

.field public final OooOo00:Lcom/ninja/engine/o0OOOo0;

.field public final OooOo0O:Lcom/bumptech/glide/OooO0OO;

.field public final OooOo0o:Lcom/ninja/engine/o00oooOO;

.field public final OooOoO:Ljava/util/List;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "managers"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/Sl;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOoO0:Lcom/ninja/engine/oO0OOO0O;

.field public final OooOoOO:Lcom/bumptech/glide/OooO00o$OooO00o;

.field public OooOoo:Lcom/ninja/engine/o0OOOo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "this"
    .end annotation
.end field

.field public OooOoo0:Lcom/ninja/engine/V5;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oOo00OO;Lcom/ninja/engine/T5;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;Lcom/bumptech/glide/manager/OooO0O0;Lcom/ninja/engine/oO0OOO0O;ILcom/bumptech/glide/OooO00o$OooO00o;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;Lcom/bumptech/glide/OooO0Oo;)V
    .locals 14
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/T5;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/o0OOOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/o00oooOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p6    # Lcom/bumptech/glide/manager/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p7    # Lcom/ninja/engine/oO0OOO0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p9    # Lcom/bumptech/glide/OooO00o$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p10    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p11    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p12    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p13    # Lcom/ninja/engine/o00oOOo0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p14    # Lcom/bumptech/glide/OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/oOo00OO;",
            "Lcom/ninja/engine/T5;",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/o00oooOO;",
            "Lcom/bumptech/glide/manager/OooO0O0;",
            "Lcom/ninja/engine/oO0OOO0O;",
            "I",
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
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo0o0OoO;",
            ">;",
            "Lcom/ninja/engine/o00oOOo0;",
            "Lcom/bumptech/glide/OooO0Oo;",
            ")V"
        }
    .end annotation

    move-object v0, p0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    sget-object v1, Lcom/ninja/engine/V5;->OooOo0:Lcom/ninja/engine/V5;

    iput-object v1, v0, Lcom/bumptech/glide/OooO00o;->OooOoo0:Lcom/ninja/engine/V5;

    move-object/from16 v1, p2

    iput-object v1, v0, Lcom/bumptech/glide/OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OO;

    move-object/from16 v2, p4

    iput-object v2, v0, Lcom/bumptech/glide/OooO00o;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    move-object/from16 v4, p5

    iput-object v4, v0, Lcom/bumptech/glide/OooO00o;->OooOo0o:Lcom/ninja/engine/o00oooOO;

    move-object/from16 v2, p3

    iput-object v2, v0, Lcom/bumptech/glide/OooO00o;->OooOo0:Lcom/ninja/engine/T5;

    move-object/from16 v2, p6

    iput-object v2, v0, Lcom/bumptech/glide/OooO00o;->OooOo:Lcom/bumptech/glide/manager/OooO0O0;

    move-object/from16 v2, p7

    iput-object v2, v0, Lcom/bumptech/glide/OooO00o;->OooOoO0:Lcom/ninja/engine/oO0OOO0O;

    move-object/from16 v7, p9

    iput-object v7, v0, Lcom/bumptech/glide/OooO00o;->OooOoOO:Lcom/bumptech/glide/OooO00o$OooO00o;

    move-object/from16 v2, p12

    move-object/from16 v3, p13

    invoke-static {p0, v2, v3}, Lcom/bumptech/glide/OooO0o0;->OooO0Oo(Lcom/bumptech/glide/OooO00o;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)Lcom/ninja/engine/oo0o0oO$OooO0O0;

    move-result-object v5

    new-instance v6, Lcom/ninja/engine/ooOOooO0;

    invoke-direct {v6}, Lcom/ninja/engine/ooOOooO0;-><init>()V

    new-instance v13, Lcom/bumptech/glide/OooO0OO;

    move-object v2, v13

    move-object v3, p1

    move-object/from16 v8, p10

    move-object/from16 v9, p11

    move-object/from16 v10, p2

    move-object/from16 v11, p14

    move/from16 v12, p8

    invoke-direct/range {v2 .. v12}, Lcom/bumptech/glide/OooO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/oo0o0oO$OooO0O0;Lcom/ninja/engine/ooOOooO0;Lcom/bumptech/glide/OooO00o$OooO00o;Ljava/util/Map;Ljava/util/List;Lcom/ninja/engine/oOo00OO;Lcom/bumptech/glide/OooO0Oo;I)V

    iput-object v13, v0, Lcom/bumptech/glide/OooO00o;->OooOo0O:Lcom/bumptech/glide/OooO0OO;

    return-void
.end method

.method public static OooO00o(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/GeneratedAppGlideModule;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "Glide.class"
    .end annotation

    .line 1
    sget-boolean v0, Lcom/bumptech/glide/OooO00o;->Oooo00o:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    sput-boolean v0, Lcom/bumptech/glide/OooO00o;->Oooo00o:Z

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p0, p1}, Lcom/bumptech/glide/OooO00o;->OooOOoo(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sput-boolean v0, Lcom/bumptech/glide/OooO00o;->Oooo00o:Z

    return-void

    :catchall_0
    move-exception p0

    sput-boolean v0, Lcom/bumptech/glide/OooO00o;->Oooo00o:Z

    throw p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Glide has been called recursively, this is probably an internal library error!"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static OooO0Oo()V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/ooO00o0O;->OooO0OO()Lcom/ninja/engine/ooO00o0O;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ooO00o0O;->OooO()V

    return-void
.end method

.method public static OooO0o(Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;
    .locals 5
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    const-class v2, Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;

    new-array v3, v1, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, v0

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p0, v1, v0

    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/bumptech/glide/GeneratedAppGlideModule;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_0

    :catch_2
    move-exception p0

    goto :goto_0

    :catch_3
    move-exception p0

    :goto_0
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooOoOO(Ljava/lang/Exception;)V

    goto :goto_1

    :catch_4
    const-string p0, "Glide"

    const/4 v0, 0x5

    invoke-static {p0, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    :goto_1
    const/4 p0, 0x0

    :goto_2
    return-object p0
.end method

.method public static OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->OooO0o(Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;

    move-result-object v0

    const-class v1, Lcom/bumptech/glide/OooO00o;

    monitor-enter v1

    :try_start_0
    sget-object v2, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    if-nez v2, :cond_0

    invoke-static {p0, v0}, Lcom/bumptech/glide/OooO00o;->OooO00o(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_2
    sget-object p0, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    return-object p0
.end method

.method public static OooOO0o(Landroid/content/Context;)Ljava/io/File;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const-string v0, "image_manager_disk_cache"

    invoke-static {p0, v0}, Lcom/bumptech/glide/OooO00o;->OooOOO0(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static OooOOO0(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result p0

    if-nez p0, :cond_1

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    return-object v1

    :cond_2
    const-string p0, "Glide"

    const/4 p1, 0x6

    invoke-static {p0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    return-object v0
.end method

.method public static OooOOOo(Landroid/content/Context;)Lcom/bumptech/glide/manager/OooO0O0;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const-string v0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    invoke-static {p0, v0}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object p0

    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooOOOO()Lcom/bumptech/glide/manager/OooO0O0;

    move-result-object p0

    return-object p0
.end method

.method public static declared-synchronized OooOOo(Lcom/bumptech/glide/OooO00o;)V
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-class v0, Lcom/bumptech/glide/OooO00o;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    if-eqz v1, :cond_0

    invoke-static {}, Lcom/bumptech/glide/OooO00o;->OooOoO()V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    sput-object p0, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p0
.end method

.method public static OooOOo0(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;)V
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooO0o(Landroid/content/Context;)Lcom/bumptech/glide/GeneratedAppGlideModule;

    move-result-object v0

    const-class v1, Lcom/bumptech/glide/OooO00o;

    monitor-enter v1

    :try_start_0
    sget-object v2, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    if-eqz v2, :cond_0

    invoke-static {}, Lcom/bumptech/glide/OooO00o;->OooOoO()V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-static {p0, p1, v0}, Lcom/bumptech/glide/OooO00o;->OooOo00(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method public static OooOOoo(Landroid/content/Context;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/GeneratedAppGlideModule;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "Glide.class"
    .end annotation

    .line 1
    new-instance v0, Lcom/bumptech/glide/OooO0O0;

    invoke-direct {v0}, Lcom/bumptech/glide/OooO0O0;-><init>()V

    invoke-static {p0, v0, p1}, Lcom/bumptech/glide/OooO00o;->OooOo00(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;Lcom/bumptech/glide/GeneratedAppGlideModule;)V

    return-void
.end method

.method public static declared-synchronized OooOo0()Z
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const-class v0, Lcom/bumptech/glide/OooO00o;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static OooOo00(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;Lcom/bumptech/glide/GeneratedAppGlideModule;)V
    .locals 8
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/bumptech/glide/OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/GeneratedAppGlideModule;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "Glide.class"
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/ninja/engine/o00oOOo0;->OooO0OO()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    new-instance v0, Lcom/ninja/engine/x0;

    invoke-direct {v0, p0}, Lcom/ninja/engine/x0;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lcom/ninja/engine/x0;->OooO0O0()Ljava/util/List;

    move-result-object v0

    :cond_1
    const/4 v1, 0x3

    const-string v2, "Glide"

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Lcom/bumptech/glide/GeneratedAppGlideModule;->OooO0Oo()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_4

    invoke-virtual {p2}, Lcom/bumptech/glide/GeneratedAppGlideModule;->OooO0Oo()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ninja/engine/oo0o0OoO;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-interface {v3, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v6

    if-eqz v6, :cond_3

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "AppGlideModule excludes manifest GlideModule: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_3
    invoke-interface {v4}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_4
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oo0o0OoO;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Discovered GlideModule from manifest: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_5
    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lcom/bumptech/glide/GeneratedAppGlideModule;->OooO0o0()Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;

    move-result-object v1

    goto :goto_2

    :cond_6
    const/4 v1, 0x0

    :goto_2
    invoke-virtual {p1, v1}, Lcom/bumptech/glide/OooO0O0;->OooOo0(Lcom/bumptech/glide/manager/OooO0O0$OooO0O0;)V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/oo0o0OoO;

    invoke-interface {v2, p0, p1}, Lcom/ninja/engine/oo0o0OoO;->OooO00o(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;)V

    goto :goto_3

    :cond_7
    if-eqz p2, :cond_8

    invoke-virtual {p2, p0, p1}, Lcom/ninja/engine/o00oOOo0;->OooO00o(Landroid/content/Context;Lcom/bumptech/glide/OooO0O0;)V

    :cond_8
    invoke-virtual {p1, p0, v0, p2}, Lcom/bumptech/glide/OooO0O0;->OooO0O0(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)Lcom/bumptech/glide/OooO00o;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    sput-object p1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    return-void
.end method

.method public static OooOoO()V
    .locals 3
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const-class v0, Lcom/bumptech/glide/OooO00o;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    if-eqz v1, :cond_0

    sget-object v1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    invoke-virtual {v1}, Lcom/bumptech/glide/OooO00o;->OooOO0()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    sget-object v2, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    sget-object v1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    iget-object v1, v1, Lcom/bumptech/glide/OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OO;

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00OO;->OooOOO0()V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v1, 0x0

    sput-object v1, Lcom/bumptech/glide/OooO00o;->Oooo00O:Lcom/bumptech/glide/OooO00o;

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public static OooOoOO(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static OooOooO(Landroid/app/Activity;)Lcom/ninja/engine/Sl;
    .locals 0
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooOooo(Landroid/app/Fragment;)Lcom/ninja/engine/Sl;
    .locals 1
    .param p0    # Landroid/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/app/Fragment;->getActivity()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."

    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static Oooo0(Lcom/ninja/engine/oo0O0000;)Lcom/ninja/engine/Sl;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo0O0000;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooOOOo(Landroid/content/Context;)Lcom/bumptech/glide/manager/OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/OooO0O0;->OooOO0O(Lcom/ninja/engine/oo0O0000;)Lcom/ninja/engine/Sl;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooOOOo(Landroid/content/Context;)Lcom/bumptech/glide/manager/OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/OooO0O0;->OooO0oo(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static Oooo00O(Landroid/view/View;)Lcom/ninja/engine/Sl;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->OooOOOo(Landroid/content/Context;)Lcom/bumptech/glide/manager/OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/OooO0O0;->OooO(Landroid/view/View;)Lcom/ninja/engine/Sl;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static Oooo00o(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/Sl;
    .locals 1
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->OooOOoo()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->OooOOOo(Landroid/content/Context;)Lcom/bumptech/glide/manager/OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Lcom/bumptech/glide/manager/OooO0O0;->OooOO0(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/Sl;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oO0OOO0O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoO0:Lcom/ninja/engine/oO0OOO0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO00o()V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOOoo:Lcom/ninja/engine/oOo00OO;

    invoke-virtual {v0}, Lcom/ninja/engine/oOo00OO;->OooO0o0()V

    return-void
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0:Lcom/ninja/engine/T5;

    invoke-interface {v0}, Lcom/ninja/engine/T5;->OooO0O0()V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    invoke-interface {v0}, Lcom/ninja/engine/o0OOOo0;->OooO0O0()V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0o:Lcom/ninja/engine/o00oooOO;

    invoke-interface {v0}, Lcom/ninja/engine/o00oooOO;->OooO0O0()V

    return-void
.end method

.method public OooO0oO()Lcom/ninja/engine/o00oooOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0o:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Lcom/ninja/engine/o0OOOo0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0O:Lcom/bumptech/glide/OooO0OO;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public OooOO0O()Lcom/bumptech/glide/OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0O:Lcom/bumptech/glide/OooO0OO;

    return-object v0
.end method

.method public OooOOO()Lcom/ninja/engine/ul;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0O:Lcom/bumptech/glide/OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/OooO0OO;->OooO()Lcom/ninja/engine/ul;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOOO()Lcom/bumptech/glide/manager/OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo:Lcom/bumptech/glide/manager/OooO0O0;

    return-object v0
.end method

.method public OooOo(Lcom/ninja/engine/Nx;)Z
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
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/ninja/engine/Sl;

    .line 21
    .line 22
    invoke-virtual {v2, p1}, Lcom/ninja/engine/Sl;->OooooOO(Lcom/ninja/engine/Nx;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    monitor-exit v0

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    monitor-exit v0

    .line 34
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1
.end method

.method public varargs declared-synchronized OooOo0O([Lcom/ninja/engine/Hg$OooO00o;)V
    .locals 4
    .param p1    # [Lcom/ninja/engine/Hg$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoo:Lcom/ninja/engine/o0OOOo;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoOO:Lcom/bumptech/glide/OooO00o$OooO00o;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/bumptech/glide/OooO00o$OooO00o;->OooO00o()Lcom/ninja/engine/Vl;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OoooO0O()Lcom/ninja/engine/Bc;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/ninja/engine/oOOOO;->OooO0oO:Lcom/ninja/engine/uc;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/ninja/engine/oO0ooooo;

    .line 23
    .line 24
    new-instance v1, Lcom/ninja/engine/o0OOOo;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/bumptech/glide/OooO00o;->OooOo0:Lcom/ninja/engine/T5;

    .line 27
    .line 28
    iget-object v3, p0, Lcom/bumptech/glide/OooO00o;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    .line 29
    .line 30
    invoke-direct {v1, v2, v3, v0}, Lcom/ninja/engine/o0OOOo;-><init>(Lcom/ninja/engine/T5;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/oO0ooooo;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoo:Lcom/ninja/engine/o0OOOo;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoo:Lcom/ninja/engine/o0OOOo;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0OOOo;->OooO0OO([Lcom/ninja/engine/Hg$OooO00o;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    monitor-exit p0

    .line 44
    return-void

    .line 45
    :goto_1
    monitor-exit p0

    .line 46
    throw p1
.end method

.method public OooOo0o(Lcom/ninja/engine/Sl;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "Cannot register already registered manager"

    .line 24
    .line 25
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
.end method

.method public OooOoO0(Lcom/ninja/engine/V5;)Lcom/ninja/engine/V5;
    .locals 2
    .param p1    # Lcom/ninja/engine/V5;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0:Lcom/ninja/engine/T5;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/V5;->OooO0Oo()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-interface {v0, v1}, Lcom/ninja/engine/T5;->OooO0OO(F)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/ninja/engine/V5;->OooO0Oo()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-interface {v0, v1}, Lcom/ninja/engine/o0OOOo0;->OooO0OO(F)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoo0:Lcom/ninja/engine/V5;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/bumptech/glide/OooO00o;->OooOoo0:Lcom/ninja/engine/V5;

    .line 25
    .line 26
    return-object v0
.end method

.method public OooOoo(Lcom/ninja/engine/Sl;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "Cannot unregister not yet registered manager"

    .line 24
    .line 25
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p1
.end method

.method public OooOoo0(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/dF;->OooO0O0()V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/OooO00o;->OooOoO:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/Sl;

    invoke-virtual {v2, p1}, Lcom/ninja/engine/Sl;->onTrimMemory(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0:Lcom/ninja/engine/T5;

    invoke-interface {v0, p1}, Lcom/ninja/engine/T5;->OooO00o(I)V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    invoke-interface {v0, p1}, Lcom/ninja/engine/o0OOOo0;->OooO00o(I)V

    iget-object v0, p0, Lcom/bumptech/glide/OooO00o;->OooOo0o:Lcom/ninja/engine/o00oooOO;

    invoke-interface {v0, p1}, Lcom/ninja/engine/o00oooOO;->OooO00o(I)V

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    return-void
.end method

.method public onLowMemory()V
    .locals 0

    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooO0OO()V

    return-void
.end method

.method public onTrimMemory(I)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/bumptech/glide/OooO00o;->OooOoo0(I)V

    return-void
.end method
