.class public final Lcom/ninja/engine/oOoooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        "E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "TE;>;"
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
            "TT;TR;>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TR;",
            "Ljava/util/Iterator<",
            "TE;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+TR;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TR;+",
            "Ljava/util/Iterator<",
            "+TE;>;>;)V"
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
    const-string v0, "transformer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "iterator"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/ninja/engine/oOoooO0o;->OooO00o:Lcom/ninja/engine/bq;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/ninja/engine/oOoooO0o;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/ninja/engine/oOoooO0o;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/oOoooO0o;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOoooO0o;->OooO0OO:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/oOoooO0o;)Lcom/ninja/engine/bq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOoooO0o;->OooO00o:Lcom/ninja/engine/bq;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/oOoooO0o;)Lcom/ninja/engine/oo0OO00;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oOoooO0o;->OooO0O0:Lcom/ninja/engine/oo0OO00;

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
            "TE;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoooO0o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOoooO0o$OooO00o;-><init>(Lcom/ninja/engine/oOoooO0o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
