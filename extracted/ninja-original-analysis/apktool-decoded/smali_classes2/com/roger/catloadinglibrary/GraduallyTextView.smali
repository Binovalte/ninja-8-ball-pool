.class public final Lcom/roger/catloadinglibrary/GraduallyTextView;
.super Lcom/ninja/engine/oo00oO;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u0006\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\r\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u001b\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B#\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u0010*R\u0016\u00107\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00102R\u0016\u00109\u001a\u00020,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010.R\u0016\u0010\u0011\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010*R\u0016\u0010<\u001a\u00020,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010.\u00a8\u0006="
    }
    d2 = {
        "Lcom/roger/catloadinglibrary/GraduallyTextView;",
        "Lcom/ninja/engine/oo00oO;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Landroid/util/AttributeSet;",
        "attrs",
        "(Landroid/content/Context;Landroid/util/AttributeSet;)V",
        "",
        "defStyleAttr",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "Lcom/ninja/engine/hE;",
        "OooO0o",
        "()V",
        "OooO0oo",
        "OooO",
        "duration",
        "setDuration",
        "(I)V",
        "Landroid/view/View;",
        "changedView",
        "visibility",
        "onVisibilityChanged",
        "(Landroid/view/View;I)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "onDraw",
        "(Landroid/graphics/Canvas;)V",
        "Landroid/graphics/Paint;",
        "OooOoO0",
        "Landroid/graphics/Paint;",
        "paint",
        "Landroid/animation/ValueAnimator;",
        "OooOoO",
        "Landroid/animation/ValueAnimator;",
        "valueAnimator",
        "",
        "OooOoOO",
        "Ljava/lang/CharSequence;",
        "charSequence",
        "OooOoo0",
        "I",
        "startY",
        "",
        "OooOoo",
        "F",
        "progress",
        "",
        "OooOooO",
        "Z",
        "isLoading",
        "OooOooo",
        "textLength",
        "Oooo000",
        "isStop",
        "Oooo00O",
        "localScaleX",
        "Oooo00o",
        "Oooo0",
        "singleDuration",
        "catloading_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation


# instance fields
.field public OooOoO:Landroid/animation/ValueAnimator;

.field public OooOoO0:Landroid/graphics/Paint;

.field public OooOoOO:Ljava/lang/CharSequence;

.field public OooOoo:F

.field public OooOoo0:I

.field public OooOooO:Z

.field public OooOooo:I

.field public Oooo0:F

.field public Oooo000:Z

.field public Oooo00O:F

.field public Oooo00o:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/ninja/engine/oo00oO;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    const/16 p1, 0x7d0

    iput p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00o:I

    invoke-direct {p0}, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooO0o()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oo00oO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    const/16 p1, 0x7d0

    iput p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00o:I

    invoke-direct {p0}, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooO0o()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 3
    const-string v0, "context"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oo00oO;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    const/16 p1, 0x7d0

    iput p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00o:I

    invoke-direct {p0}, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooO0o()V

    return-void
.end method

.method private final OooO0o()V
    .locals 5

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/4 v2, 0x0

    invoke-virtual {p0, v2}, Landroid/widget/TextView;->setCursorVisible(Z)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setFocusable(Z)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setEnabled(Z)V

    invoke-virtual {p0, v2}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    const/4 v2, 0x2

    new-array v2, v2, [F

    fill-array-data v2, :array_0

    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v2

    iget v3, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00o:I

    int-to-long v3, v3

    invoke-virtual {v2, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    move-result-object v2

    iput-object v2, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    const-string v3, "valueAnimator"

    if-nez v2, :cond_0

    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v2, v0

    :cond_0
    new-instance v4, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v4}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object v2, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez v2, :cond_1

    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v2, v0

    :cond_1
    const/4 v4, -0x1

    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    iget-object v2, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez v2, :cond_2

    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v2, v0

    :cond_2
    invoke-virtual {v2, v1}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    iget-object v1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez v1, :cond_3

    invoke-static {v3}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    move-object v0, v1

    :goto_0
    new-instance v1, Lcom/ninja/engine/oo0oo0o0;

    invoke-direct {v1, p0}, Lcom/ninja/engine/oo0oo0o0;-><init>(Lcom/roger/catloadinglibrary/GraduallyTextView;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-void

    :array_0
    .array-data 4
        0x0
        0x42c80000    # 100.0f
    .end array-data
.end method

.method public static synthetic OooO0o0(Lcom/roger/catloadinglibrary/GraduallyTextView;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooO0oO(Lcom/roger/catloadinglibrary/GraduallyTextView;Landroid/animation/ValueAnimator;)V

    return-void
.end method

.method public static final OooO0oO(Lcom/roger/catloadinglibrary/GraduallyTextView;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type kotlin.Float"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iput p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo:F

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method


# virtual methods
.method public final OooO()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOooO:Z

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    const-string v1, "valueAnimator"

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_0
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->end()V

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez v0, :cond_1

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_1
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoOO:Ljava/lang/CharSequence;

    if-nez v0, :cond_2

    const-string v0, "charSequence"

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    move-object v2, v0

    :goto_0
    invoke-virtual {p0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public final OooO0oo()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oo00oO;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    iput v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOooo:I

    invoke-virtual {p0}, Lcom/ninja/engine/oo00oO;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOooO:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    invoke-virtual {p0}, Lcom/ninja/engine/oo00oO;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoOO:Ljava/lang/CharSequence;

    invoke-virtual {p0}, Landroid/widget/TextView;->getTextScaleX()F

    move-result v0

    const/16 v1, 0xa

    int-to-float v1, v1

    mul-float v0, v0, v1

    iput v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00O:F

    invoke-virtual {p0}, Landroid/widget/TextView;->getLineHeight()I

    move-result v0

    iput v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo0:I

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    const-string v1, "paint"

    const/4 v2, 0x0

    if-nez v0, :cond_2

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_2
    invoke-virtual {p0}, Landroid/widget/TextView;->getCurrentTextColor()I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    if-nez v0, :cond_3

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_3
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextSize()F

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setMinWidth(I)V

    const-string v0, ""

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez v0, :cond_4

    const-string v0, "valueAnimator"

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    move-object v2, v0

    :goto_0
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->start()V

    iget v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOooo:I

    int-to-float v0, v0

    const/high16 v1, 0x42c80000    # 100.0f

    div-float/2addr v1, v0

    iput v1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo0:F

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 13
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/widget/EditText;->onDraw(Landroid/graphics/Canvas;)V

    iget-boolean v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo000:Z

    if-nez v0, :cond_9

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    const-string v1, "paint"

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_0
    const/16 v3, 0xff

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    iget v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo:F

    iget v4, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo0:F

    div-float/2addr v0, v4

    const/high16 v4, 0x3f800000    # 1.0f

    const-string v5, "charSequence"

    cmpl-float v0, v0, v4

    if-ltz v0, :cond_3

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoOO:Ljava/lang/CharSequence;

    if-nez v0, :cond_1

    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    iget v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo:F

    iget v4, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo0:F

    div-float/2addr v0, v4

    float-to-int v9, v0

    iget v10, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00O:F

    iget v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo0:I

    int-to-float v11, v0

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    if-nez v0, :cond_2

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v12, v2

    goto :goto_0

    :cond_2
    move-object v12, v0

    :goto_0
    const/4 v8, 0x0

    move-object v6, p1

    invoke-virtual/range {v6 .. v12}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    :cond_3
    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    if-nez v0, :cond_4

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v0, v2

    :cond_4
    int-to-float v3, v3

    iget v4, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo:F

    iget v6, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo0:F

    rem-float/2addr v4, v6

    div-float/2addr v4, v6

    mul-float v3, v3, v4

    float-to-int v3, v3

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    iget v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoo:F

    iget v3, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo0:F

    div-float/2addr v0, v3

    float-to-int v0, v0

    iget v3, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOooo:I

    if-ge v0, v3, :cond_9

    iget-object v3, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoOO:Ljava/lang/CharSequence;

    if-nez v3, :cond_5

    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v3, v2

    :cond_5
    invoke-interface {v3, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v7

    iget v3, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00O:F

    iget-object v4, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    if-nez v4, :cond_6

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v4, v2

    :cond_6
    iget-object v6, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoOO:Ljava/lang/CharSequence;

    if-nez v6, :cond_7

    invoke-static {v5}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v6, v2

    :cond_7
    const/4 v5, 0x0

    invoke-interface {v6, v5, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v0

    add-float v10, v3, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    const/high16 v3, 0x40000000    # 2.0f

    div-float v11, v0, v3

    iget-object v0, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO0:Landroid/graphics/Paint;

    if-nez v0, :cond_8

    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    move-object v12, v2

    goto :goto_1

    :cond_8
    move-object v12, v0

    :goto_1
    const/4 v8, 0x0

    const/4 v9, 0x1

    move-object v6, p1

    invoke-virtual/range {v6 .. v12}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V

    :cond_9
    return-void
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "changedView"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroid/widget/EditText;->onVisibilityChanged(Landroid/view/View;I)V

    iget-boolean p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOooO:Z

    if-nez p1, :cond_0

    return-void

    :cond_0
    const/4 p1, 0x0

    const-string v0, "valueAnimator"

    if-nez p2, :cond_2

    iget-object p2, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez p2, :cond_1

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    move-object p1, p2

    :goto_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->resume()V

    goto :goto_2

    :cond_2
    iget-object p2, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->OooOoO:Landroid/animation/ValueAnimator;

    if-nez p2, :cond_3

    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    move-object p1, p2

    :goto_1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->pause()V

    :goto_2
    return-void
.end method

.method public final setDuration(I)V
    .locals 0

    iput p1, p0, Lcom/roger/catloadinglibrary/GraduallyTextView;->Oooo00o:I

    return-void
.end method
