.class public final Lcom/ninja/engine/Yz;
.super Lcom/ninja/engine/o0OO0o0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Yz$OooO00o;
    }
.end annotation


# instance fields
.field public o00O0O:Lcom/ninja/engine/Yz$OooO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public ooOO:Ljava/lang/Integer;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/o0OO0o0o;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/Zz;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Zz;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "button"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/Zz;->OooO0Oo()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_3

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->getButtons()Ljava/util/ArrayList;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    .line 27
    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lcom/ninja/engine/ooooo0;->Oooo0o0()V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/ninja/engine/Zz;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/ninja/engine/Zz;->OooO0o()V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->getButtons()Ljava/util/ArrayList;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/ninja/engine/Zz;->OooO0O0()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->OooOoo0()V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/ninja/engine/Yz;->o00O0O:Lcom/ninja/engine/Yz$OooO00o;

    .line 67
    .line 68
    if-eqz p1, :cond_3

    .line 69
    .line 70
    iget-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    .line 71
    .line 72
    if-nez v0, :cond_2

    .line 73
    .line 74
    invoke-static {}, Lcom/ninja/engine/ooooo0;->Oooo0o0()V

    .line 75
    .line 76
    .line 77
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-interface {p1, v0}, Lcom/ninja/engine/Yz$OooO00o;->OooO00o(I)V

    .line 82
    .line 83
    .line 84
    :cond_3
    return-void
.end method

.method public OooOoo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->getButtons()Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/ninja/engine/ooooo0;->Oooo0o0()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/ninja/engine/Zz;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/ninja/engine/Zz;->OooO0O0()V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->OooOoo0()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final getCheckedPosition()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    :goto_0
    return v0
.end method

.method public final getCheckedPosition()Ljava/lang/Integer;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getOnChangeListener()Lcom/ninja/engine/Yz$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Yz;->o00O0O:Lcom/ninja/engine/Yz$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setCheckedPosition(I)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->getButtons()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/o0oooOo0;->o00oooOo(Ljava/lang/Iterable;)Ljava/lang/Iterable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/ooOo0Oo;

    invoke-virtual {v1}, Lcom/ninja/engine/ooOo0Oo;->OooO00o()I

    move-result v2

    invoke-virtual {v1}, Lcom/ninja/engine/ooOo0Oo;->OooO0O0()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/Zz;

    if-ne p1, v2, :cond_0

    invoke-virtual {v1}, Lcom/ninja/engine/Zz;->OooO0O0()V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/ninja/engine/Zz;->OooO0o()V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0o0o;->OooOoo0()V

    return-void
.end method

.method public final setCheckedPosition(Ljava/lang/Integer;)V
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 2
    iput-object p1, p0, Lcom/ninja/engine/Yz;->ooOO:Ljava/lang/Integer;

    return-void
.end method

.method public final setOnChangeListener(Lcom/ninja/engine/Yz$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Yz$OooO00o;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Yz;->o00O0O:Lcom/ninja/engine/Yz$OooO00o;

    .line 2
    .line 3
    return-void
.end method
