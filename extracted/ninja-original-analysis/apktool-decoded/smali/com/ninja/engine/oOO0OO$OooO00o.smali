.class public Lcom/ninja/engine/oOO0OO$OooO00o;
.super Lcom/ninja/engine/oo0OOOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0OOOO<",
        "Lcom/ninja/engine/oOO0OO<",
        "*>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo0OOOO;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO0O0(Ljava/lang/Object;)F
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oOO0OO;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOO0OO$OooO00o;->OooO0Oo(Lcom/ninja/engine/oOO0OO;)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic OooO0OO(Ljava/lang/Object;F)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oOO0OO;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOO0OO$OooO00o;->OooO0o0(Lcom/ninja/engine/oOO0OO;F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/oOO0OO;)F
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO0OO<",
            "*>;)F"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oOO0OO;->OooOoO0(Lcom/ninja/engine/oOO0OO;)F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x461c4000    # 10000.0f

    .line 6
    .line 7
    .line 8
    mul-float p1, p1, v0

    .line 9
    .line 10
    return p1
.end method

.method public OooO0o0(Lcom/ninja/engine/oOO0OO;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO0OO<",
            "*>;F)V"
        }
    .end annotation

    .line 1
    const v0, 0x461c4000    # 10000.0f

    .line 2
    .line 3
    .line 4
    div-float/2addr p2, v0

    .line 5
    invoke-static {p1, p2}, Lcom/ninja/engine/oOO0OO;->OooOoO(Lcom/ninja/engine/oOO0OO;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
