.class public Lcom/ninja/engine/o00O0o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0Oo:Lcom/ninja/engine/uc;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/uc<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o00oooOO;

.field public final OooO0O0:Lcom/ninja/engine/o0OOOo0;

.field public final OooO0OO:Lcom/ninja/engine/oo0o000o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    const-string v1, "com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lcom/ninja/engine/uc;->OooO0oO(Ljava/lang/String;Ljava/lang/Object;)Lcom/ninja/engine/uc;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/o00O0o;->OooO0Oo:Lcom/ninja/engine/uc;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/o0OOOo0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o00O0o;->OooO00o:Lcom/ninja/engine/o00oooOO;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o00O0o;->OooO0O0:Lcom/ninja/engine/o0OOOo0;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/oo0o000o;

    .line 9
    .line 10
    invoke-direct {v0, p2, p1}, Lcom/ninja/engine/oo0o000o;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/o00O0o;->OooO0OO:Lcom/ninja/engine/oo0o000o;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/io/InputStream;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/kF;->OooO0O0(Ljava/io/InputStream;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o00O0o;->OooO0O0(Ljava/nio/ByteBuffer;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public OooO0O0(Ljava/nio/ByteBuffer;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    new-array v0, p4, [B

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, v1, p4}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lcom/bumptech/glide/integration/webp/WebpImage;->create([B)Lcom/bumptech/glide/integration/webp/WebpImage;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    invoke-virtual {p4}, Lcom/bumptech/glide/integration/webp/WebpImage;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p4}, Lcom/bumptech/glide/integration/webp/WebpImage;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-static {v0, v1, p2, p3}, Lcom/ninja/engine/kF;->OooO00o(IIII)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    new-instance p3, Lcom/ninja/engine/mI;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/ninja/engine/o00O0o;->OooO0OO:Lcom/ninja/engine/oo0o000o;

    .line 30
    .line 31
    invoke-direct {p3, v0, p4, p1, p2}, Lcom/ninja/engine/mI;-><init>(Lcom/ninja/engine/oo0o00$OooO00o;Lcom/bumptech/glide/integration/webp/WebpImage;Ljava/nio/ByteBuffer;I)V

    .line 32
    .line 33
    .line 34
    :try_start_0
    invoke-virtual {p3}, Lcom/ninja/engine/mI;->OooO0Oo()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3}, Lcom/ninja/engine/mI;->OooO0OO()Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, Lcom/ninja/engine/o00O0o;->OooO0O0:Lcom/ninja/engine/o0OOOo0;

    .line 42
    .line 43
    invoke-static {p1, p2}, Lcom/ninja/engine/o0OOOoO0;->OooO0o0(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/o0OOOoO0;

    .line 44
    .line 45
    .line 46
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    invoke-virtual {p3}, Lcom/ninja/engine/mI;->clear()V

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    invoke-virtual {p3}, Lcom/ninja/engine/mI;->clear()V

    .line 53
    .line 54
    .line 55
    throw p1
.end method

.method public OooO0OO(Ljava/io/InputStream;Lcom/ninja/engine/Bc;)Z
    .locals 1
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00O0o;->OooO0Oo:Lcom/ninja/engine/uc;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/o00O0o;->OooO00o:Lcom/ninja/engine/o00oooOO;

    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO0O0(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO0o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public OooO0Oo(Ljava/nio/ByteBuffer;Lcom/ninja/engine/Bc;)Z
    .locals 1
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o00O0o;->OooO0Oo:Lcom/ninja/engine/uc;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO0OO(Ljava/nio/ByteBuffer;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO0o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1
.end method
