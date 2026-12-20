.class public final Lcom/ninja/engine/ooOOoo0O$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOOoo0O;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ooOOoo0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Ljava/io/File;

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/o00oooOO;


# direct methods
.method public constructor <init>(Ljava/io/File;Ljava/util/List;Lcom/ninja/engine/o00oooOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/ImageHeaderParser;",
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
    iput-object p1, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO00o:Ljava/io/File;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0O0:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0OO:Lcom/ninja/engine/o00oooOO;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/ninja/engine/fl;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileInputStream;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO00o:Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v2, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0OO:Lcom/ninja/engine/o00oooOO;

    .line 12
    .line 13
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/fl;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0O0:Ljava/util/List;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0OO:Lcom/ninja/engine/o00oooOO;

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, Lcom/bumptech/glide/load/OooO00o;->OooO0O0(Ljava/util/List;Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)I

    .line 21
    .line 22
    .line 23
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 25
    .line 26
    .line 27
    :catch_0
    return v0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_0

    .line 30
    :catchall_1
    move-exception v1

    .line 31
    move-object v4, v1

    .line 32
    move-object v1, v0

    .line 33
    move-object v0, v4

    .line 34
    :goto_0
    if-eqz v1, :cond_0

    .line 35
    .line 36
    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 37
    .line 38
    .line 39
    :catch_1
    :cond_0
    throw v0
.end method

.method public OooO0O0(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    .locals 4
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/ninja/engine/fl;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileInputStream;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO00o:Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v2, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0OO:Lcom/ninja/engine/o00oooOO;

    .line 12
    .line 13
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/fl;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_1
    invoke-static {v1, v0, p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 21
    .line 22
    .line 23
    :catch_0
    return-object p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    move-object v0, v1

    .line 26
    goto :goto_0

    .line 27
    :catchall_1
    move-exception p1

    .line 28
    :goto_0
    if-eqz v0, :cond_0

    .line 29
    .line 30
    :try_start_3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 31
    .line 32
    .line 33
    :catch_1
    :cond_0
    throw p1
.end method

.method public OooO0OO()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0Oo()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/ninja/engine/fl;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileInputStream;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO00o:Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v2, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0OO:Lcom/ninja/engine/o00oooOO;

    .line 12
    .line 13
    invoke-direct {v1, v2, v3}, Lcom/ninja/engine/fl;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    .line 16
    :try_start_1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0O0:Ljava/util/List;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/ninja/engine/ooOOoo0O$OooO0OO;->OooO0OO:Lcom/ninja/engine/o00oooOO;

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, Lcom/bumptech/glide/load/OooO00o;->OooO0o(Ljava/util/List;Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 21
    .line 22
    .line 23
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 25
    .line 26
    .line 27
    :catch_0
    return-object v0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_0

    .line 30
    :catchall_1
    move-exception v1

    .line 31
    move-object v4, v1

    .line 32
    move-object v1, v0

    .line 33
    move-object v0, v4

    .line 34
    :goto_0
    if-eqz v1, :cond_0

    .line 35
    .line 36
    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 37
    .line 38
    .line 39
    :catch_1
    :cond_0
    throw v0
.end method
