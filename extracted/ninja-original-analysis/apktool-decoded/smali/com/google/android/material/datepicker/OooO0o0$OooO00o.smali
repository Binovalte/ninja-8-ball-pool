.class public Lcom/google/android/material/datepicker/OooO0o0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/datepicker/OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/google/android/material/datepicker/OooO0o0;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/os/Parcel;)Lcom/google/android/material/datepicker/OooO0o0;
    .locals 3
    .param p1    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/OooO0o0;

    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v1

    const/4 p1, 0x0

    invoke-direct {v0, v1, v2, p1}, Lcom/google/android/material/datepicker/OooO0o0;-><init>(JLcom/google/android/material/datepicker/OooO0o0$OooO00o;)V

    return-object v0
.end method

.method public OooO0O0(I)[Lcom/google/android/material/datepicker/OooO0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-array p1, p1, [Lcom/google/android/material/datepicker/OooO0o0;

    return-object p1
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0o0$OooO00o;->OooO00o(Landroid/os/Parcel;)Lcom/google/android/material/datepicker/OooO0o0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/android/material/datepicker/OooO0o0$OooO00o;->OooO0O0(I)[Lcom/google/android/material/datepicker/OooO0o0;

    move-result-object p1

    return-object p1
.end method
