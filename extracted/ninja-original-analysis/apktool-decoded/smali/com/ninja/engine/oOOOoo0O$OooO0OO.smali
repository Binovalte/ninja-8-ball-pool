.class public Lcom/ninja/engine/oOOOoo0O$OooO0OO;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOOOoo0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO0Oo:Landroid/graphics/Rect;

.field public final synthetic OooO0o0:Lcom/ninja/engine/oOOOoo0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOoo0O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooO0o0:Lcom/ninja/engine/oOOOoo0O;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooO0Oo:Landroid/graphics/Rect;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public OooO(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oOOOoo0O;->o0ooOO0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {p2}, Lcom/ninja/engine/oOOOoo0O;->OooOoOO(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/OoooOOo;->OooO(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public OooO00o(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x20

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooO0o0:Lcom/ninja/engine/oOOOoo0O;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/ninja/engine/oOOOoo0O;->OooOOOo()Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooO0o0:Lcom/ninja/engine/oOOOoo0O;

    .line 22
    .line 23
    invoke-virtual {v0, p2}, Lcom/ninja/engine/oOOOoo0O;->OooOo00(Landroid/view/View;)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iget-object v0, p0, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooO0o0:Lcom/ninja/engine/oOOOoo0O;

    .line 28
    .line 29
    invoke-virtual {v0, p2}, Lcom/ninja/engine/oOOOoo0O;->OooOOoo(I)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    const/4 p1, 0x1

    .line 39
    return p1

    .line 40
    :cond_1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO00o(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1
.end method

.method public OooO0o(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0o(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    const-string p1, "androidx.drawerlayout.widget.DrawerLayout"

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oOOOoo0O;->o0ooOO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p2}, Lcom/ninja/engine/o0000OOO;->o0000O00(Lcom/ninja/engine/o0000OOO;)Lcom/ninja/engine/o0000OOO;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-super {p0, p1, v0}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000o0OO(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lcom/ninja/engine/jG;->o00Ooo(Landroid/view/View;)Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    instance-of v2, v1, Landroid/view/View;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v1, Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {p2, v1}, Lcom/ninja/engine/o0000OOO;->o000OoOo(Landroid/view/View;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0, p2, v0}, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooOOOO(Lcom/ninja/engine/o0000OOO;Lcom/ninja/engine/o0000OOO;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/ninja/engine/o0000OOO;->o0000O0()V

    .line 36
    .line 37
    .line 38
    check-cast p1, Landroid/view/ViewGroup;

    .line 39
    .line 40
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooOOO(Lcom/ninja/engine/o0000OOO;Landroid/view/ViewGroup;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    const-string p1, "androidx.drawerlayout.widget.DrawerLayout"

    .line 44
    .line 45
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000oOO(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000O0(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000O0Oo(Z)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lcom/ninja/engine/o0000OOO$OooO00o;->OooO0o:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000OO(Lcom/ninja/engine/o0000OOO$OooO00o;)Z

    .line 58
    .line 59
    .line 60
    sget-object p1, Lcom/ninja/engine/o0000OOO$OooO00o;->OooO0oO:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 61
    .line 62
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000OO(Lcom/ninja/engine/o0000OOO$OooO00o;)Z

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final OooOOO(Lcom/ninja/engine/o0000OOO;Landroid/view/ViewGroup;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2}, Lcom/ninja/engine/oOOOoo0O;->OooOoOO(Landroid/view/View;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Lcom/ninja/engine/o0000OOO;->OooO0OO(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return-void
.end method

.method public final OooOOOO(Lcom/ninja/engine/o0000OOO;Lcom/ninja/engine/o0000OOO;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOoo0O$OooO0OO;->OooO0Oo:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lcom/ninja/engine/o0000OOO;->OooOo00(Landroid/graphics/Rect;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o0000o0(Landroid/graphics/Rect;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->o0000Ooo()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000ooo0(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->OoooO0O()Ljava/lang/CharSequence;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000Oo(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->OooOoO0()Ljava/lang/CharSequence;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o0000oOO(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->OooOooO()Ljava/lang/CharSequence;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000O000(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->o0OOO0o()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000O00(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->o0OO00O()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000O0Oo(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->o00o0O()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o0000OOo(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->o00000O()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0000OOO;->o000o0O0(Z)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/ninja/engine/o0000OOO;->OooOOOo()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0000OOO;->OooO00o(I)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
