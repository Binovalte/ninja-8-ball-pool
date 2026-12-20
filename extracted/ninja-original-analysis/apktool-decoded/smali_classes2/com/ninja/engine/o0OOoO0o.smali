.class public final Lcom/ninja/engine/o0OOoO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OOoO0o$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0Oo:Lcom/ninja/engine/o0OOoO0o$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final synthetic OooO0o0:[Lcom/ninja/engine/ooooO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/ninja/engine/ooooO00o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o00oOoOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/o00oOoOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/o00oOoOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/ninja/engine/v8;

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/o0OOoO0o;

    .line 4
    .line 5
    const-string v2, "mHideRoot"

    .line 6
    .line 7
    const-string v3, "getMHideRoot()Z"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/v8;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lcom/ninja/engine/jl;->OooOO0O(Lcom/ninja/engine/u8;)Lcom/ninja/engine/oooo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Lcom/ninja/engine/v8;

    .line 18
    .line 19
    const-string v3, "mHideXposed"

    .line 20
    .line 21
    const-string v5, "getMHideXposed()Z"

    .line 22
    .line 23
    invoke-direct {v2, v1, v3, v5, v4}, Lcom/ninja/engine/v8;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lcom/ninja/engine/jl;->OooOO0O(Lcom/ninja/engine/u8;)Lcom/ninja/engine/oooo;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Lcom/ninja/engine/v8;

    .line 31
    .line 32
    const-string v5, "mDaemonEnable"

    .line 33
    .line 34
    const-string v6, "getMDaemonEnable()Z"

    .line 35
    .line 36
    invoke-direct {v3, v1, v5, v6, v4}, Lcom/ninja/engine/v8;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3}, Lcom/ninja/engine/jl;->OooOO0O(Lcom/ninja/engine/u8;)Lcom/ninja/engine/oooo;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v5, 0x3

    .line 44
    new-array v5, v5, [Lcom/ninja/engine/ooooO00o;

    .line 45
    .line 46
    aput-object v0, v5, v4

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    aput-object v2, v5, v0

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    aput-object v3, v5, v0

    .line 53
    .line 54
    sput-object v5, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 55
    .line 56
    new-instance v0, Lcom/ninja/engine/o0OOoO0o$OooO00o;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    invoke-direct {v0, v2}, Lcom/ninja/engine/o0OOoO0o$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/ninja/engine/o0OOoO0o;->OooO0Oo:Lcom/ninja/engine/o0OOoO0o$OooO00o;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "getSimpleName(...)"

    .line 69
    .line 70
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lcom/ninja/engine/o0OOoO0o;->OooO0o:Ljava/lang/String;

    .line 74
    .line 75
    return-void
.end method

.method public constructor <init>()V
    .locals 15

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v6, Lcom/ninja/engine/o00oOoOO;

    .line 5
    .line 6
    sget-object v7, Lcom/ninja/engine/app/App;->OooOOoo:Lcom/ninja/engine/app/App$OooO00o;

    .line 7
    .line 8
    invoke-virtual {v7}, Lcom/ninja/engine/app/App$OooO00o;->OooO00o()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 13
    .line 14
    const/4 v4, 0x4

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v0, v6

    .line 18
    move-object v2, v14

    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/o00oOoOO;-><init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    .line 20
    .line 21
    .line 22
    iput-object v6, p0, Lcom/ninja/engine/o0OOoO0o;->OooO00o:Lcom/ninja/engine/o00oOoOO;

    .line 23
    .line 24
    new-instance v0, Lcom/ninja/engine/o00oOoOO;

    .line 25
    .line 26
    invoke-virtual {v7}, Lcom/ninja/engine/app/App$OooO00o;->OooO00o()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v9

    .line 30
    const/4 v12, 0x4

    .line 31
    const/4 v13, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    move-object v8, v0

    .line 34
    move-object v10, v14

    .line 35
    invoke-direct/range {v8 .. v13}, Lcom/ninja/engine/o00oOoOO;-><init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO0O0:Lcom/ninja/engine/o00oOoOO;

    .line 39
    .line 40
    new-instance v0, Lcom/ninja/engine/o00oOoOO;

    .line 41
    .line 42
    invoke-virtual {v7}, Lcom/ninja/engine/app/App$OooO00o;->OooO00o()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    move-object v8, v0

    .line 47
    invoke-direct/range {v8 .. v13}, Lcom/ninja/engine/o00oOoOO;-><init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO0OO:Lcom/ninja/engine/o00oOoOO;

    .line 51
    .line 52
    return-void
.end method

.method public static final OooO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooO00o()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/ninja/engine/o0OOoO0o;->OooO()V

    return-void
.end method

.method public static final synthetic OooO0O0(Lcom/ninja/engine/o0OOoO0o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOoO0o;->OooOO0O()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/o0OOoO0o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOoO0o;->OooOO0o()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/o0OOoO0o;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOoO0o;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0o0()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/o0OOoO0o;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final OooO0o()V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/ninja/engine/o0OOoO0o$OooO0O0;

    .line 6
    .line 7
    invoke-direct {v1}, Lcom/ninja/engine/o0OOoO0o$OooO0O0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/app/framework/BlackBoxCore;->addAppLifecycleCallback(Lcom/app/framework/app/configuration/AppLifecycleCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "Error adding lifecycle callback: "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public final OooO0oO(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/ninja/engine/o0OOoO0o$OooO0OO;

    .line 11
    .line 12
    invoke-direct {v1, p1, p0}, Lcom/ninja/engine/o0OOoO0o$OooO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OOoO0o;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1, v1}, Lcom/app/framework/BlackBoxCore;->doAttachBaseContext(Landroid/content/Context;Lcom/app/framework/app/configuration/ClientConfiguration;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "Error in attachBaseContext: "

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public final OooO0oo(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/app/framework/BlackBoxCore;->doCreate()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/ninja/engine/o0OOoO0O;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/ninja/engine/o0OOoO0O;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/app/framework/BlackBoxCore;->addServiceAvailableCallback(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v1, "Error in doOnCreate: "

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method

.method public final OooOO0()Lcom/app/framework/BlackBoxCore;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->get()Lcom/app/framework/BlackBoxCore;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "get(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final OooOO0O()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO0OO:Lcom/ninja/engine/o00oOoOO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/o00oOoOO;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/ooooO00o;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final OooOO0o()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO00o:Lcom/ninja/engine/o00oOoOO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/o00oOoOO;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/ooooO00o;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final OooOOO(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO0OO:Lcom/ninja/engine/o00oOoOO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lcom/ninja/engine/o00oOoOO;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/ooooO00o;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final OooOOO0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO0O0:Lcom/ninja/engine/o00oOoOO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/o00oOoOO;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/ooooO00o;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public final OooOOOO(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO00o:Lcom/ninja/engine/o00oOoOO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lcom/ninja/engine/o00oOoOO;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/ooooO00o;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final OooOOOo(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO0o;->OooO0O0:Lcom/ninja/engine/o00oOoOO;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/o0OOoO0o;->OooO0o0:[Lcom/ninja/engine/ooooO00o;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p0, v1, p1}, Lcom/ninja/engine/o00oOoOO;->OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/ooooO00o;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
