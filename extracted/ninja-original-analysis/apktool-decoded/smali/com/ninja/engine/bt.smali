.class public Lcom/ninja/engine/bt;
.super Lcom/ninja/engine/yr;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/yr<",
        "Lcom/ninja/engine/at;",
        ">;"
    }
.end annotation


# static fields
.field public static final Oooo0:I

.field public static final Oooo00o:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->oOo00Oo0:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/bt;->Oooo00o:I

    .line 4
    .line 5
    sget v0, Lcom/ninja/engine/ak$OooOOO;->o0o0O00:I

    .line 6
    .line 7
    sput v0, Lcom/ninja/engine/bt;->Oooo0:I

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/bt;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 2
    sget v0, Lcom/ninja/engine/bt;->Oooo00o:I

    sget v1, Lcom/ninja/engine/bt;->Oooo0:I

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/ninja/engine/yr;-><init>(Landroid/content/Context;III)V

    return-void
.end method


# virtual methods
.method public OooOOo0(Lcom/ninja/engine/ur;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ur<",
            "Lcom/ninja/engine/at;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/bt$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/bt$OooO00o;-><init>(Lcom/ninja/engine/bt;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lcom/ninja/engine/ur;->OooO0O0(Lcom/ninja/engine/vr;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic OooOOoo()Lcom/ninja/engine/ur;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/bt;->Oooo0OO()Lcom/google/android/material/sidesheet/SideSheetBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooOo00(Landroid/widget/FrameLayout;)Lcom/ninja/engine/ur;
    .locals 0
    .param p1    # Landroid/widget/FrameLayout;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/FrameLayout;",
            ")",
            "Lcom/ninja/engine/ur<",
            "Lcom/ninja/engine/at;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->Ooooooo(Landroid/view/View;)Lcom/google/android/material/sidesheet/SideSheetBehavior;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooOo0O()I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0oo;->o00O000:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOo0o()I
    .locals 1
    .annotation build Lcom/ninja/engine/O00O00OO;
    .end annotation

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooOO0O;->OoooOo0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO()I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    return v0
.end method

.method public bridge synthetic OooOoo0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/yr;->OooOoo0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OooOooo(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/yr;->OooOooo(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic Oooo000(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oo0oo;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/yr;->Oooo000(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Oooo0OO()Lcom/google/android/material/sidesheet/SideSheetBehavior;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/material/sidesheet/SideSheetBehavior<",
            "+",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/yr;->OooOOoo()Lcom/ninja/engine/ur;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "The view is not associated with SideSheetBehavior"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public bridge synthetic cancel()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/yr;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/yr;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/yr;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setCancelable(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/yr;->setCancelable(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setCanceledOnTouchOutside(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/yr;->setCanceledOnTouchOutside(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setContentView(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/O00O00OO;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/yr;->setContentView(I)V

    return-void
.end method

.method public bridge synthetic setContentView(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-super {p0, p1}, Lcom/ninja/engine/yr;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public bridge synthetic setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/yr;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method
