.class public final Lcom/ninja/engine/i1$OooO0O0;
.super Lcom/ninja/engine/OooOo0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/g1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/i1;-><init>(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OooOo0O<",
        "Lcom/ninja/engine/e1;",
        ">;",
        "Lcom/ninja/engine/g1;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/i1;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/i1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/i1$OooO0O0;->OooOOoo:Lcom/ninja/engine/i1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OooOo0O;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/i1$OooO0O0;->OooOOoo:Lcom/ninja/engine/i1;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/i1;->OooO0o0(Lcom/ninja/engine/i1;)Ljava/util/regex/MatchResult;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/regex/MatchResult;->groupCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    return v0
.end method

.method public bridge OooO0O0(Lcom/ninja/engine/e1;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/OooOo0O;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/e1;

    .line 6
    .line 7
    :goto_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lcom/ninja/engine/e1;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/ninja/engine/i1$OooO0O0;->OooO0O0(Lcom/ninja/engine/e1;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public get(I)Lcom/ninja/engine/e1;
    .locals 3
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/i1$OooO0O0;->OooOOoo:Lcom/ninja/engine/i1;

    invoke-static {v0}, Lcom/ninja/engine/i1;->OooO0o0(Lcom/ninja/engine/i1;)Ljava/util/regex/MatchResult;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/ninja/engine/ql;->OooO0Oo(Ljava/util/regex/MatchResult;I)Lcom/ninja/engine/ooOoOoo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ninja/engine/ooOoOoo;->OooOOo0()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ltz v1, :cond_0

    new-instance v1, Lcom/ninja/engine/e1;

    iget-object v2, p0, Lcom/ninja/engine/i1$OooO0O0;->OooOOoo:Lcom/ninja/engine/i1;

    invoke-static {v2}, Lcom/ninja/engine/i1;->OooO0o0(Lcom/ninja/engine/i1;)Ljava/util/regex/MatchResult;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/regex/MatchResult;->group(I)Ljava/lang/String;

    move-result-object p1

    const-string v2, "group(...)"

    invoke-static {p1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/e1;-><init>(Ljava/lang/String;Lcom/ninja/engine/ooOoOoo;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return-object v1
.end method

.method public get(Ljava/lang/String;)Lcom/ninja/engine/e1;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 2
    const-string v0, "name"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ninja/engine/hg;->OooO00o:Lcom/ninja/engine/gg;

    iget-object v1, p0, Lcom/ninja/engine/i1$OooO0O0;->OooOOoo:Lcom/ninja/engine/i1;

    invoke-static {v1}, Lcom/ninja/engine/i1;->OooO0o0(Lcom/ninja/engine/i1;)Ljava/util/regex/MatchResult;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/gg;->OooO0OO(Ljava/util/regex/MatchResult;Ljava/lang/String;)Lcom/ninja/engine/e1;

    move-result-object p1

    return-object p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/ninja/engine/e1;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o0oooOo0;->Oooo0(Ljava/util/Collection;)Lcom/ninja/engine/ooOoOoo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o0oooOo0;->o000O0o0(Ljava/lang/Iterable;)Lcom/ninja/engine/bq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/ninja/engine/i1$OooO0O0$OooO00o;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Lcom/ninja/engine/i1$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/i1$OooO0O0;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/ninja/engine/eq;->o0000oOo(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Lcom/ninja/engine/bq;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
