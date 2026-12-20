.class public Lcom/ninja/engine/OO0O00O$OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oO"
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/gt;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "sGnssStatusListeners"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/gt;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "sGnssMeasurementListeners"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Landroid/location/GnssMeasurementsEvent$Callback;",
            "Landroid/location/GnssMeasurementsEvent$Callback;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/gt;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/OO0O00O$OooO0oO;->OooO00o:Lcom/ninja/engine/gt;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/gt;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/OO0O00O$OooO0oO;->OooO0O0:Lcom/ninja/engine/gt;

    .line 14
    .line 15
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
