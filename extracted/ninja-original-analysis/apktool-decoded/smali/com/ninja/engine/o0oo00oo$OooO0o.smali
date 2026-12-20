.class public Lcom/ninja/engine/o0oo00oo$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewGroup$OnHierarchyChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0oo00oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# instance fields
.field public OooO00o:Landroid/view/ViewGroup$OnHierarchyChangeListener;

.field public final synthetic OooO0O0:Lcom/ninja/engine/o0oo00oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oo00oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/o0oo00oo;Lcom/ninja/engine/o0oo00oo$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0oo00oo$OooO0o;-><init>(Lcom/ninja/engine/o0oo00oo;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/o0oo00oo$OooO0o;Landroid/view/ViewGroup$OnHierarchyChangeListener;)Landroid/view/ViewGroup$OnHierarchyChangeListener;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO00o:Landroid/view/ViewGroup$OnHierarchyChangeListener;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public onChildViewAdded(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p2, Lcom/google/android/material/chip/Chip;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/ninja/engine/jG;->OooOooO()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p2, v0}, Landroid/view/View;->setId(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/ninja/engine/o0oo00oo;->OooO0o(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oOoooO;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v1, p2

    .line 30
    check-cast v1, Lcom/google/android/material/chip/Chip;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0oOoooO;->OooO0o0(Lcom/ninja/engine/F1;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO00o:Landroid/view/ViewGroup$OnHierarchyChangeListener;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-interface {v0, p1, p2}, Landroid/view/ViewGroup$OnHierarchyChangeListener;->onChildViewAdded(Landroid/view/View;Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public onChildViewRemoved(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    instance-of v1, p2, Lcom/google/android/material/chip/Chip;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/o0oo00oo;->OooO0o(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oOoooO;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v1, p2

    .line 14
    check-cast v1, Lcom/google/android/material/chip/Chip;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0oOoooO;->OooOOOO(Lcom/ninja/engine/F1;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO0o;->OooO00o:Landroid/view/ViewGroup$OnHierarchyChangeListener;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0, p1, p2}, Landroid/view/ViewGroup$OnHierarchyChangeListener;->onChildViewRemoved(Landroid/view/View;Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method
