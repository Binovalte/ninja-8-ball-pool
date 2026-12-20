.class public Landroidx/appcompat/widget/OooO00o$OooO0Oo$OooO00o;
.super Lcom/ninja/engine/oo00oo0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/OooO00o$OooO0Oo;-><init>(Landroidx/appcompat/widget/OooO00o;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOoo:Landroidx/appcompat/widget/OooO00o$OooO0Oo;

.field public final synthetic OooOoo0:Landroidx/appcompat/widget/OooO00o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO00o$OooO0Oo;Landroid/view/View;Landroidx/appcompat/widget/OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO00o$OooO0Oo$OooO00o;->OooOoo:Landroidx/appcompat/widget/OooO00o$OooO0Oo;

    iput-object p3, p0, Landroidx/appcompat/widget/OooO00o$OooO0Oo$OooO00o;->OooOoo0:Landroidx/appcompat/widget/OooO00o;

    invoke-direct {p0, p2}, Lcom/ninja/engine/oo00oo0o;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO0O0()Lcom/ninja/engine/Us;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0Oo$OooO00o;->OooOoo:Landroidx/appcompat/widget/OooO00o$OooO0Oo;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/appcompat/widget/OooO00o$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/OooO00o;

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/appcompat/widget/OooO00o;->OoooO00:Landroidx/appcompat/widget/OooO00o$OooO0o0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO;->OooO0o0()Lcom/ninja/engine/g6;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0Oo$OooO00o;->OooOoo:Landroidx/appcompat/widget/OooO00o$OooO0Oo;

    iget-object v0, v0, Landroidx/appcompat/widget/OooO00o$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/OooO00o;

    invoke-virtual {v0}, Landroidx/appcompat/widget/OooO00o;->OoooO00()Z

    const/4 v0, 0x1

    return v0
.end method

.method public OooO0Oo()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0Oo$OooO00o;->OooOoo:Landroidx/appcompat/widget/OooO00o$OooO0Oo;

    iget-object v0, v0, Landroidx/appcompat/widget/OooO00o$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/OooO00o;

    iget-object v1, v0, Landroidx/appcompat/widget/OooO00o;->OoooO0O:Landroidx/appcompat/widget/OooO00o$OooO0OO;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, Landroidx/appcompat/widget/OooO00o;->OooOooo()Z

    const/4 v0, 0x1

    return v0
.end method
