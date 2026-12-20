.class public abstract Lcom/ninja/engine/oo0O0O0;
.super Lcom/ninja/engine/fd;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final OooOO0:Ljava/lang/String; = "FragmentPagerAdapter"

.field public static final OooOO0O:Z = false

.field public static final OooOO0o:I = 0x0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooOOO0:I = 0x1


# instance fields
.field public OooO:Z

.field public final OooO0o:I

.field public final OooO0o0:Landroidx/fragment/app/FragmentManager;

.field public OooO0oO:Landroidx/fragment/app/OooOO0;

.field public OooO0oo:Landroidx/fragment/app/Fragment;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/FragmentManager;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oo0O0O0;-><init>(Landroidx/fragment/app/FragmentManager;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentManager;I)V
    .locals 1
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/fd;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    iput-object v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    iput-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o0:Landroidx/fragment/app/FragmentManager;

    iput p2, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o:I

    return-void
.end method

.method public static OooOo(IJ)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android:switcher:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p0, ":"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method


# virtual methods
.method public OooO0O0(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 0
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p3, Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o0:Landroidx/fragment/app/FragmentManager;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 16
    .line 17
    invoke-virtual {p1, p3}, Landroidx/fragment/app/OooOO0;->OooOo0O(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 21
    .line 22
    invoke-virtual {p3, p1}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    iput-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public OooO0Oo(Landroid/view/ViewGroup;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    :try_start_0
    iput-boolean v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO:Z

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0;->OooOo00()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    iput-boolean v1, p0, Lcom/ninja/engine/oo0O0O0;->OooO:Z

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    iput-boolean v1, p0, Lcom/ninja/engine/oo0O0O0;->OooO:Z

    .line 21
    .line 22
    throw p1

    .line 23
    :cond_0
    :goto_0
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public OooOO0(Landroid/view/ViewGroup;I)Ljava/lang/Object;
    .locals 4
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o0:Landroidx/fragment/app/FragmentManager;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oo0O0O0;->OooOo0o(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {v2, v0, v1}, Lcom/ninja/engine/oo0O0O0;->OooOo(IJ)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o0:Landroidx/fragment/app/FragmentManager;

    .line 26
    .line 27
    invoke-virtual {v3, v2}, Landroidx/fragment/app/FragmentManager;->o00oO0o(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Landroidx/fragment/app/OooOO0;->OooOOOo(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oo0O0O0;->OooOo0O(I)Landroidx/fragment/app/Fragment;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object p2, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/oo0O0O0;->OooOo(IJ)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p2, v3, v2, p1}, Landroidx/fragment/app/OooOO0;->OooO0oO(ILandroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/OooOO0;

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 61
    .line 62
    if-eq v2, p1, :cond_3

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    invoke-virtual {v2, p1}, Landroidx/fragment/app/Fragment;->o000oo00(Z)V

    .line 66
    .line 67
    .line 68
    iget p2, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o:I

    .line 69
    .line 70
    const/4 v0, 0x1

    .line 71
    if-ne p2, v0, :cond_2

    .line 72
    .line 73
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 74
    .line 75
    sget-object p2, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 76
    .line 77
    invoke-virtual {p1, v2, p2}, Landroidx/fragment/app/OooOO0;->Oooo0oo(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/fragment/app/OooOO0;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    invoke-virtual {v2, p1}, Landroidx/fragment/app/Fragment;->o000oooo(Z)V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_1
    return-object v2
.end method

.method public OooOO0O(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p2, Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->Oooooo()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-ne p2, p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public OooOOO(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V
    .locals 0
    .param p1    # Landroid/os/Parcelable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/ClassLoader;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOOOO()Landroid/os/Parcelable;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooOOo0(Landroid/view/ViewGroup;ILjava/lang/Object;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p3, Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 4
    .line 5
    if-eq p3, p1, :cond_5

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->o000oo00(Z)V

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o:I

    .line 15
    .line 16
    if-ne p1, p2, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o0:Landroidx/fragment/app/FragmentManager;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 29
    .line 30
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 33
    .line 34
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/OooOO0;->Oooo0oo(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/fragment/app/OooOO0;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->o000oooo(Z)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    invoke-virtual {p3, p2}, Landroidx/fragment/app/Fragment;->o000oo00(Z)V

    .line 46
    .line 47
    .line 48
    iget p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o:I

    .line 49
    .line 50
    if-ne p1, p2, :cond_4

    .line 51
    .line 52
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 53
    .line 54
    if-nez p1, :cond_3

    .line 55
    .line 56
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0o0:Landroidx/fragment/app/FragmentManager;

    .line 57
    .line 58
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 63
    .line 64
    :cond_3
    iget-object p1, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oO:Landroidx/fragment/app/OooOO0;

    .line 65
    .line 66
    sget-object p2, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 67
    .line 68
    invoke-virtual {p1, p3, p2}, Landroidx/fragment/app/OooOO0;->Oooo0oo(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/OooO0oo$OooO0O0;)Landroidx/fragment/app/OooOO0;

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    invoke-virtual {p3, p2}, Landroidx/fragment/app/Fragment;->o000oooo(Z)V

    .line 73
    .line 74
    .line 75
    :goto_1
    iput-object p3, p0, Lcom/ninja/engine/oo0O0O0;->OooO0oo:Landroidx/fragment/app/Fragment;

    .line 76
    .line 77
    :cond_5
    return-void
.end method

.method public OooOo00(Landroid/view/ViewGroup;)V
    .locals 2
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, -0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "ViewPager with adapter "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, " requires a view id"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method public abstract OooOo0O(I)Landroidx/fragment/app/Fragment;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end method

.method public OooOo0o(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method
