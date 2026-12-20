.class public final Lcom/ninja/engine/A8$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Lcom/ninja/engine/oooo0oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/A8$OooO00o;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TE;>;",
        "Lcom/ninja/engine/oooo0oO;"
    }
.end annotation


# instance fields
.field public OooOOoo:I

.field public final synthetic OooOo0:Lcom/ninja/engine/A8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/A8<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooOo00:Ljava/util/Iterator;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/A8;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/A8<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOo0:Lcom/ninja/engine/A8;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    iput v0, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOOoo:I

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/A8$OooO00o$OooO00o$OooO00o;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p1, p0, v1}, Lcom/ninja/engine/A8$OooO00o$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/A8;Lcom/ninja/engine/A8$OooO00o$OooO00o;Lcom/ninja/engine/oOo00OOO;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO00o(Lcom/ninja/engine/oo0OO0oo;)Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOo00:Ljava/util/Iterator;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0O0()Ljava/util/Iterator;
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
    iget-object v0, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOo00:Ljava/util/Iterator;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOo00:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public next()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOo00:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public remove()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOo0:Lcom/ninja/engine/A8;

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Lcom/ninja/engine/A8;->Ooooooo(I)V

    .line 9
    .line 10
    .line 11
    iput v1, p0, Lcom/ninja/engine/A8$OooO00o$OooO00o;->OooOOoo:I

    .line 12
    .line 13
    :cond_0
    return-void
.end method
