.class public final Lcom/ninja/engine/O0OO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO(Lcom/ninja/engine/oo000oo0;)Lcom/ninja/engine/oO0OoO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "*>;)",
            "Lcom/ninja/engine/oO0OoO;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static final OooO00o(Lcom/ninja/engine/oo000oo0;Ljava/util/concurrent/CancellationException;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "cancel() is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().cancel() instead or specify the receiver of cancel() explicitly"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "currentCoroutineContext().cancel(cause)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "*>;",
            "Ljava/util/concurrent/CancellationException;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/oo000oo0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/O0OO0o;->OooO00o(Lcom/ninja/engine/oo000oo0;Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final OooO0OO(Lcom/ninja/engine/kr;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/kr;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Applying \'cancellable\' to a SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/kr;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        message = "SharedFlow never completes, so this operator typically has not effect, it can only catch exceptions from \'onSubscribe\' operator"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;-",
            "Ljava/lang/Throwable;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00O00o;->OooOo0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0o(Lcom/ninja/engine/kr;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        message = "SharedFlow never completes, so this terminal operation never completes."
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00O00o;->OoooOo0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/fv;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/fv;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Applying \'conflate\' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/fv<",
            "+TT;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static final OooO0oO(Lcom/ninja/engine/fv;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/fv;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Applying \'distinctUntilChanged\' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/fv<",
            "+TT;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static final OooO0oo(Lcom/ninja/engine/kr;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/kr;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Applying \'flowOn\' to SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;",
            "Lcom/ninja/engine/oO0OoO;",
            ")",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static synthetic OooOO0(Lcom/ninja/engine/oo000oo0;)V
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "coroutineContext is resolved into the property of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext() instead or specify the receiver of coroutineContext explicitly"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "currentCoroutineContext()"
            imports = {}
        .end subannotation
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooOO0O(Lcom/ninja/engine/oo000oo0;)Z
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00O00o;->o0000Oo0()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/ninja/engine/O000000O;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static synthetic OooOO0o(Lcom/ninja/engine/oo000oo0;)V
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "isActive is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().isActive or cancellable() operator instead or specify the receiver of isActive explicitly. Additionally, flow {} builder emissions are cancellable by default."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "currentCoroutineContext().isActive"
            imports = {}
        .end subannotation
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic OooOOO(Lcom/ninja/engine/kr;JLcom/ninja/engine/oo0OO0oo;ILjava/lang/Object;)Lcom/ninja/engine/oo000oO;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-wide p1, 0x7fffffffffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 11
    .line 12
    if-eqz p4, :cond_1

    .line 13
    .line 14
    new-instance p3, Lcom/ninja/engine/O0OO0o$OooO00o;

    .line 15
    .line 16
    const/4 p4, 0x0

    .line 17
    invoke-direct {p3, p4}, Lcom/ninja/engine/O0OO0o$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oo00O00o;->o000O00O(Lcom/ninja/engine/oo000oO;JLcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final OooOOO0(Lcom/ninja/engine/kr;JLcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        message = "SharedFlow never completes, so this operator has no effect."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;J",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/lang/Throwable;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oo00O00o;->o000O00O(Lcom/ninja/engine/oo000oO;JLcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooOOOO(Lcom/ninja/engine/kr;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        message = "SharedFlow never completes, so this operator has no effect."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;-",
            "Ljava/lang/Throwable;",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00O00o;->o000O0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooOOOo(Lcom/ninja/engine/kr;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        message = "SharedFlow never completes, so this terminal operation never completes."
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/util/List<",
            "+TT;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p0, v0, p1, v1, v0}, Lcom/ninja/engine/oo00O00o;->oooo00o(Lcom/ninja/engine/oo000oO;Ljava/util/List;Lcom/ninja/engine/oOo00OOO;ILjava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public static final OooOOo0(Lcom/ninja/engine/kr;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        message = "SharedFlow never completes, so this terminal operation never completes."
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/kr<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/util/Set<",
            "+TT;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p0, v0, p1, v1, v0}, Lcom/ninja/engine/oo00O00o;->o000o0O(Lcom/ninja/engine/oo000oO;Ljava/util/Set;Lcom/ninja/engine/oOo00OOO;ILjava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
