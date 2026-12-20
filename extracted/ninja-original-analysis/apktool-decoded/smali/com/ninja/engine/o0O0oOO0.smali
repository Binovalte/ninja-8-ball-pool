.class public final Lcom/ninja/engine/o0O0oOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0O0oOO0$OooO00o;,
        Lcom/ninja/engine/o0O0oOO0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0o:I = 0x0

.field public static final OooO0o0:Lcom/ninja/engine/o0O0oOO0$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0oO:I = 0x1


# instance fields
.field public final OooO00o:F

.field public final OooO0O0:F

.field public final OooO0OO:F

.field public final OooO0Oo:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O0oOO0$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/o0O0oOO0$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/o0O0oOO0;->OooO0o0:Lcom/ninja/engine/o0O0oOO0$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(FFFI)V
    .locals 0
    .param p3    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ninja/engine/o0O0oOO0;->OooO00o:F

    iput p2, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0O0:F

    iput p3, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0OO:F

    iput p4, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0Oo:I

    return-void
.end method

.method public constructor <init>(Landroid/window/BackEvent;)V
    .locals 4
    .param p1    # Landroid/window/BackEvent;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .line 2
    const-string v0, "backEvent"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ninja/engine/o00OO0o;->OooO00o:Lcom/ninja/engine/o00OO0o;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OO0o;->OooO0Oo(Landroid/window/BackEvent;)F

    move-result v1

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OO0o;->OooO0o0(Landroid/window/BackEvent;)F

    move-result v2

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OO0o;->OooO0O0(Landroid/window/BackEvent;)F

    move-result v3

    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00OO0o;->OooO0OO(Landroid/window/BackEvent;)I

    move-result p1

    invoke-direct {p0, v1, v2, v3, p1}, Lcom/ninja/engine/o0O0oOO0;-><init>(FFFI)V

    return-void
.end method


# virtual methods
.method public final OooO00o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0OO:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0OO()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOO0;->OooO00o:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0Oo()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0O0:F

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0o0()Landroid/window/BackEvent;
    .locals 5
    .annotation build Lcom/ninja/engine/am;
        value = 0x22
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/ninja/engine/o00OO0o;->OooO00o:Lcom/ninja/engine/o00OO0o;

    .line 8
    .line 9
    iget v1, p0, Lcom/ninja/engine/o0O0oOO0;->OooO00o:F

    .line 10
    .line 11
    iget v2, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0O0:F

    .line 12
    .line 13
    iget v3, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0OO:F

    .line 14
    .line 15
    iget v4, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0Oo:I

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/ninja/engine/o00OO0o;->OooO00o(FFFI)Landroid/window/BackEvent;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 23
    .line 24
    const-string v1, "This method is only supported on API level 34+"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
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
    const-string v1, "BackEventCompat{touchX="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/ninja/engine/o0O0oOO0;->OooO00o:F

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", touchY="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0O0:F

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", progress="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0OO:F

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", swipeEdge="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lcom/ninja/engine/o0O0oOO0;->OooO0Oo:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const/16 v1, 0x7d

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
