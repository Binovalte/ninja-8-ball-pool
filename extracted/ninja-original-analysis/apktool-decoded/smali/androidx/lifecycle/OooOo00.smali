.class public final Landroidx/lifecycle/OooOo00;
.super Landroidx/lifecycle/OooOo0O$OooO0Oo;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/OooOo0O$OooO0O0;


# instance fields
.field public OooO0O0:Landroid/app/Application;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0Oo:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0o:Landroidx/savedstate/OooO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0o0:Landroidx/lifecycle/OooO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/OooOo0O$OooO0Oo;-><init>()V

    new-instance v0, Landroidx/lifecycle/OooOo0O$OooO00o;

    invoke-direct {v0}, Landroidx/lifecycle/OooOo0O$OooO00o;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/OooOo00;->OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Lcom/ninja/engine/jo;)V
    .locals 1
    .param p1    # Landroid/app/Application;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/jo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    const-string v0, "owner"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Landroidx/lifecycle/OooOo00;-><init>(Landroid/app/Application;Lcom/ninja/engine/jo;Landroid/os/Bundle;)V

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Lcom/ninja/engine/jo;Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/app/Application;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/jo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .line 3
    const-string v0, "owner"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroidx/lifecycle/OooOo0O$OooO0Oo;-><init>()V

    invoke-interface {p2}, Lcom/ninja/engine/jo;->OooOo()Landroidx/savedstate/OooO00o;

    move-result-object v0

    iput-object v0, p0, Landroidx/lifecycle/OooOo00;->OooO0o:Landroidx/savedstate/OooO00o;

    invoke-interface {p2}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object p2

    iput-object p2, p0, Landroidx/lifecycle/OooOo00;->OooO0o0:Landroidx/lifecycle/OooO0oo;

    iput-object p3, p0, Landroidx/lifecycle/OooOo00;->OooO0Oo:Landroid/os/Bundle;

    iput-object p1, p0, Landroidx/lifecycle/OooOo00;->OooO0O0:Landroid/app/Application;

    if-eqz p1, :cond_0

    sget-object p2, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO0o:Landroidx/lifecycle/OooOo0O$OooO00o$OooO00o;

    invoke-virtual {p2, p1}, Landroidx/lifecycle/OooOo0O$OooO00o$OooO00o;->OooO0O0(Landroid/app/Application;)Landroidx/lifecycle/OooOo0O$OooO00o;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Landroidx/lifecycle/OooOo0O$OooO00o;

    invoke-direct {p1}, Landroidx/lifecycle/OooOo0O$OooO00o;-><init>()V

    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/OooOo00;->OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/OooOo00;->OooO0Oo(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/zG;
    .locals 5
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0o0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/ninja/engine/oO0o0o0;",
            ")TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "modelClass"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "extras"

    .line 9
    .line 10
    invoke-static {p2, v2}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 14
    .line 15
    invoke-virtual {p2, v2}, Lcom/ninja/engine/oO0o0o0;->OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v2, :cond_5

    .line 22
    .line 23
    sget-object v3, Landroidx/lifecycle/OooOOoo;->OooO0OO:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 24
    .line 25
    invoke-virtual {p2, v3}, Lcom/ninja/engine/oO0o0o0;->OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    sget-object v3, Landroidx/lifecycle/OooOOoo;->OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 32
    .line 33
    invoke-virtual {p2, v3}, Lcom/ninja/engine/oO0o0o0;->OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    sget-object v2, Landroidx/lifecycle/OooOo0O$OooO00o;->OooO:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 40
    .line 41
    invoke-virtual {p2, v2}, Lcom/ninja/engine/oO0o0o0;->OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Landroid/app/Application;

    .line 46
    .line 47
    const-class v3, Lcom/ninja/engine/o000oooO;

    .line 48
    .line 49
    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    invoke-static {}, Lcom/ninja/engine/ko;->OooO00o()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    :goto_0
    invoke-static {p1, v4}, Lcom/ninja/engine/ko;->OooO0OO(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    invoke-static {}, Lcom/ninja/engine/ko;->OooO0O0()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    goto :goto_0

    .line 71
    :goto_1
    if-nez v4, :cond_1

    .line 72
    .line 73
    iget-object v0, p0, Landroidx/lifecycle/OooOo00;->OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 74
    .line 75
    invoke-interface {v0, p1, p2}, Landroidx/lifecycle/OooOo0O$OooO0O0;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/zG;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_1
    if-eqz v3, :cond_2

    .line 81
    .line 82
    if-eqz v2, :cond_2

    .line 83
    .line 84
    invoke-static {p2}, Landroidx/lifecycle/OooOOoo;->OooO00o(Lcom/ninja/engine/oO0o0o0;)Landroidx/lifecycle/OooOOo;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    const/4 v3, 0x2

    .line 89
    new-array v3, v3, [Ljava/lang/Object;

    .line 90
    .line 91
    aput-object v2, v3, v1

    .line 92
    .line 93
    aput-object p2, v3, v0

    .line 94
    .line 95
    invoke-static {p1, v4, v3}, Lcom/ninja/engine/ko;->OooO0Oo(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lcom/ninja/engine/zG;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    goto :goto_2

    .line 100
    :cond_2
    invoke-static {p2}, Landroidx/lifecycle/OooOOoo;->OooO00o(Lcom/ninja/engine/oO0o0o0;)Landroidx/lifecycle/OooOOo;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    new-array v0, v0, [Ljava/lang/Object;

    .line 105
    .line 106
    aput-object p2, v0, v1

    .line 107
    .line 108
    invoke-static {p1, v4, v0}, Lcom/ninja/engine/ko;->OooO0Oo(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lcom/ninja/engine/zG;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    iget-object p2, p0, Landroidx/lifecycle/OooOo00;->OooO0o0:Landroidx/lifecycle/OooO0oo;

    .line 114
    .line 115
    if-eqz p2, :cond_4

    .line 116
    .line 117
    invoke-virtual {p0, v2, p1}, Landroidx/lifecycle/OooOo00;->OooO0Oo(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    :goto_2
    return-object p1

    .line 122
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 123
    .line 124
    const-string p2, "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."

    .line 125
    .line 126
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p1

    .line 130
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 131
    .line 132
    const-string p2, "VIEW_MODEL_KEY must always be provided by ViewModelProvider"

    .line 133
    .line 134
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p1
.end method

.method public OooO0OO(Lcom/ninja/engine/zG;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/zG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/lifecycle/OooOo00;->OooO0o0:Landroidx/lifecycle/OooO0oo;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/lifecycle/OooOo00;->OooO0o:Landroidx/savedstate/OooO00o;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Landroidx/lifecycle/OooOo00;->OooO0o0:Landroidx/lifecycle/OooO0oo;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v0, v1}, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO00o(Lcom/ninja/engine/zG;Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final OooO0Oo(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/zG;
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "key"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "modelClass"

    .line 9
    .line 10
    invoke-static {p2, v2}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Landroidx/lifecycle/OooOo00;->OooO0o0:Landroidx/lifecycle/OooO0oo;

    .line 14
    .line 15
    if-eqz v2, :cond_4

    .line 16
    .line 17
    const-class v3, Lcom/ninja/engine/o000oooO;

    .line 18
    .line 19
    invoke-virtual {v3, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    iget-object v4, p0, Landroidx/lifecycle/OooOo00;->OooO0O0:Landroid/app/Application;

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-static {}, Lcom/ninja/engine/ko;->OooO00o()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    :goto_0
    invoke-static {p2, v4}, Lcom/ninja/engine/ko;->OooO0OO(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    invoke-static {}, Lcom/ninja/engine/ko;->OooO0O0()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    if-nez v4, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Landroidx/lifecycle/OooOo00;->OooO0O0:Landroid/app/Application;

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, Landroidx/lifecycle/OooOo00;->OooO0OO:Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 50
    .line 51
    invoke-interface {p1, p2}, Landroidx/lifecycle/OooOo0O$OooO0O0;->OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    sget-object p1, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0O0:Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;

    .line 57
    .line 58
    invoke-virtual {p1}, Landroidx/lifecycle/OooOo0O$OooO0OO$OooO00o;->OooO00o()Landroidx/lifecycle/OooOo0O$OooO0OO;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1, p2}, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :goto_2
    return-object p1

    .line 67
    :cond_2
    iget-object v5, p0, Landroidx/lifecycle/OooOo00;->OooO0o:Landroidx/savedstate/OooO00o;

    .line 68
    .line 69
    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v6, p0, Landroidx/lifecycle/OooOo00;->OooO0Oo:Landroid/os/Bundle;

    .line 73
    .line 74
    invoke-static {v5, v2, p1, v6}, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO0O0(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandleController;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz v3, :cond_3

    .line 79
    .line 80
    iget-object v2, p0, Landroidx/lifecycle/OooOo00;->OooO0O0:Landroid/app/Application;

    .line 81
    .line 82
    if-eqz v2, :cond_3

    .line 83
    .line 84
    invoke-static {v2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Landroidx/lifecycle/SavedStateHandleController;->OooO0o()Landroidx/lifecycle/OooOOo;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    const/4 v5, 0x2

    .line 92
    new-array v5, v5, [Ljava/lang/Object;

    .line 93
    .line 94
    aput-object v2, v5, v1

    .line 95
    .line 96
    aput-object v3, v5, v0

    .line 97
    .line 98
    invoke-static {p2, v4, v5}, Lcom/ninja/engine/ko;->OooO0Oo(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lcom/ninja/engine/zG;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    goto :goto_3

    .line 103
    :cond_3
    invoke-virtual {p1}, Landroidx/lifecycle/SavedStateHandleController;->OooO0o()Landroidx/lifecycle/OooOOo;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    new-array v0, v0, [Ljava/lang/Object;

    .line 108
    .line 109
    aput-object v2, v0, v1

    .line 110
    .line 111
    invoke-static {p2, v4, v0}, Lcom/ninja/engine/ko;->OooO0Oo(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lcom/ninja/engine/zG;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    :goto_3
    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    .line 116
    .line 117
    invoke-virtual {p2, v0, p1}, Lcom/ninja/engine/zG;->OooO0o(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    return-object p2

    .line 121
    :cond_4
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 122
    .line 123
    const-string p2, "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."

    .line 124
    .line 125
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p1
.end method
