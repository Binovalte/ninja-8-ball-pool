.class public final Lcom/ninja/engine/ql;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1789#2,3:398\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n*L\n19#1:398,3\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1789#2,3:398\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/RegexKt\n*L\n19#1:398,3\n*E\n"
.end annotation


# direct methods
.method public static final OooO(Ljava/util/regex/MatchResult;)Lcom/ninja/engine/ooOoOoo;
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/regex/MatchResult;->start()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Ljava/util/regex/MatchResult;->end()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {v0, p0}, Lcom/ninja/engine/Ck;->o000o00o(II)Lcom/ninja/engine/ooOoOoo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final synthetic OooO00o(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Lcom/ninja/engine/h1;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/ql;->OooO0o(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Lcom/ninja/engine/h1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OooO0O0(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)Lcom/ninja/engine/h1;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ql;->OooO0oo(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)Lcom/ninja/engine/h1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OooO0OO(Ljava/util/regex/MatchResult;)Lcom/ninja/engine/ooOoOoo;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ql;->OooO(Ljava/util/regex/MatchResult;)Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic OooO0Oo(Ljava/util/regex/MatchResult;I)Lcom/ninja/engine/ooOoOoo;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ql;->OooOO0(Ljava/util/regex/MatchResult;I)Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OooO0o(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)Lcom/ninja/engine/h1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->find(I)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p1, Lcom/ninja/engine/i1;

    .line 10
    .line 11
    invoke-direct {p1, p0, p2}, Lcom/ninja/engine/i1;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    move-object p0, p1

    .line 15
    :goto_0
    return-object p0
.end method

.method public static final synthetic OooO0o0(Ljava/lang/Iterable;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ql;->OooOO0O(Ljava/lang/Iterable;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0oO(I)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Enum<",
            "TT;>;:",
            "Lcom/ninja/engine/oOoooO0;",
            ">(I)",
            "Ljava/util/Set<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    const-string v1, "T"

    .line 3
    .line 4
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOoO0(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-class v0, Ljava/lang/Enum;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/EnumSet;->allOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/ninja/engine/ql$OooO00o;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/ninja/engine/ql$OooO00o;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/ninja/engine/o0oooOo0;->o0000O00(Ljava/lang/Iterable;Lcom/ninja/engine/oo0OO00;)Z

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string v0, "unmodifiableSet(...)"

    .line 32
    .line 33
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method

.method public static final OooO0oo(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)Lcom/ninja/engine/h1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Lcom/ninja/engine/i1;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/i1;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    move-object p0, v0

    .line 15
    :goto_0
    return-object p0
.end method

.method public static final OooOO0(Ljava/util/regex/MatchResult;I)Lcom/ninja/engine/ooOoOoo;
    .locals 1

    .line 1
    invoke-interface {p0, p1}, Ljava/util/regex/MatchResult;->start(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p0, p1}, Ljava/util/regex/MatchResult;->end(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {v0, p0}, Lcom/ninja/engine/Ck;->o000o00o(II)Lcom/ninja/engine/ooOoOoo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final OooOO0O(Ljava/lang/Iterable;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/ninja/engine/oOoooO0;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/ninja/engine/oOoooO0;

    .line 17
    .line 18
    invoke-interface {v1}, Lcom/ninja/engine/oOoooO0;->getValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    or-int/2addr v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v0
.end method
