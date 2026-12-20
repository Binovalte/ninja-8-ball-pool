.class public final Lcom/ninja/engine/u6$OooO00o;
.super Lcom/ninja/engine/o0OO0oO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/u6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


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
.method public OooO0o(IILjava/nio/ByteBuffer;)Lcom/ninja/engine/u6$OooO00o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0OO0oO0;->OooO0O0(IILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public OooO0oO(I)Lcom/ninja/engine/u6;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/u6;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/u6;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/u6$OooO00o;->OooO0oo(Lcom/ninja/engine/u6;I)Lcom/ninja/engine/u6;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public OooO0oo(Lcom/ninja/engine/u6;I)Lcom/ninja/engine/u6;
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/o0OO0oO0;->OooO00o(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o0OO0oO0;->OooO0Oo:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    invoke-static {p2, v0}, Lcom/ninja/engine/u6;->OooOo(ILjava/nio/ByteBuffer;)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    iget-object v0, p0, Lcom/ninja/engine/o0OO0oO0;->OooO0Oo:Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/u6;->OooOo0O(ILjava/nio/ByteBuffer;)Lcom/ninja/engine/u6;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
