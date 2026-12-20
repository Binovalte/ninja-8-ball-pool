.class public final Lcom/ninja/engine/oo0OoOoO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Lcom/ninja/engine/oooo0o0o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo0OoOoO;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;",
        "Lcom/ninja/engine/oooo0o0o;"
    }
.end annotation


# instance fields
.field public OooOOoo:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic OooOo0:Lcom/ninja/engine/oo0OoOoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OoOoO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooOo00:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OoOoO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OoOoO<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo0:Lcom/ninja/engine/oo0OoOoO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x2

    .line 7
    iput p1, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 8
    .line 9
    return-void
.end method

.method private final OooO00o()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo0:Lcom/ninja/engine/oo0OoOoO;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/ninja/engine/oo0OoOoO;->OooO0OO(Lcom/ninja/engine/oo0OoOoO;)Lcom/ninja/engine/oo0OO00o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo0:Lcom/ninja/engine/oo0OoOoO;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/ninja/engine/oo0OoOoO;->OooO0Oo(Lcom/ninja/engine/oo0OoOoO;)Lcom/ninja/engine/oo0OO00;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOOoo:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOOoo:Ljava/lang/Object;

    .line 33
    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 v0, 0x1

    .line 39
    :goto_1
    iput v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final OooO0O0()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOOoo:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0o0(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOOoo:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public final OooO0oO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 2
    .line 3
    return-void
.end method

.method public hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooO00o()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 v1, 0x0

    .line 15
    :goto_0
    return v1
.end method

.method public next()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooO00o()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOOoo:Ljava/lang/Object;

    .line 13
    .line 14
    const-string v1, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    iput v1, p0, Lcom/ninja/engine/oo0OoOoO$OooO00o;->OooOo00:I

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw v0
.end method

.method public remove()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
