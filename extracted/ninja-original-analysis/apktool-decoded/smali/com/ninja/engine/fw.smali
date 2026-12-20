.class public final Lcom/ninja/engine/fw;
.super Lcom/ninja/engine/o0OO0oO0;
.source "SourceFile"


# instance fields
.field public OooO0o0:Lcom/ninja/engine/XE;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0OO0oO0;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/ninja/engine/XE;->OooO0Oo()Lcom/ninja/engine/XE;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/ninja/engine/fw;->OooO0o0:Lcom/ninja/engine/XE;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO0o(IILjava/nio/ByteBuffer;)Lcom/ninja/engine/fw;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0OO0oO0;->OooO0O0(IILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public OooO0oO(I)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OO0oO0;->OooO00o(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o0OO0oO0;->OooO0Oo:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/fw;->OooO0o0:Lcom/ninja/engine/XE;

    .line 8
    .line 9
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/Ix;->OooO(ILjava/nio/ByteBuffer;Lcom/ninja/engine/XE;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
