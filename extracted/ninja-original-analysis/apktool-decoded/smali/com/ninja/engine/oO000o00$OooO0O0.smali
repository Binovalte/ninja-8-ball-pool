.class public Lcom/ninja/engine/oO000o00$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO000o00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:B

.field public final OooO0O0:B

.field public final OooO0OO:S

.field public final OooO0Oo:Ljava/lang/String;

.field public final OooO0o0:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0Oo:Ljava/lang/String;

    .line 5
    .line 6
    iput p3, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0o0:I

    .line 7
    .line 8
    const p2, 0xffff

    .line 9
    .line 10
    .line 11
    and-int/2addr p2, p1

    .line 12
    int-to-short p2, p2

    .line 13
    iput-short p2, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0OO:S

    .line 14
    .line 15
    shr-int/lit8 p2, p1, 0x10

    .line 16
    .line 17
    and-int/lit16 p2, p2, 0xff

    .line 18
    .line 19
    int-to-byte p2, p2

    .line 20
    iput-byte p2, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0O0:B

    .line 21
    .line 22
    shr-int/lit8 p1, p1, 0x18

    .line 23
    .line 24
    and-int/lit16 p1, p1, 0xff

    .line 25
    .line 26
    int-to-byte p1, p1

    .line 27
    iput-byte p1, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO00o:B

    .line 28
    .line 29
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/oO000o00$OooO0O0;)S
    .locals 0

    .line 1
    iget-short p0, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0OO:S

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/oO000o00$OooO0O0;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0Oo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/oO000o00$OooO0O0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0o0:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/oO000o00$OooO0O0;)B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO0O0:B

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/oO000o00$OooO0O0;)B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/ninja/engine/oO000o00$OooO0O0;->OooO00o:B

    .line 2
    .line 3
    return p0
.end method
