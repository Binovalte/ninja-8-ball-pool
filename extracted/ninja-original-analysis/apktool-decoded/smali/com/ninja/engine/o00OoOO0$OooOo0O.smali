.class public final Lcom/ninja/engine/o00OoOO0$OooOo0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooOo0O"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o00OoOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OoOO0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 4
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00O()Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget-object v3, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    move-object p1, v0

    .line 16
    :cond_1
    invoke-virtual {v3, p1}, Lcom/ninja/engine/o00OoOO0;->o00000(Landroid/view/Menu;)Lcom/ninja/engine/o00OoOO0$OooOo0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_3

    .line 21
    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    iget-object p2, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 25
    .line 26
    iget v2, p1, Lcom/ninja/engine/o00OoOO0$OooOo0;->OooO00o:I

    .line 27
    .line 28
    invoke-virtual {p2, v2, p1, v0}, Lcom/ninja/engine/o00OoOO0;->o00oO0O(ILcom/ninja/engine/o00OoOO0$OooOo0;Landroid/view/Menu;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 32
    .line 33
    invoke-virtual {p2, p1, v1}, Lcom/ninja/engine/o00OoOO0;->o0OOO0o(Lcom/ninja/engine/o00OoOO0$OooOo0;Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 38
    .line 39
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o00OoOO0;->o0OOO0o(Lcom/ninja/engine/o00OoOO0$OooOo0;Z)V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_1
    return-void
.end method

.method public OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z
    .locals 2
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00O()Landroidx/appcompat/view/menu/OooO0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 8
    .line 9
    iget-boolean v1, v0, Lcom/ninja/engine/o00OoOO0;->ooOO:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->o0000oo()Landroid/view/Window$Callback;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/ninja/engine/o00OoOO0$OooOo0O;->OooOOoo:Lcom/ninja/engine/o00OoOO0;

    .line 20
    .line 21
    iget-boolean v1, v1, Lcom/ninja/engine/o00OoOO0;->o0ooOoO:Z

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const/16 v1, 0x6c

    .line 26
    .line 27
    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    const/4 p1, 0x1

    .line 31
    return p1
.end method
