.class public final Lcom/ninja/engine/jq$OooOoO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/jq;->o00O0O0(Lcom/ninja/engine/bq;Ljava/util/Comparator;)Lcom/ninja/engine/bq;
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
.field public final synthetic OooO00o:Lcom/ninja/engine/bq;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bq<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;Ljava/util/Comparator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Ljava/util/Comparator<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/jq$OooOoO0;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/jq$OooOoO0;->OooO0O0:Ljava/util/Comparator;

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
    .locals 2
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
    iget-object v0, p0, Lcom/ninja/engine/jq$OooOoO0;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/jq;->o00O0oO(Lcom/ninja/engine/bq;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/jq$OooOoO0;->OooO0O0:Ljava/util/Comparator;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/o0oooOo0;->o00o0O(Ljava/util/List;Ljava/util/Comparator;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
