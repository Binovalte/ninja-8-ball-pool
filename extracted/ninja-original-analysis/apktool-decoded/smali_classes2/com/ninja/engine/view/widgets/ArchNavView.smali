.class public Lcom/ninja/engine/view/widgets/ArchNavView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field private density:F

.field private endTopDp:F

.field private final fillPaint:Landroid/graphics/Paint;

.field private final fillPath:Landroid/graphics/Path;

.field private peakDp:F

.field private final strokePaint:Landroid/graphics/Paint;

.field private final topPath:Landroid/graphics/Path;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPaint:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    const/high16 p1, 0x41e00000    # 28.0f

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->endTopDp:F

    const/high16 p1, 0x41200000    # 10.0f

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->peakDp:F

    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/ArchNavView;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPaint:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    const/high16 p1, 0x41e00000    # 28.0f

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->endTopDp:F

    const/high16 p1, 0x41200000    # 10.0f

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->peakDp:F

    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/ArchNavView;->init()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPaint:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    const/high16 p1, 0x41e00000    # 28.0f

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->endTopDp:F

    const/high16 p1, 0x41200000    # 10.0f

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->peakDp:F

    invoke-direct {p0}, Lcom/ninja/engine/view/widgets/ArchNavView;->init()V

    return-void
.end method

.method private buildPaths(II)V
    .locals 5

    iget v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->endTopDp:F

    invoke-direct {p0, v0}, Lcom/ninja/engine/view/widgets/ArchNavView;->dp(F)F

    move-result v0

    iget v1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->peakDp:F

    invoke-direct {p0, v1}, Lcom/ninja/engine/view/widgets/ArchNavView;->dp(F)F

    move-result v1

    int-to-float p1, p1

    const/high16 v2, 0x40000000    # 2.0f

    div-float v3, p1, v2

    mul-float v1, v1, v2

    sub-float/2addr v1, v0

    iget-object v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v0}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    invoke-virtual {v2, v3, v1, p1, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    iget-object v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    invoke-virtual {v2, v4, v0}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    invoke-virtual {v2, v3, v1, p1, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    int-to-float p2, p2

    invoke-virtual {v0, p1, p2}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    invoke-virtual {p1, v4, p2}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    return-void
.end method

.method private dp(F)F
    .locals 1

    iget v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->density:F

    mul-float p1, p1, v0

    return p1
.end method

.method private init()V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->density:F

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    const v1, 0x26ffffff

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    const/high16 v1, 0x3f800000    # 1.0f

    iget v2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->density:F

    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void
.end method


# virtual methods
.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPath:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->topPath:Landroid/graphics/Path;

    iget-object v1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->strokePaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 8

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/view/widgets/ArchNavView;->buildPaths(II)V

    iget-object p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->fillPaint:Landroid/graphics/Paint;

    new-instance p3, Landroid/graphics/LinearGradient;

    iget p4, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->peakDp:F

    invoke-direct {p0, p4}, Lcom/ninja/engine/view/widgets/ArchNavView;->dp(F)F

    move-result v2

    int-to-float v4, p2

    const v6, -0xff0edd0

    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v1, 0x0

    const/4 v3, 0x0

    const v5, -0x24e8e3c2

    move-object v0, p3

    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    return-void
.end method

.method public setArch(FF)V
    .locals 0

    iput p1, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->endTopDp:F

    iput p2, p0, Lcom/ninja/engine/view/widgets/ArchNavView;->peakDp:F

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    if-lez p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p2

    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/view/widgets/ArchNavView;->buildPaths(II)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method
