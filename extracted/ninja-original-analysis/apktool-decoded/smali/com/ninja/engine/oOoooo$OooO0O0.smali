.class public Lcom/ninja/engine/oOoooo$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoooo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# static fields
.field public static final synthetic OooO0o:Z


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:I

.field public final OooO0OO:D

.field public OooO0Oo:J

.field public OooO0o0:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(IIID)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0o0:I

    iput p2, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO00o:I

    iput p3, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0O0:I

    iput-wide p4, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0OO:D

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0Oo:J

    return-void
.end method

.method public constructor <init>(IIIJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0o0:I

    iput p2, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO00o:I

    iput p3, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0O0:I

    iput-wide p4, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0Oo:J

    const-wide/16 p1, 0x1

    iput-wide p1, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0OO:D

    return-void
.end method

.method public static OooO(IIJII)I
    .locals 5

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oOoooOO0;->OooOO0(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p0, 0x1

    .line 9
    :goto_0
    const/16 p1, 0x20

    .line 10
    .line 11
    if-gt p0, p1, :cond_2

    .line 12
    .line 13
    invoke-static {p4, p0}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOOo0(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    add-int/2addr p1, p4

    .line 18
    mul-int v0, p5, p0

    .line 19
    .line 20
    add-int/2addr p1, v0

    .line 21
    int-to-long v0, p1

    .line 22
    sub-long/2addr v0, p2

    .line 23
    long-to-int p1, v0

    .line 24
    int-to-long v0, p1

    .line 25
    invoke-static {v0, v1}, Lcom/ninja/engine/oOoooo;->OooOooo(J)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const-wide/16 v0, 0x1

    .line 30
    .line 31
    shl-long/2addr v0, p1

    .line 32
    int-to-long v2, p0

    .line 33
    cmp-long v4, v0, v2

    .line 34
    .line 35
    if-nez v4, :cond_1

    .line 36
    .line 37
    return p1

    .line 38
    :cond_1
    mul-int/lit8 p0, p0, 0x2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const/4 p0, 0x3

    .line 42
    return p0
.end method

.method public static synthetic OooO00o(II)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOOo0(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/oOoooo$OooO0O0;II)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0oo(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/oOoooo$OooO0O0;)B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOOo()B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/oOoooo$OooO0O0;I)B
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOOoo(I)B

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0o(IIII)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    int-to-long v4, p1

    .line 4
    move-object v0, v6

    .line 5
    move v1, p0

    .line 6
    move v2, p2

    .line 7
    move v3, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static synthetic OooO0o0(IIJII)I
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO(IIJII)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0oO(IZ)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x1

    .line 6
    .line 7
    :goto_0
    move-wide v4, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :goto_1
    const/16 v2, 0x1a

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, v6

    .line 16
    move v1, p0

    .line 17
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 18
    .line 19
    .line 20
    return-object v6
.end method

.method public static OooOO0(IF)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x2

    .line 4
    float-to-double v4, p1

    .line 5
    const/4 v2, 0x3

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIID)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOO0O(ID)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x3

    .line 5
    move-object v0, v6

    .line 6
    move v1, p0

    .line 7
    move-wide v4, p1

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIID)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOO0o(II)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x1

    .line 4
    int-to-long v4, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOOO(IJ)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x3

    .line 5
    move-object v0, v6

    .line 6
    move v1, p0

    .line 7
    move-wide v4, p1

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOOO0(II)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x2

    .line 4
    int-to-long v4, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOOOO(II)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    int-to-long v4, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOOOo(II)B
    .locals 0

    .line 1
    shl-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    or-int/2addr p0, p1

    .line 4
    int-to-byte p0, p0

    .line 5
    return p0
.end method

.method public static OooOOo0(II)I
    .locals 0

    .line 1
    not-int p0, p0

    .line 2
    add-int/lit8 p0, p0, 0x1

    .line 3
    .line 4
    add-int/lit8 p1, p1, -0x1

    .line 5
    .line 6
    and-int/2addr p0, p1

    .line 7
    return p0
.end method

.method public static OooOo(II)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    int-to-long v4, p1

    .line 5
    const/4 v2, 0x2

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOo0(II)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x1

    .line 4
    int-to-long v4, p1

    .line 5
    const/4 v2, 0x2

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOo0O(II)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v3, 0x2

    .line 4
    int-to-long v4, p1

    .line 5
    const/4 v2, 0x2

    .line 6
    move-object v0, v6

    .line 7
    move v1, p0

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method

.method public static OooOo0o(IJ)Lcom/ninja/engine/oOoooo$OooO0O0;
    .locals 7

    .line 1
    new-instance v6, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x3

    .line 5
    move-object v0, v6

    .line 6
    move v1, p0

    .line 7
    move-wide v4, p1

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;-><init>(IIIJ)V

    .line 9
    .line 10
    .line 11
    return-object v6
.end method


# virtual methods
.method public final OooO0oo(II)I
    .locals 6

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO00o:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0O0:I

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0Oo:J

    .line 6
    .line 7
    move v4, p1

    .line 8
    move v5, p2

    .line 9
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO(IIJII)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final OooOOo()B
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOOoo(I)B

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public final OooOOoo(I)B
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOo00(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget v0, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO00o:I

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/ninja/engine/oOoooo$OooO0O0;->OooOOOo(II)B

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final OooOo00(I)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO00o:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOoooOO0;->OooOO0(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0O0:I

    .line 10
    .line 11
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    iget p1, p0, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0O0:I

    .line 17
    .line 18
    return p1
.end method
