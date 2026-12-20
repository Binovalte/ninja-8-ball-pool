.class public final Lcom/ninja/engine/yz$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/yz;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public static OooO00o(Lcom/ninja/engine/yz;)Z
    .locals 2
    .param p0    # Lcom/ninja/engine/yz;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/yz;->OooO0Oo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOo00o0;->OooooOO(J)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static OooO0O0(Lcom/ninja/engine/yz;)Z
    .locals 2
    .param p0    # Lcom/ninja/engine/yz;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/yz;->OooO0Oo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOo00o0;->OooooOO(J)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    xor-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    return p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/yz;J)Lcom/ninja/engine/yz;
    .locals 0
    .param p0    # Lcom/ninja/engine/yz;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p1, p2}, Lcom/ninja/engine/oOOo00o0;->o0Oo0oo(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/yz;->OooO0O0(J)Lcom/ninja/engine/yz;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooO0Oo(Lcom/ninja/engine/yz;J)Lcom/ninja/engine/yz;
    .locals 2
    .param p0    # Lcom/ninja/engine/yz;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o000o0o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/ninja/engine/o000o0o;-><init>(Lcom/ninja/engine/yz;JLcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
