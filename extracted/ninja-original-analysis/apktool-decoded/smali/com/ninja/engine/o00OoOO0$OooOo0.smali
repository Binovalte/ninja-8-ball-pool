.class public final Lcom/ninja/engine/o00OoOO0$OooOo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooOo0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;
    }
.end annotation


# instance fields
.field public OooO:Landroid/view/View;

.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:Landroid/view/ViewGroup;

.field public OooO0oo:Landroid/view/View;

.field public OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

.field public OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

.field public OooOO0o:Landroid/content/Context;

.field public OooOOO:Z

.field public OooOOO0:Z

.field public OooOOOO:Z

.field public OooOOOo:Z

.field public OooOOo:Z

.field public OooOOo0:Z

.field public OooOOoo:Z

.field public OooOo0:Landroid/os/Bundle;

.field public OooOo00:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO00o:I

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOOo0:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOo00:Landroid/os/Bundle;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o0;->o000oOoO(Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOo00:Landroid/os/Bundle;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OoooO(Landroidx/appcompat/view/menu/OooOO0;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 12
    .line 13
    return-void
.end method

.method public OooO0OO(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)Landroidx/appcompat/view/menu/OooOO0O;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Landroidx/appcompat/view/menu/OooO0OO;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0o:Landroid/content/Context;

    .line 14
    .line 15
    sget v2, Lcom/ninja/engine/yj$OooOO0;->OooOOo0:I

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Landroidx/appcompat/view/menu/OooO0OO;-><init>(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/OooO0OO;->OooO0oo(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0O0(Landroidx/appcompat/view/menu/OooOO0;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO0oO:Landroid/view/ViewGroup;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroidx/appcompat/view/menu/OooO0OO;->OooOOO0(Landroid/view/ViewGroup;)Landroidx/appcompat/view/menu/OooOO0O;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public OooO0Oo()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO0oo:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO:Landroid/view/View;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0OO;->OooO00o()Landroid/widget/ListAdapter;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Landroid/widget/Adapter;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    :cond_2
    return v1
.end method

.method public OooO0o()Landroid/os/Parcelable;
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO00o:I

    .line 7
    .line 8
    iput v1, v0, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;->OooOOoo:I

    .line 9
    .line 10
    iget-boolean v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOOOO:Z

    .line 11
    .line 12
    iput-boolean v1, v0, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;->OooOo00:Z

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, v0, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;->OooOo0:Landroid/os/Bundle;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OoooOOo(Landroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-object v0
.end method

.method public OooO0o0(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;

    .line 2
    .line 3
    iget v0, p1, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;->OooOOoo:I

    .line 4
    .line 5
    iput v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO00o:I

    .line 6
    .line 7
    iget-boolean v0, p1, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;->OooOo00:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOOoo:Z

    .line 10
    .line 11
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOo0$OooO00o;->OooOo0:Landroid/os/Bundle;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOo00:Landroid/os/Bundle;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO0oo:Landroid/view/View;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO0oO:Landroid/view/ViewGroup;

    .line 19
    .line 20
    return-void
.end method

.method public OooO0oO(Landroidx/appcompat/view/menu/OooO0o0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OoooO(Landroidx/appcompat/view/menu/OooOO0;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0O:Landroidx/appcompat/view/menu/OooO0OO;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0O0(Landroidx/appcompat/view/menu/OooOO0;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    return-void
.end method

.method public OooO0oo(Landroid/content/Context;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 19
    .line 20
    .line 21
    sget v2, Lcom/ninja/engine/yj$OooO0O0;->OooO0OO:I

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 25
    .line 26
    .line 27
    iget v2, v0, Landroid/util/TypedValue;->resourceId:I

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    sget v2, Lcom/ninja/engine/yj$OooO0O0;->o00O000:I

    .line 35
    .line 36
    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 37
    .line 38
    .line 39
    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v1, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    sget v0, Lcom/ninja/engine/yj$OooOO0o;->o00Oo00o:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :goto_1
    new-instance v0, Lcom/ninja/engine/oOo00OOo;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v0, p1, v2}, Lcom/ninja/engine/oOo00OOo;-><init>(Landroid/content/Context;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, v1}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooOO0o:Landroid/content/Context;

    .line 64
    .line 65
    sget-object p1, Lcom/ninja/engine/yj$OooOOO0;->o0000oO:[I

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->oOO00O:I

    .line 72
    .line 73
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO0O0:I

    .line 78
    .line 79
    sget v0, Lcom/ninja/engine/yj$OooOOO0;->o0000O0O:I

    .line 80
    .line 81
    invoke-virtual {p1, v0, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iput v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO0o:I

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 88
    .line 89
    .line 90
    return-void
.end method
