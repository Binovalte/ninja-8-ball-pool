.class public final Lcom/ninja/engine/jq$OooOOOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/jq;->o000o0o(Lcom/ninja/engine/bq;Ljava/lang/Iterable;)Lcom/ninja/engine/bq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Lcom/ninja/engine/bq;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Iterable;Lcom/ninja/engine/bq;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+TT;>;",
            "Lcom/ninja/engine/bq<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/jq$OooOOOO;->OooO00o:Ljava/lang/Iterable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/jq$OooOOOO;->OooO0O0:Lcom/ninja/engine/bq;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 3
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
    iget-object v0, p0, Lcom/ninja/engine/jq$OooOOOO;->OooO00o:Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/o0oooOo0;->o00oO0O(Ljava/lang/Iterable;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/jq$OooOOOO;->OooO0O0:Lcom/ninja/engine/bq;

    .line 14
    .line 15
    :goto_0
    invoke-interface {v0}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/jq$OooOOOO;->OooO0O0:Lcom/ninja/engine/bq;

    .line 21
    .line 22
    new-instance v2, Lcom/ninja/engine/jq$OooOOOO$OooO00o;

    .line 23
    .line 24
    invoke-direct {v2, v0}, Lcom/ninja/engine/jq$OooOOOO$OooO00o;-><init>(Ljava/util/Collection;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v1, v2}, Lcom/ninja/engine/jq;->o0ooOO0(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    goto :goto_0
.end method
