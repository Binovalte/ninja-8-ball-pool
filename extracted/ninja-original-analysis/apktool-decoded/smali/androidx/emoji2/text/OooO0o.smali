.class public final Landroidx/emoji2/text/OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x13
.end annotation

.annotation build Lcom/ninja/engine/o00OO0OO;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/OooO0o$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0o:Ljava/lang/String; = "EmojiCompat.MetadataRepo.create"

.field public static final OooO0o0:I = 0x400


# instance fields
.field public final OooO00o:Lcom/ninja/engine/u6;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:[C
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:Landroid/graphics/Typeface;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/graphics/Typeface;Lcom/ninja/engine/u6;)V
    .locals 1
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/u6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o;->OooO0Oo:Landroid/graphics/Typeface;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/emoji2/text/OooO0o;->OooO00o:Lcom/ninja/engine/u6;

    .line 7
    .line 8
    new-instance p1, Landroidx/emoji2/text/OooO0o$OooO00o;

    .line 9
    .line 10
    const/16 v0, 0x400

    .line 11
    .line 12
    invoke-direct {p1, v0}, Landroidx/emoji2/text/OooO0o$OooO00o;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/ninja/engine/u6;->Oooo0OO()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    mul-int/lit8 p1, p1, 0x2

    .line 22
    .line 23
    new-array p1, p1, [C

    .line 24
    .line 25
    iput-object p1, p0, Landroidx/emoji2/text/OooO0o;->OooO0O0:[C

    .line 26
    .line 27
    invoke-virtual {p0, p2}, Landroidx/emoji2/text/OooO0o;->OooO00o(Lcom/ninja/engine/u6;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static OooO0O0(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroidx/emoji2/text/OooO0o;
    .locals 2
    .param p0    # Landroid/content/res/AssetManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "EmojiCompat.MetadataRepo.create"

    invoke-static {v0}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    invoke-static {p0, p1}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v0

    new-instance v1, Landroidx/emoji2/text/OooO0o;

    invoke-static {p0, p1}, Lcom/ninja/engine/v6;->OooO0O0(Landroid/content/res/AssetManager;Ljava/lang/String;)Lcom/ninja/engine/u6;

    move-result-object p0

    invoke-direct {v1, v0, p0}, Landroidx/emoji2/text/OooO0o;-><init>(Landroid/graphics/Typeface;Lcom/ninja/engine/u6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-object v1

    :catchall_0
    move-exception p0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw p0
.end method

.method public static OooO0OO(Landroid/graphics/Typeface;)Landroidx/emoji2/text/OooO0o;
    .locals 2
    .param p0    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0o:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "EmojiCompat.MetadataRepo.create"

    invoke-static {v0}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    new-instance v0, Landroidx/emoji2/text/OooO0o;

    new-instance v1, Lcom/ninja/engine/u6;

    invoke-direct {v1}, Lcom/ninja/engine/u6;-><init>()V

    invoke-direct {v0, p0, v1}, Landroidx/emoji2/text/OooO0o;-><init>(Landroid/graphics/Typeface;Lcom/ninja/engine/u6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-object v0

    :catchall_0
    move-exception p0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw p0
.end method

.method public static OooO0Oo(Landroid/graphics/Typeface;Ljava/io/InputStream;)Landroidx/emoji2/text/OooO0o;
    .locals 1
    .param p0    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/io/InputStream;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "EmojiCompat.MetadataRepo.create"

    invoke-static {v0}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    new-instance v0, Landroidx/emoji2/text/OooO0o;

    invoke-static {p1}, Lcom/ninja/engine/v6;->OooO0OO(Ljava/io/InputStream;)Lcom/ninja/engine/u6;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Landroidx/emoji2/text/OooO0o;-><init>(Landroid/graphics/Typeface;Lcom/ninja/engine/u6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-object v0

    :catchall_0
    move-exception p0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw p0
.end method

.method public static OooO0o0(Landroid/graphics/Typeface;Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/OooO0o;
    .locals 1
    .param p0    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/nio/ByteBuffer;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "EmojiCompat.MetadataRepo.create"

    invoke-static {v0}, Lcom/ninja/engine/zA;->OooO0O0(Ljava/lang/String;)V

    new-instance v0, Landroidx/emoji2/text/OooO0o;

    invoke-static {p1}, Lcom/ninja/engine/v6;->OooO0Oo(Ljava/nio/ByteBuffer;)Lcom/ninja/engine/u6;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Landroidx/emoji2/text/OooO0o;-><init>(Landroid/graphics/Typeface;Lcom/ninja/engine/u6;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    return-object v0

    :catchall_0
    move-exception p0

    invoke-static {}, Lcom/ninja/engine/zA;->OooO0Oo()V

    throw p0
.end method


# virtual methods
.method public OooO()Landroidx/emoji2/text/OooO0o$OooO00o;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    return-object v0
.end method

.method public final OooO00o(Lcom/ninja/engine/u6;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/u6;->Oooo0OO()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-ge v0, p1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/DC;

    .line 9
    .line 10
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/DC;-><init>(Landroidx/emoji2/text/OooO0o;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/DC;->OooO0oO()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object v3, p0, Landroidx/emoji2/text/OooO0o;->OooO0O0:[C

    .line 18
    .line 19
    mul-int/lit8 v4, v0, 0x2

    .line 20
    .line 21
    invoke-static {v2, v3, v4}, Ljava/lang/Character;->toChars(I[CI)I

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroidx/emoji2/text/OooO0o;->OooOO0O(Lcom/ninja/engine/DC;)V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public OooO0o()[C
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o;->OooO0O0:[C

    return-object v0
.end method

.method public OooO0oO()Lcom/ninja/engine/u6;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o;->OooO00o:Lcom/ninja/engine/u6;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o;->OooO00o:Lcom/ninja/engine/u6;

    invoke-virtual {v0}, Lcom/ninja/engine/u6;->OoooO0O()I

    move-result v0

    return v0
.end method

.method public OooOO0()Landroid/graphics/Typeface;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o;->OooO0Oo:Landroid/graphics/Typeface;

    return-object v0
.end method

.method public OooOO0O(Lcom/ninja/engine/DC;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/DC;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const-string v0, "emoji metadata cannot be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ih;->OooOOO0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/DC;->OooO0OO()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    const-string v3, "invalid metadata codepoint length"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lcom/ninja/engine/ih;->OooO0O0(ZLjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Landroidx/emoji2/text/OooO0o;->OooO0OO:Landroidx/emoji2/text/OooO0o$OooO00o;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/ninja/engine/DC;->OooO0OO()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    sub-int/2addr v3, v2

    .line 29
    invoke-virtual {v0, p1, v1, v3}, Landroidx/emoji2/text/OooO0o$OooO00o;->OooO0OO(Lcom/ninja/engine/DC;II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
