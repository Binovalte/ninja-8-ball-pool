.class public final Lcom/ninja/engine/oOOOooOo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;
.implements Lcom/ninja/engine/oOOOooo0;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/DropSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n1#2:681\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "TT;>;",
        "Lcom/ninja/engine/oOOOooo0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/DropSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n1#2:681\n*E\n"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/bq;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;I)V
    .locals 1
    .param p1    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;I)V"
        }
    .end annotation

    .line 1
    const-string v0, "sequence"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oOOOooOo;->OooO00o:Lcom/ninja/engine/bq;

    .line 10
    .line 11
    iput p2, p0, Lcom/ninja/engine/oOOOooOo;->OooO0O0:I

    .line 12
    .line 13
    if-ltz p2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v0, "count must be non-negative, but was "

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 p2, 0x2e

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p2
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oOOOooOo;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/oOOOooOo;->OooO0O0:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/oOOOooOo;)Lcom/ninja/engine/bq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOOOooOo;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public OooO00o(I)Lcom/ninja/engine/bq;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOooOo;->OooO0O0:I

    .line 2
    .line 3
    add-int v1, v0, p1

    .line 4
    .line 5
    if-gez v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/Kx;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/Kx;-><init>(Lcom/ninja/engine/bq;I)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Lcom/ninja/engine/Aw;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/ninja/engine/oOOOooOo;->OooO00o:Lcom/ninja/engine/bq;

    .line 16
    .line 17
    invoke-direct {p1, v2, v0, v1}, Lcom/ninja/engine/Aw;-><init>(Lcom/ninja/engine/bq;II)V

    .line 18
    .line 19
    .line 20
    move-object v0, p1

    .line 21
    :goto_0
    return-object v0
.end method

.method public OooO0O0(I)Lcom/ninja/engine/bq;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOOOooOo;->OooO0O0:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOOOooOo;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oOOOooOo;-><init>(Lcom/ninja/engine/bq;I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Lcom/ninja/engine/oOOOooOo;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/oOOOooOo;->OooO00o:Lcom/ninja/engine/bq;

    .line 15
    .line 16
    invoke-direct {p1, v1, v0}, Lcom/ninja/engine/oOOOooOo;-><init>(Lcom/ninja/engine/bq;I)V

    .line 17
    .line 18
    .line 19
    move-object v0, p1

    .line 20
    :goto_0
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOOOooOo$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOOooOo$OooO00o;-><init>(Lcom/ninja/engine/oOOOooOo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
