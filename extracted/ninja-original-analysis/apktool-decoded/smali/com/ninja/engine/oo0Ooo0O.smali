.class public final Lcom/ninja/engine/oo0Ooo0O;
.super Lcom/ninja/engine/sB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/sB<",
        "Lcom/ninja/engine/oo0Ooo0O<",
        "TTranscodeType;>;TTranscodeType;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/sB;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooOOO(I)Lcom/ninja/engine/oo0Ooo0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TranscodeType:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lcom/ninja/engine/oo0Ooo0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0Ooo0O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0Ooo0O;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/sB;->OooO0oO(I)Lcom/ninja/engine/sB;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/oo0Ooo0O;

    .line 11
    .line 12
    return-object p0
.end method

.method public static OooOOOO(Lcom/ninja/engine/lB;)Lcom/ninja/engine/oo0Ooo0O;
    .locals 1
    .param p0    # Lcom/ninja/engine/lB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TranscodeType:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/lB<",
            "-TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0Ooo0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0Ooo0O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0Ooo0O;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/sB;->OooO(Lcom/ninja/engine/lB;)Lcom/ninja/engine/sB;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/oo0Ooo0O;

    .line 11
    .line 12
    return-object p0
.end method

.method public static OooOOOo(Lcom/ninja/engine/XG$OooO00o;)Lcom/ninja/engine/oo0Ooo0O;
    .locals 1
    .param p0    # Lcom/ninja/engine/XG$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TranscodeType:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/XG$OooO00o;",
            ")",
            "Lcom/ninja/engine/oo0Ooo0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0Ooo0O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0Ooo0O;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/sB;->OooOO0(Lcom/ninja/engine/XG$OooO00o;)Lcom/ninja/engine/sB;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/oo0Ooo0O;

    .line 11
    .line 12
    return-object p0
.end method

.method public static OooOOo0()Lcom/ninja/engine/oo0Ooo0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TranscodeType:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/ninja/engine/oo0Ooo0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0Ooo0O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0Ooo0O;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/sB;->OooO0Oo()Lcom/ninja/engine/sB;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/ninja/engine/oo0Ooo0O;

    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oo0Ooo0O;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/ninja/engine/sB;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/sB;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
