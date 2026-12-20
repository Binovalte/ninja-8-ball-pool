.class public abstract Lcom/ninja/engine/o00OoO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00OoO0o$OooO00o;,
        Lcom/ninja/engine/o00OoO0o$OooO0O0;,
        Lcom/ninja/engine/o00OoO0o$OooO0Oo;,
        Lcom/ninja/engine/o00OoO0o$OooO0o0;,
        Lcom/ninja/engine/o00OoO0o$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooOOoo:Z = false

.field public static final OooOo:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static OooOo0:Lcom/ninja/engine/o00OoO0o$OooO0Oo; = null

.field public static final OooOo00:Ljava/lang/String; = "AppCompatDelegate"

.field public static final OooOo0O:Ljava/lang/String; = "androidx.appcompat.app.AppLocalesMetadataHolderService"

.field public static final OooOo0o:I = -0x1

.field public static final OooOoO:I = 0x1

.field public static final OooOoO0:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOoOO:I = 0x2

.field public static final OooOoo:I = -0x64

.field public static final OooOoo0:I = 0x3

.field public static OooOooO:I = 0x0

.field public static OooOooo:Lcom/ninja/engine/oO0000OO; = null

.field public static final Oooo0:Lcom/ninja/engine/o00ooooo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00ooooo<",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ninja/engine/o00OoO0o;",
            ">;>;"
        }
    .end annotation
.end field

.field public static Oooo000:Lcom/ninja/engine/oO0000OO; = null

.field public static Oooo00O:Ljava/lang/Boolean; = null

.field public static Oooo00o:Z = false

.field public static final Oooo0O0:Ljava/lang/Object;

.field public static final Oooo0OO:Ljava/lang/Object;

.field public static final Oooo0o:I = 0x6d

.field public static final Oooo0o0:I = 0x6c

.field public static final Oooo0oO:I = 0xa


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OoO0o$OooO0Oo;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/o00OoO0o$OooO0o0;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/ninja/engine/o00OoO0o$OooO0o0;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lcom/ninja/engine/o00OoO0o$OooO0Oo;-><init>(Ljava/util/concurrent/Executor;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->OooOo0:Lcom/ninja/engine/o00OoO0o$OooO0Oo;

    .line 12
    .line 13
    const/16 v0, -0x64

    .line 14
    .line 15
    sput v0, Lcom/ninja/engine/o00OoO0o;->OooOooO:I

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 19
    .line 20
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo00O:Ljava/lang/Boolean;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    sput-boolean v0, Lcom/ninja/engine/o00OoO0o;->Oooo00o:Z

    .line 26
    .line 27
    new-instance v0, Lcom/ninja/engine/o00ooooo;

    .line 28
    .line 29
    invoke-direct {v0}, Lcom/ninja/engine/o00ooooo;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0:Lcom/ninja/engine/o00ooooo;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/Object;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0O0:Ljava/lang/Object;

    .line 40
    .line 41
    new-instance v0, Ljava/lang/Object;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0OO:Ljava/lang/Object;

    .line 47
    .line 48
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

.method public static OooO()V
    .locals 3

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0O0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o00OoO0o;->Oooo0:Lcom/ninja/engine/o00ooooo;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/ninja/engine/o00ooooo;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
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
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/ninja/engine/o00OoO0o;

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/ninja/engine/o00OoO0o;->OooO0oo()Z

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
    :cond_1
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw v1
.end method

.method public static synthetic OooO0OO(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->Oooo0OO(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->Oooo0O0(Landroid/content/Context;)V

    return-void
.end method

.method public static OooO0o0(Lcom/ninja/engine/o00OoO0o;)V
    .locals 3
    .param p0    # Lcom/ninja/engine/o00OoO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0O0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->OoooOO0(Lcom/ninja/engine/o00OoO0o;)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/ninja/engine/o00OoO0o;->Oooo0:Lcom/ninja/engine/o00ooooo;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lcom/ninja/engine/o00ooooo;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
.end method

.method public static OooOO0()V
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0:Lcom/ninja/engine/o00ooooo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00ooooo;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/ninja/engine/o00OoO0o;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/ninja/engine/o00OoO0o;->OooO0oO()Z

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method public static OooOOO(Landroid/app/Activity;Lcom/ninja/engine/o00Oo00;)Lcom/ninja/engine/o00OoO0o;
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o00Oo00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/o00OoOO0;-><init>(Landroid/app/Activity;Lcom/ninja/engine/o00Oo00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOOOO(Landroid/app/Dialog;Lcom/ninja/engine/o00Oo00;)Lcom/ninja/engine/o00OoO0o;
    .locals 1
    .param p0    # Landroid/app/Dialog;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o00Oo00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/o00OoOO0;-><init>(Landroid/app/Dialog;Lcom/ninja/engine/o00Oo00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOOOo(Landroid/content/Context;Landroid/app/Activity;Lcom/ninja/engine/o00Oo00;)Lcom/ninja/engine/o00OoO0o;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o00Oo00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/o00OoOO0;-><init>(Landroid/content/Context;Landroid/app/Activity;Lcom/ninja/engine/o00Oo00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOOo0(Landroid/content/Context;Landroid/view/Window;Lcom/ninja/engine/o00Oo00;)Lcom/ninja/engine/o00OoO0o;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/Window;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o00Oo00;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/o00OoOO0;-><init>(Landroid/content/Context;Landroid/view/Window;Lcom/ninja/engine/o00Oo00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOo00()Lcom/ninja/engine/oO0000OO;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o00OO0OO;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/o00OoO0o;->OooOoO0()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/o00OoO0o$OooO0O0;->OooO00o(Ljava/lang/Object;)Landroid/os/LocaleList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/ninja/engine/oO0000OO;->OooOOOO(Landroid/os/LocaleList;)Lcom/ninja/engine/oO0000OO;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    invoke-static {}, Lcom/ninja/engine/oO0000OO;->OooO0oO()Lcom/ninja/engine/oO0000OO;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public static OooOo0O()I
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/o00OoO0o;->OooOooO:I

    .line 2
    .line 3
    return v0
.end method

.method public static OooOoO0()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/am;
        value = 0x21
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0:Lcom/ninja/engine/o00ooooo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00ooooo;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/ninja/engine/o00OoO0o;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/ninja/engine/o00OoO0o;->OooOo0()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    const-string v0, "locale"

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    return-object v0
.end method

.method public static OooOoOO()Lcom/ninja/engine/oO0000OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public static OooOoo0()Lcom/ninja/engine/oO0000OO;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public static Oooo00O(Landroid/content/Context;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo00O:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-static {p0}, Lcom/ninja/engine/o00oOooO;->OooO00o(Landroid/content/Context;)Landroid/content/pm/ServiceInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object p0, p0, Landroid/content/pm/ServiceInfo;->metaData:Landroid/os/Bundle;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const-string v0, "autoStoreLocales"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sput-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo00O:Ljava/lang/Boolean;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    .line 28
    sput-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo00O:Ljava/lang/Boolean;

    .line 29
    .line 30
    :cond_0
    :goto_0
    sget-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo00O:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0
.end method

.method public static Oooo00o()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/ninja/engine/NF;->OooO0O0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static synthetic Oooo0O0(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->o00O0O(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Oooo0OO(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->ooOO(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    sput-boolean p0, Lcom/ninja/engine/o00OoO0o;->Oooo00o:Z

    .line 6
    .line 7
    return-void
.end method

.method public static OoooO(Lcom/ninja/engine/o00OoO0o;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/o00OoO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0O0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->OoooOO0(Lcom/ninja/engine/o00OoO0o;)V

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p0
.end method

.method public static OoooOO0(Lcom/ninja/engine/o00OoO0o;)V
    .locals 3
    .param p0    # Lcom/ninja/engine/o00OoO0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0O0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o00OoO0o;->Oooo0:Lcom/ninja/engine/o00ooooo;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/ninja/engine/o00ooooo;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/ninja/engine/o00OoO0o;

    .line 27
    .line 28
    if-eq v2, p0, :cond_1

    .line 29
    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    monitor-exit v0

    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    throw p0
.end method

.method public static OoooOOO()V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 3
    .line 4
    sput-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 5
    .line 6
    return-void
.end method

.method public static OoooOOo(Lcom/ninja/engine/oO0000OO;)V
    .locals 2
    .param p0    # Lcom/ninja/engine/oO0000OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x21

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/ninja/engine/o00OoO0o;->OooOoO0()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/ninja/engine/oO0000OO;->OooOOO0()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o$OooO00o;->OooO00o(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {v0, p0}, Lcom/ninja/engine/o00OoO0o$OooO0O0;->OooO0O0(Ljava/lang/Object;Landroid/os/LocaleList;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oO0000OO;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0O0:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v0

    .line 39
    :try_start_0
    sput-object p0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 40
    .line 41
    invoke-static {}, Lcom/ninja/engine/o00OoO0o;->OooOO0()V

    .line 42
    .line 43
    .line 44
    monitor-exit v0

    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p0

    .line 47
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw p0

    .line 49
    :cond_1
    :goto_0
    return-void
.end method

.method public static OoooOo0(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/NF;->OooO0OO(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static Ooooo0o(I)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget v0, Lcom/ninja/engine/o00OoO0o;->OooOooO:I

    .line 17
    .line 18
    if-eq v0, p0, :cond_1

    .line 19
    .line 20
    sput p0, Lcom/ninja/engine/o00OoO0o;->OooOooO:I

    .line 21
    .line 22
    invoke-static {}, Lcom/ninja/engine/o00OoO0o;->OooO()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public static OooooOO(Z)V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sput-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo00O:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-void
.end method

.method public static o00O0O(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoO0o;->Oooo00O(Landroid/content/Context;)Z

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
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    if-lt v0, v1, :cond_1

    .line 13
    .line 14
    sget-boolean v0, Lcom/ninja/engine/o00OoO0o;->Oooo00o:Z

    .line 15
    .line 16
    if-nez v0, :cond_6

    .line 17
    .line 18
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->OooOo0:Lcom/ninja/engine/o00OoO0o$OooO0Oo;

    .line 19
    .line 20
    new-instance v1, Lcom/ninja/engine/o00OoO00;

    .line 21
    .line 22
    invoke-direct {v1, p0}, Lcom/ninja/engine/o00OoO00;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o00OoO0o$OooO0Oo;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->Oooo0OO:Ljava/lang/Object;

    .line 30
    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    sget-object v1, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 33
    .line 34
    if-nez v1, :cond_4

    .line 35
    .line 36
    sget-object v1, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    invoke-static {p0}, Lcom/ninja/engine/o00oOo0O;->OooO0O0(Landroid/content/Context;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Lcom/ninja/engine/oO0000OO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oO0000OO;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sput-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto :goto_3

    .line 53
    :cond_2
    :goto_0
    sget-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/ninja/engine/oO0000OO;->OooOO0()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    monitor-exit v0

    .line 62
    return-void

    .line 63
    :cond_3
    sget-object p0, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 64
    .line 65
    sput-object p0, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    sget-object v2, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Lcom/ninja/engine/oO0000OO;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_5

    .line 75
    .line 76
    sget-object v1, Lcom/ninja/engine/o00OoO0o;->OooOooo:Lcom/ninja/engine/oO0000OO;

    .line 77
    .line 78
    sput-object v1, Lcom/ninja/engine/o00OoO0o;->Oooo000:Lcom/ninja/engine/oO0000OO;

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/ninja/engine/oO0000OO;->OooOOO0()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {p0, v1}, Lcom/ninja/engine/o00oOo0O;->OooO00o(Landroid/content/Context;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_5
    :goto_1
    monitor-exit v0

    .line 88
    :cond_6
    :goto_2
    return-void

    .line 89
    :goto_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    throw p0
.end method

.method public static ooOO(Landroid/content/Context;)V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    new-instance v0, Landroid/content/ComponentName;

    .line 8
    .line 9
    const-string v1, "androidx.appcompat.app.AppLocalesMetadataHolderService"

    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1, v0}, Landroid/content/pm/PackageManager;->getComponentEnabledSetting(Landroid/content/ComponentName;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x1

    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/ninja/engine/o00OoO0o;->OooOo00()Lcom/ninja/engine/oO0000OO;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/ninja/engine/oO0000OO;->OooOO0()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-static {p0}, Lcom/ninja/engine/o00oOo0O;->OooO0O0(Landroid/content/Context;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v3, "locale"

    .line 40
    .line 41
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    invoke-static {v1}, Lcom/ninja/engine/o00OoO0o$OooO00o;->OooO00o(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v3, v1}, Lcom/ninja/engine/o00OoO0o$OooO0O0;->OooO0O0(Ljava/lang/Object;Landroid/os/LocaleList;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0, v0, v2, v2}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method


# virtual methods
.method public abstract OooO0o(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract OooO0oo()Z
.end method

.method public OooOO0O(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/o00OoO0o;->OooOo0:Lcom/ninja/engine/o00OoO0o$OooO0Oo;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/o00OoO0;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lcom/ninja/engine/o00OoO0;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o00OoO0o$OooO0Oo;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOO0o(Landroid/content/Context;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public OooOOO0(Landroid/content/Context;)Landroid/content/Context;
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o00OoO0o;->OooOO0o(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public abstract OooOOo(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public abstract OooOOoo(I)Landroid/view/View;
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ">(I)TT;"
        }
    .end annotation
.end method

.method public OooOo()I
    .locals 1

    .line 1
    const/16 v0, -0x64

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract OooOo0o()Lcom/ninja/engine/o000O0o0$OooO0O0;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public abstract OooOoO()Landroid/view/MenuInflater;
.end method

.method public abstract OooOoo()Lcom/ninja/engine/o000OO0O;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method

.method public abstract OooOooO(I)Z
.end method

.method public abstract OooOooo()V
.end method

.method public abstract Oooo()V
.end method

.method public abstract Oooo0()Z
.end method

.method public abstract Oooo000()V
.end method

.method public abstract Oooo0o(Landroid/os/Bundle;)V
.end method

.method public abstract Oooo0o0(Landroid/content/res/Configuration;)V
.end method

.method public abstract Oooo0oO()V
.end method

.method public abstract Oooo0oo(Landroid/os/Bundle;)V
.end method

.method public abstract OoooO0()V
.end method

.method public abstract OoooO00(Landroid/os/Bundle;)V
.end method

.method public abstract OoooO0O()V
.end method

.method public abstract OoooOoO(I)V
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param
.end method

.method public abstract OoooOoo(Landroid/view/View;)V
.end method

.method public abstract Ooooo00(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
.end method

.method public abstract OooooO0(Z)V
.end method

.method public abstract OooooOo(I)V
.end method

.method public abstract Oooooo(Landroidx/appcompat/widget/Toolbar;)V
    .param p1    # Landroidx/appcompat/widget/Toolbar;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
.end method

.method public Oooooo0(Landroid/window/OnBackInvokedDispatcher;)V
    .locals 0
    .param p1    # Landroid/window/OnBackInvokedDispatcher;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x21
    .end annotation

    .annotation build Lcom/ninja/engine/o0o000O0;
    .end annotation

    .line 1
    return-void
.end method

.method public OoooooO(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public abstract Ooooooo(Ljava/lang/CharSequence;)V
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
.end method

.method public abstract o000oOoO(I)Z
.end method

.method public abstract o0OoOo0(Lcom/ninja/engine/o000O$OooO00o;)Lcom/ninja/engine/o000O;
    .param p1    # Lcom/ninja/engine/o000O$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end method
