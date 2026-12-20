.class public Lcom/ninja/engine/km;
.super Landroidx/recyclerview/widget/RecyclerView$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/km$OooO0OO;,
        Lcom/ninja/engine/km$OooO0Oo;,
        Lcom/ninja/engine/km$OooO0O0;,
        Lcom/ninja/engine/km$OooO0o0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$OooO0oo<",
        "Landroidx/recyclerview/widget/RecyclerView$Oooo00o;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOO0:I = 0x0

.field public static final OooOO0O:I = 0x1

.field public static final OooOO0o:Lcom/ninja/engine/Vl;

.field public static final OooOOO0:Lcom/ninja/engine/Vl;


# instance fields
.field public final OooO:Landroid/content/Context;

.field public final OooO0Oo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o:Ljava/lang/String;

.field public final OooO0o0:Ljava/lang/String;

.field public final OooO0oO:Ljava/lang/String;

.field public final OooO0oo:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/ninja/engine/oOO0oo0o;->OooO00o:Lcom/ninja/engine/oOO0oo0o;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->OooOoO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/o0OOooO0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 13
    .line 14
    sput-object v0, Lcom/ninja/engine/km;->OooOO0o:Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0OOooO0;->OooOoO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/o0OOooO0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 26
    .line 27
    sput-object v0, Lcom/ninja/engine/km;->OooOOO0:Lcom/ninja/engine/Vl;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/km;->OooO0o0:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/ninja/engine/km;->OooO0o:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string p4, "https://telegram.me/"

    .line 27
    .line 28
    :goto_0
    iput-object p4, p0, Lcom/ninja/engine/km;->OooO0oO:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz p5, :cond_1

    .line 31
    .line 32
    invoke-virtual {p5}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-string p5, "https://wa.me/"

    .line 40
    .line 41
    :goto_1
    iput-object p5, p0, Lcom/ninja/engine/km;->OooO0oo:Ljava/lang/String;

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic Oooo0O0(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/km;->Oooo0oO(Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic Oooo0OO(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/km;->Oooo(Lcom/ninja/engine/km$OooO0Oo;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic Oooo0o(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/km;->Oooo0oo(Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic Oooo0o0(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/km;->OoooO00(Lcom/ninja/engine/km$OooO0Oo;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public OooO(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of p1, p1, Lcom/ninja/engine/km$OooO0OO;

    .line 8
    .line 9
    xor-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    return p1
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooOo(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V
    .locals 5
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/km$OooO0O0;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/ninja/engine/km$OooO0OO;

    .line 15
    .line 16
    check-cast p1, Lcom/ninja/engine/km$OooO0O0;

    .line 17
    .line 18
    iget-object v0, p1, Lcom/ninja/engine/km$OooO0O0;->Oooo0O0:Landroid/widget/TextView;

    .line 19
    .line 20
    iget-object v3, p2, Lcom/ninja/engine/km$OooO0OO;->OooO00o:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p2, Lcom/ninja/engine/km$OooO0OO;->OooO0O0:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/ninja/engine/km;->OooO0o0:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object p2, p2, Lcom/ninja/engine/km$OooO0OO;->OooO0O0:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-object v0, p1, Lcom/ninja/engine/km$OooO0O0;->Oooo0:Landroid/widget/ImageView;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, p2}, Lcom/ninja/engine/Sl;->OoooO0(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    sget-object v0, Lcom/ninja/engine/km;->OooOOO0:Lcom/ninja/engine/Vl;

    .line 70
    .line 71
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0O0;->Oooo0:Landroid/widget/ImageView;

    .line 76
    .line 77
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Ml;->o000O0Oo(Landroid/widget/ImageView;)Lcom/ninja/engine/dH;

    .line 78
    .line 79
    .line 80
    goto/16 :goto_0

    .line 81
    .line 82
    :cond_0
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0O0;->Oooo0:Landroid/widget/ImageView;

    .line 83
    .line 84
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_0

    .line 88
    .line 89
    :cond_1
    instance-of v0, p1, Lcom/ninja/engine/km$OooO0o0;

    .line 90
    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    check-cast p2, Lcom/ninja/engine/km$OooO0Oo;

    .line 100
    .line 101
    check-cast p1, Lcom/ninja/engine/km$OooO0o0;

    .line 102
    .line 103
    iget-object v0, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0OO:Landroid/widget/TextView;

    .line 104
    .line 105
    iget-object v3, p2, Lcom/ninja/engine/km$OooO0Oo;->OooO00o:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0:Landroid/widget/TextView;

    .line 111
    .line 112
    iget-object v3, p2, Lcom/ninja/engine/km$OooO0Oo;->OooO00o:Ljava/lang/String;

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    invoke-virtual {v3, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0:Landroid/widget/TextView;

    .line 127
    .line 128
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0O0:Landroid/widget/ImageView;

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO0o:Ljava/lang/String;

    .line 137
    .line 138
    if-eqz v0, :cond_2

    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_2

    .line 145
    .line 146
    new-instance v0, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    iget-object v1, p0, Lcom/ninja/engine/km;->OooO0o:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    iget-object v1, p2, Lcom/ninja/engine/km$OooO0Oo;->OooO00o:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v1, ".jpg"

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    iget-object v1, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 171
    .line 172
    invoke-static {v1}, Lcom/bumptech/glide/OooO00o;->Oooo000(Landroid/content/Context;)Lcom/ninja/engine/Sl;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1, v0}, Lcom/ninja/engine/Sl;->OoooO0(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    sget-object v1, Lcom/ninja/engine/km;->OooOO0o:Lcom/ninja/engine/Vl;

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    new-instance v1, Lcom/ninja/engine/km$OooO00o;

    .line 187
    .line 188
    invoke-direct {v1, p0, p1}, Lcom/ninja/engine/km$OooO00o;-><init>(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0o0;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ml;->o000O00(Lcom/ninja/engine/Nx;)Lcom/ninja/engine/Nx;

    .line 192
    .line 193
    .line 194
    :cond_2
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$Oooo00o;->OooO00o:Landroid/view/View;

    .line 195
    .line 196
    new-instance v1, Lcom/ninja/engine/im;

    .line 197
    .line 198
    invoke-direct {v1, p0, p2}, Lcom/ninja/engine/im;-><init>(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0o0;->Oooo0o0:Landroid/widget/ImageView;

    .line 205
    .line 206
    new-instance v0, Lcom/ninja/engine/jm;

    .line 207
    .line 208
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/jm;-><init>(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 212
    .line 213
    .line 214
    :cond_3
    :goto_0
    return-void
.end method

.method public OooOoO(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;
    .locals 3
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    new-instance p2, Lcom/ninja/engine/km$OooO0O0;

    .line 13
    .line 14
    sget v2, Lcom/ninja/engine/Yi$OooO0oO;->OooOo:I

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-direct {p2, p1}, Lcom/ninja/engine/km$OooO0O0;-><init>(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-object p2

    .line 24
    :cond_0
    new-instance p2, Lcom/ninja/engine/km$OooO0o0;

    .line 25
    .line 26
    sget v2, Lcom/ninja/engine/Yi$OooO0oO;->OooOoO0:I

    .line 27
    .line 28
    invoke-virtual {v0, v2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p2, p1}, Lcom/ninja/engine/km$OooO0o0;-><init>(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    return-object p2
.end method

.method public final synthetic Oooo(Lcom/ninja/engine/km$OooO0Oo;Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object p2, p1, Lcom/ninja/engine/km$OooO0Oo;->OooO0O0:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    iget-object v2, p1, Lcom/ninja/engine/km$OooO0Oo;->OooO0OO:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    :cond_1
    if-nez p2, :cond_2

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sget v2, Lcom/ninja/engine/Yi$OooO0oO;->OooO0OO:I

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    sget v2, Lcom/ninja/engine/Yi$OooO0o;->o000O0o0:I

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Landroid/widget/TextView;

    .line 52
    .line 53
    sget v3, Lcom/ninja/engine/Yi$OooO0o;->OooOOo0:I

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    sget v4, Lcom/ninja/engine/Yi$OooO0o;->OooOOoo:I

    .line 60
    .line 61
    invoke-virtual {v1, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    iget-object v5, p1, Lcom/ninja/engine/km$OooO0Oo;->OooO00o:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    const/16 v2, 0x8

    .line 71
    .line 72
    if-nez p2, :cond_3

    .line 73
    .line 74
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    :cond_3
    if-nez v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 80
    .line 81
    .line 82
    :cond_4
    new-instance p2, Landroid/app/AlertDialog$Builder;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 85
    .line 86
    invoke-direct {p2, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p2}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-eqz v0, :cond_5

    .line 102
    .line 103
    invoke-virtual {p2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const v1, 0x106000d

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 111
    .line 112
    .line 113
    :cond_5
    new-instance v0, Lcom/ninja/engine/gm;

    .line 114
    .line 115
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/gm;-><init>(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    .line 120
    .line 121
    new-instance v0, Lcom/ninja/engine/hm;

    .line 122
    .line 123
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/hm;-><init>(Lcom/ninja/engine/km;Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Landroid/app/Dialog;->show()V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public final synthetic Oooo0oO(Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object p3, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 2
    .line 3
    new-instance v0, Landroid/content/Intent;

    .line 4
    .line 5
    const-string v1, "android.intent.action.VIEW"

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/km;->OooO0oO:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0Oo;->OooO0O0:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    :catch_0
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final synthetic Oooo0oo(Lcom/ninja/engine/km$OooO0Oo;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object p3, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 2
    .line 3
    new-instance v0, Landroid/content/Intent;

    .line 4
    .line 5
    const-string v1, "android.intent.action.VIEW"

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lcom/ninja/engine/km;->OooO0oo:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0Oo;->OooO0OO:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    :catch_0
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public OoooO0(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/km$OooO0OO;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/km$OooO0OO;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object v0, v0, Lcom/ninja/engine/km$OooO0OO;->OooO0OO:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/ninja/engine/km$OooO0Oo;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/ninja/engine/km;->OooO0Oo:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$OooO0oo;->OooOOO0()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final synthetic OoooO00(Lcom/ninja/engine/km$OooO0Oo;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "clipboard"

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Landroid/content/ClipboardManager;

    .line 10
    .line 11
    const-string v0, "reseller"

    .line 12
    .line 13
    iget-object p1, p1, Lcom/ninja/engine/km$OooO0Oo;->OooO00o:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v0, p1}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p2, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/ninja/engine/km;->OooO:Landroid/content/Context;

    .line 23
    .line 24
    sget p2, Lcom/ninja/engine/Yi$OooOO0;->o0000O0O:I

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-static {p1, p2, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
