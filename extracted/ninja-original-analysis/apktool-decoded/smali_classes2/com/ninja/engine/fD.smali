.class public final Lcom/ninja/engine/fD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation build Lcom/ninja/engine/fI;
    markerClass = {
        Lcom/ninja/engine/oOooooOO;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/oooOoo0O;
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.5"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/fD$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/fD;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x8

.field public static final OooOo0:B = 0x0t

.field public static final OooOo00:Lcom/ninja/engine/fD$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo0O:B = -0x1t

.field public static final OooOo0o:I = 0x1


# instance fields
.field public final OooOOoo:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/fD$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/fD$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/fD;->OooOo00:Lcom/ninja/engine/fD$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0
    .annotation build Lcom/ninja/engine/oooO000o;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-byte p1, p0, Lcom/ninja/engine/fD;->OooOOoo:B

    .line 5
    .line 6
    return-void
.end method

.method public static final OooO0OO(BB)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/2addr p0, p1

    .line 2
    int-to-byte p0, p0

    .line 3
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final synthetic OooO0Oo(B)Lcom/ninja/engine/fD;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/fD;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/fD;-><init>(B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0o(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    and-int/lit16 p1, p1, 0xff

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final OooO0oo(BJ)I
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final OooOO0(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final OooOO0O(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    const v0, 0xffff

    .line 4
    .line 5
    .line 6
    and-int/2addr p1, v0

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static OooOO0o(B)B
    .locals 0
    .annotation build Lcom/ninja/engine/oooO000o;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return p0
.end method

.method public static final OooOOO(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static final OooOOO0(B)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    add-int/lit8 p0, p0, -0x1

    .line 2
    .line 3
    int-to-byte p0, p0

    .line 4
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static final OooOOOO(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final OooOOOo(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static OooOOo(BLjava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/fD;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/ninja/engine/fD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/fD;->Ooooooo()B

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eq p0, p1, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static final OooOOo0(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final OooOOoo(BB)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static synthetic OooOo()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooOo0(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final OooOo00(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static final OooOo0O(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final OooOo0o(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final OooOoO(B)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    add-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    int-to-byte p0, p0

    .line 4
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static OooOoO0(B)I
    .locals 0

    .line 1
    return p0
.end method

.method public static final OooOoOO(B)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    not-int p0, p0

    .line 2
    int-to-byte p0, p0

    .line 3
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final OooOoo(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sub-long/2addr v0, p1

    .line 10
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final OooOoo0(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sub-int/2addr p0, p1

    .line 14
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final OooOooO(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    sub-int/2addr p0, p1

    .line 8
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static final OooOooo(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    sub-int/2addr p0, p1

    .line 16
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static final Oooo(BB)Lcom/ninja/engine/vD;
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/ooOOOooo;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/ID;->o000oOoO(II)Lcom/ninja/engine/vD;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final Oooo0(BS)S
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    int-to-short p0, p0

    .line 20
    invoke-static {p0}, Lcom/ninja/engine/MD;->OooOO0o(S)S

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public static final Oooo000(BB)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    int-to-byte p0, p0

    .line 18
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public static final Oooo00O(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final Oooo00o(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final Oooo0O0(BB)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    or-int/2addr p0, p1

    .line 2
    int-to-byte p0, p0

    .line 3
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final Oooo0OO(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    add-int/2addr p0, p1

    .line 14
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final Oooo0o(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    add-int/2addr p0, p1

    .line 8
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static final Oooo0o0(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    add-long/2addr v0, p1

    .line 10
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final Oooo0oO(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    add-int/2addr p0, p1

    .line 16
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static final Oooo0oo(BB)Lcom/ninja/engine/vD;
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/vD;

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    and-int/lit16 p1, p1, 0xff

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/vD;-><init>(IILcom/ninja/engine/oOO000oo;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static final OoooO(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final OoooO0(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final OoooO00(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static final OoooO0O(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final OoooOO0(BB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    mul-int p0, p0, p1

    .line 14
    .line 15
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final OoooOOO(BI)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    mul-int p0, p0, p1

    .line 8
    .line 9
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final OoooOOo(BS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const v0, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p1, v0

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    mul-int p0, p0, p1

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static final OoooOo0(B)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    return p0
.end method

.method public static final OoooOoO(B)D
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    int-to-double v0, p0

    .line 4
    return-wide v0
.end method

.method public static final OoooOoo(B)F
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    int-to-float p0, p0

    .line 4
    return p0
.end method

.method public static final Ooooo00(B)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    return p0
.end method

.method public static final Ooooo0o(B)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    return-wide v0
.end method

.method public static final OooooO0(B)S
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-short p0, p0

    .line 2
    and-int/lit16 p0, p0, 0xff

    .line 3
    .line 4
    int-to-short p0, p0

    .line 5
    return p0
.end method

.method public static OooooOO(B)Ljava/lang/String;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooooOo(B)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    return p0
.end method

.method public static final Oooooo(B)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public static final Oooooo0(B)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p0, p0, 0xff

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final OoooooO(B)S
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-short p0, p0

    .line 2
    and-int/lit16 p0, p0, 0xff

    .line 3
    .line 4
    int-to-short p0, p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/MD;->OooOO0o(S)S

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final o000oOoO(BJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    mul-long v0, v0, p1

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static final o0OoOo0(BB)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    xor-int/2addr p0, p1

    .line 2
    int-to-byte p0, p0

    .line 3
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method


# virtual methods
.method public final OooO0o0(B)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/fD;->Ooooooo()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit16 v0, v0, 0xff

    .line 6
    .line 7
    and-int/lit16 p1, p1, 0xff

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final synthetic Ooooooo()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lcom/ninja/engine/fD;->OooOOoo:B

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p1, Lcom/ninja/engine/fD;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/fD;->Ooooooo()B

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/fD;->Ooooooo()B

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    and-int/lit16 v0, v0, 0xff

    .line 12
    .line 13
    and-int/lit16 p1, p1, 0xff

    .line 14
    .line 15
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooOo00(II)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-byte v0, p0, Lcom/ninja/engine/fD;->OooOOoo:B

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/fD;->OooOOo(BLjava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-byte v0, p0, Lcom/ninja/engine/fD;->OooOOoo:B

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/fD;->OooOoO0(B)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-byte v0, p0, Lcom/ninja/engine/fD;->OooOOoo:B

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/fD;->OooooOO(B)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
