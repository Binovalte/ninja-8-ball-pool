.class public final Lcom/ninja/engine/SB$OooOoo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/QB;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/SB;->OooO0o0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Ljava/lang/Class;

.field public final synthetic OooOo00:Lcom/ninja/engine/PB;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lcom/ninja/engine/PB;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/SB$OooOoo0;->OooOOoo:Ljava/lang/Class;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/SB$OooOoo0;->OooOo00:Lcom/ninja/engine/PB;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T2:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "TT2;>;)",
            "Lcom/ninja/engine/PB<",
            "TT2;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/ninja/engine/SB$OooOoo0;->OooOOoo:Ljava/lang/Class;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p2, Lcom/ninja/engine/SB$OooOoo0$OooO00o;

    .line 16
    .line 17
    invoke-direct {p2, p0, p1}, Lcom/ninja/engine/SB$OooOoo0$OooO00o;-><init>(Lcom/ninja/engine/SB$OooOoo0;Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    return-object p2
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
    const-string v1, "Factory[typeHierarchy="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/SB$OooOoo0;->OooOOoo:Ljava/lang/Class;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ",adapter="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/SB$OooOoo0;->OooOo00:Lcom/ninja/engine/PB;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "]"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method
