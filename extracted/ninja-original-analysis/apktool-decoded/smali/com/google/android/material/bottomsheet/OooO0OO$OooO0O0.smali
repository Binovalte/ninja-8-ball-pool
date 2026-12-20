.class public Lcom/google/android/material/bottomsheet/OooO0OO$OooO0O0;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/bottomsheet/OooO0OO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/google/android/material/bottomsheet/OooO0OO;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/OooO0OO;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO$OooO0O0;->OooO0Oo:Lcom/google/android/material/bottomsheet/OooO0OO;

    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0oo(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 0
    .param p2    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oo(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_0

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO0OO$OooO0O0;->OooO0Oo:Lcom/google/android/material/bottomsheet/OooO0OO;

    invoke-static {p1}, Lcom/google/android/material/bottomsheet/OooO0OO;->OooO0o0(Lcom/google/android/material/bottomsheet/OooO0OO;)Z

    :cond_0
    return-void
.end method
