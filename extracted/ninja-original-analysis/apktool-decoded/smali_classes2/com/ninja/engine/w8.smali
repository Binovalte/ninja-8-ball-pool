.class public abstract Lcom/ninja/engine/w8;
.super Lcom/ninja/engine/y8;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooooO00;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/y8;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 6
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 2
    sget-object v1, Lcom/ninja/engine/o0o000O;->OooOoO0:Ljava/lang/Object;

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/y8;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o()Lcom/ninja/engine/ooooO00o$OooO0OO;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/w8;->OooO00o()Lcom/ninja/engine/ooooO0OO$OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public OooO00o()Lcom/ninja/engine/ooooO0OO$OooO0O0;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/oi;->o0O0O00()Lcom/ninja/engine/ooooO00o;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/ooooO00;

    invoke-interface {v0}, Lcom/ninja/engine/ooooO0OO;->OooO00o()Lcom/ninja/engine/ooooO0OO$OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic OooO0O0()Lcom/ninja/engine/oooo0oo$OooO0O0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/w8;->OooO0O0()Lcom/ninja/engine/ooooO00$OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/ooooO00$OooO0O0;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/oi;->o0O0O00()Lcom/ninja/engine/ooooO00o;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/ooooO00;

    invoke-interface {v0}, Lcom/ninja/engine/ooooO00;->OooO0O0()Lcom/ninja/engine/ooooO00$OooO0O0;

    move-result-object v0

    return-object v0
.end method

.method public Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/ooooO0OO;->OoooooO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o00Ooo(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oi;->o0O0O00()Lcom/ninja/engine/ooooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/ooooO00;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/ooooO0OO;->o00Ooo(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public o0ooOoO()Lcom/ninja/engine/oooo0OOo;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooOO0o(Lcom/ninja/engine/w8;)Lcom/ninja/engine/ooooO00;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
