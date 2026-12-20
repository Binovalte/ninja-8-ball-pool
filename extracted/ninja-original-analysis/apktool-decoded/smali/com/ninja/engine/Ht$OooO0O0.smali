.class public Lcom/ninja/engine/Ht$OooO0O0;
.super Lcom/ninja/engine/Ht$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Ht;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/Ht$OooO0oo;-><init>(Lcom/ninja/engine/Ht$OooO00o;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/view/ViewGroup;Landroid/view/View;)F
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    int-to-float p1, p1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    add-float/2addr p2, p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sub-float/2addr p2, p1

    .line 20
    :goto_0
    return p2
.end method
