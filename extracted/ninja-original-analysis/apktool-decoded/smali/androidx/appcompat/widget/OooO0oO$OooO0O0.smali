.class public Landroidx/appcompat/widget/OooO0oO$OooO0O0;
.super Lcom/ninja/engine/VG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/OooO0oO;->OooOooo(IJ)Lcom/ninja/engine/SG;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Z

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:Landroidx/appcompat/widget/OooO0oO;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO0oO;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO0OO:Landroidx/appcompat/widget/OooO0oO;

    iput p2, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO0O0:I

    invoke-direct {p0}, Lcom/ninja/engine/VG;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO00o:Z

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO00o:Z

    return-void
.end method

.method public OooO0O0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO00o:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO0OO:Landroidx/appcompat/widget/OooO0oO;

    iget-object p1, p1, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    iget v0, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO0O0:I

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    :cond_0
    return-void
.end method

.method public OooO0OO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/OooO0oO$OooO0O0;->OooO0OO:Landroidx/appcompat/widget/OooO0oO;

    iget-object p1, p1, Landroidx/appcompat/widget/OooO0oO;->OooO00o:Landroidx/appcompat/widget/Toolbar;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method
