.class public final Lcom/ninja/engine/o000Oooo$OooO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o000Oooo$OooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/o000Oooo$OooO$OooO00o;-><init>()V

    return-void
.end method


# virtual methods
.method public final OooO00o()I
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi",
            "ClassVerificationFailure"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/o000Oooo$OooOO0;->OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o000Oooo$OooOO0$OooO00o;->OooOO0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/ninja/engine/o000o000;->OooO00o()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7fffffff

    .line 15
    .line 16
    .line 17
    :goto_0
    return v0
.end method
