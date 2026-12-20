.class public Lcom/ninja/engine/gH$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/gH;->OooO0o(Landroid/content/Context;)Landroid/view/animation/Interpolator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOOoO;

.field public final synthetic OooO0O0:Lcom/ninja/engine/gH;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/gH;Lcom/ninja/engine/oOOoO;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/gH$OooO00o;->OooO0O0:Lcom/ninja/engine/gH;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/gH$OooO00o;->OooO00o:Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getInterpolation(F)F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gH$OooO00o;->OooO00o:Lcom/ninja/engine/oOOoO;

    .line 2
    .line 3
    float-to-double v1, p1

    .line 4
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    double-to-float p1, v0

    .line 9
    return p1
.end method
