.class public Landroidx/appcompat/widget/OooO00o$OooO0o0;
.super Landroidx/appcompat/view/menu/OooO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o0"
.end annotation


# instance fields
.field public final synthetic OooOOO:Landroidx/appcompat/widget/OooO00o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO00o;Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO00o$OooO0o0;->OooOOO:Landroidx/appcompat/widget/OooO00o;

    sget v5, Lcom/ninja/engine/yj$OooO0O0;->Oooo00O:I

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move v4, p5

    invoke-direct/range {v0 .. v5}, Landroidx/appcompat/view/menu/OooO;-><init>(Landroid/content/Context;Landroidx/appcompat/view/menu/OooO0o0;Landroid/view/View;ZI)V

    const p2, 0x800005

    invoke-virtual {p0, p2}, Landroidx/appcompat/view/menu/OooO;->OooOO0(I)V

    iget-object p1, p1, Landroidx/appcompat/widget/OooO00o;->OoooOO0:Landroidx/appcompat/widget/OooO00o$OooO0o;

    invoke-virtual {p0, p1}, Landroidx/appcompat/view/menu/OooO;->OooO00o(Landroidx/appcompat/view/menu/OooOO0$OooO00o;)V

    return-void
.end method


# virtual methods
.method public OooO0oO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o0;->OooOOO:Landroidx/appcompat/widget/OooO00o;

    invoke-static {v0}, Landroidx/appcompat/widget/OooO00o;->OooOo0(Landroidx/appcompat/widget/OooO00o;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o0;->OooOOO:Landroidx/appcompat/widget/OooO00o;

    invoke-static {v0}, Landroidx/appcompat/widget/OooO00o;->OooOo0O(Landroidx/appcompat/widget/OooO00o;)Landroidx/appcompat/view/menu/OooO0o0;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/view/menu/OooO0o0;->close()V

    :cond_0
    iget-object v0, p0, Landroidx/appcompat/widget/OooO00o$OooO0o0;->OooOOO:Landroidx/appcompat/widget/OooO00o;

    const/4 v1, 0x0

    iput-object v1, v0, Landroidx/appcompat/widget/OooO00o;->OoooO00:Landroidx/appcompat/widget/OooO00o$OooO0o0;

    invoke-super {p0}, Landroidx/appcompat/view/menu/OooO;->OooO0oO()V

    return-void
.end method
