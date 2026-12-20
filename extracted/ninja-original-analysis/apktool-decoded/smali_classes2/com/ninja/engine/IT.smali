.class public Lcom/ninja/engine/IT;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/yworks/util/annotation/Obfuscation;
    applyToMembers = false
.end annotation


# static fields
.field public static OooO00o:F = 0.0f
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation
.end field

.field public static OooO0O0:Z = false
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation
.end field

.field public static OooO0OO:I
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation
.end field

.field public static OooO0Oo:Lcom/ninja/engine/KT;
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation
.end field

.field public static OooO0o:Ljava/lang/String;

.field public static OooO0o0:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/KT;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/KT;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/IT;->OooO0Oo:Lcom/ninja/engine/KT;

    .line 7
    .line 8
    const-string v0, "https://example.com/test/xapi/"

    .line 9
    .line 10
    sput-object v0, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 11
    .line 12
    sput-object v0, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->OooOOO0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->OoooO0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/IT;->Oooo0(Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/IT;->Oooo0OO(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;I)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo0o(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0o(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->OooOOOO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->o000oOoO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0oO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->OoooOO0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0oo(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->OoooOOO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/MT;Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo0oO(Lcom/ninja/engine/MT;Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static OooOO0O()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/IT;->Oooo00o(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static OooOO0o(Ljava/lang/String;)Ljava/lang/String;
    .locals 5
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    rem-int/2addr v0, v1

    .line 7
    rsub-int/lit8 v0, v0, 0x4

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, ""

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, v0, :cond_0

    .line 16
    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v3, "="

    .line 26
    .line 27
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance v0, Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {p0, v2}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([B)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method

.method public static OooOOO(Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "alg"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 27
    .line 28
    sget-object v1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 29
    .line 30
    sget-object v2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 31
    .line 32
    invoke-direct {p0, v1, v0, v2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lcom/ninja/engine/Ta;

    .line 36
    .line 37
    new-instance v1, Lcom/ninja/engine/DT;

    .line 38
    .line 39
    invoke-direct {v1, p1}, Lcom/ninja/engine/DT;-><init>(Lcom/ninja/engine/LT;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 43
    .line 44
    .line 45
    sget-boolean p0, Lcom/ninja/engine/IT;->OooO0O0:Z

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Ta;->OooO00o(Z)Lcom/ninja/engine/Ta;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const/4 p1, 0x0

    .line 52
    new-array p1, p1, [Lcom/ninja/engine/rQ;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static synthetic OooOOO0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 4

    .line 1
    iget v0, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v1, 0x3e7

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v2}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_2

    .line 16
    :pswitch_0
    const/4 p1, 0x3

    .line 17
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :pswitch_1
    const/4 p1, 0x2

    .line 22
    goto :goto_0

    .line 23
    :pswitch_2
    invoke-interface {p0, v3}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-static {p1}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v0, ";"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_1
    array-length v0, p1

    .line 42
    if-ge v2, v0, :cond_1

    .line 43
    .line 44
    aget-object v0, p1, v2

    .line 45
    .line 46
    invoke-static {v0}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    aput-object v0, p1, v2

    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    sget-object v0, Lcom/ninja/engine/IT;->OooO0Oo:Lcom/ninja/engine/KT;

    .line 56
    .line 57
    aget-object p1, p1, v3

    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lcom/ninja/engine/KT;->OooO0oO(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const/16 p1, 0x9

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 p1, 0x4

    .line 66
    goto :goto_0

    .line 67
    :goto_2
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x385
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic OooOOOO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 2

    .line 1
    iget v0, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v1, 0x3e7

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    sput p1, Lcom/ninja/engine/IT;->OooO00o:F

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/16 p1, 0x9

    .line 24
    .line 25
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    if-eqz p0, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    return-void
.end method

.method public static OooOOOo(Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "cdb"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 27
    .line 28
    sget-object v1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 29
    .line 30
    sget-object v2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 31
    .line 32
    invoke-direct {p0, v1, v0, v2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static OooOOo(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 3
    .param p0    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 8
    .line 9
    .line 10
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 22
    .line 23
    .line 24
    :cond_1
    new-instance p0, Lcom/ninja/engine/XP;

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/ninja/engine/XP;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "x"

    .line 30
    .line 31
    invoke-virtual {p0, v1, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    const-string p1, "y"

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    new-instance p1, Lcom/ninja/engine/kQ;

    .line 40
    .line 41
    new-instance p2, Lcom/ninja/engine/rQ;

    .line 42
    .line 43
    sget-object v1, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 44
    .line 45
    sget-object v2, Lcom/ninja/engine/rQ$OooO00o;->OooOo00:Lcom/ninja/engine/rQ$OooO00o;

    .line 46
    .line 47
    invoke-direct {p2, v1, p0, v2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, Lcom/ninja/engine/ET;

    .line 51
    .line 52
    invoke-direct {p0, p3}, Lcom/ninja/engine/ET;-><init>(Lcom/ninja/engine/LT;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p1, p2, v0, p0}, Lcom/ninja/engine/kQ;-><init>(Lcom/ninja/engine/rQ;Ljava/io/File;Lcom/ninja/engine/iQ;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static OooOOo0(Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "del"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string p0, "z"

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 36
    .line 37
    sget-object p1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 38
    .line 39
    sget-object v1, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 40
    .line 41
    invoke-direct {p0, p1, v0, v1}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, p2}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static OooOOoo(Ljava/lang/String;Ljava/lang/String;ILcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "extt"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string p0, "z"

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    int-to-long p0, p2

    .line 36
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo00O(J)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string p1, "w"

    .line 41
    .line 42
    invoke-virtual {v0, p1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 46
    .line 47
    sget-object p1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 48
    .line 49
    sget-object p2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 50
    .line 51
    invoke-direct {p0, p1, v0, p2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, p3}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public static OooOo(Lcom/ninja/engine/ZT;Lcom/ninja/engine/LT;)V
    .locals 4
    .param p0    # Lcom/ninja/engine/ZT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/ZT;->OooO00o:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "x"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/ZT;->OooO0O0:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "y"

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/ninja/engine/ZT;->OooO0OO:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string v1, "z"

    .line 35
    .line 36
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    invoke-static {v1, v2}, Lcom/ninja/engine/IT;->Oooo00O(J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v1, "w"

    .line 48
    .line 49
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 53
    .line 54
    sget-object v1, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 55
    .line 56
    new-instance v2, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v1, "l.php"

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    sget-object v2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    invoke-direct {p0, v3, v1, v0, v2}, Lcom/ninja/engine/rQ;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 77
    .line 78
    .line 79
    new-instance v0, Lcom/ninja/engine/Ta;

    .line 80
    .line 81
    new-instance v1, Lcom/ninja/engine/yT;

    .line 82
    .line 83
    invoke-direct {v1, p1}, Lcom/ninja/engine/yT;-><init>(Lcom/ninja/engine/LT;)V

    .line 84
    .line 85
    .line 86
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 87
    .line 88
    .line 89
    sget-boolean p0, Lcom/ninja/engine/IT;->OooO0O0:Z

    .line 90
    .line 91
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Ta;->OooO00o(Z)Lcom/ninja/engine/Ta;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const/4 p1, 0x0

    .line 96
    new-array p1, p1, [Lcom/ninja/engine/rQ;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public static OooOo0(Lcom/ninja/engine/MT;)V
    .locals 5
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    const-string v2, "k"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lcom/ninja/engine/Ta;

    .line 14
    .line 15
    new-instance v2, Lcom/ninja/engine/rQ;

    .line 16
    .line 17
    sget-object v3, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 18
    .line 19
    sget-object v4, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 20
    .line 21
    invoke-direct {v2, v3, v0, v4}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/ninja/engine/zT;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/ninja/engine/zT;-><init>(Lcom/ninja/engine/MT;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, v2, v0}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static OooOo00(Ljava/lang/String;Lcom/ninja/engine/ZT;ILcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/ZT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "gen"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    iget-object p0, p1, Lcom/ninja/engine/ZT;->OooO0O0:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v1, "z"

    .line 33
    .line 34
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    iget-object p0, p1, Lcom/ninja/engine/ZT;->OooO0OO:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string p1, "w"

    .line 44
    .line 45
    invoke-virtual {v0, p1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    int-to-long p0, p2

    .line 49
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo00O(J)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const-string p1, "v"

    .line 54
    .line 55
    invoke-virtual {v0, p1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 59
    .line 60
    sget-object p1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 61
    .line 62
    sget-object p2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 63
    .line 64
    invoke-direct {p0, p1, v0, p2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p0, p3}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public static OooOo0O()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/IT;->Oooo000()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static OooOo0o(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    const-string p0, "/xapi/"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sput-object p0, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 22
    .line 23
    new-instance p1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, "admin/"

    .line 32
    .line 33
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sput-object p0, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 41
    .line 42
    return-void
.end method

.method public static OooOoO(Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 3
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "raus"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 27
    .line 28
    sget-object v1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 29
    .line 30
    sget-object v2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 31
    .line 32
    invoke-direct {p0, v1, v0, v2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static OooOoO0(Ljava/lang/String;ILcom/ninja/engine/LT;)V
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p0, p1, p2}, Lcom/ninja/engine/IT;->Oooo0oo(Ljava/lang/String;Ljava/lang/String;ILcom/ninja/engine/LT;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooOoOO(Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "ruid"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string p0, "z"

    .line 27
    .line 28
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 36
    .line 37
    sget-object p1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 38
    .line 39
    sget-object v1, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 40
    .line 41
    invoke-direct {p0, p1, v0, v1}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, p2}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static OooOoo()V
    .locals 5
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "v"

    .line 7
    .line 8
    invoke-static {v1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "x"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/Ta;

    .line 18
    .line 19
    new-instance v2, Lcom/ninja/engine/rQ;

    .line 20
    .line 21
    sget-object v3, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 22
    .line 23
    sget-object v4, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 24
    .line 25
    invoke-direct {v2, v3, v0, v4}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/ninja/engine/BT;

    .line 29
    .line 30
    invoke-direct {v0}, Lcom/ninja/engine/BT;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2, v0}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static OooOoo0(Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p0, p1, p2}, Lcom/ninja/engine/IT;->Oooo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static OooOooO(Lcom/ninja/engine/LT;)V
    .locals 5
    .param p0    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "v"

    .line 7
    .line 8
    invoke-static {v1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "x"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/ninja/engine/Ta;

    .line 18
    .line 19
    new-instance v2, Lcom/ninja/engine/rQ;

    .line 20
    .line 21
    sget-object v3, Lcom/ninja/engine/IT;->OooO0o0:Ljava/lang/String;

    .line 22
    .line 23
    sget-object v4, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 24
    .line 25
    invoke-direct {v2, v3, v0, v4}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/ninja/engine/GT;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/ninja/engine/GT;-><init>(Lcom/ninja/engine/LT;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v1, v2, v0}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static OooOooo(JLjava/lang/String;)I
    .locals 4
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string v0, ";"

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    array-length v2, p2

    .line 14
    if-ge v1, v2, :cond_0

    .line 15
    .line 16
    aget-object v2, p2, v1

    .line 17
    .line 18
    invoke-static {v2}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    aput-object v2, p2, v1

    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    aget-object v1, p2, v0

    .line 28
    .line 29
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    sub-long/2addr p0, v1

    .line 34
    const-wide/16 v1, -0xd05

    .line 35
    .line 36
    cmp-long v3, p0, v1

    .line 37
    .line 38
    if-lez v3, :cond_1

    .line 39
    .line 40
    const-wide/16 v1, 0xd05

    .line 41
    .line 42
    cmp-long v3, p0, v1

    .line 43
    .line 44
    if-gez v3, :cond_1

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    aget-object p0, p2, p0

    .line 48
    .line 49
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    :cond_1
    return v0
.end method

.method public static Oooo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, v1, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p1, "saus"

    .line 16
    .line 17
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string p1, "z"

    .line 27
    .line 28
    invoke-static {p2}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {v0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    new-instance p1, Lcom/ninja/engine/rQ;

    .line 36
    .line 37
    sget-object p2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 38
    .line 39
    invoke-direct {p1, p0, v0, p2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, Lcom/ninja/engine/Ta;

    .line 43
    .line 44
    new-instance p2, Lcom/ninja/engine/HT;

    .line 45
    .line 46
    invoke-direct {p2, p3}, Lcom/ninja/engine/HT;-><init>(Lcom/ninja/engine/LT;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 50
    .line 51
    .line 52
    sget-boolean p1, Lcom/ninja/engine/IT;->OooO0O0:Z

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ta;->OooO00o(Z)Lcom/ninja/engine/Ta;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const/4 p1, 0x0

    .line 59
    new-array p1, p1, [Lcom/ninja/engine/rQ;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public static synthetic Oooo0(Lcom/ninja/engine/ic;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v1, 0x3e7

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    sput p0, Lcom/ninja/engine/IT;->OooO00o:F

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static Oooo000()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/IT;->OooOO0O()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/ninja/engine/IT;->OoooO0O()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/ninja/engine/IT;->Oooo00o(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public static Oooo00O(J)Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lcom/ninja/engine/IT;->Oooo00o(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static Oooo00o(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/16 v0, 0x9

    .line 6
    .line 7
    invoke-static {p0, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "\n"

    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/rQ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/AT;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/AT;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/IT;->Oooo0o0(Lcom/ninja/engine/LT;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic Oooo0OO(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;I)V
    .locals 1

    .line 1
    new-instance p2, Lcom/ninja/engine/Ta;

    .line 2
    .line 3
    new-instance v0, Lcom/ninja/engine/FT;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lcom/ninja/engine/FT;-><init>(Lcom/ninja/engine/LT;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p2, p0, v0}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 9
    .line 10
    .line 11
    sget-boolean p0, Lcom/ninja/engine/IT;->OooO0O0:Z

    .line 12
    .line 13
    invoke-virtual {p2, p0}, Lcom/ninja/engine/Ta;->OooO00o(Z)Lcom/ninja/engine/Ta;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 p1, 0x0

    .line 18
    new-array p1, p1, [Lcom/ninja/engine/rQ;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic Oooo0o(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 3

    .line 1
    iget v0, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v1, 0x3e7

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v2}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :pswitch_0
    const/4 p1, 0x4

    .line 16
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :pswitch_1
    const/4 p1, 0x3

    .line 21
    goto :goto_0

    .line 22
    :pswitch_2
    const/4 p1, 0x2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p1, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-interface {p0, v2}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iget-object p1, p1, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/IT;->OooOooo(JLjava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    goto :goto_0

    .line 42
    :goto_1
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x386
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static Oooo0o0(Lcom/ninja/engine/LT;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic Oooo0oO(Lcom/ninja/engine/MT;Lcom/ninja/engine/ic;)V
    .locals 2

    .line 1
    iget v0, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v1, 0x3e7

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 8
    .line 9
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/MT;->OooO00o(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :goto_1
    return-void
.end method

.method public static Oooo0oo(Ljava/lang/String;Ljava/lang/String;ILcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, v1, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p1, "gaus"

    .line 16
    .line 17
    invoke-static {p1}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    int-to-long p1, p2

    .line 27
    invoke-static {p1, p2}, Lcom/ninja/engine/IT;->Oooo00O(J)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string p2, "z"

    .line 32
    .line 33
    invoke-virtual {v0, p2, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/ninja/engine/rQ;

    .line 37
    .line 38
    sget-object p2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 39
    .line 40
    invoke-direct {p1, p0, v0, p2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, Lcom/ninja/engine/Ta;

    .line 44
    .line 45
    new-instance p2, Lcom/ninja/engine/CT;

    .line 46
    .line 47
    invoke-direct {p2, p3}, Lcom/ninja/engine/CT;-><init>(Lcom/ninja/engine/LT;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 51
    .line 52
    .line 53
    sget-boolean p1, Lcom/ninja/engine/IT;->OooO0O0:Z

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ta;->OooO00o(Z)Lcom/ninja/engine/Ta;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const/4 p1, 0x0

    .line 60
    new-array p1, p1, [Lcom/ninja/engine/rQ;

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public static OoooO(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/IT;->Oooo00o(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic OoooO0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 1

    .line 1
    iget p1, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v0, 0x385

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x3e7

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/16 p1, 0x9

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :goto_1
    return-void
.end method

.method public static OoooO00(Ljava/lang/String;ZLcom/ninja/engine/LT;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/XP;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/XP;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "x"

    .line 7
    .line 8
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    const-string p0, "tgfk"

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/IT;->OoooO(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v1, "y"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const-wide/16 p0, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-wide/16 p0, 0x0

    .line 32
    .line 33
    :goto_0
    invoke-static {p0, p1}, Lcom/ninja/engine/IT;->Oooo00O(J)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "z"

    .line 38
    .line 39
    invoke-virtual {v0, p1, p0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    new-instance p0, Lcom/ninja/engine/rQ;

    .line 43
    .line 44
    sget-object p1, Lcom/ninja/engine/IT;->OooO0o:Ljava/lang/String;

    .line 45
    .line 46
    sget-object v1, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 47
    .line 48
    invoke-direct {p0, p1, v0, v1}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p0, p2}, Lcom/ninja/engine/IT;->Oooo0O0(Lcom/ninja/engine/rQ;Lcom/ninja/engine/LT;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static OoooO0O()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-wide v0, Landroid/os/Build;->TIME:J

    .line 2
    .line 3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/ninja/engine/IT;->Oooo00o(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public static synthetic OoooOO0(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 4

    .line 1
    iget v0, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v1, 0x3e7

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v3}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_2

    .line 16
    :pswitch_0
    const/4 p1, 0x3

    .line 17
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :pswitch_1
    const/4 p1, 0x2

    .line 22
    goto :goto_0

    .line 23
    :pswitch_2
    invoke-interface {p0, v2}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/ic;->OooO0OO:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-static {p1}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v0, ";"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 v0, 0x0

    .line 42
    :goto_1
    array-length v1, p1

    .line 43
    if-ge v0, v1, :cond_1

    .line 44
    .line 45
    aget-object v1, p1, v0

    .line 46
    .line 47
    invoke-static {v1}, Lcom/ninja/engine/IT;->OooOO0o(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    aput-object v1, p1, v0

    .line 52
    .line 53
    add-int/lit8 v0, v0, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    aget-object v0, p1, v3

    .line 57
    .line 58
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    sput v0, Lcom/ninja/engine/IT;->OooO0OO:I

    .line 63
    .line 64
    sget-object v0, Lcom/ninja/engine/IT;->OooO0Oo:Lcom/ninja/engine/KT;

    .line 65
    .line 66
    aget-object p1, p1, v2

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Lcom/ninja/engine/KT;->OooO0oO(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/16 p1, 0x9

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 p1, 0x4

    .line 75
    goto :goto_0

    .line 76
    :goto_2
    return-void

    .line 77
    :pswitch_data_0
    .packed-switch 0x385
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic OoooOOO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 1

    .line 1
    iget p1, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v0, 0x385

    .line 4
    .line 5
    if-eq p1, v0, :cond_2

    .line 6
    .line 7
    const/16 v0, 0x387

    .line 8
    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    const/16 v0, 0x3e7

    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/16 p1, 0x9

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p1, 0x3

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    return-void
.end method

.method public static synthetic o000oOoO(Lcom/ninja/engine/LT;Lcom/ninja/engine/ic;)V
    .locals 1

    .line 1
    iget p1, p1, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v0, 0x3e7

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x9

    .line 8
    .line 9
    :goto_0
    invoke-interface {p0, p1}, Lcom/ninja/engine/LT;->OooO00o(I)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :goto_1
    return-void
.end method
