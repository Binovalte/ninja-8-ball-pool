.class public Lcom/ninja/engine/Iv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Bm;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Bm<",
        "Ljava/io/InputStream;",
        "Lcom/ninja/engine/pI;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/uc;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/uc<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/Bm;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Bm<",
            "Ljava/nio/ByteBuffer;",
            "Lcom/ninja/engine/pI;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/o00oooOO;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    const-string v1, "com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lcom/ninja/engine/uc;->OooO0oO(Ljava/lang/String;Ljava/lang/Object;)Lcom/ninja/engine/uc;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/Iv;->OooO0OO:Lcom/ninja/engine/uc;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Bm;Lcom/ninja/engine/o00oooOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Bm<",
            "Ljava/nio/ByteBuffer;",
            "Lcom/ninja/engine/pI;",
            ">;",
            "Lcom/ninja/engine/o00oooOO;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Iv;->OooO00o:Lcom/ninja/engine/Bm;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Iv;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 7
    .line 8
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
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/Iv;->OooO0OO(Ljava/io/InputStream;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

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
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Iv;->OooO0Oo(Ljava/io/InputStream;Lcom/ninja/engine/Bc;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Ljava/io/InputStream;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 1
    .param p1    # Ljava/io/InputStream;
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
            "Ljava/io/InputStream;",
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
    iget-object v0, p0, Lcom/ninja/engine/Iv;->OooO00o:Lcom/ninja/engine/Bm;

    .line 14
    .line 15
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/ninja/engine/Bm;->OooO00o(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public OooO0Oo(Ljava/io/InputStream;Lcom/ninja/engine/Bc;)Z
    .locals 1
    .param p1    # Ljava/io/InputStream;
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
    sget-object v0, Lcom/ninja/engine/Iv;->OooO0OO:Lcom/ninja/engine/uc;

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
    iget-object p2, p0, Lcom/ninja/engine/Iv;->OooO0O0:Lcom/ninja/engine/o00oooOO;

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
