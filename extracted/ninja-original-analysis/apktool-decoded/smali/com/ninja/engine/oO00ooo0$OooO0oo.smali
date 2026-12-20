.class public final Lcom/ninja/engine/oO00ooo0$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00ooo0$OooO0oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00ooo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0oo"
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/ClipData;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:I

.field public final OooO0OO:I

.field public final OooO0Oo:Landroid/net/Uri;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o0:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00ooo0$OooO0o0;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO00o:Landroid/content/ClipData;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/content/ClipData;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO00o:Landroid/content/ClipData;

    .line 13
    .line 14
    iget v0, p1, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0O0:I

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    const-string v2, "source"

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-static {v0, v3, v1, v2}, Lcom/ninja/engine/ih;->OooO0oO(IIILjava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0O0:I

    .line 25
    .line 26
    iget v0, p1, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0OO:I

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-static {v0, v1}, Lcom/ninja/engine/ih;->OooOO0O(II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0OO:I

    .line 34
    .line 35
    iget-object v0, p1, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0Oo:Landroid/net/Uri;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0Oo:Landroid/net/Uri;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0o0:Landroid/os/Bundle;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0o0:Landroid/os/Bundle;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public OooO00o()Landroid/net/Uri;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0Oo:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Landroid/content/ClipData;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO00o:Landroid/content/ClipData;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()Landroid/view/ContentInfo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0o0:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ContentInfoCompat{clip="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO00o:Landroid/content/ClipData;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/content/ClipData;->getDescription()Landroid/content/ClipDescription;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ", source="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v1, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0O0:I

    .line 26
    .line 27
    invoke-static {v1}, Lcom/ninja/engine/oO00ooo0;->OooOO0O(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, ", flags="

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v1, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0OO:I

    .line 40
    .line 41
    invoke-static {v1}, Lcom/ninja/engine/oO00ooo0;->OooO0O0(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0Oo:Landroid/net/Uri;

    .line 49
    .line 50
    const-string v2, ""

    .line 51
    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    move-object v1, v2

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v3, ", hasLinkUri("

    .line 62
    .line 63
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0Oo:Landroid/net/Uri;

    .line 67
    .line 68
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v3, ")"

    .line 80
    .line 81
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/ninja/engine/oO00ooo0$OooO0oo;->OooO0o0:Landroid/os/Bundle;

    .line 92
    .line 93
    if-nez v1, :cond_1

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_1
    const-string v2, ", hasExtras"

    .line 97
    .line 98
    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v1, "}"

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0
.end method
