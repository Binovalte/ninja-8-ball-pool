.class public final Lcom/ninja/engine/oo00;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(I)I
    .locals 1
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    return p0

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/ArithmeticException;

    .line 5
    .line 6
    const-string v0, "Index overflow has happened"

    .line 7
    .line 8
    invoke-direct {p0, v0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/OooOOOo;Lcom/ninja/engine/oo000oo0;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/OooOOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OooOOOo;",
            "Lcom/ninja/engine/oo000oo0<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOOOo;->OooOOoo:Lcom/ninja/engine/oo000oo0;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    throw p0
.end method
