.class public Lcom/google/android/material/datepicker/OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/datepicker/OooO00o$OooO0OO;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/material/datepicker/OooO0o0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooOOoo:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/material/datepicker/OooO0o0$OooO00o;

    invoke-direct {v0}, Lcom/google/android/material/datepicker/OooO0o0$OooO00o;-><init>()V

    sput-object v0, Lcom/google/android/material/datepicker/OooO0o0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/google/android/material/datepicker/OooO0o0;->OooOOoo:J

    return-void
.end method

.method public synthetic constructor <init>(JLcom/google/android/material/datepicker/OooO0o0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/datepicker/OooO0o0;-><init>(J)V

    return-void
.end method

.method public static OooO00o(J)Lcom/google/android/material/datepicker/OooO0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/OooO0o0;

    invoke-direct {v0, p0, p1}, Lcom/google/android/material/datepicker/OooO0o0;-><init>(J)V

    return-object v0
.end method

.method public static OooO0O0()Lcom/google/android/material/datepicker/OooO0o0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/WE;->OooOo0O()Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/google/android/material/datepicker/OooO0o0;->OooO00o(J)Lcom/google/android/material/datepicker/OooO0o0;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public OooOOo0(J)Z
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/google/android/material/datepicker/OooO0o0;->OooOOoo:J

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/google/android/material/datepicker/OooO0o0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/google/android/material/datepicker/OooO0o0;

    iget-wide v3, p0, Lcom/google/android/material/datepicker/OooO0o0;->OooOOoo:J

    iget-wide v5, p1, Lcom/google/android/material/datepicker/OooO0o0;->OooOOoo:J

    cmp-long p1, v3, v5

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-wide v0, p0, Lcom/google/android/material/datepicker/OooO0o0;->OooOOoo:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    invoke-static {v1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2
    .param p1    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-wide v0, p0, Lcom/google/android/material/datepicker/OooO0o0;->OooOOoo:J

    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    return-void
.end method
