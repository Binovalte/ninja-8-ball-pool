.class public abstract Lcom/ninja/engine/sB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<CHI",
        "LD:Lcom/ninja/engine/sB<",
        "TCHI",
        "LD;",
        "TTranscodeType;>;TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/lB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/lB<",
            "-TTranscodeType;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/ninja/engine/X9;->OooO0OO()Lcom/ninja/engine/lB;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/ninja/engine/sB;->OooOOoo:Lcom/ninja/engine/lB;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/lB;)Lcom/ninja/engine/sB;
    .locals 0
    .param p1    # Lcom/ninja/engine/lB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/lB<",
            "-TTranscodeType;>;)TCHI",
            "LD;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/lB;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/sB;->OooOOoo:Lcom/ninja/engine/lB;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/sB;->OooO0o()Lcom/ninja/engine/sB;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final OooO0OO()Lcom/ninja/engine/sB;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TCHI",
            "LD;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/sB;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ljava/lang/RuntimeException;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public final OooO0Oo()Lcom/ninja/engine/sB;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TCHI",
            "LD;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/X9;->OooO0OO()Lcom/ninja/engine/lB;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/ninja/engine/sB;->OooO(Lcom/ninja/engine/lB;)Lcom/ninja/engine/sB;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final OooO0o()Lcom/ninja/engine/sB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TCHI",
            "LD;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public final OooO0o0()Lcom/ninja/engine/lB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/lB<",
            "-TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/sB;->OooOOoo:Lcom/ninja/engine/lB;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oO(I)Lcom/ninja/engine/sB;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TCHI",
            "LD;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/gG;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/gG;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/sB;->OooO(Lcom/ninja/engine/lB;)Lcom/ninja/engine/sB;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final OooOO0(Lcom/ninja/engine/XG$OooO00o;)Lcom/ninja/engine/sB;
    .locals 1
    .param p1    # Lcom/ninja/engine/XG$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/XG$OooO00o;",
            ")TCHI",
            "LD;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/QG;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/QG;-><init>(Lcom/ninja/engine/XG$OooO00o;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/ninja/engine/sB;->OooO(Lcom/ninja/engine/lB;)Lcom/ninja/engine/sB;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/sB;->OooO0OO()Lcom/ninja/engine/sB;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/sB;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/sB;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/sB;->OooOOoo:Lcom/ninja/engine/lB;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/sB;->OooOOoo:Lcom/ninja/engine/lB;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/ninja/engine/dF;->OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/sB;->OooOOoo:Lcom/ninja/engine/lB;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method
