.class public final Lcom/ninja/engine/vD;
.super Lcom/ninja/engine/tD;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0ooo00O;
.implements Lcom/ninja/engine/nc;


# annotations
.annotation build Lcom/ninja/engine/fI;
    markerClass = {
        Lcom/ninja/engine/oOooooOO;
    }
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.5"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/vD$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/tD;",
        "Lcom/ninja/engine/o0ooo00O<",
        "Lcom/ninja/engine/pD;",
        ">;",
        "Lcom/ninja/engine/nc<",
        "Lcom/ninja/engine/pD;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:Lcom/ninja/engine/vD;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo0o:Lcom/ninja/engine/vD$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/vD$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/vD$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/vD;->OooOo0o:Lcom/ninja/engine/vD$OooO00o;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/vD;

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v0, v2, v3, v1}, Lcom/ninja/engine/vD;-><init>(IILcom/ninja/engine/oOO000oo;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/ninja/engine/vD;->OooOo:Lcom/ninja/engine/vD;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/ninja/engine/tD;-><init>(IIILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public synthetic constructor <init>(IILcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/vD;-><init>(II)V

    return-void
.end method

.method public static final synthetic OooOO0O()Lcom/ninja/engine/vD;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/vD;->OooOo:Lcom/ninja/engine/vD;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooOOO()V
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/ooOOOooo;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Can throw an exception when it\'s impossible to represent the value with UInt type, for example, when the range includes MAX_VALUE. It\'s recommended to use \'endInclusive\' property that doesn\'t throw."
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Comparable;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/pD;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/pD;->ooOO()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/ninja/engine/vD;->OooOO0o(I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public bridge synthetic OooO0O0()Ljava/lang/Comparable;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/vD;->OooOOOo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic OooO0o0()Ljava/lang/Comparable;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/vD;->OooOOO0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic OooO0oO()Ljava/lang/Comparable;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/vD;->OooOOOO()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooO0Oo(I)Lcom/ninja/engine/pD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOO0o(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-gtz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p1, v0}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-gtz p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public OooOOO0()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v1, "Cannot return the exclusive upper bound of a range that includes MAX_VALUE."

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method

.method public OooOOOO()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooOOOo()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/vD;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/vD;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcom/ninja/engine/vD;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/vD;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    check-cast p1, Lcom/ninja/engine/vD;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v0, v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, Lcom/ninja/engine/tD;->OooO()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-ne v0, p1, :cond_2

    .line 41
    .line 42
    :cond_1
    const/4 p1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 p1, 0x0

    .line 45
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/vD;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    :goto_0
    return v0
.end method

.method public isEmpty()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO0oo()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Lcom/ninja/engine/pD;->Oooooo0(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ".."

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/tD;->OooO()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-static {v1}, Lcom/ninja/engine/pD;->Oooooo0(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method
