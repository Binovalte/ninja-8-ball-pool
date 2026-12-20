.class public Landroidx/appcompat/widget/ActivityChooserView$OooO0Oo;
.super Lcom/ninja/engine/oo00oo0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/ActivityChooserView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOoo0:Landroidx/appcompat/widget/ActivityChooserView;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/ActivityChooserView;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/ActivityChooserView$OooO0Oo;->OooOoo0:Landroidx/appcompat/widget/ActivityChooserView;

    invoke-direct {p0, p2}, Lcom/ninja/engine/oo00oo0o;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO0O0()Lcom/ninja/engine/Us;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/ActivityChooserView$OooO0Oo;->OooOoo0:Landroidx/appcompat/widget/ActivityChooserView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/ActivityChooserView;->getListPopupWindow()Lcom/ninja/engine/O0OO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/ActivityChooserView$OooO0Oo;->OooOoo0:Landroidx/appcompat/widget/ActivityChooserView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActivityChooserView;->OooO0OO()Z

    const/4 v0, 0x1

    return v0
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/ActivityChooserView$OooO0Oo;->OooOoo0:Landroidx/appcompat/widget/ActivityChooserView;

    invoke-virtual {v0}, Landroidx/appcompat/widget/ActivityChooserView;->OooO00o()Z

    const/4 v0, 0x1

    return v0
.end method
