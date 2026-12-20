.class public Lcom/ninja/engine/oOOoOoO0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO0OO()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooO0Oo(FFFLcom/ninja/engine/Tq;)V
    .locals 0
    .param p4    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p2, 0x0

    .line 2
    invoke-virtual {p4, p1, p2}, Lcom/ninja/engine/Tq;->OooOOO(FF)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public OooO0o0(FFLcom/ninja/engine/Tq;)V
    .locals 1
    .param p3    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    div-float v0, p1, v0

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, p2, p3}, Lcom/ninja/engine/oOOoOoO0;->OooO0Oo(FFFLcom/ninja/engine/Tq;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
