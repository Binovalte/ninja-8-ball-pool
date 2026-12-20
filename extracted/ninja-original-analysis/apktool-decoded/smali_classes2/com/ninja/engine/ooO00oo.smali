.class public final Lcom/ninja/engine/ooO00oo;
.super Lcom/ninja/engine/oo00oo;
.source "SourceFile"


# instance fields
.field public final OooOo0:Ljavax/crypto/Mac;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final OooOo00:Ljava/security/MessageDigest;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo00oo;-><init>(Lcom/ninja/engine/xt;)V

    :try_start_0
    invoke-static {p3}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ooO00oo;->OooOo0:Ljavax/crypto/Mac;

    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    invoke-virtual {p2}, Lcom/ninja/engine/o0Ooo00O;->OoooOoO()[B

    move-result-object p2

    invoke-direct {v0, p2, p3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, v0}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/ooO00oo;->OooOo00:Ljava/security/MessageDigest;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public constructor <init>(Lcom/ninja/engine/xt;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo00oo;-><init>(Lcom/ninja/engine/xt;)V

    :try_start_0
    invoke-static {p2}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ooO00oo;->OooOo00:Ljava/security/MessageDigest;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/ooO00oo;->OooOo0:Ljavax/crypto/Mac;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public static OooO0OO(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "HmacSHA1"

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooO0Oo(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "HmacSHA256"

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooO0o0(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "HmacSHA512"

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Lcom/ninja/engine/o0Ooo00O;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooO0oo(Lcom/ninja/engine/xt;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "MD5"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooOO0(Lcom/ninja/engine/xt;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "SHA-1"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooOO0O(Lcom/ninja/engine/xt;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "SHA-256"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static OooOO0o(Lcom/ninja/engine/xt;)Lcom/ninja/engine/ooO00oo;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oo;

    .line 2
    .line 3
    const-string v1, "SHA-512"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/ooO00oo;-><init>(Lcom/ninja/engine/xt;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public final OooO0O0()Lcom/ninja/engine/o0Ooo00O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00oo;->OooOo00:Ljava/security/MessageDigest;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ooO00oo;->OooOo0:Ljavax/crypto/Mac;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljavax/crypto/Mac;->doFinal()[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-static {v0}, Lcom/ninja/engine/o0Ooo00O;->Oooo0([B)Lcom/ninja/engine/o0Ooo00O;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOo00:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    move-wide v4, p2

    .line 6
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/eF;->OooO0O0(JJJ)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lcom/ninja/engine/o0Oo0Oo;->OooOOoo:Lcom/ninja/engine/Bp;

    .line 10
    .line 11
    const-wide/16 v1, 0x0

    .line 12
    .line 13
    :goto_0
    cmp-long v3, v1, p2

    .line 14
    .line 15
    if-gez v3, :cond_1

    .line 16
    .line 17
    sub-long v3, p2, v1

    .line 18
    .line 19
    iget v5, v0, Lcom/ninja/engine/Bp;->OooO0OO:I

    .line 20
    .line 21
    iget v6, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 22
    .line 23
    sub-int/2addr v5, v6

    .line 24
    int-to-long v5, v5

    .line 25
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    long-to-int v4, v3

    .line 30
    iget-object v3, p0, Lcom/ninja/engine/ooO00oo;->OooOo00:Ljava/security/MessageDigest;

    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    iget-object v5, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 35
    .line 36
    iget v6, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 37
    .line 38
    invoke-virtual {v3, v5, v6, v4}, Ljava/security/MessageDigest;->update([BII)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iget-object v3, p0, Lcom/ninja/engine/ooO00oo;->OooOo0:Ljavax/crypto/Mac;

    .line 43
    .line 44
    iget-object v5, v0, Lcom/ninja/engine/Bp;->OooO00o:[B

    .line 45
    .line 46
    iget v6, v0, Lcom/ninja/engine/Bp;->OooO0O0:I

    .line 47
    .line 48
    invoke-virtual {v3, v5, v6, v4}, Ljavax/crypto/Mac;->update([BII)V

    .line 49
    .line 50
    .line 51
    :goto_1
    int-to-long v3, v4

    .line 52
    add-long/2addr v1, v3

    .line 53
    iget-object v0, v0, Lcom/ninja/engine/Bp;->OooO0o:Lcom/ninja/engine/Bp;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/oo00oo;->OooOOO(Lcom/ninja/engine/o0Oo0Oo;J)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
