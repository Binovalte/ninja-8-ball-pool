.class public Lcom/ninja/engine/Vg$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Vg$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Landroid/text/TextPaint;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Landroid/text/TextDirectionHeuristic;

.field public OooO0OO:I

.field public OooO0Oo:I


# direct methods
.method public constructor <init>(Landroid/text/TextPaint;)V
    .locals 1
    .param p1    # Landroid/text/TextPaint;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO00o:Landroid/text/TextPaint;

    .line 5
    .line 6
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v0, 0x17

    .line 9
    .line 10
    if-lt p1, v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0OO:I

    .line 14
    .line 15
    iput p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0Oo:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    iput p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0Oo:I

    .line 20
    .line 21
    iput p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0OO:I

    .line 22
    .line 23
    :goto_0
    sget-object p1, Landroid/text/TextDirectionHeuristics;->FIRSTSTRONG_LTR:Landroid/text/TextDirectionHeuristic;

    .line 24
    .line 25
    iput-object p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0O0:Landroid/text/TextDirectionHeuristic;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/Vg$OooO0O0;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Vg$OooO0O0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO00o:Landroid/text/TextPaint;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0O0:Landroid/text/TextDirectionHeuristic;

    .line 6
    .line 7
    iget v3, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0OO:I

    .line 8
    .line 9
    iget v4, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0Oo:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/Vg$OooO0O0;-><init>(Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;II)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public OooO0O0(I)Lcom/ninja/engine/Vg$OooO0O0$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0OO:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0OO(I)Lcom/ninja/engine/Vg$OooO0O0$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/am;
        value = 0x17
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0Oo:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(Landroid/text/TextDirectionHeuristic;)Lcom/ninja/engine/Vg$OooO0O0$OooO00o;
    .locals 0
    .param p1    # Landroid/text/TextDirectionHeuristic;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Vg$OooO0O0$OooO00o;->OooO0O0:Landroid/text/TextDirectionHeuristic;

    .line 2
    .line 3
    return-object p0
.end method
