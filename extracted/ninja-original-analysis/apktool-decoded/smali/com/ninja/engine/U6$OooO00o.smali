.class public Lcom/ninja/engine/U6$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0o0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/U6;->OooOoOO(ILjava/lang/String;I)Lcom/ninja/engine/oOO0o0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:F

.field public final synthetic OooO0O0:Lcom/ninja/engine/oOOoO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOoO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/U6$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOoO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/U6$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOoO;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/U6$OooO00o;->OooO00o:F

    .line 4
    .line 5
    float-to-double v1, v1

    .line 6
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO0O0(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    double-to-float v0, v0

    .line 11
    return v0
.end method

.method public getInterpolation(F)F
    .locals 3

    .line 1
    iput p1, p0, Lcom/ninja/engine/U6$OooO00o;->OooO00o:F

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/U6$OooO00o;->OooO0O0:Lcom/ninja/engine/oOOoO;

    .line 4
    .line 5
    float-to-double v1, p1

    .line 6
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oOOoO;->OooO00o(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    double-to-float p1, v0

    .line 11
    return p1
.end method
