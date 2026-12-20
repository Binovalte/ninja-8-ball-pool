.class public final synthetic Lcom/ninja/engine/oo00OO00;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMigration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Migration.kt\nkotlinx/coroutines/flow/FlowKt__MigrationKt\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,496:1\n190#2:497\n*S KotlinDebug\n*F\n+ 1 Migration.kt\nkotlinx/coroutines/flow/FlowKt__MigrationKt\n*L\n435#1:497\n*E\n"
.end annotation


# direct methods
.method public static final OooO(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'concatWith\' is \'onCompletion\'. Use \'onCompletion { emit(value) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "onCompletion { emit(value) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;TT;)",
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

.method public static final OooO00o(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'cache()\' is \'shareIn\' with unlimited replay and \'started = SharingStared.Lazily\' argument\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.shareIn(scope, Int.MAX_VALUE, started = SharingStared.Lazily)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooO0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/ooo0000O;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/ooo0000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'combineLatest\' is \'combine\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "combine(this, other, other2, other3, transform)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT1;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT2;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT3;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT4;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT5;>;",
            "Lcom/ninja/engine/ooo0000O<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/ninja/engine/oo00O00o;->OooOoo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/ooo0000O;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOoO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oo0OOOoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'combineLatest\' is \'combine\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "combine(this, other, other2, other3, transform)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT1;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT2;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT3;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT4;>;",
            "Lcom/ninja/engine/oo0OOOoO<",
            "-TT1;-TT2;-TT3;-TT4;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oo00O00o;->OooOooO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOoO;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'combineLatest\' is \'combine\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "combine(this, other, other2, transform)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT1;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT2;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT3;>;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-TT1;-TT2;-TT3;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/oo00O00o;->OooOooo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'compose\' is \'let\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "let(transformer)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;+",
            "Lcom/ninja/engine/oo000oO<",
            "+TR;>;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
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

.method public static final OooO0o0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'combineLatest\' is \'combine\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.combine(other, transform)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT1;>;",
            "Lcom/ninja/engine/oo000oO<",
            "+TT2;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-TT1;-TT2;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oo00O00o;->Oooo000(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0oO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'concatMap\' is \'flatMapConcat\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "flatMapConcat(mapper)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;+",
            "Lcom/ninja/engine/oo000oO<",
            "+TR;>;>;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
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

.method public static final OooO0oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'concatWith\' is \'onCompletion\'. Use \'onCompletion { if (it == null) emitAll(other) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "onCompletion { if (it == null) emitAll(other) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOO0(Lcom/ninja/engine/oo000oO;J)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Use \'onEach { delay(timeMillis) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "onEach { delay(timeMillis) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;J)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO00$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lcom/ninja/engine/oo00OO00$OooO00o;-><init>(JLcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/ninja/engine/oo00O00o;->o0000o0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final OooOO0O(Lcom/ninja/engine/oo000oO;J)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Use \'onStart { delay(timeMillis) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "onStart { delay(timeMillis) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;J)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO00$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, v1}, Lcom/ninja/engine/oo00OO00$OooO0O0;-><init>(JLcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/ninja/engine/oo00O00o;->o0000oo0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final OooOO0o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue is \'flatMapConcat\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "flatMapConcat(mapper)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo000oO<",
            "+TR;>;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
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

.method public static final OooOOO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'forEach\' is \'collect\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "collect(action)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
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

.method public static final OooOOO0(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'flatten\' is \'flattenConcat\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "flattenConcat()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;>;)",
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

.method public static final OooOOOO(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'merge\' is \'flattenConcat\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "flattenConcat()"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;>;)",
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

.method public static final OooOOOo()Ljava/lang/Void;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Not implemented, should not be called"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public static final OooOOo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'onErrorXxx\' is \'catch\'. Use \'catch { emitAll(fallback) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "catch { emitAll(fallback) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOOo0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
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
        message = "Collect flow in the desired context instead"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOOoo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'onErrorXxx\' is \'catch\'. Use \'catch { emitAll(fallback) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "catch { emitAll(fallback) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOo(Lcom/ninja/engine/oo000oO;I)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'publish(bufferSize)\' is \'buffer\' followed by \'shareIn\'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to \'started = SharingStared.Lazily\' argument, \npublish().refCount() translates to \'started = SharingStared.WhileSubscribed()\' argument."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.buffer(bufferSize).shareIn(scope, 0)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;I)",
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

.method public static final OooOo0(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'onErrorXxx\' is \'catch\'. Use \'catch { e -> if (predicate(e)) emit(fallback) else throw e }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;TT;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO00$OooO0Oo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p2, p1, v1}, Lcom/ninja/engine/oo00OO00$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/ninja/engine/oo00O00o;->OooOo0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final OooOo00(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'onErrorXxx\' is \'catch\'. Use \'catch { emit(fallback) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "catch { emit(fallback) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;TT;)",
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

.method public static synthetic OooOo0O(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/oo000oO;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/ninja/engine/oo00OO00$OooO0OO;->OooOo00:Lcom/ninja/engine/oo00OO00$OooO0OO;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oo00O00o;->o0000oOO(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final OooOo0o(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'publish()\' is \'shareIn\'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to \'started = SharingStared.Lazily\' argument, \npublish().refCount() translates to \'started = SharingStared.WhileSubscribed()\' argument."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.shareIn(scope, 0)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOoO(Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'replay()\' is \'shareIn\' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to \'started = SharingStared.Lazily\' argument, \nreplay().refCount() translates to \'started = SharingStared.WhileSubscribed()\' argument."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.shareIn(scope, Int.MAX_VALUE)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOoO0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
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
        message = "Collect flow in the desired context instead"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final OooOoOO(Lcom/ninja/engine/oo000oO;I)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'replay(bufferSize)\' is \'shareIn\' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to \'started = SharingStared.Lazily\' argument, \nreplay().refCount() translates to \'started = SharingStared.WhileSubscribed()\' argument."
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.shareIn(scope, bufferSize)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;I)",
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

.method public static final OooOoo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "\'scanReduce\' was renamed to \'runningReduce\' to be consistent with Kotlin standard library"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "runningReduce(operation)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-TT;-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00O00o;->o000O0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooOoo0(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation

        .annotation build Lcom/ninja/engine/o0ooOOO0;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow has less verbose \'scan\' shortcut"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "scan(initial, operation)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;TR;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-TR;-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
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

.method public static final OooOooO(Lcom/ninja/engine/oo000oO;I)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'skip\' is \'drop\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "drop(count)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;I)",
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

.method public static final OooOooo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo000oO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'startWith\' is \'onStart\'. Use \'onStart { emitAll(other) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "onStart { emitAll(other) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final Oooo0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Use \'launchIn\' with \'onEach\', \'onCompletion\' and \'catch\' instead"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/lang/Throwable;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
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

.method public static final Oooo000(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogue of \'startWith\' is \'onStart\'. Use \'onStart { emit(value) }\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "onStart { emit(value) }"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;TT;)",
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

.method public static final Oooo00O(Lcom/ninja/engine/oo000oO;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Use \'launchIn\' with \'onEach\', \'onCompletion\' and \'catch\' instead"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;)V"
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

.method public static final Oooo00o(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Use \'launchIn\' with \'onEach\', \'onCompletion\' and \'catch\' instead"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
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

.method public static final Oooo0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oo000oO;
    .locals 0
    .param p0    # Lcom/ninja/engine/oo000oO;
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
        message = "Use \'flowOn\' instead"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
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

.method public static final Oooo0OO(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p0    # Lcom/ninja/engine/oo000oO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Flow analogues of \'switchMap\' are \'transformLatest\', \'flatMapLatest\' and \'mapLatest\'"
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = "this.flatMapLatest(transform)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo000oO<",
            "+TR;>;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO00$OooO0o0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/oo00OO00$OooO0o0;-><init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/ninja/engine/oo00O00o;->o000o0Oo(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
