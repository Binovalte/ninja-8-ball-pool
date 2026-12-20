.class public Lcom/google/android/material/datepicker/OooO0oO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0oO;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/google/android/material/datepicker/OooO0oO;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0oO;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO00o;->OooOOoo:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO00o;->OooOOoo:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0oO;->o00O0o0(Lcom/google/android/material/datepicker/OooO0oO;)Ljava/util/LinkedHashSet;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/f5;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO00o;->OooOOoo:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-virtual {v1}, Lcom/google/android/material/datepicker/OooO0oO;->o00OO0oO()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/f5;->OooO00o(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO00o;->OooOOoo:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-virtual {p1}, Lcom/ninja/engine/oOO0o0OO;->o00O00o0()V

    return-void
.end method
