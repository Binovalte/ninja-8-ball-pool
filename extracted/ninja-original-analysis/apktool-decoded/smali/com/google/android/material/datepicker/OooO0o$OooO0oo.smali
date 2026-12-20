.class public Lcom/google/android/material/datepicker/OooO0o$OooO0oo;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00O0O0o(Landroid/view/View;Lcom/google/android/material/datepicker/OooO;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oo;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oo;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0o;->o00O0O0(Lcom/google/android/material/datepicker/OooO0o;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oo;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    .line 17
    .line 18
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o000Oo0o:I

    .line 19
    .line 20
    :goto_0
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->OoooOoO(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0oo;->OooO0Oo:Lcom/google/android/material/datepicker/OooO0o;

    .line 26
    .line 27
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o000Oo00:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :goto_1
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000O0o0(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
