.class public final Lcom/ninja/engine/YC$OooO0Oo;
.super Lcom/ninja/engine/OooOoo;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/YC;->OooO0Oo([S)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OooOoo<",
        "Lcom/ninja/engine/MD;",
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
    iput-object p1, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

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
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/ND;->OooOOO([S)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0O0(S)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/ND;->OooO0oo([SS)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(I)S
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/ND;->OooOO0o([SI)S

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0o0(S)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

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
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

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
    instance-of v0, p1, Lcom/ninja/engine/MD;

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
    check-cast p1, Lcom/ninja/engine/MD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/MD;->Ooooooo()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/YC$OooO0Oo;->OooO0O0(S)Z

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/YC$OooO0Oo;->OooO0OO(I)S

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/MD;->OooO0Oo(S)Lcom/ninja/engine/MD;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/MD;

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
    check-cast p1, Lcom/ninja/engine/MD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/MD;->Ooooooo()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/YC$OooO0Oo;->OooO0o0(S)I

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
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0Oo;->OooOo0:[S

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/ND;->OooOOo0([S)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/MD;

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
    check-cast p1, Lcom/ninja/engine/MD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/MD;->Ooooooo()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/YC$OooO0Oo;->OooO0oO(S)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method
