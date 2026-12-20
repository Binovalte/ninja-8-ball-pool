.class public Lcom/ninja/engine/QG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/lB;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/lB<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/XG$OooO00o;

.field public OooO0O0:Lcom/ninja/engine/XG;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/XG<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/XG$OooO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/QG;->OooO00o:Lcom/ninja/engine/XG$OooO00o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0oOo;Z)Lcom/ninja/engine/hB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0oOo;",
            "Z)",
            "Lcom/ninja/engine/hB<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0oOo;->OooOo0o:Lcom/ninja/engine/oO0oOo;

    .line 2
    .line 3
    if-eq p1, v0, :cond_2

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/QG;->OooO0O0:Lcom/ninja/engine/XG;

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    new-instance p1, Lcom/ninja/engine/XG;

    .line 13
    .line 14
    iget-object p2, p0, Lcom/ninja/engine/QG;->OooO00o:Lcom/ninja/engine/XG$OooO00o;

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lcom/ninja/engine/XG;-><init>(Lcom/ninja/engine/XG$OooO00o;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/ninja/engine/QG;->OooO0O0:Lcom/ninja/engine/XG;

    .line 20
    .line 21
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/QG;->OooO0O0:Lcom/ninja/engine/XG;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_2
    :goto_0
    invoke-static {}, Lcom/ninja/engine/X9;->OooO0O0()Lcom/ninja/engine/hB;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
