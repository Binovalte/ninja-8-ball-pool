.class public final Lcom/ninja/engine/oOOo0OOO$OooO0Oo;
.super Lcom/ninja/engine/oOOo0OOO$OooOOoo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOOo0OOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oOOo0OOO$OooOOoo;-><init>(Ljava/lang/String;Lcom/ninja/engine/oOOo0OOO$OooO0oO;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO0O0(Ljava/lang/Object;)F
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOo0OOO$OooO0Oo;->OooO0Oo(Landroid/view/View;)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic OooO0OO(Ljava/lang/Object;F)V
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOo0OOO$OooO0Oo;->OooO0o0(Landroid/view/View;F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Landroid/view/View;)F
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-float p1, p1

    .line 6
    return p1
.end method

.method public OooO0o0(Landroid/view/View;F)V
    .locals 0

    .line 1
    float-to-int p2, p2

    .line 2
    invoke-virtual {p1, p2}, Landroid/view/View;->setScrollX(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
