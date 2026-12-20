.class public final Lcom/ninja/engine/oO0OO0Oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0OO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public static synthetic OooO00o(Lcom/ninja/engine/oO0OO0Oo;Lcom/ninja/engine/oo0OO;Lcom/ninja/engine/oooO00O;ILjava/lang/Object;)Lcom/ninja/engine/o0o00;
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/oooO00O;->OooOo0O:Lcom/ninja/engine/oooO00O;

    .line 8
    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/oO0OO0Oo;->OooO0OO(Lcom/ninja/engine/oo0OO;Lcom/ninja/engine/oooO00O;)Lcom/ninja/engine/o0o00;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: callsInPlace"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method
