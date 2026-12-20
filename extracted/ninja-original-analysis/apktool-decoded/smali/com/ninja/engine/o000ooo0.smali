.class public final Lcom/ninja/engine/o000ooo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooooOoO;


# instance fields
.field public final OooO0OO:I

.field public final OooO0Oo:Lcom/ninja/engine/ooooOoO;


# direct methods
.method public constructor <init>(ILcom/ninja/engine/ooooOoO;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/o000ooo0;->OooO0OO:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o000ooo0;->OooO0Oo:Lcom/ninja/engine/ooooOoO;

    .line 7
    .line 8
    return-void
.end method

.method public static OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/ooooOoO;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00oOooo;->OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/ooooOoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 14
    .line 15
    and-int/lit8 p0, p0, 0x30

    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/o000ooo0;

    .line 18
    .line 19
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/o000ooo0;-><init>(ILcom/ninja/engine/ooooOoO;)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method


# virtual methods
.method public OooO0O0(Ljava/security/MessageDigest;)V
    .locals 2
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000ooo0;->OooO0Oo:Lcom/ninja/engine/ooooOoO;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/ooooOoO;->OooO0O0(Ljava/security/MessageDigest;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Lcom/ninja/engine/o000ooo0;->OooO0OO:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o000ooo0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/ninja/engine/o000ooo0;

    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/o000ooo0;->OooO0OO:I

    .line 9
    .line 10
    iget v2, p1, Lcom/ninja/engine/o000ooo0;->OooO0OO:I

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/o000ooo0;->OooO0Oo:Lcom/ninja/engine/ooooOoO;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/ninja/engine/o000ooo0;->OooO0Oo:Lcom/ninja/engine/ooooOoO;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lcom/ninja/engine/ooooOoO;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000ooo0;->OooO0Oo:Lcom/ninja/engine/ooooOoO;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/o000ooo0;->OooO0OO:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/dF;->OooOOo(Ljava/lang/Object;I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
