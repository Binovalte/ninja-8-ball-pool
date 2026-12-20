.class public Lcom/ninja/engine/o00OoOO0$OooOO0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o000O$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooOO0O"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/o000O$OooO00o;

.field public final synthetic OooO0O0:Lcom/ninja/engine/o00OoOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OoOO0;Lcom/ninja/engine/o000O$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO00o:Lcom/ninja/engine/o000O$OooO00o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO00o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/o000O$OooO00o;->OooO00o(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0O0(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o00OoOO0;->Oooooo0:Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO00o:Lcom/ninja/engine/o000O$OooO00o;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/o000O$OooO00o;->OooO0O0(Lcom/ninja/engine/o000O;Landroid/view/Menu;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public OooO0OO(Lcom/ninja/engine/o000O;Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO00o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/o000O$OooO00o;->OooO0OO(Lcom/ninja/engine/o000O;Landroid/view/MenuItem;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0Oo(Lcom/ninja/engine/o000O;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO00o:Lcom/ninja/engine/o000O$OooO00o;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/o000O$OooO00o;->OooO0Oo(Lcom/ninja/engine/o000O;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/ninja/engine/o00OoOO0;->Ooooo00:Landroid/widget/PopupWindow;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OoooO00:Landroid/view/Window;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 19
    .line 20
    iget-object v0, v0, Lcom/ninja/engine/o00OoOO0;->Ooooo0o:Ljava/lang/Runnable;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 26
    .line 27
    iget-object v0, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoo:Landroidx/appcompat/widget/ActionBarContextView;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/ninja/engine/o00OoOO0;->o000000()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 35
    .line 36
    iget-object v0, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoo:Landroidx/appcompat/widget/ActionBarContextView;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/ninja/engine/jG;->OooO0oO(Landroid/view/View;)Lcom/ninja/engine/SG;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {v0, v1}, Lcom/ninja/engine/SG;->OooO0O0(F)Lcom/ninja/engine/SG;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p1, Lcom/ninja/engine/o00OoOO0;->OooooO0:Lcom/ninja/engine/SG;

    .line 48
    .line 49
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OooooO0:Lcom/ninja/engine/SG;

    .line 52
    .line 53
    new-instance v0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;

    .line 54
    .line 55
    invoke-direct {v0, p0}, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;-><init>(Lcom/ninja/engine/o00OoOO0$OooOO0O;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Lcom/ninja/engine/SG;->OooOo0(Lcom/ninja/engine/UG;)Lcom/ninja/engine/SG;

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 62
    .line 63
    iget-object v0, p1, Lcom/ninja/engine/o00OoOO0;->OoooO0O:Lcom/ninja/engine/o00Oo00;

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoO:Lcom/ninja/engine/o000O;

    .line 68
    .line 69
    invoke-interface {v0, p1}, Lcom/ninja/engine/o00Oo00;->OooOOOo(Lcom/ninja/engine/o000O;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    iput-object v0, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoO:Lcom/ninja/engine/o000O;

    .line 76
    .line 77
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->Oooooo0:Landroid/view/ViewGroup;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/ninja/engine/o00OoOO0;->o000O0Oo()V

    .line 85
    .line 86
    .line 87
    return-void
.end method
