.class public Lcom/ninja/engine/rt$OooO00o;
.super Lcom/google/android/material/datepicker/OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/rt;->OooO0OO(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/google/android/material/datepicker/OooO00o;Lcom/ninja/engine/Zb;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOoOO:Lcom/ninja/engine/Zb;

.field public final synthetic OooOoo:Lcom/ninja/engine/rt;

.field public final synthetic OooOoo0:Lcom/google/android/material/textfield/TextInputLayout;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/rt;Ljava/lang/String;Ljava/text/DateFormat;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/OooO00o;Lcom/ninja/engine/Zb;Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo:Lcom/ninja/engine/rt;

    .line 2
    .line 3
    iput-object p6, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoOO:Lcom/ninja/engine/Zb;

    .line 4
    .line 5
    iput-object p7, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo0:Lcom/google/android/material/textfield/TextInputLayout;

    .line 6
    .line 7
    invoke-direct {p0, p2, p3, p4, p5}, Lcom/google/android/material/datepicker/OooO0OO;-><init>(Ljava/lang/String;Ljava/text/DateFormat;Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/datepicker/OooO00o;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo:Lcom/ninja/engine/rt;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo0:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/google/android/material/textfield/TextInputLayout;->getError()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/rt;->OooO0O0(Lcom/ninja/engine/rt;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoOO:Lcom/ninja/engine/Zb;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/Zb;->OooO00o()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooO0oO(Ljava/lang/Long;)V
    .locals 3
    .param p1    # Ljava/lang/Long;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo:Lcom/ninja/engine/rt;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/ninja/engine/rt;->OooO00o(Lcom/ninja/engine/rt;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo:Lcom/ninja/engine/rt;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/rt;->OooOo0O(J)V

    .line 16
    .line 17
    .line 18
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo:Lcom/ninja/engine/rt;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {p1, v0}, Lcom/ninja/engine/rt;->OooO0O0(Lcom/ninja/engine/rt;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoOO:Lcom/ninja/engine/Zb;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/rt$OooO00o;->OooOoo:Lcom/ninja/engine/rt;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/ninja/engine/rt;->OooO()Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Zb;->OooO0O0(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
