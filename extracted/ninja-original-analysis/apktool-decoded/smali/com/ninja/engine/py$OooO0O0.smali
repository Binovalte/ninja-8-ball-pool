.class public Lcom/ninja/engine/py$OooO0O0;
.super Lcom/ninja/engine/ry;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/py;->OooO0oO(Landroid/content/Context;Landroid/text/TextPaint;Lcom/ninja/engine/ry;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/content/Context;

.field public final synthetic OooO0O0:Landroid/text/TextPaint;

.field public final synthetic OooO0OO:Lcom/ninja/engine/ry;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/py;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/py;Landroid/content/Context;Landroid/text/TextPaint;Lcom/ninja/engine/ry;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0Oo:Lcom/ninja/engine/py;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/py$OooO0O0;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0O0:Landroid/text/TextPaint;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0OO:Lcom/ninja/engine/ry;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/ry;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0OO:Lcom/ninja/engine/ry;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ry;->OooO00o(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Landroid/graphics/Typeface;Z)V
    .locals 3
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0Oo:Lcom/ninja/engine/py;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/py$OooO0O0;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0O0:Landroid/text/TextPaint;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2, p1}, Lcom/ninja/engine/py;->OooOOOo(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/py$OooO0O0;->OooO0OO:Lcom/ninja/engine/ry;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/ry;->OooO0O0(Landroid/graphics/Typeface;Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
