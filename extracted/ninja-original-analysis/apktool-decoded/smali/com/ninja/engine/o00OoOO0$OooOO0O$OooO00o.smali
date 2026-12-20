.class public Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;
.super Lcom/ninja/engine/VG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0Oo(Lcom/ninja/engine/o000O;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OoOO0$OooOO0O;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/VG;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoo:Landroidx/appcompat/widget/ActionBarContextView;

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 15
    .line 16
    iget-object v0, p1, Lcom/ninja/engine/o00OoOO0;->Ooooo00:Landroid/widget/PopupWindow;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoo:Landroidx/appcompat/widget/ActionBarContextView;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    instance-of p1, p1, Landroid/view/View;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 35
    .line 36
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoo:Landroidx/appcompat/widget/ActionBarContextView;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroid/view/View;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 52
    .line 53
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OoooOoo:Landroidx/appcompat/widget/ActionBarContextView;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroidx/appcompat/widget/ActionBarContextView;->OooOo00()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 59
    .line 60
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 61
    .line 62
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->OooooO0:Lcom/ninja/engine/SG;

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-virtual {p1, v0}, Lcom/ninja/engine/SG;->OooOo0(Lcom/ninja/engine/UG;)Lcom/ninja/engine/SG;

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOO0O$OooO00o;->OooO00o:Lcom/ninja/engine/o00OoOO0$OooOO0O;

    .line 69
    .line 70
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0$OooOO0O;->OooO0O0:Lcom/ninja/engine/o00OoOO0;

    .line 71
    .line 72
    iput-object v0, p1, Lcom/ninja/engine/o00OoOO0;->OooooO0:Lcom/ninja/engine/SG;

    .line 73
    .line 74
    iget-object p1, p1, Lcom/ninja/engine/o00OoOO0;->Oooooo0:Landroid/view/ViewGroup;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
