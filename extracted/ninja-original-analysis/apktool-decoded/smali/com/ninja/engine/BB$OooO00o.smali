.class public Lcom/ninja/engine/BB$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/BB$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/BB;->OooOOo0(Lcom/ninja/engine/Iq;Lcom/ninja/engine/Iq;Landroid/graphics/RectF;Landroid/graphics/RectF;FFF)Lcom/ninja/engine/Iq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/graphics/RectF;

.field public final synthetic OooO0O0:Landroid/graphics/RectF;

.field public final synthetic OooO0OO:F

.field public final synthetic OooO0Oo:F

.field public final synthetic OooO0o0:F


# direct methods
.method public constructor <init>(Landroid/graphics/RectF;Landroid/graphics/RectF;FFF)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/BB$OooO00o;->OooO00o:Landroid/graphics/RectF;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0O0:Landroid/graphics/RectF;

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0OO:F

    .line 6
    .line 7
    iput p4, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0Oo:F

    .line 8
    .line 9
    iput p5, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0o0:F

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0OoO00;Lcom/ninja/engine/oO0OoO00;)Lcom/ninja/engine/oO0OoO00;
    .locals 3
    .param p1    # Lcom/ninja/engine/oO0OoO00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO00;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/BB$OooO00o;->OooO00o:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0OoO00;->OooO00o(Landroid/graphics/RectF;)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0O0:Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-interface {p2, v0}, Lcom/ninja/engine/oO0OoO00;->OooO00o(Landroid/graphics/RectF;)F

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget v0, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0OO:F

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0Oo:F

    .line 16
    .line 17
    iget v2, p0, Lcom/ninja/engine/BB$OooO00o;->OooO0o0:F

    .line 18
    .line 19
    invoke-static {p1, p2, v0, v1, v2}, Lcom/ninja/engine/BB;->OooOOO(FFFFF)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    new-instance p2, Lcom/ninja/engine/OooOOoo;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Lcom/ninja/engine/OooOOoo;-><init>(F)V

    .line 26
    .line 27
    .line 28
    return-object p2
.end method
