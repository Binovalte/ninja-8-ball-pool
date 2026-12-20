.class public Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/button/MaterialButtonToggleGroup;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# static fields
.field public static final OooO0o0:Lcom/ninja/engine/oO0OoO00;


# instance fields
.field public OooO00o:Lcom/ninja/engine/oO0OoO00;

.field public OooO0O0:Lcom/ninja/engine/oO0OoO00;

.field public OooO0OO:Lcom/ninja/engine/oO0OoO00;

.field public OooO0Oo:Lcom/ninja/engine/oO0OoO00;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ninja/engine/OooOOoo;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ninja/engine/OooOOoo;-><init>(F)V

    sput-object v0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0o0:Lcom/ninja/engine/oO0OoO00;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0OoO00;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0O0:Lcom/ninja/engine/oO0OoO00;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0OO:Lcom/ninja/engine/oO0OoO00;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oO0OoO00;

    .line 11
    .line 12
    return-void
.end method

.method public static OooO00o(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    sget-object v1, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0o0:Lcom/ninja/engine/oO0OoO00;

    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oO0OoO00;

    iget-object p0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0OO:Lcom/ninja/engine/oO0OoO00;

    invoke-direct {v0, v1, v2, v1, p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;-><init>(Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;)V

    return-object v0
.end method

.method public static OooO0O0(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;Landroid/view/View;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0OO(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0Oo(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method public static OooO0OO(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0OoO00;

    iget-object p0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oO0OoO00;

    sget-object v2, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0o0:Lcom/ninja/engine/oO0OoO00;

    invoke-direct {v0, v1, p0, v2, v2}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;-><init>(Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;)V

    return-object v0
.end method

.method public static OooO0Oo(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    sget-object v1, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0o0:Lcom/ninja/engine/oO0OoO00;

    iget-object v2, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0O0:Lcom/ninja/engine/oO0OoO00;

    iget-object p0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0OO:Lcom/ninja/engine/oO0OoO00;

    invoke-direct {v0, v1, v1, v2, p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;-><init>(Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;)V

    return-object v0
.end method

.method public static OooO0o(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    iget-object v1, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO00o:Lcom/ninja/engine/oO0OoO00;

    sget-object v2, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0o0:Lcom/ninja/engine/oO0OoO00;

    iget-object p0, p0, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0O0:Lcom/ninja/engine/oO0OoO00;

    invoke-direct {v0, v1, v2, p0, v2}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;-><init>(Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;)V

    return-object v0
.end method

.method public static OooO0o0(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;Landroid/view/View;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOOoo(Landroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0Oo(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;->OooO0OO(Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;)Lcom/google/android/material/button/MaterialButtonToggleGroup$OooO0OO;

    move-result-object p0

    :goto_0
    return-object p0
.end method
