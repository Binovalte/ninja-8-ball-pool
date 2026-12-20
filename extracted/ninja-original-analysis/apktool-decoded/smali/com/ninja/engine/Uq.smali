.class public Lcom/ninja/engine/Uq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/ooOOOoo0;


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:I

.field public final OooO0OO:Lcom/ninja/engine/o00O00o;

.field public final OooO0Oo:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ILcom/ninja/engine/o00O00o;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Uq;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/Uq;->OooO0O0:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/Uq;->OooO0OO:Lcom/ninja/engine/o00O00o;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/ninja/engine/Uq;->OooO0Oo:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/k;Lcom/ninja/engine/o0OO00oo;)Lcom/ninja/engine/oO00ooO0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Kq;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, Lcom/ninja/engine/Kq;-><init>(Lcom/ninja/engine/k;Lcom/ninja/engine/o0OO00oo;Lcom/ninja/engine/Uq;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0O0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Uq;->OooO00o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/o00O00o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Uq;->OooO0OO:Lcom/ninja/engine/o00O00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Uq;->OooO0Oo:Z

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
    const-string v1, "ShapePath{name="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Uq;->OooO00o:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", index="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/ninja/engine/Uq;->OooO0O0:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x7d

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
