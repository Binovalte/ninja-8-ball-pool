.class public Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/AppCompatSpinner$OooO0oo;
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/AppCompatSpinner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooOOoo:Landroidx/appcompat/app/OooO00o;
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end field

.field public OooOo0:Ljava/lang/CharSequence;

.field public OooOo00:Landroid/widget/ListAdapter;

.field public final synthetic OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/AppCompatSpinner;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooO0O0(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOOoo:Landroidx/appcompat/app/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooO0o(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0oO()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public OooOO0(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0:Ljava/lang/CharSequence;

    return-void
.end method

.method public OooOO0o(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOO(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo00:Landroid/widget/ListAdapter;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Landroidx/appcompat/app/OooO00o$OooO00o;

    iget-object v1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v1}, Landroidx/appcompat/widget/AppCompatSpinner;->getPopupContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/appcompat/app/OooO00o$OooO00o;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0:Ljava/lang/CharSequence;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo0OO(Ljava/lang/CharSequence;)Landroidx/appcompat/app/OooO00o$OooO00o;

    :cond_1
    iget-object v1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo00:Landroid/widget/ListAdapter;

    iget-object v2, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {v2}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    move-result v2

    invoke-virtual {v0, v1, v2, p0}, Landroidx/appcompat/app/OooO00o$OooO00o;->Oooo00o(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/OooO00o$OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/app/OooO00o$OooO00o;->OooO00o()Landroidx/appcompat/app/OooO00o;

    move-result-object v0

    iput-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOOoo:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {v0}, Landroidx/appcompat/app/OooO00o;->OooOOo0()Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/view/View;->setTextDirection(I)V

    invoke-virtual {v0, p2}, Landroid/view/View;->setTextAlignment(I)V

    iget-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOOoo:Landroidx/appcompat/app/OooO00o;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method

.method public OooOOO0(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOOO()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooOOOo()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public OooOOo0(Landroid/widget/ListAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo00:Landroid/widget/ListAdapter;

    return-void
.end method

.method public dismiss()V
    .locals 1

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOOoo:Landroidx/appcompat/app/OooO00o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/o00OoooO;->dismiss()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOOoo:Landroidx/appcompat/app/OooO00o;

    :cond_0
    return-void
.end method

.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    iget-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setSelection(I)V

    iget-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;

    invoke-virtual {p1}, Landroid/widget/AdapterView;->getOnItemClickListener()Landroid/widget/AdapterView$OnItemClickListener;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo0O:Landroidx/appcompat/widget/AppCompatSpinner;

    iget-object v0, p0, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->OooOo00:Landroid/widget/ListAdapter;

    invoke-interface {v0, p2}, Landroid/widget/Adapter;->getItemId(I)J

    move-result-wide v0

    const/4 v2, 0x0

    invoke-virtual {p1, v2, p2, v0, v1}, Landroid/widget/AdapterView;->performItemClick(Landroid/view/View;IJ)Z

    :cond_0
    invoke-virtual {p0}, Landroidx/appcompat/widget/AppCompatSpinner$OooO0Oo;->dismiss()V

    return-void
.end method
