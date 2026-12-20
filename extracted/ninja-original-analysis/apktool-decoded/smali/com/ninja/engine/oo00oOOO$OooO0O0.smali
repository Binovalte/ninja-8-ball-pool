.class public Lcom/ninja/engine/oo00oOOO$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo00oOOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# static fields
.field public static final OooO0OO:I = 0x0

.field public static final OooO0Oo:I = 0x1

.field public static final OooO0o0:I = 0x2


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[",
            "Lcom/ninja/engine/oo00oOOO$OooO0OO;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 0
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "[",
            "Lcom/ninja/engine/oo00oOOO$OooO0OO;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO00o:I

    iput-object p2, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0O0:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(I[Lcom/ninja/engine/oo00oOOO$OooO0OO;)V
    .locals 0
    .param p2    # [Lcom/ninja/engine/oo00oOOO$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO00o:I

    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0O0:Ljava/util/List;

    return-void
.end method

.method public static OooO00o(ILjava/util/List;)Lcom/ninja/engine/oo00oOOO$OooO0O0;
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "[",
            "Lcom/ninja/engine/oo00oOOO$OooO0OO;",
            ">;)",
            "Lcom/ninja/engine/oo00oOOO$OooO0O0;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00oOOO$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00oOOO$OooO0O0;-><init>(ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0O0(I[Lcom/ninja/engine/oo00oOOO$OooO0OO;)Lcom/ninja/engine/oo00oOOO$OooO0O0;
    .locals 1
    .param p1    # [Lcom/ninja/engine/oo00oOOO$OooO0OO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00oOOO$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00oOOO$OooO0O0;-><init>(I[Lcom/ninja/engine/oo00oOOO$OooO0OO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public OooO0OO()[Lcom/ninja/engine/oo00oOOO$OooO0OO;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0O0:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [Lcom/ninja/engine/oo00oOOO$OooO0OO;

    .line 9
    .line 10
    return-object v0
.end method

.method public OooO0Oo()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "[",
            "Lcom/ninja/engine/oo00oOOO$OooO0OO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0O0:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO0O0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-le v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    return v1
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo00oOOO$OooO0O0;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method
