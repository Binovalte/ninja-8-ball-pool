.class public Lcom/ninja/engine/ug;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-string v8, "is"

    .line 2
    .line 3
    const-string v9, "hd"

    .line 4
    .line 5
    const-string v0, "nm"

    .line 6
    .line 7
    const-string v1, "sy"

    .line 8
    .line 9
    const-string v2, "pt"

    .line 10
    .line 11
    const-string v3, "p"

    .line 12
    .line 13
    const-string v4, "r"

    .line 14
    .line 15
    const-string v5, "or"

    .line 16
    .line 17
    const-string v6, "os"

    .line 18
    .line 19
    const-string v7, "ir"

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/ninja/engine/oooOOoo0$OooO00o;->OooO00o([Ljava/lang/String;)Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/ninja/engine/ug;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/tg;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    move-object v3, v0

    .line 4
    move-object v4, v3

    .line 5
    move-object v5, v4

    .line 6
    move-object v6, v5

    .line 7
    move-object v7, v6

    .line 8
    move-object v8, v7

    .line 9
    move-object v9, v8

    .line 10
    move-object v10, v9

    .line 11
    move-object v11, v10

    .line 12
    const/4 v12, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lcom/ninja/engine/ug;->OooO00o:Lcom/ninja/engine/oooOOoo0$OooO00o;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oooOOoo0;->Oooo0O0(Lcom/ninja/engine/oooOOoo0$OooO00o;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    packed-switch v0, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->Oooo0OO()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OoooO0O()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :pswitch_0
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooOO0O()Z

    .line 36
    .line 37
    .line 38
    move-result v12

    .line 39
    goto :goto_0

    .line 40
    :pswitch_1
    invoke-static {p0, p1, v1}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    goto :goto_0

    .line 45
    :pswitch_2
    invoke-static {p0, p1}, Lcom/ninja/engine/o00O0OO0;->OooO0o0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O000o;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    goto :goto_0

    .line 50
    :pswitch_3
    invoke-static {p0, p1, v1}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    .line 51
    .line 52
    .line 53
    move-result-object v11

    .line 54
    goto :goto_0

    .line 55
    :pswitch_4
    invoke-static {p0, p1}, Lcom/ninja/engine/o00O0OO0;->OooO0o0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O000o;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    goto :goto_0

    .line 60
    :pswitch_5
    invoke-static {p0, p1, v1}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    goto :goto_0

    .line 65
    :pswitch_6
    invoke-static {p0, p1}, Lcom/ninja/engine/o00O00OO;->OooO0O0(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/o00O0O0o;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    goto :goto_0

    .line 70
    :pswitch_7
    invoke-static {p0, p1, v1}, Lcom/ninja/engine/o00O0OO0;->OooO0o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;Z)Lcom/ninja/engine/o00O000o;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    goto :goto_0

    .line 75
    :pswitch_8
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooOOO0()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-static {v0}, Lcom/ninja/engine/tg$OooO00o;->OooO0OO(I)Lcom/ninja/engine/tg$OooO00o;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    goto :goto_0

    .line 84
    :pswitch_9
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooOOoo()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    new-instance p0, Lcom/ninja/engine/tg;

    .line 90
    .line 91
    move-object v2, p0

    .line 92
    invoke-direct/range {v2 .. v12}, Lcom/ninja/engine/tg;-><init>(Ljava/lang/String;Lcom/ninja/engine/tg$OooO00o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O0O0o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Lcom/ninja/engine/o00O000o;Z)V

    .line 93
    .line 94
    .line 95
    return-object p0

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
