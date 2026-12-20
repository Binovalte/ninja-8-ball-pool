.class public Lcom/ninja/engine/G6$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/G6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/ooooOoO;

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/ooooOoO;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/oO0oOo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0oOo0<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oO0oOo0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0oOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/oO0oOo0<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Ljava/util/List;Lcom/ninja/engine/oO0oOo0;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/ooooOoO;Ljava/util/List;Lcom/ninja/engine/oO0oOo0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oO0oOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ooooOoO;",
            ">;",
            "Lcom/ninja/engine/oO0oOo0<",
            "TData;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/ooooOoO;

    iput-object p1, p0, Lcom/ninja/engine/G6$OooO00o;->OooO00o:Lcom/ninja/engine/ooooOoO;

    invoke-static {p2}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    iput-object p1, p0, Lcom/ninja/engine/G6$OooO00o;->OooO0O0:Ljava/util/List;

    invoke-static {p3}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oO0oOo0;

    iput-object p1, p0, Lcom/ninja/engine/G6$OooO00o;->OooO0OO:Lcom/ninja/engine/oO0oOo0;

    return-void
.end method
