.class public Lcom/google/android/material/chip/Chip$OooO00o;
.super Lcom/ninja/engine/ry;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/chip/Chip;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/chip/Chip;


# direct methods
.method public constructor <init>(Lcom/google/android/material/chip/Chip;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/chip/Chip$OooO00o;->OooO00o:Lcom/google/android/material/chip/Chip;

    invoke-direct {p0}, Lcom/ninja/engine/ry;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0O0(Landroid/graphics/Typeface;Z)V
    .locals 0
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/google/android/material/chip/Chip$OooO00o;->OooO00o:Lcom/google/android/material/chip/Chip;

    invoke-static {p1}, Lcom/google/android/material/chip/Chip;->OooO0OO(Lcom/google/android/material/chip/Chip;)Lcom/google/android/material/chip/OooO00o;

    move-result-object p2

    invoke-virtual {p2}, Lcom/google/android/material/chip/OooO00o;->o00OOooo()Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p0, Lcom/google/android/material/chip/Chip$OooO00o;->OooO00o:Lcom/google/android/material/chip/Chip;

    invoke-static {p2}, Lcom/google/android/material/chip/Chip;->OooO0OO(Lcom/google/android/material/chip/Chip;)Lcom/google/android/material/chip/OooO00o;

    move-result-object p2

    invoke-virtual {p2}, Lcom/google/android/material/chip/OooO00o;->o000Ooo0()Ljava/lang/CharSequence;

    move-result-object p2

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/google/android/material/chip/Chip$OooO00o;->OooO00o:Lcom/google/android/material/chip/Chip;

    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p2

    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, Lcom/google/android/material/chip/Chip$OooO00o;->OooO00o:Lcom/google/android/material/chip/Chip;

    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    iget-object p1, p0, Lcom/google/android/material/chip/Chip$OooO00o;->OooO00o:Lcom/google/android/material/chip/Chip;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    return-void
.end method
