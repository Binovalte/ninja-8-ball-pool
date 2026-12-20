.class public Lcom/ninja/engine/nd$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/palette/graphics/Palette$PaletteAsyncListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/nd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/nd;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/nd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/nd$OooO00o;->OooO00o:Lcom/ninja/engine/nd;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/palette/graphics/Palette;)V
    .locals 1
    .param p1    # Landroidx/palette/graphics/Palette;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/nd$OooO00o;->OooO00o:Lcom/ninja/engine/nd;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/nd;->OooO0Oo(Lcom/ninja/engine/nd;Landroidx/palette/graphics/Palette;)Landroidx/palette/graphics/Palette;

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/nd$OooO00o;->OooO00o:Lcom/ninja/engine/nd;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooO0O0(Lcom/ninja/engine/nd;)Landroidx/palette/graphics/Palette;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/ninja/engine/nd$OooO00o;->OooO00o:Lcom/ninja/engine/nd;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooO0O0(Lcom/ninja/engine/nd;)Landroidx/palette/graphics/Palette;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette;->getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroidx/palette/graphics/Palette$Swatch;->getRgb()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {p1, v0}, Lcom/ninja/engine/nd;->OooO0o(Lcom/ninja/engine/nd;I)I

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/ninja/engine/nd$OooO00o;->OooO00o:Lcom/ninja/engine/nd;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooO0oO(Lcom/ninja/engine/nd;)Lcom/ninja/engine/nd$OooO0O0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/16 v0, 0x101

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method
