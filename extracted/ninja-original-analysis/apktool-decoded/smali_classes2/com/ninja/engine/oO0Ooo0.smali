.class public final Lcom/ninja/engine/oO0Ooo0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Ljava/lang/String; = " @"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public static final OooO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;)Ljava/lang/Object;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oO0OoO;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/Xy;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    :try_start_0
    invoke-interface {p2}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 17
    .line 18
    .line 19
    return-object p2

    .line 20
    :catchall_0
    move-exception p2

    .line 21
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p1}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 28
    .line 29
    .line 30
    throw p2
.end method

.method public static final OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;Z)Lcom/ninja/engine/oO0OoO;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0Ooo0;->OooO0OO(Lcom/ninja/engine/oO0OoO;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/oO0Ooo0;->OooO0OO(Lcom/ninja/engine/oO0OoO;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-interface {p0, p1}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance v0, Lcom/ninja/engine/gl$OooO0oo;

    .line 19
    .line 20
    invoke-direct {v0}, Lcom/ninja/engine/gl$OooO0oo;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 24
    .line 25
    sget-object p1, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 26
    .line 27
    new-instance v2, Lcom/ninja/engine/oO0Ooo0$OooO0O0;

    .line 28
    .line 29
    invoke-direct {v2, v0, p2}, Lcom/ninja/engine/oO0Ooo0$OooO0O0;-><init>(Lcom/ninja/engine/gl$OooO0oo;Z)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, p1, v2}, Lcom/ninja/engine/oO0OoO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lcom/ninja/engine/oO0OoO;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    iget-object p2, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p2, Lcom/ninja/engine/oO0OoO;

    .line 43
    .line 44
    sget-object v1, Lcom/ninja/engine/oO0Ooo0$OooO00o;->OooOo00:Lcom/ninja/engine/oO0Ooo0$OooO00o;

    .line 45
    .line 46
    invoke-interface {p2, p1, v1}, Lcom/ninja/engine/oO0OoO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 51
    .line 52
    :cond_1
    iget-object p1, v0, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Lcom/ninja/engine/oO0OoO;

    .line 55
    .line 56
    invoke-interface {p0, p1}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oO0OoO;)Ljava/lang/String;
    .locals 0
    .param p0    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/oO0OoO;)Z
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO0Ooo0$OooO0OO;->OooOo00:Lcom/ninja/engine/oO0Ooo0$OooO0OO;

    .line 4
    .line 5
    invoke-interface {p0, v0, v1}, Lcom/ninja/engine/oO0OoO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static final OooO0Oo(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooO0000;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oO0Ooo0;->OooO0OO(Lcom/ninja/engine/oO0OoO;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/oO0Ooo0;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;Z)Lcom/ninja/engine/oO0OoO;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final OooO0o(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/cE;
    .locals 2
    .param p0    # Lcom/ninja/engine/oO0o0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0o0O;",
            ")",
            "Lcom/ninja/engine/cE<",
            "*>;"
        }
    .end annotation

    .line 1
    :cond_0
    instance-of v0, p0, Lcom/ninja/engine/oOOO000o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_1
    invoke-interface {p0}, Lcom/ninja/engine/oO0o0O;->OooOo00()Lcom/ninja/engine/oO0o0O;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_2

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_2
    instance-of v0, p0, Lcom/ninja/engine/cE;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p0, Lcom/ninja/engine/cE;

    .line 19
    .line 20
    return-object p0
.end method

.method public static final OooO0o0(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0o0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOoOo0O;
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/oO0o0O0;->o000oOoO()Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/oO0Ooo0;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;Z)Lcom/ninja/engine/oO0OoO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO00o()Lcom/ninja/engine/oO0Ooo;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eq p0, p1, :cond_0

    .line 15
    .line 16
    sget-object p1, Lcom/ninja/engine/oO0O0ooo;->OooO:Lcom/ninja/engine/oO0O0ooo$OooO0O0;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO00o()Lcom/ninja/engine/oO0Ooo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p0, p1}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    :cond_0
    return-object p0
.end method

.method public static final OooO0oO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Lcom/ninja/engine/cE;
    .locals 2
    .param p0    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;",
            "Lcom/ninja/engine/oO0OoO;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/cE<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/oO0o0O;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    sget-object v0, Lcom/ninja/engine/eE;->OooOOoo:Lcom/ninja/engine/eE;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    check-cast p0, Lcom/ninja/engine/oO0o0O;

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/oO0Ooo0;->OooO0o(Lcom/ninja/engine/oO0o0O;)Lcom/ninja/engine/cE;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/cE;->o000OoOO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-object p0

    .line 27
    :cond_2
    return-object v1
.end method

.method public static final OooO0oo(Lcom/ninja/engine/oOo00OOO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00o;)Ljava/lang/Object;
    .locals 2
    .param p0    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/oOo00OOO;->OooO()Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/Xy;->OooO0OO(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object v1, Lcom/ninja/engine/Xy;->OooO00o:Lcom/ninja/engine/dx;

    .line 10
    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    invoke-static {p0, v0, p1}, Lcom/ninja/engine/oO0Ooo0;->OooO0oO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)Lcom/ninja/engine/cE;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    const/4 v1, 0x1

    .line 20
    :try_start_0
    invoke-interface {p2}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 25
    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/ninja/engine/cE;->o000Oo()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    :cond_1
    invoke-static {v0, p1}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 39
    .line 40
    .line 41
    return-object p2

    .line 42
    :catchall_0
    move-exception p2

    .line 43
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0Oo(I)V

    .line 44
    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/ninja/engine/cE;->o000Oo()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_4

    .line 53
    .line 54
    :cond_3
    invoke-static {v0, p1}, Lcom/ninja/engine/Xy;->OooO00o(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_4
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0OO(I)V

    .line 58
    .line 59
    .line 60
    throw p2
.end method
