.class public Landroidx/appcompat/widget/OooO00o$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/view/menu/OooOO0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/widget/OooO00o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO00o$OooO0o;->OooOOoo:Landroidx/appcompat/widget/OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V
    .locals 2
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Landroidx/appcompat/view/menu/OooOOO0;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroidx/appcompat/view/menu/OooO0o0;->Oooo00O()Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/OooO0o0;->OooO0o(Z)V

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o;->OooOOoo:Landroidx/appcompat/widget/OooO00o;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO00o;->OooOOo0()Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0O0(Landroidx/appcompat/view/menu/OooO0o0;Z)V

    :cond_1
    return-void
.end method

.method public OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z
    .locals 3
    .param p1    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o;->OooOOoo:Landroidx/appcompat/widget/OooO00o;

    invoke-static {v0}, Landroidx/appcompat/widget/OooO00o;->OooOo(Landroidx/appcompat/widget/OooO00o;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    const/4 v1, 0x0

    if-ne p1, v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o;->OooOOoo:Landroidx/appcompat/widget/OooO00o;

    move-object v2, p1

    check-cast v2, Landroidx/appcompat/view/menu/OooOOO0;

    invoke-virtual {v2}, Landroidx/appcompat/view/menu/OooOOO0;->getItem()Landroid/view/MenuItem;

    move-result-object v2

    invoke-interface {v2}, Landroid/view/MenuItem;->getItemId()I

    move-result v2

    iput v2, v0, Landroidx/appcompat/widget/OooO00o;->o000oOoO:I

    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o;->OooOOoo:Landroidx/appcompat/widget/OooO00o;

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO00o;->OooOOo0()Landroidx/appcompat/view/menu/OooOO0$OooO00o;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Landroidx/appcompat/view/menu/OooOO0$OooO00o;->OooO0OO(Landroidx/appcompat/view/menu/OooO0o0;)Z

    move-result v1

    :cond_1
    return v1
.end method
