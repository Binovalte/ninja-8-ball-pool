.class public Lcom/ninja/engine/vI;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/vI$OooO0Oo;,
        Lcom/ninja/engine/vI$OooO0o0;,
        Lcom/ninja/engine/vI$OooO00o;,
        Lcom/ninja/engine/vI$OooO0OO;,
        Lcom/ninja/engine/vI$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/uc;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/uc<",
            "Lcom/ninja/engine/tI;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooO:Lcom/ninja/engine/Ml;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO00o:Lcom/ninja/engine/mI;

.field public final OooO0O0:Landroid/os/Handler;

.field public final OooO0OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/vI$OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Lcom/ninja/engine/Sl;

.field public OooO0o:Z

.field public final OooO0o0:Lcom/ninja/engine/o0OOOo0;

.field public OooO0oO:Z

.field public OooO0oo:Z

.field public OooOO0:Lcom/ninja/engine/vI$OooO00o;

.field public OooOO0O:Z

.field public OooOO0o:Lcom/ninja/engine/vI$OooO00o;

.field public OooOOO:Lcom/ninja/engine/EA;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOO0:Landroid/graphics/Bitmap;

.field public OooOOOO:Lcom/ninja/engine/vI$OooO00o;

.field public OooOOOo:Lcom/ninja/engine/vI$OooO0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOOo:I

.field public OooOOo0:I

.field public OooOOoo:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com.bumptech.glide.integration.webp.decoder.WebpFrameLoader.CacheStrategy"

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/tI;->OooO0Oo:Lcom/ninja/engine/tI;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/uc;->OooO0oO(Ljava/lang/String;Ljava/lang/Object;)Lcom/ninja/engine/uc;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/vI;->OooOo00:Lcom/ninja/engine/uc;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/mI;IILcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/OooO00o;",
            "Lcom/ninja/engine/mI;",
            "II",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooO0oo()Lcom/ninja/engine/o0OOOo0;

    move-result-object v1

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooOO0()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    move-result-object v2

    invoke-virtual {p1}, Lcom/bumptech/glide/OooO00o;->OooOO0()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    move-result-object p1

    invoke-static {p1, p3, p4}, Lcom/ninja/engine/vI;->OooOO0O(Lcom/ninja/engine/Sl;II)Lcom/ninja/engine/Ml;

    move-result-object v5

    const/4 v4, 0x0

    move-object v0, p0

    move-object v3, p2

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/vI;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/Sl;Lcom/ninja/engine/mI;Landroid/os/Handler;Lcom/ninja/engine/Ml;Lcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/Sl;Lcom/ninja/engine/mI;Landroid/os/Handler;Lcom/ninja/engine/Ml;Lcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/Sl;",
            "Lcom/ninja/engine/mI;",
            "Landroid/os/Handler;",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0oO:Z

    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0oo:Z

    iput-object p2, p0, Lcom/ninja/engine/vI;->OooO0Oo:Lcom/ninja/engine/Sl;

    if-nez p4, :cond_0

    new-instance p4, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    new-instance v0, Lcom/ninja/engine/vI$OooO0OO;

    invoke-direct {v0, p0}, Lcom/ninja/engine/vI$OooO0OO;-><init>(Lcom/ninja/engine/vI;)V

    invoke-direct {p4, p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/vI;->OooO0o0:Lcom/ninja/engine/o0OOOo0;

    iput-object p4, p0, Lcom/ninja/engine/vI;->OooO0O0:Landroid/os/Handler;

    iput-object p5, p0, Lcom/ninja/engine/vI;->OooO:Lcom/ninja/engine/Ml;

    iput-object p3, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    invoke-virtual {p0, p6, p7}, Lcom/ninja/engine/vI;->OooOOo0(Lcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static OooOO0O(Lcom/ninja/engine/Sl;II)Lcom/ninja/engine/Ml;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Sl;",
            "II)",
            "Lcom/ninja/engine/Ml<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/Sl;->OooOo()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/ninja/engine/oOO0oo0o;->OooO0O0:Lcom/ninja/engine/oOO0oo0o;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/Vl;->o0000o(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/Vl;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->o0000OOo(Z)Lcom/ninja/engine/o0OOooO0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o000000O(II)Lcom/ninja/engine/o0OOooO0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/vI;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO00o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOOOo()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOo0()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOO0:Lcom/ninja/engine/vI$OooO00o;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/vI;->OooO0Oo:Lcom/ninja/engine/Sl;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/ninja/engine/vI;->OooOO0:Lcom/ninja/engine/vI$OooO00o;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOO0o:Lcom/ninja/engine/vI$OooO00o;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lcom/ninja/engine/vI;->OooO0Oo:Lcom/ninja/engine/Sl;

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/ninja/engine/vI;->OooOO0o:Lcom/ninja/engine/vI$OooO00o;

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v2, p0, Lcom/ninja/engine/vI;->OooO0Oo:Lcom/ninja/engine/Sl;

    .line 40
    .line 41
    invoke-virtual {v2, v0}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 45
    .line 46
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->clear()V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooOO0O:Z

    .line 53
    .line 54
    return-void
.end method

.method public OooO0O0()Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooOO0o()Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public OooO0OO()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOO0:Lcom/ninja/engine/vI$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/vI$OooO00o;->OooO00o()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOO0:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOO0:Lcom/ninja/engine/vI$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lcom/ninja/engine/vI$OooO00o;->OooOo0o:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, -0x1

    .line 9
    :goto_0
    return v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooO0o0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOO0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oO(I)Lcom/ninja/engine/ooooOoO;
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/vI$OooO0o0;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/ob;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lcom/ninja/engine/ob;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/vI$OooO0o0;-><init>(Lcom/ninja/engine/ooooOoO;I)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0oo()Lcom/ninja/engine/EA;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOO:Lcom/ninja/engine/EA;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooOOoo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOO0o()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooOOo()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/ninja/engine/vI;->OooOOo0:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public final OooOOO()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0oO:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0oo:Z

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_0
    const-string v3, "Pending target must be null when starting from the first frame"

    .line 24
    .line 25
    invoke-static {v0, v3}, Lcom/ninja/engine/hh;->OooO0O0(ZLjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooOOO0()V

    .line 31
    .line 32
    .line 33
    iput-boolean v2, p0, Lcom/ninja/engine/vI;->OooO0oo:Z

    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    iput-object v1, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/ninja/engine/vI;->OooOOOO(Lcom/ninja/engine/vI$OooO00o;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    iput-boolean v1, p0, Lcom/ninja/engine/vI;->OooO0oO:Z

    .line 47
    .line 48
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooO0o()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 55
    .line 56
    .line 57
    move-result-wide v1

    .line 58
    int-to-long v3, v0

    .line 59
    add-long/2addr v1, v3

    .line 60
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooO0Oo()V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/ninja/engine/mI;->OooOOO()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    new-instance v3, Lcom/ninja/engine/vI$OooO00o;

    .line 72
    .line 73
    iget-object v4, p0, Lcom/ninja/engine/vI;->OooO0O0:Landroid/os/Handler;

    .line 74
    .line 75
    invoke-direct {v3, v4, v0, v1, v2}, Lcom/ninja/engine/vI$OooO00o;-><init>(Landroid/os/Handler;IJ)V

    .line 76
    .line 77
    .line 78
    iput-object v3, p0, Lcom/ninja/engine/vI;->OooOO0o:Lcom/ninja/engine/vI$OooO00o;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/ninja/engine/mI;->OooOo()Lcom/ninja/engine/tI;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p0, v0}, Lcom/ninja/engine/vI;->OooO0oO(I)Lcom/ninja/engine/ooooOoO;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0}, Lcom/ninja/engine/Vl;->o000OO0O(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/Vl;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v1}, Lcom/ninja/engine/tI;->OooO0o0()Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 103
    .line 104
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooO:Lcom/ninja/engine/Ml;

    .line 105
    .line 106
    invoke-virtual {v1, v0}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooO00o:Lcom/ninja/engine/mI;

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o0OoO0o(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooOO0o:Lcom/ninja/engine/vI$OooO00o;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o000O00(Lcom/ninja/engine/Nx;)Lcom/ninja/engine/Nx;

    .line 119
    .line 120
    .line 121
    :cond_4
    :goto_1
    return-void
.end method

.method public OooOOO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/vI;->OooOOo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOOOO(Lcom/ninja/engine/vI$OooO00o;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOOo:Lcom/ninja/engine/vI$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/vI$OooO0Oo;->OooO00o()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0oO:Z

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooOO0O:Z

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO0O0:Landroid/os/Handler;

    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    .line 27
    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0oo:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO0O0:Landroid/os/Handler;

    .line 35
    .line 36
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    iput-object p1, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :cond_3
    invoke-virtual {p1}, Lcom/ninja/engine/vI$OooO00o;->OooO00o()Landroid/graphics/Bitmap;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_6

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOOOo()V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOO0:Lcom/ninja/engine/vI$OooO00o;

    .line 57
    .line 58
    iput-object p1, p0, Lcom/ninja/engine/vI;->OooOO0:Lcom/ninja/engine/vI$OooO00o;

    .line 59
    .line 60
    iget-object p1, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    add-int/lit8 p1, p1, -0x1

    .line 67
    .line 68
    :goto_1
    if-ltz p1, :cond_5

    .line 69
    .line 70
    :try_start_0
    iget-object v2, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Lcom/ninja/engine/vI$OooO0O0;

    .line 77
    .line 78
    if-nez v2, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    invoke-interface {v2}, Lcom/ninja/engine/vI$OooO0O0;->OooO00o()V
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :catch_0
    move-exception v2

    .line 86
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 87
    .line 88
    .line 89
    :goto_2
    add-int/lit8 p1, p1, -0x1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    if-eqz v0, :cond_6

    .line 93
    .line 94
    iget-object p1, p0, Lcom/ninja/engine/vI;->OooO0O0:Landroid/os/Handler;

    .line 95
    .line 96
    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 101
    .line 102
    .line 103
    :cond_6
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOOO()V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final OooOOOo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOO0:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooO0o0:Lcom/ninja/engine/o0OOOo0;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lcom/ninja/engine/o0OOOo0;->OooO0Oo(Landroid/graphics/Bitmap;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/vI;->OooOOO0:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public OooOOo()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    const-string v2, "Can\'t restart a running animation"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lcom/ninja/engine/hh;->OooO0O0(ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-boolean v1, p0, Lcom/ninja/engine/vI;->OooO0oo:Z

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooO0Oo:Lcom/ninja/engine/Sl;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/ninja/engine/vI;->OooOOOO:Lcom/ninja/engine/vI$OooO00o;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/EA;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/vI;->OooOOO:Lcom/ninja/engine/EA;

    .line 8
    .line 9
    invoke-static {p2}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/graphics/Bitmap;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/vI;->OooOOO0:Landroid/graphics/Bitmap;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO:Lcom/ninja/engine/Ml;

    .line 18
    .line 19
    new-instance v1, Lcom/ninja/engine/Vl;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/ninja/engine/Vl;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Lcom/ninja/engine/o0OOooO0;->o0000O0O(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/ninja/engine/vI;->OooO:Lcom/ninja/engine/Ml;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/ninja/engine/dF;->OooO(Landroid/graphics/Bitmap;)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, p0, Lcom/ninja/engine/vI;->OooOOo0:I

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iput p1, p0, Lcom/ninja/engine/vI;->OooOOo:I

    .line 45
    .line 46
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, p0, Lcom/ninja/engine/vI;->OooOOoo:I

    .line 51
    .line 52
    return-void
.end method

.method public OooOOoo(Lcom/ninja/engine/vI$OooO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/vI$OooO0Oo;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/vI;->OooOOOo:Lcom/ninja/engine/vI$OooO0Oo;

    .line 2
    .line 3
    return-void
.end method

.method public final OooOo0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    .line 3
    .line 4
    return-void
.end method

.method public final OooOo00()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooO0o:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/ninja/engine/vI;->OooOO0O:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOOO()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooOo0O(Lcom/ninja/engine/vI$OooO0O0;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/vI;->OooOO0O:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOo00()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void

    .line 30
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v0, "Cannot subscribe twice in a row"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v0, "Cannot subscribe to a cleared frame loader"

    .line 41
    .line 42
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public OooOo0o(Lcom/ninja/engine/vI$OooO0O0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/vI;->OooO0OO:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/vI;->OooOo0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
