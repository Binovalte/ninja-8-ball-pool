.class public Lcom/google/android/material/internal/CheckableImageButton$OooO00o;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/internal/CheckableImageButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;


# direct methods
.method public constructor <init>(Lcom/google/android/material/internal/CheckableImageButton;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/internal/CheckableImageButton$OooO00o;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0o(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 0
    .param p2    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0o(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    iget-object p1, p0, Lcom/google/android/material/internal/CheckableImageButton$OooO00o;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    move-result p1

    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    return-void
.end method

.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/internal/CheckableImageButton$OooO00o;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->OooO00o()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000o(Z)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/google/android/material/internal/CheckableImageButton$OooO00o;->OooO0Oo:Lcom/google/android/material/internal/CheckableImageButton;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->isChecked()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000oO0(Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
