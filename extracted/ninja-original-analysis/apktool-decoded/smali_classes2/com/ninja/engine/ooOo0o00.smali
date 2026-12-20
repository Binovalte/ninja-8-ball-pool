.class public final Lcom/ninja/engine/ooOo0o00;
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
        "Lcom/ninja/engine/ooOo0Oo<",
        "+TT;>;>;"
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


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bq;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/bq;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/bq<",
            "+TT;>;)V"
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
    iput-object p1, p0, Lcom/ninja/engine/ooOo0o00;->OooO00o:Lcom/ninja/engine/bq;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/ooOo0o00;)Lcom/ninja/engine/bq;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/ooOo0o00;->OooO00o:Lcom/ninja/engine/bq;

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
            "Lcom/ninja/engine/ooOo0Oo<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOo0o00$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/ooOo0o00$OooO00o;-><init>(Lcom/ninja/engine/ooOo0o00;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
