.class public final Lcom/ninja/engine/oOO00OO;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Z

.field public static final OooO0O0:Lcom/ninja/engine/oOO0O00O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "kotlinx.coroutines.main.delay"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/ninja/engine/nx;->OooO0o0(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Lcom/ninja/engine/oOO00OO;->OooO00o:Z

    .line 9
    .line 10
    invoke-static {}, Lcom/ninja/engine/oOO00OO;->OooO0O0()Lcom/ninja/engine/oOO0O00O;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/ninja/engine/oOO00OO;->OooO0O0:Lcom/ninja/engine/oOO0O00O;

    .line 15
    .line 16
    return-void
.end method

.method public static final OooO00o()Lcom/ninja/engine/oOO0O00O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oOO00OO;->OooO0O0:Lcom/ninja/engine/oOO0O00O;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0O0()Lcom/ninja/engine/oOO0O00O;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/ninja/engine/oOO00OO;->OooO00o:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/ninja/engine/r0;->OooO0Oo(Lcom/ninja/engine/n0;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    instance-of v1, v0, Lcom/ninja/engine/oOO0O00O;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    check-cast v0, Lcom/ninja/engine/oOO0O00O;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    :goto_0
    sget-object v0, Lcom/ninja/engine/oOO00OO0;->OooOoO:Lcom/ninja/engine/oOO00OO0;

    .line 27
    .line 28
    :goto_1
    return-object v0
.end method
