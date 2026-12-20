.class public Lcom/ninja/engine/oOooOoo0$OooO00o;
.super Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOooOoo0;->OooO0oo(Lcom/ninja/engine/oOooOoo0$OooO0OO;)Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOooOoo0$OooO0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOooOoo0$OooO0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOooOoo0$OooO0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAuthenticationError(ILjava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOooOoo0$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oOooOoo0$OooO0OO;->OooO00o(ILjava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAuthenticationFailed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOooOoo0$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOooOoo0$OooO0OO;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAuthenticationHelp(ILjava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOooOoo0$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oOooOoo0$OooO0OO;->OooO0OO(ILjava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOooOoo0$OooO0OO;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/oOooOoo0$OooO0Oo;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/ninja/engine/oOooOoo0$OooO0O0;->OooO0O0(Ljava/lang/Object;)Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lcom/ninja/engine/oOooOoo0;->OooO0oO(Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;)Lcom/ninja/engine/oOooOoo0$OooO0o0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v1, p1}, Lcom/ninja/engine/oOooOoo0$OooO0Oo;-><init>(Lcom/ninja/engine/oOooOoo0$OooO0o0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOooOoo0$OooO0OO;->OooO0Oo(Lcom/ninja/engine/oOooOoo0$OooO0Oo;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
