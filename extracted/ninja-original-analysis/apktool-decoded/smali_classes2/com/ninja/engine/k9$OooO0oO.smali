.class public Lcom/ninja/engine/k9$OooO0oO;
.super Landroid/text/TextPaint;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/k9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/k9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k9;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k9$OooO0oO;->OooO00o:Lcom/ninja/engine/k9;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/text/TextPaint;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
