.class public Lcom/google/android/material/timepicker/OooO0OO$OooO00o;
.super Lcom/ninja/engine/o0ooO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/timepicker/OooO0OO;->OooOO0o(IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0o0:Lcom/google/android/material/timepicker/OooO0OO;


# direct methods
.method public constructor <init>(Lcom/google/android/material/timepicker/OooO0OO;Landroid/content/Context;I)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO$OooO00o;->OooO0o0:Lcom/google/android/material/timepicker/OooO0OO;

    invoke-direct {p0, p2, p3}, Lcom/ninja/engine/o0ooO0o;-><init>(Landroid/content/Context;I)V

    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0ooO0o;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/google/android/material/timepicker/OooO0OO$OooO00o;->OooO0o0:Lcom/google/android/material/timepicker/OooO0OO;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/google/android/material/timepicker/OooO0OO;->OooO0oo(Lcom/google/android/material/timepicker/OooO0OO;)Lcom/ninja/engine/zz;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/zz;->OooO0oO()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO$OooO00o;->OooO0o0:Lcom/google/android/material/timepicker/OooO0OO;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/google/android/material/timepicker/OooO0OO;->OooO0oo(Lcom/google/android/material/timepicker/OooO0OO;)Lcom/ninja/engine/zz;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/ninja/engine/zz;->OooO0oo()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const/4 v2, 0x1

    .line 33
    new-array v2, v2, [Ljava/lang/Object;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    aput-object v1, v2, v3

    .line 37
    .line 38
    invoke-virtual {p1, v0, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000O000(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
