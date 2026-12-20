.class public Landroidx/appcompat/widget/AppCompatSpinner$OooO00o;
.super Lcom/ninja/engine/oo00oo0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/AppCompatSpinner;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/content/res/Resources$Theme;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOoo:Landroidx/appcompat/widget/AppCompatSpinner;

.field public final synthetic OooOoo0:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/AppCompatSpinner;Landroid/view/View;Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;)V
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

    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO00o;->OooOoo:Landroidx/appcompat/widget/AppCompatSpinner;

    iput-object p3, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO00o;->OooOoo0:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    invoke-direct {p0, p2}, Lcom/ninja/engine/oo00oo0o;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO0O0()Lcom/ninja/engine/Us;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO00o;->OooOoo0:Landroidx/appcompat/widget/AppCompatSpinner$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO00o;->OooOoo:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatSpinner;->getInternalPopup()Landroidx/appcompat/widget/AppCompatSpinner$OooO0oo;

    move-result-object v0

    invoke-interface {v0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0oo;->OooO0OO()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO00o;->OooOoo:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatSpinner;->OooO0O0()V

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
