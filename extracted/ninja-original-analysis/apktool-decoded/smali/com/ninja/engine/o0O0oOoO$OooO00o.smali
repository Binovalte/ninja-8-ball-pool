.class public Lcom/ninja/engine/o0O0oOoO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0O0oOoO;->OooO0o(Lcom/ninja/engine/o0O0oo00;Landroidx/appcompat/widget/Toolbar;ILandroid/widget/FrameLayout;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/appcompat/widget/Toolbar;

.field public final synthetic OooOo0:Lcom/ninja/engine/o0O0oo00;

.field public final synthetic OooOo00:I

.field public final synthetic OooOo0O:Landroid/widget/FrameLayout;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/Toolbar;ILcom/ninja/engine/o0O0oo00;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOOoo:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo00:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo0:Lcom/ninja/engine/o0O0oo00;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo0O:Landroid/widget/FrameLayout;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOOoo:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo00:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oA;->OooO00o(Landroidx/appcompat/widget/Toolbar;I)Landroidx/appcompat/view/menu/ActionMenuItemView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo0:Lcom/ninja/engine/o0O0oo00;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOOoo:Landroidx/appcompat/widget/Toolbar;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v1, v2}, Lcom/ninja/engine/o0O0oOoO;->OooOOO(Lcom/ninja/engine/o0O0oo00;Landroid/content/res/Resources;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo0:Lcom/ninja/engine/o0O0oo00;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo0O:Landroid/widget/FrameLayout;

    .line 25
    .line 26
    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0O0oOoO;->OooO0Oo(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;Landroid/widget/FrameLayout;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/o0O0oOoO$OooO00o;->OooOo0:Lcom/ninja/engine/o0O0oo00;

    .line 30
    .line 31
    invoke-static {v1, v0}, Lcom/ninja/engine/o0O0oOoO;->OooO00o(Lcom/ninja/engine/o0O0oo00;Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method
