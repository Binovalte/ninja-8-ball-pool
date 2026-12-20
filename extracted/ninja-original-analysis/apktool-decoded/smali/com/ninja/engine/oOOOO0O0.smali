.class public Lcom/ninja/engine/oOOOO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/Fh;

.field public final OooOo0:Lcom/ninja/engine/oOOOoo00;

.field public final OooOo00:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOoo00;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOo()Lcom/ninja/engine/Fh;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oOOOO0O0;->OooOOoo:Lcom/ninja/engine/Fh;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/oOOOoo00;->OooOoOO()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput p1, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo00:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/uv;->OooOo00:Lcom/ninja/engine/uv;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo00;->OoooO(Lcom/ninja/engine/uv;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/ninja/engine/oOOOO0O;->OooO0Oo(Lcom/ninja/engine/oOOOoo00;)Lcom/ninja/engine/oOOOO0O;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOO0O;->OooOO0O()Lcom/ninja/engine/Tm;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/Tm;->OooO0Oo()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoo00;->OooOO0O()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v0}, Lcom/ninja/engine/Tm;->OooO0OO()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOoo00;->OooO()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v0}, Lcom/ninja/engine/Tm;->OooO00o()Lcom/ninja/engine/oOoO0ooO;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    iget-object v1, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/ninja/engine/Tm;->OooO00o()Lcom/ninja/engine/oOoO0ooO;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oOOOoo00;->OooO0oo(Lcom/ninja/engine/oOoO0ooO;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {v0}, Lcom/ninja/engine/Tm;->OooO0O0()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    iget-object v0, p0, Lcom/ninja/engine/oOOOO0O0;->OooOo0:Lcom/ninja/engine/oOOOoo00;

    .line 65
    .line 66
    new-instance v1, Lcom/ninja/engine/oOoO0ooO;

    .line 67
    .line 68
    invoke-direct {v1}, Lcom/ninja/engine/oOoO0ooO;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOOOoo00;->OooO0oo(Lcom/ninja/engine/oOoO0ooO;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_0
    return-void
.end method
