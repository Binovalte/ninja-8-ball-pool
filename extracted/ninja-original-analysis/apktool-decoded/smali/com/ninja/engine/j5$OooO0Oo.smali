.class public Lcom/ninja/engine/j5$OooO0Oo;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/j5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO:Landroid/graphics/Rect;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO00o:Lcom/ninja/engine/Iq;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/oOOoo00o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0OO:Landroid/graphics/ColorFilter;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0Oo:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o0:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0oO:Landroid/content/res/ColorStateList;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0oo:Landroid/graphics/PorterDuff$Mode;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0:F

.field public OooOO0O:F

.field public OooOO0o:F

.field public OooOOO:F

.field public OooOOO0:I

.field public OooOOOO:F

.field public OooOOOo:F

.field public OooOOo:I

.field public OooOOo0:I

.field public OooOOoo:I

.field public OooOo0:Z

.field public OooOo00:I

.field public OooOo0O:Landroid/graphics/Paint$Style;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Iq;Lcom/ninja/engine/oOOoo00o;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOOoo00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0Oo:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o0:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oO:Landroid/content/res/ColorStateList;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oo:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO:Landroid/graphics/Rect;

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0O:F

    const/16 v0, 0xff

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO0:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOO:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOo:F

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo0:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOoo:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo00:I

    iput-boolean v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0:Z

    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0O:Landroid/graphics/Paint$Style;

    iput-object p1, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO00o:Lcom/ninja/engine/Iq;

    iput-object p2, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oOOoo00o;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/j5$OooO0Oo;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/j5$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0Oo:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o0:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oO:Landroid/content/res/ColorStateList;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    iput-object v1, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oo:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO:Landroid/graphics/Rect;

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0O:F

    const/16 v0, 0xff

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO0:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOO:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOo:F

    const/4 v0, 0x0

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo0:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOoo:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo00:I

    iput-boolean v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0:Z

    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0O:Landroid/graphics/Paint$Style;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO00o:Lcom/ninja/engine/Iq;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO00o:Lcom/ninja/engine/Iq;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oOOoo00o;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oOOoo00o;

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0o:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0o:F

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0OO:Landroid/graphics/ColorFilter;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0OO:Landroid/graphics/ColorFilter;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0Oo:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0Oo:Landroid/content/res/ColorStateList;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o0:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o0:Landroid/content/res/ColorStateList;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oo:Landroid/graphics/PorterDuff$Mode;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oo:Landroid/graphics/PorterDuff$Mode;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oO:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0oO:Landroid/content/res/ColorStateList;

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO0:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO0:I

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0:F

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOoo:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOoo:I

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo0:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo0:I

    iget-boolean v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0:Z

    iput-boolean v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0:Z

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0O:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOO0O:F

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOO:F

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOO:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOO:F

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOo:F

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOOo:F

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOOo:I

    iget v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOo00:I

    iput v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo00:I

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o:Landroid/content/res/ColorStateList;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO0o:Landroid/content/res/ColorStateList;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0O:Landroid/graphics/Paint$Style;

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooOo0O:Landroid/graphics/Paint$Style;

    iget-object v0, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO:Landroid/graphics/Rect;

    if-eqz v0, :cond_0

    new-instance v0, Landroid/graphics/Rect;

    iget-object p1, p1, Lcom/ninja/engine/j5$OooO0Oo;->OooO:Landroid/graphics/Rect;

    invoke-direct {v0, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iput-object v0, p0, Lcom/ninja/engine/j5$OooO0Oo;->OooO:Landroid/graphics/Rect;

    :cond_0
    return-void
.end method


# virtual methods
.method public getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/j5;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/j5;-><init>(Lcom/ninja/engine/j5$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/j5;->OooO0o0(Lcom/ninja/engine/j5;Z)Z

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
