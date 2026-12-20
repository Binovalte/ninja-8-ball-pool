.class public final Lcom/ninja/engine/o0O000o0$OooO0O0;
.super Lcom/ninja/engine/OooOoo;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0O000o0;->OooOo0([S)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OooOoo<",
        "Ljava/lang/Short;",
        ">;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:[S


# direct methods
.method public constructor <init>([S)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OooOoo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public OooO0O0(S)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/o0OoOoOo;->o0OOooO0([SS)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(I)Ljava/lang/Short;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    aget-short p1, v0, p1

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OooO0o0(S)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/o0OoOoOo;->oO0OoOoO([SS)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0oO(S)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/o0OoOoOo;->oO00ooOO([SS)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Short;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->shortValue()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooO0O0(S)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooO0OO(I)Ljava/lang/Short;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Short;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->shortValue()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooO0o0(S)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooOo0:[S

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Short;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->shortValue()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O000o0$OooO0O0;->OooO0oO(S)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method
