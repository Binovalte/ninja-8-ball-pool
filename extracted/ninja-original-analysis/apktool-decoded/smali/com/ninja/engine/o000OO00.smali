.class public abstract Lcom/ninja/engine/o000OO00;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o000OO00$OooO0O0;,
        Lcom/ninja/engine/o000OO00$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0Oo:Ljava/lang/String; = "ActionProvider(support)"


# instance fields
.field public final OooO00o:Landroid/content/Context;

.field public OooO0O0:Lcom/ninja/engine/o000OO00$OooO00o;

.field public OooO0OO:Lcom/ninja/engine/o000OO00$OooO0O0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o000OO00;->OooO00o:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO0OO:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/o000OO00;->OooO0oo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO0OO:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/o000OO00;->OooO0OO()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0, v1}, Lcom/ninja/engine/o000OO00$OooO0O0;->onActionProviderVisibilityChanged(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public OooO00o()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public abstract OooO0Oo()Landroid/view/View;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooO0o0(Landroid/view/MenuItem;)Landroid/view/View;
    .locals 0
    .param p1    # Landroid/view/MenuItem;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o000OO00;->OooO0Oo()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0oO(Landroid/view/SubMenu;)V
    .locals 0
    .param p1    # Landroid/view/SubMenu;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOO0()V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO0OO:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO0O0:Lcom/ninja/engine/o000OO00$OooO00o;

    .line 5
    .line 6
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/o000OO00$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o000OO00$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o000OO00;->OooO0O0:Lcom/ninja/engine/o000OO00$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public OooOO0o(Lcom/ninja/engine/o000OO00$OooO0O0;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o000OO00$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO0OO:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this "

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, " instance while it is still in use somewhere else?"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/o000OO00;->OooO0OO:Lcom/ninja/engine/o000OO00$OooO0O0;

    .line 34
    .line 35
    return-void
.end method

.method public OooOOO0(Z)V
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000OO00;->OooO0O0:Lcom/ninja/engine/o000OO00$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/ninja/engine/o000OO00$OooO00o;->OooO00o(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
