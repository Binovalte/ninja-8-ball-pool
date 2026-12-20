.class public Landroidx/appcompat/widget/OooO0o0$OooO0Oo;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0Oo"
.end annotation


# static fields
.field public static final OooOoO0:Ljava/lang/String; = "androidx.appcompat.app.ActionBar$Tab"


# instance fields
.field public final OooOOoo:[I

.field public final synthetic OooOo:Landroidx/appcompat/widget/OooO0o0;

.field public OooOo0:Landroid/widget/TextView;

.field public OooOo00:Lcom/ninja/engine/o000OO0O$OooO0o;

.field public OooOo0O:Landroid/widget/ImageView;

.field public OooOo0o:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO0o0;Landroid/content/Context;Lcom/ninja/engine/o000OO0O$OooO0o;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo:Landroidx/appcompat/widget/OooO0o0;

    .line 2
    .line 3
    sget p1, Lcom/ninja/engine/yj$OooO0O0;->OooO0oo:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p2, v0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 7
    .line 8
    .line 9
    const p1, 0x10100d4

    .line 10
    .line 11
    .line 12
    filled-new-array {p1}, [I

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOOoo:[I

    .line 17
    .line 18
    iput-object p3, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 19
    .line 20
    sget p3, Lcom/ninja/engine/yj$OooO0O0;->OooO0oo:I

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {p2, v0, p1, p3, v1}, Lcom/ninja/engine/Sz;->Oooo00O(Landroid/content/Context;Landroid/util/AttributeSet;[III)Lcom/ninja/engine/Sz;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v1}, Lcom/ninja/engine/Sz;->OooOoo(I)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p0, p2}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/Sz;->Oooo0()V

    .line 41
    .line 42
    .line 43
    if-eqz p4, :cond_1

    .line 44
    .line 45
    const p1, 0x800013

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooO0OO()V

    .line 52
    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/o000OO0O$OooO0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooO0OO()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()Lcom/ninja/engine/o000OO0O$OooO0o;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/o000OO0O$OooO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo00:Lcom/ninja/engine/o000OO0O$OooO0o;

    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0O0()Landroid/view/View;

    move-result-object v1

    const/16 v2, 0x8

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-eq v0, p0, :cond_1

    if-eqz v0, :cond_0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_0
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    :cond_1
    iput-object v1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0o:Landroid/view/View;

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    if-eqz v0, :cond_d

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto/16 :goto_3

    :cond_3
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0o:Landroid/view/View;

    if-eqz v1, :cond_4

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iput-object v3, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0o:Landroid/view/View;

    :cond_4
    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0OO()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO0o()Ljava/lang/CharSequence;

    move-result-object v4

    const/16 v5, 0x10

    const/4 v6, 0x0

    const/4 v7, -0x2

    if-eqz v1, :cond_6

    iget-object v8, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    if-nez v8, :cond_5

    new-instance v8, Lcom/ninja/engine/o00o0;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-direct {v8, v9}, Lcom/ninja/engine/o00o0;-><init>(Landroid/content/Context;)V

    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v9, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    iput v5, v9, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    invoke-virtual {v8, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0, v8, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    iput-object v8, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    :cond_5
    iget-object v8, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    invoke-virtual {v8, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    invoke-virtual {v1, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    goto :goto_0

    :cond_6
    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    if-eqz v1, :cond_7

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_7
    :goto_0
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_9

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    if-nez v2, :cond_8

    new-instance v2, Lcom/ninja/engine/o00oO000;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    sget v9, Lcom/ninja/engine/yj$OooO0O0;->OooO:I

    invoke-direct {v2, v8, v3, v9}, Lcom/ninja/engine/o00oO000;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    sget-object v8, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v8, v7, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    iput v5, v8, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    invoke-virtual {v2, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iput-object v2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    :cond_8
    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    goto :goto_1

    :cond_9
    iget-object v4, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    if-eqz v4, :cond_a

    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0:Landroid/widget/TextView;

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_a
    :goto_1
    iget-object v2, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo0O:Landroid/widget/ImageView;

    if-eqz v2, :cond_b

    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO00o()Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_b
    if-eqz v1, :cond_c

    goto :goto_2

    :cond_c
    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0O$OooO0o;->OooO00o()Ljava/lang/CharSequence;

    move-result-object v3

    :goto_2
    invoke-static {p0, v3}, Lcom/ninja/engine/pA;->OooO00o(Landroid/view/View;Ljava/lang/CharSequence;)V

    :cond_d
    :goto_3
    return-void
.end method

.method public onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    const-string v0, "androidx.appcompat.app.ActionBar$Tab"

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    const-string v0, "androidx.appcompat.app.ActionBar$Tab"

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onMeasure(II)V
    .locals 1

    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    iget-object p1, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo:Landroidx/appcompat/widget/OooO0o0;

    iget p1, p1, Landroidx/appcompat/widget/OooO0o0;->OooOo:I

    if-lez p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result p1

    iget-object v0, p0, Landroidx/appcompat/widget/OooO0o0$OooO0Oo;->OooOo:Landroidx/appcompat/widget/OooO0o0;

    iget v0, v0, Landroidx/appcompat/widget/OooO0o0;->OooOo:I

    if-le p1, v0, :cond_0

    const/high16 p1, 0x40000000    # 2.0f

    invoke-static {v0, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-super {p0, p1, p2}, Landroid/widget/LinearLayout;->onMeasure(II)V

    :cond_0
    return-void
.end method

.method public setSelected(Z)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->isSelected()Z

    move-result v0

    if-eq v0, p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->setSelected(Z)V

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    const/4 p1, 0x4

    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V

    :cond_1
    return-void
.end method
