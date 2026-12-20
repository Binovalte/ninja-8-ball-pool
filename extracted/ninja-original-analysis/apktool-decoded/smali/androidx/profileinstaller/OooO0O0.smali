.class public Landroidx/profileinstaller/OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation


# instance fields
.field public OooO:Z

.field public final OooO00o:Landroid/content/res/AssetManager;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/concurrent/Executor;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:[B
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0o0:Ljava/io/File;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0oO:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0oo:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOO0:[Lcom/ninja/engine/oOO0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0O:[B
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;Landroidx/profileinstaller/OooO0OO$OooO0Oo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V
    .locals 1
    .param p1    # Landroid/content/res/AssetManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/profileinstaller/OooO0OO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p7    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO:Z

    iput-object p1, p0, Landroidx/profileinstaller/OooO0O0;->OooO00o:Landroid/content/res/AssetManager;

    iput-object p2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0O0:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    iput-object p4, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o:Ljava/lang/String;

    iput-object p5, p0, Landroidx/profileinstaller/OooO0O0;->OooO0oO:Ljava/lang/String;

    iput-object p6, p0, Landroidx/profileinstaller/OooO0O0;->OooO0oo:Ljava/lang/String;

    iput-object p7, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o0:Ljava/io/File;

    invoke-static {}, Landroidx/profileinstaller/OooO0O0;->OooO0Oo()[B

    move-result-object p1

    iput-object p1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0Oo:[B

    return-void
.end method

.method public static synthetic OooO00o(Landroidx/profileinstaller/OooO0O0;ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/profileinstaller/OooO0O0;->OooO0oO(ILjava/lang/Object;)V

    return-void
.end method

.method public static OooO0Oo()[B
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    return-object v2

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    sget-object v0, Lcom/ninja/engine/Xh;->OooO00o:[B

    return-object v0

    :cond_1
    packed-switch v0, :pswitch_data_0

    return-object v2

    :pswitch_0
    sget-object v0, Lcom/ninja/engine/Xh;->OooO0O0:[B

    return-object v0

    :pswitch_1
    sget-object v0, Lcom/ninja/engine/Xh;->OooO0OO:[B

    return-object v0

    :pswitch_2
    sget-object v0, Lcom/ninja/engine/Xh;->OooO0Oo:[B

    return-object v0

    :pswitch_3
    sget-object v0, Lcom/ninja/engine/Xh;->OooO0o0:[B

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static OooOO0O()Z
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x18

    if-ge v0, v2, :cond_0

    return v1

    :cond_0
    const/16 v3, 0x1f

    const/4 v4, 0x1

    if-lt v0, v3, :cond_1

    return v4

    :cond_1
    if-eq v0, v2, :cond_2

    const/16 v2, 0x19

    if-eq v0, v2, :cond_2

    return v1

    :cond_2
    return v4
.end method


# virtual methods
.method public OooO()Landroidx/profileinstaller/OooO0O0;
    .locals 2
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/profileinstaller/OooO0O0;->OooO0OO()V

    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0Oo:[B

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO00o:Landroid/content/res/AssetManager;

    invoke-virtual {p0, v0}, Landroidx/profileinstaller/OooO0O0;->OooO0o(Landroid/content/res/AssetManager;)Ljava/io/InputStream;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, v0}, Landroidx/profileinstaller/OooO0O0;->OooOO0(Ljava/io/InputStream;)[Lcom/ninja/engine/oOO0Oo;

    move-result-object v0

    iput-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    :cond_1
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    if-eqz v0, :cond_2

    invoke-static {}, Landroidx/profileinstaller/OooO0O0;->OooOO0O()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0Oo:[B

    invoke-virtual {p0, v0, v1}, Landroidx/profileinstaller/OooO0O0;->OooO0O0([Lcom/ninja/engine/oOO0Oo;[B)Landroidx/profileinstaller/OooO0O0;

    move-result-object v0

    if-eqz v0, :cond_2

    return-object v0

    :cond_2
    return-object p0
.end method

.method public final OooO0O0([Lcom/ninja/engine/oOO0Oo;[B)Landroidx/profileinstaller/OooO0O0;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Landroidx/profileinstaller/OooO0O0;->OooO00o:Landroid/content/res/AssetManager;

    .line 3
    .line 4
    iget-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0oo:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0, v1, v2}, Landroidx/profileinstaller/OooO0O0;->OooO0oo(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/InputStream;

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    :try_start_1
    sget-object v2, Lcom/ninja/engine/Wh;->OooO:[B

    .line 13
    .line 14
    invoke-static {v1, v2}, Lcom/ninja/engine/Wh;->OooOOOo(Ljava/io/InputStream;[B)[B

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v1, v2, p2, p1}, Lcom/ninja/engine/Wh;->OooOOo(Ljava/io/InputStream;[B[B[Lcom/ninja/engine/oOO0Oo;)[Lcom/ninja/engine/oOO0Oo;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/FileNotFoundException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0

    .line 25
    .line 26
    .line 27
    return-object p0

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :catch_1
    move-exception p1

    .line 31
    goto :goto_3

    .line 32
    :catch_2
    move-exception p1

    .line 33
    goto :goto_4

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_1
    move-exception p2

    .line 40
    :try_start_4
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    throw p1

    .line 44
    :cond_0
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_5

    .line 50
    :goto_1
    iput-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    .line 51
    .line 52
    iget-object p2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 53
    .line 54
    const/16 v1, 0x8

    .line 55
    .line 56
    :goto_2
    invoke-interface {p2, v1, p1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_5

    .line 60
    :goto_3
    iget-object p2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 61
    .line 62
    const/4 v1, 0x7

    .line 63
    goto :goto_2

    .line 64
    :goto_4
    iget-object p2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 65
    .line 66
    const/16 v1, 0x9

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_1
    :goto_5
    return-object v0
.end method

.method public final OooO0OO()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final OooO0o(Landroid/content/res/AssetManager;)Ljava/io/InputStream;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0oO:Ljava/lang/String;

    invoke-virtual {p0, p1, v0}, Landroidx/profileinstaller/OooO0O0;->OooO0oo(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_2

    :goto_0
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    const/4 v1, 0x7

    :goto_1
    invoke-interface {v0, v1, p1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    goto :goto_3

    :goto_2
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    const/4 v1, 0x6

    goto :goto_1

    :goto_3
    const/4 p1, 0x0

    :goto_4
    return-object p1
.end method

.method public OooO0o0()Z
    .locals 4
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0Oo:[B

    const/4 v1, 0x0

    if-nez v0, :cond_0

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v2, 0x3

    invoke-virtual {p0, v2, v0}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V

    return v1

    :cond_0
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o0:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    const/4 v2, 0x0

    const/4 v3, 0x4

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o0:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0, v3, v2}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V

    return v1

    :cond_1
    :try_start_0
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o0:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0, v3, v2}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return v1

    :cond_2
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO:Z

    return v0

    :catch_0
    invoke-virtual {p0, v3, v2}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V

    return v1
.end method

.method public final synthetic OooO0oO(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    invoke-interface {v0, p1, p2}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    return-void
.end method

.method public final OooO0oo(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/InputStream;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->createInputStream()Ljava/io/FileInputStream;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    const-string v0, "compressed"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    const/4 v0, 0x5

    invoke-interface {p1, v0, p2}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO00o(ILjava/lang/Object;)V

    :cond_0
    move-object p1, p2

    :goto_0
    return-object p1
.end method

.method public final OooOO0(Ljava/io/InputStream;)[Lcom/ninja/engine/oOO0Oo;
    .locals 4
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x7

    .line 2
    :try_start_0
    sget-object v1, Lcom/ninja/engine/Wh;->OooO0oo:[B

    .line 3
    .line 4
    invoke-static {p1, v1}, Lcom/ninja/engine/Wh;->OooOOOo(Ljava/io/InputStream;[B)[B

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {p1, v1, v2}, Lcom/ninja/engine/Wh;->OooOo(Ljava/io/InputStream;[BLjava/lang/String;)[Lcom/ninja/engine/oOO0Oo;

    .line 11
    .line 12
    .line 13
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    :try_start_1
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_3

    .line 18
    :catch_0
    move-exception p1

    .line 19
    iget-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 20
    .line 21
    invoke-interface {v2, v0, p1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_3

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_4

    .line 27
    :catch_1
    move-exception v1

    .line 28
    goto :goto_0

    .line 29
    :catch_2
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :goto_0
    :try_start_2
    iget-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 32
    .line 33
    const/16 v3, 0x8

    .line 34
    .line 35
    invoke-interface {v2, v3, v1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    .line 37
    .line 38
    :try_start_3
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :catch_3
    move-exception p1

    .line 43
    iget-object v1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 44
    .line 45
    invoke-interface {v1, v0, p1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :goto_1
    :try_start_4
    iget-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 50
    .line 51
    invoke-interface {v2, v0, v1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 52
    .line 53
    .line 54
    :try_start_5
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 55
    .line 56
    .line 57
    :goto_2
    const/4 v1, 0x0

    .line 58
    :goto_3
    return-object v1

    .line 59
    :goto_4
    :try_start_6
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 60
    .line 61
    .line 62
    goto :goto_5

    .line 63
    :catch_4
    move-exception p1

    .line 64
    iget-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    .line 65
    .line 66
    invoke-interface {v2, v0, p1}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :goto_5
    throw v1
.end method

.method public final OooOO0o(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0O0:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/ninja/engine/oOO0OOO;

    invoke-direct {v1, p0, p1, p2}, Lcom/ninja/engine/oOO0OOO;-><init>(Landroidx/profileinstaller/OooO0O0;ILjava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public OooOOO()Z
    .locals 7
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0O:[B

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Landroidx/profileinstaller/OooO0O0;->OooO0OO()V

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-direct {v3, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance v0, Ljava/io/FileOutputStream;

    iget-object v4, p0, Landroidx/profileinstaller/OooO0O0;->OooO0o0:Ljava/io/File;

    invoke-direct {v0, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    invoke-virtual {v4}, Ljava/nio/channels/FileChannel;->tryLock()Ljava/nio/channels/FileLock;

    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-static {v3, v0, v5}, Lcom/ninja/engine/oOo000O;->OooOO0o(Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/nio/channels/FileLock;)V

    const/4 v6, 0x1

    invoke-virtual {p0, v6, v2}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    if-eqz v5, :cond_1

    :try_start_5
    invoke-virtual {v5}, Ljava/nio/channels/FileLock;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v5

    goto :goto_2

    :cond_1
    :goto_0
    :try_start_6
    invoke-virtual {v4}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :try_start_7
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/io/FileNotFoundException; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0O:[B

    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    return v6

    :catchall_1
    move-exception v0

    goto :goto_c

    :catch_0
    move-exception v0

    goto :goto_8

    :catch_1
    move-exception v0

    goto :goto_a

    :catchall_2
    move-exception v0

    goto :goto_6

    :catchall_3
    move-exception v4

    goto :goto_4

    :catchall_4
    move-exception v6

    if-eqz v5, :cond_2

    :try_start_9
    invoke-virtual {v5}, Ljava/nio/channels/FileLock;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_1

    :catchall_5
    move-exception v5

    :try_start_a
    invoke-virtual {v6, v5}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    throw v6
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :goto_2
    if-eqz v4, :cond_3

    :try_start_b
    invoke-virtual {v4}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    goto :goto_3

    :catchall_6
    move-exception v4

    :try_start_c
    invoke-virtual {v5, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    throw v5
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    :goto_4
    :try_start_d
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    goto :goto_5

    :catchall_7
    move-exception v0

    :try_start_e
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_5
    throw v4
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    :goto_6
    :try_start_f
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    goto :goto_7

    :catchall_8
    move-exception v3

    :try_start_10
    invoke-virtual {v0, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_7
    throw v0
    :try_end_10
    .catch Ljava/io/FileNotFoundException; {:try_start_10 .. :try_end_10} :catch_1
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_0
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    :goto_8
    const/4 v3, 0x7

    :try_start_11
    invoke-virtual {p0, v3, v0}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    :goto_9
    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0O:[B

    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    goto :goto_b

    :goto_a
    const/4 v3, 0x6

    :try_start_12
    invoke-virtual {p0, v3, v0}, Landroidx/profileinstaller/OooO0O0;->OooOO0o(ILjava/lang/Object;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    goto :goto_9

    :goto_b
    return v1

    :goto_c
    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0O:[B

    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    throw v0
.end method

.method public OooOOO0()Landroidx/profileinstaller/OooO0O0;
    .locals 4
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    iget-object v1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0Oo:[B

    if-eqz v0, :cond_2

    if-nez v1, :cond_0

    goto :goto_6

    :cond_0
    invoke-virtual {p0}, Landroidx/profileinstaller/OooO0O0;->OooO0OO()V

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {v3, v1}, Lcom/ninja/engine/Wh;->Oooo000(Ljava/io/OutputStream;[B)V

    invoke-static {v3, v1, v0}, Lcom/ninja/engine/Wh;->OooOoo(Ljava/io/OutputStream;[B[Lcom/ninja/engine/oOO0Oo;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    const/4 v1, 0x5

    invoke-interface {v0, v1, v2}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0

    return-object p0

    :catch_0
    move-exception v0

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
    :try_start_3
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    iput-object v0, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0O:[B
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_5

    :goto_0
    :try_start_5
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    :try_start_6
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v0
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_0

    :goto_2
    iget-object v1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    const/16 v3, 0x8

    :goto_3
    invoke-interface {v1, v3, v0}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    goto :goto_5

    :goto_4
    iget-object v1, p0, Landroidx/profileinstaller/OooO0O0;->OooO0OO:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    const/4 v3, 0x7

    goto :goto_3

    :goto_5
    iput-object v2, p0, Landroidx/profileinstaller/OooO0O0;->OooOO0:[Lcom/ninja/engine/oOO0Oo;

    :cond_2
    :goto_6
    return-object p0
.end method
