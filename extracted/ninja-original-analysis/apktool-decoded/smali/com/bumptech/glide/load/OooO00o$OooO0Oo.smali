.class public Lcom/bumptech/glide/load/OooO00o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/bumptech/glide/load/OooO00o$OooO0oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/bumptech/glide/load/OooO00o;->OooO0OO(Ljava/util/List;Ljava/nio/ByteBuffer;Lcom/ninja/engine/o00oooOO;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/nio/ByteBuffer;

.field public final synthetic OooO0O0:Lcom/ninja/engine/o00oooOO;


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;Lcom/ninja/engine/o00oooOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/OooO00o$OooO0Oo;->OooO00o:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/bumptech/glide/load/OooO00o$OooO0Oo;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/bumptech/glide/load/ImageHeaderParser;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/bumptech/glide/load/OooO00o$OooO0Oo;->OooO00o:Ljava/nio/ByteBuffer;

    iget-object v1, p0, Lcom/bumptech/glide/load/OooO00o$OooO0Oo;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    invoke-interface {p1, v0, v1}, Lcom/bumptech/glide/load/ImageHeaderParser;->OooO0Oo(Ljava/nio/ByteBuffer;Lcom/ninja/engine/o00oooOO;)I

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Lcom/bumptech/glide/load/OooO00o$OooO0Oo;->OooO00o:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Lcom/ninja/engine/o0OoOo;->OooO0Oo(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    return p1

    :catchall_0
    move-exception p1

    iget-object v0, p0, Lcom/bumptech/glide/load/OooO00o$OooO0Oo;->OooO00o:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Lcom/ninja/engine/o0OoOo;->OooO0Oo(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    throw p1
.end method
