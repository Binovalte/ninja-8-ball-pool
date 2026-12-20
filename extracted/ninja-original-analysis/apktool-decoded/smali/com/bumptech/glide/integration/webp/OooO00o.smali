.class public Lcom/bumptech/glide/integration/webp/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/integration/webp/OooO00o$OooO0Oo;,
        Lcom/bumptech/glide/integration/webp/OooO00o$OooO0O0;,
        Lcom/bumptech/glide/integration/webp/OooO00o$OooO00o;,
        Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;,
        Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x8

.field public static final OooO00o:I = 0x15

.field public static final OooO0O0:I = 0x52494646

.field public static final OooO0OO:I = 0x57454250

.field public static final OooO0Oo:I = 0x56503820

.field public static final OooO0o:I = 0x56503858

.field public static final OooO0o0:I = 0x5650384c

.field public static final OooO0oO:I = 0x10

.field public static final OooO0oo:I = 0x2

.field public static final OooOO0:Ljava/lang/String; = "UklGRkoAAABXRUJQVlA4WAoAAAAQAAAAAAAAAAAAQUxQSAwAAAARBxAR/Q9ERP8DAABWUDggGAAAABQBAJ0BKgEAAQAAAP4AAA3AAP7mtQAAAA=="

.field public static final OooOO0O:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO0oO()Z

    move-result v0

    sput-boolean v0, Lcom/bumptech/glide/integration/webp/OooO00o;->OooOO0O:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-eq p0, v0, :cond_1

    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0O:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-eq p0, v0, :cond_1

    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0o:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-eq p0, v0, :cond_1

    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-eq p0, v0, :cond_1

    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoO0:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static OooO00o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO00o()I

    move-result v0

    shl-int/lit8 v0, v0, 0x10

    const/high16 v1, -0x10000

    and-int/2addr v0, v1

    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO00o()I

    move-result v2

    const v3, 0xffff

    and-int/2addr v2, v3

    or-int/2addr v0, v2

    const v2, 0x52494646

    if-eq v0, v2, :cond_0

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoOO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_0
    const-wide/16 v4, 0x4

    invoke-interface {p0, v4, v5}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->skip(J)J

    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO00o()I

    move-result v0

    shl-int/lit8 v0, v0, 0x10

    and-int/2addr v0, v1

    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO00o()I

    move-result v2

    and-int/2addr v2, v3

    or-int/2addr v0, v2

    const v2, 0x57454250

    if-eq v0, v2, :cond_1

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoOO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_1
    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO00o()I

    move-result v0

    shl-int/lit8 v0, v0, 0x10

    and-int/2addr v0, v1

    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO00o()I

    move-result v1

    and-int/2addr v1, v3

    or-int/2addr v0, v1

    const v1, 0x56503820

    if-ne v0, v1, :cond_2

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_2
    const v1, 0x5650384c

    if-ne v0, v1, :cond_4

    invoke-interface {p0, v4, v5}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->skip(J)J

    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO0Oo()I

    move-result p0

    and-int/lit8 p0, p0, 0x8

    if-eqz p0, :cond_3

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0o:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    goto :goto_0

    :cond_3
    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0O:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    :goto_0
    return-object p0

    :cond_4
    const v1, 0x56503858

    if-ne v0, v1, :cond_7

    invoke-interface {p0, v4, v5}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->skip(J)J

    invoke-interface {p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;->OooO0Oo()I

    move-result p0

    and-int/lit8 v0, p0, 0x2

    if-eqz v0, :cond_5

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_5
    and-int/lit8 p0, p0, 0x10

    if-eqz p0, :cond_6

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoO0:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_6
    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_7
    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoOO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0
.end method

.method public static OooO0O0(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoOO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/io/InputStream;->markSupported()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Lcom/ninja/engine/fl;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/fl;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V

    .line 15
    .line 16
    .line 17
    move-object p0, v0

    .line 18
    :cond_1
    const/16 p1, 0x15

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/io/InputStream;->mark(I)V

    .line 21
    .line 22
    .line 23
    :try_start_0
    new-instance p1, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0Oo;

    .line 24
    .line 25
    invoke-static {p0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/io/InputStream;

    .line 30
    .line 31
    invoke-direct {p1, v0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0Oo;-><init>(Ljava/io/InputStream;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO00o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    invoke-virtual {p0}, Ljava/io/InputStream;->reset()V

    .line 39
    .line 40
    .line 41
    return-object p1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    invoke-virtual {p0}, Ljava/io/InputStream;->reset()V

    .line 44
    .line 45
    .line 46
    throw p1
.end method

.method public static OooO0OO(Ljava/nio/ByteBuffer;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    sget-object p0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoOO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    return-object p0

    :cond_0
    new-instance v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0O0;

    invoke-static {p0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/nio/ByteBuffer;

    invoke-direct {v0, p0}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0O0;-><init>(Ljava/nio/ByteBuffer;)V

    invoke-static {v0}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO00o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    move-result-object p0

    return-object p0
.end method

.method public static OooO0Oo([B)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p0

    const/4 v1, 0x0

    invoke-static {p0, v1, v0}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO0o0([BII)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    move-result-object p0

    return-object p0
.end method

.method public static OooO0o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static OooO0o0([BII)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO00o;

    invoke-direct {v0, p0, p1, p2}, Lcom/bumptech/glide/integration/webp/OooO00o$OooO00o;-><init>([BII)V

    invoke-static {v0}, Lcom/bumptech/glide/integration/webp/OooO00o;->OooO00o(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0OO;)Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    move-result-object p0

    return-object p0
.end method

.method public static OooO0oO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public static OooO0oo(Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOoOO:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-eq p0, v0, :cond_0

    sget-object v0, Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;->OooOo0:Lcom/bumptech/glide/integration/webp/OooO00o$OooO0o0;

    if-eq p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method
