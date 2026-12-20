.class public final Lcom/ninja/engine/ooOOOoOO;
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
.method public OooO0o(ILjava/nio/ByteBuffer;)Lcom/ninja/engine/ooOOOoOO;
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/o0OO0oO0;->OooO0O0(IILjava/nio/ByteBuffer;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0oO(I)J
    .locals 2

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
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getLong(I)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method
