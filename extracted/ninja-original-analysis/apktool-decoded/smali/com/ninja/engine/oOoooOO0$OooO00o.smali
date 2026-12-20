.class public Lcom/ninja/engine/oOoooOO0$OooO00o;
.super Lcom/ninja/engine/oOoooOO0$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoooOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static final synthetic OooO0o:Z

.field public static final OooO0o0:Lcom/ninja/engine/oOoooOO0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoooOO0$OooO00o;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/oOoooOO0;->OooO00o()Lcom/ninja/engine/Mk;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2, v2}, Lcom/ninja/engine/oOoooOO0$OooO00o;-><init>(Lcom/ninja/engine/Mk;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/ninja/engine/oOoooOO0$OooO00o;->OooO0o0:Lcom/ninja/engine/oOoooOO0$OooO00o;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Mk;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/ninja/engine/oOoooOO0$OooO0oo;-><init>(Lcom/ninja/engine/Mk;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0Oo()Lcom/ninja/engine/oOoooOO0$OooO00o;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOoooOO0$OooO00o;->OooO0o0:Lcom/ninja/engine/oOoooOO0$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO00o(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 4

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 7
    .line 8
    iget v2, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO00o;->OooO0O0()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-interface {v1, v2, v3}, Lcom/ninja/engine/Mk;->OooOO0O(II)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

.method public bridge synthetic OooO0O0()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOoooOO0$OooO0oo;->OooO0O0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooO0OO()Ljava/nio/ByteBuffer;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/Mk;->OooOO0()[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 14
    .line 15
    .line 16
    iget v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO00o;->OooO0O0()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    add-int/2addr v1, v2

    .line 23
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method

.method public OooO0o()[B
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO00o;->OooO0O0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [B

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_0

    .line 9
    .line 10
    iget-object v3, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 11
    .line 12
    iget v4, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 13
    .line 14
    add-int/2addr v4, v2

    .line 15
    invoke-interface {v3, v4}, Lcom/ninja/engine/Mk;->get(I)B

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    aput-byte v3, v1, v2

    .line 20
    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object v1
.end method

.method public OooO0o0(I)B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 4
    .line 5
    add-int/2addr v1, p1

    .line 6
    invoke-interface {v0, v1}, Lcom/ninja/engine/Mk;->get(I)B

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO00o:Lcom/ninja/engine/Mk;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oOoooOO0$OooO0o;->OooO0O0:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooOO0$OooO00o;->OooO0O0()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-interface {v0, v1, v2}, Lcom/ninja/engine/Mk;->OooOO0O(II)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
