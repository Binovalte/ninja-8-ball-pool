.class public final Lcom/ninja/engine/Dr;
.super Lcom/ninja/engine/o0OO0oO0;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0OO0oO0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO0o(ILjava/nio/ByteBuffer;)Lcom/ninja/engine/Dr;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/o0OO0oO0;->OooO0O0(IILjava/nio/ByteBuffer;)V

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0oO(I)S
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO0oO0;->OooO0Oo:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0oO0;->OooO00o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public OooO0oo(I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Dr;->OooO0oO(I)S

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0xffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p1, v0

    .line 9
    return p1
.end method
