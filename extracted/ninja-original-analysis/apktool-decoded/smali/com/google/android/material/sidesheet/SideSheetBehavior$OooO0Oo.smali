.class public Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/sidesheet/SideSheetBehavior;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:Z

.field public final OooO0OO:Ljava/lang/Runnable;

.field public final synthetic OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/sidesheet/SideSheetBehavior;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lcom/ninja/engine/Zs;

    invoke-direct {p1, p0}, Lcom/ninja/engine/Zs;-><init>(Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;)V

    iput-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0OO:Ljava/lang/Runnable;

    return-void
.end method

.method public static synthetic OooO00o(Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0OO()V

    return-void
.end method


# virtual methods
.method public OooO0O0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-static {v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-static {v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iput p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO00o:I

    iget-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0O0:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-static {p1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Ljava/lang/ref/WeakReference;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0OO:Ljava/lang/Runnable;

    invoke-static {p1, v0}, Lcom/ninja/engine/jG;->o000O00O(Landroid/view/View;Ljava/lang/Runnable;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0O0:Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final synthetic OooO0OO()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0O0:Z

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-static {v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooOo0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Lcom/ninja/engine/oG;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-static {v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooOo0(Lcom/google/android/material/sidesheet/SideSheetBehavior;)Lcom/ninja/engine/oG;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oG;->OooOOOO(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO00o:I

    invoke-virtual {p0, v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0O0(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    invoke-static {v0}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->OoooO00(Lcom/google/android/material/sidesheet/SideSheetBehavior;)I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO0Oo:Lcom/google/android/material/sidesheet/SideSheetBehavior;

    iget v1, p0, Lcom/google/android/material/sidesheet/SideSheetBehavior$OooO0Oo;->OooO00o:I

    invoke-virtual {v0, v1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->o0000OO(I)V

    :cond_1
    :goto_0
    return-void
.end method
