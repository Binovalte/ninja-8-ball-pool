.class public Lcom/ninja/engine/oO00oO0o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00oO0o$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00oO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public OooO00o:F

.field public OooO0O0:F

.field public OooO0OO:F

.field public OooO0Oo:Z


# direct methods
.method public constructor <init>(FF)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0Oo:Z

    .line 6
    .line 7
    iput p1, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO00o:F

    .line 8
    .line 9
    iput p2, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0O0:F

    .line 10
    .line 11
    iput p1, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0OO:F

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public value()F
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0Oo:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0OO:F

    .line 6
    .line 7
    iget v1, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0O0:F

    .line 8
    .line 9
    add-float/2addr v0, v1

    .line 10
    iput v0, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0OO:F

    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oO00oO0o$OooO0Oo;->OooO0OO:F

    .line 13
    .line 14
    return v0
.end method
