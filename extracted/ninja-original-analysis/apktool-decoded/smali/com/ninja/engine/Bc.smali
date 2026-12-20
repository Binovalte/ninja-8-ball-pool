.class public final Lcom/ninja/engine/Bc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooooOoO;


# instance fields
.field public final OooO0OO:Lcom/ninja/engine/o00ooo0o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00ooo0o<",
            "Lcom/ninja/engine/uc<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0o0o00O;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/ninja/engine/o0o0o00O;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 10
    .line 11
    return-void
.end method

.method public static OooO0oO(Lcom/ninja/engine/uc;Ljava/lang/Object;Ljava/security/MessageDigest;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/security/MessageDigest;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/uc<",
            "TT;>;",
            "Ljava/lang/Object;",
            "Ljava/security/MessageDigest;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/uc;->OooO0oo(Ljava/lang/Object;Ljava/security/MessageDigest;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO0O0(Ljava/security/MessageDigest;)V
    .locals 3
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 3
    .line 4
    invoke-virtual {v1}, Lcom/ninja/engine/gt;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lcom/ninja/engine/gt;->OooO(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/uc;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Lcom/ninja/engine/gt;->OooOOO0(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-static {v1, v2, p1}, Lcom/ninja/engine/Bc;->OooO0oO(Lcom/ninja/engine/uc;Ljava/lang/Object;Ljava/security/MessageDigest;)V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/uc<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooo0o;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/uc;->OooO0Oo()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    return-object p1
.end method

.method public OooO0Oo(Lcom/ninja/engine/Bc;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->OooOO0(Lcom/ninja/engine/gt;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0o(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/Bc;
    .locals 1
    .param p1    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/uc<",
            "TT;>;TT;)",
            "Lcom/ninja/engine/Bc;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o0(Lcom/ninja/engine/uc;)Lcom/ninja/engine/Bc;
    .locals 1
    .param p1    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/uc<",
            "*>;)",
            "Lcom/ninja/engine/Bc;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooo0o;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/Bc;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/Bc;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/gt;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Options{values="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Bc;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x7d

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
