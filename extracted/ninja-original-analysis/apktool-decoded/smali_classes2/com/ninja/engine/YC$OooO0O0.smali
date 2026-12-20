.class public final Lcom/ninja/engine/YC$OooO0O0;
.super Lcom/ninja/engine/OooOoo;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/YC;->OooO0OO([J)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OooOoo<",
        "Lcom/ninja/engine/wD;",
        ">;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:[J


# direct methods
.method public constructor <init>([J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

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
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/xD;->OooOOO([J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0O0(J)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/xD;->OooO0oo([JJ)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/xD;->OooOO0o([JI)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public OooO0o0(J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/o0OoOoOo;->oO0OOooO([JJ)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0oO(J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/o0OoOoOo;->oO00ooO([JJ)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/wD;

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
    check-cast p1, Lcom/ninja/engine/wD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/wD;->ooOO()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/YC$OooO0O0;->OooO0O0(J)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/YC$OooO0O0;->OooO0OO(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/wD;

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
    check-cast p1, Lcom/ninja/engine/wD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/wD;->ooOO()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/YC$OooO0O0;->OooO0o0(J)I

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
    iget-object v0, p0, Lcom/ninja/engine/YC$OooO0O0;->OooOo0:[J

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/xD;->OooOOo0([J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/wD;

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
    check-cast p1, Lcom/ninja/engine/wD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/wD;->ooOO()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/YC$OooO0O0;->OooO0oO(J)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method
