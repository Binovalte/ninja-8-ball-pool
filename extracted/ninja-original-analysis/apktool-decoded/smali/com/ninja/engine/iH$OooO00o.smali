.class public Lcom/ninja/engine/iH$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/constraintlayout/widget/OooOOO0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/iH;->OooO(Lcom/ninja/engine/gH;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/gH;

.field public final synthetic OooOo0:Z

.field public final synthetic OooOo00:I

.field public final synthetic OooOo0O:I

.field public final synthetic OooOo0o:Lcom/ninja/engine/iH;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/iH;Lcom/ninja/engine/gH;IZI)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo00:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0:Z

    .line 8
    .line 9
    iput p5, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0O:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO00o(III)V
    .locals 9

    .line 1
    const/4 p3, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    iget-object v1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/gH;->OooO0oo()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 10
    .line 11
    invoke-virtual {v2, p2}, Lcom/ninja/engine/gH;->OooOOo(I)V

    .line 12
    .line 13
    .line 14
    iget v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo00:I

    .line 15
    .line 16
    if-ne v2, p1, :cond_3

    .line 17
    .line 18
    if-eq v1, p2, :cond_3

    .line 19
    .line 20
    iget-boolean p1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0:Z

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget p1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0O:I

    .line 25
    .line 26
    if-ne p1, p2, :cond_3

    .line 27
    .line 28
    iget-object p1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    const/4 p2, 0x0

    .line 39
    :goto_0
    if-ge p2, p1, :cond_3

    .line 40
    .line 41
    iget-object v1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Lcom/ninja/engine/gH;->OooOOO0(Landroid/view/View;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 60
    .line 61
    invoke-static {v2}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lcom/ninja/engine/m7;->getCurrentState()I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 70
    .line 71
    invoke-static {v2}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2, v6}, Lcom/ninja/engine/m7;->o000000o(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    iget-object v3, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 80
    .line 81
    iget-object v4, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 82
    .line 83
    invoke-static {v4}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    new-array v8, v0, [Landroid/view/View;

    .line 88
    .line 89
    aput-object v1, v8, p3

    .line 90
    .line 91
    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/gH;->OooO0OO(Lcom/ninja/engine/iH;Lcom/ninja/engine/m7;ILandroidx/constraintlayout/widget/OooO0o;[Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    :cond_0
    add-int/2addr p2, v0

    .line 95
    goto :goto_0

    .line 96
    :cond_1
    iget p1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0O:I

    .line 97
    .line 98
    if-eq p1, p2, :cond_3

    .line 99
    .line 100
    iget-object p1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 101
    .line 102
    invoke-static {p1}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    const/4 p2, 0x0

    .line 111
    :goto_1
    if-ge p2, p1, :cond_3

    .line 112
    .line 113
    iget-object v1, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 114
    .line 115
    invoke-static {v1}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 124
    .line 125
    invoke-virtual {v2, v1}, Lcom/ninja/engine/gH;->OooOOO0(Landroid/view/View;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_2

    .line 130
    .line 131
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 132
    .line 133
    invoke-static {v2}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v2}, Lcom/ninja/engine/m7;->getCurrentState()I

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    iget-object v2, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 142
    .line 143
    invoke-static {v2}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2, v6}, Lcom/ninja/engine/m7;->o000000o(I)Landroidx/constraintlayout/widget/OooO0o;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    iget-object v3, p0, Lcom/ninja/engine/iH$OooO00o;->OooOOoo:Lcom/ninja/engine/gH;

    .line 152
    .line 153
    iget-object v4, p0, Lcom/ninja/engine/iH$OooO00o;->OooOo0o:Lcom/ninja/engine/iH;

    .line 154
    .line 155
    invoke-static {v4}, Lcom/ninja/engine/iH;->OooO00o(Lcom/ninja/engine/iH;)Lcom/ninja/engine/m7;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    new-array v8, v0, [Landroid/view/View;

    .line 160
    .line 161
    aput-object v1, v8, p3

    .line 162
    .line 163
    invoke-virtual/range {v3 .. v8}, Lcom/ninja/engine/gH;->OooO0OO(Lcom/ninja/engine/iH;Lcom/ninja/engine/m7;ILandroidx/constraintlayout/widget/OooO0o;[Landroid/view/View;)V

    .line 164
    .line 165
    .line 166
    :cond_2
    add-int/2addr p2, v0

    .line 167
    goto :goto_1

    .line 168
    :cond_3
    return-void
.end method
