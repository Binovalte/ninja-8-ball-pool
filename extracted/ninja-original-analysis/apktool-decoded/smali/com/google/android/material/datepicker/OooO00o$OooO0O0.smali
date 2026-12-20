.class public final Lcom/google/android/material/datepicker/OooO00o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/datepicker/OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# static fields
.field public static final OooO0o:J

.field public static final OooO0oO:J

.field public static final OooO0oo:Ljava/lang/String; = "DEEP_COPY_VALIDATOR_KEY"


# instance fields
.field public OooO00o:J

.field public OooO0O0:J

.field public OooO0OO:Ljava/lang/Long;

.field public OooO0Oo:I

.field public OooO0o0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x76c

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/ninja/engine/T6;->OooOO0O(II)Lcom/ninja/engine/T6;

    move-result-object v0

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    invoke-static {v0, v1}, Lcom/ninja/engine/WE;->OooO00o(J)J

    move-result-wide v0

    sput-wide v0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o:J

    const/16 v0, 0x834

    const/16 v1, 0xb

    invoke-static {v0, v1}, Lcom/ninja/engine/T6;->OooOO0O(II)Lcom/ninja/engine/T6;

    move-result-object v0

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    invoke-static {v0, v1}, Lcom/ninja/engine/WE;->OooO00o(J)J

    move-result-wide v0

    sput-wide v0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0oO:J

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-wide v0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o:J

    iput-wide v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO00o:J

    sget-wide v0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0oO:J

    iput-wide v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0O0:J

    const-wide/high16 v0, -0x8000000000000000L

    invoke-static {v0, v1}, Lcom/google/android/material/datepicker/OooO0o0;->OooO00o(J)Lcom/google/android/material/datepicker/OooO0o0;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/datepicker/OooO00o;)V
    .locals 2
    .param p1    # Lcom/google/android/material/datepicker/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-wide v0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o:J

    iput-wide v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO00o:J

    sget-wide v0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0oO:J

    iput-wide v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0O0:J

    const-wide/high16 v0, -0x8000000000000000L

    invoke-static {v0, v1}, Lcom/google/android/material/datepicker/OooO0o0;->OooO00o(J)Lcom/google/android/material/datepicker/OooO0o0;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO00o;->OooO00o(Lcom/google/android/material/datepicker/OooO00o;)Lcom/ninja/engine/T6;

    move-result-object v0

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    iput-wide v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO00o:J

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO00o;->OooO0O0(Lcom/google/android/material/datepicker/OooO00o;)Lcom/ninja/engine/T6;

    move-result-object v0

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    iput-wide v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0O0:J

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO00o;->OooO0oO(Lcom/google/android/material/datepicker/OooO00o;)Lcom/ninja/engine/T6;

    move-result-object v0

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0OO:Ljava/lang/Long;

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO00o;->OooO0oo(Lcom/google/android/material/datepicker/OooO00o;)I

    move-result v0

    iput v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0Oo:I

    invoke-static {p1}, Lcom/google/android/material/datepicker/OooO00o;->OooO(Lcom/google/android/material/datepicker/OooO00o;)Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/google/android/material/datepicker/OooO00o;
    .locals 10
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    const-string v2, "DEEP_COPY_VALIDATOR_KEY"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    new-instance v1, Lcom/google/android/material/datepicker/OooO00o;

    iget-wide v3, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO00o:J

    invoke-static {v3, v4}, Lcom/ninja/engine/T6;->OooOO0o(J)Lcom/ninja/engine/T6;

    move-result-object v4

    iget-wide v5, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0O0:J

    invoke-static {v5, v6}, Lcom/ninja/engine/T6;->OooOO0o(J)Lcom/ninja/engine/T6;

    move-result-object v5

    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0OO:Ljava/lang/Long;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    move-object v7, v0

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-static {v2, v3}, Lcom/ninja/engine/T6;->OooOO0o(J)Lcom/ninja/engine/T6;

    move-result-object v0

    goto :goto_0

    :goto_1
    iget v8, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0Oo:I

    const/4 v9, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v9}, Lcom/google/android/material/datepicker/OooO00o;-><init>(Lcom/ninja/engine/T6;Lcom/ninja/engine/T6;Lcom/google/android/material/datepicker/OooO00o$OooO0OO;Lcom/ninja/engine/T6;ILcom/google/android/material/datepicker/OooO00o$OooO00o;)V

    return-object v1
.end method

.method public OooO0O0(J)Lcom/google/android/material/datepicker/OooO00o$OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0O0:J

    return-object p0
.end method

.method public OooO0OO(I)Lcom/google/android/material/datepicker/OooO00o$OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput p1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0Oo:I

    return-object p0
.end method

.method public OooO0Oo(J)Lcom/google/android/material/datepicker/OooO00o$OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0OO:Ljava/lang/Long;

    return-object p0
.end method

.method public OooO0o(Lcom/google/android/material/datepicker/OooO00o$OooO0OO;)Lcom/google/android/material/datepicker/OooO00o$OooO0O0;
    .locals 1
    .param p1    # Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    const-string v0, "validator cannot be null"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO0o0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    return-object p0
.end method

.method public OooO0o0(J)Lcom/google/android/material/datepicker/OooO00o$OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0o00O0o;
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/google/android/material/datepicker/OooO00o$OooO0O0;->OooO00o:J

    return-object p0
.end method
