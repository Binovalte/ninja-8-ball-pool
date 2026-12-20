.class public Landroidx/appcompat/widget/OooO0oO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/OooO0oO;-><init>(Landroidx/appcompat/widget/Toolbar;ZII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/o000O0oo;

.field public final synthetic OooOo00:Landroidx/appcompat/widget/OooO0oO;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO0oO;)V
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO00o;->OooOo00:Landroidx/appcompat/widget/OooO0oO;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v7, Lcom/ninja/engine/o000O0oo;

    iget-object v0, p1, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v5, 0x0

    iget-object v6, p1, Landroidx/appcompat/widget/OooO0oO;->OooOO0:Ljava/lang/CharSequence;

    const/4 v2, 0x0

    const v3, 0x102002c

    const/4 v4, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/o000O0oo;-><init>(Landroid/content/Context;IIIILjava/lang/CharSequence;)V

    iput-object v7, p0, Landroidx/appcompat/widget/OooO0oO$OooO00o;->OooOOoo:Lcom/ninja/engine/o000O0oo;

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO00o;->OooOo00:Landroidx/appcompat/widget/OooO0oO;

    iget-object v0, p1, Landroidx/appcompat/widget/OooO0oO;->OooOOO0:Landroid/view/Window$Callback;

    if-eqz v0, :cond_0

    iget-boolean p1, p1, Landroidx/appcompat/widget/OooO0oO;->OooOOO:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0oO$OooO00o;->OooOOoo:Lcom/ninja/engine/o000O0oo;

    invoke-interface {v0, p1, v1}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    :cond_0
    return-void
.end method
