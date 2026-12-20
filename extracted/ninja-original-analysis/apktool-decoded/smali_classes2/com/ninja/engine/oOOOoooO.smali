.class public final Lcom/ninja/engine/oOOOoooO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "TT;>;"
    }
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

.field public final OooO0O0:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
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
    const-string v0, "predicate"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/oOOOoooO;->OooO00o:Lcom/ninja/engine/bq;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/oOOOoooO;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oOOOoooO;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOOOoooO;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/oOOOoooO;)Lcom/ninja/engine/bq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOOOoooO;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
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
    new-instance v0, Lcom/ninja/engine/oOOOoooO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOOoooO$OooO00o;-><init>(Lcom/ninja/engine/oOOOoooO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
