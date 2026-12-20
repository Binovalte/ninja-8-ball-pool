.class public Lcom/google/android/material/timepicker/OooO0O0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/timepicker/OooO0O0;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/timepicker/OooO0O0;


# direct methods
.method public constructor <init>(Lcom/google/android/material/timepicker/OooO0O0;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0$OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/OooO0O0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0$OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/timepicker/OooO0O0;->o00O0o0O(Lcom/google/android/material/timepicker/OooO0O0;)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {p1, v0}, Lcom/google/android/material/timepicker/OooO0O0;->o00O0o0o(Lcom/google/android/material/timepicker/OooO0O0;I)I

    iget-object p1, p0, Lcom/google/android/material/timepicker/OooO0O0$OooO0OO;->OooOOoo:Lcom/google/android/material/timepicker/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/timepicker/OooO0O0;->o00O0o(Lcom/google/android/material/timepicker/OooO0O0;)Lcom/google/android/material/button/MaterialButton;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/google/android/material/timepicker/OooO0O0;->o00O0oO(Lcom/google/android/material/timepicker/OooO0O0;Lcom/google/android/material/button/MaterialButton;)V

    return-void
.end method
