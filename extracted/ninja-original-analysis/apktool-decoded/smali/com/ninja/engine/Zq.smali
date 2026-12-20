.class public Lcom/ninja/engine/Zq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOOOoo0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Zq$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:Lcom/ninja/engine/Zq$OooO00o;

.field public final OooO0OO:Lcom/ninja/engine/o00O000o;

.field public final OooO0Oo:Lcom/ninja/engine/o00O000o;

.field public final OooO0o:Z

.field public final OooO0o0:Lcom/ninja/engine/o00O000o;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ninja/engine/Zq$OooO00o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Zq;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Zq;->OooO0O0:Lcom/ninja/engine/Zq$OooO00o;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/Zq;->OooO0OO:Lcom/ninja/engine/o00O000o;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/ninja/engine/Zq;->OooO0Oo:Lcom/ninja/engine/o00O000o;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/ninja/engine/Zq;->OooO0o0:Lcom/ninja/engine/o00O000o;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/ninja/engine/Zq;->OooO0o:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/k;Lcom/ninja/engine/o0OO00oo;)Lcom/ninja/engine/oO00ooO0;
    .locals 0

    .line 1
    new-instance p1, Lcom/ninja/engine/KB;

    .line 2
    .line 3
    invoke-direct {p1, p2, p0}, Lcom/ninja/engine/KB;-><init>(Lcom/ninja/engine/o0OO00oo;Lcom/ninja/engine/Zq;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public OooO0O0()Lcom/ninja/engine/o00O000o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zq;->OooO0Oo:Lcom/ninja/engine/o00O000o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zq;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Lcom/ninja/engine/o00O000o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zq;->OooO0o0:Lcom/ninja/engine/o00O000o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Lcom/ninja/engine/Zq$OooO00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zq;->OooO0O0:Lcom/ninja/engine/Zq$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Lcom/ninja/engine/o00O000o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Zq;->OooO0OO:Lcom/ninja/engine/o00O000o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Zq;->OooO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Trim Path: {start: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Zq;->OooO0OO:Lcom/ninja/engine/o00O000o;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", end: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/ninja/engine/Zq;->OooO0Oo:Lcom/ninja/engine/o00O000o;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", offset: "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/Zq;->OooO0o0:Lcom/ninja/engine/o00O000o;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, "}"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method
