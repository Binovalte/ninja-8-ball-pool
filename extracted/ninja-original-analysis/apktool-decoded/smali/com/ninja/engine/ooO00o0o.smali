.class public final Lcom/ninja/engine/ooO00o0o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0OO:[I


# instance fields
.field public final OooO00o:[I

.field public final OooO0O0:I
    .annotation build Lcom/ninja/engine/ww;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget v0, Lcom/ninja/engine/ak$OooO0OO;->o00OO0o:I

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/ak$OooO0OO;->o00OOO00:I

    .line 4
    .line 5
    sget v2, Lcom/ninja/engine/ak$OooO0OO;->o00OO0oO:I

    .line 6
    .line 7
    sget v3, Lcom/ninja/engine/ak$OooO0OO;->o00OOO0:I

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [I

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/ninja/engine/ooO00o0o;->OooO0OO:[I

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>([II)V
    .locals 1
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation

        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    array-length v0, p1

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p2, "Theme overlay should be used with the accompanying int[] attributes."

    .line 13
    .line 14
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/ooO00o0o;->OooO00o:[I

    .line 19
    .line 20
    iput p2, p0, Lcom/ninja/engine/ooO00o0o;->OooO0O0:I

    .line 21
    .line 22
    return-void
.end method

.method public static OooO00o([I)Lcom/ninja/engine/ooO00o0o;
    .locals 2
    .param p0    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation

        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00o0o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/ooO00o0o;-><init>([II)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static OooO0O0([II)Lcom/ninja/engine/ooO00o0o;
    .locals 1
    .param p0    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation

        .annotation build Lcom/ninja/engine/o0O00Ooo;
        .end annotation
    .end param
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00o0o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/ooO00o0o;-><init>([II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0OO()Lcom/ninja/engine/ooO00o0o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooO00o0o;->OooO0OO:[I

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/ak$OooOOO;->o0ooO0O0:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/ooO00o0o;->OooO0O0([II)Lcom/ninja/engine/ooO00o0o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method public OooO0Oo()[I
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00o0o;->OooO00o:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()I
    .locals 1
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooO00o0o;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method
