.class public Lcom/ninja/engine/JI$OooO00o;
.super Lcom/ninja/engine/VG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/JI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/JI;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/JI;)V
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
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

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
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    iget-boolean v0, p1, Lcom/ninja/engine/JI;->OooOoo:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOOOo:Landroid/view/View;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 25
    .line 26
    const/16 v0, 0x8

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContainer;->setTransitioning(Z)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput-object v0, p1, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/ninja/engine/JI;->o00000O0()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO00o;->OooO00o:Lcom/ninja/engine/JI;

    .line 48
    .line 49
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOO0o:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method
