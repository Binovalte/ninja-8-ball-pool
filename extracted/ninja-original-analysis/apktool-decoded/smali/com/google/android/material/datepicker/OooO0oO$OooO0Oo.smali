.class public Lcom/google/android/material/datepicker/OooO0oO$OooO0Oo;
.super Lcom/ninja/engine/Zb;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0oO;->o00OOOo0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zb<",
        "TS;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/datepicker/OooO0oO;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0oO;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO0Oo;->OooO00o:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-direct {p0}, Lcom/ninja/engine/Zb;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO0Oo;->OooO00o:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0oO;->o00O0o(Lcom/google/android/material/datepicker/OooO0oO;)Landroid/widget/Button;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    return-void
.end method

.method public OooO0O0(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO0Oo;->OooO00o:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/OooO0oO;->o00OO0OO()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/OooO0oO;->o00OOoo(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO0Oo;->OooO00o:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO0oO;->o00O0o(Lcom/google/android/material/datepicker/OooO0oO;)Landroid/widget/Button;

    move-result-object p1

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0oO$OooO0Oo;->OooO00o:Lcom/google/android/material/datepicker/OooO0oO;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0oO;->o00O0o0o(Lcom/google/android/material/datepicker/OooO0oO;)Lcom/ninja/engine/oO0oo0;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/oO0oo0;->OooOOoo()Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    return-void
.end method
