.class public abstract Lcom/ninja/engine/oo0oooO0;
.super Lcom/ninja/engine/ooO0O0oO;
.source "SourceFile"


# instance fields
.field public OooO:F

.field public OooO0oO:I

.field public OooO0oo:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO0O0oO$OooO00o;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/ooO0O0oO$OooO00o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ooO0O0oO;-><init>(Ljava/lang/String;Lcom/ninja/engine/ooO0O0oO$OooO00o;)V

    .line 9
    .line 10
    .line 11
    const/high16 p1, -0x80000000

    .line 12
    .line 13
    iput p1, p0, Lcom/ninja/engine/oo0oooO0;->OooO0oO:I

    .line 14
    .line 15
    iput p1, p0, Lcom/ninja/engine/oo0oooO0;->OooO0oo:I

    .line 16
    .line 17
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 18
    .line 19
    iput p1, p0, Lcom/ninja/engine/oo0oooO0;->OooO:F

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooO0;->OooO0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooO0;->OooO0oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooO0;->OooO:F

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0oooO0;->OooO0oo:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0Oo:Ljava/util/Map;

    .line 4
    .line 5
    const-string v1, "end"

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooOO0O(F)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0oooO0;->OooO:F

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0Oo:Ljava/util/Map;

    .line 4
    .line 5
    const-string v1, "percent"

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public OooOO0o(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0oooO0;->OooO0oO:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0Oo:Ljava/util/Map;

    .line 4
    .line 5
    const-string v1, "start"

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method
