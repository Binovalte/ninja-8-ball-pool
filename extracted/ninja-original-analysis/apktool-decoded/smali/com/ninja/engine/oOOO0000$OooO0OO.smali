.class public Lcom/ninja/engine/oOOO0000$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOO0000;->o00000o0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0000;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    const-string v5, "Hindi"

    .line 2
    .line 3
    const-string v6, "Kurdish"

    .line 4
    .line 5
    const-string v0, "English"

    .line 6
    .line 7
    const-string v1, "Arabic"

    .line 8
    .line 9
    const-string v2, "Turkish"

    .line 10
    .line 11
    const-string v3, "Chinese"

    .line 12
    .line 13
    const-string v4, "Russian"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-ltz p3, :cond_0

    .line 20
    .line 21
    const/4 p2, 0x7

    .line 22
    if-ge p3, p2, :cond_0

    .line 23
    .line 24
    iget-object p2, p0, Lcom/ninja/engine/oOOO0000$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    .line 25
    .line 26
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    aget-object p1, p1, p3

    .line 31
    .line 32
    invoke-static {p2, p1}, Lcom/ninja/engine/oO000000;->OooO0o0(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-object p3, p0, Lcom/ninja/engine/oOOO0000$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    .line 55
    .line 56
    invoke-virtual {p3}, Landroidx/fragment/app/Fragment;->o000Oo0o()Lcom/ninja/engine/oo0O0000;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-virtual {p3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-virtual {p2, p3}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1, p2}, Landroidx/fragment/app/Fragment;->o00O0000(Landroid/content/Intent;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method
