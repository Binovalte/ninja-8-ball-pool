.class public Lcom/google/android/material/bottomsheet/OooO00o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/bottomsheet/OooO00o;->OooOooO(ILandroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/bottomsheet/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0O0;->OooOOoo:Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0O0;->OooOOoo:Lcom/google/android/material/bottomsheet/OooO00o;

    iget-boolean v0, p1, Lcom/google/android/material/bottomsheet/OooO00o;->OooOoo:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0O0;->OooOOoo:Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/OooO00o;->OooOoo0()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/bottomsheet/OooO00o$OooO0O0;->OooOOoo:Lcom/google/android/material/bottomsheet/OooO00o;

    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/OooO00o;->cancel()V

    :cond_0
    return-void
.end method
