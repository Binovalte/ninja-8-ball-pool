.class public final Lcom/ninja/engine/oO0oO0O$OooO0O0;
.super Lcom/ninja/engine/j5$OooO0Oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0oO0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooOo0o:Landroid/graphics/RectF;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Iq;Landroid/graphics/RectF;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Iq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/RectF;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/j5$OooO0Oo;-><init>(Lcom/ninja/engine/Iq;Lcom/ninja/engine/oOOoo00o;)V

    iput-object p2, p0, Lcom/ninja/engine/oO0oO0O$OooO0O0;->OooOo0o:Landroid/graphics/RectF;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/Iq;Landroid/graphics/RectF;Lcom/ninja/engine/oO0oO0O$OooO00o;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oO0oO0O$OooO0O0;-><init>(Lcom/ninja/engine/Iq;Landroid/graphics/RectF;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO0oO0O$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0oO0O$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/j5$OooO0Oo;-><init>(Lcom/ninja/engine/j5$OooO0Oo;)V

    iget-object p1, p1, Lcom/ninja/engine/oO0oO0O$OooO0O0;->OooOo0o:Landroid/graphics/RectF;

    iput-object p1, p0, Lcom/ninja/engine/oO0oO0O$OooO0O0;->OooOo0o:Landroid/graphics/RectF;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oO0oO0O$OooO0O0;Lcom/ninja/engine/oO0oO0O$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO0oO0O$OooO0O0;-><init>(Lcom/ninja/engine/oO0oO0O$OooO0O0;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/oO0oO0O$OooO0O0;)Landroid/graphics/RectF;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oO0oO0O$OooO0O0;->OooOo0o:Landroid/graphics/RectF;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0oO0O;->o0000O00(Lcom/ninja/engine/oO0oO0O$OooO0O0;)Lcom/ninja/engine/oO0oO0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/j5;->invalidateSelf()V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
