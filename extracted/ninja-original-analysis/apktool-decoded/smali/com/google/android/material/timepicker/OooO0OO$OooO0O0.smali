.class public Lcom/google/android/material/timepicker/OooO0OO$OooO0O0;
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

    iput-object p1, p0, Lcom/google/android/material/timepicker/OooO0OO$OooO0O0;->OooO0o0:Lcom/google/android/material/timepicker/OooO0OO;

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
    sget v0, Lcom/ninja/engine/ak$OooOOO0;->o0OOO0o:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/material/timepicker/OooO0OO$OooO0O0;->OooO0o0:Lcom/google/android/material/timepicker/OooO0OO;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/google/android/material/timepicker/OooO0OO;->OooO0oo(Lcom/google/android/material/timepicker/OooO0OO;)Lcom/ninja/engine/zz;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v1, v1, Lcom/ninja/engine/zz;->OooOo0o:I

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    new-array v2, v2, [Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    aput-object v1, v2, v3

    .line 27
    .line 28
    invoke-virtual {p1, v0, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o000O000(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
