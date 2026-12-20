.class public Lcom/ninja/engine/VF;
.super Lcom/ninja/engine/TF;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/VF$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooOoo:Ljava/nio/charset/Charset;

.field public static final OooOooO:I = 0x0

.field public static final OooOooo:I = 0x1

.field public static final Oooo:I = 0xc

.field public static final Oooo0:I = 0x5

.field public static final Oooo000:I = 0x2

.field public static final Oooo00O:I = 0x3

.field public static final Oooo00o:I = 0x4

.field public static final Oooo0O0:I = 0x6

.field public static final Oooo0OO:I = 0x7

.field public static final Oooo0o:I = 0x9

.field public static final Oooo0o0:I = 0x8

.field public static final Oooo0oO:I = 0xa

.field public static final Oooo0oo:I = 0xb

.field public static final OoooO0:I = 0xe

.field public static final OoooO00:I = 0xd


# instance fields
.field public OooOo:Lcom/ninja/engine/VF$OooO0O0;

.field public final OooOo0:Ljava/io/DataOutputStream;

.field public final OooOo00:Ljava/io/DataInputStream;

.field public OooOo0O:Ljava/io/DataInputStream;

.field public OooOo0o:Ljava/io/DataOutputStream;

.field public OooOoO:I

.field public OooOoO0:Z

.field public OooOoOO:I

.field public OooOoo0:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "UTF-16"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/ninja/engine/VF;->OooOoo:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .locals 6

    .line 1
    new-instance v3, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v3}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    new-instance v4, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v4}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    new-instance v5, Lcom/ninja/engine/o00ooo0o;

    invoke-direct {v5}, Lcom/ninja/engine/o00ooo0o;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/VF;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            "Lcom/ninja/engine/o00ooo0o<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;",
            "Lcom/ninja/engine/o00ooo0o<",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Method;",
            ">;",
            "Lcom/ninja/engine/o00ooo0o<",
            "Ljava/lang/String;",
            "Ljava/lang/Class;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p3, p4, p5}, Lcom/ninja/engine/TF;-><init>(Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;)V

    const/4 p3, 0x0

    iput p3, p0, Lcom/ninja/engine/VF;->OooOoO:I

    const/4 p3, -0x1

    iput p3, p0, Lcom/ninja/engine/VF;->OooOoOO:I

    iput p3, p0, Lcom/ninja/engine/VF;->OooOoo0:I

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    new-instance p4, Ljava/io/DataInputStream;

    new-instance p5, Lcom/ninja/engine/VF$OooO00o;

    invoke-direct {p5, p0, p1}, Lcom/ninja/engine/VF$OooO00o;-><init>(Lcom/ninja/engine/VF;Ljava/io/InputStream;)V

    invoke-direct {p4, p5}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    goto :goto_0

    :cond_0
    move-object p4, p3

    :goto_0
    iput-object p4, p0, Lcom/ninja/engine/VF;->OooOo00:Ljava/io/DataInputStream;

    if-eqz p2, :cond_1

    new-instance p3, Ljava/io/DataOutputStream;

    invoke-direct {p3, p2}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    :cond_1
    iput-object p3, p0, Lcom/ninja/engine/VF;->OooOo0:Ljava/io/DataOutputStream;

    iput-object p4, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    iput-object p3, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    return-void
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo:Lcom/ninja/engine/VF$OooO0O0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    iget-object v0, v0, Lcom/ninja/engine/VF$OooO0O0;->OooO00o:Ljava/io/ByteArrayOutputStream;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo:Lcom/ninja/engine/VF$OooO0O0;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/VF$OooO0O0;->OooO00o()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/ninja/engine/VF;->OooOo:Lcom/ninja/engine/VF$OooO0O0;

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :goto_1
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v1

    .line 31
    :cond_1
    :goto_2
    return-void
.end method

.method public OooO0OO()Lcom/ninja/engine/TF;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/VF;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/TF;->OooO00o:Lcom/ninja/engine/o00ooo0o;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/TF;->OooO0O0:Lcom/ninja/engine/o00ooo0o;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/ninja/engine/TF;->OooO0OO:Lcom/ninja/engine/o00ooo0o;

    .line 12
    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/VF;-><init>(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;Lcom/ninja/engine/o00ooo0o;)V

    .line 15
    .line 16
    .line 17
    return-object v6
.end method

.method public OooOO0o()Z
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readBoolean()Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public OooOOOo()Landroid/os/Bundle;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->Oooo0o0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->Ooooo0o()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->Oooo0o0()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    invoke-virtual {p0, v4, v3, v1}, Lcom/ninja/engine/VF;->o000O000(ILjava/lang/String;Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-object v1
.end method

.method public OooOOoo()[B
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/io/DataInputStream;->readFully([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return-object v0

    .line 21
    :goto_0
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    throw v1
.end method

.method public OooOo0O()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooOoO0()D
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readDouble()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-wide v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public Oooo000(I)Z
    .locals 4

    .line 1
    :goto_0
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/VF;->OooOoOO:I

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-lez v1, :cond_1

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    iget v1, p0, Lcom/ninja/engine/VF;->OooOoO:I

    .line 24
    .line 25
    iget v2, p0, Lcom/ninja/engine/VF;->OooOoo0:I

    .line 26
    .line 27
    if-ge v1, v2, :cond_2

    .line 28
    .line 29
    iget-object v3, p0, Lcom/ninja/engine/VF;->OooOo00:Ljava/io/DataInputStream;

    .line 30
    .line 31
    sub-int/2addr v2, v1

    .line 32
    int-to-long v1, v2

    .line 33
    invoke-virtual {v3, v1, v2}, Ljava/io/InputStream;->skip(J)J

    .line 34
    .line 35
    .line 36
    :cond_2
    const/4 v1, -0x1

    .line 37
    iput v1, p0, Lcom/ninja/engine/VF;->OooOoo0:I

    .line 38
    .line 39
    iget-object v1, p0, Lcom/ninja/engine/VF;->OooOo00:Ljava/io/DataInputStream;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/io/DataInputStream;->readInt()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    iput v0, p0, Lcom/ninja/engine/VF;->OooOoO:I

    .line 46
    .line 47
    const v2, 0xffff

    .line 48
    .line 49
    .line 50
    and-int v3, v1, v2

    .line 51
    .line 52
    if-ne v3, v2, :cond_3

    .line 53
    .line 54
    iget-object v3, p0, Lcom/ninja/engine/VF;->OooOo00:Ljava/io/DataInputStream;

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/io/DataInputStream;->readInt()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    :cond_3
    shr-int/lit8 v1, v1, 0x10

    .line 61
    .line 62
    and-int/2addr v1, v2

    .line 63
    iput v1, p0, Lcom/ninja/engine/VF;->OooOoOO:I

    .line 64
    .line 65
    iput v3, p0, Lcom/ninja/engine/VF;->OooOoo0:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catch_0
    return v0
.end method

.method public Oooo00O()F
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readFloat()F

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public Oooo0o0()I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public OoooO00()J
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readLong()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-wide v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public Ooooo0o()Ljava/lang/String;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/VF;->OooOo0O:Ljava/io/DataInputStream;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/io/DataInputStream;->readFully([B)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/String;

    .line 17
    .line 18
    sget-object v2, Lcom/ninja/engine/VF;->OooOoo:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-direct {v1, v0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-object v1

    .line 24
    :catch_0
    move-exception v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    return-object v0

    .line 28
    :goto_0
    new-instance v1, Lcom/ninja/engine/TF$OooO0O0;

    .line 29
    .line 30
    invoke-direct {v1, v0}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    throw v1
.end method

.method public OooooOO()Landroid/os/IBinder;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OoooooO(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->OooO00o()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/VF$OooO0O0;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/ninja/engine/VF;->OooOo0:Ljava/io/DataOutputStream;

    .line 7
    .line 8
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/VF$OooO0O0;-><init>(ILjava/io/DataOutputStream;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/VF;->OooOo:Lcom/ninja/engine/VF$OooO0O0;

    .line 12
    .line 13
    iget-object p1, v0, Lcom/ninja/engine/VF$OooO0O0;->OooO0O0:Ljava/io/DataOutputStream;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 16
    .line 17
    return-void
.end method

.method public Ooooooo(ZZ)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/ninja/engine/VF;->OooOoO0:Z

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string p2, "Serialization of this object is not allowed"

    .line 9
    .line 10
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public o00000O0(F)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/DataOutputStream;->writeFloat(F)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Lcom/ninja/engine/TF$OooO0O0;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public o00000o0(I)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Lcom/ninja/engine/TF$OooO0O0;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public o0000O(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/VF;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "Parcelables cannot be written to an OutputStream"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public o0000O00(J)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/io/DataOutputStream;->writeLong(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Lcom/ninja/engine/TF$OooO0O0;

    .line 9
    .line 10
    invoke-direct {p2, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw p2
.end method

.method public o0000o0(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    sget-object v0, Lcom/ninja/engine/VF;->OooOoo:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 10
    .line 11
    array-length v1, p1

    .line 12
    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 24
    .line 25
    const/4 v0, -0x1

    .line 26
    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    :goto_1
    new-instance v0, Lcom/ninja/engine/TF$OooO0O0;

    .line 31
    .line 32
    invoke-direct {v0, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method

.method public o0000o0o(Landroid/os/IBinder;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/VF;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "Binders cannot be written to an OutputStream"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public o0000oO0(Landroid/os/IInterface;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/VF;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "Binders cannot be written to an OutputStream"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public final o000O000(ILjava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    new-instance p2, Ljava/lang/RuntimeException;

    .line 5
    .line 6
    new-instance p3, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "Unknown type "

    .line 12
    .line 13
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p2

    .line 27
    :pswitch_0
    invoke-virtual {p0}, Lcom/ninja/engine/TF;->Oooo0()[F

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :pswitch_1
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->Oooo00O()F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :pswitch_2
    invoke-virtual {p0}, Lcom/ninja/engine/TF;->OoooO0O()[J

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_3
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->OoooO00()J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    invoke-virtual {p3, p2, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :pswitch_4
    invoke-virtual {p0}, Lcom/ninja/engine/TF;->Oooo0oO()[I

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :pswitch_5
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->Oooo0o0()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_6
    invoke-virtual {p0}, Lcom/ninja/engine/TF;->OooOoOO()[D

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putDoubleArray(Ljava/lang/String;[D)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :pswitch_7
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->OooOoO0()D

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    invoke-virtual {p3, p2, v0, v1}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :pswitch_8
    invoke-virtual {p0}, Lcom/ninja/engine/TF;->OooOOO()[Z

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putBooleanArray(Ljava/lang/String;[Z)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_9
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->OooOO0o()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :pswitch_a
    const/4 p1, 0x0

    .line 109
    new-array p1, p1, [Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->OooOO0([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, [Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :pswitch_b
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->Ooooo0o()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p3, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :pswitch_c
    invoke-virtual {p0}, Lcom/ninja/engine/VF;->OooOOOo()Landroid/os/Bundle;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :pswitch_d
    const/4 p1, 0x0

    .line 138
    invoke-virtual {p3, p2, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 139
    .line 140
    .line 141
    :goto_0
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public o000OOo(D)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/io/DataOutputStream;->writeDouble(D)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Lcom/ninja/engine/TF$OooO0O0;

    .line 9
    .line 10
    invoke-direct {p2, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw p2
.end method

.method public final o000OoO(Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    :goto_0
    invoke-virtual {p0, p1}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 5
    .line 6
    .line 7
    goto/16 :goto_1

    .line 8
    .line 9
    :cond_0
    instance-of v0, p1, Landroid/os/Bundle;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/ninja/engine/VF;->o00ooo(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_1

    .line 23
    .line 24
    :cond_1
    instance-of v0, p1, Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x3

    .line 29
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 30
    .line 31
    .line 32
    check-cast p1, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/ninja/engine/VF;->o0000o0(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_2
    instance-of v0, p1, [Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 45
    .line 46
    .line 47
    check-cast p1, [Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->o0OoOo0([Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_1

    .line 53
    .line 54
    :cond_3
    instance-of v0, p1, Ljava/lang/Boolean;

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    const/4 v0, 0x5

    .line 59
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 60
    .line 61
    .line 62
    check-cast p1, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-virtual {p0, p1}, Lcom/ninja/engine/VF;->o00O0O(Z)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :cond_4
    instance-of v0, p1, [Z

    .line 74
    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    const/4 v0, 0x6

    .line 78
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 79
    .line 80
    .line 81
    check-cast p1, [Z

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->o00Ooo([Z)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_1

    .line 87
    .line 88
    :cond_5
    instance-of v0, p1, Ljava/lang/Double;

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    const/4 v0, 0x7

    .line 93
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 94
    .line 95
    .line 96
    check-cast p1, Ljava/lang/Double;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 99
    .line 100
    .line 101
    move-result-wide v0

    .line 102
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/VF;->o000OOo(D)V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_6
    instance-of v0, p1, [D

    .line 108
    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    const/16 v0, 0x8

    .line 112
    .line 113
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 114
    .line 115
    .line 116
    check-cast p1, [D

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->o000000O([D)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_7
    instance-of v0, p1, Ljava/lang/Integer;

    .line 123
    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    const/16 v0, 0x9

    .line 127
    .line 128
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 129
    .line 130
    .line 131
    check-cast p1, Ljava/lang/Integer;

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :cond_8
    instance-of v0, p1, [I

    .line 140
    .line 141
    if-eqz v0, :cond_9

    .line 142
    .line 143
    const/16 v0, 0xa

    .line 144
    .line 145
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 146
    .line 147
    .line 148
    check-cast p1, [I

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->o00000oO([I)V

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_9
    instance-of v0, p1, Ljava/lang/Long;

    .line 155
    .line 156
    if-eqz v0, :cond_a

    .line 157
    .line 158
    const/16 v0, 0xb

    .line 159
    .line 160
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 161
    .line 162
    .line 163
    check-cast p1, Ljava/lang/Long;

    .line 164
    .line 165
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 166
    .line 167
    .line 168
    move-result-wide v0

    .line 169
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/VF;->o0000O00(J)V

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_a
    instance-of v0, p1, [J

    .line 174
    .line 175
    if-eqz v0, :cond_b

    .line 176
    .line 177
    const/16 v0, 0xc

    .line 178
    .line 179
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 180
    .line 181
    .line 182
    check-cast p1, [J

    .line 183
    .line 184
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->o0000oO([J)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_b
    instance-of v0, p1, Ljava/lang/Float;

    .line 189
    .line 190
    if-eqz v0, :cond_c

    .line 191
    .line 192
    const/16 v0, 0xd

    .line 193
    .line 194
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 195
    .line 196
    .line 197
    check-cast p1, Ljava/lang/Float;

    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    invoke-virtual {p0, p1}, Lcom/ninja/engine/VF;->o00000O0(F)V

    .line 204
    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_c
    instance-of v0, p1, [F

    .line 208
    .line 209
    if-eqz v0, :cond_d

    .line 210
    .line 211
    const/16 v0, 0xe

    .line 212
    .line 213
    invoke-virtual {p0, v0}, Lcom/ninja/engine/VF;->o00000o0(I)V

    .line 214
    .line 215
    .line 216
    check-cast p1, [F

    .line 217
    .line 218
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TF;->o00000OO([F)V

    .line 219
    .line 220
    .line 221
    :goto_1
    return-void

    .line 222
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 223
    .line 224
    new-instance v1, Ljava/lang/StringBuilder;

    .line 225
    .line 226
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 227
    .line 228
    .line 229
    const-string v2, "Unsupported type "

    .line 230
    .line 231
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw v0
.end method

.method public o000oOoO()Landroid/os/Parcelable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroid/os/Parcelable;",
            ">()TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public o00O0O(Z)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/DataOutputStream;->writeBoolean(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Lcom/ninja/engine/TF$OooO0O0;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public o00oO0O([B)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 4
    .line 5
    array-length v1, p1

    .line 6
    invoke-virtual {v0, v1}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :goto_1
    new-instance v0, Lcom/ninja/engine/TF$OooO0O0;

    .line 25
    .line 26
    invoke-direct {v0, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public o00ooo(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lcom/ninja/engine/VF;->o0000o0(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0, v1}, Lcom/ninja/engine/VF;->o000OoO(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 46
    .line 47
    const/4 v0, -0x1

    .line 48
    invoke-virtual {p1, v0}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void

    .line 52
    :goto_1
    new-instance v0, Lcom/ninja/engine/TF$OooO0O0;

    .line 53
    .line 54
    invoke-direct {v0, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public o0Oo0oo(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/VF;->OooOoO0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 7
    .line 8
    const-string v0, "CharSequence cannot be written to an OutputStream"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public o0ooOOo([BII)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 4
    .line 5
    invoke-virtual {v0, p3}, Ljava/io/DataOutputStream;->writeInt(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 9
    .line 10
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/DataOutputStream;->write([BII)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/VF;->OooOo0o:Ljava/io/DataOutputStream;

    .line 17
    .line 18
    const/4 p2, -0x1

    .line 19
    invoke-virtual {p1, p2}, Ljava/io/DataOutputStream;->writeInt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :goto_1
    new-instance p2, Lcom/ninja/engine/TF$OooO0O0;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Lcom/ninja/engine/TF$OooO0O0;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw p2
.end method
