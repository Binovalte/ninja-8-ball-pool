.class public final Lcom/ninja/engine/oo0O0Oo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0O0Oo0$OooO00o;,
        Lcom/ninja/engine/oo0O0Oo0$OooO0O0;,
        Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/oo0O0Oo0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Ljava/lang/String; = "FragmentStrictMode"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static OooO0OO:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0O0Oo0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0O0Oo0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 7
    .line 8
    sget-object v0, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0o0:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 9
    .line 10
    sput-object v0, Lcom/ninja/engine/oo0O0Oo0;->OooO0OO:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 11
    .line 12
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

.method public static final OooO(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V
    .locals 4
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "previousFragmentId"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/oo0O0O;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo0O0O;-><init>(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 30
    .line 31
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p1, v1, p0, v2}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    return-void
.end method

.method public static synthetic OooO0O0(Ljava/lang/String;Lcom/ninja/engine/IH;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oO(Ljava/lang/String;Lcom/ninja/engine/IH;)V

    return-void
.end method

.method public static final OooO0o(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V
    .locals 1

    .line 1
    const-string v0, "$policy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$violation"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0O0()Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0, p1}, Lcom/ninja/engine/oo0O0Oo0$OooO0O0;->OooO00o(Lcom/ninja/engine/IH;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final OooO0oO(Ljava/lang/String;Lcom/ninja/engine/IH;)V
    .locals 2

    .line 1
    const-string v0, "$violation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "Policy violation with PENALTY_DEATH in "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public static final OooOO0(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V
    .locals 4
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oo0O0Ooo;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo0O0Ooo;-><init>(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V

    .line 9
    .line 10
    .line 11
    sget-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0O:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 25
    .line 26
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {p1, v1, p0, v2}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static final OooOO0O(Landroidx/fragment/app/Fragment;)V
    .locals 5
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oo0OooO;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0OooO;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v4, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0o:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 25
    .line 26
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v2, p0, v3}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1, v2, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static final OooOO0o(Landroidx/fragment/app/Fragment;)V
    .locals 5
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oo0OooOO;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0OooOO;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v4, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 25
    .line 26
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v2, p0, v3}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1, v2, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static final OooOOO0(Landroidx/fragment/app/Fragment;)V
    .locals 5
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oo0OooOo;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0OooOo;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v4, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 25
    .line 26
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v2, p0, v3}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1, v2, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static final OooOOOO(Landroidx/fragment/app/Fragment;)V
    .locals 5
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/rq;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/rq;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    sget-object v4, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo0o:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 25
    .line 26
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v1, v2, p0, v3}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1, v2, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public static final OooOOOo(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V
    .locals 3
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "violatingFragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetFragment"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/sq;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/sq;-><init>(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object v2, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 30
    .line 31
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1, p2, p0, v1}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public static final OooOOo(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V
    .locals 4
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "container"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/mK;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/mK;-><init>(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOoO:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 30
    .line 31
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p1, v1, p0, v2}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public static final OooOOo0(Landroidx/fragment/app/Fragment;Z)V
    .locals 4
    .param p0    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/tq;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/tq;-><init>(Landroidx/fragment/app/Fragment;Z)V

    .line 9
    .line 10
    .line 11
    sget-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO00o:Lcom/ninja/engine/oo0O0Oo0;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 25
    .line 26
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {p1, v1, p0, v2}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 45
    .line 46
    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method


# virtual methods
.method public final OooO0OO()Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0O0Oo0;->OooO0OO:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
    .locals 2

    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->Oooo0o()Landroidx/fragment/app/FragmentManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "declaringFragment.parentFragmentManager"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o0000()Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->o0000()Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->Oooo0o0()Landroidx/fragment/app/Fragment;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO0OO:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 38
    .line 39
    return-object p1
.end method

.method public final OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/IH;->OooO00o()Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sget-object v3, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOOoo:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 18
    .line 19
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "Policy violation in "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0O0()Lcom/ninja/engine/oo0O0Oo0$OooO0O0;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    new-instance v2, Lcom/ninja/engine/oo0O0OOO;

    .line 45
    .line 46
    invoke-direct {v2, p1, p2}, Lcom/ninja/engine/oo0O0OOO;-><init>(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/oo0O0Oo0;->OooOOoo(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO00o()Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v2, Lcom/ninja/engine/oo0O0Oo0$OooO00o;->OooOo00:Lcom/ninja/engine/oo0O0Oo0$OooO00o;

    .line 57
    .line 58
    invoke-interface {p1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_2

    .line 63
    .line 64
    new-instance p1, Lcom/ninja/engine/oo0O0OOo;

    .line 65
    .line 66
    invoke-direct {p1, v1, p2}, Lcom/ninja/engine/oo0O0OOo;-><init>(Ljava/lang/String;Lcom/ninja/engine/IH;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/oo0O0Oo0;->OooOOoo(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    return-void
.end method

.method public final OooO0oo(Lcom/ninja/engine/IH;)V
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "StrictMode violation in "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/ninja/engine/IH;->OooO00o()Landroidx/fragment/app/Fragment;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final OooOOO(Lcom/ninja/engine/IH;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/IH;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    const-string v0, "violation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0O0Oo0;->OooO0oo(Lcom/ninja/engine/IH;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/IH;->OooO00o()Landroidx/fragment/app/Fragment;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oo0O0Oo0;->OooO0Oo(Landroidx/fragment/app/Fragment;)Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/oo0O0Oo0;->OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/oo0O0Oo0;->OooO0o0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Lcom/ninja/engine/IH;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final OooOOoo(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->Oooo0o()Landroidx/fragment/app/FragmentManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->o00000OO()Lcom/ninja/engine/oo0O000o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O000o;->OooOOO()Landroid/os/Handler;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v0, "fragment.parentFragmentManager.host.handler"

    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    :cond_0
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public final OooOo0(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;Ljava/lang/Class;Ljava/lang/Class;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0O0Oo0$OooO0OO;",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/fragment/app/Fragment;",
            ">;",
            "Ljava/lang/Class<",
            "+",
            "Lcom/ninja/engine/IH;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oo0O0Oo0$OooO0OO;->OooO0OO()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/util/Set;

    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return p2

    .line 19
    :cond_0
    invoke-virtual {p3}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-class v1, Lcom/ninja/engine/IH;

    .line 24
    .line 25
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p3}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/ninja/engine/o0oooOo0;->o000o00o(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    return p1

    .line 43
    :cond_1
    invoke-interface {p1, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    xor-int/2addr p1, p2

    .line 48
    return p1
.end method

.method public final OooOo00(Lcom/ninja/engine/oo0O0Oo0$OooO0OO;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0O0Oo0$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sput-object p1, Lcom/ninja/engine/oo0O0Oo0;->OooO0OO:Lcom/ninja/engine/oo0O0Oo0$OooO0OO;

    .line 7
    .line 8
    return-void
.end method
