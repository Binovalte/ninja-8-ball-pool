.class public Lcom/ninja/engine/o0OoOoo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Bm;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Bm<",
        "Ljava/nio/ByteBuffer;",
        "Lcom/ninja/engine/pI;",
        ">;"
    }
.end annotation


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
.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:Lcom/ninja/engine/o0OOOo0;

.field public final OooO0OO:Lcom/ninja/engine/oo0o000o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    const-string v1, "com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lcom/ninja/engine/uc;->OooO0oO(Ljava/lang/String;Ljava/lang/Object;)Lcom/ninja/engine/uc;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/o0OoOoo0;->OooO0Oo:Lcom/ninja/engine/uc;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object v0

    invoke-virtual {v0}, Lcom/bumptech/glide/OooO00o;->OooO0oO()Lcom/ninja/engine/o00oooOO;

    move-result-object v0

    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object v1

    invoke-virtual {v1}, Lcom/bumptech/glide/OooO00o;->OooO0oo()Lcom/ninja/engine/o0OOOo0;

    move-result-object v1

    invoke-direct {p0, p1, v0, v1}, Lcom/ninja/engine/o0OoOoo0;-><init>(Landroid/content/Context;Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/o0OOOo0;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/o00oooOO;Lcom/ninja/engine/o0OOOo0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/o0OoOoo0;->OooO00o:Landroid/content/Context;

    iput-object p3, p0, Lcom/ninja/engine/o0OoOoo0;->OooO0O0:Lcom/ninja/engine/o0OOOo0;

    new-instance p1, Lcom/ninja/engine/oo0o000o;

    invoke-direct {p1, p3, p2}, Lcom/ninja/engine/oo0o000o;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    iput-object p1, p0, Lcom/ninja/engine/o0OoOoo0;->OooO0OO:Lcom/ninja/engine/oo0o000o;

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OoOoo0;->OooO0OO(Ljava/nio/ByteBuffer;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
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
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0OoOoo0;->OooO0Oo(Ljava/nio/ByteBuffer;Lcom/ninja/engine/Bc;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Ljava/nio/ByteBuffer;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 15
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteBuffer;",
            "II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "Lcom/ninja/engine/pI;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->remaining()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    new-array v2, v1, [B

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move-object/from16 v7, p1

    .line 10
    .line 11
    invoke-virtual {v7, v2, v3, v1}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    .line 14
    invoke-static {v2}, Lcom/bumptech/glide/integration/webp/WebpImage;->create([B)Lcom/bumptech/glide/integration/webp/WebpImage;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-virtual {v6}, Lcom/bumptech/glide/integration/webp/WebpImage;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v6}, Lcom/bumptech/glide/integration/webp/WebpImage;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    move/from16 v3, p2

    .line 27
    .line 28
    move/from16 v13, p3

    .line 29
    .line 30
    invoke-static {v1, v2, v3, v13}, Lcom/ninja/engine/kF;->OooO00o(IIII)I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    sget-object v1, Lcom/ninja/engine/vI;->OooOo00:Lcom/ninja/engine/uc;

    .line 35
    .line 36
    move-object/from16 v2, p4

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Lcom/ninja/engine/Bc;->OooO0OO(Lcom/ninja/engine/uc;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    move-object v9, v1

    .line 43
    check-cast v9, Lcom/ninja/engine/tI;

    .line 44
    .line 45
    new-instance v1, Lcom/ninja/engine/mI;

    .line 46
    .line 47
    iget-object v5, v0, Lcom/ninja/engine/o0OoOoo0;->OooO0OO:Lcom/ninja/engine/oo0o000o;

    .line 48
    .line 49
    move-object v4, v1

    .line 50
    invoke-direct/range {v4 .. v9}, Lcom/ninja/engine/mI;-><init>(Lcom/ninja/engine/oo0o00$OooO00o;Lcom/bumptech/glide/integration/webp/WebpImage;Ljava/nio/ByteBuffer;ILcom/ninja/engine/tI;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/ninja/engine/mI;->OooO0Oo()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/ninja/engine/mI;->OooO0OO()Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object v14

    .line 60
    if-nez v14, :cond_0

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    return-object v1

    .line 64
    :cond_0
    invoke-static {}, Lcom/ninja/engine/mE;->OooO0OO()Lcom/ninja/engine/mE;

    .line 65
    .line 66
    .line 67
    move-result-object v11

    .line 68
    new-instance v2, Lcom/ninja/engine/rI;

    .line 69
    .line 70
    new-instance v4, Lcom/ninja/engine/pI;

    .line 71
    .line 72
    iget-object v8, v0, Lcom/ninja/engine/o0OoOoo0;->OooO00o:Landroid/content/Context;

    .line 73
    .line 74
    iget-object v10, v0, Lcom/ninja/engine/o0OoOoo0;->OooO0O0:Lcom/ninja/engine/o0OOOo0;

    .line 75
    .line 76
    move-object v7, v4

    .line 77
    move-object v9, v1

    .line 78
    move/from16 v12, p2

    .line 79
    .line 80
    move/from16 v13, p3

    .line 81
    .line 82
    invoke-direct/range {v7 .. v14}, Lcom/ninja/engine/pI;-><init>(Landroid/content/Context;Lcom/ninja/engine/mI;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/EA;IILandroid/graphics/Bitmap;)V

    .line 83
    .line 84
    .line 85
    invoke-direct {v2, v4}, Lcom/ninja/engine/rI;-><init>(Lcom/ninja/engine/pI;)V

    .line 86
    .line 87
    .line 88
    return-object v2
.end method

.method public OooO0Oo(Ljava/nio/ByteBuffer;Lcom/ninja/engine/Bc;)Z
    .locals 1
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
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
    sget-object v0, Lcom/ninja/engine/o0OoOoo0;->OooO0Oo:Lcom/ninja/engine/uc;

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
