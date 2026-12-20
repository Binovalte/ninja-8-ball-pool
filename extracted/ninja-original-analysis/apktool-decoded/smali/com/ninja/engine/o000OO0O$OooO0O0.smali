.class public Lcom/ninja/engine/o000OO0O$OooO0O0;
.super Landroid/view/ViewGroup$MarginLayoutParams;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o000OO0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:I


# direct methods
.method public constructor <init>(I)V
    .locals 2

    const/4 v0, -0x2

    const/4 v1, -0x1

    .line 1
    invoke-direct {p0, v0, v1, p1}, Lcom/ninja/engine/o000OO0O$OooO0O0;-><init>(III)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    const p1, 0x800013

    iput p1, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(III)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    iput p3, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 4
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    sget-object v1, Lcom/ninja/engine/yj$OooOOO0;->OooOooo:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/yj$OooOOO0;->Oooo000:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o000OO0O$OooO0O0;)V
    .locals 1

    .line 6
    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    iget p1, p1, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    iput p1, p0, Lcom/ninja/engine/o000OO0O$OooO0O0;->OooO00o:I

    return-void
.end method
