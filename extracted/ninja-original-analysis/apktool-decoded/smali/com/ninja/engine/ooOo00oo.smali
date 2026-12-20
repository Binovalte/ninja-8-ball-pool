.class public abstract Lcom/ninja/engine/ooOo00oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/animation/Animator;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/ooOo0;

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/oOOOooO$OooO00o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-ge v0, p1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/ooOo00oo;->OooO0O0:Ljava/util/List;

    .line 15
    .line 16
    new-instance v2, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 17
    .line 18
    invoke-direct {v2}, Lcom/ninja/engine/oOOOooO$OooO00o;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method


# virtual methods
.method public abstract OooO()V
.end method

.method public abstract OooO00o()V
.end method

.method public OooO0O0(III)F
    .locals 0

    .line 1
    sub-int/2addr p1, p2

    .line 2
    int-to-float p1, p1

    .line 3
    int-to-float p2, p3

    .line 4
    div-float/2addr p1, p2

    .line 5
    return p1
.end method

.method public abstract OooO0OO()V
.end method

.method public abstract OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public abstract OooO0o()V
.end method

.method public OooO0o0(Lcom/ninja/engine/ooOo0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOo00oo;->OooO00o:Lcom/ninja/engine/ooOo0;

    .line 2
    .line 3
    return-void
.end method

.method public abstract OooO0oO()V
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end method

.method public abstract OooO0oo(F)V
    .annotation build Lcom/ninja/engine/PH;
    .end annotation
.end method

.method public abstract OooOO0()V
.end method
