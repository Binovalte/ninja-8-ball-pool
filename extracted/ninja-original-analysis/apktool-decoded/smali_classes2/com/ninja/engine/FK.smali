.class public final Lcom/ninja/engine/FK;
.super Lcom/ninja/engine/vk;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nXorWowRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XorWowRandom.kt\nkotlin/random/XorWowRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/FK$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nXorWowRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XorWowRandom.kt\nkotlin/random/XorWowRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"
.end annotation


# static fields
.field public static final OooOoOO:Lcom/ninja/engine/FK$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOoo0:J


# instance fields
.field public OooOo:I

.field public OooOo0:I

.field public OooOo0O:I

.field public OooOo0o:I

.field public OooOoO:I

.field public OooOoO0:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/FK$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/FK$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/FK;->OooOoOO:Lcom/ninja/engine/FK$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(II)V
    .locals 7

    not-int v5, p1

    shl-int/lit8 v0, p1, 0xa

    ushr-int/lit8 v1, p2, 0x4

    xor-int v6, v0, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/FK;-><init>(IIIIII)V

    return-void
.end method

.method public constructor <init>(IIIIII)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/vk;-><init>()V

    iput p1, p0, Lcom/ninja/engine/FK;->OooOo0:I

    iput p2, p0, Lcom/ninja/engine/FK;->OooOo0O:I

    iput p3, p0, Lcom/ninja/engine/FK;->OooOo0o:I

    iput p4, p0, Lcom/ninja/engine/FK;->OooOo:I

    iput p5, p0, Lcom/ninja/engine/FK;->OooOoO0:I

    iput p6, p0, Lcom/ninja/engine/FK;->OooOoO:I

    or-int/2addr p1, p2

    or-int/2addr p1, p3

    or-int/2addr p1, p4

    or-int/2addr p1, p5

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    :goto_0
    const/16 p2, 0x40

    if-ge p1, p2, :cond_0

    invoke-virtual {p0}, Lcom/ninja/engine/FK;->OooOO0o()I

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Initial state must have at least one non-zero element."

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public OooO0O0(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/FK;->OooOO0o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/wk;->OooOO0(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooOO0o()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/ninja/engine/FK;->OooOo0:I

    .line 2
    .line 3
    ushr-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    xor-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/ninja/engine/FK;->OooOo0O:I

    .line 7
    .line 8
    iput v1, p0, Lcom/ninja/engine/FK;->OooOo0:I

    .line 9
    .line 10
    iget v1, p0, Lcom/ninja/engine/FK;->OooOo0o:I

    .line 11
    .line 12
    iput v1, p0, Lcom/ninja/engine/FK;->OooOo0O:I

    .line 13
    .line 14
    iget v1, p0, Lcom/ninja/engine/FK;->OooOo:I

    .line 15
    .line 16
    iput v1, p0, Lcom/ninja/engine/FK;->OooOo0o:I

    .line 17
    .line 18
    iget v1, p0, Lcom/ninja/engine/FK;->OooOoO0:I

    .line 19
    .line 20
    iput v1, p0, Lcom/ninja/engine/FK;->OooOo:I

    .line 21
    .line 22
    shl-int/lit8 v2, v0, 0x1

    .line 23
    .line 24
    xor-int/2addr v0, v2

    .line 25
    xor-int/2addr v0, v1

    .line 26
    shl-int/lit8 v1, v1, 0x4

    .line 27
    .line 28
    xor-int/2addr v0, v1

    .line 29
    iput v0, p0, Lcom/ninja/engine/FK;->OooOoO0:I

    .line 30
    .line 31
    iget v1, p0, Lcom/ninja/engine/FK;->OooOoO:I

    .line 32
    .line 33
    const v2, 0x587c5

    .line 34
    .line 35
    .line 36
    add-int/2addr v1, v2

    .line 37
    iput v1, p0, Lcom/ninja/engine/FK;->OooOoO:I

    .line 38
    .line 39
    add-int/2addr v0, v1

    .line 40
    return v0
.end method
