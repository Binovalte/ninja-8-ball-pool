.class public final Lcom/ninja/engine/oOo00o00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation build Lcom/ninja/engine/ui;
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/Long;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo0:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo00:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOo0O:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo0o:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooOoO:J

.field public final OooOoO0:Ljava/util/List;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0ooOO0;Lcom/ninja/engine/oO0OoO;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/oO0ooOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/oO0o000;->OooOo0:Lcom/ninja/engine/oO0o000$OooO00o;

    .line 5
    .line 6
    invoke-interface {p2, v0}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/ninja/engine/oO0o000;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/oO0o000;->o0000OoO()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v0, v1

    .line 25
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOOoo:Ljava/lang/Long;

    .line 26
    .line 27
    sget-object v0, Lcom/ninja/engine/oO0O0ooo;->OooO:Lcom/ninja/engine/oO0O0ooo$OooO0O0;

    .line 28
    .line 29
    invoke-interface {p2, v0}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/ninja/engine/oO0O0ooo;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-object v0, v1

    .line 43
    :goto_1
    iput-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOo00:Ljava/lang/String;

    .line 44
    .line 45
    sget-object v0, Lcom/ninja/engine/ooOOoOoo;->OooOo0:Lcom/ninja/engine/ooOOoOoo$OooO00o;

    .line 46
    .line 47
    invoke-interface {p2, v0}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    check-cast p2, Lcom/ninja/engine/ooOOoOoo;

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/ninja/engine/ooOOoOoo;->o0000OoO()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move-object p2, v1

    .line 61
    :goto_2
    iput-object p2, p0, Lcom/ninja/engine/oOo00o00;->OooOo0:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/ninja/engine/oO0ooOO0;->OooO0oO()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iput-object p2, p0, Lcom/ninja/engine/oOo00o00;->OooOo0O:Ljava/lang/String;

    .line 68
    .line 69
    iget-object p2, p1, Lcom/ninja/engine/oO0ooOO0;->OooO0o0:Ljava/lang/Thread;

    .line 70
    .line 71
    if-eqz p2, :cond_3

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-eqz p2, :cond_3

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    move-object p2, v1

    .line 85
    :goto_3
    iput-object p2, p0, Lcom/ninja/engine/oOo00o00;->OooOo0o:Ljava/lang/String;

    .line 86
    .line 87
    iget-object p2, p1, Lcom/ninja/engine/oO0ooOO0;->OooO0o0:Ljava/lang/Thread;

    .line 88
    .line 89
    if-eqz p2, :cond_4

    .line 90
    .line 91
    invoke-virtual {p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :cond_4
    iput-object v1, p0, Lcom/ninja/engine/oOo00o00;->OooOo:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/ninja/engine/oO0ooOO0;->OooO0oo()Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    iput-object p2, p0, Lcom/ninja/engine/oOo00o00;->OooOoO0:Ljava/util/List;

    .line 102
    .line 103
    iget-wide p1, p1, Lcom/ninja/engine/oO0ooOO0;->OooO0O0:J

    .line 104
    .line 105
    iput-wide p1, p0, Lcom/ninja/engine/oOo00o00;->OooOoO:J

    .line 106
    .line 107
    return-void
.end method


# virtual methods
.method public final OooO00o()Ljava/lang/Long;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOOoo:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOo00:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO()Ljava/util/List;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOoO0:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOo0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o0()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOo0o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/oOo00o00;->OooOoO:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final OooO0oo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo00o00;->OooOo0O:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
