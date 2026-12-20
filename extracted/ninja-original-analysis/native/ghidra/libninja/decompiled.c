/* Ghidra 12.2 decompilation
 * Program: libninja.so
 * Executable SHA-256: da8d17d89f41322e942a89c512024c09e37ff532c77c59ec3675507fdd69a862
 * Language: AARCH64:LE:64:v8A
 * Selection: all
 */

/* ------------------------------------------------------------
 * 00115430  _FINI_1
 * undefined _FINI_1()
 * ------------------------------------------------------------ */

void _FINI_1(void)

{
  __cxa_finalize(&PTR_LOOP_0013dc40);
  return;
}



/* ------------------------------------------------------------
 * 00115440  FUN_00115440
 * undefined FUN_00115440()
 * ------------------------------------------------------------ */

void FUN_00115440(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00115450  FUN_00115450
 * undefined FUN_00115450()
 * ------------------------------------------------------------ */

void FUN_00115450(code *UNRECOVERED_JUMPTABLE)

{
  if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0011545c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}



/* ------------------------------------------------------------
 * 00115464  FUN_00115464
 * undefined FUN_00115464()
 * ------------------------------------------------------------ */

void FUN_00115464(undefined8 param_1)

{
  __cxa_atexit(FUN_00115450,param_1,&PTR_LOOP_0013dc40);
  return;
}



/* ------------------------------------------------------------
 * 00115480  JNI_OnLoad
 * undefined JNI_OnLoad()
 * ------------------------------------------------------------ */

undefined8 JNI_OnLoad(long *param_1)

{
  long lVar1;
  undefined8 local_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_30 = 0;
  (**(code **)(*param_1 + 0x30))(param_1,&local_30,0x10006);
  FUN_001154f8(local_30);
  FUN_00116ee8(param_1);
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return 0x10006;
}



/* ------------------------------------------------------------
 * 001154f8  FUN_001154f8
 * undefined FUN_001154f8()
 * ------------------------------------------------------------ */

void FUN_001154f8(long param_1)

{
  ulong uVar1;
  long lVar2;
  char cVar3;
  byte *pbVar4;
  ulong uVar5;
  int iVar6;
  ulong *puVar7;
  ulong uVar8;
  ulong extraout_x8;
  ulong uVar9;
  ulong extraout_x9;
  byte bVar10;
  byte extraout_w10;
  uint uVar11;
  ulong uVar12;
  long lVar13;
  ulong extraout_x11;
  char cVar14;
  char extraout_w12;
  int iVar15;
  ulong uVar16;
  uint *puVar17;
  int *piVar18;
  ulong uVar19;
  uint uVar20;
  byte bVar21;
  undefined1 auStack_7ffffffe [3];
  int aiStack_7ffffffb [536870863];
  byte abStack_be [2];
  uint local_bc;
  undefined2 local_b8;
  undefined8 local_b6;
  undefined6 local_ae;
  undefined2 uStack_a8;
  undefined6 uStack_a6;
  int local_a0 [10];
  long local_78;
  
  lVar2 = tpidr_el0;
  local_78 = *(long *)(lVar2 + 0x28);
  if (param_1 != 0) {
    local_a0[3] = 0;
    local_a0[4] = 0;
    local_a0[1] = 0;
    local_a0[2] = 0;
    local_a0[5] = 0;
    local_a0[6] = 0;
    local_a0[0] = -0x7c7f7e7c;
LAB_001155a8:
    puVar7 = (ulong *)FUN_00118f28();
    uVar19 = *puVar7;
    puVar7 = (ulong *)FUN_00118f34();
    uVar9 = *puVar7;
    uVar8 = 0;
    do {
      if (0x1b < uVar8) {
        piVar18 = local_a0;
LAB_00115824:
        iVar15 = *piVar18;
        iVar6 = FUN_00115b34(param_1);
        if ((-1 < iVar6) && (iVar6 != iVar15)) goto LAB_00115b1c;
        local_a0[2] = 0;
        local_a0[3] = 0;
        local_a0[0] = 0;
        local_a0[1] = 0;
        local_a0[6] = 0;
        local_a0[7] = 0;
        local_a0[4] = 0;
        local_a0[5] = 0;
        uVar8 = FUN_00116400(param_1,local_a0);
        if ((uVar8 & 1) == 0) break;
        local_bc = 0x81839f9a;
        local_ae = 0;
        local_b6 = 0;
        uStack_a8 = 0;
        uStack_a6 = 0;
        local_b8 = 0x7180;
        goto LAB_001158bc;
      }
      if (uVar8 < uVar19) {
        piVar18 = (int *)(auStack_7ffffffe + 0x8048aeaf);
        goto LAB_00115824;
      }
      piVar18 = (int *)(auStack_7ffffffe + 0x817164c4);
      if (uVar8 < uVar9) goto LAB_00115824;
      uVar16 = uVar9 + uVar19;
      bVar10 = *(byte *)((long)local_a0 + uVar8);
      uVar12 = (ulong)bVar10;
      uVar20 = (uint)uVar8;
      uVar11 = (uint)bVar10;
      cVar3 = (char)uVar8;
      if (uVar8 < uVar16) {
        if (uVar19 == uVar9 + 0x10) {
LAB_00115608:
          uVar5 = uVar9;
          goto LAB_0011570c;
        }
        if (uVar19 == uVar9 + 8) {
          iVar15 = 0xe;
          iVar6 = -0x1e6c602;
LAB_0011565c:
          uVar20 = iVar15 + uVar20 + iVar6 + uVar11 + (uVar20 + iVar6 & uVar11) * -2;
          *(byte *)((long)local_a0 + uVar8) =
               (cVar3 - 0x1bU) + bVar10 + (cVar3 - 0x1bU & bVar10) * -2 + (char)uVar20 + -0x43;
          uVar19 = uVar16;
        }
        else if (uVar19 == uVar9 + 4) {
          uVar20 = uVar20 + 0xed47cdd4 + uVar11 + (uVar20 + 0xed47cdd4 & uVar11) * -2 + 0x34;
          uVar19 = uVar16;
        }
        else {
          if (uVar19 != uVar9 + 1) goto LAB_001155a8;
          uVar20 = uVar20 + 0xdc7661aa + uVar11 + (uVar20 + 0xdc7661aa & uVar11) * -2 + 0x5a;
        }
LAB_001157b8:
        uVar12 = (ulong)~uVar20 | 0xffffffffffffff00;
LAB_001157c4:
        uVar8 = uVar8 + uVar12;
      }
      else {
        cVar14 = (cVar3 - 0x37U) + bVar10 + (cVar3 - 0x37U & bVar10) * -2 + -0x7f;
        if (uVar19 < uVar9 + 8) {
          cVar14 = (cVar3 - 0x15U) + bVar10 + (cVar3 - 0x15U & bVar10) * -2 + -0x6d;
LAB_00115694:
          uVar1 = uVar9 + 2;
          if (uVar1 < uVar19) {
            cVar14 = cVar3 + 0x81U + bVar10 + (cVar3 + 0x81U & bVar10) * -2 + 'y';
LAB_001156b4:
            if (uVar9 + 9 < uVar19) {
              cVar14 = (cVar3 - 0x38U) + bVar10 + (cVar3 - 0x38U & bVar10) * -2 + -0x78;
            }
            else {
              if (uVar19 == uVar9 + 1) {
                uVar8 = uVar8 + uVar9;
                goto LAB_001157c4;
              }
              if (uVar19 == uVar1) {
                uVar20 = (uVar20 | 0xd8bbb820) + uVar11 + ((uVar20 | 0xd8bbb820) & uVar11) * -2 +
                         0x20;
                goto LAB_001157b8;
              }
              if (uVar19 == uVar9 + 5) {
                iVar15 = 0x6c;
                iVar6 = -0x48e72034;
                goto LAB_0011565c;
              }
              if (uVar19 == uVar9 + 6) goto LAB_00115608;
              uVar5 = uVar9 + 1;
              if (uVar19 == uVar9 + 3) goto LAB_0011570c;
              if (uVar19 == uVar9 + 7) goto LAB_001156f0;
            }
            if (uVar9 < 3) {
              *(char *)((long)local_a0 + uVar8) = cVar14;
              goto LAB_001157c8;
            }
          }
          else if (uVar19 != uVar9 + 1) {
            uVar5 = uVar9 + 1;
            if (uVar19 != uVar1) goto LAB_001156b4;
            goto LAB_0011570c;
          }
        }
        else if (uVar19 != uVar9 + 8) goto LAB_00115694;
LAB_001156f0:
        *(byte *)((long)local_a0 + uVar8) =
             cVar3 + 0xfU + bVar10 + (cVar3 + 0xfU & bVar10) * -2 + -0x69;
        uVar5 = uVar9 + 1;
LAB_0011570c:
        uVar9 = uVar5;
        uVar8 = uVar8 - 1;
      }
LAB_001157c8:
      uVar8 = uVar8 + 1;
    } while( true );
  }
LAB_00115ae8:
  if (*(long *)(lVar2 + 0x28) == local_78) {
    return;
  }
LAB_00115b30:
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
LAB_001158bc:
  puVar7 = (ulong *)FUN_00118f28();
  uVar9 = *puVar7;
  puVar7 = (ulong *)FUN_00118f34();
  uVar8 = *puVar7;
  uVar19 = 0;
  do {
    if (0x1b < uVar19) {
      puVar17 = &local_bc;
LAB_00115a8c:
      uVar8 = __strlen_chk(puVar17,0x1c);
      pbVar4 = (byte *)local_a0;
      uVar19 = __strlen_chk(local_a0,0x20);
      local_bc = (uint)uVar19 ^ (uint)uVar8;
      if (uVar19 <= uVar8) {
        uVar8 = uVar19;
      }
      for (; uVar8 != 0; uVar8 = uVar8 - 1) {
        local_bc = local_bc | (byte)((byte)*puVar17 ^ *pbVar4);
        pbVar4 = pbVar4 + 1;
        puVar17 = (uint *)((long)puVar17 + 1);
      }
      if (local_bc != 0) {
LAB_00115b1c:
        if (*(long *)(lVar2 + 0x28) == local_78) {
          FUN_00115fdc();
        }
        goto LAB_00115b30;
      }
      goto LAB_00115ae8;
    }
    if (uVar19 < uVar9) {
      puVar17 = (uint *)(auStack_7ffffffe + 0x810dfa8c);
      goto LAB_00115a8c;
    }
    puVar17 = (uint *)(auStack_7ffffffe + 0x8175f1fe);
    if (uVar19 < uVar8) goto LAB_00115a8c;
    uVar16 = uVar8 + uVar9;
    bVar10 = abStack_be[uVar19 + 2];
    if (uVar19 < uVar16) {
      uVar12 = uVar8 + 1;
      if (uVar9 == uVar12) {
LAB_00115984:
        bVar21 = (char)uVar19 + 0x76;
        abStack_be[uVar19 + 2] = (bVar21 + bVar10 + (bVar21 & bVar10) * -2) - 0x3a;
      }
      else if (uVar9 != uVar8 + 6) goto LAB_001158bc;
LAB_0011599c:
      uVar8 = uVar12;
      uVar19 = uVar19 - 1;
      goto LAB_001159a4;
    }
    cVar3 = (char)uVar19;
    if (uVar16 == 1) {
      uVar16 = ~uVar8;
      uVar8 = uVar8 + 1;
      bVar21 = cVar3 + 0xaeU + bVar10 + (cVar3 + 0xaeU & bVar10) * -2 + 0x3e;
      abStack_be[uVar19 + 2] = bVar21;
      uVar19 = (uVar19 + uVar16) - (ulong)bVar21;
LAB_00115944:
      bVar21 = (char)uVar19 + 0x3c;
      lVar13 = uVar19 - uVar9;
      abStack_be[uVar19 + 2] = bVar21 + bVar10 + (bVar21 & bVar10) * -2 + 0x5c;
      uVar19 = lVar13 - 2;
      bVar10 = abStack_be[lVar13];
      uVar9 = uVar9 + 1;
LAB_0011596c:
      uVar16 = uVar9;
      uVar9 = (ulong)bVar10;
      uVar19 = uVar19 + uVar8;
LAB_00115970:
      uVar19 = uVar19 + uVar9;
      uVar9 = uVar16;
    }
    else {
      uVar12 = uVar8 + 1;
      if (uVar9 == uVar12) goto LAB_00115984;
      if (uVar9 == uVar8 + 2) goto LAB_0011599c;
      if (uVar9 == uVar8 + 4) {
        uVar20 = (int)uVar19 + 0x80fa92b6;
        uVar20 = uVar20 + bVar10 + (uVar20 & bVar10) * -2 + 6;
LAB_001159d8:
        uVar9 = (ulong)~uVar20 | 0xffffffffffffff00;
        goto LAB_00115970;
      }
      if (uVar9 == uVar8 + 7) goto LAB_00115944;
      if (uVar9 == uVar8 + 6) goto LAB_0011596c;
      if (uVar8 + 6 < uVar9) {
        FUN_00116c44();
        bVar21 = extraout_w12 + 0x50;
        uVar19 = extraout_x8;
        uVar8 = extraout_x9;
        uVar12 = extraout_x11;
        bVar10 = extraout_w10;
      }
      else {
        if (uVar9 == uVar8 + 3) {
          bVar21 = (byte)(uVar19 + 0x1954635778) & bVar10;
          uVar20 = (((int)(uVar19 + 0x1954635778) + (uint)bVar10) - ((uint)bVar21 + (uint)bVar21)) +
                   0xb8;
          abStack_be[uVar19 + 2] =
               cVar3 + 0x92U + bVar10 + (cVar3 + 0x92U & bVar10) * -2 + '\x02' + (char)uVar20;
          goto LAB_001159d8;
        }
        bVar21 = cVar3 + 0x8eU + bVar10 + (cVar3 + 0x8eU & bVar10) * -2 + 0x1e;
      }
      if (5 < uVar8) goto LAB_00115984;
      abStack_be[uVar19 + 2] = bVar21;
    }
LAB_001159a4:
    uVar19 = uVar19 + 1;
  } while( true );
}



/* ------------------------------------------------------------
 * 00115b34  FUN_00115b34
 * undefined FUN_00115b34()
 * ------------------------------------------------------------ */

undefined4 FUN_00115b34(undefined8 param_1)

{
  uint uVar1;
  byte bVar2;
  long lVar3;
  undefined1 in_ZR;
  char cVar4;
  undefined4 uVar5;
  long lVar6;
  ulong uVar7;
  ulong *puVar8;
  byte *pbVar9;
  long extraout_x8;
  long extraout_x8_00;
  code *extraout_x8_01;
  ulong uVar10;
  ulong extraout_x8_02;
  long extraout_x8_03;
  long extraout_x8_04;
  long extraout_x8_05;
  long extraout_x8_06;
  long extraout_x8_07;
  long extraout_x8_08;
  code *extraout_x8_09;
  long extraout_x8_10;
  ulong uVar11;
  ulong extraout_x9;
  long extraout_x9_00;
  ulong extraout_x9_01;
  char extraout_w10;
  char extraout_w10_00;
  uint uVar12;
  int extraout_w10_01;
  ulong extraout_x11;
  ulong uVar13;
  char extraout_w12;
  int extraout_w12_00;
  ulong uVar14;
  long *unaff_x19;
  undefined1 auVar15 [16];
  byte abStack_7ffffffe [2147483502];
  byte local_90 [48];
  
  lVar3 = tpidr_el0;
  lVar6 = FUN_00116c98(*(undefined8 *)(lVar3 + 0x28),param_1,&UNK_0010a4e4);
  if (lVar6 != 0) {
    FUN_00116c20(*unaff_x19);
    FUN_00116c54();
    if ((bool)in_ZR) {
      lVar6 = (**(code **)(extraout_x8 + 0x388))();
      if (lVar6 == 0) goto LAB_00115bd4;
      cVar4 = FUN_00116bf8();
      in_ZR = 0;
      if (cVar4 == '\0') {
        FUN_00116c7c();
        lVar6 = FUN_0011690c();
        uVar7 = FUN_00116c20(*unaff_x19);
        in_ZR = (uVar7 & 0xff) == 0;
        if ((bool)in_ZR) {
          if ((lVar6 == 0) || (lVar6 = FUN_00116c2c(*unaff_x19,uVar7,&UNK_0010a921), lVar6 == 0))
          goto LAB_00115bd4;
          FUN_00116bf8();
          auVar15 = FUN_00116c54();
          if ((bool)in_ZR) {
            lVar6 = FUN_00116c70(*(undefined8 *)(extraout_x8_00 + 0x108),auVar15._0_8_,auVar15._8_8_
                                 ,&UNK_0010b0cd,&UNK_0010afb3);
            if (lVar6 == 0) goto LAB_00115bd4;
            cVar4 = FUN_00116bf8();
            in_ZR = 0;
            if (cVar4 == '\0') {
              FUN_00116c7c();
              lVar6 = FUN_001169a8();
              uVar7 = FUN_00116c20(*unaff_x19);
              in_ZR = (uVar7 & 0xff) == 0;
              if ((bool)in_ZR) {
                if ((lVar6 == 0) ||
                   (lVar6 = FUN_00116c2c(*unaff_x19,uVar7,&UNK_0010a4ff), lVar6 == 0))
                goto LAB_00115bd4;
                FUN_00116bf8();
                FUN_00116c54();
                if ((bool)in_ZR) {
                  FUN_00116cac();
                  lVar6 = (*extraout_x8_01)();
                  if (lVar6 != 0) {
                    cVar4 = FUN_00116bf8();
                    if (cVar4 == '\0') {
                      local_90[0x19] = 0;
                      local_90[0x1a] = 0;
                      local_90[0x1b] = 0;
                      local_90[0x1c] = 0;
                      local_90[0x1d] = 0;
                      local_90[0x1e] = 0;
                      local_90[0x1f] = 0;
                      local_90[0x20] = 0;
                      local_90[0x11] = 0;
                      local_90[0x12] = 0;
                      local_90[0x13] = 0;
                      local_90[0x14] = 0;
                      local_90[0x15] = 0;
                      local_90[0x16] = 0;
                      local_90[0x17] = 0;
                      local_90[0x18] = 0;
                      local_90[0x10] = 0xf6;
                      local_90[8] = 0x1d;
                      local_90[9] = 0x2f;
                      local_90[10] = 0x17;
                      local_90[0xb] = 0x6d;
                      local_90[0xc] = 0x6b;
                      local_90[0xd] = 0x6e;
                      local_90[0xe] = 0x6a;
                      local_90[0xf] = 0x10;
                      local_90[0] = 0x23;
                      local_90[1] = 0x68;
                      local_90[2] = 0x67;
                      local_90[3] = 0x25;
                      local_90[4] = 100;
                      local_90[5] = 0x66;
                      local_90[6] = 0x62;
                      local_90[7] = 0x65;
                      local_90[0x21] = 0;
                      local_90[0x22] = 0;
                      local_90[0x23] = 0;
                      local_90[0x24] = 0;
LAB_00115d14:
                      puVar8 = (ulong *)FUN_00118f28();
                      uVar7 = *puVar8;
                      puVar8 = (ulong *)FUN_00118f34();
                      uVar11 = *puVar8;
                      uVar10 = 0;
                      do {
                        if (0x24 < uVar10) {
                          pbVar9 = local_90;
LAB_00115f00:
                          FUN_00116c8c(puVar8,pbVar9);
                          (**(code **)(extraout_x8_05 + 0x538))();
                          FUN_00116c7c();
                          lVar6 = FUN_001169a8();
                          (**(code **)(*unaff_x19 + 0xb8))();
                          uVar7 = FUN_00116c20(*unaff_x19);
                          in_ZR = (uVar7 & 0xff) == 0;
                          if ((bool)in_ZR) {
                            if (lVar6 != 0) {
                              lVar6 = FUN_00116c2c(*unaff_x19,uVar7,&UNK_00109f90);
                              if (lVar6 == 0) goto LAB_00115cbc;
                              FUN_00116bf8();
                              auVar15 = FUN_00116c54();
                              if (!(bool)in_ZR) goto LAB_00115cb8;
                              lVar6 = FUN_00116c70(*(undefined8 *)(extraout_x8_07 + 0x2f0),
                                                   auVar15._0_8_,auVar15._8_8_,&UNK_0010aa8b,
                                                   &UNK_0010b63a);
                              if (lVar6 == 0) goto LAB_00115cbc;
                              FUN_00116bf8();
                              FUN_00116c54();
                              if (!(bool)in_ZR) goto LAB_00115cb8;
                              FUN_00116c7c(*(undefined8 *)(extraout_x8_08 + 800));
                              uVar5 = (*extraout_x8_09)();
                              cVar4 = FUN_00116c20(*unaff_x19);
                              in_ZR = cVar4 == '\0';
                              if (!(bool)in_ZR) {
                                FUN_00116c8c();
                                (**(code **)(extraout_x8_10 + 0x88))();
                              }
                              goto LAB_00115bd8;
                            }
                          }
                          else {
                            FUN_00116c8c();
                            (**(code **)(extraout_x8_06 + 0x88))();
                          }
                          uVar5 = 0xfffffffe;
                          goto LAB_00115bd8;
                        }
                        if (uVar10 < uVar7) {
                          pbVar9 = abStack_7ffffffe + 0x80c3321b;
                          goto LAB_00115f00;
                        }
                        if (uVar10 < uVar11) {
                          pbVar9 = abStack_7ffffffe + 0x814e42fc;
                          goto LAB_00115f00;
                        }
                        uVar14 = uVar11 + uVar7;
                        bVar2 = local_90[uVar10];
                        uVar12 = (uint)bVar2;
                        cVar4 = (char)uVar10;
                        if (uVar10 < uVar14) {
                          if (uVar7 == uVar11 + 5) {
                            uVar13 = uVar11;
                            goto LAB_00115e6c;
                          }
                          if (uVar7 == uVar11 + 1) {
                            puVar8 = (ulong *)FUN_00116cc8();
                            uVar12 = extraout_w12_00 + extraout_w10_01 * -2 + 0x32;
                            uVar10 = extraout_x8_02;
                            uVar11 = extraout_x9;
                            uVar14 = uVar7;
                            goto LAB_00115dcc;
                          }
                          if (uVar7 != uVar11 + 9) goto LAB_00115d14;
LAB_00115e14:
                          bVar2 = cVar4 + 0xafU + bVar2 + (cVar4 + 0xafU & bVar2) * -2 + 0x37;
                          local_90[uVar10] = bVar2;
                          lVar6 = ((uVar10 + ~uVar11) - (ulong)bVar2) - uVar7;
                          uVar7 = uVar7 + 1;
                          puVar8 = (ulong *)FUN_00116cfc(lVar6);
                          local_90[extraout_x9_00] = extraout_w10 + 0x5e;
                          lVar6 = extraout_x8_03 + extraout_x11 + (ulong)local_90[extraout_x8_03];
                          uVar11 = extraout_x11;
LAB_00115e70:
                        }
                        else {
                          if (uVar7 <= uVar11 + 8) {
                            uVar13 = uVar11 + 1;
                            if (uVar7 == uVar13) {
                              local_90[uVar10] =
                                   cVar4 + 0x33U + bVar2 + (cVar4 + 0x33U & bVar2) * -2 + 0x9b;
                            }
                            else if (uVar7 != uVar11 + 2) {
                              if (uVar7 == uVar11 + 3) {
                                uVar1 = (int)uVar10 + 0x4b2bec53;
                                uVar12 = (uVar1 + uVar12 + (uVar1 & uVar12) * -2) - 0x45;
                                goto LAB_00115dcc;
                              }
                              if (uVar7 == uVar11 + 7) goto LAB_00115e14;
                              if (1 < uVar7) goto LAB_00115d70;
                              puVar8 = (ulong *)FUN_00116cc8();
                              local_90[extraout_x8_04] = extraout_w12 + extraout_w10_00 * -2 + 0x27;
                              lVar6 = extraout_x8_04;
                              uVar11 = extraout_x9_01;
                              goto LAB_00115e74;
                            }
LAB_00115e6c:
                            lVar6 = uVar10 - 1;
                            uVar11 = uVar13;
                            goto LAB_00115e70;
                          }
LAB_00115d70:
                          uVar1 = (int)uVar10 + 0x223ebf52;
                          uVar12 = (uVar12 + uVar1 + bVar2 + (uVar1 & bVar2) * -2) - 0x3e;
                          local_90[uVar10] =
                               (cVar4 + 0x71U + bVar2 + (cVar4 + 0x71U & bVar2) * -2 + (char)uVar12)
                               - 0x17;
LAB_00115dcc:
                          lVar6 = uVar10 + ((ulong)~uVar12 | 0xffffffffffffff00);
                          uVar7 = uVar14;
                        }
LAB_00115e74:
                        uVar10 = lVar6 + 1;
                      } while( true );
                    }
                    in_ZR = 0;
LAB_00115cb8:
                    FUN_00116c38();
                  }
LAB_00115cbc:
                  uVar5 = 0xffffffff;
                  goto LAB_00115bd8;
                }
              }
            }
          }
        }
      }
    }
    FUN_00116c38();
  }
LAB_00115bd4:
  uVar5 = 0xffffffff;
LAB_00115bd8:
  FUN_00116cf0(*(undefined8 *)(lVar3 + 0x28));
  if (!(bool)in_ZR) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}



/* ------------------------------------------------------------
 * 00115fdc  FUN_00115fdc
 * undefined FUN_00115fdc()
 * ------------------------------------------------------------ */

void FUN_00115fdc(void)

{
  byte bVar1;
  char cVar2;
  ulong *puVar3;
  undefined8 uVar4;
  byte *pbVar5;
  ulong uVar6;
  int iVar7;
  ulong uVar8;
  uint uVar9;
  uint uVar10;
  ulong uVar11;
  byte bVar12;
  ulong uVar13;
  long lVar14;
  ulong uVar15;
  byte abStack_7ffffffe [2147483238];
  undefined8 local_198;
  byte local_190 [256];
  undefined1 auStack_90 [31];
  undefined1 local_71;
  long local_70;
  
  local_198 = tpidr_el0;
  local_70 = *(long *)(local_198 + 0x28);
  local_190[0x10] = 6;
  pbVar5 = abStack_7ffffffe + 0x80b2f8e5;
  local_190[8] = 0xa9;
  local_190[9] = 0x5f;
  local_190[10] = 0x97;
  local_190[0xb] = 0x91;
  local_190[0xc] = 0x9b;
  local_190[0xd] = 0x9e;
  local_190[0xe] = 0x92;
  local_190[0xf] = 0x9c;
  local_190[0] = 0xb3;
  local_190[1] = 0x84;
  local_190[2] = 0x87;
  local_190[3] = 0x59;
  local_190[4] = 0x98;
  local_190[5] = 0x96;
  local_190[6] = 0x9a;
  local_190[7] = 0x91;
  local_190[0x19] = 0;
  local_190[0x1a] = 0;
  local_190[0x1b] = 0;
  local_190[0x1c] = 0;
  local_190[0x1d] = 0;
  local_190[0x1e] = 0;
  local_190[0x11] = 0;
  local_190[0x12] = 0;
  local_190[0x13] = 0;
  local_190[0x14] = 0;
  local_190[0x15] = 0;
  local_190[0x16] = 0;
  local_190[0x17] = 0;
  local_190[0x18] = 0;
  local_190[0x1f] = 0;
  local_190[0x20] = 0;
  local_190[0x21] = 0;
  local_190[0x22] = 0;
  local_190[0x23] = 0;
  local_190[0x24] = 0;
  local_190[0x25] = 0;
  local_190[0x26] = 0;
LAB_0011608c:
  puVar3 = (ulong *)FUN_00118f28();
  uVar15 = *puVar3;
  puVar3 = (ulong *)FUN_00118f34();
  uVar6 = *puVar3;
  uVar8 = 0;
LAB_001160d0:
  if (0x26 < uVar8) {
    pbVar5 = local_190;
LAB_0011637c:
    __strncpy_chk2(auStack_90,pbVar5,0x1f,0x20,0x27);
    local_71 = 0;
    FUN_00116a44(local_190,0x100,0x100,&UNK_0010b6fa,auStack_90);
    FUN_00116cd8();
    FUN_00116a44(local_190,0x100,0x100,&UNK_0010a85e,auStack_90);
    FUN_00116cd8();
    uVar4 = getpid();
    kill(uVar4,9);
    if (*(long *)(local_198 + 0x28) == local_70) {
                    /* WARNING: Subroutine does not return */
      _exit(1);
    }
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  if (uVar8 < uVar15) goto LAB_0011637c;
  if (uVar8 < uVar6) {
    pbVar5 = abStack_7ffffffe + 0x8169bfb8;
    goto LAB_0011637c;
  }
  uVar13 = uVar6 + uVar15;
  bVar1 = local_190[uVar8];
  iVar7 = (int)uVar8;
  uVar9 = (uint)bVar1;
  cVar2 = (char)uVar8;
  if (uVar8 < uVar13) {
    if (uVar15 == uVar6 + 6) {
LAB_001161fc:
      local_190[uVar8] = (cVar2 + 0x29U + bVar1 + (cVar2 + 0x29U & bVar1) * -2) - 0x1f;
LAB_00116214:
      uVar6 = uVar6 + 1;
LAB_00116218:
      uVar8 = uVar8 - 1;
      goto LAB_00116298;
    }
    if (uVar15 == uVar6 + 5) goto LAB_00116214;
    if (uVar15 == uVar6 + 4) goto LAB_00116218;
    if (uVar15 == uVar6 + 3) {
      uVar9 = (iVar7 + 0x31e53f72U + uVar9 + (iVar7 + 0x31e53f72U & uVar9) * -2) - 0x1e;
      goto LAB_0011626c;
    }
    if (uVar15 != uVar6 + 2) {
      if (uVar15 == uVar6 + 1) {
        uVar9 = (iVar7 + 0xa90a2426U + uVar9 + (iVar7 + 0xa90a2426U & uVar9) * -2) - 10;
        uVar13 = uVar15;
        goto LAB_00116288;
      }
      goto LAB_0011608c;
    }
    uVar9 = iVar7 + 0x6d77b1ccU + uVar9 + (iVar7 + 0x6d77b1ccU & uVar9) * -2 + 0x6c;
LAB_00116288:
    uVar11 = (ulong)~uVar9 | 0xffffffffffffff00;
  }
  else {
    uVar11 = uVar6 + 3;
    bVar12 = (cVar2 + 0xbfU + bVar1 + (cVar2 + 0xbfU & bVar1) * -2) - 0x39;
    uVar10 = (uint)bVar1;
    if (uVar11 <= uVar15) {
      if (uVar15 != uVar11) {
        if (uVar15 != uVar6 + 5) {
          if (uVar15 == uVar6 + 4) goto LAB_00116218;
          if (uVar15 == uVar6 + 9) goto LAB_001161fc;
          goto LAB_00116174;
        }
        uVar9 = (iVar7 + 0xbf96f432U + (uint)bVar1 + (iVar7 + 0xbf96f432U & (uint)bVar1) * -2) -
                0x5e;
        goto LAB_0011626c;
      }
      uVar9 = iVar7 + 0x840481d8U + uVar10 + (iVar7 + 0x840481d8U & uVar10) * -2 + 0x18;
      goto LAB_00116288;
    }
    bVar12 = (cVar2 + 0x2dU + bVar1 + (cVar2 + 0x2dU & bVar1) * -2) - 0x3b;
LAB_00116174:
    if (uVar13 != 6) {
      if (uVar15 == uVar6 + 1) goto LAB_001161fc;
      if (uVar15 == uVar6 + 2) goto LAB_00116218;
      if (uVar15 == uVar11) {
        uVar9 = (iVar7 + 0xb9f3c02fU + uVar9 + (iVar7 + 0xb9f3c02fU & uVar9) * -2) - 0x49;
LAB_0011626c:
        local_190[uVar8] = cVar2 + 0x83U + bVar1 + (cVar2 + 0x83U & bVar1) * -2 + (char)uVar9 + 0x6b
        ;
        goto LAB_00116288;
      }
      if (uVar15 == uVar6 + 5) {
        uVar9 = iVar7 + 0xf5863289U + uVar9 + (iVar7 + 0xf5863289U & uVar9) * -2 + 0x41;
        goto LAB_00116288;
      }
      if (8 < uVar15) {
        uVar9 = (uVar9 + iVar7 + 0xcc769156U + uVar10 + (iVar7 + 0xcc769156U & uVar10) * -2) - 0x5a;
        goto LAB_0011626c;
      }
      if (uVar15 == uVar6 + 6 || 0xf < uVar6) goto LAB_001161fc;
      local_190[uVar8] = bVar12;
      goto LAB_00116298;
    }
    uVar13 = ~uVar6;
    uVar6 = uVar6 + 1;
    bVar12 = ((cVar2 - 0x23U) + bVar1 + (cVar2 - 0x23U & bVar1) * -2) - 0xb;
    local_190[uVar8] = bVar12;
    lVar14 = (uVar8 + uVar13) - (ulong)bVar12;
    bVar12 = (char)lVar14 + 10;
    uVar13 = uVar15 + 1;
    local_190[lVar14] = bVar12 + bVar1 + (bVar12 & bVar1) * -2 + 0xba;
    uVar11 = (ulong)local_190[(lVar14 - uVar15) + -2];
    uVar8 = (lVar14 - uVar15) + -2 + uVar6;
  }
  uVar8 = uVar8 + uVar11;
  uVar15 = uVar13;
LAB_00116298:
  uVar8 = uVar8 + 1;
  goto LAB_001160d0;
}



/* ------------------------------------------------------------
 * 00116400  FUN_00116400
 * undefined FUN_00116400()
 * ------------------------------------------------------------ */

ulong FUN_00116400(undefined8 param_1,undefined8 param_2)

{
  uint uVar1;
  long lVar2;
  undefined1 in_ZR;
  char cVar3;
  ulong uVar4;
  long lVar5;
  ulong uVar6;
  ulong *puVar7;
  byte *pbVar8;
  long extraout_x8;
  long extraout_x8_00;
  code *extraout_x8_01;
  ulong extraout_x8_02;
  ulong extraout_x8_03;
  ulong extraout_x8_04;
  ulong extraout_x8_05;
  ulong extraout_x8_06;
  long extraout_x8_07;
  long extraout_x8_08;
  long extraout_x8_09;
  long extraout_x8_10;
  code *extraout_x8_11;
  long extraout_x8_12;
  long extraout_x8_13;
  ulong uVar9;
  ulong extraout_x9;
  ulong extraout_x9_00;
  ulong extraout_x9_01;
  ulong extraout_x9_02;
  ulong extraout_x9_03;
  long extraout_x9_04;
  char extraout_w10;
  uint extraout_w10_00;
  int extraout_w10_01;
  uint extraout_w10_02;
  int extraout_w10_03;
  int iVar10;
  int extraout_w10_04;
  ulong extraout_x11;
  ulong extraout_x11_00;
  ulong extraout_x11_01;
  ulong extraout_x11_02;
  ulong uVar11;
  char extraout_w12;
  char extraout_w12_00;
  int extraout_w12_01;
  int extraout_w12_02;
  uint uVar12;
  int extraout_w12_03;
  ulong uVar13;
  ulong extraout_x12;
  byte bVar14;
  long *unaff_x19;
  long unaff_x22;
  undefined1 auVar15 [16];
  byte abStack_7ffffffe [2147483486];
  byte local_a0 [64];
  
  lVar2 = tpidr_el0;
  uVar4 = FUN_00116c98(*(undefined8 *)(lVar2 + 0x28),param_1,&UNK_0010a4e4);
  if (uVar4 == 0) goto LAB_00116498;
  FUN_00116c20(*unaff_x19);
  auVar15 = FUN_00116c54();
  if (!(bool)in_ZR) goto LAB_00116490;
  lVar5 = FUN_00116c70(*(undefined8 *)(extraout_x8 + 0x388),auVar15._0_8_,auVar15._8_8_,
                       &UNK_0010afa0,&UNK_0010b52a);
  if (lVar5 == 0) goto LAB_00116494;
  cVar3 = FUN_00116c0c();
  in_ZR = cVar3 == '\0';
  if ((bool)in_ZR) {
    FUN_00116c60();
    FUN_0011690c();
    uVar6 = FUN_00116bf8();
    in_ZR = (uVar6 & 0xff) == 0;
    if (!(bool)in_ZR) goto LAB_00116490;
    if (uVar4 == 0) goto LAB_00116498;
    lVar5 = FUN_00116c2c(*unaff_x19,uVar6,&UNK_0010a921);
    if (lVar5 != 0) {
      FUN_00116c0c();
      auVar15 = FUN_00116c54();
      if ((bool)in_ZR) {
        lVar5 = FUN_00116ce4(*(undefined8 *)(extraout_x8_00 + 0x108),auVar15._0_8_,auVar15._8_8_,
                             &UNK_0010b0cd,&UNK_0010afb3);
        if (lVar5 == 0) goto LAB_00116494;
        cVar3 = FUN_00116c0c();
        in_ZR = 0;
        if (cVar3 == '\0') {
          FUN_00116c60();
          FUN_001169a8();
          uVar6 = FUN_00116bf8();
          in_ZR = (uVar6 & 0xff) == 0;
          if ((bool)in_ZR) {
            if (uVar4 == 0) goto LAB_00116498;
            lVar5 = FUN_00116c2c(*unaff_x19,uVar6,&UNK_0010a4ff);
            if (lVar5 == 0) goto LAB_00116494;
            FUN_00116c0c();
            FUN_00116c54();
            if ((bool)in_ZR) {
              FUN_00116cac();
              lVar5 = (*extraout_x8_01)();
              if (lVar5 != 0) {
                cVar3 = FUN_00116c0c();
                in_ZR = 0;
                if (cVar3 == '\0') {
                  local_a0[0x11] = 0;
                  local_a0[0x12] = 0;
                  local_a0[0x13] = 0;
                  local_a0[0x14] = 0;
                  local_a0[0x15] = 0;
                  local_a0[0x16] = 0;
                  local_a0[0x17] = 0;
                  local_a0[0x18] = 0;
                  local_a0[0x21] = 0;
                  local_a0[0x22] = 0;
                  local_a0[0x23] = 0;
                  local_a0[0x24] = 0;
                  local_a0[0x25] = 0;
                  local_a0[0x26] = 0;
                  local_a0[0x27] = 0;
                  local_a0[0x28] = 0;
                  local_a0[0x10] = 0x26;
                  local_a0[8] = 0xfd;
                  local_a0[9] = 0xaf;
                  local_a0[10] = 0xf7;
                  local_a0[0xb] = 0xed;
                  local_a0[0xc] = 0xf3;
                  local_a0[0xd] = 0x8e;
                  local_a0[0xe] = 0x92;
                  local_a0[0xf] = 0x88;
                  local_a0[0] = 0xfb;
                  local_a0[1] = 0xe0;
                  local_a0[2] = 0xe7;
                  local_a0[3] = 0xa5;
                  local_a0[4] = 0xe4;
                  local_a0[5] = 0xf6;
                  local_a0[6] = 0xea;
                  local_a0[7] = 0xf5;
                  local_a0[0x19] = 0;
                  local_a0[0x1a] = 0;
                  local_a0[0x1b] = 0;
                  local_a0[0x1c] = 0;
                  local_a0[0x1d] = 0;
                  local_a0[0x1e] = 0;
                  local_a0[0x1f] = 0;
                  local_a0[0x20] = 0;
                  local_a0[0x29] = 0;
                  local_a0[0x2a] = 0;
LAB_001165b4:
                  puVar7 = (ulong *)FUN_00118f28();
                  uVar6 = *puVar7;
                  puVar7 = (ulong *)FUN_00118f34();
                  uVar9 = *puVar7;
                  uVar4 = 0;
                  do {
                    if (0x2a < uVar4) {
                      pbVar8 = local_a0;
LAB_001167ec:
                      FUN_00116c8c(puVar7,pbVar8);
                      (**(code **)(extraout_x8_08 + 0x538))();
                      FUN_00116c60();
                      lVar5 = FUN_001169a8();
                      (**(code **)(*unaff_x19 + 0xb8))();
                      uVar6 = FUN_00116c20(*unaff_x19);
                      in_ZR = (uVar6 & 0xff) == 0;
                      if (!(bool)in_ZR) break;
                      uVar4 = 0;
                      if (lVar5 == 0) goto LAB_00116498;
                      lVar5 = FUN_00116c2c(*unaff_x19,uVar6,&UNK_00109f90);
                      if (lVar5 == 0) goto LAB_0011683c;
                      FUN_00116c0c();
                      auVar15 = FUN_00116c54();
                      if (!(bool)in_ZR) break;
                      lVar5 = FUN_00116ce4(*(undefined8 *)(extraout_x8_09 + 0x2f0),auVar15._0_8_,
                                           auVar15._8_8_,&UNK_0010b546,&UNK_00109faf);
                      if (lVar5 == 0) goto LAB_0011683c;
                      FUN_00116c0c();
                      FUN_00116c54();
                      if (!(bool)in_ZR) break;
                      FUN_00116c60(*(undefined8 *)(extraout_x8_10 + 0x2f8));
                      (*extraout_x8_11)();
                      cVar3 = FUN_00116c0c();
                      in_ZR = cVar3 == '\0';
                      if (!(bool)in_ZR) break;
                      if (unaff_x22 == 0) goto LAB_0011683c;
                      FUN_00116c8c();
                      lVar5 = (**(code **)(extraout_x8_12 + 0x548))();
                      if (lVar5 == 0) goto LAB_0011683c;
                      uVar6 = strlen();
                      uVar4 = (ulong)(uVar6 < 0x20);
                      in_ZR = uVar6 == 0x1f;
                      if (uVar6 < 0x20) {
                        memcpy(param_2,lVar5,uVar6 + 1);
                      }
                      FUN_00116c8c();
                      (**(code **)(extraout_x8_13 + 0x550))();
                      goto LAB_00116498;
                    }
                    if (uVar4 < uVar6) {
                      pbVar8 = abStack_7ffffffe + 0x80669f87;
                      goto LAB_001167ec;
                    }
                    if (uVar4 < uVar9) {
                      pbVar8 = abStack_7ffffffe + 0x8149cdd4;
                      goto LAB_001167ec;
                    }
                    uVar12 = (uint)local_a0[uVar4];
                    if (uVar4 < uVar9 + uVar6) {
                      if (uVar6 == uVar9 + 5) {
                        uVar13 = uVar9;
                        goto LAB_00116700;
                      }
                      if (uVar6 == uVar9 + 0x28) {
                        puVar7 = (ulong *)FUN_00116c44();
                        uVar12 = extraout_w12_01 - 0x22;
                        uVar4 = extraout_x8_03;
                        uVar9 = extraout_x9_00;
                        uVar11 = extraout_x11_00;
                        iVar10 = extraout_w10_01;
                        goto LAB_0011666c;
                      }
                      if (uVar6 == uVar9 + 1) {
                        puVar7 = (ulong *)FUN_00116cc8();
                        uVar12 = extraout_w12_03 + extraout_w10_04 * -2 + 0x4a;
                        uVar4 = extraout_x8_06;
                        uVar9 = extraout_x9_03;
                        uVar11 = uVar6;
                        goto LAB_00116688;
                      }
                      if (uVar6 != uVar9 + 9) goto LAB_001165b4;
LAB_00116758:
                      bVar14 = (char)uVar4 + 3;
                      bVar14 = (bVar14 + (byte)uVar12 + (bVar14 & (byte)uVar12) * -2) - 0x15;
                      local_a0[uVar4] = bVar14;
                      lVar5 = ((uVar4 + ~uVar9) - (ulong)bVar14) - uVar6;
                      uVar6 = uVar6 + 1;
                      puVar7 = (ulong *)FUN_00116cfc(lVar5);
                      local_a0[extraout_x9_04] = extraout_w10 + 6;
                      uVar4 = extraout_x8_07 + extraout_x12 + (ulong)local_a0[extraout_x8_07];
                      uVar9 = extraout_x12;
LAB_00116704:
                    }
                    else {
                      if (uVar6 < uVar9 + 0x28) {
                        puVar7 = (ulong *)FUN_00116c44();
                        bVar14 = extraout_w12 + 0x1b;
                        uVar4 = extraout_x8_02;
                        uVar9 = extraout_x9;
                        uVar11 = extraout_x11;
                        uVar12 = extraout_w10_00;
                      }
                      else {
                        puVar7 = (ulong *)FUN_00116c44();
                        bVar14 = extraout_w12_00 - 0x27;
                        uVar4 = extraout_x8_04;
                        uVar9 = extraout_x9_01;
                        uVar11 = extraout_x11_01;
                        uVar12 = extraout_w10_02;
                      }
                      if (uVar6 <= uVar9 + 8) {
                        uVar13 = uVar9 + 1;
                        if (uVar6 == uVar13) {
                          bVar14 = (char)uVar4 + 0x37;
                          local_a0[uVar4] =
                               bVar14 + (byte)uVar12 + (bVar14 & (byte)uVar12) * -2 + 0x7f;
                        }
                        else if (uVar6 != uVar9 + 2) {
                          if (uVar6 == uVar9 + 3) {
                            uVar1 = (int)uVar4 + 0xdf2b12d7;
                            uVar12 = uVar1 + uVar12 + (uVar1 & uVar12) * -2 + 0x1f;
                            goto LAB_00116688;
                          }
                          if (uVar6 == uVar9 + 7) goto LAB_00116758;
                          if (1 < uVar6) goto LAB_0011665c;
                          local_a0[uVar4] = bVar14;
                          goto LAB_00116708;
                        }
LAB_00116700:
                        uVar4 = uVar4 - 1;
                        uVar9 = uVar13;
                        goto LAB_00116704;
                      }
LAB_0011665c:
                      puVar7 = (ulong *)FUN_00116c44();
                      uVar12 = (extraout_w10_03 + extraout_w12_02) - 0x66;
                      uVar4 = extraout_x8_05;
                      uVar9 = extraout_x9_02;
                      uVar11 = extraout_x11_02;
                      iVar10 = extraout_w10_03;
LAB_0011666c:
                      bVar14 = (char)uVar4 + 0x9d;
                      local_a0[uVar4] =
                           bVar14 + (byte)iVar10 + (bVar14 & (byte)iVar10) * -2 + (char)uVar12 +
                           0xb5;
LAB_00116688:
                      uVar4 = uVar4 + ((ulong)~uVar12 | 0xffffffffffffff00);
                      uVar6 = uVar11;
                    }
LAB_00116708:
                    uVar4 = uVar4 + 1;
                  } while( true );
                }
                FUN_00116c38();
              }
LAB_0011683c:
              uVar4 = 0;
              goto LAB_00116498;
            }
          }
        }
      }
      goto LAB_00116490;
    }
  }
  else {
LAB_00116490:
    FUN_00116c38();
  }
LAB_00116494:
  uVar4 = 0;
LAB_00116498:
  FUN_00116cf0(*(undefined8 *)(lVar2 + 0x28));
  if ((bool)in_ZR) {
    return uVar4 & 0xffffffff;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}



/* ------------------------------------------------------------
 * 0011690c  FUN_0011690c
 * undefined FUN_0011690c()
 * ------------------------------------------------------------ */

void FUN_0011690c(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  long lVar2;
  undefined1 auStack_a0 [8];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = auStack_a0;
  lVar1 = tpidr_el0;
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffd8;
  local_98 = param_4;
  uStack_90 = param_5;
  local_88 = param_6;
  uStack_80 = param_7;
  local_78 = param_8;
  local_70 = (undefined1 *)register0x00000008;
  (**(code **)(*param_1 + 0x398))();
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* ------------------------------------------------------------
 * 001169a8  FUN_001169a8
 * undefined FUN_001169a8()
 * ------------------------------------------------------------ */

void FUN_001169a8(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  long lVar2;
  undefined1 auStack_a0 [8];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = auStack_a0;
  lVar1 = tpidr_el0;
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffd8;
  local_98 = param_4;
  uStack_90 = param_5;
  local_88 = param_6;
  uStack_80 = param_7;
  local_78 = param_8;
  local_70 = (undefined1 *)register0x00000008;
  (**(code **)(*param_1 + 0x118))();
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* ------------------------------------------------------------
 * 00116a44  FUN_00116a44
 * undefined FUN_00116a44()
 * ------------------------------------------------------------ */

void FUN_00116a44(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8,
                 undefined8 param_9)

{
  long lVar1;
  undefined1 in_ZR;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  lVar1 = tpidr_el0;
  ppuStack_68 = &local_70;
  puStack_60 = &local_90;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = param_6;
  uStack_88 = param_7;
  local_80 = param_8;
  uStack_78 = param_9;
  local_70 = (undefined1 *)register0x00000008;
  __vsnprintf_chk(param_2,param_4,0,param_3,param_5,&local_70,param_8,param_9,param_1);
  FUN_00116cf0(*(undefined8 *)(lVar1 + 0x28));
  if ((bool)in_ZR) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}



/* ------------------------------------------------------------
 * 00116ae4  FUN_00116ae4
 * undefined FUN_00116ae4()
 * ------------------------------------------------------------ */

void FUN_00116ae4(undefined8 param_1,int param_2)

{
  long lVar1;
  undefined1 uVar2;
  int iVar3;
  long lVar4;
  long lVar5;
  undefined1 auStack_2c8 [16];
  uint local_2b8;
  undefined1 auStack_248 [512];
  undefined8 local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(undefined8 *)(lVar1 + 0x28);
  uVar2 = param_2 == 0x20;
  if ((param_2 < 0x21) && (iVar3 = lstat(param_1,auStack_2c8), iVar3 == 0)) {
    uVar2 = (local_2b8 & 0xf000) == 0x4000;
    if ((bool)uVar2) {
      lVar4 = opendir(param_1);
      if (lVar4 != 0) {
LAB_00116b4c:
        lVar5 = readdir(lVar4);
        if (lVar5 != 0) {
          if (*(char *)(lVar5 + 0x13) == '.') goto code_r0x00116b68;
          goto LAB_00116b80;
        }
        closedir(lVar4);
      }
      rmdir(param_1);
    }
    else {
      unlink(param_1);
    }
  }
  FUN_00116cf0(*(undefined8 *)(lVar1 + 0x28));
  if (!(bool)uVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
code_r0x00116b68:
  uVar2 = 1;
  if ((*(char *)(lVar5 + 0x14) != '\0') &&
     ((*(char *)(lVar5 + 0x14) != '.' || (uVar2 = 1, *(char *)(lVar5 + 0x15) != '\0')))) {
LAB_00116b80:
    iVar3 = FUN_00116a44(auStack_248,0x200,0x200,&UNK_0010a1fa,param_1);
    uVar2 = iVar3 - 1U == 0x1fe;
    if (iVar3 - 1U < 0x1ff) {
      FUN_00116ae4(auStack_248,param_2 + 1);
    }
  }
  goto LAB_00116b4c;
}



/* ------------------------------------------------------------
 * 00116bf8  FUN_00116bf8
 * undefined FUN_00116bf8()
 * ------------------------------------------------------------ */

void FUN_00116bf8(void)

{
  long *unaff_x19;
  
                    /* WARNING: Could not recover jumptable at 0x00116c08. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*unaff_x19 + 0x720))();
  return;
}



/* ------------------------------------------------------------
 * 00116c0c  FUN_00116c0c
 * undefined FUN_00116c0c()
 * ------------------------------------------------------------ */

void FUN_00116c0c(void)

{
  long *unaff_x19;
  
                    /* WARNING: Could not recover jumptable at 0x00116c1c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*unaff_x19 + 0x720))();
  return;
}



/* ------------------------------------------------------------
 * 00116c20  FUN_00116c20
 * undefined FUN_00116c20()
 * ------------------------------------------------------------ */

void FUN_00116c20(long param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00116c28. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_1 + 0x720))();
  return;
}



/* ------------------------------------------------------------
 * 00116c2c  FUN_00116c2c
 * undefined FUN_00116c2c()
 * ------------------------------------------------------------ */

void FUN_00116c2c(long param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00116c34. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_1 + 0x30))();
  return;
}



/* ------------------------------------------------------------
 * 00116c38  FUN_00116c38
 * undefined FUN_00116c38()
 * ------------------------------------------------------------ */

void FUN_00116c38(long param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00116c40. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_1 + 0x88))();
  return;
}



/* ------------------------------------------------------------
 * 00116c44  FUN_00116c44
 * undefined FUN_00116c44()
 * ------------------------------------------------------------ */

void FUN_00116c44(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116c54  FUN_00116c54
 * undefined FUN_00116c54()
 * ------------------------------------------------------------ */

void FUN_00116c54(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116c60  FUN_00116c60
 * undefined FUN_00116c60()
 * ------------------------------------------------------------ */

void FUN_00116c60(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116c70  FUN_00116c70
 * undefined FUN_00116c70()
 * ------------------------------------------------------------ */

void FUN_00116c70(code *UNRECOVERED_JUMPTABLE)

{
                    /* WARNING: Could not recover jumptable at 0x00116c78. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}



/* ------------------------------------------------------------
 * 00116c7c  FUN_00116c7c
 * undefined FUN_00116c7c()
 * ------------------------------------------------------------ */

void FUN_00116c7c(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116c8c  FUN_00116c8c
 * undefined FUN_00116c8c()
 * ------------------------------------------------------------ */

void FUN_00116c8c(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116c98  FUN_00116c98
 * undefined FUN_00116c98()
 * ------------------------------------------------------------ */

void FUN_00116c98(undefined8 param_1,long *param_2)

{
  long unaff_x29;
  
  *(undefined8 *)(unaff_x29 + -8) = param_1;
                    /* WARNING: Could not recover jumptable at 0x00116ca8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_2 + 0x30))();
  return;
}



/* ------------------------------------------------------------
 * 00116cac  FUN_00116cac
 * undefined FUN_00116cac()
 * ------------------------------------------------------------ */

void FUN_00116cac(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116cc8  FUN_00116cc8
 * undefined FUN_00116cc8()
 * ------------------------------------------------------------ */

void FUN_00116cc8(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116cd8  FUN_00116cd8
 * undefined FUN_00116cd8()
 * ------------------------------------------------------------ */

void FUN_00116cd8(void)

{
  undefined1 uStack0000000000000020;
  
  FUN_00116ae4(&uStack0000000000000020,0);
  return;
}



/* ------------------------------------------------------------
 * 00116ce4  FUN_00116ce4
 * undefined FUN_00116ce4()
 * ------------------------------------------------------------ */

void FUN_00116ce4(code *UNRECOVERED_JUMPTABLE)

{
                    /* WARNING: Could not recover jumptable at 0x00116cec. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}



/* ------------------------------------------------------------
 * 00116cf0  FUN_00116cf0
 * undefined FUN_00116cf0()
 * ------------------------------------------------------------ */

void FUN_00116cf0(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116cfc  FUN_00116cfc
 * undefined FUN_00116cfc()
 * ------------------------------------------------------------ */

void FUN_00116cfc(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116d14  FUN_00116d14
 * undefined FUN_00116d14()
 * ------------------------------------------------------------ */

void FUN_00116d14(long *param_1,undefined8 param_2,undefined4 param_3)

{
  undefined8 uVar1;
  
  uRam0000000000145308 = param_3;
  uVar1 = (**(code **)(*param_1 + 0x30))(param_1,&UNK_0010af4e);
  uRam0000000000145310 = (**(code **)(*param_1 + 0xa8))(param_1,uVar1);
  uRam0000000000145318 =
       FUN_00116f64(*param_1,uRam0000000000145310,uRam0000000000145310,&UNK_0010b80e,&UNK_0010b115);
  uRam0000000000145320 =
       (**(code **)(*param_1 + 0x388))(param_1,uRam0000000000145310,&UNK_0010b81c,&UNK_0010a13b);
  uRam0000000000145328 =
       (**(code **)(*param_1 + 0x388))(param_1,uRam0000000000145310,&UNK_0010b81c,&UNK_0010aa97);
  uRam0000000000145330 =
       FUN_00116f64(*param_1,uRam0000000000145328,uRam0000000000145310,&UNK_0010a86e,&UNK_0010a09a);
  return;
}



/* ------------------------------------------------------------
 * 00116e00  FUN_00116e00
 * undefined FUN_00116e00()
 * ------------------------------------------------------------ */

void FUN_00116e00(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  uVar1 = (**(code **)(*param_1 + 0x548))(param_1,param_3,0);
  uVar2 = (**(code **)(*param_1 + 0x548))(param_1,param_4,0);
  FUN_00116f74(uVar1,uVar2);
  return;
}



/* ------------------------------------------------------------
 * 00116e70  FUN_00116e70
 * undefined FUN_00116e70()
 * ------------------------------------------------------------ */

uint FUN_00116e70(long *param_1,undefined8 param_2,undefined8 param_3,undefined4 param_4)

{
  uint uVar1;
  long lVar2;
  
  lVar2 = (**(code **)(*param_1 + 0x30))();
  uVar1 = 0;
  if (lVar2 != 0) {
    uVar1 = (**(code **)(*param_1 + 0x6b8))(param_1,lVar2,param_3,param_4);
    uVar1 = ~uVar1 >> 0x1f;
  }
  return uVar1;
}



/* ------------------------------------------------------------
 * 00116ed0  FUN_00116ed0
 * undefined FUN_00116ed0()
 * ------------------------------------------------------------ */

void FUN_00116ed0(undefined8 param_1)

{
  FUN_00116e70(param_1,&UNK_0010af4e,&PTR_s_disableHiddenApi_00145210,6);
  return;
}



/* ------------------------------------------------------------
 * 00116ee8  FUN_00116ee8
 * undefined FUN_00116ee8()
 * ------------------------------------------------------------ */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_00116ee8(long *param_1)

{
  long lVar1;
  undefined1 in_ZR;
  int iVar2;
  undefined8 uVar3;
  undefined8 local_30;
  undefined8 local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(undefined8 *)(lVar1 + 0x28);
  _DAT_00145300 = param_1;
  iVar2 = (**(code **)(*param_1 + 0x30))(param_1,&local_30,0x10006);
  if (iVar2 == 0) {
    uVar3 = FUN_00116ed0(local_30);
  }
  else {
    uVar3 = 0;
  }
  FUN_00116f54(uVar3);
  if ((bool)in_ZR) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}



/* ------------------------------------------------------------
 * 00116f54  FUN_00116f54
 * undefined FUN_00116f54()
 * ------------------------------------------------------------ */

void FUN_00116f54(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00116f64  FUN_00116f64
 * undefined FUN_00116f64()
 * ------------------------------------------------------------ */

void FUN_00116f64(long param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00116f6c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_1 + 0x388))();
  return;
}



/* ------------------------------------------------------------
 * 00116f74  FUN_00116f74
 * undefined FUN_00116f74()
 * ------------------------------------------------------------ */

void FUN_00116f74(undefined8 param_1,undefined8 param_2)

{
  long lVar1;
  undefined8 local_38;
  undefined8 uStack_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_38 = param_1;
  uStack_30 = param_2;
  FUN_00116fc8(0x145340,&local_38);
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* ------------------------------------------------------------
 * 00116fc8  FUN_00116fc8
 * undefined FUN_00116fc8()
 * ------------------------------------------------------------ */

void FUN_00116fc8(long *param_1,undefined8 param_2)

{
  long *plVar1;
  long lVar2;
  long lVar3;
  
  plVar1 = (long *)FUN_001170cc(param_1,0,0,param_2);
  lVar2 = *param_1;
  lVar3 = param_1[2];
  plVar1[1] = (long)param_1;
  *plVar1 = lVar2;
  *(long **)(lVar2 + 8) = plVar1;
  *param_1 = (long)plVar1;
  param_1[2] = lVar3 + 1;
  return;
}



/* ------------------------------------------------------------
 * 00117014  FUN_00117014
 * undefined FUN_00117014()
 * ------------------------------------------------------------ */

void FUN_00117014(long *param_1)

{
  undefined8 uVar1;
  
  uVar1 = (**(code **)(*param_1 + 0x30))(param_1,&UNK_0010afe3);
  uRam0000000000145338 = (**(code **)(*param_1 + 0x108))(param_1,uVar1,&UNK_0010aff0,&UNK_0010a09f);
  return;
}



/* ------------------------------------------------------------
 * 001170cc  FUN_001170cc
 * undefined FUN_001170cc()
 * ------------------------------------------------------------ */

undefined8 *
FUN_001170cc(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 *param_4)

{
  long lVar1;
  undefined8 *puVar2;
  undefined8 uVar3;
  undefined1 auStack_50 [16];
  undefined8 *local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  FUN_00117150(auStack_50,param_2,1);
  puVar2 = local_40;
  *local_40 = param_2;
  local_40[1] = param_3;
  uVar3 = *param_4;
  local_40[3] = param_4[1];
  local_40[2] = uVar3;
  local_40 = (undefined8 *)0x0;
  FUN_001171cc(auStack_50);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return puVar2;
}



/* ------------------------------------------------------------
 * 00117150  FUN_00117150
 * undefined FUN_00117150()
 * ------------------------------------------------------------ */

void FUN_00117150(long param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  *(undefined8 *)(param_1 + 8) = param_3;
  uVar1 = FUN_0011717c(param_1,param_3);
  *(undefined8 *)(param_1 + 0x10) = uVar1;
  return;
}



/* ------------------------------------------------------------
 * 0011717c  FUN_0011717c
 * undefined FUN_0011717c()
 * ------------------------------------------------------------ */

void FUN_0011717c(undefined8 param_1,ulong param_2)

{
  undefined8 uVar1;
  long lVar2;
  
  if (param_2 >> 0x3b == 0) {
    FUN_001396e0(param_2 << 5);
    return;
  }
  FUN_00117198();
  uVar1 = FUN_001342c4(8);
  FUN_00119d24();
  lVar2 = FUN_001344ac(uVar1,&PTR_PTR_0013dcc8,FUN_00119cc4);
  if (*(long *)(lVar2 + 0x10) == 0) {
    return;
  }
  free(*(long *)(lVar2 + 0x10),*(long *)(lVar2 + 8) << 5);
  return;
}



/* ------------------------------------------------------------
 * 00117198  FUN_00117198
 * undefined FUN_00117198()
 * ------------------------------------------------------------ */

void FUN_00117198(void)

{
  undefined8 uVar1;
  long lVar2;
  
  uVar1 = FUN_001342c4(8);
  FUN_00119d24();
  lVar2 = FUN_001344ac(uVar1,&PTR_PTR_0013dcc8,FUN_00119cc4);
  if (*(long *)(lVar2 + 0x10) == 0) {
    return;
  }
  free(*(long *)(lVar2 + 0x10),*(long *)(lVar2 + 8) << 5);
  return;
}



/* ------------------------------------------------------------
 * 001171cc  FUN_001171cc
 * undefined FUN_001171cc()
 * ------------------------------------------------------------ */

void FUN_001171cc(long param_1)

{
  if (*(long *)(param_1 + 0x10) == 0) {
    return;
  }
  free(*(long *)(param_1 + 0x10),*(long *)(param_1 + 8) << 5);
  return;
}



/* ------------------------------------------------------------
 * 001171e8  _INIT_2
 * undefined _INIT_2()
 * ------------------------------------------------------------ */

void _INIT_2(void)

{
  uRam0000000000145340 = 0x145340;
  uRam0000000000145348 = 0x145340;
  uRam0000000000145350 = 0;
  __cxa_atexit(&UNK_00116f70,0x145340,&PTR_LOOP_0013dc40);
  return;
}



/* ------------------------------------------------------------
 * 001173f0  FUN_001173f0
 * undefined FUN_001173f0()
 * ------------------------------------------------------------ */

void FUN_001173f0(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  undefined4 uVar1;
  undefined4 uVar2;
  
  uVar1 = FUN_0011744c(param_2,param_3);
  uVar2 = FUN_00117470(param_2,param_3);
  FUN_00117ea4(param_1,param_2,param_3,uVar1,uVar2);
  return;
}



/* ------------------------------------------------------------
 * 0011744c  FUN_0011744c
 * undefined FUN_0011744c()
 * ------------------------------------------------------------ */

int FUN_0011744c(byte *param_1,long param_2)

{
  int iVar1;
  
  iVar1 = 0x1505;
  for (; param_2 != 0; param_2 = param_2 + -1) {
    iVar1 = iVar1 * 0x21 + (uint)*param_1;
    param_1 = param_1 + 1;
  }
  return iVar1;
}



/* ------------------------------------------------------------
 * 00117470  FUN_00117470
 * undefined FUN_00117470()
 * ------------------------------------------------------------ */

uint FUN_00117470(byte *param_1,long param_2)

{
  uint uVar1;
  
  uVar1 = 0;
  for (; param_2 != 0; param_2 = param_2 + -1) {
    uVar1 = (uint)*param_1 + uVar1 * 0x10;
    uVar1 = uVar1 & 0xfffffff ^ (uVar1 >> 0x1c) << 4;
    param_1 = param_1 + 1;
  }
  return uVar1;
}



/* ------------------------------------------------------------
 * 001179b4  FUN_001179b4
 * undefined FUN_001179b4()
 * ------------------------------------------------------------ */

undefined8 FUN_001179b4(long param_1,undefined8 param_2,undefined8 param_3,uint param_4)

{
  uint uVar1;
  uint uVar2;
  undefined8 uVar3;
  long lVar4;
  uint *puVar5;
  ulong uVar6;
  
  uVar1 = *(uint *)(param_1 + 0xa8);
  if (uVar1 == 0) {
    return 0;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = param_4 / uVar1;
  }
  lVar4 = *(long *)(param_1 + 0x70);
  puVar5 = (uint *)(*(long *)(param_1 + 0xb0) + (ulong)(param_4 - uVar2 * uVar1) * 4);
  while( true ) {
    uVar1 = *puVar5;
    if (uVar1 == 0) {
      return 0;
    }
    puVar5 = (uint *)(*(long *)(param_1 + 0x68) + (ulong)uVar1 * 0x18);
    uVar6 = (ulong)*puVar5;
    uVar3 = strlen(lVar4 + uVar6);
    uVar6 = FUN_00117a68(param_2,param_3,lVar4 + uVar6,uVar3);
    if ((uVar6 & 1) != 0) break;
    puVar5 = (uint *)(*(long *)(param_1 + 0xb8) + (ulong)uVar1 * 4);
  }
  return *(undefined8 *)(puVar5 + 2);
}



/* ------------------------------------------------------------
 * 00117a68  FUN_00117a68
 * undefined FUN_00117a68()
 * ------------------------------------------------------------ */

void FUN_00117a68(undefined8 param_1,long param_2,undefined8 param_3,long param_4)

{
  long lVar1;
  bool bVar2;
  int iVar3;
  undefined8 local_38;
  long lStack_30;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  local_38 = param_1;
  lStack_30 = param_2;
  if (param_2 == param_4) {
    iVar3 = FUN_00117fd4(&local_38,param_3,param_4);
    bVar2 = iVar3 == 0;
  }
  else {
    bVar2 = false;
  }
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(bVar2);
  }
  return;
}



/* ------------------------------------------------------------
 * 00117ad4  FUN_00117ad4
 * undefined FUN_00117ad4()
 * ------------------------------------------------------------ */

void FUN_00117ad4(undefined8 *param_1,undefined8 param_2)

{
  undefined8 uVar1;
  
  *param_1 = param_2;
  uVar1 = strlen(param_2);
  param_1[1] = uVar1;
  return;
}



/* ------------------------------------------------------------
 * 00117b00  FUN_00117b00
 * undefined FUN_00117b00()
 * ------------------------------------------------------------ */

undefined8 FUN_00117b00(long param_1,undefined8 param_2,undefined8 param_3,ulong param_4)

{
  uint uVar1;
  uint uVar2;
  undefined8 uVar3;
  long lVar4;
  uint uVar5;
  uint uVar6;
  uint uVar7;
  long lVar8;
  uint *puVar9;
  ulong uVar10;
  
  uVar5 = *(uint *)(param_1 + 0xc0);
  if (uVar5 == 0) {
    return 0;
  }
  uVar7 = *(uint *)(param_1 + 200);
  if (uVar7 != 0) {
    uVar6 = (uint)(param_4 >> 6) & 0x3ffffff;
    uVar2 = (uint)param_4;
    uVar1 = 0;
    if (uVar7 != 0) {
      uVar1 = uVar6 / uVar7;
    }
    if (((1L << ((ulong)(uVar2 >> (ulong)(*(uint *)(param_1 + 0xcc) & 0x1f)) & 0x3f) |
         1L << (param_4 & 0x3f)) &
        (*(ulong *)(*(long *)(param_1 + 0xd0) + (ulong)(uVar6 - uVar1 * uVar7) * 8) ^
        0xffffffffffffffff)) == 0) {
      uVar7 = 0;
      if (uVar5 != 0) {
        uVar7 = uVar2 / uVar5;
      }
      uVar5 = *(uint *)(*(long *)(param_1 + 0xd8) + (ulong)(uVar2 - uVar7 * uVar5) * 4);
      if (*(uint *)(param_1 + 0xc4) <= uVar5) {
        lVar8 = *(long *)(param_1 + 0x70);
        lVar4 = *(long *)(param_1 + 0xe0);
        do {
          uVar7 = *(uint *)(lVar4 + (ulong)uVar5 * 4);
          if ((uVar7 ^ uVar2) < 2) {
            puVar9 = (uint *)(*(long *)(param_1 + 0x68) + (ulong)uVar5 * 0x18);
            uVar10 = (ulong)*puVar9;
            uVar3 = strlen(lVar8 + uVar10);
            uVar10 = FUN_00117a68(param_2,param_3,lVar8 + uVar10,uVar3);
            if ((uVar10 & 1) != 0) {
              return *(undefined8 *)(puVar9 + 2);
            }
            lVar4 = *(long *)(param_1 + 0xe0);
            uVar7 = *(uint *)(lVar4 + (ulong)uVar5 * 4);
          }
          uVar5 = uVar5 + 1;
        } while ((uVar7 & 1) == 0);
      }
    }
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00117c1c  FUN_00117c1c
 * undefined FUN_00117c1c()
 * ------------------------------------------------------------ */

void FUN_00117c1c(long param_1,undefined8 param_2,undefined8 param_3)

{
  long lVar1;
  undefined1 in_ZR;
  long lVar2;
  undefined8 uVar3;
  long extraout_x8;
  uint extraout_w9;
  ulong uVar4;
  undefined1 local_58 [8];
  undefined1 local_50 [8];
  undefined8 local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(undefined8 *)(lVar1 + 0x28);
  local_48 = param_2;
  uStack_40 = param_3;
  if (*(long *)(param_1 + 0x100) == 0) {
    FUN_001182e0(param_1 + 0xe8,*(undefined8 *)(param_1 + 0x78));
    if ((*(long *)(param_1 + 0x60) != 0) && (*(long *)(param_1 + 0x88) != 0)) {
      lVar2 = 0;
      uVar4 = 0;
      while( true ) {
        in_ZR = uVar4 == *(ulong *)(param_1 + 0x78);
        if (*(ulong *)(param_1 + 0x78) <= uVar4) break;
        FUN_00118ef0(*(long *)(param_1 + 0x60) + lVar2);
        if ((extraout_w9 < 2) && (*(long *)(extraout_x8 + 0x10) != 0)) {
          FUN_00117d00(param_1 + 0xe8,local_50,local_58);
        }
        uVar4 = uVar4 + 1;
        lVar2 = lVar2 + 0x18;
      }
    }
  }
  lVar2 = FUN_00118de0(param_1 + 0xe8,&local_48);
  uVar3 = 0;
  if (lVar2 != 0) {
    uVar3 = *(undefined8 *)(*(long *)(lVar2 + 0x20) + 8);
  }
  FUN_00118f1c(*(undefined8 *)(lVar1 + 0x28),uVar3);
  if ((bool)in_ZR) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}



/* ------------------------------------------------------------
 * 00117d00  FUN_00117d00
 * undefined FUN_00117d00()
 * ------------------------------------------------------------ */

void FUN_00117d00(void)

{
  FUN_0011851c();
  return;
}



/* ------------------------------------------------------------
 * 00117d18  FUN_00117d18
 * undefined FUN_00117d18()
 * ------------------------------------------------------------ */

void FUN_00117d18(long param_1,undefined8 param_2,undefined8 param_3)

{
  long lVar1;
  undefined1 in_ZR;
  long lVar2;
  undefined8 uVar3;
  long extraout_x8;
  uint extraout_w9;
  undefined8 extraout_x10;
  long *plVar4;
  long lVar5;
  ulong uVar6;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined1 local_50 [8];
  undefined8 local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(undefined8 *)(lVar1 + 0x28);
  if (((*(long *)(param_1 + 0x100) == 0) &&
      (FUN_001182e0(param_1 + 0xe8,*(undefined8 *)(param_1 + 0x78)), *(long *)(param_1 + 0x60) != 0)
      ) && (*(long *)(param_1 + 0x88) != 0)) {
    lVar2 = 0;
    for (uVar6 = 0; in_ZR = uVar6 == *(ulong *)(param_1 + 0x78), uVar6 < *(ulong *)(param_1 + 0x78);
        uVar6 = uVar6 + 1) {
      FUN_00118ef0(*(long *)(param_1 + 0x60) + lVar2);
      local_60 = extraout_x10;
      if ((extraout_w9 < 2) && (*(long *)(extraout_x8 + 0x10) != 0)) {
        FUN_00117d00(param_1 + 0xe8,&local_60,local_50);
      }
      lVar2 = lVar2 + 0x18;
    }
  }
  plVar4 = (long *)(param_1 + 0xf8);
  do {
    plVar4 = (long *)*plVar4;
    if (plVar4 == (long *)0x0) {
      uVar3 = 0;
      goto LAB_00117d90;
    }
    uStack_58 = plVar4[3];
    local_60 = plVar4[2];
    lVar5 = plVar4[4];
    lVar2 = FUN_00117e30(&local_60,param_2,param_3,0);
    in_ZR = lVar2 == -1;
  } while ((bool)in_ZR);
  uVar3 = *(undefined8 *)(lVar5 + 8);
LAB_00117d90:
  FUN_00118f1c(*(undefined8 *)(lVar1 + 0x28),uVar3);
  if ((bool)in_ZR) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}



/* ------------------------------------------------------------
 * 00117e30  FUN_00117e30
 * undefined FUN_00117e30()
 * ------------------------------------------------------------ */

void FUN_00117e30(undefined8 *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  FUN_00118018(*param_1,param_1[1],param_2,param_4,param_3);
  return;
}



/* ------------------------------------------------------------
 * 00117e48  FUN_00117e48
 * undefined FUN_00117e48()
 * ------------------------------------------------------------ */

void FUN_00117e48(ulong *param_1)

{
  if (param_1[4] != 0) {
    free();
    param_1[4] = 0;
  }
  if (param_1[7] != 0) {
    munmap(param_1[7],param_1[5]);
  }
  FUN_00118250(param_1 + 0x1d);
  if ((*param_1 & 1) == 0) {
    return;
  }
  free(param_1[2],*param_1 & 0xfffffffffffffffe);
  return;
}



/* ------------------------------------------------------------
 * 00117e94  FUN_00117e94
 * undefined FUN_00117e94()
 * ------------------------------------------------------------ */

void FUN_00117e94(void)

{
  FUN_00134314();
                    /* WARNING: Subroutine does not return */
  FUN_00119ab4();
}



/* ------------------------------------------------------------
 * 00117ea4  FUN_00117ea4
 * undefined FUN_00117ea4()
 * ------------------------------------------------------------ */

void FUN_00117ea4(void)

{
  long lVar1;
  
  lVar1 = FUN_00117b00();
  if (lVar1 == 0) {
    FUN_00118f0c();
    lVar1 = FUN_001179b4();
    if (lVar1 == 0) {
      FUN_00118f0c();
      lVar1 = FUN_00117c1c();
      if (lVar1 == 0) {
        FUN_00118f0c();
        FUN_00117d18();
        return;
      }
    }
  }
  return;
}



/* ------------------------------------------------------------
 * 00117f30  FUN_00117f30
 * undefined FUN_00117f30()
 * ------------------------------------------------------------ */

void FUN_00117f30(void)

{
  long lVar1;
  undefined1 auVar2 [16];
  undefined8 local_50;
  undefined8 uStack_48;
  long local_38;
  undefined1 *local_30;
  undefined8 uStack_28;
  
  auVar2 = FUN_0011819c(&UNK_0010aad4);
  uStack_28 = 0x117f44;
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  uStack_48 = auVar2._8_8_[1];
  local_50 = *auVar2._8_8_;
  local_30 = (undefined1 *)((long)register0x00000008 + -0x10);
  FUN_0011821c(auVar2._0_8_,&local_50);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* ------------------------------------------------------------
 * 00117fd4  FUN_00117fd4
 * undefined FUN_00117fd4()
 * ------------------------------------------------------------ */

int FUN_00117fd4(undefined8 *param_1,undefined8 param_2,ulong param_3)

{
  int iVar1;
  ulong uVar2;
  ulong uVar3;
  int iVar4;
  int iVar5;
  
  uVar3 = param_1[1];
  uVar2 = param_3;
  if (uVar3 <= param_3) {
    uVar2 = uVar3;
  }
  iVar4 = memcmp(*param_1,param_2,uVar2);
  iVar5 = 1;
  if (uVar3 < param_3) {
    iVar5 = -1;
  }
  iVar1 = 0;
  if (uVar3 != param_3) {
    iVar1 = iVar5;
  }
  if (iVar4 == 0) {
    iVar4 = iVar1;
  }
  return iVar4;
}



/* ------------------------------------------------------------
 * 00118018  FUN_00118018
 * undefined FUN_00118018()
 * ------------------------------------------------------------ */

ulong FUN_00118018(long param_1,ulong param_2,long param_3,ulong param_4,long param_5)

{
  long lVar1;
  
  if (param_2 < param_4) {
    param_4 = 0xffffffffffffffff;
  }
  else if (param_5 != 0) {
    lVar1 = FUN_0011806c(param_1 + param_4,param_1 + param_2,param_3,param_3 + param_5);
    param_4 = lVar1 - param_1;
    if (lVar1 == param_1 + param_2) {
      param_4 = 0xffffffffffffffff;
    }
  }
  return param_4;
}



/* ------------------------------------------------------------
 * 0011806c  FUN_0011806c
 * undefined FUN_0011806c()
 * ------------------------------------------------------------ */

long FUN_0011806c(long param_1,long param_2,undefined1 *param_3,long param_4)

{
  long lVar1;
  int iVar2;
  undefined1 local_4c [4];
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  param_4 = param_4 - (long)param_3;
  if (param_4 != 0) {
    if (param_4 <= param_2 - param_1) {
      local_4c[0] = *param_3;
      while ((param_4 <= param_2 - param_1 &&
             (param_1 = FUN_00118128(param_1,((param_2 - param_1) - param_4) + 1,local_4c),
             param_1 != 0))) {
        iVar2 = memcmp(param_1,param_3,param_4);
        if (iVar2 == 0) goto LAB_001180b0;
        param_1 = param_1 + 1;
      }
    }
    param_1 = param_2;
  }
LAB_001180b0:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return param_1;
}



/* ------------------------------------------------------------
 * 00118128  FUN_00118128
 * undefined FUN_00118128()
 * ------------------------------------------------------------ */

undefined8 FUN_00118128(undefined8 param_1,long param_2,undefined1 *param_3)

{
  undefined8 uVar1;
  
  if (param_2 == 0) {
    return 0;
  }
  uVar1 = memchr(param_1,*param_3,param_2);
  return uVar1;
}



/* ------------------------------------------------------------
 * 0011819c  FUN_0011819c
 * undefined FUN_0011819c()
 * ------------------------------------------------------------ */

void FUN_0011819c(undefined8 param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  uVar1 = FUN_001342c4(0x10);
  FUN_001181ec(uVar1,param_1);
  uVar2 = FUN_001344ac(uVar1,&PTR_PTR_0013ddc8,FUN_00119d7c);
  FUN_001343b0(uVar1);
                    /* WARNING: Subroutine does not return */
  FUN_00135a70(uVar2);
}



/* ------------------------------------------------------------
 * 001181ec  FUN_001181ec
 * undefined FUN_001181ec()
 * ------------------------------------------------------------ */

void FUN_001181ec(undefined8 *param_1)

{
  FUN_001196ec();
  *param_1 = &UNK_0013ddb0;
  return;
}



/* ------------------------------------------------------------
 * 0011821c  FUN_0011821c
 * undefined FUN_0011821c()
 * ------------------------------------------------------------ */

void FUN_0011821c(undefined8 param_1,undefined8 *param_2)

{
  thunk_FUN_001198d4(param_1,*param_2,param_2[1]);
  return;
}



/* ------------------------------------------------------------
 * 00118250  FUN_00118250
 * undefined FUN_00118250()
 * ------------------------------------------------------------ */

void FUN_00118250(long param_1)

{
  FUN_00118278(param_1,*(undefined8 *)(param_1 + 0x10));
  FUN_001182ac(param_1);
  return;
}



/* ------------------------------------------------------------
 * 00118278  FUN_00118278
 * undefined FUN_00118278()
 * ------------------------------------------------------------ */

void FUN_00118278(undefined8 param_1,long *param_2)

{
  long lVar1;
  
  while (param_2 != (long *)0x0) {
    lVar1 = *param_2;
    free(param_2,0x28);
    param_2 = (long *)lVar1;
  }
  return;
}



/* ------------------------------------------------------------
 * 001182ac  FUN_001182ac
 * undefined FUN_001182ac()
 * ------------------------------------------------------------ */

void FUN_001182ac(long *param_1)

{
  long lVar1;
  
  lVar1 = *param_1;
  *param_1 = 0;
  if (lVar1 == 0) {
    return;
  }
  FUN_001182cc(param_1 + 1);
  return;
}



/* ------------------------------------------------------------
 * 001182cc  FUN_001182cc
 * undefined FUN_001182cc()
 * ------------------------------------------------------------ */

void FUN_001182cc(long *param_1,undefined8 param_2)

{
  free(param_2,*param_1 << 3);
  return;
}



/* ------------------------------------------------------------
 * 001182e0  FUN_001182e0
 * undefined FUN_001182e0()
 * ------------------------------------------------------------ */

void FUN_001182e0(long param_1,ulong param_2)

{
  FUN_001182f4(param_1,(long)((float)param_2 / *(float *)(param_1 + 0x20)));
  return;
}



/* ------------------------------------------------------------
 * 001182f4  FUN_001182f4
 * undefined FUN_001182f4()
 * ------------------------------------------------------------ */

void FUN_001182f4(long *param_1,ulong param_2)

{
  ulong uVar1;
  undefined8 uVar2;
  long lVar3;
  long *plVar4;
  long *plVar5;
  ulong uVar6;
  ulong uVar7;
  byte bVar8;
  
  if (param_2 - 1 == 0) {
    param_2 = 2;
  }
  else if ((param_2 & param_2 - 1) != 0) {
    param_2 = FUN_00118f40(param_2);
  }
  uVar7 = param_1[1];
  if (param_2 <= uVar7) {
    if (param_2 < uVar7) {
      uVar6 = (ulong)((float)(ulong)param_1[3] / *(float *)(param_1 + 4));
      if (uVar7 < 3 ||
          1 < (byte)(POPCOUNT((char)uVar7) + POPCOUNT((char)(uVar7 >> 8)) +
                     POPCOUNT((char)(uVar7 >> 0x10)) + POPCOUNT((char)(uVar7 >> 0x18)) +
                     POPCOUNT((char)(uVar7 >> 0x20)) + POPCOUNT((char)(uVar7 >> 0x28)) +
                     POPCOUNT((char)(uVar7 >> 0x30)) + POPCOUNT((char)(uVar7 >> 0x38)))) {
        uVar6 = FUN_00118f40();
      }
      else if (1 < uVar6) {
        uVar6 = 1L << (-LZCOUNT(uVar6 - 1) & 0x3fU);
      }
      if (param_2 <= uVar6) {
        param_2 = uVar6;
      }
      if (param_2 < uVar7) goto LAB_0011833c;
    }
    return;
  }
LAB_0011833c:
  if (param_2 == 0) {
    FUN_001184e4(param_1);
    param_1[1] = 0;
  }
  else {
    uVar2 = FUN_00118500(param_1 + 1);
    FUN_001184e4(param_1,uVar2);
    lVar3 = *param_1;
    param_1[1] = param_2;
    for (uVar7 = 0; param_2 != uVar7; uVar7 = uVar7 + 1) {
      *(undefined8 *)(lVar3 + uVar7 * 8) = 0;
    }
    plVar4 = (long *)param_1[2];
    if (plVar4 != (long *)0x0) {
      uVar7 = plVar4[1];
      bVar8 = POPCOUNT((char)param_2) + POPCOUNT((char)(param_2 >> 8)) +
              POPCOUNT((char)(param_2 >> 0x10)) + POPCOUNT((char)(param_2 >> 0x18)) +
              POPCOUNT((char)(param_2 >> 0x20)) + POPCOUNT((char)(param_2 >> 0x28)) +
              POPCOUNT((char)(param_2 >> 0x30)) + POPCOUNT((char)(param_2 >> 0x38));
      if (bVar8 < 2) {
        uVar7 = uVar7 & param_2 - 1;
      }
      else if (param_2 <= uVar7) {
        uVar6 = 0;
        if (param_2 != 0) {
          uVar6 = uVar7 / param_2;
        }
        uVar7 = uVar7 - uVar6 * param_2;
      }
      *(long **)(lVar3 + uVar7 * 8) = param_1 + 2;
LAB_00118478:
      do {
        plVar5 = (long *)*plVar4;
        if (plVar5 == (long *)0x0) break;
        uVar6 = plVar5[1];
        if (bVar8 < 2) {
          uVar6 = uVar6 & param_2 - 1;
        }
        else if (param_2 <= uVar6) {
          uVar1 = 0;
          if (param_2 != 0) {
            uVar1 = uVar6 / param_2;
          }
          uVar6 = uVar6 - uVar1 * param_2;
        }
        if (uVar6 != uVar7) {
          if (*(long *)(lVar3 + uVar6 * 8) != 0) {
            *plVar4 = *plVar5;
            *plVar5 = **(undefined8 **)(lVar3 + uVar6 * 8);
            **(long **)(lVar3 + uVar6 * 8) = (long)plVar5;
            goto LAB_00118478;
          }
          *(long **)(lVar3 + uVar6 * 8) = plVar4;
          uVar7 = uVar6;
        }
        plVar4 = plVar5;
      } while( true );
    }
  }
  return;
}



/* ------------------------------------------------------------
 * 001184e4  FUN_001184e4
 * undefined FUN_001184e4()
 * ------------------------------------------------------------ */

void FUN_001184e4(long *param_1,long param_2)

{
  long lVar1;
  
  lVar1 = *param_1;
  *param_1 = param_2;
  if (lVar1 == 0) {
    return;
  }
  FUN_001182cc(param_1 + 1,lVar1);
  return;
}



/* ------------------------------------------------------------
 * 00118500  FUN_00118500
 * undefined FUN_00118500()
 * ------------------------------------------------------------ */

void FUN_00118500(undefined8 param_1,ulong param_2)

{
  if (param_2 >> 0x3d == 0) {
    FUN_001396e0(param_2 << 3);
    return;
  }
  FUN_00117198();
  FUN_00118534();
  return;
}



/* ------------------------------------------------------------
 * 0011851c  FUN_0011851c
 * undefined FUN_0011851c()
 * ------------------------------------------------------------ */

void FUN_0011851c(void)

{
  FUN_00118534();
  return;
}



/* ------------------------------------------------------------
 * 00118534  FUN_00118534
 * undefined FUN_00118534()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_00118534(undefined8 param_1)

{
  long lVar1;
  undefined1 auVar2 [16];
  undefined8 local_50 [3];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  FUN_001185d8(local_50);
  auVar2 = FUN_00118660(param_1,local_50[0]);
  if ((auVar2._8_8_ & 1) != 0) {
    local_50[0] = 0;
  }
  FUN_001186c0(local_50);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  auVar2._8_8_ = auVar2._8_8_ & 0xff;
  return auVar2;
}



/* ------------------------------------------------------------
 * 001185d8  FUN_001185d8
 * undefined FUN_001185d8()
 * ------------------------------------------------------------ */

void FUN_001185d8(undefined8 *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  undefined8 *puVar1;
  undefined8 uVar2;
  
  puVar1 = (undefined8 *)FUN_001396e0(0x28);
  *param_1 = puVar1;
  param_1[1] = param_2;
  param_1[2] = 0;
  *puVar1 = 0;
  puVar1[1] = 0;
  FUN_001186d4(puVar1 + 2,param_3,param_4);
  *(undefined1 *)(param_1 + 2) = 1;
  uVar2 = FUN_001186c8(param_2,puVar1 + 2);
  puVar1[1] = uVar2;
  return;
}



/* ------------------------------------------------------------
 * 00118660  FUN_00118660
 * undefined FUN_00118660()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_00118660(undefined8 param_1,long param_2)

{
  undefined8 uVar1;
  long lVar2;
  undefined1 auVar3 [16];
  
  uVar1 = FUN_001186c8(param_1,param_2 + 0x10);
  *(undefined8 *)(param_2 + 8) = uVar1;
  lVar2 = FUN_00118bc0(param_1,uVar1,param_2 + 0x10);
  if (lVar2 == 0) {
    FUN_00118d04(param_1,param_2);
  }
  else {
    param_2 = lVar2;
  }
  auVar3[8] = lVar2 == 0;
  auVar3._0_8_ = param_2;
  auVar3._9_7_ = 0;
  return auVar3;
}



/* ------------------------------------------------------------
 * 001186c0  FUN_001186c0
 * undefined FUN_001186c0()
 * ------------------------------------------------------------ */

void FUN_001186c0(undefined8 param_1)

{
  FUN_00118dc4(param_1,0);
  return;
}



/* ------------------------------------------------------------
 * 001186c8  FUN_001186c8
 * undefined FUN_001186c8()
 * ------------------------------------------------------------ */

void FUN_001186c8(undefined8 param_1,undefined8 *param_2)

{
  FUN_00118704(param_1,*param_2,param_2[1]);
  return;
}



/* ------------------------------------------------------------
 * 001186d4  FUN_001186d4
 * undefined FUN_001186d4()
 * ------------------------------------------------------------ */

void FUN_001186d4(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  FUN_00117ad4(param_1,*param_2);
  *(undefined8 *)(param_1 + 0x10) = *param_3;
  return;
}



/* ------------------------------------------------------------
 * 00118704  FUN_00118704
 * undefined FUN_00118704()
 * ------------------------------------------------------------ */

void FUN_00118704(undefined8 param_1,long param_2,long param_3)

{
  FUN_00118724(param_2,param_2 + param_3);
  return;
}



/* ------------------------------------------------------------
 * 00118724  FUN_00118724
 * undefined FUN_00118724()
 * ------------------------------------------------------------ */

void FUN_00118724(long param_1,long param_2)

{
  long lVar1;
  undefined1 uStack_29;
  long local_28;
  
  lVar1 = tpidr_el0;
  local_28 = *(long *)(lVar1 + 0x28);
  FUN_00118778(&uStack_29,param_1,param_2 - param_1);
  if (*(long *)(lVar1 + 0x28) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* ------------------------------------------------------------
 * 00118778  FUN_00118778
 * undefined FUN_00118778()
 * ------------------------------------------------------------ */

ulong FUN_00118778(undefined8 param_1,long *param_2,ulong param_3)

{
  ulong uVar1;
  ulong uVar2;
  ulong uVar3;
  long lVar4;
  ulong uVar5;
  ulong uVar6;
  ulong uVar7;
  long *plVar8;
  ulong uVar9;
  long lVar10;
  long lVar11;
  undefined1 auVar12 [16];
  undefined1 auVar13 [16];
  
  if (0x20 < param_3) {
    if (param_3 < 0x41) {
      lVar11 = *(long *)((long)param_2 + (param_3 - 0x10));
      uVar7 = *param_2 + (lVar11 + param_3) * -0x3c5a37a36834ced9;
      lVar4 = param_2[3];
      lVar10 = *(long *)((long)param_2 + (param_3 - 8)) + lVar4;
      uVar5 = *(long *)((long)param_2 + (param_3 - 0x20)) + param_2[2];
      uVar9 = uVar7 + param_2[1];
      uVar6 = uVar9 + param_2[2];
      uVar1 = *(long *)((long)param_2 + (param_3 - 0x18)) + uVar5;
      uVar2 = uVar1 + lVar11;
      uVar3 = lVar10 + uVar5;
      lVar11 = (uVar9 >> 7 | uVar9 << 0x39) + (uVar7 >> 0x25 | uVar7 * 0x8000000) +
               (uVar7 + lVar4 >> 0x34 | (uVar7 + lVar4) * 0x1000) + (uVar6 >> 0x1f | uVar6 << 0x21);
      uVar5 = (uVar2 + lVar10 + lVar11) * -0x3c5a37a36834ced9 +
              (uVar6 + lVar4 + (uVar5 >> 0x25 | uVar5 * 0x8000000) + (uVar1 >> 7 | uVar1 << 0x39) +
                       (uVar3 >> 0x34 | uVar3 * 0x1000) + (uVar2 >> 0x1f | uVar2 << 0x21)) *
              -0x651e95c4d06fbfb1;
      uVar5 = lVar11 + (uVar5 ^ uVar5 >> 0x2f) * -0x3c5a37a36834ced9;
      return (uVar5 ^ uVar5 >> 0x2f) * -0x651e95c4d06fbfb1;
    }
    lVar10 = *(long *)((long)param_2 + (param_3 - 0x28));
    uVar5 = *(long *)((long)param_2 + (param_3 - 0x38)) +
            *(long *)((long)param_2 + (param_3 - 0x10));
    uVar9 = FUN_00118b5c(*(long *)((long)param_2 + (param_3 - 0x30)) + param_3,
                         *(undefined8 *)((long)param_2 + (param_3 - 0x18)));
    auVar12 = FUN_00118b8c((long)param_2 + (param_3 - 0x40),param_3,uVar9);
    auVar13 = FUN_00118b8c((long)param_2 + (param_3 - 0x20),uVar5 + 0xb492b66fbe98f273,lVar10);
    plVar8 = param_2 + 4;
    lVar11 = *param_2 + lVar10 * -0x4b6d499041670d8d;
    lVar10 = -(param_3 - 1 & 0xffffffffffffffc0);
    do {
      uVar9 = uVar9 + auVar13._0_8_;
      uVar6 = lVar11 + auVar12._0_8_ + uVar5 + plVar8[-3];
      lVar11 = (uVar9 >> 0x21 | uVar9 * 0x80000000) * -0x4b6d499041670d8d;
      uVar5 = uVar5 + auVar12._8_8_ + plVar8[2];
      uVar9 = (uVar6 >> 0x25 | uVar6 * 0x8000000) * -0x4b6d499041670d8d ^ auVar13._8_8_;
      uVar5 = plVar8[1] + auVar12._0_8_ + (uVar5 >> 0x2a | uVar5 * 0x400000) * -0x4b6d499041670d8d;
      auVar12 = FUN_00118b8c(plVar8 + -4,auVar12._8_8_ * -0x4b6d499041670d8d,uVar9 + auVar13._0_8_);
      auVar13 = FUN_00118b8c(plVar8,lVar11 + auVar13._8_8_,uVar5 + plVar8[-2]);
      lVar10 = lVar10 + 0x40;
      plVar8 = plVar8 + 8;
    } while (lVar10 != 0);
    lVar10 = FUN_00118b5c(auVar12._0_8_,auVar13._0_8_);
    lVar4 = FUN_00118b5c(auVar12._8_8_,auVar13._8_8_);
    uVar5 = FUN_00118b5c(uVar9 + (uVar5 ^ uVar5 >> 0x2f) * -0x4b6d499041670d8d + lVar10,
                         lVar4 + lVar11);
    return uVar5;
  }
  if (0x10 < param_3) {
    lVar10 = *(long *)((long)param_2 + (param_3 - 8));
    uVar5 = lVar10 * -0x651e95c4d06fbfb1;
    uVar6 = *param_2 * -0x4b6d499041670d8d - param_2[1];
    uVar9 = param_2[1] ^ 0xc949d7c7509e6557;
    uVar5 = FUN_00118b5c((uVar5 >> 0x1e | uVar5 << 0x22) + (uVar6 >> 0x2b | uVar6 * 0x200000) +
                         *(long *)((long)param_2 + (param_3 - 0x10)) * -0x3c5a37a36834ced9,
                         *param_2 * -0x4b6d499041670d8d + param_3 + (uVar9 >> 0x14 | uVar9 << 0x2c)
                         + lVar10 * 0x651e95c4d06fbfb1);
    return uVar5;
  }
  if (8 < param_3) {
    uVar9 = *(ulong *)((long)param_2 + (param_3 - 8));
    uVar5 = uVar9 + param_3;
    uVar5 = FUN_00118b5c(*param_2,uVar5 >> (param_3 & 0x3f) | uVar5 << 0x40 - (param_3 & 0x3f));
    return uVar5 ^ uVar9;
  }
  if (3 < param_3) {
    uVar5 = FUN_00118b5c(param_3 + (uint)((int)*param_2 << 3),
                         *(undefined4 *)((long)param_2 + (param_3 - 4)));
    return uVar5;
  }
  uVar5 = 0x9ae16a3b2f90404f;
  if (param_3 != 0) {
    uVar5 = (param_3 | (ulong)*(byte *)((long)param_2 + (param_3 - 1)) << 2) * -0x36b62838af619aa9 ^
            (ulong)CONCAT11(*(undefined1 *)((long)param_2 + (param_3 >> 1)),(char)*param_2) *
            -0x651e95c4d06fbfb1;
    uVar5 = (uVar5 ^ uVar5 >> 0x2f) * -0x651e95c4d06fbfb1;
  }
  return uVar5;
}



/* ------------------------------------------------------------
 * 00118b5c  FUN_00118b5c
 * undefined FUN_00118b5c()
 * ------------------------------------------------------------ */

long FUN_00118b5c(ulong param_1,ulong param_2)

{
  ulong uVar1;
  
  uVar1 = (param_2 ^ param_1) * -0x622015f714c7d297;
  uVar1 = (param_2 ^ uVar1 >> 0x2f ^ uVar1) * -0x622015f714c7d297;
  return (uVar1 ^ uVar1 >> 0x2f) * -0x622015f714c7d297;
}



/* ------------------------------------------------------------
 * 00118b8c  FUN_00118b8c
 * undefined FUN_00118b8c()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_00118b8c(long *param_1,long param_2,long param_3)

{
  ulong uVar1;
  ulong uVar2;
  undefined1 auVar3 [16];
  
  param_2 = *param_1 + param_2;
  uVar1 = param_2 + param_1[1] + param_1[2];
  uVar2 = param_2 + param_3 + param_1[3];
  auVar3._8_8_ = (uVar1 >> 0x2c | uVar1 * 0x100000) + param_2 + (uVar2 >> 0x15 | uVar2 << 0x2b);
  auVar3._0_8_ = uVar1 + param_1[3];
  return auVar3;
}



/* ------------------------------------------------------------
 * 00118bc0  FUN_00118bc0
 * undefined FUN_00118bc0()
 * ------------------------------------------------------------ */

long FUN_00118bc0(long *param_1,ulong param_2,undefined8 param_3)

{
  ulong uVar1;
  ulong uVar2;
  ulong uVar3;
  long *plVar4;
  ulong uVar5;
  byte bVar6;
  
  uVar5 = param_1[1];
  if (uVar5 != 0) {
    bVar6 = POPCOUNT((char)uVar5) + POPCOUNT((char)(uVar5 >> 8)) + POPCOUNT((char)(uVar5 >> 0x10)) +
            POPCOUNT((char)(uVar5 >> 0x18)) + POPCOUNT((char)(uVar5 >> 0x20)) +
            POPCOUNT((char)(uVar5 >> 0x28)) + POPCOUNT((char)(uVar5 >> 0x30)) +
            POPCOUNT((char)(uVar5 >> 0x38));
    if (bVar6 < 2) {
      uVar3 = uVar5 - 1 & param_2;
    }
    else {
      uVar3 = param_2;
      if (uVar5 <= param_2) {
        uVar3 = 0;
        if (uVar5 != 0) {
          uVar3 = param_2 / uVar5;
        }
        uVar3 = param_2 - uVar3 * uVar5;
      }
    }
    plVar4 = *(long **)(*param_1 + uVar3 * 8);
    if (plVar4 != (long *)0x0) {
      do {
        while( true ) {
          plVar4 = (long *)*plVar4;
          if (plVar4 == (long *)0x0) goto LAB_00118c88;
          uVar2 = plVar4[1];
          if (uVar2 != param_2) break;
          uVar2 = FUN_00118db4(param_1,plVar4 + 2,param_3);
          if ((uVar2 & 1) != 0) {
            return (long)plVar4;
          }
        }
        if (bVar6 < 2) {
          uVar2 = uVar2 & uVar5 - 1;
        }
        else if (uVar5 <= uVar2) {
          uVar1 = 0;
          if (uVar5 != 0) {
            uVar1 = uVar2 / uVar5;
          }
          uVar2 = uVar2 - uVar1 * uVar5;
        }
      } while (uVar2 == uVar3);
    }
  }
LAB_00118c88:
  if ((uVar5 == 0) || (*(float *)(param_1 + 4) * (float)uVar5 < (float)(param_1[3] + 1))) {
    uVar3 = 1;
    if (2 < uVar5) {
      uVar3 = (ulong)((uVar5 & uVar5 - 1) != 0);
    }
    uVar3 = uVar3 | uVar5 << 1;
    uVar5 = (ulong)((float)(param_1[3] + 1) / *(float *)(param_1 + 4));
    if (uVar3 <= uVar5) {
      uVar3 = uVar5;
    }
    FUN_001182f4(param_1,uVar3);
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00118d04  FUN_00118d04
 * undefined FUN_00118d04()
 * ------------------------------------------------------------ */

void FUN_00118d04(long *param_1,long *param_2)

{
  ulong uVar1;
  ulong uVar2;
  long lVar3;
  ulong uVar4;
  long *plVar5;
  byte bVar6;
  
  uVar2 = param_1[1];
  uVar4 = param_2[1];
  bVar6 = POPCOUNT((char)uVar2) + POPCOUNT((char)(uVar2 >> 8)) + POPCOUNT((char)(uVar2 >> 0x10)) +
          POPCOUNT((char)(uVar2 >> 0x18)) + POPCOUNT((char)(uVar2 >> 0x20)) +
          POPCOUNT((char)(uVar2 >> 0x28)) + POPCOUNT((char)(uVar2 >> 0x30)) +
          POPCOUNT((char)(uVar2 >> 0x38));
  if (bVar6 < 2) {
    uVar4 = uVar2 - 1 & uVar4;
  }
  else if (uVar2 <= uVar4) {
    uVar1 = 0;
    if (uVar2 != 0) {
      uVar1 = uVar4 / uVar2;
    }
    uVar4 = uVar4 - uVar1 * uVar2;
  }
  lVar3 = *param_1;
  plVar5 = *(long **)(lVar3 + uVar4 * 8);
  if (plVar5 == (long *)0x0) {
    plVar5 = param_1 + 2;
    *param_2 = *plVar5;
    *plVar5 = (long)param_2;
    *(long **)(lVar3 + uVar4 * 8) = plVar5;
    if (*param_2 != 0) {
      uVar4 = *(ulong *)(*param_2 + 8);
      if (bVar6 < 2) {
        uVar4 = uVar4 & uVar2 - 1;
      }
      else if (uVar2 <= uVar4) {
        uVar1 = 0;
        if (uVar2 != 0) {
          uVar1 = uVar4 / uVar2;
        }
        uVar4 = uVar4 - uVar1 * uVar2;
      }
      *(long **)(lVar3 + uVar4 * 8) = param_2;
    }
  }
  else {
    *param_2 = *plVar5;
    *plVar5 = (long)param_2;
  }
  param_1[3] = param_1[3] + 1;
  return;
}



/* ------------------------------------------------------------
 * 00118db4  FUN_00118db4
 * undefined FUN_00118db4()
 * ------------------------------------------------------------ */

void FUN_00118db4(undefined8 param_1,undefined8 *param_2,undefined8 *param_3)

{
  FUN_00117a68(*param_2,param_2[1],*param_3,param_3[1]);
  return;
}



/* ------------------------------------------------------------
 * 00118dc4  FUN_00118dc4
 * undefined FUN_00118dc4()
 * ------------------------------------------------------------ */

void FUN_00118dc4(long *param_1,long param_2)

{
  long lVar1;
  
  lVar1 = *param_1;
  *param_1 = param_2;
  if (lVar1 == 0) {
    return;
  }
  free(lVar1,0x28);
  return;
}



/* ------------------------------------------------------------
 * 00118de0  FUN_00118de0
 * undefined FUN_00118de0()
 * ------------------------------------------------------------ */

long FUN_00118de0(long *param_1,undefined8 param_2)

{
  ulong uVar1;
  ulong uVar2;
  ulong uVar3;
  long *plVar4;
  ulong uVar5;
  ulong uVar6;
  byte bVar7;
  
  uVar2 = FUN_00118ecc();
  uVar5 = param_1[1];
  if (uVar5 != 0) {
    bVar7 = POPCOUNT((char)uVar5) + POPCOUNT((char)(uVar5 >> 8)) + POPCOUNT((char)(uVar5 >> 0x10)) +
            POPCOUNT((char)(uVar5 >> 0x18)) + POPCOUNT((char)(uVar5 >> 0x20)) +
            POPCOUNT((char)(uVar5 >> 0x28)) + POPCOUNT((char)(uVar5 >> 0x30)) +
            POPCOUNT((char)(uVar5 >> 0x38));
    if (bVar7 < 2) {
      uVar6 = uVar5 - 1 & uVar2;
    }
    else {
      uVar6 = uVar2;
      if (uVar5 <= uVar2) {
        uVar6 = 0;
        if (uVar5 != 0) {
          uVar6 = uVar2 / uVar5;
        }
        uVar6 = uVar2 - uVar6 * uVar5;
      }
    }
    plVar4 = *(long **)(*param_1 + uVar6 * 8);
    if (plVar4 == (long *)0x0) {
      return 0;
    }
    do {
      while( true ) {
        plVar4 = (long *)*plVar4;
        if (plVar4 == (long *)0x0) {
          return 0;
        }
        uVar3 = plVar4[1];
        if (uVar3 != uVar2) break;
        uVar3 = FUN_00118db4(param_1,plVar4 + 2,param_2);
        if ((uVar3 & 1) != 0) {
          return (long)plVar4;
        }
      }
      if (bVar7 < 2) {
        uVar3 = uVar3 & uVar5 - 1;
      }
      else if (uVar5 <= uVar3) {
        uVar1 = 0;
        if (uVar5 != 0) {
          uVar1 = uVar3 / uVar5;
        }
        uVar3 = uVar3 - uVar1 * uVar5;
      }
    } while (uVar3 == uVar6);
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00118ecc  FUN_00118ecc
 * undefined FUN_00118ecc()
 * ------------------------------------------------------------ */

void FUN_00118ecc(undefined8 param_1,undefined8 *param_2)

{
  FUN_00118704(param_1,*param_2,param_2[1]);
  return;
}



/* ------------------------------------------------------------
 * 00118ef0  FUN_00118ef0
 * undefined FUN_00118ef0()
 * ------------------------------------------------------------ */

void FUN_00118ef0(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00118f0c  FUN_00118f0c
 * undefined FUN_00118f0c()
 * ------------------------------------------------------------ */

void FUN_00118f0c(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00118f1c  FUN_00118f1c
 * undefined FUN_00118f1c()
 * ------------------------------------------------------------ */

void FUN_00118f1c(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00118f28  FUN_00118f28
 * undefined FUN_00118f28()
 * ------------------------------------------------------------ */

undefined8 FUN_00118f28(void)

{
  return 0x145358;
}



/* ------------------------------------------------------------
 * 00118f34  FUN_00118f34
 * undefined FUN_00118f34()
 * ------------------------------------------------------------ */

undefined8 FUN_00118f34(void)

{
  return 0x145360;
}



/* ------------------------------------------------------------
 * 00118f40  FUN_00118f40
 * undefined FUN_00118f40()
 * ------------------------------------------------------------ */

ulong FUN_00118f40(ulong param_1)

{
  uint *puVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  uint *puVar4;
  ulong uVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  ulong uVar9;
  ulong uVar10;
  ulong uVar11;
  
  if (param_1 < 0xd4) {
    uVar5 = 0x30;
    puVar4 = (uint *)&UNK_0010b97c;
    do {
      uVar6 = uVar5 >> 1;
      puVar1 = puVar4 + uVar6 + 1;
      uVar5 = uVar5 + ~uVar6;
      if (param_1 <= puVar4[uVar6]) {
        puVar1 = puVar4;
        uVar5 = uVar6;
      }
      puVar4 = puVar1;
    } while (uVar5 != 0);
    return (ulong)*puVar1;
  }
  if (0xffffffffffffffc5 < param_1) {
    uVar2 = FUN_00119660(&UNK_0010b43a);
    uVar3 = FUN_001342c4(0x10);
    FUN_001196b4(uVar3,uVar2);
    uVar2 = FUN_001344ac(uVar3,&PTR_PTR_0013de20,FUN_00119e10);
    FUN_001343b0(uVar3);
                    /* WARNING: Subroutine does not return */
    FUN_00135a70(uVar2);
  }
  uVar6 = 0x30;
  uVar5 = param_1 / 0xd2;
  puVar4 = (uint *)&UNK_0010ba3c;
  do {
    uVar9 = uVar6 >> 1;
    puVar1 = puVar4 + uVar9 + 1;
    uVar6 = uVar6 + ~uVar9;
    if (param_1 % 0xd2 <= (ulong)puVar4[uVar9]) {
      puVar1 = puVar4;
      uVar6 = uVar9;
    }
    puVar4 = puVar1;
  } while (uVar6 != 0);
  lVar7 = (long)(puVar1 + -0x42e8f) >> 2;
  do {
    uVar6 = uVar5 * 0xd2 + (ulong)*(uint *)(&UNK_0010ba3c + lVar7 * 4);
    lVar8 = 0x14;
    do {
      uVar10 = (ulong)*(uint *)(&UNK_0010b97c + lVar8);
      uVar9 = 0;
      if (uVar10 != 0) {
        uVar9 = uVar6 / uVar10;
      }
      if (uVar9 < uVar10) {
        return uVar6;
      }
      if (uVar6 == uVar9 * uVar10) goto LAB_0011963c;
      lVar8 = lVar8 + 4;
    } while (lVar8 != 0xbc);
    uVar9 = 0x1a3;
    do {
      uVar11 = uVar9 - 0xd0;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar11) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xc6;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xc6) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xc4;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xc4) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xc0;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xc0) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xbe;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xbe) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xba;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xba) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xb4;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xb4) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xb2;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xb2) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xac;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xac) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xa8;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xa8) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xa6;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xa6) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xa2;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xa2) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x9c;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x9c) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x96;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x96) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x94;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x94) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x8e;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x8e) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x8a;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x8a) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x88;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x88) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x82;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x82) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x7e;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x7e) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x78;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x78) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x70;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x70) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x6c;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x6c) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x6a;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x6a) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x66;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x66) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 100;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 100) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x60;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x60) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x58;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x58) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x52;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x52) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x4e;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x4e) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x48;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x48) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x46;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x46) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x42;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x42) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x3c;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x3c) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x3a;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x3a) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x34;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x34) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x2e;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x2e) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x2a;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x2a) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x28;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x28) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x24;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x24) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x1e;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x1e) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x1c;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x1c) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x16;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x16) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x12;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x12) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0x10;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0x10) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 0xc;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 0xc) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar11 = uVar9 - 10;
      uVar10 = 0;
      if (uVar11 != 0) {
        uVar10 = uVar6 / uVar11;
      }
      if (uVar10 < uVar9 - 10) {
        return uVar6;
      }
      if (uVar6 == uVar10 * uVar11) break;
      uVar10 = 0;
      if (uVar9 != 0) {
        uVar10 = uVar6 / uVar9;
      }
      if (uVar10 < uVar9) {
        return uVar6;
      }
      uVar10 = uVar10 * uVar9;
      uVar9 = uVar9 + 0xd2;
    } while (uVar6 != uVar10);
LAB_0011963c:
    if (lVar7 == 0x2f) {
      uVar5 = uVar5 + 1;
    }
    lVar8 = 0;
    if (lVar7 != 0x2f) {
      lVar8 = lVar7 + 1;
    }
    lVar7 = lVar8;
  } while( true );
}



/* ------------------------------------------------------------
 * 00119660  FUN_00119660
 * undefined FUN_00119660()
 * ------------------------------------------------------------ */

void FUN_00119660(undefined8 param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  uVar1 = FUN_001342c4(0x10);
  FUN_001196b4(uVar1,param_1);
  uVar2 = FUN_001344ac(uVar1,&PTR_PTR_0013de20,FUN_00119e10);
  FUN_001343b0(uVar1);
                    /* WARNING: Subroutine does not return */
  FUN_00135a70(uVar2);
}



/* ------------------------------------------------------------
 * 001196b4  FUN_001196b4
 * undefined FUN_001196b4()
 * ------------------------------------------------------------ */

void FUN_001196b4(undefined8 *param_1)

{
  FUN_00119774();
  *param_1 = &UNK_0013de08;
  return;
}



/* ------------------------------------------------------------
 * 001196ec  FUN_001196ec
 * undefined FUN_001196ec()
 * ------------------------------------------------------------ */

void FUN_001196ec(undefined8 *param_1,undefined8 param_2)

{
  long lVar1;
  long *plVar2;
  
  *param_1 = &UNK_0013dd08;
  lVar1 = strlen(param_2);
  plVar2 = (long *)FUN_001396e0(lVar1 + 0x19);
  *plVar2 = lVar1;
  plVar2[1] = lVar1;
  *(undefined4 *)(plVar2 + 2) = 0;
  memcpy(plVar2 + 3,param_2,lVar1 + 1);
  param_1[1] = plVar2 + 3;
  return;
}



/* ------------------------------------------------------------
 * 00119774  FUN_00119774
 * undefined FUN_00119774()
 * ------------------------------------------------------------ */

void FUN_00119774(undefined8 *param_1,undefined8 param_2)

{
  long lVar1;
  long *plVar2;
  
  *param_1 = &UNK_0013dd30;
  lVar1 = strlen(param_2);
  plVar2 = (long *)FUN_001396e0(lVar1 + 0x19);
  *plVar2 = lVar1;
  plVar2[1] = lVar1;
  *(undefined4 *)(plVar2 + 2) = 0;
  memcpy(plVar2 + 3,param_2,lVar1 + 1);
  param_1[1] = plVar2 + 3;
  return;
}



/* ------------------------------------------------------------
 * 001197fc  FUN_001197fc
 * undefined FUN_001197fc()
 * ------------------------------------------------------------ */

void FUN_001197fc(void)

{
  ulong *puVar1;
  
  puVar1 = (ulong *)FUN_00119a14(&UNK_0010b33e);
  if ((*puVar1 & 1) == 0) {
    return;
  }
  free(puVar1[2],*puVar1 & 0xfffffffffffffffe);
  return;
}



/* ------------------------------------------------------------
 * 00119838  FUN_00119838
 * undefined FUN_00119838()
 * ------------------------------------------------------------ */

void FUN_00119838(ulong *param_1,undefined8 param_2,ulong param_3)

{
  ulong uVar1;
  undefined1 *puVar2;
  
  if (0xfffffffffffffff7 < param_3) {
    FUN_001197fc();
    FUN_001198d4();
    return;
  }
  if (param_3 < 0x17) {
    puVar2 = (undefined1 *)((long)param_1 + 1);
    *(char *)param_1 = (char)((int)param_3 << 1);
    if (param_3 == 0) goto LAB_001198b0;
  }
  else {
    uVar1 = 0x1a;
    if ((param_3 | 7) != 0x17) {
      uVar1 = (param_3 | 7) + 1;
    }
    puVar2 = (undefined1 *)FUN_001396e0(uVar1);
    param_1[1] = param_3;
    param_1[2] = (ulong)puVar2;
    *param_1 = uVar1 | 1;
  }
  memmove(puVar2,param_2,param_3);
LAB_001198b0:
  puVar2[param_3] = 0;
  return;
}



/* ------------------------------------------------------------
 * 001198d4  FUN_001198d4
 * undefined FUN_001198d4()
 * ------------------------------------------------------------ */

ulong * FUN_001198d4(ulong *param_1,undefined8 param_2,ulong param_3)

{
  ulong uVar1;
  ulong uVar2;
  ulong uVar3;
  byte *pbVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  uint uVar7;
  ulong uVar8;
  byte *pbVar9;
  
  uVar8 = *param_1;
  uVar7 = (uint)uVar8 & 0xff;
  uVar1 = 0x16;
  if ((*param_1 & 1) != 0) {
    uVar1 = (uVar8 & 0xfffffffffffffffe) - 1;
  }
  if (uVar1 < param_3) {
    if (-uVar1 - 10 < param_3 - uVar1) {
      uVar5 = FUN_001197fc();
      uVar6 = FUN_001342c4(0x10);
      FUN_00119a68(uVar6,uVar5);
      uVar5 = FUN_001344ac(uVar6,&PTR_PTR_0013dd88,FUN_00119d7c);
      FUN_001343b0(uVar6);
                    /* WARNING: Subroutine does not return */
      FUN_00135a70(uVar5);
    }
    pbVar9 = (byte *)param_1[2];
    if ((uVar8 & 1) == 0) {
      pbVar9 = (byte *)((long)param_1 + 1);
    }
    if (uVar1 < 0x7ffffffffffffff3) {
      uVar2 = param_3;
      if (param_3 <= uVar1 * 2) {
        uVar2 = uVar1 * 2;
      }
      uVar3 = 0x1a;
      if ((uVar2 | 7) != 0x17) {
        uVar3 = (uVar2 | 7) + 1;
      }
      uVar8 = 0x17;
      if (0x16 < uVar2) {
        uVar8 = uVar3;
      }
    }
    else {
      uVar8 = 0xfffffffffffffff7;
    }
    pbVar4 = (byte *)FUN_001396e0(uVar8);
    memcpy(pbVar4,param_2,param_3);
    if (uVar1 != 0x16) {
      free(pbVar9);
    }
    param_1[2] = (ulong)pbVar4;
    *param_1 = uVar8 | 1;
  }
  else {
    pbVar4 = (byte *)param_1[2];
    if ((uVar8 & 1) == 0) {
      pbVar4 = (byte *)((long)param_1 + 1);
    }
    if (param_3 != 0) {
      memmove(pbVar4,param_2,param_3);
      uVar7 = (uint)(byte)*param_1;
    }
    if ((uVar7 & 1) == 0) {
      *(byte *)param_1 = (byte)((int)param_3 << 1);
      goto LAB_001199ec;
    }
  }
  param_1[1] = param_3;
LAB_001199ec:
  pbVar4[param_3] = 0;
  return param_1;
}



/* ------------------------------------------------------------
 * 00119a14  FUN_00119a14
 * undefined FUN_00119a14()
 * ------------------------------------------------------------ */

void FUN_00119a14(undefined8 param_1)

{
  undefined8 uVar1;
  undefined8 uVar2;
  
  uVar1 = FUN_001342c4(0x10);
  FUN_00119a68(uVar1,param_1);
  uVar2 = FUN_001344ac(uVar1,&PTR_PTR_0013dd88,FUN_00119d7c);
  FUN_001343b0(uVar1);
                    /* WARNING: Subroutine does not return */
  FUN_00135a70(uVar2);
}



/* ------------------------------------------------------------
 * 00119a68  FUN_00119a68
 * undefined FUN_00119a68()
 * ------------------------------------------------------------ */

void FUN_00119a68(undefined8 *param_1)

{
  FUN_001196ec();
  *param_1 = &UNK_0013dd70;
  return;
}



/* ------------------------------------------------------------
 * 00119aa0  FUN_00119aa0
 * undefined FUN_00119aa0()
 * ------------------------------------------------------------ */

undefined * FUN_00119aa0(void)

{
  return PTR_LAB_001452b0;
}



/* ------------------------------------------------------------
 * 00119ab4  FUN_00119ab4
 * undefined FUN_00119ab4()
 * ------------------------------------------------------------ */

void FUN_00119ab4(void)

{
  long *plVar1;
  ulong uVar2;
  long unaff_x19;
  
  plVar1 = (long *)FUN_00119ca0();
  if ((plVar1 != (long *)0x0) && (unaff_x19 = *plVar1, unaff_x19 != 0)) goto LAB_00119adc;
  do {
    FUN_00119b08(PTR_LAB_001452a8);
LAB_00119adc:
    uVar2 = FUN_001342a0(unaff_x19 + 0x60);
  } while ((uVar2 & 1) == 0);
  FUN_00119b08(*(undefined8 *)(unaff_x19 + 0x28));
                    /* WARNING: Subroutine does not return */
  FUN_00117e94();
}



/* ------------------------------------------------------------
 * 00119af4  FUN_00119af4
 * undefined FUN_00119af4()
 * ------------------------------------------------------------ */

undefined * FUN_00119af4(void)

{
  return PTR_LAB_001452a8;
}



/* ------------------------------------------------------------
 * 00119b08  FUN_00119b08
 * undefined FUN_00119b08()
 * ------------------------------------------------------------ */

void FUN_00119b08(code *param_1)

{
  (*param_1)();
  FUN_00119f34(&UNK_0010a52a);
  FUN_00134314();
  FUN_00119f34(&UNK_0010ac01);
                    /* WARNING: Subroutine does not return */
  FUN_00117e94();
}



/* ------------------------------------------------------------
 * 00119b38  FUN_00119b38
 * undefined FUN_00119b38()
 * ------------------------------------------------------------ */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_00119b38(void)

{
  return _DAT_00145368;
}



/* ------------------------------------------------------------
 * 00119c60  FUN_00119c60
 * undefined FUN_00119c60()
 * ------------------------------------------------------------ */

void FUN_00119c60(void)

{
  puRam00000000001452b8 = &UNK_0010ac33;
                    /* WARNING: Subroutine does not return */
  FUN_00119ab4();
}



/* ------------------------------------------------------------
 * 00119c7c  FUN_00119c7c
 * undefined FUN_00119c7c()
 * ------------------------------------------------------------ */

void FUN_00119c7c(void)

{
  FUN_001350b8(0x1452c0);
  return;
}



/* ------------------------------------------------------------
 * 00119ca0  FUN_00119ca0
 * undefined FUN_00119ca0()
 * ------------------------------------------------------------ */

void FUN_00119ca0(void)

{
  FUN_001350b8(0x1452c0);
  return;
}



/* ------------------------------------------------------------
 * 00119cc4  FUN_00119cc4
 * undefined FUN_00119cc4()
 * ------------------------------------------------------------ */

void FUN_00119cc4(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00119ccc  FUN_00119ccc
 * undefined FUN_00119ccc()
 * ------------------------------------------------------------ */

void FUN_00119ccc(undefined8 *param_1)

{
  *param_1 = &UNK_0013dc78;
  return;
}



/* ------------------------------------------------------------
 * 00119ce4  FUN_00119ce4
 * undefined FUN_00119ce4()
 * ------------------------------------------------------------ */

void FUN_00119ce4(undefined8 param_1)

{
  FUN_00119cc4();
  free(param_1,8);
  return;
}



/* ------------------------------------------------------------
 * 00119d14  FUN_00119d14
 * undefined FUN_00119d14()
 * ------------------------------------------------------------ */

undefined * FUN_00119d14(void)

{
  return &UNK_0010a703;
}



/* ------------------------------------------------------------
 * 00119d24  FUN_00119d24
 * undefined FUN_00119d24()
 * ------------------------------------------------------------ */

void FUN_00119d24(undefined8 *param_1)

{
  *param_1 = &UNK_0013dca0;
  return;
}



/* ------------------------------------------------------------
 * 00119d3c  FUN_00119d3c
 * undefined FUN_00119d3c()
 * ------------------------------------------------------------ */

void FUN_00119d3c(undefined8 param_1)

{
  FUN_00119cc4();
  free(param_1,8);
  return;
}



/* ------------------------------------------------------------
 * 00119d6c  FUN_00119d6c
 * undefined FUN_00119d6c()
 * ------------------------------------------------------------ */

undefined * FUN_00119d6c(void)

{
  return &UNK_0010a2a4;
}



/* ------------------------------------------------------------
 * 00119d7c  FUN_00119d7c
 * undefined FUN_00119d7c()
 * ------------------------------------------------------------ */

void FUN_00119d7c(undefined8 *param_1)

{
  int iVar1;
  long lVar2;
  
  lVar2 = param_1[1];
  *param_1 = &UNK_0013dd08;
  iVar1 = FUN_001356c0(0xffffffff,lVar2 + -8);
  if (iVar1 + -1 < 0) {
    free(lVar2 + -0x18);
  }
  FUN_00119cc4(param_1);
  return;
}



/* ------------------------------------------------------------
 * 00119dd4  FUN_00119dd4
 * undefined FUN_00119dd4()
 * ------------------------------------------------------------ */

void FUN_00119dd4(undefined8 param_1)

{
  FUN_00119d7c();
  free(param_1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 00119e04  FUN_00119e04
 * undefined FUN_00119e04()
 * ------------------------------------------------------------ */

undefined8 FUN_00119e04(long param_1)

{
  return *(undefined8 *)(param_1 + 8);
}



/* ------------------------------------------------------------
 * 00119e10  FUN_00119e10
 * undefined FUN_00119e10()
 * ------------------------------------------------------------ */

void FUN_00119e10(undefined8 *param_1)

{
  int iVar1;
  long lVar2;
  
  lVar2 = param_1[1];
  *param_1 = &UNK_0013dd30;
  iVar1 = FUN_001356c0(0xffffffff,lVar2 + -8);
  if (iVar1 + -1 < 0) {
    free(lVar2 + -0x18);
  }
  FUN_00119cc4(param_1);
  return;
}



/* ------------------------------------------------------------
 * 00119e68  FUN_00119e68
 * undefined FUN_00119e68()
 * ------------------------------------------------------------ */

void FUN_00119e68(undefined8 param_1)

{
  FUN_00119e10();
  free(param_1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 00119e98  FUN_00119e98
 * undefined FUN_00119e98()
 * ------------------------------------------------------------ */

undefined8 FUN_00119e98(long param_1)

{
  return *(undefined8 *)(param_1 + 8);
}



/* ------------------------------------------------------------
 * 00119ea4  FUN_00119ea4
 * undefined FUN_00119ea4()
 * ------------------------------------------------------------ */

void FUN_00119ea4(undefined8 param_1)

{
  FUN_00119d7c();
  free(param_1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 00119ed4  FUN_00119ed4
 * undefined FUN_00119ed4()
 * ------------------------------------------------------------ */

void FUN_00119ed4(undefined8 param_1)

{
  FUN_00119d7c();
  free(param_1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 00119f34  FUN_00119f34
 * undefined FUN_00119f34()
 * ------------------------------------------------------------ */

void FUN_00119f34(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  undefined1 auStack_f0 [8];
  undefined8 local_e8;
  undefined8 uStack_e0;
  undefined8 local_d8;
  undefined8 uStack_d0;
  undefined8 local_c8;
  undefined8 uStack_c0;
  undefined8 local_b8;
  undefined1 *local_b0;
  undefined1 **ppuStack_a8;
  undefined1 *puStack_a0;
  undefined8 uStack_98;
  undefined1 *local_90;
  undefined1 **ppuStack_88;
  undefined1 *puStack_80;
  undefined8 uStack_78;
  undefined8 local_38;
  
  local_e8 = param_2;
  uStack_e0 = param_3;
  local_d8 = param_4;
  uStack_d0 = param_5;
  local_c8 = param_6;
  uStack_c0 = param_7;
  local_b8 = param_8;
  fwrite(&UNK_0010b71c,0xb,1,0x1462f0);
  uStack_78 = 0xffffff80ffffffc8;
  local_90 = (undefined1 *)register0x00000008;
  ppuStack_88 = &local_b0;
  puStack_80 = auStack_f0;
  vfprintf(0x1462f0,param_1,&local_90);
  fputc(10,0x1462f0);
  uStack_98 = 0xffffff80ffffffc8;
  local_b0 = (undefined1 *)register0x00000008;
  ppuStack_a8 = &local_b0;
  puStack_a0 = auStack_f0;
  vasprintf(&local_38,param_1,&local_b0);
  android_set_abort_message(local_38);
  openlog(&UNK_0010b6a6,0,0);
  syslog(2,&UNK_0010a986,local_38);
  closelog();
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 0011a040  FUN_0011a040
 * undefined FUN_0011a040()
 * ------------------------------------------------------------ */

void FUN_0011a040(void)

{
  return;
}



/* ------------------------------------------------------------
 * 0011a048  FUN_0011a048
 * undefined FUN_0011a048()
 * ------------------------------------------------------------ */

void FUN_0011a048(void)

{
  return;
}



/* ------------------------------------------------------------
 * 0011a050  FUN_0011a050
 * undefined FUN_0011a050()
 * ------------------------------------------------------------ */

void FUN_0011a050(undefined8 param_1)

{
  FUN_0011a9e8();
  free(param_1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 0011a080  FUN_0011a080
 * undefined FUN_0011a080()
 * ------------------------------------------------------------ */

void FUN_0011a080(undefined8 param_1)

{
  FUN_0011a9e8();
  free(param_1,0x18);
  return;
}



/* ------------------------------------------------------------
 * 0011a3a8  FUN_0011a3a8
 * undefined FUN_0011a3a8()
 * ------------------------------------------------------------ */

void FUN_0011a3a8(long param_1,long param_2,long param_3,undefined4 param_4)

{
  if (*(long *)(param_1 + 8) == *(long *)(*(long *)(param_2 + 0x10) + 8)) {
    if (*(int *)(param_2 + 0x3c) == 0) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      *(undefined4 *)(param_2 + 0x3c) = 1;
      *(long *)(param_2 + 0x20) = param_3;
      *(undefined8 *)(param_2 + 0x28) = *(undefined8 *)(param_2 + 0x50);
      return;
    }
    if ((*(long *)(param_2 + 0x28) != *(long *)(param_2 + 0x50)) ||
       (*(long *)(param_2 + 0x20) != param_3)) {
      *(int *)(param_2 + 0x3c) = *(int *)(param_2 + 0x3c) + 1;
      *(undefined4 *)(param_2 + 0x30) = 2;
      *(undefined1 *)(param_2 + 0x4e) = 1;
      return;
    }
    if (*(int *)(param_2 + 0x30) == 2) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      return;
    }
  }
  return;
}



/* ------------------------------------------------------------
 * 0011a430  FUN_0011a430
 * undefined FUN_0011a430()
 * ------------------------------------------------------------ */

void FUN_0011a430(long param_1,long param_2,long param_3,undefined4 param_4)

{
  if (*(long *)(param_1 + 8) != *(long *)(*(long *)(param_2 + 0x10) + 8)) {
                    /* WARNING: Could not recover jumptable at 0x0011a454. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (**(code **)(**(long **)(param_1 + 0x10) + 0x38))();
    return;
  }
  if (*(int *)(param_2 + 0x3c) == 0) {
    *(undefined4 *)(param_2 + 0x30) = param_4;
    *(undefined4 *)(param_2 + 0x3c) = 1;
    *(long *)(param_2 + 0x20) = param_3;
    *(undefined8 *)(param_2 + 0x28) = *(undefined8 *)(param_2 + 0x50);
    return;
  }
  if ((*(long *)(param_2 + 0x28) == *(long *)(param_2 + 0x50)) &&
     (*(long *)(param_2 + 0x20) == param_3)) {
    if (*(int *)(param_2 + 0x30) == 2) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      return;
    }
  }
  else {
    *(int *)(param_2 + 0x3c) = *(int *)(param_2 + 0x3c) + 1;
    *(undefined4 *)(param_2 + 0x30) = 2;
    *(undefined1 *)(param_2 + 0x4e) = 1;
  }
  return;
}



/* ------------------------------------------------------------
 * 0011a4c4  FUN_0011a4c4
 * undefined FUN_0011a4c4()
 * ------------------------------------------------------------ */

void FUN_0011a4c4(long param_1,long *param_2,long param_3,ulong param_4,uint param_5)

{
  int iVar1;
  long lVar2;
  undefined8 uVar3;
  
  lVar2 = param_2[2];
  if ((param_5 & 1) == 0) {
    if (*(long *)(param_1 + 8) != *(long *)(lVar2 + 8)) {
      if (*(long *)(param_1 + 8) != *(long *)(*param_2 + 8)) {
LAB_0011a5c8:
                    /* WARNING: Could not recover jumptable at 0x0011a5f4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
        (**(code **)(**(long **)(param_1 + 0x10) + 0x30))
                  (*(long **)(param_1 + 0x10),param_2,param_3,param_4,param_5 & 1);
        return;
      }
LAB_0011a538:
      if ((param_3 == param_2[4]) || (param_3 == param_2[5])) {
        if ((int)param_4 == 1) {
          *(undefined4 *)(param_2 + 7) = 1;
          return;
        }
        return;
      }
      *(int *)(param_2 + 7) = (int)param_4;
      if (*(int *)((long)param_2 + 0x44) != 4) {
        *(undefined2 *)((long)param_2 + 0x4c) = 0;
        (**(code **)(**(long **)(param_1 + 0x10) + 0x28))
                  (*(long **)(param_1 + 0x10),param_2,param_3,param_3,1,param_5 & 1);
        if (*(char *)((long)param_2 + 0x4d) == '\x01') {
          *(undefined4 *)((long)param_2 + 0x44) = 3;
          if ((*(byte *)((long)param_2 + 0x4c) & 1) != 0) {
            return;
          }
        }
        else {
          *(undefined4 *)((long)param_2 + 0x44) = 4;
        }
      }
      param_2[5] = param_3;
      *(int *)(param_2 + 8) = (int)param_2[8] + 1;
      if (*(int *)((long)param_2 + 0x3c) != 1) {
        return;
      }
      if ((int)param_2[6] == 2) {
        *(undefined1 *)((long)param_2 + 0x4e) = 1;
        return;
      }
      return;
    }
  }
  else if (param_1 != lVar2) {
    uVar3 = *(undefined8 *)(param_1 + 8);
    param_4 = param_4 & 0xffffffff;
    iVar1 = strcmp(uVar3,*(undefined8 *)(lVar2 + 8));
    if (iVar1 != 0) {
      if ((param_1 != *param_2) && (iVar1 = strcmp(uVar3,*(undefined8 *)(*param_2 + 8)), iVar1 != 0)
         ) goto LAB_0011a5c8;
      goto LAB_0011a538;
    }
  }
  if ((param_3 == param_2[1]) && (*(int *)((long)param_2 + 0x34) != 1)) {
    *(int *)((long)param_2 + 0x34) = (int)param_4;
  }
  return;
}



/* ------------------------------------------------------------
 * 0011a678  FUN_0011a678
 * undefined FUN_0011a678()
 * ------------------------------------------------------------ */

void FUN_0011a678(long param_1,long *param_2,long param_3,int param_4,uint param_5)

{
  int iVar1;
  long lVar2;
  undefined8 uVar3;
  
  lVar2 = param_2[2];
  if ((param_5 & 1) == 0) {
    if (*(long *)(param_1 + 8) != *(long *)(lVar2 + 8)) {
      if (*(long *)(param_1 + 8) != *(long *)(*param_2 + 8)) {
        return;
      }
LAB_0011a704:
      if ((param_3 == param_2[4]) || (param_3 == param_2[5])) {
        if (param_4 == 1) {
          *(undefined4 *)(param_2 + 7) = 1;
          return;
        }
        return;
      }
      *(int *)(param_2 + 7) = param_4;
      param_2[5] = param_3;
      *(int *)(param_2 + 8) = (int)param_2[8] + 1;
      if ((*(int *)((long)param_2 + 0x3c) == 1) && ((int)param_2[6] == 2)) {
        *(undefined1 *)((long)param_2 + 0x4e) = 1;
      }
      *(undefined4 *)((long)param_2 + 0x44) = 4;
      return;
    }
  }
  else if (param_1 != lVar2) {
    uVar3 = *(undefined8 *)(param_1 + 8);
    iVar1 = strcmp(uVar3,*(undefined8 *)(lVar2 + 8));
    if (iVar1 != 0) {
      if ((param_1 != *param_2) && (iVar1 = strcmp(uVar3,*(undefined8 *)(*param_2 + 8)), iVar1 != 0)
         ) {
        return;
      }
      goto LAB_0011a704;
    }
  }
  if ((param_3 == param_2[1]) && (*(int *)((long)param_2 + 0x34) != 1)) {
    *(int *)((long)param_2 + 0x34) = param_4;
  }
  return;
}



/* ------------------------------------------------------------
 * 0011a8e4  FUN_0011a8e4
 * undefined FUN_0011a8e4()
 * ------------------------------------------------------------ */

void FUN_0011a8e4(long param_1,long param_2,long param_3,long param_4,int param_5,uint param_6)

{
  int iVar1;
  long lVar2;
  
  lVar2 = *(long *)(param_2 + 0x10);
  if ((param_6 & 1) == 0) {
    if (*(long *)(param_1 + 8) != *(long *)(lVar2 + 8)) {
      return;
    }
  }
  else if ((param_1 != lVar2) &&
          (iVar1 = strcmp(*(undefined8 *)(param_1 + 8),*(undefined8 *)(lVar2 + 8)), iVar1 != 0)) {
    return;
  }
  *(undefined1 *)(param_2 + 0x4d) = 1;
  if (param_4 == *(long *)(param_2 + 8)) {
    *(undefined1 *)(param_2 + 0x4c) = 1;
    if (*(long *)(param_2 + 0x20) == 0) {
      *(long *)(param_2 + 0x20) = param_3;
      *(int *)(param_2 + 0x30) = param_5;
      *(undefined4 *)(param_2 + 0x3c) = 1;
      iVar1 = param_5;
    }
    else {
      if (*(long *)(param_2 + 0x20) != param_3) {
        *(int *)(param_2 + 0x3c) = *(int *)(param_2 + 0x3c) + 1;
        goto LAB_0011a9dc;
      }
      iVar1 = *(int *)(param_2 + 0x30);
      if (*(int *)(param_2 + 0x30) == 2) {
        *(int *)(param_2 + 0x30) = param_5;
        iVar1 = param_5;
      }
    }
    if ((iVar1 == 1) && (*(int *)(param_2 + 0x48) == 1)) {
LAB_0011a9dc:
      *(undefined1 *)(param_2 + 0x4e) = 1;
      return;
    }
  }
  return;
}



/* ------------------------------------------------------------
 * 0011a9e8  FUN_0011a9e8
 * undefined FUN_0011a9e8()
 * ------------------------------------------------------------ */

void FUN_0011a9e8(void)

{
  return;
}



/* ------------------------------------------------------------
 * 0011a9f0  FUN_0011a9f0
 * undefined FUN_0011a9f0()
 * ------------------------------------------------------------ */

long FUN_0011a9f0(byte *param_1,long param_2,ulong *param_3,undefined4 *param_4)

{
  byte *pbVar1;
  long *plVar2;
  bool bVar3;
  ulong uVar4;
  long *plVar5;
  long *plVar6;
  undefined4 uVar7;
  long lVar8;
  long lVar9;
  byte bVar10;
  byte *pbVar11;
  long local_13d8;
  ulong local_13d0;
  ulong local_13c8;
  undefined8 local_13c0;
  undefined4 local_13b8;
  byte *local_13b0;
  byte *local_13a8;
  undefined8 *local_13a0;
  undefined8 *puStack_1398;
  undefined8 **local_1390;
  undefined8 local_1388;
  undefined8 uStack_1380;
  undefined8 local_1378;
  undefined8 uStack_1370;
  undefined8 local_1368;
  undefined8 uStack_1360;
  undefined8 local_1358;
  undefined8 uStack_1350;
  undefined8 local_1348;
  undefined8 uStack_1340;
  undefined8 local_1338;
  undefined8 uStack_1330;
  undefined8 local_1328;
  undefined8 uStack_1320;
  undefined8 local_1318;
  undefined8 uStack_1310;
  undefined8 local_1308;
  undefined8 uStack_1300;
  undefined8 local_12f8;
  undefined8 uStack_12f0;
  undefined8 local_12e8;
  undefined8 uStack_12e0;
  undefined8 local_12d8;
  undefined8 uStack_12d0;
  undefined8 local_12c8;
  undefined8 uStack_12c0;
  undefined8 local_12b8;
  undefined8 uStack_12b0;
  undefined8 local_12a8;
  undefined8 uStack_12a0;
  undefined8 uStack_1298;
  undefined8 uStack_1290;
  undefined8 *local_1288;
  undefined8 *puStack_1280;
  undefined8 **local_1278;
  undefined8 local_1270;
  undefined8 uStack_1268;
  undefined8 uStack_1260;
  undefined8 uStack_1258;
  undefined8 local_1250;
  undefined8 uStack_1248;
  undefined8 uStack_1240;
  undefined8 uStack_1238;
  undefined8 local_1230;
  undefined8 uStack_1228;
  undefined8 uStack_1220;
  undefined8 uStack_1218;
  undefined8 local_1210;
  undefined8 uStack_1208;
  undefined8 uStack_1200;
  undefined8 uStack_11f8;
  undefined8 local_11f0;
  undefined8 uStack_11e8;
  undefined8 uStack_11e0;
  undefined8 uStack_11d8;
  undefined8 local_11d0;
  undefined8 uStack_11c8;
  undefined8 uStack_11c0;
  undefined8 uStack_11b8;
  undefined8 local_11b0;
  undefined8 uStack_11a8;
  undefined8 uStack_11a0;
  undefined8 uStack_1198;
  undefined8 local_1190;
  undefined8 uStack_1188;
  undefined8 uStack_1180;
  undefined8 uStack_1178;
  undefined8 *local_1170;
  undefined8 *local_1168;
  undefined8 **local_1160;
  undefined8 local_1158;
  undefined8 uStack_1150;
  undefined8 uStack_1148;
  undefined8 uStack_1140;
  undefined8 local_1138;
  undefined8 uStack_1130;
  undefined8 uStack_1128;
  undefined8 uStack_1120;
  undefined8 *local_1118;
  undefined8 *local_1110;
  undefined8 **local_1108;
  undefined8 local_1100;
  undefined8 uStack_10f8;
  undefined8 uStack_10f0;
  undefined8 uStack_10e8;
  undefined8 *local_10e0;
  undefined8 *local_10d8;
  undefined2 *local_10d0;
  undefined8 local_10c8;
  undefined8 uStack_10c0;
  undefined8 uStack_10b8;
  undefined8 uStack_10b0;
  undefined2 local_10a8;
  undefined1 local_10a6;
  undefined8 local_10a0;
  undefined8 local_1098;
  undefined4 local_1090;
  long local_1080;
  undefined8 uStack_1078;
  long *local_80;
  
  if ((param_1 == (byte *)0x0) || ((param_2 != 0 && (param_3 == (ulong *)0x0)))) {
    if (param_4 == (undefined4 *)0x0) {
      return 0;
    }
    *param_4 = 0xfffffffd;
    return 0;
  }
  uVar4 = strlen();
  local_13a8 = param_1 + uVar4;
  local_1390 = &local_1288;
  local_1278 = &local_1170;
  local_1160 = &local_1118;
  local_1108 = &local_10e0;
  local_10d0 = &local_10a8;
  local_10a8 = 1;
  uStack_12a0 = 0;
  local_12a8 = 0;
  uStack_1290 = 0;
  uStack_1298 = 0;
  uStack_1380 = 0;
  local_1388 = 0;
  uStack_1370 = 0;
  local_1378 = 0;
  uStack_1360 = 0;
  local_1368 = 0;
  uStack_1350 = 0;
  local_1358 = 0;
  uStack_1340 = 0;
  local_1348 = 0;
  uStack_1330 = 0;
  local_1338 = 0;
  uStack_1320 = 0;
  local_1328 = 0;
  uStack_1310 = 0;
  local_1318 = 0;
  uStack_1300 = 0;
  local_1308 = 0;
  uStack_12f0 = 0;
  local_12f8 = 0;
  uStack_12e0 = 0;
  local_12e8 = 0;
  uStack_12d0 = 0;
  local_12d8 = 0;
  uStack_12c0 = 0;
  local_12c8 = 0;
  uStack_12b0 = 0;
  local_12b8 = 0;
  uStack_1268 = 0;
  local_1270 = 0;
  uStack_1258 = 0;
  uStack_1260 = 0;
  uStack_1248 = 0;
  local_1250 = 0;
  uStack_1238 = 0;
  uStack_1240 = 0;
  uStack_1228 = 0;
  local_1230 = 0;
  uStack_1218 = 0;
  uStack_1220 = 0;
  uStack_1208 = 0;
  local_1210 = 0;
  uStack_11f8 = 0;
  uStack_1200 = 0;
  uStack_11e8 = 0;
  local_11f0 = 0;
  uStack_11d8 = 0;
  uStack_11e0 = 0;
  uStack_11c8 = 0;
  local_11d0 = 0;
  uStack_11b8 = 0;
  uStack_11c0 = 0;
  uStack_11a8 = 0;
  local_11b0 = 0;
  uStack_1198 = 0;
  uStack_11a0 = 0;
  uStack_1188 = 0;
  local_1190 = 0;
  uStack_1178 = 0;
  uStack_1180 = 0;
  uStack_1150 = 0;
  local_1158 = 0;
  uStack_1140 = 0;
  uStack_1148 = 0;
  uStack_1130 = 0;
  local_1138 = 0;
  uStack_1120 = 0;
  uStack_1128 = 0;
  uStack_10f8 = 0;
  local_1100 = 0;
  uStack_10e8 = 0;
  uStack_10f0 = 0;
  uStack_10c0 = 0;
  local_10c8 = 0;
  uStack_10b0 = 0;
  uStack_10b8 = 0;
  local_10a6 = 0;
  local_10a0 = 0xffffffffffffffff;
  local_1090 = 0;
  local_1098 = 0;
  uStack_1078 = 0;
  local_1080 = 0;
  local_13a0 = &local_1388;
  puStack_1398 = &local_1388;
  local_1288 = &local_1270;
  puStack_1280 = &local_1270;
  local_1170 = &local_1158;
  local_1168 = &local_1158;
  local_1118 = &local_1100;
  local_1110 = &local_1100;
  local_10e0 = &local_10c8;
  local_10d8 = &local_10c8;
  local_80 = &local_1080;
  if (uVar4 < 2) {
LAB_0011abd4:
    local_13b0 = param_1;
    plVar5 = (long *)FUN_0011bcac(&local_13b0);
    if (local_13a8 == local_13b0) {
LAB_0011aea0:
      if (plVar5 != (long *)0x0) goto LAB_0011aea4;
    }
LAB_0011abe8:
    uVar7 = 0xfffffffe;
    lVar9 = 0;
    uVar4 = local_13d0;
  }
  else {
    if (*(short *)param_1 != 0x5a5f) {
      if (uVar4 == 2) goto LAB_0011abd4;
      if (*(short *)param_1 == 0x5f5f && param_1[2] == 0x5a) {
        lVar9 = 3;
        goto LAB_0011acb8;
      }
      if (uVar4 < 4) goto LAB_0011abd4;
      if (*(int *)param_1 == 0x5a5f5f5f) {
        lVar9 = 4;
      }
      else {
        if ((uVar4 == 4) || (*(int *)param_1 != 0x5f5f5f5f || param_1[4] != 0x5a))
        goto LAB_0011abd4;
        lVar9 = 5;
      }
      local_13b0 = param_1 + lVar9;
      local_13d8 = FUN_0011b0e8(&local_13b0);
      plVar5 = (long *)0x0;
      if (local_13d8 != 0) {
        if ((0xc < (ulong)((long)local_13a8 - (long)local_13b0)) &&
           (*(long *)local_13b0 == 0x695f6b636f6c625f &&
            *(long *)(local_13b0 + 5) == 0x656b6f766e695f6b)) {
          pbVar1 = local_13b0 + 0xd;
          if ((pbVar1 == local_13a8) || (*pbVar1 != 0x5f)) {
            bVar10 = 0;
            local_13b0 = pbVar1;
          }
          else {
            bVar10 = 1;
            local_13b0 = local_13b0 + 0xe;
          }
          pbVar1 = local_13b0;
          if ((local_13a8 == local_13b0) || (*local_13b0 - 0x3a < 0xfffffff6)) {
            bVar3 = true;
          }
          else {
            do {
              if (*local_13b0 - 0x3a < 0xfffffff6) {
                pbVar11 = local_13b0;
                goto LAB_0011ae58;
              }
              local_13b0 = local_13b0 + 1;
            } while (local_13b0 != local_13a8);
            pbVar11 = local_13a8;
LAB_0011ae58:
            bVar3 = pbVar11 == pbVar1;
          }
          if (!(bool)(bVar10 & bVar3)) {
            if (local_13a8 != local_13b0) {
              if (*local_13b0 != 0x2e) goto LAB_0011ae9c;
              local_13b0 = local_13a8;
            }
            plVar5 = (long *)FUN_0011bbf8(&local_13b0,&UNK_0010b269,&local_13d8);
            goto LAB_0011aea0;
          }
        }
LAB_0011ae9c:
        plVar5 = (long *)0x0;
      }
      goto LAB_0011aea0;
    }
    lVar9 = 2;
LAB_0011acb8:
    local_13b0 = param_1 + lVar9;
    plVar6 = (long *)FUN_0011b0e8(&local_13b0);
    plVar2 = local_80;
    pbVar1 = local_13b0;
    if (plVar6 == (long *)0x0) goto LAB_0011abe8;
    lVar9 = (long)local_13a8 - (long)local_13b0;
    plVar5 = plVar6;
    if (lVar9 != 0) {
      if (*local_13b0 != 0x2e) goto LAB_0011abe8;
      lVar8 = local_80[1];
      if (lVar8 - 0xfc0U < 0xfffffffffffff00f || lVar8 == -0x31) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar8 = 0;
        *plVar5 = (long)plVar2;
        plVar5[1] = 0;
        local_80 = plVar5;
      }
      local_80[1] = lVar8 + 0x30;
      plVar5 = (long *)((long)local_80 + lVar8 + 0x10);
      *plVar5 = (long)&UNK_00140410;
      *(long **)((long)local_80 + lVar8 + 0x20) = plVar6;
      *(byte **)((long)local_80 + lVar8 + 0x28) = pbVar1;
      *(undefined1 *)((long)local_80 + lVar8 + 0x18) = 1;
      *(long *)((long)local_80 + lVar8 + 0x30) = lVar9;
      *(ushort *)((long)local_80 + lVar8 + 0x19) =
           *(ushort *)((long)local_80 + lVar8 + 0x19) & 0xf000 | 0x540;
      local_13b0 = local_13a8;
    }
LAB_0011aea4:
    if (param_2 == 0) {
      local_13c8 = 0;
    }
    else {
      local_13c8 = *param_3;
    }
    local_13d0 = 0;
    local_13b8 = 1;
    local_13c0 = 0xffffffffffffffff;
    local_13d8 = param_2;
    if (local_10e0 != local_10d8) {
      FUN_00119f34(&UNK_0010a01a,&UNK_0010b88c,0x18c,&UNK_0010a453);
LAB_0011af94:
                    /* WARNING: Subroutine does not return */
      abort();
    }
    (**(code **)(*plVar5 + 0x20))(plVar5,&local_13d8);
    if ((*(ushort *)((long)plVar5 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar5 + 0x28))(plVar5,&local_13d8);
    }
    uVar4 = local_13d0 + 1;
    if (local_13c8 < uVar4) {
      local_13c8 = local_13c8 * 2;
      if (local_13c8 <= local_13d0 + 0x3e1) {
        local_13c8 = local_13d0 + 0x3e1;
      }
      local_13d8 = realloc();
      if (local_13d8 == 0) goto LAB_0011af94;
      uVar4 = local_13d0 + 1;
    }
    *(undefined1 *)(local_13d8 + local_13d0) = 0;
    if (param_3 != (ulong *)0x0) {
      *param_3 = uVar4;
    }
    uVar7 = 0;
    lVar9 = local_13d8;
  }
  local_13d0 = uVar4;
  if (param_4 != (undefined4 *)0x0) {
    *param_4 = uVar7;
  }
  while (local_80 != (long *)0x0) {
    while (plVar5 = (long *)*local_80, bVar3 = local_80 != &local_1080, local_80 = plVar5, bVar3) {
      free();
      if (local_80 == (long *)0x0) goto LAB_0011ac28;
    }
  }
LAB_0011ac28:
  local_1080 = 0;
  uStack_1078 = 0;
  local_80 = &local_1080;
  if (local_10e0 != &local_10c8) {
    free();
  }
  if (local_1118 != &local_1100) {
    free();
  }
  if (local_1170 != &local_1158) {
    free();
  }
  if (local_1288 != &local_1270) {
    free();
  }
  if (local_13a0 != &local_1388) {
    free();
  }
  return lVar9;
}



/* ------------------------------------------------------------
 * 0011b088  FUN_0011b088
 * undefined FUN_0011b088()
 * ------------------------------------------------------------ */

undefined8 FUN_0011b088(long *param_1,undefined8 param_2,ulong param_3)

{
  long lVar1;
  int iVar2;
  undefined8 uVar3;
  
  lVar1 = *param_1;
  if (((ulong)(param_1[1] - lVar1) < param_3) || (iVar2 = memcmp(lVar1), iVar2 != 0)) {
    uVar3 = 0;
  }
  else {
    uVar3 = 1;
    *param_1 = lVar1 + param_3;
  }
  return uVar3;
}



/* ------------------------------------------------------------
 * 0011b0e8  FUN_0011b0e8
 * undefined FUN_0011b0e8()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011b0e8(long *param_1)

{
  byte bVar1;
  char cVar2;
  undefined1 uVar3;
  uint uVar4;
  undefined1 auVar5 [16];
  undefined1 auVar6 [16];
  undefined1 auVar7 [16];
  undefined1 auVar8 [16];
  bool bVar9;
  ulong uVar10;
  undefined8 *puVar11;
  undefined8 *puVar12;
  long lVar13;
  long extraout_x1;
  long lVar14;
  undefined *puVar15;
  byte *pbVar16;
  long lVar17;
  undefined8 *puVar18;
  char *pcVar19;
  long lVar20;
  ushort uVar21;
  char *pcVar22;
  byte *pbVar23;
  long *plVar24;
  long lVar25;
  ulong uVar26;
  long *plVar27;
  undefined8 uVar28;
  undefined1 auVar29 [16];
  undefined1 local_130 [16];
  undefined8 local_120;
  undefined1 local_118;
  ulong local_110;
  byte local_108;
  undefined1 auStack_100 [160];
  
  FUN_0011d460(auStack_100,param_1);
  auVar29._8_8_ = local_130._8_8_;
  auVar29._0_8_ = local_130._0_8_;
  pcVar22 = (char *)*param_1;
  pcVar19 = (char *)param_1[1];
  if (pcVar19 == pcVar22) {
LAB_0011b1b4:
    local_120 = (local_120 >> 0x10 & 0xffff) << 0x10;
    local_118 = 0;
    local_110 = param_1[0x5b] - param_1[0x5a] >> 3;
    local_108 = 0;
    puVar12 = (undefined8 *)FUN_0011d624(param_1,&local_120);
    puVar11 = puVar12;
    if (puVar12 == (undefined8 *)0x0) goto LAB_0011ba48;
    lVar14 = param_1[0x5a];
    uVar10 = param_1[0x5b] - lVar14 >> 3;
    lVar13 = uVar10 - local_110;
    if (local_110 <= uVar10 && lVar13 != 0) {
      if (((undefined8 *)param_1[0x53] == (undefined8 *)param_1[0x54]) ||
         (plVar24 = *(long **)param_1[0x53], plVar24 == (long *)0x0)) goto LAB_0011ba44;
      lVar20 = *plVar24;
      lVar17 = plVar24[1];
      plVar24 = (long *)(lVar14 + local_110 * 8);
      do {
        lVar25 = *plVar24;
        uVar26 = *(ulong *)(lVar25 + 0x10);
        if ((ulong)(lVar17 - lVar20 >> 3) <= uVar26) goto LAB_0011ba44;
        lVar13 = lVar13 + -1;
        plVar24 = plVar24 + 1;
        *(undefined8 *)(lVar25 + 0x18) = *(undefined8 *)(lVar20 + uVar26 * 8);
      } while (lVar13 != 0);
    }
    if (uVar10 < local_110) {
      FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0x86,&UNK_0010ad37);
      goto LAB_0011bb20;
    }
    pbVar16 = (byte *)*param_1;
    pbVar23 = (byte *)param_1[1];
    param_1[0x5b] = lVar14 + local_110 * 8;
    if ((pbVar23 == pbVar16) ||
       ((*pbVar16 - 0x2e < 0x32 &&
        ((1L << ((ulong)(*pbVar16 - 0x2e) & 0x3f) & 0x2000000800001U) != 0)))) goto LAB_0011ba48;
    if (((ulong)((long)pbVar23 - (long)pbVar16) < 0xd) ||
       (*(long *)pbVar16 != 0x6c62616e65396155 || *(long *)(pbVar16 + 5) != 0x4966695f656c6261)) {
      uVar28 = 0;
joined_r0x0011b854:
      if (((local_120 & 1) == 0) &&
         (local_120._1_1_ = (char)(local_120 >> 8), local_120._1_1_ == '\x01')) {
        lVar13 = FUN_0011bcac(param_1);
        if (lVar13 == 0) goto LAB_0011ba44;
      }
      else {
        lVar13 = 0;
      }
      pcVar22 = (char *)*param_1;
      pcVar19 = (char *)param_1[1];
      if ((pcVar22 == pcVar19) || (*pcVar22 != 'v')) {
        lVar14 = param_1[2];
        lVar20 = param_1[3];
        do {
          puVar11 = (undefined8 *)FUN_0011bcac(param_1);
          if (puVar11 == (undefined8 *)0x0) goto LAB_0011ba44;
          plVar24 = (long *)param_1[3];
          puVar18 = puVar11;
          if ((lVar20 - lVar14 == (long)plVar24 - param_1[2]) && ((local_108 & 1) != 0)) {
            plVar27 = (long *)param_1[0x266];
            lVar17 = plVar27[1];
            plVar24 = plVar27;
            if (lVar17 - 0xfd0U < 0xfffffffffffff00f || lVar17 == -0x21) {
              plVar24 = (long *)malloc(0x1000);
              if (plVar24 == (long *)0x0) goto LAB_0011bb20;
              lVar17 = 0;
              *plVar24 = (long)plVar27;
              plVar24[1] = 0;
              param_1[0x266] = (long)plVar24;
            }
            plVar24[1] = lVar17 + 0x20;
            puVar18 = (undefined8 *)((long)plVar24 + lVar17 + 0x10);
            *puVar18 = &UNK_00140320;
            *(undefined1 *)((long)plVar24 + lVar17 + 0x18) = 0x57;
            *(undefined8 **)((long)plVar24 + lVar17 + 0x20) = puVar11;
            *(ushort *)((long)plVar24 + lVar17 + 0x19) =
                 *(ushort *)((long)plVar24 + lVar17 + 0x19) & 0xf000 | 0x540;
            plVar24 = (long *)param_1[3];
          }
          if (plVar24 == (long *)param_1[4]) {
            plVar27 = (long *)param_1[2];
            lVar17 = (long)plVar24 - (long)plVar27;
            if (plVar27 == param_1 + 5) {
              lVar25 = malloc(lVar17 * 2);
              if (lVar25 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar24 != param_1 + 5) {
                memmove(lVar25,plVar27,lVar17);
              }
              param_1[2] = lVar25;
            }
            else {
              lVar25 = realloc(plVar27);
              param_1[2] = lVar25;
              if (lVar25 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar24 = (long *)(lVar25 + lVar17);
            param_1[4] = lVar25 + (lVar17 >> 2) * 8;
          }
          *plVar24 = (long)puVar18;
          param_1[3] = (long)(plVar24 + 1);
        } while (((byte *)param_1[1] != (byte *)*param_1) &&
                ((uVar4 = *(byte *)*param_1 - 0x2e, 0x31 < uVar4 ||
                 ((1L << ((ulong)uVar4 & 0x3f) & 0x2000800800001U) == 0))));
        auVar29 = FUN_0011e1f0(param_1,lVar20 - lVar14 >> 3);
        pcVar22 = (char *)*param_1;
        pcVar19 = (char *)param_1[1];
      }
      else {
        auVar29 = ZEXT816(0);
        pcVar22 = pcVar22 + 1;
        *param_1 = (long)pcVar22;
      }
      if ((pcVar22 == pcVar19) || (*pcVar22 != 'Q')) {
        lVar14 = 0;
      }
      else {
        uVar3 = *(undefined1 *)((long)param_1 + 0x30a);
        *param_1 = (long)(pcVar22 + 1);
        *(undefined1 *)((long)param_1 + 0x30a) = 1;
        lVar14 = FUN_00121148(param_1);
        *(undefined1 *)((long)param_1 + 0x30a) = uVar3;
        if (lVar14 == 0) goto LAB_0011ba44;
      }
      plVar27 = (long *)param_1[0x266];
      lVar20 = plVar27[1];
      plVar24 = plVar27;
      if (lVar20 - 4000U < 0xfffffffffffff00f || lVar20 == -0x51) {
        plVar24 = (long *)malloc(0x1000);
        if (plVar24 == (long *)0x0) {
LAB_0011bb20:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar20 = 0;
        *plVar24 = (long)plVar27;
        plVar24[1] = 0;
        param_1[0x266] = (long)plVar24;
      }
      plVar24[1] = lVar20 + 0x50;
      puVar11 = (undefined8 *)((long)plVar24 + lVar20 + 0x10);
      *puVar11 = &UNK_00140398;
      *(undefined1 *)((long)plVar24 + lVar20 + 0x18) = 0x13;
      *(long *)((long)plVar24 + lVar20 + 0x20) = lVar13;
      *(undefined8 **)((long)plVar24 + lVar20 + 0x28) = puVar12;
      *(undefined1 (*) [16])((long)plVar24 + lVar20 + 0x30) = auVar29;
      *(ushort *)((long)plVar24 + lVar20 + 0x19) =
           *(ushort *)((long)plVar24 + lVar20 + 0x19) & 0xf000 | 0x100;
      *(undefined8 *)((long)plVar24 + lVar20 + 0x40) = uVar28;
      *(long *)((long)plVar24 + lVar20 + 0x48) = lVar14;
      *(undefined4 *)((long)plVar24 + lVar20 + 0x50) = local_120._4_4_;
      *(undefined1 *)((long)plVar24 + lVar20 + 0x54) = local_118;
      goto LAB_0011ba48;
    }
    lVar13 = param_1[2];
    lVar14 = param_1[3];
    pbVar16 = pbVar16 + 0xd;
    *param_1 = (long)pbVar16;
    while( true ) {
      if ((pbVar16 != pbVar23) && (*pbVar16 == 0x45)) {
        *param_1 = (long)(pbVar16 + 1);
        local_130 = FUN_0011e1f0(param_1,lVar14 - lVar13 >> 3);
        uVar28 = FUN_0011e150(param_1,local_130);
        goto joined_r0x0011b854;
      }
      lVar20 = FUN_0011dd44(param_1);
      if (lVar20 == 0) break;
      plVar24 = (long *)param_1[3];
      if (plVar24 == (long *)param_1[4]) {
        plVar27 = (long *)param_1[2];
        lVar17 = (long)plVar24 - (long)plVar27;
        if (plVar27 == param_1 + 5) {
          lVar25 = malloc(lVar17 * 2);
          if (lVar25 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar24 != param_1 + 5) {
            memmove(lVar25,plVar27,lVar17);
          }
          param_1[2] = lVar25;
        }
        else {
          lVar25 = realloc(plVar27);
          param_1[2] = lVar25;
          if (lVar25 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar24 = (long *)(lVar25 + lVar17);
        param_1[4] = lVar25 + (lVar17 >> 2) * 8;
      }
      *plVar24 = lVar20;
      pbVar16 = (byte *)*param_1;
      pbVar23 = (byte *)param_1[1];
      param_1[3] = (long)(plVar24 + 1);
    }
  }
  else if (*pcVar22 == 'G') {
    if (1 < (ulong)((long)pcVar19 - (long)pcVar22)) {
      cVar2 = pcVar22[1];
      if (cVar2 == 'I') {
        *param_1 = (long)(pcVar22 + 2);
        local_120 = 0;
        uVar26 = FUN_0011eea0(param_1,&local_120);
        uVar10 = local_120;
        auVar5._8_8_ = local_130._8_8_;
        auVar5._0_8_ = local_130._0_8_;
        puVar11 = (undefined8 *)0x0;
        if (((uVar26 & 1) != 0) || (local_130 = auVar5, local_120 == 0)) goto LAB_0011ba48;
        plVar27 = (long *)param_1[0x266];
        lVar13 = plVar27[1];
        plVar24 = plVar27;
        if (lVar13 - 0xfc0U < 0xfffffffffffff00f || lVar13 == -0x31) {
          plVar24 = (long *)malloc(0x1000);
          if (plVar24 == (long *)0x0) goto LAB_0011bb20;
          lVar13 = 0;
          *plVar24 = (long)plVar27;
          plVar24[1] = 0;
          param_1[0x266] = (long)plVar24;
        }
        plVar24[1] = lVar13 + 0x30;
        puVar11 = (undefined8 *)((long)plVar24 + lVar13 + 0x10);
        *puVar11 = &UNK_0013df40;
        uVar21 = *(ushort *)((long)plVar24 + lVar13 + 0x19);
        uVar28 = 0x17;
        *(ulong *)((long)plVar24 + lVar13 + 0x30) = uVar10;
        *(undefined1 *)((long)plVar24 + lVar13 + 0x18) = 0x15;
        puVar15 = &UNK_0010aae8;
LAB_0011b58c:
        puVar11[2] = puVar15;
        puVar11[3] = uVar28;
        *(ushort *)((long)puVar11 + 9) = uVar21 & 0xf000 | 0x540;
        goto LAB_0011ba48;
      }
      if (cVar2 == 'R') {
        *param_1 = (long)(pcVar22 + 2);
        local_120 = FUN_0011d624(param_1,0);
        auVar8._8_8_ = local_130._8_8_;
        auVar8._0_8_ = local_130._0_8_;
        if (local_120 != 0) {
          pbVar16 = (byte *)*param_1;
          pbVar23 = (byte *)param_1[1];
          if (((pbVar23 == pbVar16) || (bVar1 = *pbVar16, bVar1 < 0x30)) ||
             ((0x39 < bVar1 && (0x19 < bVar1 - 0x41)))) {
            bVar9 = true;
            if (pbVar16 != pbVar23) goto LAB_0011b490;
LAB_0011b4e4:
            local_130 = auVar8;
            if (!bVar9) goto LAB_0011ba44;
          }
          else {
            do {
              bVar1 = *pbVar16;
              if ((bVar1 < 0x30) || ((0x39 < bVar1 && (0x19 < bVar1 - 0x41)))) break;
              pbVar16 = pbVar16 + 1;
              *param_1 = (long)pbVar16;
            } while (pbVar16 != pbVar23);
            bVar9 = false;
            if (pbVar16 == pbVar23) goto LAB_0011b4e4;
LAB_0011b490:
            if (*pbVar16 != 0x5f) goto LAB_0011b4e4;
            *param_1 = (long)(pbVar16 + 1);
          }
          puVar11 = (undefined8 *)FUN_0011edf0(param_1,&local_120);
          goto LAB_0011ba48;
        }
      }
      else {
        local_130 = auVar29;
        if (cVar2 == 'V') {
          *param_1 = (long)(pcVar22 + 2);
          lVar13 = FUN_0011d624(param_1,0);
          if (lVar13 != 0) {
            plVar27 = (long *)param_1[0x266];
            lVar14 = plVar27[1];
            plVar24 = plVar27;
            if (lVar14 - 0xfc0U < 0xfffffffffffff00f || lVar14 == -0x31) {
              plVar24 = (long *)malloc(0x1000);
              if (plVar24 == (long *)0x0) goto LAB_0011bb20;
              lVar14 = 0;
              *plVar24 = (long)plVar27;
              plVar24[1] = 0;
              param_1[0x266] = (long)plVar24;
            }
            plVar24[1] = lVar14 + 0x30;
            puVar11 = (undefined8 *)((long)plVar24 + lVar14 + 0x10);
            *puVar11 = &UNK_0013df40;
            uVar21 = *(ushort *)((long)plVar24 + lVar14 + 0x19);
            uVar28 = 0x13;
            *(long *)((long)plVar24 + lVar14 + 0x30) = lVar13;
            *(undefined1 *)((long)plVar24 + lVar14 + 0x18) = 0x15;
            puVar15 = &UNK_0010abc0;
            goto LAB_0011b58c;
          }
        }
      }
    }
  }
  else {
    if (*pcVar22 != 'T') goto LAB_0011b1b4;
    if ((ulong)((long)pcVar19 - (long)pcVar22) < 2) {
LAB_0011b618:
      pcVar22 = pcVar22 + 1;
      *param_1 = (long)pcVar22;
      if (pcVar19 == pcVar22) {
        bVar9 = false;
      }
      else {
        bVar9 = *pcVar22 == 'v';
      }
      uVar10 = FUN_0011e8a4(param_1);
      if ((uVar10 & 1) == 0) {
        local_120 = FUN_0011b0e8(param_1);
        if (local_120 != 0) {
          if (bVar9) {
            puVar11 = (undefined8 *)FUN_0011ec94();
          }
          else {
            puVar11 = (undefined8 *)FUN_0011ed44(param_1,&local_120);
          }
          goto LAB_0011ba48;
        }
      }
    }
    else {
      bVar1 = pcVar22[1];
      if (bVar1 < 0x53) {
        if (bVar1 < 0x48) {
          if (bVar1 == 0x41) {
            *param_1 = (long)(pcVar22 + 2);
            local_120 = FUN_0011dd44(param_1);
            if (local_120 != 0) {
              puVar11 = (undefined8 *)FUN_0011e534(param_1,&local_120);
              goto LAB_0011ba48;
            }
          }
          else {
            if (bVar1 != 0x43) goto LAB_0011b618;
            *param_1 = (long)(pcVar22 + 2);
            local_120 = FUN_0011bcac(param_1);
            if (local_120 != 0) {
              FUN_0011bb6c(param_1,1);
              auVar7._8_8_ = local_130._8_8_;
              auVar7._0_8_ = local_130._0_8_;
              auVar6._8_8_ = local_130._8_8_;
              auVar6._0_8_ = local_130._0_8_;
              if (((extraout_x1 != 0) &&
                  (pcVar22 = (char *)*param_1, local_130 = auVar6, pcVar22 != (char *)param_1[1]))
                 && (local_130 = auVar7, *pcVar22 == '_')) {
                *param_1 = (long)(pcVar22 + 1);
                local_130._0_8_ = FUN_0011bcac(param_1);
                if (local_130._0_8_ != 0) {
                  puVar11 = (undefined8 *)FUN_0011eb3c(param_1,local_130,&local_120);
                  goto LAB_0011ba48;
                }
              }
            }
          }
        }
        else if (bVar1 == 0x48) {
          *param_1 = (long)(pcVar22 + 2);
          local_120 = FUN_0011d624(param_1,0);
          if (local_120 != 0) {
            puVar11 = (undefined8 *)FUN_0011ebe4(param_1,&local_120);
            goto LAB_0011ba48;
          }
        }
        else {
          if (bVar1 != 0x49) goto LAB_0011b618;
          *param_1 = (long)(pcVar22 + 2);
          local_120 = FUN_0011bcac(param_1);
          if (local_120 != 0) {
            puVar11 = (undefined8 *)FUN_0011e744(param_1,&local_120);
            goto LAB_0011ba48;
          }
        }
      }
      else if (bVar1 < 0x56) {
        if (bVar1 == 0x53) {
          *param_1 = (long)(pcVar22 + 2);
          local_120 = FUN_0011bcac(param_1);
          if (local_120 != 0) {
            puVar11 = (undefined8 *)FUN_0011e7f4(param_1,&local_120);
            goto LAB_0011ba48;
          }
        }
        else {
          if (bVar1 != 0x54) goto LAB_0011b618;
          *param_1 = (long)(pcVar22 + 2);
          local_120 = FUN_0011bcac(param_1);
          if (local_120 != 0) {
            puVar11 = (undefined8 *)FUN_0011e694(param_1,&local_120);
            goto LAB_0011ba48;
          }
        }
      }
      else if (bVar1 == 0x56) {
        *param_1 = (long)(pcVar22 + 2);
        local_120 = FUN_0011bcac(param_1);
        if (local_120 != 0) {
          puVar11 = (undefined8 *)FUN_0011e5e4(param_1,&local_120);
          goto LAB_0011ba48;
        }
      }
      else if (bVar1 == 0x57) {
        *param_1 = (long)(pcVar22 + 2);
        local_120 = FUN_0011d624(param_1,0);
        if (local_120 != 0) {
          puVar11 = (undefined8 *)FUN_0011bbf8(param_1,&UNK_0010b000,&local_120);
          goto LAB_0011ba48;
        }
      }
      else {
        if (bVar1 != 99) goto LAB_0011b618;
        *param_1 = (long)(pcVar22 + 2);
        uVar10 = FUN_0011e8a4(param_1);
        if ((uVar10 & 1) == 0) {
          uVar10 = FUN_0011e8a4(param_1);
          if ((uVar10 & 1) == 0) {
            local_120 = FUN_0011b0e8(param_1);
            if (local_120 != 0) {
              puVar11 = (undefined8 *)FUN_0011ea8c(param_1,&local_120);
              goto LAB_0011ba48;
            }
          }
        }
      }
    }
  }
LAB_0011ba44:
  puVar11 = (undefined8 *)0x0;
LAB_0011ba48:
  FUN_0011e34c(auStack_100);
  return puVar11;
}



/* ------------------------------------------------------------
 * 0011bb6c  FUN_0011bb6c
 * undefined FUN_0011bb6c()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_0011bb6c(long *param_1,ulong param_2)

{
  byte *pbVar1;
  byte *pbVar2;
  undefined1 auVar3 [16];
  
  auVar3._0_8_ = (byte *)*param_1;
  pbVar1 = (byte *)param_1[1];
  pbVar2 = auVar3._0_8_;
  if ((((param_2 & 1) != 0) && (auVar3._0_8_ != pbVar1)) && (*auVar3._0_8_ == 0x6e)) {
    pbVar2 = auVar3._0_8_ + 1;
    *param_1 = (long)pbVar2;
  }
  if ((pbVar1 == pbVar2) || (*pbVar2 - 0x3a < 0xfffffff6)) {
    return ZEXT816(0);
  }
  do {
    if (*pbVar2 - 0x3a < 0xfffffff6) goto LAB_0011bbf0;
    pbVar2 = pbVar2 + 1;
    *param_1 = (long)pbVar2;
  } while (pbVar2 != pbVar1);
  pbVar2 = pbVar1;
LAB_0011bbf0:
  auVar3._8_8_ = (long)pbVar2 - (long)auVar3._0_8_;
  return auVar3;
}



/* ------------------------------------------------------------
 * 0011bbf8  FUN_0011bbf8
 * undefined FUN_0011bbf8()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011bbf8(long param_1,undefined8 param_2,undefined8 *param_3)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 *puVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar6[1];
  plVar1 = plVar6;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar1 = (long)plVar6;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar3 + 0x30;
  uVar2 = strlen(param_2);
  uVar4 = *param_3;
  puVar5 = (undefined8 *)((long)plVar1 + lVar3 + 0x10);
  *puVar5 = &UNK_0013df40;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x20) = param_2;
  *(undefined1 *)((long)plVar1 + lVar3 + 0x18) = 0x15;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x28) = uVar2;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x30) = uVar4;
  *(ushort *)((long)plVar1 + lVar3 + 0x19) =
       *(ushort *)((long)plVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar5;
}



/* ------------------------------------------------------------
 * 0011bcac  FUN_0011bcac
 * undefined FUN_0011bcac()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011bcac(long *param_1)

{
  char cVar1;
  byte bVar2;
  long *plVar3;
  undefined8 *puVar4;
  long lVar5;
  ulong uVar6;
  byte *pbVar7;
  ushort uVar8;
  undefined8 uVar9;
  char *pcVar10;
  undefined *puVar11;
  byte *pbVar12;
  uint uVar13;
  ulong uVar14;
  ulong uVar15;
  long lVar16;
  long *plVar17;
  undefined8 *local_58;
  undefined1 auStack_50 [16];
  ulong uStack_28;
  
  pcVar10 = (char *)*param_1;
  pbVar7 = (byte *)param_1[1];
  local_58 = (undefined8 *)0x0;
  uVar6 = (long)pbVar7 - (long)pcVar10;
  if (uVar6 == 0) goto code_r0x0011c6f0;
  cVar1 = *pcVar10;
  switch(cVar1) {
  case 'A':
    pbVar12 = (byte *)(pcVar10 + 1);
    uStack_28 = 0;
    *param_1 = (long)pbVar12;
    if (pbVar7 == pbVar12) {
code_r0x0011cc34:
      uVar6 = FUN_00121148(param_1);
      puVar4 = (undefined8 *)0x0;
      if (uVar6 == 0) goto joined_r0x0011cd34;
      pcVar10 = (char *)*param_1;
      if ((pcVar10 == (char *)param_1[1]) || (*pcVar10 != '_')) {
        return (undefined8 *)0x0;
      }
      pcVar10 = pcVar10 + 1;
      uStack_28 = uVar6;
    }
    else if (*pbVar12 - 0x3a < 0xfffffff6) {
      if (*pbVar12 != 0x5f) goto code_r0x0011cc34;
      pcVar10 = pcVar10 + 2;
    }
    else {
      auStack_50 = FUN_0011bb6c(param_1,0);
      uStack_28 = FUN_00120c9c(param_1,auStack_50);
      pcVar10 = (char *)*param_1;
      if (pcVar10 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar10 != '_') {
        return (undefined8 *)0x0;
      }
      pcVar10 = pcVar10 + 1;
    }
    *param_1 = (long)pcVar10;
    pbVar7 = (byte *)FUN_0011bcac(param_1);
    puVar4 = (undefined8 *)0x0;
    auStack_50._0_8_ = pbVar7;
    if (pbVar7 != (byte *)0x0) {
      puVar4 = (undefined8 *)func_0x001329a0(param_1,auStack_50,&uStack_28);
    }
    goto joined_r0x0011cd34;
  default:
    goto code_r0x0011c6f0;
  case 'C':
    *param_1 = (long)(pcVar10 + 1);
    auStack_50._0_8_ = FUN_0011bcac(param_1);
    if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    puVar4 = (undefined8 *)func_0x00131150(param_1,auStack_50);
    goto code_r0x0011c6fc;
  case 'D':
    if (uVar6 < 2) {
      return (undefined8 *)0x0;
    }
    cVar1 = pcVar10[1];
    puVar4 = (undefined8 *)0x0;
    switch(cVar1) {
    case 'A':
      if (uVar6 != 2) {
        bVar2 = pcVar10[2];
        *param_1 = (long)(pcVar10 + 3);
        if (0x6c < bVar2) {
          if (bVar2 == 0x6d) {
            puVar11 = &UNK_0010a18d;
code_r0x0011d308:
            plVar17 = (long *)param_1[0x266];
            lVar16 = plVar17[1];
            plVar3 = plVar17;
            if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
              plVar3 = (long *)malloc(0x1000);
              if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
                FUN_00119ab4();
              }
              lVar16 = 0;
              *plVar3 = (long)plVar17;
              plVar3[1] = 0;
              param_1[0x266] = (long)plVar3;
            }
            plVar3[1] = lVar16 + 0x20;
            uVar9 = strlen(puVar11);
            puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
            *puVar4 = &UNK_0013e040;
            *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
            *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
            *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
            *(ushort *)((long)plVar3 + lVar16 + 0x19) =
                 *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
            return puVar4;
          }
          if (bVar2 == 0x74) {
            puVar11 = &UNK_0010b776;
code_r0x0011d33c:
            plVar17 = (long *)param_1[0x266];
            lVar16 = plVar17[1];
            plVar3 = plVar17;
            if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
              plVar3 = (long *)malloc(0x1000);
              if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
                FUN_00119ab4();
              }
              lVar16 = 0;
              *plVar3 = (long)plVar17;
              plVar3[1] = 0;
              param_1[0x266] = (long)plVar3;
            }
            plVar3[1] = lVar16 + 0x20;
            uVar9 = strlen(puVar11);
            puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
            *puVar4 = &UNK_0013e040;
            *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
            *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
            *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
            *(ushort *)((long)plVar3 + lVar16 + 0x19) =
                 *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
            return puVar4;
          }
          if (bVar2 != 0x73) {
            return (undefined8 *)0x0;
          }
          puVar11 = &UNK_0010b6d2;
code_r0x0011d220:
          plVar17 = (long *)param_1[0x266];
          lVar16 = plVar17[1];
          plVar3 = plVar17;
          if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
            plVar3 = (long *)malloc(0x1000);
            if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
              FUN_00119ab4();
            }
            lVar16 = 0;
            *plVar3 = (long)plVar17;
            plVar3[1] = 0;
            param_1[0x266] = (long)plVar3;
          }
          plVar3[1] = lVar16 + 0x20;
          uVar9 = strlen(puVar11);
          puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
          *puVar4 = &UNK_0013e040;
          *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
          *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
          *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
          *(ushort *)((long)plVar3 + lVar16 + 0x19) =
               *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
          return puVar4;
        }
        if (bVar2 == 0x69) {
          puVar11 = &UNK_0010b671;
code_r0x0011d2e0:
          plVar17 = (long *)param_1[0x266];
          lVar16 = plVar17[1];
          plVar3 = plVar17;
          if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
            plVar3 = (long *)malloc(0x1000);
            if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
              FUN_00119ab4();
            }
            lVar16 = 0;
            *plVar3 = (long)plVar17;
            plVar3[1] = 0;
            param_1[0x266] = (long)plVar3;
          }
          plVar3[1] = lVar16 + 0x20;
          uVar9 = strlen(puVar11);
          puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
          *puVar4 = &UNK_0013e040;
          *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
          *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
          *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
          *(ushort *)((long)plVar3 + lVar16 + 0x19) =
               *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
          return puVar4;
        }
        if (bVar2 != 0x6a) {
          if (bVar2 != 0x6c) {
            return (undefined8 *)0x0;
          }
          puVar11 = &UNK_0010adca;
          goto code_r0x0011d1b4;
        }
        puVar11 = &UNK_0010a463;
        goto code_r0x0011cf8c;
      }
      goto code_r0x0011d054;
    case 'B':
    case 'U':
      pbVar12 = (byte *)(pcVar10 + 2);
      *param_1 = (long)pbVar12;
      uStack_28 = CONCAT71(uStack_28._1_7_,cVar1 == 'B');
      if ((pbVar7 == pbVar12) || (*pbVar12 - 0x3a < 0xfffffff6)) {
        auStack_50._0_8_ = FUN_00121148(param_1);
        if (auStack_50._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
      }
      else {
        auStack_50 = FUN_0011bb6c(param_1,0);
        lVar16 = FUN_00120c9c(param_1,auStack_50);
        auStack_50._0_8_ = lVar16;
      }
      pcVar10 = (char *)*param_1;
      if (pcVar10 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar10 == '_') {
        *param_1 = (long)(pcVar10 + 1);
        puVar4 = (undefined8 *)func_0x00130a90(param_1,auStack_50,&uStack_28);
        return puVar4;
      }
      return (undefined8 *)0x0;
    default:
      goto code_r0x0011cbcc;
    case 'F':
      *param_1 = (long)(pcVar10 + 2);
      uVar6 = FUN_0011b088(param_1,&UNK_0010a75b,3);
      if ((uVar6 & 1) == 0) {
        auStack_50 = FUN_0011bb6c(param_1,0);
        uVar9 = FUN_00120c9c(param_1,auStack_50);
        pcVar10 = (char *)*param_1;
        if ((pcVar10 == (char *)param_1[1]) || (*pcVar10 != '_')) {
          return (undefined8 *)0x0;
        }
        *param_1 = (long)(pcVar10 + 1);
        auStack_50._0_8_ = uVar9;
        puVar4 = (undefined8 *)func_0x00130740(param_1,auStack_50);
        return puVar4;
      }
      puVar11 = &UNK_0010b1f5;
code_r0x0011cf8c:
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(puVar11);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'K':
    case 'k':
      auStack_50._0_8_ = &UNK_0010b5ce;
      if (cVar1 != 'k') {
        auStack_50._0_8_ = &UNK_0010a006;
      }
      auStack_50._8_8_ = 5;
      if (cVar1 != 'k') {
        auStack_50._8_8_ = 0xf;
      }
      *param_1 = (long)(pcVar10 + 2);
      uStack_28 = FUN_0011d624(param_1,0);
      if (uStack_28 == 0) {
        return (undefined8 *)0x0;
      }
      puVar4 = (undefined8 *)func_0x00130b3c(param_1,&uStack_28,auStack_50);
      return puVar4;
    case 'O':
    case 'o':
    case 'w':
    case 'x':
      goto code_r0x0011c7c0;
    case 'R':
      if (uVar6 != 2) {
        bVar2 = pcVar10[2];
        *param_1 = (long)(pcVar10 + 3);
        if (0x6c < bVar2) {
          if (bVar2 == 0x6d) {
            puVar11 = &UNK_0010a32e;
            goto code_r0x0011d308;
          }
          if (bVar2 == 0x74) {
            puVar11 = &UNK_0010b3bb;
            goto code_r0x0011d33c;
          }
          if (bVar2 != 0x73) {
            return (undefined8 *)0x0;
          }
          puVar11 = &UNK_0010a41e;
          goto code_r0x0011d220;
        }
        if (bVar2 == 0x69) {
          puVar11 = &UNK_0010a327;
          goto code_r0x0011d2e0;
        }
        if (bVar2 != 0x6a) {
          if (bVar2 != 0x6c) {
            return (undefined8 *)0x0;
          }
          puVar11 = &UNK_0010ac7a;
          goto code_r0x0011d1b4;
        }
        puVar11 = &UNK_0010ab2b;
        goto code_r0x0011cf8c;
      }
code_r0x0011d054:
      pcVar10 = pcVar10 + 3;
code_r0x0011d058:
      *param_1 = (long)pcVar10;
      return (undefined8 *)0x0;
    case 'S':
      pbVar12 = (byte *)(pcVar10 + 2);
      uVar6 = (long)pbVar7 - (long)pbVar12;
      *param_1 = (long)pbVar12;
      if (pbVar7 == pbVar12) {
        return (undefined8 *)0x0;
      }
      if (uVar6 < 2) {
        return (undefined8 *)0x0;
      }
      if (*pbVar12 != 0x44) {
        return (undefined8 *)0x0;
      }
      if (pcVar10[3] == 'R') {
        if (2 < uVar6) {
          bVar2 = pcVar10[4];
          *param_1 = (long)(pcVar10 + 5);
          if (0x6c < bVar2) {
            if (bVar2 == 0x6d) {
              puVar11 = &UNK_0010a75f;
              goto code_r0x0011d3ec;
            }
            if (bVar2 == 0x74) {
              puVar11 = &UNK_0010b8f6;
              goto code_r0x0011d438;
            }
            if (bVar2 != 0x73) {
              return (undefined8 *)0x0;
            }
            puVar11 = &UNK_0010b205;
            goto code_r0x0011d3a0;
          }
          if (bVar2 != 0x69) {
            if (bVar2 != 0x6a) {
              if (bVar2 != 0x6c) {
                return (undefined8 *)0x0;
              }
              puVar11 = &UNK_0010a9f4;
              goto code_r0x0011d280;
            }
            puVar11 = &UNK_0010ac86;
            goto code_r0x0011d308;
          }
          puVar11 = &UNK_0010b911;
          goto code_r0x0011d1b4;
        }
      }
      else {
        if (pcVar10[3] != 'A') {
          return (undefined8 *)0x0;
        }
        if (2 < uVar6) {
          bVar2 = pcVar10[4];
          *param_1 = (long)(pcVar10 + 5);
          if (0x6c < bVar2) {
            if (bVar2 == 0x6d) {
              puVar11 = &UNK_0010a9da;
code_r0x0011d3ec:
              plVar17 = (long *)param_1[0x266];
              lVar16 = plVar17[1];
              plVar3 = plVar17;
              if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
                plVar3 = (long *)malloc(0x1000);
                if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
                  FUN_00119ab4();
                }
                lVar16 = 0;
                *plVar3 = (long)plVar17;
                plVar3[1] = 0;
                param_1[0x266] = (long)plVar3;
              }
              plVar3[1] = lVar16 + 0x20;
              uVar9 = strlen(puVar11);
              puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
              *puVar4 = &UNK_0013e040;
              *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
              *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
              *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
              *(ushort *)((long)plVar3 + lVar16 + 0x19) =
                   *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
              return puVar4;
            }
            if (bVar2 == 0x74) {
              puVar11 = &UNK_0010b5b3;
code_r0x0011d438:
              plVar17 = (long *)param_1[0x266];
              lVar16 = plVar17[1];
              plVar3 = plVar17;
              if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
                plVar3 = (long *)malloc(0x1000);
                if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
                  FUN_00119ab4();
                }
                lVar16 = 0;
                *plVar3 = (long)plVar17;
                plVar3[1] = 0;
                param_1[0x266] = (long)plVar3;
              }
              plVar3[1] = lVar16 + 0x20;
              uVar9 = strlen(puVar11);
              puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
              *puVar4 = &UNK_0013e040;
              *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
              *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
              *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
              *(ushort *)((long)plVar3 + lVar16 + 0x19) =
                   *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
              return puVar4;
            }
            if (bVar2 != 0x73) {
              return (undefined8 *)0x0;
            }
            puVar11 = &UNK_0010af7e;
code_r0x0011d3a0:
            plVar17 = (long *)param_1[0x266];
            lVar16 = plVar17[1];
            plVar3 = plVar17;
            if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
              plVar3 = (long *)malloc(0x1000);
              if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
                FUN_00119ab4();
              }
              lVar16 = 0;
              *plVar3 = (long)plVar17;
              plVar3[1] = 0;
              param_1[0x266] = (long)plVar3;
            }
            plVar3[1] = lVar16 + 0x20;
            uVar9 = strlen(puVar11);
            puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
            *puVar4 = &UNK_0013e040;
            *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
            *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
            *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
            *(ushort *)((long)plVar3 + lVar16 + 0x19) =
                 *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
            return puVar4;
          }
          if (bVar2 != 0x69) {
            if (bVar2 != 0x6a) {
              if (bVar2 != 0x6c) {
                return (undefined8 *)0x0;
              }
              puVar11 = &UNK_0010a68b;
code_r0x0011d280:
              plVar17 = (long *)param_1[0x266];
              lVar16 = plVar17[1];
              plVar3 = plVar17;
              if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
                plVar3 = (long *)malloc(0x1000);
                if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
                  FUN_00119ab4();
                }
                lVar16 = 0;
                *plVar3 = (long)plVar17;
                plVar3[1] = 0;
                param_1[0x266] = (long)plVar3;
              }
              plVar3[1] = lVar16 + 0x20;
              uVar9 = strlen(puVar11);
              puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
              *puVar4 = &UNK_0013e040;
              *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
              *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
              *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
              *(ushort *)((long)plVar3 + lVar16 + 0x19) =
                   *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
              return puVar4;
            }
            puVar11 = &UNK_0010b678;
            goto code_r0x0011d308;
          }
          puVar11 = &UNK_0010ab3b;
code_r0x0011d1b4:
          plVar17 = (long *)param_1[0x266];
          lVar16 = plVar17[1];
          plVar3 = plVar17;
          if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
            plVar3 = (long *)malloc(0x1000);
            if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
              FUN_00119ab4();
            }
            lVar16 = 0;
            *plVar3 = (long)plVar17;
            plVar3[1] = 0;
            param_1[0x266] = (long)plVar3;
          }
          plVar3[1] = lVar16 + 0x20;
          uVar9 = strlen(puVar11);
          puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
          *puVar4 = &UNK_0013e040;
          *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
          *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
          *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
          *(ushort *)((long)plVar3 + lVar16 + 0x19) =
               *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
          return puVar4;
        }
      }
      pcVar10 = pcVar10 + 5;
      goto code_r0x0011d058;
    case 'T':
    case 't':
      puVar4 = (undefined8 *)FUN_00120334(param_1);
      break;
    case 'a':
      puVar11 = &UNK_0010a112;
      goto code_r0x0011cfb8;
    case 'c':
      puVar11 = &UNK_0010a034;
      goto code_r0x0011cfec;
    case 'd':
      puVar11 = &UNK_0010b2ce;
      goto code_r0x0011d070;
    case 'e':
      *param_1 = (long)(pcVar10 + 2);
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(&UNK_0010a750);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = &UNK_0010a750;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'f':
      puVar11 = &UNK_0010af74;
code_r0x0011d070:
      *param_1 = (long)(pcVar10 + 2);
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(puVar11);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'h':
      puVar11 = &UNK_0010b2d8;
code_r0x0011cfb8:
      *param_1 = (long)(pcVar10 + 2);
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(puVar11);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'i':
      puVar11 = &UNK_0010ac9b;
      goto code_r0x0011d0a4;
    case 'n':
      puVar11 = &UNK_0010a34b;
code_r0x0011cfec:
      *param_1 = (long)(pcVar10 + 2);
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(puVar11);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'p':
      *param_1 = (long)(pcVar10 + 2);
      auStack_50._0_8_ = FUN_0011bcac(param_1);
      if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
      puVar4 = (undefined8 *)FUN_001245e0(param_1,auStack_50);
      goto code_r0x0011c6fc;
    case 's':
      puVar11 = &UNK_0010b78c;
code_r0x0011d0a4:
      *param_1 = (long)(pcVar10 + 2);
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(puVar11);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = puVar11;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'u':
      *param_1 = (long)(pcVar10 + 2);
      plVar17 = (long *)param_1[0x266];
      lVar16 = plVar17[1];
      plVar3 = plVar17;
      if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar16 = 0;
        *plVar3 = (long)plVar17;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar16 + 0x20;
      uVar9 = strlen(&UNK_0010a343);
      puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
      *(undefined **)((long)plVar3 + lVar16 + 0x20) = &UNK_0010a343;
      *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = uVar9;
      *(ushort *)((long)plVar3 + lVar16 + 0x19) =
           *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    case 'v':
      puVar4 = (undefined8 *)func_0x00130be8(param_1);
    }
    goto joined_r0x0011cd34;
  case 'F':
    goto code_r0x0011c7c0;
  case 'G':
    *param_1 = (long)(pcVar10 + 1);
    auStack_50._0_8_ = FUN_0011bcac(param_1);
    if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    puVar4 = (undefined8 *)func_0x00131200(param_1,auStack_50);
    goto code_r0x0011c6fc;
  case 'K':
  case 'V':
  case 'r':
    uVar14 = (ulong)(cVar1 == 'r');
    if (uVar14 < uVar6) {
      uVar13 = 1;
      if (cVar1 == 'r') {
        uVar13 = 2;
      }
      if (pcVar10[uVar14] != 'V') {
        uVar13 = (uint)(cVar1 == 'r');
      }
      uVar14 = (ulong)uVar13;
    }
    if (uVar14 < uVar6) {
      uVar13 = (uint)uVar14;
      if (pcVar10[uVar14] == 'K') {
        uVar13 = uVar13 + 1;
      }
      uVar14 = (ulong)uVar13;
    }
    if ((uVar6 <= uVar14) ||
       ((pcVar10[uVar14] != 'F' &&
        ((((pcVar10[uVar14] != 'D' || (uVar6 <= uVar14 + 1)) ||
          (0x29 < (byte)pcVar10[uVar14 + 1] - 0x4f)) ||
         ((1L << ((ulong)((byte)pcVar10[uVar14 + 1] - 0x4f) & 0x3f) & 0x30100000001U) == 0))))))
    goto code_r0x0011bdac;
    goto code_r0x0011c7c0;
  case 'M':
    *param_1 = (long)(pcVar10 + 1);
    auStack_50._0_8_ = FUN_0011bcac(param_1);
    puVar4 = (undefined8 *)0x0;
    if ((byte *)auStack_50._0_8_ != (byte *)0x0) {
      uStack_28 = FUN_0011bcac(param_1);
      puVar4 = (undefined8 *)0x0;
      if (uStack_28 != 0) {
        puVar4 = (undefined8 *)func_0x001333d8(param_1,auStack_50,&uStack_28);
      }
    }
    goto joined_r0x0011cd34;
  case 'O':
    *param_1 = (long)(pcVar10 + 1);
    auStack_50._0_8_ = FUN_0011bcac(param_1);
    if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    uStack_28 = CONCAT44(uStack_28._4_4_,1);
    goto code_r0x0011ca08;
  case 'P':
    *param_1 = (long)(pcVar10 + 1);
    auStack_50._0_8_ = FUN_0011bcac(param_1);
    if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    puVar4 = (undefined8 *)FUN_00130fe8(param_1,auStack_50);
    goto code_r0x0011c6fc;
  case 'R':
    *param_1 = (long)(pcVar10 + 1);
    auStack_50._0_8_ = FUN_0011bcac(param_1);
    if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    uStack_28 = uStack_28 & 0xffffffff00000000;
code_r0x0011ca08:
    puVar4 = (undefined8 *)FUN_00131094(param_1,auStack_50,&uStack_28);
    goto code_r0x0011c6fc;
  case 'S':
    if ((uVar6 < 2) || (pcVar10[1] != 't')) {
      uStack_28 = (ulong)uStack_28._1_7_ << 8;
      puVar4 = (undefined8 *)FUN_0011f888(param_1,0,&uStack_28);
      if (puVar4 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      local_58 = puVar4;
      if (((char *)param_1[1] == (char *)*param_1) || (*(char *)*param_1 != 'I')) {
joined_r0x0011ccdc:
        if ((uStack_28 & 1) != 0) {
          return puVar4;
        }
        goto code_r0x0011c6fc;
      }
      if ((uStack_28 & 1) == 0) {
        FUN_0011e07c(param_1 + 0x25,&local_58);
      }
      else if ((*(byte *)(param_1 + 0x61) & 1) == 0) goto joined_r0x0011ccdc;
      auStack_50._0_8_ = FUN_0011f9f8(param_1,0);
      if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
code_r0x0011cd04:
      puVar4 = (undefined8 *)FUN_0011fec4(param_1,&local_58,auStack_50);
      goto code_r0x0011c6fc;
    }
    goto code_r0x0011c6f0;
  case 'T':
    if (((uVar6 < 2) || (0x10 < (byte)pcVar10[1] - 0x65)) ||
       ((1 << (ulong)((byte)pcVar10[1] - 0x65 & 0x1f) & 0x14001U) == 0)) {
      puVar4 = (undefined8 *)FUN_0011ff6c(param_1);
      if (puVar4 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      local_58 = puVar4;
      if ((((char)param_1[0x61] != '\x01') || ((char *)param_1[1] == (char *)*param_1)) ||
         (*(char *)*param_1 != 'I')) goto code_r0x0011c6fc;
      FUN_0011e07c(param_1 + 0x25,&local_58);
      auStack_50._0_8_ = FUN_0011f9f8(param_1,0);
      if ((byte *)auStack_50._0_8_ == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
      goto code_r0x0011cd04;
    }
code_r0x0011c6f0:
    puVar4 = (undefined8 *)FUN_00130e9c(param_1);
    goto joined_r0x0011cd34;
  case 'U':
code_r0x0011bdac:
    puVar4 = (undefined8 *)func_0x0012fe08(param_1);
joined_r0x0011cd34:
    if (puVar4 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
code_r0x0011c6fc:
    plVar3 = (long *)param_1[0x26];
    if (plVar3 == (long *)param_1[0x27]) {
      plVar17 = (long *)param_1[0x25];
      lVar16 = (long)plVar3 - (long)plVar17;
      if (plVar17 == param_1 + 0x28) {
        lVar5 = malloc(lVar16 * 2);
        if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        if (plVar3 != plVar17) {
          memmove(lVar5,plVar17,lVar16);
        }
        param_1[0x25] = lVar5;
      }
      else {
        lVar5 = realloc(plVar17);
        param_1[0x25] = lVar5;
        if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      plVar3 = (long *)(lVar5 + lVar16);
      param_1[0x27] = lVar5 + (lVar16 >> 2) * 8;
    }
    *plVar3 = (long)puVar4;
    param_1[0x26] = (long)(plVar3 + 1);
    return puVar4;
  case 'a':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) {
code_r0x0011d458:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010b2b3;
    goto code_r0x0011cb34;
  case 'b':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a419;
    goto code_r0x0011cbb4;
  case 'c':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010ac58;
    goto code_r0x0011cbb4;
  case 'd':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a9d3;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 6;
    break;
  case 'e':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a457;
code_r0x0011cb34:
    *(ushort *)((long)puVar4 + 9) = uVar8 & 0xf000 | 0x540;
    uVar9 = 0xb;
    break;
  case 'f':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010b498;
    goto code_r0x0011c5ac;
  case 'g':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a029;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 10;
    break;
  case 'h':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010abe7;
    goto code_r0x0011c83c;
  case 'i':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010ac76;
    goto code_r0x0011c490;
  case 'j':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010b162;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 0xc;
    break;
  case 'l':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a024;
    goto code_r0x0011cbb4;
  case 'm':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010b663;
code_r0x0011c83c:
    *(ushort *)((long)puVar4 + 9) = uVar8 & 0xf000 | 0x540;
    uVar9 = 0xd;
    break;
  case 'n':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    *(undefined **)((long)plVar3 + lVar16 + 0x20) = &UNK_0010a184;
    *(undefined8 *)((long)plVar3 + lVar16 + 0x28) = 8;
    return puVar4;
  case 'o':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a8ad;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 0x11;
    break;
  case 's':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a8a7;
code_r0x0011c5ac:
    *(ushort *)((long)puVar4 + 9) = uVar8 & 0xf000 | 0x540;
    uVar9 = 5;
    break;
  case 't':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_00109fde;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 0xe;
    break;
  case 'u':
    pbVar12 = (byte *)(pcVar10 + 1);
    *param_1 = (long)pbVar12;
    if (pbVar7 == pbVar12) {
      return (undefined8 *)0x0;
    }
    if (*pbVar12 - 0x3a < 0xfffffff6) {
      return (undefined8 *)0x0;
    }
    auStack_50._8_8_ = 0;
    lVar16 = 0;
    do {
      lVar5 = lVar16;
      uVar15 = auStack_50._8_8_;
      auStack_50._0_8_ = pcVar10 + lVar5 + 2;
      *param_1 = auStack_50._0_8_;
      uVar14 = (ulong)(byte)pcVar10[lVar5 + 1];
      auStack_50._8_8_ = (uVar14 + uVar15 * 10) - 0x30;
      if ((byte *)auStack_50._0_8_ == pbVar7) break;
      lVar16 = lVar5 + 1;
    } while (*(byte *)auStack_50._0_8_ - 0x30 < 10);
    if ((uVar6 - lVar5) - 2 < (ulong)auStack_50._8_8_) {
      return (undefined8 *)0x0;
    }
    pbVar12 = (byte *)(pcVar10 + uVar14 + uVar15 * 10 + lVar5 + -0x2e);
    *param_1 = (long)pbVar12;
    if (auStack_50._8_8_ == 0) {
      return (undefined8 *)0x0;
    }
    if ((pbVar12 == pbVar7) || (*pbVar12 != 0x49)) {
      puVar4 = (undefined8 *)FUN_0011f5f8(param_1,auStack_50);
    }
    else {
      *param_1 = (long)(pcVar10 + uVar14 + uVar15 * 10 + lVar5 + -0x2d);
      uStack_28 = FUN_0011bcac(param_1);
      if (uStack_28 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar10 = (char *)*param_1;
      if (pcVar10 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar10 != 'E') {
        return (undefined8 *)0x0;
      }
      *param_1 = (long)(pcVar10 + 1);
      puVar4 = (undefined8 *)func_0x00130694(param_1,auStack_50,&uStack_28);
    }
    goto code_r0x0011c6fc;
  case 'v':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010b65e;
code_r0x0011cbb4:
    *(ushort *)((long)puVar4 + 9) = uVar8 & 0xf000 | 0x540;
    uVar9 = 4;
    break;
  case 'w':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_00109fd6;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 7;
    break;
  case 'x':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010b2c4;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 9;
    break;
  case 'y':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_00109ff3;
    *(ushort *)((long)plVar3 + lVar16 + 0x19) =
         *(ushort *)((long)plVar3 + lVar16 + 0x19) & 0xf000 | 0x540;
    uVar9 = 0x12;
    break;
  case 'z':
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar10 + 1);
    lVar16 = plVar17[1];
    plVar3 = plVar17;
    if (lVar16 - 0xfd0U < 0xfffffffffffff00f || lVar16 == -0x21) {
      plVar3 = (long *)malloc(0x1000);
      if (plVar3 == (long *)0x0) goto code_r0x0011d458;
      lVar16 = 0;
      *plVar3 = (long)plVar17;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
    }
    plVar3[1] = lVar16 + 0x20;
    puVar4 = (undefined8 *)((long)plVar3 + lVar16 + 0x10);
    *puVar4 = &UNK_0013e040;
    uVar8 = *(ushort *)((long)plVar3 + lVar16 + 0x19);
    *(undefined1 *)((long)plVar3 + lVar16 + 0x18) = 8;
    puVar11 = &UNK_0010a74c;
code_r0x0011c490:
    *(ushort *)((long)puVar4 + 9) = uVar8 & 0xf000 | 0x540;
    uVar9 = 3;
  }
  puVar4[2] = puVar11;
  puVar4[3] = uVar9;
code_r0x0011cbcc:
  return puVar4;
code_r0x0011c7c0:
  puVar4 = (undefined8 *)func_0x0012f868(param_1);
  goto joined_r0x0011cd34;
}



/* ------------------------------------------------------------
 * 0011d460  FUN_0011d460
 * undefined FUN_0011d460()
 * ------------------------------------------------------------ */

void FUN_0011d460(long *param_1,long param_2)

{
  long lVar1;
  long lVar2;
  long lVar3;
  long *plVar4;
  long *plVar5;
  long *plVar6;
  long *plVar7;
  
  lVar3 = param_2 + 0x2b0;
  plVar6 = param_1 + 4;
  param_1[5] = 0;
  *plVar6 = 0;
  *param_1 = param_2;
  param_1[1] = (long)plVar6;
  plVar4 = param_1 + 0xb;
  param_1[0xc] = 0;
  *plVar4 = 0;
  param_1[7] = 0;
  param_1[6] = 0;
  param_1[0xe] = 0;
  param_1[0xd] = 0;
  param_1[0x10] = 0;
  param_1[0xf] = 0;
  param_1[0x12] = 0;
  param_1[0x11] = 0;
  lVar1 = *(long *)(param_2 + 0x298);
  plVar7 = param_1 + 8;
  *plVar7 = (long)plVar4;
  param_1[2] = (long)plVar6;
  param_1[3] = (long)plVar7;
  param_1[9] = (long)plVar4;
  param_1[10] = (long)(param_1 + 0x13);
  plVar5 = plVar4;
  if (lVar1 == lVar3) {
    lVar3 = *(long *)(param_2 + 0x2a0) - lVar1;
    if (lVar3 == 0) {
      lVar3 = lVar1;
    }
    else {
      memmove(plVar6,lVar1,lVar3);
      lVar1 = *(long *)(param_2 + 0x298);
      plVar5 = (long *)*plVar7;
      lVar3 = *(long *)(param_2 + 0x2a0);
    }
    param_1[2] = (long)plVar6 + (lVar3 - lVar1);
    *(long *)(param_2 + 0x2a0) = lVar1;
  }
  else {
    param_1[1] = lVar1;
    lVar1 = *(long *)(param_2 + 0x2a0);
    param_1[3] = *(long *)(param_2 + 0x2a8);
    param_1[2] = lVar1;
    *(long *)(param_2 + 0x298) = lVar3;
    *(long *)(param_2 + 0x2a0) = lVar3;
    *(long *)(param_2 + 0x2a8) = param_2 + 0x2d0;
    lVar1 = lVar3;
  }
  lVar2 = *(long *)(param_2 + 0x240);
  lVar3 = param_2 + 600;
  if (lVar2 == lVar3) {
    if (plVar5 != plVar4) {
      free();
      param_1[8] = (long)plVar4;
      param_1[9] = (long)plVar4;
      lVar2 = *(long *)(param_2 + 0x240);
      param_1[10] = (long)(param_1 + 0x13);
      plVar5 = plVar4;
    }
    lVar3 = *(long *)(param_2 + 0x248) - lVar2;
    if (lVar3 == 0) {
      lVar3 = lVar2;
    }
    else {
      memmove(plVar5,lVar2,lVar3);
      plVar5 = (long *)*plVar7;
      lVar2 = *(long *)(param_2 + 0x240);
      lVar3 = *(long *)(param_2 + 0x248);
    }
    param_1[9] = (long)plVar5 + (lVar3 - lVar2);
    *(long *)(param_2 + 0x248) = lVar2;
    param_2 = *param_1;
    lVar1 = *(long *)(param_2 + 0x298);
    lVar3 = *(long *)(param_2 + 0x240);
  }
  else {
    *plVar7 = lVar2;
    if (plVar5 == plVar4) {
      lVar2 = *(long *)(param_2 + 0x248);
      param_1[10] = *(long *)(param_2 + 0x250);
      param_1[9] = lVar2;
      *(long *)(param_2 + 0x240) = lVar3;
      *(long *)(param_2 + 0x248) = lVar3;
      *(long *)(param_2 + 0x250) = param_2 + 0x298;
    }
    else {
      *(long **)(param_2 + 0x240) = plVar5;
      lVar3 = param_1[9];
      param_1[9] = *(long *)(param_2 + 0x248);
      *(long *)(param_2 + 0x248) = lVar3;
      lVar2 = param_1[10];
      param_1[10] = *(long *)(param_2 + 0x250);
      lVar3 = *(long *)(param_2 + 0x240);
      *(long *)(param_2 + 0x250) = lVar2;
      *(long *)(param_2 + 0x248) = lVar3;
    }
  }
  *(long *)(param_2 + 0x2a0) = lVar1;
  *(long *)(param_2 + 0x248) = lVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011d624  FUN_0011d624
 * undefined FUN_0011d624()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011d624(long *param_1,long param_2)

{
  char *pcVar1;
  byte *pbVar2;
  char *pcVar3;
  byte bVar4;
  undefined8 *puVar5;
  long *plVar6;
  undefined8 *puVar7;
  byte *pbVar8;
  long lVar9;
  byte *pbVar10;
  undefined1 uVar11;
  uint uVar12;
  long lVar13;
  long *plVar14;
  long local_110;
  ulong local_108 [19];
  long local_70 [2];
  
  pbVar2 = (byte *)*param_1;
  pbVar10 = (byte *)param_1[1];
  if (pbVar10 == pbVar2) {
LAB_0011d6a4:
    local_108[0] = local_108[0] & 0xffffffffffffff00;
    puVar5 = (undefined8 *)FUN_0011f888(param_1,param_2,local_108);
    if (puVar5 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    if (((char *)param_1[1] == (char *)*param_1) || (*(char *)*param_1 != 'I')) {
      puVar7 = (undefined8 *)0x0;
      if ((char)local_108[0] == '\0') {
        puVar7 = puVar5;
      }
      return puVar7;
    }
    if ((local_108[0] & 1) == 0) {
      plVar6 = (long *)param_1[0x26];
      if (plVar6 == (long *)param_1[0x27]) {
        plVar14 = (long *)param_1[0x25];
        lVar13 = (long)plVar6 - (long)plVar14;
        if (plVar14 == param_1 + 0x28) {
          lVar9 = malloc(lVar13 * 2);
          if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar6 != param_1 + 0x28) {
            memmove(lVar9,plVar14,lVar13);
          }
          param_1[0x25] = lVar9;
        }
        else {
          lVar9 = realloc(plVar14);
          param_1[0x25] = lVar9;
          if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar6 = (long *)(lVar9 + lVar13);
        param_1[0x27] = lVar9 + (lVar13 >> 2) * 8;
      }
      *plVar6 = (long)puVar5;
      param_1[0x26] = (long)(plVar6 + 1);
    }
    lVar13 = FUN_0011f9f8(param_1,param_2 != 0);
    if (lVar13 == 0) {
      return (undefined8 *)0x0;
    }
    if (param_2 != 0) {
      *(undefined1 *)(param_2 + 1) = 1;
    }
    plVar6 = (long *)param_1[0x266];
    lVar9 = plVar6[1];
    if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
      plVar14 = (long *)malloc(0x1000);
      if (plVar14 == (long *)0x0) {
LAB_0011dd24:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar9 = 0;
      *plVar14 = (long)plVar6;
      plVar14[1] = 0;
      param_1[0x266] = (long)plVar14;
      plVar6 = plVar14;
    }
    plVar6[1] = lVar9 + 0x20;
    puVar7 = (undefined8 *)((long)plVar6 + lVar9 + 0x10);
    *puVar7 = &UNK_00140140;
    *(undefined8 **)((long)plVar6 + lVar9 + 0x20) = puVar5;
    *(long *)((long)plVar6 + lVar9 + 0x28) = lVar13;
    *(undefined1 *)((long)plVar6 + lVar9 + 0x18) = 0x2d;
    *(ushort *)((long)plVar6 + lVar9 + 0x19) =
         *(ushort *)((long)plVar6 + lVar9 + 0x19) & 0xf000 | 0x540;
    return puVar7;
  }
  if (*pbVar2 == 0x5a) {
    *param_1 = (long)(pbVar2 + 1);
    local_70[0] = FUN_0011b0e8(param_1);
    if (local_70[0] == 0) {
      return (undefined8 *)0x0;
    }
    pcVar3 = (char *)*param_1;
    if (pcVar3 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar3 != 'E') {
      return (undefined8 *)0x0;
    }
    pcVar1 = pcVar3 + 1;
    *param_1 = (long)pcVar1;
    if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 's')) {
      *param_1 = (long)(pcVar3 + 2);
      lVar13 = FUN_0012e83c();
      *param_1 = lVar13;
      local_108[0] = FUN_0012e8ec(param_1,&UNK_0010ac67);
      puVar5 = (undefined8 *)FUN_0012e998(param_1,local_70,local_108);
      return puVar5;
    }
    FUN_0011d460(local_108,param_1);
    pcVar3 = (char *)*param_1;
    if ((pcVar3 == (char *)param_1[1]) || (*pcVar3 != 'd')) {
      local_110 = FUN_0011d624(param_1,param_2);
      if (local_110 != 0) {
        lVar13 = FUN_0012e83c(*param_1,param_1[1]);
        *param_1 = lVar13;
LAB_0011dbdc:
        puVar5 = (undefined8 *)FUN_0012e998(param_1,local_70,&local_110);
        goto LAB_0011dbf8;
      }
    }
    else {
      *param_1 = (long)(pcVar3 + 1);
      FUN_0011bb6c(param_1,1);
      pcVar3 = (char *)*param_1;
      if ((pcVar3 != (char *)param_1[1]) && (*pcVar3 == '_')) {
        *param_1 = (long)(pcVar3 + 1);
        local_110 = FUN_0011d624(param_1,param_2);
        if (local_110 != 0) goto LAB_0011dbdc;
      }
    }
    puVar5 = (undefined8 *)0x0;
LAB_0011dbf8:
    FUN_0011e34c(local_108);
    return puVar5;
  }
  if (*pbVar2 != 0x4e) goto LAB_0011d6a4;
  pbVar8 = pbVar2 + 1;
  *param_1 = (long)pbVar8;
  if (pbVar8 == pbVar10) {
LAB_0011d7cc:
    uVar12 = 0;
LAB_0011d7d0:
    if ((pbVar8 != pbVar10) && (*pbVar8 == 0x56)) {
      pbVar8 = pbVar8 + 1;
      uVar12 = uVar12 | 2;
      *param_1 = (long)pbVar8;
    }
    if ((pbVar8 != pbVar10) && (*pbVar8 == 0x4b)) {
      pbVar8 = pbVar8 + 1;
      uVar12 = uVar12 | 1;
      *param_1 = (long)pbVar8;
    }
    if (param_2 != 0) {
      *(uint *)(param_2 + 4) = uVar12;
    }
    if (pbVar8 == pbVar10) {
LAB_0011d860:
      if (param_2 == 0) goto LAB_0011d870;
      uVar11 = 0;
    }
    else if (*pbVar8 == 0x4f) {
      pbVar8 = pbVar8 + 1;
      *param_1 = (long)pbVar8;
      if (param_2 == 0) goto LAB_0011d870;
      uVar11 = 2;
    }
    else {
      if (*pbVar8 != 0x52) goto LAB_0011d860;
      pbVar8 = pbVar8 + 1;
      *param_1 = (long)pbVar8;
      if (param_2 == 0) goto LAB_0011d870;
      uVar11 = 1;
    }
    lVar13 = 8;
  }
  else {
    if (*pbVar8 != 0x48) {
      if (*pbVar8 != 0x72) goto LAB_0011d7cc;
      pbVar8 = pbVar2 + 2;
      uVar12 = 4;
      *param_1 = (long)pbVar8;
      goto LAB_0011d7d0;
    }
    pbVar8 = pbVar2 + 2;
    *param_1 = (long)pbVar8;
    if (param_2 == 0) goto LAB_0011d870;
    uVar11 = 1;
    lVar13 = 0x18;
  }
  *(undefined1 *)(param_2 + lVar13) = uVar11;
LAB_0011d870:
  puVar5 = (undefined8 *)0x0;
  do {
    while( true ) {
      if ((pbVar8 != pbVar10) && (*pbVar8 == 0x45)) {
        *param_1 = (long)(pbVar8 + 1);
        if (puVar5 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        if (param_1[0x25] == param_1[0x26]) {
          return (undefined8 *)0x0;
        }
        param_1[0x26] = param_1[0x26] + -8;
        return puVar5;
      }
      if (param_2 != 0) {
        *(undefined1 *)(param_2 + 1) = 0;
      }
      if (pbVar10 != pbVar8) break;
LAB_0011d9a8:
      puVar7 = (undefined8 *)0x0;
LAB_0011d9ac:
      puVar7 = (undefined8 *)FUN_00120738(param_1,param_2,puVar5,puVar7);
LAB_0011d9bc:
      if (puVar7 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
LAB_0011d9c4:
      plVar6 = (long *)param_1[0x26];
      if (plVar6 == (long *)param_1[0x27]) {
        plVar14 = (long *)param_1[0x25];
        lVar13 = (long)plVar6 - (long)plVar14;
        if (plVar14 == param_1 + 0x28) {
          lVar9 = malloc(lVar13 * 2);
          if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar6 != param_1 + 0x28) {
            memmove(lVar9,plVar14,lVar13);
          }
          param_1[0x25] = lVar9;
        }
        else {
          lVar9 = realloc(plVar14);
          param_1[0x25] = lVar9;
          if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar6 = (long *)(lVar9 + lVar13);
        param_1[0x27] = lVar9 + (lVar13 >> 2) * 8;
      }
      *plVar6 = (long)puVar7;
      pbVar8 = (byte *)*param_1;
      pbVar2 = (byte *)param_1[1];
      param_1[0x26] = (long)(plVar6 + 1);
      pbVar10 = pbVar8;
      puVar5 = puVar7;
      if ((pbVar8 != pbVar2) && (pbVar10 = pbVar2, *pbVar8 == 0x4d)) {
        pbVar8 = pbVar8 + 1;
        *param_1 = (long)pbVar8;
      }
    }
    bVar4 = *pbVar8;
    puVar7 = (undefined8 *)0x0;
    if (bVar4 < 0x53) {
      if (bVar4 == 0x44) {
        if (((ulong)((long)pbVar10 - (long)pbVar8) < 2) || ((pbVar8[1] | 0x20) != 0x74))
        goto LAB_0011d9a8;
        if (puVar5 != (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar7 = (undefined8 *)FUN_00120334(param_1);
        goto LAB_0011d9bc;
      }
      if (bVar4 != 0x49) goto LAB_0011d9ac;
      if (puVar5 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      lVar13 = FUN_0011f9f8(param_1,param_2 != 0);
      if (lVar13 == 0) {
        return (undefined8 *)0x0;
      }
      if (*(char *)(puVar5 + 1) == '-') {
        return (undefined8 *)0x0;
      }
      if (param_2 != 0) {
        *(undefined1 *)(param_2 + 1) = 1;
      }
      plVar14 = (long *)param_1[0x266];
      lVar9 = plVar14[1];
      plVar6 = plVar14;
      if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
        plVar6 = (long *)malloc(0x1000);
        if (plVar6 == (long *)0x0) goto LAB_0011dd24;
        lVar9 = 0;
        *plVar6 = (long)plVar14;
        plVar6[1] = 0;
        param_1[0x266] = (long)plVar6;
      }
      plVar6[1] = lVar9 + 0x20;
      puVar7 = (undefined8 *)((long)plVar6 + lVar9 + 0x10);
      *puVar7 = &UNK_00140140;
      *(undefined8 **)((long)plVar6 + lVar9 + 0x20) = puVar5;
      *(long *)((long)plVar6 + lVar9 + 0x28) = lVar13;
      *(undefined1 *)((long)plVar6 + lVar9 + 0x18) = 0x2d;
      *(ushort *)((long)plVar6 + lVar9 + 0x19) =
           *(ushort *)((long)plVar6 + lVar9 + 0x19) & 0xf000 | 0x540;
      goto LAB_0011d9c4;
    }
    if (bVar4 != 0x53) {
      if (bVar4 == 0x54) {
        if (puVar5 != (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar7 = (undefined8 *)FUN_0011ff6c(param_1);
        goto LAB_0011d9bc;
      }
      goto LAB_0011d9ac;
    }
    if (((ulong)((long)pbVar10 - (long)pbVar8) < 2) || (pbVar8[1] != 0x74)) {
      puVar7 = (undefined8 *)FUN_00120464(param_1);
      if (puVar7 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      if (*(char *)(puVar7 + 1) == '\x1b') goto LAB_0011d9ac;
    }
    else {
      plVar14 = (long *)param_1[0x266];
      *param_1 = (long)(pbVar8 + 2);
      lVar13 = plVar14[1];
      plVar6 = plVar14;
      if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
        plVar6 = (long *)malloc(0x1000);
        if (plVar6 == (long *)0x0) goto LAB_0011dd24;
        lVar13 = 0;
        *plVar6 = (long)plVar14;
        plVar6[1] = 0;
        param_1[0x266] = (long)plVar6;
      }
      plVar6[1] = lVar13 + 0x20;
      puVar7 = (undefined8 *)((long)plVar6 + lVar13 + 0x10);
      *puVar7 = &UNK_0013e040;
      *(undefined1 *)((long)plVar6 + lVar13 + 0x18) = 8;
      *(ushort *)((long)plVar6 + lVar13 + 0x19) =
           *(ushort *)((long)plVar6 + lVar13 + 0x19) & 0xf000 | 0x540;
      *(undefined **)((long)plVar6 + lVar13 + 0x20) = &UNK_0010b1ce;
      *(undefined8 *)((long)plVar6 + lVar13 + 0x28) = 3;
    }
    if (puVar5 != (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    pbVar8 = (byte *)*param_1;
    pbVar10 = (byte *)param_1[1];
    puVar5 = puVar7;
  } while( true );
}



/* ------------------------------------------------------------
 * 0011dd44  FUN_0011dd44
 * undefined FUN_0011dd44()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011dd44(long *param_1)

{
  char *pcVar1;
  undefined8 *puVar2;
  long lVar3;
  long lVar4;
  long *plVar5;
  long lVar6;
  byte bVar7;
  byte *pbVar8;
  long lVar9;
  undefined *puVar10;
  undefined1 uVar11;
  byte *pbVar12;
  uint uVar13;
  long lVar14;
  long *plVar15;
  undefined1 auVar16 [16];
  
  pbVar8 = (byte *)*param_1;
  pbVar12 = (byte *)param_1[1];
  if (pbVar12 == pbVar8) {
    uVar13 = 0xffffffb6;
  }
  else {
    uVar13 = *pbVar8 - 0x4a;
  }
  uVar13 = uVar13 >> 1 | uVar13 << 0x1f;
  if ((int)uVar13 < 5) {
    if (uVar13 == 0) {
      lVar9 = param_1[2];
      lVar6 = param_1[3];
      pbVar8 = pbVar8 + 1;
      *param_1 = (long)pbVar8;
      while ((pbVar8 == pbVar12 || (*pbVar8 != 0x45))) {
        lVar3 = FUN_0011dd44(param_1);
        if (lVar3 == 0) {
          return (undefined8 *)0x0;
        }
        plVar5 = (long *)param_1[3];
        if (plVar5 == (long *)param_1[4]) {
          plVar15 = (long *)param_1[2];
          lVar14 = (long)plVar5 - (long)plVar15;
          if (plVar15 == param_1 + 5) {
            lVar4 = malloc(lVar14 * 2);
            if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar5 != param_1 + 5) {
              memmove(lVar4,plVar15,lVar14);
            }
            param_1[2] = lVar4;
          }
          else {
            lVar4 = realloc(plVar15);
            param_1[2] = lVar4;
            if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar5 = (long *)(lVar4 + lVar14);
          param_1[4] = lVar4 + (lVar14 >> 2) * 8;
        }
        pbVar8 = (byte *)*param_1;
        pbVar12 = (byte *)param_1[1];
        *plVar5 = lVar3;
        param_1[3] = (long)(plVar5 + 1);
      }
      *param_1 = (long)(pbVar8 + 1);
      auVar16 = FUN_0011e1f0(param_1,lVar6 - lVar9 >> 3);
      plVar15 = (long *)param_1[0x266];
      lVar9 = plVar15[1];
      plVar5 = plVar15;
      if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) {
LAB_0011e078:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar9 = 0;
        *plVar5 = (long)plVar15;
        plVar5[1] = 0;
        param_1[0x266] = (long)plVar5;
      }
      lVar6 = (long)plVar5 + lVar9;
      puVar10 = &UNK_001401b8;
      plVar5[1] = lVar9 + 0x20;
      uVar11 = 0x29;
LAB_0011df7c:
      *(undefined8 *)(lVar6 + 0x10) = puVar10;
      *(undefined1 *)(lVar6 + 0x18) = uVar11;
      *(undefined1 (*) [16])(lVar6 + 0x20) = auVar16;
      *(ushort *)(lVar6 + 0x19) = *(ushort *)(lVar6 + 0x19) & 0xf000 | 0x540;
      return (undefined8 *)(lVar6 + 0x10);
    }
    if (uVar13 == 1) {
      if (((ulong)((long)pbVar12 - (long)pbVar8) < 2) || (pbVar8[1] != 0x5a)) {
        puVar2 = (undefined8 *)FUN_00122b40(param_1);
        return puVar2;
      }
      *param_1 = (long)(pbVar8 + 2);
      puVar2 = (undefined8 *)FUN_0011b0e8(param_1);
joined_r0x0011dde4:
      if (puVar2 != (undefined8 *)0x0) {
        pcVar1 = (char *)*param_1;
        if ((pcVar1 == (char *)param_1[1]) || (*pcVar1 != 'E')) {
          puVar2 = (undefined8 *)0x0;
        }
        else {
          *param_1 = (long)(pcVar1 + 1);
        }
      }
      return puVar2;
    }
  }
  else if (uVar13 == 5) {
    if ((pbVar12 != pbVar8) && (*pbVar8 == 0x54)) {
      if ((ulong)((long)pbVar12 - (long)pbVar8) < 2) {
        bVar7 = 0;
      }
      else {
        bVar7 = pbVar8[1];
      }
      puVar10 = (undefined *)memchr(&UNK_0010a317,bVar7,5);
      if ((puVar10 != (undefined *)0x0) && (puVar10 != &UNK_0010a316)) {
        lVar9 = FUN_00128e78(param_1,0);
        if (lVar9 == 0) {
          return (undefined8 *)0x0;
        }
        lVar6 = FUN_0011dd44(param_1);
        auVar16._8_8_ = lVar6;
        auVar16._0_8_ = lVar9;
        if (lVar6 == 0) {
          return (undefined8 *)0x0;
        }
        plVar15 = (long *)param_1[0x266];
        lVar9 = plVar15[1];
        plVar5 = plVar15;
        if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
          plVar5 = (long *)malloc(0x1000);
          if (plVar5 == (long *)0x0) goto LAB_0011e078;
          lVar9 = 0;
          *plVar5 = (long)plVar15;
          plVar5[1] = 0;
          param_1[0x266] = (long)plVar5;
        }
        lVar6 = (long)plVar5 + lVar9;
        puVar10 = &UNK_00140230;
        plVar5[1] = lVar9 + 0x20;
        uVar11 = 0x22;
        goto LAB_0011df7c;
      }
    }
  }
  else if (uVar13 == 7) {
    *param_1 = (long)(pbVar8 + 1);
    puVar2 = (undefined8 *)FUN_00121148(param_1);
    goto joined_r0x0011dde4;
  }
  puVar2 = (undefined8 *)FUN_0011bcac(param_1);
  return puVar2;
}



/* ------------------------------------------------------------
 * 0011e07c  FUN_0011e07c
 * undefined FUN_0011e07c()
 * ------------------------------------------------------------ */

void FUN_0011e07c(long *param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  long *plVar3;
  long *plVar4;
  
  plVar4 = (long *)param_1[1];
  if (plVar4 == (long *)param_1[2]) {
    plVar3 = (long *)*param_1;
    lVar2 = (long)plVar4 - (long)plVar3;
    if (plVar3 == param_1 + 3) {
      lVar1 = malloc(lVar2 * 2);
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar4 != plVar3) {
        memmove(lVar1,plVar3,lVar2);
      }
      *param_1 = lVar1;
    }
    else {
      lVar1 = realloc(plVar3);
      *param_1 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    plVar4 = (long *)(lVar1 + lVar2);
    param_1[2] = lVar1 + (lVar2 >> 2) * 8;
  }
  *plVar4 = *param_2;
  param_1[1] = (long)(plVar4 + 1);
  return;
}



/* ------------------------------------------------------------
 * 0011e150  FUN_0011e150
 * undefined FUN_0011e150()
 * ------------------------------------------------------------ */

void FUN_0011e150(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  plVar3 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar3[1];
  plVar1 = plVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar3;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_001402a8;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 10;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 0011e1f0  FUN_0011e1f0
 * undefined FUN_0011e1f0()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_0011e1f0(long param_1,ulong param_2)

{
  long lVar1;
  long lVar2;
  long *plVar3;
  long lVar4;
  long lVar5;
  long *plVar6;
  long lVar7;
  ulong uVar8;
  ulong uVar9;
  undefined1 auVar10 [16];
  
  lVar7 = *(long *)(param_1 + 0x10);
  lVar2 = *(long *)(param_1 + 0x18);
  uVar8 = lVar2 - lVar7 >> 3;
  if (uVar8 < param_2) {
    FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0xb18,&UNK_0010a453);
  }
  else {
    lVar1 = lVar7 + param_2 * 8;
    plVar6 = *(long **)(param_1 + 0x1330);
    lVar5 = lVar2 - lVar1;
    lVar4 = plVar6[1];
    uVar9 = (ulong)((int)lVar5 + 0xf) & 0xfffffff0;
    plVar3 = plVar6;
    if (lVar4 + uVar9 < 0xff0) {
LAB_0011e29c:
      plVar3[1] = lVar4 + uVar9;
      plVar3 = (long *)((long)plVar3 + lVar4 + 0x10);
    }
    else {
      if (uVar9 < 0xff1) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) goto LAB_0011e348;
        lVar4 = 0;
        *plVar3 = (long)plVar6;
        plVar3[1] = 0;
        *(long **)(param_1 + 0x1330) = plVar3;
        goto LAB_0011e29c;
      }
      plVar3 = (long *)malloc(uVar9 + 0x10);
      if (plVar3 == (long *)0x0) goto LAB_0011e348;
      *plVar3 = *plVar6;
      plVar3[1] = 0;
      *plVar6 = (long)plVar3;
      plVar3 = plVar3 + 2;
    }
    if (lVar2 != lVar1) {
      memmove(plVar3,lVar1,lVar5);
      lVar7 = *(long *)(param_1 + 0x10);
      uVar8 = *(long *)(param_1 + 0x18) - lVar7 >> 3;
    }
    if (param_2 <= uVar8) {
      auVar10._8_8_ = lVar5 >> 3;
      *(ulong *)(param_1 + 0x18) = lVar7 + param_2 * 8;
      auVar10._0_8_ = plVar3;
      return auVar10;
    }
  }
  FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0x86,&UNK_0010ad37);
LAB_0011e348:
                    /* WARNING: Subroutine does not return */
  FUN_00119ab4();
}



/* ------------------------------------------------------------
 * 0011e34c  FUN_0011e34c
 * undefined FUN_0011e34c()
 * ------------------------------------------------------------ */

void FUN_0011e34c(long *param_1)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  long *plVar4;
  long *plVar5;
  long lVar6;
  long lVar7;
  
  lVar7 = *param_1;
  plVar3 = (long *)param_1[1];
  plVar1 = param_1 + 4;
  lVar2 = *(long *)(lVar7 + 0x298);
  lVar6 = lVar7 + 0x2b0;
  if (plVar3 == plVar1) {
    if (lVar2 != lVar6) {
      free();
      *(long *)(lVar7 + 0x298) = lVar6;
      plVar3 = (long *)param_1[1];
      *(long *)(lVar7 + 0x2a0) = lVar6;
      *(long *)(lVar7 + 0x2a8) = lVar7 + 0x2d0;
      lVar2 = lVar6;
    }
    if (param_1[2] - (long)plVar3 == 0) {
      plVar4 = plVar3;
    }
    else {
      memmove(lVar2,plVar3,param_1[2] - (long)plVar3);
      plVar3 = (long *)param_1[1];
      lVar2 = *(long *)(lVar7 + 0x298);
      plVar4 = (long *)param_1[2];
    }
    *(long *)(lVar7 + 0x2a0) = (long)plVar4 + (lVar2 - (long)plVar3);
    lVar7 = *param_1;
    param_1[2] = (long)plVar3;
  }
  else {
    *(long **)(lVar7 + 0x298) = plVar3;
    if (lVar2 == lVar6) {
      lVar6 = param_1[2];
      *(long *)(lVar7 + 0x2a8) = param_1[3];
      *(long *)(lVar7 + 0x2a0) = lVar6;
      param_1[1] = (long)plVar1;
      param_1[2] = (long)plVar1;
      param_1[3] = (long)(param_1 + 8);
    }
    else {
      param_1[1] = lVar2;
      lVar6 = *(long *)(lVar7 + 0x2a0);
      *(long *)(lVar7 + 0x2a0) = param_1[2];
      param_1[2] = lVar6;
      lVar6 = *(long *)(lVar7 + 0x2a8);
      *(long *)(lVar7 + 0x2a8) = param_1[3];
      param_1[2] = param_1[1];
      param_1[3] = lVar6;
    }
  }
  plVar4 = (long *)param_1[8];
  plVar3 = param_1 + 0xb;
  lVar2 = *(long *)(lVar7 + 0x240);
  lVar6 = lVar7 + 600;
  if (plVar4 == plVar3) {
    if (lVar2 != lVar6) {
      free();
      *(long *)(lVar7 + 0x240) = lVar6;
      plVar4 = (long *)param_1[8];
      *(long *)(lVar7 + 0x248) = lVar6;
      *(long *)(lVar7 + 0x250) = lVar7 + 0x298;
      lVar2 = lVar6;
    }
    if (param_1[9] - (long)plVar4 == 0) {
      plVar5 = plVar4;
    }
    else {
      memmove(lVar2,plVar4,param_1[9] - (long)plVar4);
      plVar4 = (long *)param_1[8];
      lVar2 = *(long *)(lVar7 + 0x240);
      plVar5 = (long *)param_1[9];
    }
    *(long *)(lVar7 + 0x248) = (long)plVar5 + (lVar2 - (long)plVar4);
  }
  else {
    *(long **)(lVar7 + 0x240) = plVar4;
    if (lVar2 == lVar6) {
      lVar6 = param_1[9];
      *(long *)(lVar7 + 0x250) = param_1[10];
      *(long *)(lVar7 + 0x248) = lVar6;
      param_1[8] = (long)plVar3;
      param_1[9] = (long)plVar3;
      param_1[10] = (long)(param_1 + 0x13);
      goto LAB_0011e4f8;
    }
    param_1[8] = lVar2;
    lVar6 = *(long *)(lVar7 + 0x248);
    *(long *)(lVar7 + 0x248) = param_1[9];
    param_1[9] = lVar6;
    lVar6 = *(long *)(lVar7 + 0x250);
    *(long *)(lVar7 + 0x250) = param_1[10];
    plVar4 = (long *)param_1[8];
    param_1[10] = lVar6;
  }
  param_1[9] = (long)plVar4;
  if (plVar4 != plVar3) {
    free(plVar4);
  }
LAB_0011e4f8:
  if ((long *)param_1[1] == plVar1) {
    return;
  }
  free();
  return;
}



/* ------------------------------------------------------------
 * 0011e534  FUN_0011e534
 * undefined FUN_0011e534()
 * ------------------------------------------------------------ */

void FUN_0011e534(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010b34b;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x1e;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011e5e4  FUN_0011e5e4
 * undefined FUN_0011e5e4()
 * ------------------------------------------------------------ */

void FUN_0011e5e4(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010ac3e;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0xb;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011e694  FUN_0011e694
 * undefined FUN_0011e694()
 * ------------------------------------------------------------ */

void FUN_0011e694(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_00109fc2;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 8;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011e744  FUN_0011e744
 * undefined FUN_0011e744()
 * ------------------------------------------------------------ */

void FUN_0011e744(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010acef;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0xd;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011e7f4  FUN_0011e7f4
 * undefined FUN_0011e7f4()
 * ------------------------------------------------------------ */

void FUN_0011e7f4(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010a655;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x12;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011e8a4  FUN_0011e8a4
 * undefined FUN_0011e8a4()
 * ------------------------------------------------------------ */

undefined8 FUN_0011e8a4(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  byte *pbVar4;
  
  pbVar4 = (byte *)*param_1;
  pbVar1 = (byte *)param_1[1];
  if (pbVar4 == pbVar1) {
    return 1;
  }
  if (*pbVar4 == 0x68) {
    pbVar2 = pbVar4 + 1;
    *param_1 = (long)pbVar2;
    pbVar3 = pbVar2;
    if ((pbVar2 != pbVar1) && (*pbVar2 == 0x6e)) {
      pbVar3 = pbVar4 + 2;
      *param_1 = (long)pbVar3;
    }
    if (pbVar1 == pbVar3) {
      return 1;
    }
    if (*pbVar3 - 0x3a < 0xfffffff6) {
      return 1;
    }
    do {
      if (*pbVar3 - 0x3a < 0xfffffff6) goto LAB_0011ea4c;
      pbVar3 = pbVar3 + 1;
      *param_1 = (long)pbVar3;
    } while (pbVar3 != pbVar1);
  }
  else {
    if (*pbVar4 != 0x76) {
      return 1;
    }
    pbVar2 = pbVar4 + 1;
    *param_1 = (long)pbVar2;
    pbVar3 = pbVar2;
    if ((pbVar2 != pbVar1) && (*pbVar2 == 0x6e)) {
      pbVar3 = pbVar4 + 2;
      *param_1 = (long)pbVar3;
    }
    if (pbVar1 == pbVar3) {
      return 1;
    }
    if (*pbVar3 - 0x3a < 0xfffffff6) {
      return 1;
    }
    do {
      if (*pbVar3 - 0x3a < 0xfffffff6) {
        pbVar4 = pbVar3;
        goto LAB_0011e9c0;
      }
      pbVar4 = pbVar3 + 1;
      *param_1 = (long)pbVar4;
      pbVar3 = pbVar4;
    } while (pbVar4 != pbVar1);
    pbVar3 = pbVar1;
LAB_0011e9c0:
    if (pbVar3 == pbVar2) {
      return 1;
    }
    if (pbVar4 == pbVar1) {
      return 1;
    }
    if (*pbVar4 != 0x5f) {
      return 1;
    }
    pbVar2 = pbVar4 + 1;
    *param_1 = (long)pbVar2;
    pbVar3 = pbVar2;
    if ((pbVar2 != pbVar1) && (*pbVar2 == 0x6e)) {
      *param_1 = (long)(pbVar4 + 2);
      pbVar3 = pbVar4 + 2;
    }
    if (pbVar1 == pbVar3) {
      return 1;
    }
    if (*pbVar3 - 0x3a < 0xfffffff6) {
      return 1;
    }
    do {
      if (*pbVar3 - 0x3a < 0xfffffff6) goto LAB_0011ea4c;
      pbVar3 = pbVar3 + 1;
      *param_1 = (long)pbVar3;
    } while (pbVar3 != pbVar1);
  }
  pbVar4 = pbVar1;
LAB_0011ea50:
  if (((pbVar4 == pbVar2) || (pbVar3 == pbVar1)) || (*pbVar3 != 0x5f)) {
    return 1;
  }
  *param_1 = (long)(pbVar3 + 1);
  return 0;
LAB_0011ea4c:
  pbVar4 = pbVar3;
  goto LAB_0011ea50;
}



/* ------------------------------------------------------------
 * 0011ea8c  FUN_0011ea8c
 * undefined FUN_0011ea8c()
 * ------------------------------------------------------------ */

void FUN_0011ea8c(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010b28b;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x1a;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011eb3c  FUN_0011eb3c
 * undefined FUN_0011eb3c()
 * ------------------------------------------------------------ */

void FUN_0011eb3c(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar5[1];
  plVar1 = plVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013dfc8;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x16;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 0011ebe4  FUN_0011ebe4
 * undefined FUN_0011ebe4()
 * ------------------------------------------------------------ */

void FUN_0011ebe4(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010ab97;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x28;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011ec94  FUN_0011ec94
 * undefined FUN_0011ec94()
 * ------------------------------------------------------------ */

void FUN_0011ec94(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010b728;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x11;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011ed44  FUN_0011ed44
 * undefined FUN_0011ed44()
 * ------------------------------------------------------------ */

void FUN_0011ed44(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010a576;
  uVar3 = *param_2;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x15;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* ------------------------------------------------------------
 * 0011edf0  FUN_0011edf0
 * undefined FUN_0011edf0()
 * ------------------------------------------------------------ */

void FUN_0011edf0(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013df40;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x15;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010b8bc;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 0x18;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0011eea0  FUN_0011eea0
 * undefined FUN_0011eea0()
 * ------------------------------------------------------------ */

undefined8 FUN_0011eea0(long *param_1,undefined8 *param_2)

{
  char *pcVar1;
  long lVar2;
  long *plVar3;
  char *pcVar4;
  long lVar5;
  undefined8 uVar6;
  char *pcVar7;
  undefined1 uVar8;
  long *plVar9;
  undefined8 *puVar10;
  
  pcVar4 = (char *)*param_1;
  pcVar7 = (char *)param_1[1];
  if (pcVar4 != pcVar7) {
    do {
      if (*pcVar4 != 'W') {
        return 0;
      }
      pcVar1 = pcVar4 + 1;
      *param_1 = (long)pcVar1;
      if ((pcVar1 == pcVar7) || (*pcVar1 != 'P')) {
        uVar8 = 0;
      }
      else {
        uVar8 = 1;
        *param_1 = (long)(pcVar4 + 2);
      }
      lVar2 = FUN_0011f320(param_1);
      if (lVar2 == 0) {
        return 1;
      }
      plVar9 = (long *)param_1[0x266];
      lVar5 = plVar9[1];
      plVar3 = plVar9;
      if (lVar5 - 0xfc0U < 0xfffffffffffff00f || lVar5 == -0x31) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar5 = 0;
        *plVar3 = (long)plVar9;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar5 + 0x30;
      uVar6 = *param_2;
      puVar10 = (undefined8 *)((long)plVar3 + lVar5 + 0x10);
      *puVar10 = &UNK_0013e0b8;
      *(undefined1 *)((long)plVar3 + lVar5 + 0x18) = 0x1b;
      *(undefined8 *)((long)plVar3 + lVar5 + 0x20) = uVar6;
      *(long *)((long)plVar3 + lVar5 + 0x28) = lVar2;
      *(undefined1 *)((long)plVar3 + lVar5 + 0x30) = uVar8;
      *(ushort *)((long)plVar3 + lVar5 + 0x19) =
           *(ushort *)((long)plVar3 + lVar5 + 0x19) & 0xf000 | 0x540;
      plVar3 = (long *)param_1[0x26];
      plVar9 = (long *)param_1[0x27];
      *param_2 = puVar10;
      if (plVar3 == plVar9) {
        plVar9 = (long *)param_1[0x25];
        lVar2 = (long)plVar3 - (long)plVar9;
        if (plVar9 == param_1 + 0x28) {
          lVar5 = malloc(lVar2 * 2);
          if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar3 != param_1 + 0x28) {
            memmove(lVar5,plVar9,lVar2);
          }
          param_1[0x25] = lVar5;
        }
        else {
          lVar5 = realloc(plVar9);
          param_1[0x25] = lVar5;
          if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar3 = (long *)(lVar5 + lVar2);
        param_1[0x27] = lVar5 + (lVar2 >> 2) * 8;
      }
      pcVar4 = (char *)*param_1;
      pcVar7 = (char *)param_1[1];
      *plVar3 = (long)puVar10;
      param_1[0x26] = (long)(plVar3 + 1);
    } while (pcVar4 != pcVar7);
  }
  return 0;
}



/* ------------------------------------------------------------
 * 0011f06c  FUN_0011f06c
 * undefined FUN_0011f06c()
 * ------------------------------------------------------------ */

undefined8 FUN_0011f06c(void)

{
  return 0;
}



/* ------------------------------------------------------------
 * 0011f078  FUN_0011f078
 * undefined FUN_0011f078()
 * ------------------------------------------------------------ */

undefined8 FUN_0011f078(void)

{
  return 0;
}



/* ------------------------------------------------------------
 * 0011f084  FUN_0011f084
 * undefined FUN_0011f084()
 * ------------------------------------------------------------ */

void FUN_0011f084(void)

{
  return;
}



/* ------------------------------------------------------------
 * 0011f08c  FUN_0011f08c
 * undefined FUN_0011f08c()
 * ------------------------------------------------------------ */

void FUN_0011f08c(long param_1,long *param_2)

{
  ulong uVar1;
  long lVar2;
  ulong uVar3;
  long lVar4;
  long *plVar5;
  long lVar6;
  undefined8 uVar7;
  
  lVar6 = *(long *)(param_1 + 0x18);
  if (lVar6 != 0) {
    lVar4 = param_2[1];
    lVar2 = *param_2;
    uVar7 = *(undefined8 *)(param_1 + 0x10);
    if ((ulong)param_2[2] < (ulong)(lVar4 + lVar6)) {
      uVar3 = param_2[2] * 2;
      uVar1 = lVar4 + lVar6 + 0x3e0;
      if (uVar3 <= uVar1) {
        uVar3 = uVar1;
      }
      param_2[2] = uVar3;
      lVar2 = realloc();
      *param_2 = lVar2;
      if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    memcpy(lVar2 + lVar4,uVar7,lVar6);
    param_2[1] = param_2[1] + lVar6;
  }
  plVar5 = *(long **)(param_1 + 0x20);
  (**(code **)(*plVar5 + 0x20))(plVar5,param_2);
  if ((*(ushort *)((long)plVar5 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0011f164. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0011f174  FUN_0011f174
 * undefined FUN_0011f174()
 * ------------------------------------------------------------ */

undefined8 FUN_0011f174(void)

{
  return 0;
}



/* ------------------------------------------------------------
 * 0011f180  FUN_0011f180
 * undefined FUN_0011f180()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_0011f180(void)

{
  return ZEXT816(0);
}



/* ------------------------------------------------------------
 * 0011f190  FUN_0011f190
 * undefined FUN_0011f190()
 * ------------------------------------------------------------ */

void FUN_0011f190(undefined8 param_1)

{
  free(param_1,0x28);
  return;
}



/* ------------------------------------------------------------
 * 0011f19c  FUN_0011f19c
 * undefined FUN_0011f19c()
 * ------------------------------------------------------------ */

void FUN_0011f19c(long param_1,long *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  long *plVar5;
  
  lVar3 = param_2[1];
  lVar2 = *param_2;
  if ((ulong)param_2[2] < lVar3 + 0x18U) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar3 + 0x3f8U) {
      uVar4 = lVar3 + 0x3f8U;
    }
    param_2[2] = uVar4;
    lVar2 = realloc(lVar2);
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  puVar1 = (undefined8 *)(lVar2 + lVar3);
  puVar1[1] = 0x617476206e6f6974;
  *puVar1 = 0x63757274736e6f63;
  puVar1[2] = 0x20726f6620656c62;
  plVar5 = *(long **)(param_1 + 0x10);
  lVar3 = *plVar5;
  param_2[1] = param_2[1] + 0x18;
  (**(code **)(lVar3 + 0x20))(plVar5,param_2);
  if ((*(ushort *)((long)plVar5 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
  }
  lVar3 = param_2[1];
  lVar2 = *param_2;
  if ((ulong)param_2[2] < lVar3 + 4U) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar3 + 0x3e4U) {
      uVar4 = lVar3 + 0x3e4U;
    }
    param_2[2] = uVar4;
    lVar2 = realloc();
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined4 *)(lVar2 + lVar3) = 0x2d6e692d;
  plVar5 = *(long **)(param_1 + 0x18);
  lVar3 = *plVar5;
  param_2[1] = param_2[1] + 4;
  (**(code **)(lVar3 + 0x20))(plVar5,param_2);
  if ((*(ushort *)((long)plVar5 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0011f308. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0011f320  FUN_0011f320
 * undefined FUN_0011f320()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011f320(undefined8 *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  long *plVar4;
  undefined8 *puVar5;
  byte *pbVar6;
  long lVar7;
  ulong uVar8;
  ulong uVar9;
  byte *pbVar10;
  long *plVar11;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
    return (undefined8 *)0x0;
  }
  pbVar3 = pbVar1 + 1;
  pbVar1 = pbVar1 + 1;
  uVar9 = 0;
  do {
    uVar8 = uVar9;
    pbVar6 = pbVar1;
    pbVar10 = pbVar3;
    *param_1 = pbVar6;
    lVar7 = (ulong)pbVar6[-1] + uVar8 * 10;
    uVar9 = lVar7 - 0x30;
    if (pbVar6 == pbVar2) break;
    pbVar3 = pbVar10 + 1;
    pbVar1 = pbVar6 + 1;
  } while (*pbVar6 - 0x30 < 10);
  if ((ulong)((long)pbVar2 - (long)pbVar10) <= lVar7 - 0x31U) {
    return (undefined8 *)0x0;
  }
  *param_1 = pbVar6 + (ulong)pbVar6[-1] + uVar8 * 10 + -0x30;
  if ((uVar9 < 10) || (*(long *)pbVar6 != 0x5f4c41424f4c475f || *(short *)(pbVar6 + 8) != 0x4e5f)) {
    plVar11 = (long *)param_1[0x266];
    lVar7 = plVar11[1];
    if (0xfffffffffffff00e < lVar7 - 0xfd0U && lVar7 != -0x21) goto LAB_0011f428;
    plVar4 = (long *)malloc(0x1000);
    if (plVar4 == (long *)0x0) goto LAB_0011f4c8;
    *plVar4 = (long)plVar11;
    plVar4[1] = 0;
  }
  else {
    plVar11 = (long *)param_1[0x266];
    lVar7 = plVar11[1];
    if (0xfffffffffffff00e < lVar7 - 0xfd0U && lVar7 != -0x21) {
      pbVar10 = &UNK_0010ab00;
      uVar9 = 0x15;
      goto LAB_0011f428;
    }
    plVar4 = (long *)malloc(0x1000);
    if (plVar4 == (long *)0x0) {
LAB_0011f4c8:
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    *plVar4 = (long)plVar11;
    plVar4[1] = 0;
    pbVar10 = &UNK_0010ab00;
    uVar9 = 0x15;
  }
  lVar7 = 0;
  param_1[0x266] = plVar4;
  plVar11 = plVar4;
LAB_0011f428:
  plVar11[1] = lVar7 + 0x20;
  puVar5 = (undefined8 *)((long)plVar11 + lVar7 + 0x10);
  *puVar5 = &UNK_0013e040;
  *(byte **)((long)plVar11 + lVar7 + 0x20) = pbVar10;
  *(ulong *)((long)plVar11 + lVar7 + 0x28) = uVar9;
  *(undefined1 *)((long)plVar11 + lVar7 + 0x18) = 8;
  *(ushort *)((long)plVar11 + lVar7 + 0x19) =
       *(ushort *)((long)plVar11 + lVar7 + 0x19) & 0xf000 | 0x540;
  return puVar5;
}



/* ------------------------------------------------------------
 * 0011f4cc  FUN_0011f4cc
 * undefined FUN_0011f4cc()
 * ------------------------------------------------------------ */

undefined8 FUN_0011f4cc(long *param_1,long *param_2)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  long lVar4;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  *param_2 = 0;
  if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
    return 1;
  }
  if (*pbVar1 - 0x30 < 10) {
    lVar4 = 0;
    do {
      pbVar3 = pbVar1 + 1;
      *param_1 = (long)pbVar3;
      *param_2 = lVar4 * 10;
      lVar4 = (ulong)*pbVar1 + lVar4 * 10 + -0x30;
      *param_2 = lVar4;
      if (pbVar3 == pbVar2) {
        return 0;
      }
      pbVar1 = pbVar3;
    } while (*pbVar3 - 0x30 < 10);
  }
  return 0;
}



/* ------------------------------------------------------------
 * 0011f54c  FUN_0011f54c
 * undefined FUN_0011f54c()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011f54c(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  undefined8 *puVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar1 = plVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar3 + 0x20;
  uVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)plVar1 + lVar3 + 0x10);
  *puVar4 = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar3 + 0x18) = 8;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x20) = param_2;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x28) = uVar2;
  *(ushort *)((long)plVar1 + lVar3 + 0x19) =
       *(ushort *)((long)plVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* ------------------------------------------------------------
 * 0011f5f8  FUN_0011f5f8
 * undefined FUN_0011f5f8()
 * ------------------------------------------------------------ */

void FUN_0011f5f8(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  plVar3 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar3[1];
  plVar1 = plVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar3;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 8;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 0011f73c  FUN_0011f73c
 * undefined FUN_0011f73c()
 * ------------------------------------------------------------ */

void FUN_0011f73c(undefined8 param_1)

{
  free(param_1,0x20);
  return;
}



/* ------------------------------------------------------------
 * 0011f748  FUN_0011f748
 * undefined FUN_0011f748()
 * ------------------------------------------------------------ */

void FUN_0011f748(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  undefined1 uVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x10);
  if (plVar5 == (long *)0x0) {
LAB_0011f7c4:
    if (*(char *)(param_1 + 0x20) != '\x01') goto LAB_0011f818;
    uVar4 = 0x3a;
  }
  else {
    (**(code **)(*plVar5 + 0x20))(plVar5,param_2);
    if ((*(ushort *)((long)plVar5 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
    }
    if (*(long *)(param_1 + 0x10) == 0) goto LAB_0011f7c4;
    uVar4 = 0x3a;
    if ((*(byte *)(param_1 + 0x20) & 1) == 0) {
      uVar4 = 0x2e;
    }
  }
  lVar2 = param_2[1];
  lVar1 = *param_2;
  uVar3 = lVar2 + 1;
  if ((ulong)param_2[2] < uVar3) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e1U) {
      uVar3 = lVar2 + 0x3e1U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
    uVar3 = lVar2 + 1;
  }
  param_2[1] = uVar3;
  *(undefined1 *)(lVar1 + lVar2) = uVar4;
LAB_0011f818:
  plVar5 = *(long **)(param_1 + 0x18);
  (**(code **)(*plVar5 + 0x20))(plVar5,param_2);
  if ((*(ushort *)((long)plVar5 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0011f874. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0011f888  FUN_0011f888
 * undefined FUN_0011f888()
 * ------------------------------------------------------------ */

long FUN_0011f888(long *param_1,undefined8 param_2,undefined1 *param_3)

{
  long lVar1;
  long *plVar2;
  short *psVar3;
  undefined8 *puVar4;
  long *plVar5;
  
  psVar3 = (short *)*param_1;
  if (((ulong)(param_1[1] - (long)psVar3) < 2) || (*psVar3 != 0x7453)) {
    puVar4 = (undefined8 *)0x0;
    if ((short *)param_1[1] != psVar3) goto LAB_0011f8c8;
  }
  else {
    plVar5 = (long *)param_1[0x266];
    *param_1 = (long)(psVar3 + 1);
    lVar1 = plVar5[1];
    plVar2 = plVar5;
    if (lVar1 - 0xfd0U < 0xfffffffffffff00f || lVar1 == -0x21) {
      plVar2 = (long *)malloc(0x1000);
      if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar1 = 0;
      *plVar2 = (long)plVar5;
      plVar2[1] = 0;
      param_1[0x266] = (long)plVar2;
    }
    plVar2[1] = lVar1 + 0x20;
    puVar4 = (undefined8 *)((long)plVar2 + lVar1 + 0x10);
    *puVar4 = &UNK_0013e040;
    *(undefined8 *)((long)plVar2 + lVar1 + 0x28) = 3;
    *(ushort *)((long)plVar2 + lVar1 + 0x19) =
         *(ushort *)((long)plVar2 + lVar1 + 0x19) & 0xf000 | 0x540;
    *(undefined **)((long)plVar2 + lVar1 + 0x20) = &UNK_0010b1ce;
    *(undefined1 *)((long)plVar2 + lVar1 + 0x18) = 8;
    psVar3 = (short *)*param_1;
    if ((short *)param_1[1] != psVar3) {
LAB_0011f8c8:
      if ((char)*psVar3 == 'S') {
        lVar1 = FUN_00120464(param_1,param_2);
        if (lVar1 == 0) {
          return 0;
        }
        if (*(char *)(lVar1 + 8) != '\x1b') {
          if (puVar4 == (undefined8 *)0x0) {
            *param_3 = 1;
            return lVar1;
          }
          return 0;
        }
        goto LAB_0011f9b0;
      }
    }
  }
  lVar1 = 0;
LAB_0011f9b0:
  lVar1 = FUN_00120738(param_1,param_2,puVar4,lVar1);
  return lVar1;
}



/* ------------------------------------------------------------
 * 0011f9f8  FUN_0011f9f8
 * undefined FUN_0011f9f8()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011f9f8(long *param_1,ulong param_2)

{
  ushort uVar1;
  long lVar2;
  char cVar3;
  undefined1 uVar4;
  long *plVar5;
  undefined8 *puVar6;
  long lVar7;
  ushort uVar8;
  long lVar9;
  long lVar10;
  long lVar11;
  char *pcVar12;
  char *pcVar13;
  long lVar14;
  long *plVar15;
  long *plVar16;
  long *plVar17;
  undefined1 auVar18 [16];
  
  pcVar12 = (char *)*param_1;
  pcVar13 = (char *)param_1[1];
  if ((pcVar12 == pcVar13) || (*pcVar12 != 'I')) {
    return (undefined8 *)0x0;
  }
  pcVar12 = pcVar12 + 1;
  *param_1 = (long)pcVar12;
  if ((param_2 & 1) != 0) {
    plVar5 = (long *)param_1[0x53];
    param_1[0x54] = (long)plVar5;
    if (plVar5 == (long *)param_1[0x55]) {
      if (plVar5 == param_1 + 0x56) {
        plVar5 = (long *)malloc(0);
        if (plVar5 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        param_1[0x53] = (long)plVar5;
      }
      else {
        plVar5 = (long *)realloc(plVar5,0);
        param_1[0x53] = (long)plVar5;
        if (plVar5 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        pcVar12 = (char *)*param_1;
        pcVar13 = (char *)param_1[1];
      }
      param_1[0x55] = (long)plVar5;
    }
    lVar9 = param_1[0x48];
    *plVar5 = (long)(param_1 + 0x48);
    param_1[0x54] = (long)(plVar5 + 1);
    param_1[0x49] = lVar9;
  }
  lVar9 = param_1[2];
  lVar2 = param_1[3];
  plVar5 = param_1 + 5;
LAB_0011fac8:
  if ((pcVar12 == pcVar13) || (*pcVar12 != 'E')) {
    puVar6 = (undefined8 *)FUN_0011dd44(param_1);
    if ((param_2 & 1) == 0) {
      if (puVar6 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      plVar17 = (long *)param_1[3];
      if (plVar17 == (long *)param_1[4]) {
        plVar15 = (long *)param_1[2];
        lVar14 = (long)plVar17 - (long)plVar15;
        if (plVar15 == plVar5) {
          lVar7 = malloc(lVar14 * 2);
          if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar17 != plVar5) {
            memmove(lVar7,plVar15,lVar14);
          }
          param_1[2] = lVar7;
        }
        else {
          lVar7 = realloc(plVar15);
          param_1[2] = lVar7;
          if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar17 = (long *)(lVar7 + lVar14);
        param_1[4] = lVar7 + (lVar14 >> 2) * 8;
      }
      *plVar17 = (long)puVar6;
      param_1[3] = (long)(plVar17 + 1);
      goto LAB_0011fd88;
    }
    if (puVar6 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    plVar17 = (long *)param_1[3];
    if (plVar17 == (long *)param_1[4]) {
      plVar15 = (long *)param_1[2];
      lVar14 = (long)plVar17 - (long)plVar15;
      if (plVar15 == plVar5) {
        lVar7 = malloc(lVar14 * 2);
        if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        if (plVar17 != plVar5) {
          memmove(lVar7,plVar15,lVar14);
        }
        param_1[2] = lVar7;
      }
      else {
        lVar7 = realloc(plVar15);
        param_1[2] = lVar7;
        if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      plVar17 = (long *)(lVar7 + lVar14);
      param_1[4] = lVar7 + (lVar14 >> 2) * 8;
    }
    cVar3 = *(char *)(puVar6 + 1);
    *plVar17 = (long)puVar6;
    param_1[3] = (long)(plVar17 + 1);
    if (cVar3 != ')') {
      if (cVar3 == '\"') {
        puVar6 = (undefined8 *)puVar6[3];
      }
      goto LAB_0011fcc4;
    }
    plVar16 = (long *)param_1[0x266];
    plVar17 = (long *)puVar6[2];
    lVar14 = puVar6[3];
    lVar7 = plVar16[1];
    plVar15 = plVar16;
    if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
      plVar15 = (long *)malloc(0x1000);
      if (plVar15 == (long *)0x0) goto LAB_0011fea4;
      lVar7 = 0;
      *plVar15 = (long)plVar16;
      plVar15[1] = 0;
      param_1[0x266] = (long)plVar15;
    }
    plVar15[1] = lVar7 + 0x20;
    lVar10 = lVar14 << 3;
    puVar6 = (undefined8 *)((long)plVar15 + lVar7 + 0x10);
    *puVar6 = &UNK_00140050;
    *(undefined1 *)((long)plVar15 + lVar7 + 0x18) = 0x28;
    uVar1 = *(ushort *)((long)plVar15 + lVar7 + 0x19) & 0xf000;
    *(long **)((long)plVar15 + lVar7 + 0x20) = plVar17;
    *(long *)((long)plVar15 + lVar7 + 0x28) = lVar14;
    uVar8 = uVar1 | 0xa80;
    *(ushort *)((long)plVar15 + lVar7 + 0x19) = uVar8;
    if (lVar14 != 0) {
      lVar11 = lVar10;
      plVar16 = plVar17;
      do {
        if ((*(ushort *)(*plVar16 + 9) & 0x300) != 0x100) goto LAB_0011fc5c;
        lVar11 = lVar11 + -8;
        plVar16 = plVar16 + 1;
      } while (lVar11 != 0);
    }
    uVar8 = uVar1 | 0x980;
    *(ushort *)((long)plVar15 + lVar7 + 0x19) = uVar8;
LAB_0011fc5c:
    if (lVar14 != 0) {
      lVar11 = lVar10;
      plVar16 = plVar17;
      do {
        if ((*(ushort *)(*plVar16 + 9) & 0xc00) != 0x400) goto joined_r0x0011fc94;
        lVar11 = lVar11 + -8;
        plVar16 = plVar16 + 1;
      } while (lVar11 != 0);
    }
    uVar8 = uVar8 & 0xf3ff | 0x400;
    *(ushort *)((long)plVar15 + lVar7 + 0x19) = uVar8;
joined_r0x0011fc94:
    do {
      if (lVar14 == 0) goto LAB_0011fcb8;
      if ((*(ushort *)(*plVar17 + 9) & 0xc0) != 0x40) goto LAB_0011fcc4;
      lVar10 = lVar10 + -8;
      plVar17 = plVar17 + 1;
      lVar14 = lVar10;
    } while( true );
  }
  lVar14 = 0;
  goto LAB_0011fe0c;
LAB_0011fcb8:
  *(ushort *)((long)plVar15 + lVar7 + 0x19) = uVar8 & 0xff7f | 0x40;
LAB_0011fcc4:
  plVar17 = (long *)param_1[0x49];
  if (plVar17 == (long *)param_1[0x4a]) {
    plVar15 = (long *)param_1[0x48];
    lVar14 = (long)plVar17 - (long)plVar15;
    if (plVar15 == param_1 + 0x4b) {
      lVar7 = malloc(lVar14 * 2);
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar17 != param_1 + 0x4b) {
        memmove(lVar7,plVar15,lVar14);
      }
      param_1[0x48] = lVar7;
    }
    else {
      lVar7 = realloc(plVar15);
      param_1[0x48] = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    plVar17 = (long *)(lVar7 + lVar14);
    param_1[0x4a] = lVar7 + (lVar14 >> 2) * 8;
  }
  *plVar17 = (long)puVar6;
  param_1[0x49] = (long)(plVar17 + 1);
LAB_0011fd88:
  pcVar12 = (char *)*param_1;
  pcVar13 = (char *)param_1[1];
  if ((pcVar12 != pcVar13) && (*pcVar12 == 'Q')) {
    uVar4 = *(undefined1 *)((long)param_1 + 0x30a);
    *param_1 = (long)(pcVar12 + 1);
    *(undefined1 *)((long)param_1 + 0x30a) = 1;
    lVar14 = FUN_00121148(param_1);
    *(undefined1 *)((long)param_1 + 0x30a) = uVar4;
    if (lVar14 == 0) {
      return (undefined8 *)0x0;
    }
    pcVar12 = (char *)*param_1;
    if (pcVar12 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar12 != 'E') {
      return (undefined8 *)0x0;
    }
LAB_0011fe0c:
    *param_1 = (long)(pcVar12 + 1);
    auVar18 = FUN_0011e1f0(param_1,lVar2 - lVar9 >> 3);
    plVar17 = (long *)param_1[0x266];
    lVar9 = plVar17[1];
    plVar5 = plVar17;
    if (lVar9 - 0xfc0U < 0xfffffffffffff00f || lVar9 == -0x31) {
      plVar5 = (long *)malloc(0x1000);
      if (plVar5 == (long *)0x0) {
LAB_0011fea4:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar9 = 0;
      *plVar5 = (long)plVar17;
      plVar5[1] = 0;
      param_1[0x266] = (long)plVar5;
    }
    plVar5[1] = lVar9 + 0x30;
    puVar6 = (undefined8 *)((long)plVar5 + lVar9 + 0x10);
    *puVar6 = &UNK_001400c8;
    *(undefined1 *)((long)plVar5 + lVar9 + 0x18) = 0x2b;
    *(undefined1 (*) [16])((long)plVar5 + lVar9 + 0x20) = auVar18;
    *(long *)((long)plVar5 + lVar9 + 0x30) = lVar14;
    *(ushort *)((long)plVar5 + lVar9 + 0x19) =
         *(ushort *)((long)plVar5 + lVar9 + 0x19) & 0xf000 | 0x540;
    return puVar6;
  }
  goto LAB_0011fac8;
}



/* ------------------------------------------------------------
 * 0011fec4  FUN_0011fec4
 * undefined FUN_0011fec4()
 * ------------------------------------------------------------ */

void FUN_0011fec4(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar5[1];
  plVar1 = plVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_00140140;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x2d;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 0011ff6c  FUN_0011ff6c
 * undefined FUN_0011ff6c()
 * ------------------------------------------------------------ */

undefined8 * FUN_0011ff6c(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  long *plVar4;
  long *plVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  ulong uVar9;
  byte *pbVar10;
  byte *pbVar11;
  undefined8 *puVar12;
  ulong uVar13;
  long *plVar14;
  undefined8 local_48;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if (pbVar1 == pbVar2) {
    return (undefined8 *)0x0;
  }
  if (*pbVar1 != 0x54) {
    return (undefined8 *)0x0;
  }
  pbVar11 = pbVar1 + 1;
  *param_1 = (long)pbVar11;
  if ((pbVar11 == pbVar2) || (*pbVar11 != 0x4c)) {
    uVar9 = 0;
  }
  else {
    pbVar11 = pbVar1 + 2;
    *param_1 = (long)pbVar11;
    if (pbVar2 == pbVar11) {
      return (undefined8 *)0x0;
    }
    if (*pbVar11 - 0x3a < 0xfffffff6) {
      return (undefined8 *)0x0;
    }
    lVar7 = 0;
    pbVar3 = pbVar1 + 4;
    do {
      pbVar11 = pbVar3;
      pbVar10 = pbVar11 + -1;
      *param_1 = (long)pbVar10;
      lVar8 = (ulong)pbVar11[-2] + lVar7 * 10;
      lVar7 = lVar8 + -0x30;
      if (pbVar10 == pbVar2) break;
      pbVar3 = pbVar11 + 1;
    } while (pbVar11[-1] - 0x30 < 10);
    if (pbVar10 == pbVar2) {
      return (undefined8 *)0x0;
    }
    if (pbVar11[-1] != 0x5f) {
      return (undefined8 *)0x0;
    }
    uVar9 = lVar8 - 0x2f;
    *param_1 = (long)pbVar11;
  }
  if (pbVar11 == pbVar2) {
    return (undefined8 *)0x0;
  }
  if (*pbVar11 == 0x5f) {
    uVar13 = 0;
  }
  else {
    if (*pbVar11 - 0x3a < 0xfffffff6) {
      return (undefined8 *)0x0;
    }
    lVar7 = 0;
    pbVar3 = pbVar11;
    do {
      pbVar11 = pbVar3 + 1;
      *param_1 = (long)pbVar11;
      lVar8 = (ulong)*pbVar3 + lVar7 * 10;
      lVar7 = lVar8 + -0x30;
      if (pbVar11 == pbVar2) break;
      pbVar3 = pbVar11;
    } while (*pbVar11 - 0x30 < 10);
    if (pbVar11 == pbVar2) {
      return (undefined8 *)0x0;
    }
    if (*pbVar11 != 0x5f) {
      return (undefined8 *)0x0;
    }
    uVar13 = lVar8 - 0x2f;
  }
  *param_1 = (long)(pbVar11 + 1);
  if (*(char *)((long)param_1 + 0x30a) == '\x01') {
    plVar14 = (long *)param_1[0x266];
    lVar7 = plVar14[1];
    plVar4 = plVar14;
    if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
      plVar4 = (long *)malloc(0x1000);
      if (plVar4 == (long *)0x0) goto LAB_0012032c;
      lVar7 = 0;
      *plVar4 = (long)plVar14;
      plVar4[1] = 0;
      param_1[0x266] = (long)plVar4;
    }
    plVar4[1] = lVar7 + 0x20;
    puVar12 = (undefined8 *)((long)plVar4 + lVar7 + 0x10);
    *puVar12 = &UNK_0013e040;
    *(undefined1 *)((long)plVar4 + lVar7 + 0x18) = 8;
    *(ushort *)((long)plVar4 + lVar7 + 0x19) =
         *(ushort *)((long)plVar4 + lVar7 + 0x19) & 0xf000 | 0x540;
    *(byte **)((long)plVar4 + lVar7 + 0x20) = pbVar1;
    *(long *)((long)plVar4 + lVar7 + 0x28) = (long)pbVar11 - (long)pbVar1;
    return puVar12;
  }
  if ((*(char *)((long)param_1 + 0x309) != '\x01') || (uVar9 != 0)) {
    uVar6 = param_1[0x54] - param_1[0x53] >> 3;
    if ((uVar9 < uVar6) &&
       ((plVar4 = *(long **)(param_1[0x53] + uVar9 * 8), plVar4 != (long *)0x0 &&
        (uVar13 < (ulong)(plVar4[1] - *plVar4 >> 3))))) {
      return *(undefined8 **)(*plVar4 + uVar13 * 8);
    }
    if (uVar6 < uVar9) {
      return (undefined8 *)0x0;
    }
    if (param_1[0x62] != uVar9) {
      return (undefined8 *)0x0;
    }
    if (uVar9 == uVar6) {
      local_48 = 0;
      FUN_00120d3c(param_1 + 0x53,&local_48);
    }
    puVar12 = (undefined8 *)FUN_00120e10(param_1,&UNK_0010a112);
    return puVar12;
  }
  plVar14 = (long *)param_1[0x266];
  lVar7 = plVar14[1];
  plVar4 = plVar14;
  if (lVar7 - 0xfc0U < 0xfffffffffffff00f || lVar7 == -0x31) {
    plVar4 = (long *)malloc(0x1000);
    if (plVar4 == (long *)0x0) {
LAB_0012032c:
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar7 = 0;
    *plVar4 = (long)plVar14;
    plVar4[1] = 0;
    param_1[0x266] = (long)plVar4;
  }
  plVar4[1] = lVar7 + 0x30;
  puVar12 = (undefined8 *)((long)plVar4 + lVar7 + 0x10);
  *puVar12 = &UNK_0013e130;
  *(ulong *)((long)plVar4 + lVar7 + 0x20) = uVar13;
  *(undefined8 *)((long)plVar4 + lVar7 + 0x28) = 0;
  *(undefined1 *)((long)plVar4 + lVar7 + 0x30) = 0;
  *(ushort *)((long)plVar4 + lVar7 + 0x19) =
       *(ushort *)((long)plVar4 + lVar7 + 0x19) & 0xf000 | 0xa80;
  plVar14 = (long *)param_1[0x5b];
  plVar5 = (long *)param_1[0x5c];
  *(undefined1 *)((long)plVar4 + lVar7 + 0x18) = 0x2c;
  if (plVar14 == plVar5) {
    plVar4 = (long *)param_1[0x5a];
    lVar7 = (long)plVar14 - (long)plVar4;
    if (plVar4 == param_1 + 0x5d) {
      lVar8 = malloc(lVar7 * 2);
      if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar14 != plVar4) {
        memmove(lVar8,plVar4,lVar7);
      }
      param_1[0x5a] = lVar8;
    }
    else {
      lVar8 = realloc(plVar4);
      param_1[0x5a] = lVar8;
      if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    plVar14 = (long *)(lVar8 + lVar7);
    param_1[0x5c] = lVar8 + (lVar7 >> 2) * 8;
  }
  *plVar14 = (long)puVar12;
  param_1[0x5b] = (long)(plVar14 + 1);
  return puVar12;
}



/* ------------------------------------------------------------
 * 00120334  FUN_00120334
 * undefined FUN_00120334()
 * ------------------------------------------------------------ */

undefined8 * FUN_00120334(long *param_1)

{
  char *pcVar1;
  char *pcVar2;
  long lVar3;
  long *plVar4;
  long lVar5;
  undefined8 *puVar6;
  long *plVar7;
  
  pcVar2 = (char *)*param_1;
  if ((pcVar2 != (char *)param_1[1]) && (*pcVar2 == 'D')) {
    pcVar1 = pcVar2 + 1;
    *param_1 = (long)pcVar1;
    if ((pcVar1 != (char *)param_1[1]) && ((*pcVar1 == 't' || (*pcVar1 == 'T')))) {
      *param_1 = (long)(pcVar2 + 2);
      lVar3 = FUN_00121148();
      if (lVar3 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar2 = (char *)*param_1;
      if ((pcVar2 != (char *)param_1[1]) && (*pcVar2 == 'E')) {
        plVar7 = (long *)param_1[0x266];
        *param_1 = (long)(pcVar2 + 1);
        lVar5 = plVar7[1];
        plVar4 = plVar7;
        if (lVar5 - 0xfb0U < 0xfffffffffffff00f || lVar5 == -0x41) {
          plVar4 = (long *)malloc(0x1000);
          if (plVar4 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
            FUN_00119ab4();
          }
          lVar5 = 0;
          *plVar4 = (long)plVar7;
          plVar4[1] = 0;
          param_1[0x266] = (long)plVar4;
        }
        plVar4[1] = lVar5 + 0x40;
        puVar6 = (undefined8 *)((long)plVar4 + lVar5 + 0x10);
        *puVar6 = &UNK_0013eac0;
        *(undefined1 *)((long)plVar4 + lVar5 + 0x18) = 0x3c;
        *(long *)((long)plVar4 + lVar5 + 0x30) = lVar3;
        *(undefined **)((long)plVar4 + lVar5 + 0x20) = &UNK_0010a989;
        *(undefined8 *)((long)plVar4 + lVar5 + 0x28) = 8;
        *(undefined8 *)((long)plVar4 + lVar5 + 0x38) = 0;
        *(undefined8 *)((long)plVar4 + lVar5 + 0x40) = 0;
        *(ushort *)((long)plVar4 + lVar5 + 0x19) =
             *(ushort *)((long)plVar4 + lVar5 + 0x19) & 0xf000 | 0x540;
        return puVar6;
      }
    }
  }
  return (undefined8 *)0x0;
}



/* ------------------------------------------------------------
 * 00120464  FUN_00120464
 * undefined FUN_00120464()
 * ------------------------------------------------------------ */

undefined8 * FUN_00120464(long *param_1)

{
  undefined8 *puVar1;
  byte *pbVar2;
  byte *pbVar3;
  byte bVar4;
  long *plVar5;
  undefined8 *puVar6;
  long lVar7;
  byte *pbVar8;
  long lVar9;
  uint uVar10;
  undefined4 uVar11;
  long *plVar12;
  
  pbVar2 = (byte *)*param_1;
  pbVar3 = (byte *)param_1[1];
  if ((pbVar2 != pbVar3) && (*pbVar2 == 0x53)) {
    pbVar8 = pbVar2 + 1;
    *param_1 = (long)pbVar8;
    if (pbVar3 != pbVar8) {
      bVar4 = *pbVar8;
      uVar10 = (uint)bVar4;
      if (bVar4 < 0x61) {
        if (bVar4 == 0x5f) {
          *param_1 = (long)(pbVar2 + 2);
          if ((undefined8 *)param_1[0x25] == (undefined8 *)param_1[0x26]) {
            return (undefined8 *)0x0;
          }
          return *(undefined8 **)param_1[0x25];
        }
        if (uVar10 < 0x30) {
          return (undefined8 *)0x0;
        }
      }
      else if (uVar10 < 0x7b) {
        if (bVar4 < 0x69) {
          if (bVar4 == 0x61) {
            uVar11 = 0;
          }
          else if (bVar4 == 0x62) {
            uVar11 = 1;
          }
          else {
            if (uVar10 != 100) {
              return (undefined8 *)0x0;
            }
            uVar11 = 5;
          }
        }
        else if (bVar4 == 0x69) {
          uVar11 = 3;
        }
        else if (bVar4 == 0x6f) {
          uVar11 = 4;
        }
        else {
          if (bVar4 != 0x73) {
            return (undefined8 *)0x0;
          }
          uVar11 = 2;
        }
        plVar12 = (long *)param_1[0x266];
        *param_1 = (long)(pbVar2 + 2);
        lVar9 = plVar12[1];
        plVar5 = plVar12;
        if (lVar9 - 0xfe0U < 0xfffffffffffff00f || lVar9 == -0x11) {
          plVar5 = (long *)malloc(0x1000);
          if (plVar5 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
            FUN_00119ab4();
          }
          lVar9 = 0;
          *plVar5 = (long)plVar12;
          plVar5[1] = 0;
          param_1[0x266] = (long)plVar5;
        }
        plVar5[1] = lVar9 + 0x10;
        puVar1 = (undefined8 *)(lVar9 + 0x10 + (long)plVar5);
        *(undefined1 *)(puVar1 + 1) = 0x30;
        *(undefined4 *)((long)puVar1 + 0xc) = uVar11;
        *(ushort *)((long)puVar1 + 9) = *(ushort *)((long)puVar1 + 9) & 0xf000 | 0x540;
        *puVar1 = &UNK_0013fc18;
        puVar6 = (undefined8 *)FUN_0012d974(param_1,puVar1);
        if (puVar6 == puVar1) {
          return puVar1;
        }
        plVar5 = (long *)param_1[0x26];
        if (plVar5 == (long *)param_1[0x27]) {
          plVar12 = (long *)param_1[0x25];
          lVar9 = (long)plVar5 - (long)plVar12;
          if (plVar12 == param_1 + 0x28) {
            lVar7 = malloc(lVar9 * 2);
            if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar5 != plVar12) {
              memmove(lVar7,plVar12,lVar9);
            }
            param_1[0x25] = lVar7;
          }
          else {
            lVar7 = realloc(plVar12);
            param_1[0x25] = lVar7;
            if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar5 = (long *)(lVar7 + lVar9);
          param_1[0x27] = lVar7 + (lVar9 >> 2) * 8;
        }
        *plVar5 = (long)puVar6;
        param_1[0x26] = (long)(plVar5 + 1);
        return puVar6;
      }
      if ((uVar10 < 0x3a) || (uVar10 - 0x41 < 0x1a)) {
        lVar9 = 0;
        do {
          bVar4 = *pbVar8;
          if (bVar4 < 0x30) break;
          if (bVar4 < 0x3a) {
            lVar7 = -0x30;
          }
          else {
            if (0x19 < bVar4 - 0x41) break;
            lVar7 = -0x37;
          }
          pbVar8 = pbVar8 + 1;
          *param_1 = (long)pbVar8;
          lVar9 = (ulong)bVar4 + lVar9 * 0x24 + lVar7;
        } while (pbVar8 != pbVar3);
        if ((pbVar8 != pbVar3) && (*pbVar8 == 0x5f)) {
          *param_1 = (long)(pbVar8 + 1);
          if (lVar9 + 1U < (ulong)(param_1[0x26] - param_1[0x25] >> 3)) {
            return *(undefined8 **)(param_1[0x25] + (lVar9 + 1U) * 8);
          }
        }
      }
    }
  }
  return (undefined8 *)0x0;
}



/* ------------------------------------------------------------
 * 00120738  FUN_00120738
 * undefined FUN_00120738()
 * ------------------------------------------------------------ */

undefined8 * FUN_00120738(long *param_1,undefined1 *param_2,long param_3,long param_4)

{
  char *pcVar1;
  byte bVar2;
  ulong uVar3;
  undefined8 *puVar4;
  long *plVar5;
  long lVar6;
  long lVar7;
  bool bVar8;
  byte *pbVar9;
  long lVar10;
  undefined8 *puVar11;
  long lVar12;
  byte *pbVar13;
  undefined *puVar14;
  undefined1 uVar15;
  byte *pbVar16;
  long *plVar17;
  long lVar18;
  bool bVar19;
  undefined1 auVar20 [16];
  long local_78;
  long local_70;
  undefined1 local_64 [4];
  long local_48;
  
  local_78 = param_4;
  local_70 = param_3;
  uVar3 = FUN_0011eea0(param_1,&local_78);
  if ((uVar3 & 1) != 0) {
    return (undefined8 *)0x0;
  }
  pbVar9 = (byte *)*param_1;
  pbVar13 = (byte *)param_1[1];
  if (param_3 == 0) {
LAB_001207b4:
    bVar19 = true;
joined_r0x001207bc:
    if ((pbVar9 != pbVar13) && (*pbVar9 == 0x4c)) {
      pbVar9 = pbVar9 + 1;
      *param_1 = (long)pbVar9;
    }
    if (pbVar13 == pbVar9) goto LAB_001208bc;
    bVar2 = *pbVar9;
    if (bVar2 < 0x31) {
LAB_0012081c:
      if (((ulong)((long)pbVar13 - (long)pbVar9) < 2) || (*(short *)pbVar9 != 0x4344)) {
        if (1 < *pbVar9 - 0x43) goto LAB_001208bc;
        if (param_3 == 0) {
          return (undefined8 *)0x0;
        }
        if (local_78 != 0) {
          return (undefined8 *)0x0;
        }
        if (*(char *)(param_3 + 8) == '0') {
          local_48 = param_3;
          param_3 = FUN_0012e248(param_1,&local_48);
          pbVar9 = (byte *)*param_1;
          pbVar13 = (byte *)param_1[1];
          local_70 = param_3;
        }
        if (pbVar9 == pbVar13) {
          return (undefined8 *)0x0;
        }
        if (*pbVar9 == 0x43) {
          pbVar16 = pbVar9 + 1;
          *param_1 = (long)pbVar16;
          if ((pbVar16 == pbVar13) || (*pbVar16 != 0x49)) {
            bVar8 = false;
          }
          else {
            pbVar16 = pbVar9 + 2;
            bVar8 = true;
            *param_1 = (long)pbVar16;
          }
          if (pbVar13 == pbVar16) {
            return (undefined8 *)0x0;
          }
          if (4 < *pbVar16 - 0x31) {
            return (undefined8 *)0x0;
          }
          local_48 = CONCAT44(local_48._4_4_,*pbVar16 - 0x30);
          *param_1 = (long)(pbVar16 + 1);
          if (param_2 != (undefined1 *)0x0) {
            *param_2 = 1;
          }
          if ((bVar8) && (lVar12 = FUN_0011d624(param_1,param_2), lVar12 == 0)) {
            puVar4 = (undefined8 *)0x0;
            goto LAB_001208cc;
          }
          local_64[0] = 0;
        }
        else {
          if ((ulong)((long)pbVar13 - (long)pbVar9) < 2) {
            return (undefined8 *)0x0;
          }
          if (*pbVar9 != 0x44) {
            return (undefined8 *)0x0;
          }
          bVar2 = pbVar9[1];
          if (0x35 < bVar2) {
            return (undefined8 *)0x0;
          }
          if ((1L << ((ulong)bVar2 & 0x3f) & 0x37000000000000U) == 0) {
            return (undefined8 *)0x0;
          }
          local_48 = CONCAT44(local_48._4_4_,bVar2 - 0x30);
          *param_1 = (long)(pbVar9 + 2);
          if (param_2 != (undefined1 *)0x0) {
            *param_2 = 1;
          }
          local_64[0] = 1;
        }
        puVar4 = (undefined8 *)FUN_0012e2ec(param_1,&local_70,local_64,&local_48);
      }
      else {
        lVar12 = param_1[2];
        lVar10 = param_1[3];
        *param_1 = (long)(pbVar9 + 2);
        lVar6 = FUN_0011f320(param_1);
        if (lVar6 == 0) {
          return (undefined8 *)0x0;
        }
        while( true ) {
          plVar5 = (long *)param_1[3];
          if (plVar5 == (long *)param_1[4]) {
            plVar17 = (long *)param_1[2];
            lVar18 = (long)plVar5 - (long)plVar17;
            if (plVar17 == param_1 + 5) {
              lVar7 = malloc(lVar18 * 2);
              if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar5 != param_1 + 5) {
                memmove(lVar7,plVar17,lVar18);
              }
              param_1[2] = lVar7;
            }
            else {
              lVar7 = realloc(plVar17);
              param_1[2] = lVar7;
              if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar5 = (long *)(lVar7 + lVar18);
            param_1[4] = lVar7 + (lVar18 >> 2) * 8;
          }
          *plVar5 = lVar6;
          pcVar1 = (char *)*param_1;
          param_1[3] = (long)(plVar5 + 1);
          if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 'E')) break;
          lVar6 = FUN_0011f320(param_1);
          if (lVar6 == 0) {
            return (undefined8 *)0x0;
          }
        }
        *param_1 = (long)(pcVar1 + 1);
        auVar20 = FUN_0011e1f0(param_1,lVar10 - lVar12 >> 3);
        plVar17 = (long *)param_1[0x266];
        lVar12 = plVar17[1];
        plVar5 = plVar17;
        if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
          plVar5 = (long *)malloc(0x1000);
          if (plVar5 == (long *)0x0) goto LAB_00120c90;
          lVar12 = 0;
          *plVar5 = (long)plVar17;
          plVar5[1] = 0;
          param_1[0x266] = (long)plVar5;
        }
        plVar5[1] = lVar12 + 0x20;
        puVar4 = (undefined8 *)((long)plVar5 + lVar12 + 0x10);
        *puVar4 = &UNK_0013fd80;
        *(undefined1 (*) [16])((long)plVar5 + lVar12 + 0x20) = auVar20;
        *(undefined1 *)((long)plVar5 + lVar12 + 0x18) = 0x35;
        *(ushort *)((long)plVar5 + lVar12 + 0x19) =
             *(ushort *)((long)plVar5 + lVar12 + 0x19) & 0xf000 | 0x540;
      }
    }
    else if (bVar2 < 0x3a) {
      puVar4 = (undefined8 *)FUN_0011f320(param_1);
    }
    else {
      if (bVar2 != 0x55) goto LAB_0012081c;
      puVar4 = (undefined8 *)FUN_001279dc(param_1,param_2);
    }
  }
  else {
    if (pbVar9 != pbVar13) {
      if (*pbVar9 != 0x46) goto LAB_001207b4;
      bVar19 = false;
      pbVar9 = pbVar9 + 1;
      *param_1 = (long)pbVar9;
      goto joined_r0x001207bc;
    }
    bVar19 = true;
LAB_001208bc:
    puVar4 = (undefined8 *)FUN_0012d2a4(param_1,param_2);
  }
LAB_001208cc:
  lVar12 = local_78;
  if ((puVar4 == (undefined8 *)0x0) || (local_78 == 0)) {
    if (puVar4 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
  }
  else {
    plVar17 = (long *)param_1[0x266];
    lVar10 = plVar17[1];
    plVar5 = plVar17;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      plVar5 = (long *)malloc(0x1000);
      if (plVar5 == (long *)0x0) goto LAB_00120c90;
      lVar10 = 0;
      *plVar5 = (long)plVar17;
      plVar5[1] = 0;
      param_1[0x266] = (long)plVar5;
    }
    plVar5[1] = lVar10 + 0x20;
    puVar11 = (undefined8 *)((long)plVar5 + lVar10 + 0x10);
    *puVar11 = &UNK_0013fe70;
    *(long *)((long)plVar5 + lVar10 + 0x20) = lVar12;
    *(undefined8 **)((long)plVar5 + lVar10 + 0x28) = puVar4;
    *(undefined1 *)((long)plVar5 + lVar10 + 0x18) = 0x1c;
    *(ushort *)((long)plVar5 + lVar10 + 0x19) =
         *(ushort *)((long)plVar5 + lVar10 + 0x19) & 0xf000 | 0x540;
    puVar4 = puVar11;
  }
  puVar4 = (undefined8 *)FUN_0012d974(param_1,puVar4);
  if (puVar4 == (undefined8 *)0x0) {
    bVar19 = true;
  }
  if (bVar19) {
    if (param_3 == 0) {
      return puVar4;
    }
    if (puVar4 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    plVar5 = (long *)param_1[0x266];
    lVar12 = plVar5[1];
    if (0xfffffffffffff00e < lVar12 - 0xfd0U && lVar12 != -0x21) {
      puVar14 = &UNK_0013ff60;
      uVar15 = 0x18;
      goto LAB_00120a0c;
    }
    plVar17 = (long *)malloc(0x1000);
    if (plVar17 == (long *)0x0) goto LAB_00120c90;
    puVar14 = &UNK_0013ff60;
    uVar15 = 0x18;
    *plVar17 = (long)plVar5;
    plVar17[1] = 0;
  }
  else {
    plVar5 = (long *)param_1[0x266];
    lVar12 = plVar5[1];
    if (0xfffffffffffff00e < lVar12 - 0xfd0U && lVar12 != -0x21) {
      puVar14 = &UNK_0013fee8;
      uVar15 = 0x19;
      goto LAB_00120a0c;
    }
    plVar17 = (long *)malloc(0x1000);
    if (plVar17 == (long *)0x0) {
LAB_00120c90:
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    *plVar17 = (long)plVar5;
    plVar17[1] = 0;
    puVar14 = &UNK_0013fee8;
    uVar15 = 0x19;
  }
  lVar12 = 0;
  param_1[0x266] = (long)plVar17;
  plVar5 = plVar17;
LAB_00120a0c:
  plVar5[1] = lVar12 + 0x20;
  puVar11 = (undefined8 *)((long)plVar5 + lVar12 + 0x10);
  *puVar11 = puVar14;
  *(long *)((long)plVar5 + lVar12 + 0x20) = param_3;
  *(undefined8 **)((long)plVar5 + lVar12 + 0x28) = puVar4;
  *(undefined1 *)((long)plVar5 + lVar12 + 0x18) = uVar15;
  *(ushort *)((long)plVar5 + lVar12 + 0x19) =
       *(ushort *)((long)plVar5 + lVar12 + 0x19) & 0xf000 | 0x540;
  return puVar11;
}



/* ------------------------------------------------------------
 * 00120c9c  FUN_00120c9c
 * undefined FUN_00120c9c()
 * ------------------------------------------------------------ */

void FUN_00120c9c(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  plVar3 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar3[1];
  plVar1 = plVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar3;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 8;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 00120d3c  FUN_00120d3c
 * undefined FUN_00120d3c()
 * ------------------------------------------------------------ */

void FUN_00120d3c(long *param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  long *plVar3;
  long *plVar4;
  
  plVar4 = (long *)param_1[1];
  if (plVar4 == (long *)param_1[2]) {
    plVar3 = (long *)*param_1;
    lVar2 = (long)plVar4 - (long)plVar3;
    if (plVar3 == param_1 + 3) {
      lVar1 = malloc(lVar2 * 2);
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar4 != plVar3) {
        memmove(lVar1,plVar3,lVar2);
      }
      *param_1 = lVar1;
    }
    else {
      lVar1 = realloc(plVar3);
      *param_1 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    plVar4 = (long *)(lVar1 + lVar2);
    param_1[2] = lVar1 + (lVar2 >> 2) * 8;
  }
  *plVar4 = *param_2;
  param_1[1] = (long)(plVar4 + 1);
  return;
}



/* ------------------------------------------------------------
 * 00120e10  FUN_00120e10
 * undefined FUN_00120e10()
 * ------------------------------------------------------------ */

undefined8 * FUN_00120e10(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  undefined8 *puVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar1 = plVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar3 + 0x20;
  uVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)plVar1 + lVar3 + 0x10);
  *puVar4 = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar3 + 0x18) = 8;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x20) = param_2;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x28) = uVar2;
  *(ushort *)((long)plVar1 + lVar3 + 0x19) =
       *(ushort *)((long)plVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* ------------------------------------------------------------
 * 00120ebc  FUN_00120ebc
 * undefined FUN_00120ebc()
 * ------------------------------------------------------------ */

byte FUN_00120ebc(long param_1)

{
  byte bVar1;
  byte bVar2;
  undefined8 *puVar3;
  
  bVar1 = *(byte *)(param_1 + 0x20);
  if ((bVar1 & 1) == 0) {
    puVar3 = *(undefined8 **)(param_1 + 0x18);
    *(undefined1 *)(param_1 + 0x20) = 1;
    if ((char)*(ushort *)((long)puVar3 + 9) < -0x40) {
      bVar2 = (**(code **)*puVar3)(puVar3);
    }
    else {
      bVar2 = (*(ushort *)((long)puVar3 + 9) & 0xc0) == 0;
    }
    *(byte *)(param_1 + 0x20) = bVar1;
  }
  else {
    bVar2 = 0;
  }
  return bVar2 & 1;
}



/* ------------------------------------------------------------
 * 00121148  FUN_00121148
 * undefined FUN_00121148()
 * ------------------------------------------------------------ */

undefined8 * FUN_00121148(long *param_1)

{
  char *pcVar1;
  byte bVar2;
  char cVar3;
  short sVar4;
  bool bVar5;
  bool bVar6;
  undefined8 *puVar7;
  long lVar8;
  long lVar9;
  long lVar10;
  long lVar11;
  long lVar12;
  long **pplVar13;
  int iVar14;
  byte *pbVar15;
  byte *pbVar16;
  ulong uVar17;
  ulong uVar18;
  ulong uVar19;
  ulong uVar20;
  long *plVar21;
  long lVar22;
  long *plVar23;
  byte *pbVar24;
  long *plVar25;
  undefined1 uVar26;
  undefined1 auVar27 [16];
  byte abStack_9c [4];
  undefined1 local_98 [16];
  long *local_88;
  ulong uStack_80;
  long local_78;
  undefined1 local_70 [16];
  undefined1 local_48 [4];
  uint local_44;
  
  pbVar15 = (byte *)*param_1;
  pbVar24 = (byte *)param_1[1];
  uVar17 = (long)pbVar24 - (long)pbVar15;
  if (uVar17 < 2) goto LAB_0012117c;
  sVar4 = *(short *)pbVar15;
  if (sVar4 == 0x7367) {
    pbVar15 = pbVar15 + 2;
    uVar26 = 1;
    uVar17 = (long)pbVar24 - (long)pbVar15;
    *param_1 = (long)pbVar15;
    local_48[0] = 1;
    if (uVar17 < 2) goto LAB_0012117c;
  }
  else {
    uVar26 = 0;
    local_48[0] = 0;
  }
  uVar18 = 0;
  uVar19 = 0x3e;
  pbVar16 = pbVar15 + 1;
  bVar2 = *pbVar15;
  do {
    uVar20 = uVar18 + uVar19 >> 1;
    if ((byte)(&UNK_0013e198)[uVar20 * 0x10] < bVar2) {
      uVar18 = uVar20 + 1;
    }
    else if ((&UNK_0013e198)[uVar20 * 0x10] == bVar2) {
      if ((byte)(&UNK_0013e199)[uVar20 * 0x10] < *pbVar16) {
        uVar18 = uVar20 + 1;
        uVar20 = uVar19;
      }
      uVar19 = uVar20;
    }
    else {
      uVar19 = uVar20;
    }
  } while (uVar19 != uVar18);
  lVar12 = uVar18 * 0x10;
  if (((&UNK_0013e198)[lVar12] != bVar2) || ((&UNK_0013e199)[lVar12] != *pbVar16)) {
    if (bVar2 != 0x66) {
      if (bVar2 == 0x54) {
        puVar7 = (undefined8 *)FUN_0011ff6c(param_1);
        return puVar7;
      }
      if (bVar2 == 0x4c) {
        puVar7 = (undefined8 *)FUN_00122b40(param_1);
        return puVar7;
      }
      if (*(short *)pbVar15 == 0x6c69) {
        lVar12 = param_1[2];
        lVar11 = param_1[3];
        pbVar15 = pbVar15 + 2;
        *param_1 = (long)pbVar15;
        do {
          if ((pbVar15 != pbVar24) && (*pbVar15 == 0x45)) {
            *param_1 = (long)(pbVar15 + 1);
            local_70 = FUN_0011e1f0(param_1,lVar11 - lVar12 >> 3);
            puVar7 = (undefined8 *)FUN_00123ae4(param_1,local_70);
            return puVar7;
          }
          lVar9 = FUN_00123888(param_1);
          if (lVar9 == 0) {
            return (undefined8 *)0x0;
          }
          plVar21 = (long *)param_1[3];
          if (plVar21 == (long *)param_1[4]) {
            plVar25 = (long *)param_1[2];
            lVar22 = (long)plVar21 - (long)plVar25;
            if (plVar25 == param_1 + 5) {
              lVar10 = malloc(lVar22 * 2);
              if (lVar10 == 0) goto LAB_001224b8;
              if (plVar21 != param_1 + 5) {
                memmove(lVar10,plVar25,lVar22);
              }
              param_1[2] = lVar10;
            }
            else {
              lVar10 = realloc(plVar25);
              param_1[2] = lVar10;
              if (lVar10 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar21 = (long *)(lVar10 + lVar22);
            param_1[4] = lVar10 + (lVar22 >> 2) * 8;
          }
          *plVar21 = lVar9;
          pbVar15 = (byte *)*param_1;
          pbVar24 = (byte *)param_1[1];
          param_1[3] = (long)(plVar21 + 1);
        } while( true );
      }
      uVar17 = (long)pbVar24 - (long)pbVar15;
      if (1 < uVar17) {
        if (*(short *)pbVar15 == 0x636d) {
          *param_1 = (long)(pbVar15 + 2);
          puVar7 = (undefined8 *)FUN_00123b88(param_1);
          return puVar7;
        }
        if (*(short *)pbVar15 == 0x786e) {
          *param_1 = (long)(pbVar15 + 2);
          local_70._0_8_ = FUN_00121148(param_1);
          if (local_70._0_8_ == 0) {
            return (undefined8 *)0x0;
          }
          local_88 = (long *)CONCAT44(local_88._4_4_,2);
          puVar7 = (undefined8 *)FUN_00123cf8(param_1,local_70,&local_88);
          return puVar7;
        }
      }
      if (pbVar24 != pbVar15) {
        if ((uVar17 < 2) || (bVar2 != 0x72)) {
          if (uVar17 < 2) goto LAB_00121620;
        }
        else if ((*pbVar16 | 0x20) == 0x71) {
          puVar7 = (undefined8 *)FUN_00123db8(param_1);
          return puVar7;
        }
        if (*(short *)pbVar15 == 0x6f73) {
          *param_1 = (long)(pbVar15 + 2);
          puVar7 = (undefined8 *)FUN_00124288(param_1);
          return puVar7;
        }
      }
LAB_00121620:
      uVar17 = FUN_0011b088(param_1,&UNK_0010adbc,2);
      if ((uVar17 & 1) != 0) {
        local_70._0_8_ = FUN_00121148(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
        puVar7 = (undefined8 *)FUN_001245e0(param_1,local_70);
        return puVar7;
      }
      uVar17 = FUN_0011b088(param_1,&UNK_0010a162,2);
      if ((uVar17 & 1) != 0) {
        if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'T')) {
          local_70._0_8_ = FUN_0011ff6c(param_1);
          if (local_70._0_8_ == 0) {
            return (undefined8 *)0x0;
          }
          puVar7 = (undefined8 *)FUN_00124680(param_1,local_70);
          return puVar7;
        }
        local_70._0_8_ = FUN_001234c4(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
LAB_001221a8:
        puVar7 = (undefined8 *)FUN_00124720(param_1,local_70);
        return puVar7;
      }
      uVar17 = FUN_0011b088(param_1,&UNK_0010a454,2);
      if ((uVar17 & 1) != 0) {
        lVar12 = param_1[2];
        lVar11 = param_1[3];
        while ((pcVar1 = (char *)*param_1, pcVar1 == (char *)param_1[1] || (*pcVar1 != 'E'))) {
          lVar9 = FUN_0011dd44(param_1);
          if (lVar9 == 0) {
            return (undefined8 *)0x0;
          }
          plVar21 = (long *)param_1[3];
          if (plVar21 == (long *)param_1[4]) {
            plVar25 = (long *)param_1[2];
            lVar22 = (long)plVar21 - (long)plVar25;
            if (plVar25 == param_1 + 5) {
              lVar10 = malloc(lVar22 * 2);
              if (lVar10 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar21 != param_1 + 5) {
                memmove(lVar10,plVar25,lVar22);
              }
              param_1[2] = lVar10;
            }
            else {
              lVar10 = realloc(plVar25);
              param_1[2] = lVar10;
              if (lVar10 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar21 = (long *)(lVar10 + lVar22);
            param_1[4] = lVar10 + (lVar22 >> 2) * 8;
          }
          *plVar21 = lVar9;
          param_1[3] = (long)(plVar21 + 1);
        }
        *param_1 = (long)(pcVar1 + 1);
        local_70 = FUN_0011e1f0(param_1,lVar11 - lVar12 >> 3);
        lVar12 = FUN_001247d4(param_1,local_70);
        local_70._0_8_ = lVar12;
        goto LAB_001221a8;
      }
      uVar17 = FUN_0011b088(param_1,&UNK_0010b450,2);
      if ((uVar17 & 1) != 0) {
        local_88 = (long *)FUN_0011bcac(param_1);
        if (local_88 == (long *)0x0) {
          return (undefined8 *)0x0;
        }
        lVar12 = param_1[2];
        lVar11 = param_1[3];
        while ((pcVar1 = (char *)*param_1, pcVar1 == (char *)param_1[1] || (*pcVar1 != 'E'))) {
          local_70._0_8_ = FUN_00123888(param_1);
          if (local_70._0_8_ == 0) {
            return (undefined8 *)0x0;
          }
          FUN_0011e07c(param_1 + 2,local_70);
        }
        *param_1 = (long)(pcVar1 + 1);
        local_70 = FUN_0011e1f0(param_1,lVar11 - lVar12 >> 3);
        puVar7 = (undefined8 *)FUN_00124870(param_1,&local_88,local_70);
        return puVar7;
      }
      uVar17 = FUN_0011b088(param_1,&UNK_0010b2a6,2);
      if ((uVar17 & 1) != 0) {
        puVar7 = (undefined8 *)FUN_0012491c(param_1,&UNK_0010b453);
        return puVar7;
      }
      uVar17 = FUN_0011b088(param_1,&UNK_0010b459,2);
      if ((uVar17 & 1) != 0) {
        local_70._0_8_ = FUN_00121148(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
        puVar7 = (undefined8 *)FUN_001249c8(param_1,local_70);
        return puVar7;
      }
      pcVar1 = (char *)*param_1;
      if ((pcVar1 == (char *)param_1[1]) || (*pcVar1 != 'u')) {
        puVar7 = (undefined8 *)FUN_00124a68(param_1,sVar4 == 0x7367);
        return puVar7;
      }
      *param_1 = (long)(pcVar1 + 1);
      local_88 = (long *)FUN_0011f320(param_1);
      if (local_88 == (long *)0x0) {
        return (undefined8 *)0x0;
      }
      auVar27 = (**(code **)(*local_88 + 0x38))();
      if (((auVar27._8_8_ == 8) && (*auVar27._0_8_ == 0x666f646975755f5f)) &&
         (pcVar1 = (char *)*param_1, pcVar1 != (char *)param_1[1])) {
        if (*pcVar1 == 'z') {
          *param_1 = (long)(pcVar1 + 1);
          local_98._0_8_ = FUN_00121148(param_1);
        }
        else {
          if (*pcVar1 != 't') goto LAB_001222a0;
          *param_1 = (long)(pcVar1 + 1);
          local_98._0_8_ = FUN_0011bcac(param_1);
        }
        if ((long *)local_98._0_8_ == (long *)0x0) {
          return (undefined8 *)0x0;
        }
        lVar12 = param_1[3] - param_1[2];
        FUN_0011e07c(param_1 + 2,local_98);
      }
      else {
LAB_001222a0:
        lVar12 = param_1[3] - param_1[2];
        while( true ) {
          pcVar1 = (char *)*param_1;
          if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 'E')) break;
          local_70._0_8_ = FUN_0011dd44(param_1);
          if (local_70._0_8_ == 0) {
            return (undefined8 *)0x0;
          }
          FUN_0011e07c(param_1 + 2,local_70);
        }
        *param_1 = (long)(pcVar1 + 1);
      }
      local_70 = FUN_0011e1f0(param_1,lVar12 >> 3);
      iVar14 = 1;
      pplVar13 = &local_88;
      local_44 = local_44 & 0xffffff00;
LAB_001220c0:
      local_78 = CONCAT44(local_78._4_4_,iVar14);
      puVar7 = (undefined8 *)FUN_00122824(param_1,pplVar13,local_70,&local_44,&local_78);
      return puVar7;
    }
    if ((*pbVar16 == 0x70) ||
       (((uVar17 != 2 && (*pbVar16 == 0x4c)) && (0xfffffff5 < pbVar15[2] - 0x3a)))) {
      puVar7 = (undefined8 *)FUN_001234c4(param_1);
      return puVar7;
    }
    if ((pbVar15 != pbVar24) && (*param_1 = (long)pbVar16, pbVar24 != pbVar16)) {
      bVar2 = *pbVar16;
      if (bVar2 < 0x6c) {
        if (bVar2 == 0x4c) {
          bVar6 = true;
          bVar5 = true;
        }
        else {
          if (bVar2 != 0x52) {
            return (undefined8 *)0x0;
          }
          bVar6 = false;
          bVar5 = true;
        }
      }
      else if (bVar2 == 0x6c) {
        bVar5 = false;
        bVar6 = true;
      }
      else {
        if (bVar2 != 0x72) {
          return (undefined8 *)0x0;
        }
        bVar6 = false;
        bVar5 = false;
      }
      *param_1 = (long)(pbVar15 + 2);
      if (1 < (ulong)((long)pbVar24 - (long)(pbVar15 + 2))) {
        bVar2 = pbVar15[2];
        uVar17 = 0;
        uVar18 = 0x3e;
        do {
          uVar19 = uVar17 + uVar18 >> 1;
          if ((byte)(&UNK_0013e198)[uVar19 * 0x10] < bVar2) {
            uVar17 = uVar19 + 1;
          }
          else if ((&UNK_0013e198)[uVar19 * 0x10] == bVar2) {
            if ((byte)(&UNK_0013e199)[uVar19 * 0x10] < pbVar15[3]) {
              uVar17 = uVar19 + 1;
              uVar19 = uVar18;
            }
            uVar18 = uVar19;
          }
          else {
            uVar18 = uVar19;
          }
        } while (uVar18 != uVar17);
        lVar12 = uVar17 * 0x10;
        if (((&UNK_0013e198)[lVar12] == bVar2) && ((&UNK_0013e199)[lVar12] == pbVar15[3])) {
          cVar3 = (&UNK_0013e19a)[lVar12];
          *param_1 = (long)(pbVar15 + 4);
          if ((cVar3 == '\x02') ||
             ((cVar3 == '\x04' &&
              (lVar9 = *(long *)(&UNK_0013e1a0 + lVar12), lVar11 = strlen(lVar9),
              *(char *)(lVar9 + lVar11 + -1) == '*')))) {
            lVar11 = FUN_00121148(param_1);
            if (lVar11 == 0) {
              return (undefined8 *)0x0;
            }
            if (bVar5) {
              lVar22 = FUN_00121148(param_1);
              if (lVar22 == 0) {
                return (undefined8 *)0x0;
              }
              lVar10 = lVar22;
              lVar9 = lVar11;
              if (!bVar6) {
                lVar10 = lVar11;
                lVar9 = lVar22;
              }
              lVar11 = lVar10;
            }
            else {
              lVar9 = 0;
            }
            plVar21 = *(long **)(&UNK_0013e1a0 + lVar12);
            uVar17 = strlen(plVar21);
            if ((uVar17 < 8) || (*plVar21 != 0x726f74617265706f)) goto LAB_00122498;
            lVar12 = uVar17 - 8;
            plVar25 = plVar21 + 1;
            if ((lVar12 != 0) && ((char)*plVar25 == ' ')) {
              plVar25 = (long *)((long)plVar21 + 9);
              lVar12 = uVar17 - 9;
            }
            plVar23 = (long *)param_1[0x266];
            lVar22 = plVar23[1];
            plVar21 = plVar23;
            if (lVar22 - 0xfb0U < 0xfffffffffffff00f || lVar22 == -0x41) {
              plVar21 = (long *)malloc(0x1000);
              if (plVar21 == (long *)0x0) goto LAB_001224dc;
              lVar22 = 0;
              *plVar21 = (long)plVar23;
              plVar21[1] = 0;
              param_1[0x266] = (long)plVar21;
            }
            plVar21[1] = lVar22 + 0x40;
            puVar7 = (undefined8 *)((long)plVar21 + lVar22 + 0x10);
            *puVar7 = &UNK_0013f330;
            *(undefined1 *)((long)plVar21 + lVar22 + 0x18) = 0x47;
            *(long *)((long)plVar21 + lVar22 + 0x20) = lVar11;
            *(long *)((long)plVar21 + lVar22 + 0x28) = lVar9;
            *(long **)((long)plVar21 + lVar22 + 0x30) = plVar25;
            *(long *)((long)plVar21 + lVar22 + 0x38) = lVar12;
            *(ushort *)((long)plVar21 + lVar22 + 0x19) =
                 *(ushort *)((long)plVar21 + lVar22 + 0x19) & 0xf000 | 0x540;
            *(bool *)((long)plVar21 + lVar22 + 0x40) = bVar6;
            return puVar7;
          }
        }
      }
    }
    goto LAB_0012117c;
  }
  plVar21 = *(long **)(&UNK_0013e1a0 + lVar12);
  pbVar16 = pbVar15 + 2;
  *param_1 = (long)pbVar16;
  uVar17 = strlen(plVar21);
  if ((byte)(&UNK_0013e19a)[lVar12] < 0xb) {
    if ((uVar17 < 8) || (*plVar21 != 0x726f74617265706f)) {
LAB_00122498:
      FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0xbc1,&UNK_0010a9a6);
LAB_001224b8:
                    /* WARNING: Subroutine does not return */
      abort();
    }
    uVar18 = uVar17 - 8;
    plVar25 = plVar21 + 1;
    if (uVar18 != 0) {
      if ((char)*plVar25 == ' ') {
        plVar25 = (long *)((long)plVar21 + 9);
        uVar18 = uVar17 - 9;
      }
    }
  }
  else {
    plVar25 = plVar21;
    uVar18 = uVar17;
  }
  puVar7 = (undefined8 *)0x0;
  local_88 = plVar25;
  uStack_80 = uVar18;
  local_70._0_8_ = plVar25;
  local_70._8_8_ = uVar18;
  switch((&UNK_0013e19a)[lVar12]) {
  case 0:
    bVar2 = (&UNK_0013e19b)[lVar12];
    lVar12 = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if (lVar12 != 0) {
      plVar23 = (long *)param_1[0x266];
      lVar11 = plVar23[1];
      plVar21 = plVar23;
      if (lVar11 - 0xfc0U < 0xfffffffffffff00f || lVar11 == -0x31) {
        plVar21 = (long *)malloc(0x1000);
        if (plVar21 == (long *)0x0) {
LAB_001224dc:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar11 = 0;
        *plVar21 = (long)plVar23;
        plVar21[1] = 0;
        param_1[0x266] = (long)plVar21;
      }
      plVar21[1] = lVar11 + 0x30;
      puVar7 = (undefined8 *)((long)plVar21 + lVar11 + 0x10);
      *puVar7 = &UNK_0013e610;
      *(undefined1 *)((long)plVar21 + lVar11 + 0x18) = 0x42;
      *(long **)((long)plVar21 + lVar11 + 0x20) = plVar25;
      *(ulong *)((long)plVar21 + lVar11 + 0x28) = uVar18;
      *(long *)((long)plVar21 + lVar11 + 0x30) = lVar12;
      *(ushort *)((long)plVar21 + lVar11 + 0x19) =
           *(ushort *)((long)plVar21 + lVar11 + 0x19) & 0xf000 | bVar2 >> 1 | 0x540;
    }
    break;
  case 1:
    if ((pbVar16 == pbVar24) || (*pbVar16 != 0x5f)) {
      local_70._0_8_ = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if (local_70._0_8_ != 0) {
        local_98._0_4_ = (int)(char)(&UNK_0013e19b)[lVar12] >> 1;
        puVar7 = (undefined8 *)FUN_001224f0(param_1,local_70,&local_88,local_98);
      }
    }
    else {
      cVar3 = (&UNK_0013e19b)[lVar12];
      *param_1 = (long)(pbVar15 + 3);
      local_78 = CONCAT44(local_78._4_4_,(int)cVar3 >> 1);
      local_98._0_8_ = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        puVar7 = (undefined8 *)func_0x00125674(param_1,local_70,local_98,&local_78);
      }
    }
    break;
  case 2:
    local_44 = (int)(char)(&UNK_0013e19b)[lVar12] >> 1;
    local_98._0_8_ = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if ((long *)local_98._0_8_ != (long *)0x0) {
      local_78 = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if (local_78 != 0) {
        puVar7 = (undefined8 *)FUN_00125090(param_1,local_98,local_70,&local_78,&local_44);
      }
    }
    break;
  case 3:
    local_70._0_8_ = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_0013e19b)[lVar12] >> 1);
        puVar7 = (undefined8 *)FUN_001225b0(param_1,local_70,local_98,&local_78);
      }
    }
    break;
  case 4:
    local_70._0_8_ = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_0013e19b)[lVar12] >> 1);
        puVar7 = (undefined8 *)func_0x0012266c(param_1,local_70,&local_88,local_98,&local_78);
      }
    }
    break;
  case 5:
    lVar11 = param_1[2];
    lVar9 = param_1[3];
    plVar21 = param_1 + 5;
    while ((pbVar16 == pbVar24 || (*pbVar16 != 0x5f))) {
      lVar22 = FUN_00121148(param_1);
      if (lVar22 == 0) {
        return (undefined8 *)0x0;
      }
      plVar25 = (long *)param_1[3];
      if (plVar25 == (long *)param_1[4]) {
        plVar23 = (long *)param_1[2];
        lVar10 = (long)plVar25 - (long)plVar23;
        if (plVar23 == plVar21) {
          lVar8 = malloc(lVar10 * 2);
          if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar25 != plVar21) {
            memmove(lVar8,plVar23,lVar10);
          }
          param_1[2] = lVar8;
        }
        else {
          lVar8 = realloc(plVar23);
          param_1[2] = lVar8;
          if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar25 = (long *)(lVar8 + lVar10);
        param_1[4] = lVar8 + (lVar10 >> 2) * 8;
      }
      *plVar25 = lVar22;
      pbVar16 = (byte *)*param_1;
      pbVar24 = (byte *)param_1[1];
      param_1[3] = (long)(plVar25 + 1);
    }
    *param_1 = (long)(pbVar16 + 1);
    local_70 = FUN_0011e1f0(param_1,lVar9 - lVar11 >> 3);
    local_78 = FUN_0011bcac(param_1);
    if (local_78 == 0) {
      return (undefined8 *)0x0;
    }
    uVar17 = FUN_0011b088(param_1,&UNK_0010ac4a,2);
    lVar11 = param_1[2];
    lVar9 = param_1[3];
    while( true ) {
      pcVar1 = (char *)*param_1;
      if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 'E')) {
        *param_1 = (long)(pcVar1 + 1);
        local_98 = FUN_0011e1f0(param_1,lVar9 - lVar11 >> 3);
        abStack_9c[0] = (&UNK_0013e19b)[lVar12] & 1;
        local_44 = (int)(char)(&UNK_0013e19b)[lVar12] >> 1;
        puVar7 = (undefined8 *)
                 func_0x00122738(param_1,local_70,&local_78,local_98,local_48,abStack_9c,&local_44);
        return puVar7;
      }
      if ((uVar17 & 1) == 0) break;
      lVar22 = FUN_00121148(param_1);
      if (lVar22 == 0) {
        return (undefined8 *)0x0;
      }
      plVar25 = (long *)param_1[3];
      if (plVar25 == (long *)param_1[4]) {
        plVar23 = (long *)param_1[2];
        lVar10 = (long)plVar25 - (long)plVar23;
        if (plVar23 == plVar21) {
          lVar8 = malloc(lVar10 * 2);
          if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar25 != plVar21) {
            memmove(lVar8,plVar23,lVar10);
          }
          param_1[2] = lVar8;
        }
        else {
          lVar8 = realloc(plVar23);
          param_1[2] = lVar8;
          if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar25 = (long *)(lVar8 + lVar10);
        param_1[4] = lVar8 + (lVar10 >> 2) * 8;
      }
      *plVar25 = lVar22;
      param_1[3] = (long)(plVar25 + 1);
    }
    goto LAB_0012117c;
  case 6:
    lVar11 = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if (lVar11 != 0) {
      plVar25 = (long *)param_1[0x266];
      bVar2 = (&UNK_0013e19b)[lVar12];
      lVar12 = plVar25[1];
      plVar21 = plVar25;
      if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
        plVar21 = (long *)malloc(0x1000);
        if (plVar21 == (long *)0x0) goto LAB_001224dc;
        lVar12 = 0;
        *plVar21 = (long)plVar25;
        plVar21[1] = 0;
        param_1[0x266] = (long)plVar21;
      }
      plVar21[1] = lVar12 + 0x20;
      puVar7 = (undefined8 *)((long)plVar21 + lVar12 + 0x10);
      *puVar7 = &UNK_0013e868;
      *(undefined1 *)((long)plVar21 + lVar12 + 0x18) = 0x41;
      *(long *)((long)plVar21 + lVar12 + 0x20) = lVar11;
      *(undefined1 *)((long)plVar21 + lVar12 + 0x28) = uVar26;
      *(ushort *)((long)plVar21 + lVar12 + 0x19) =
           *(ushort *)((long)plVar21 + lVar12 + 0x19) & 0xf000 | bVar2 >> 1 | 0x540;
      *(byte *)((long)plVar21 + lVar12 + 0x29) = bVar2 & 1;
    }
    break;
  case 7:
    local_98._0_8_ = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if ((long *)local_98._0_8_ != (long *)0x0) {
      lVar11 = param_1[2];
      lVar9 = param_1[3];
      while( true ) {
        pcVar1 = (char *)*param_1;
        if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 'E')) {
          *param_1 = (long)(pcVar1 + 1);
          local_70 = FUN_0011e1f0(param_1,lVar9 - lVar11 >> 3);
          pplVar13 = (long **)local_98;
          iVar14 = (int)(char)(&UNK_0013e19b)[lVar12] >> 1;
          local_44 = CONCAT31(local_44._1_3_,(&UNK_0013e19b)[lVar12]) & 0xffffff01;
          goto LAB_001220c0;
        }
        lVar22 = FUN_00121148(param_1);
        puVar7 = (undefined8 *)0x0;
        if (lVar22 == 0) break;
        plVar21 = (long *)param_1[3];
        if (plVar21 == (long *)param_1[4]) {
          plVar25 = (long *)param_1[2];
          lVar10 = (long)plVar21 - (long)plVar25;
          if (plVar25 == param_1 + 5) {
            lVar8 = malloc(lVar10 * 2);
            if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar21 != param_1 + 5) {
              memmove(lVar8,plVar25,lVar10);
            }
            param_1[2] = lVar8;
          }
          else {
            lVar8 = realloc(plVar25);
            param_1[2] = lVar8;
            if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar21 = (long *)(lVar8 + lVar10);
          param_1[4] = lVar8 + (lVar10 >> 2) * 8;
        }
        *plVar21 = lVar22;
        param_1[3] = (long)(plVar21 + 1);
      }
    }
    break;
  case 8:
    lVar11 = param_1[0x61];
    *(undefined1 *)(param_1 + 0x61) = 0;
    local_98._0_8_ = FUN_0011bcac(param_1);
    *(char *)(param_1 + 0x61) = (char)lVar11;
    if ((long *)local_98._0_8_ == (long *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar1 = (char *)*param_1;
    lVar11 = param_1[3] - param_1[2] >> 3;
    if ((pcVar1 == (char *)param_1[1]) || (*pcVar1 != '_')) {
      bVar5 = false;
    }
    else {
      bVar5 = true;
      *param_1 = (long)(pcVar1 + 1);
    }
    do {
      pcVar1 = (char *)*param_1;
      if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 'E')) {
        *param_1 = (long)(pcVar1 + 1);
        local_70 = FUN_0011e1f0(param_1,lVar11);
        if (bVar5) goto code_r0x0012215c;
        goto code_r0x00122154;
      }
      lVar9 = FUN_00121148(param_1);
      if (lVar9 == 0) {
        return (undefined8 *)0x0;
      }
      plVar21 = (long *)param_1[3];
      if (plVar21 == (long *)param_1[4]) {
        plVar25 = (long *)param_1[2];
        lVar22 = (long)plVar21 - (long)plVar25;
        if (plVar25 == param_1 + 5) {
          lVar10 = malloc(lVar22 * 2);
          if (lVar10 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar21 != param_1 + 5) {
            memmove(lVar10,plVar25,lVar22);
          }
          param_1[2] = lVar10;
        }
        else {
          lVar10 = realloc(plVar25);
          param_1[2] = lVar10;
          if (lVar10 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar21 = (long *)(lVar10 + lVar22);
        param_1[4] = lVar10 + (lVar22 >> 2) * 8;
      }
      *plVar21 = lVar9;
      param_1[3] = (long)(plVar21 + 1);
    } while (bVar5);
    local_70 = FUN_0011e1f0(param_1,lVar11);
code_r0x00122154:
    if (local_70._8_8_ == 1) {
code_r0x0012215c:
      local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_0013e19b)[lVar12] >> 1);
      puVar7 = (undefined8 *)FUN_001228f0(param_1,local_98,local_70,&local_78);
      return puVar7;
    }
    goto LAB_0012117c;
  case 9:
    local_70._0_8_ = FUN_00121148(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = FUN_00121148(param_1);
        puVar7 = (undefined8 *)0x0;
        if (local_78 != 0) {
          local_44 = (int)(char)(&UNK_0013e19b)[lVar12] >> 1;
          puVar7 = (undefined8 *)FUN_001229b0(param_1,local_70,local_98,&local_78,&local_44);
        }
      }
    }
    break;
  case 10:
    break;
  case 0xb:
    local_70._0_8_ = FUN_0011bcac(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00121148(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_0013e19b)[lVar12] >> 1);
        puVar7 = (undefined8 *)func_0x00122a78(param_1,&local_88,local_70,local_98,&local_78);
      }
    }
    break;
  case 0xc:
    bVar2 = (&UNK_0013e19b)[lVar12];
    if ((bVar2 & 1) == 0) {
      lVar12 = FUN_00121148(param_1);
    }
    else {
      lVar12 = FUN_0011bcac(param_1);
    }
    if (lVar12 != 0) {
      plVar23 = (long *)param_1[0x266];
      lVar11 = plVar23[1];
      plVar21 = plVar23;
      if (lVar11 - 0xfb0U < 0xfffffffffffff00f || lVar11 == -0x41) {
        plVar21 = (long *)malloc(0x1000);
        if (plVar21 == (long *)0x0) goto LAB_001224dc;
        lVar11 = 0;
        *plVar21 = (long)plVar23;
        plVar21[1] = 0;
        param_1[0x266] = (long)plVar21;
      }
      plVar21[1] = lVar11 + 0x40;
      puVar7 = (undefined8 *)((long)plVar21 + lVar11 + 0x10);
      *puVar7 = &UNK_0013eac0;
      *(undefined1 *)((long)plVar21 + lVar11 + 0x18) = 0x3c;
      *(long **)((long)plVar21 + lVar11 + 0x20) = plVar25;
      *(ulong *)((long)plVar21 + lVar11 + 0x28) = uVar18;
      *(undefined8 *)((long)plVar21 + lVar11 + 0x38) = 0;
      *(undefined8 *)((long)plVar21 + lVar11 + 0x40) = 0;
      *(long *)((long)plVar21 + lVar11 + 0x30) = lVar12;
      *(ushort *)((long)plVar21 + lVar11 + 0x19) =
           *(ushort *)((long)plVar21 + lVar11 + 0x19) & 0xf000 | bVar2 >> 1 | 0x540;
      return puVar7;
    }
LAB_0012117c:
    puVar7 = (undefined8 *)0x0;
    break;
  default:
    *(char *)(param_1 + 0x61) = (char)plVar21;
                    /* WARNING: Subroutine does not return */
    FUN_00135a70();
  }
  return puVar7;
}



/* ------------------------------------------------------------
 * 001224f0  FUN_001224f0
 * undefined FUN_001224f0()
 * ------------------------------------------------------------ */

void FUN_001224f0(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  undefined8 uVar4;
  long *plVar5;
  undefined8 uVar6;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar2 = plVar5;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar5;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  plVar2[1] = lVar3 + 0x30;
  uVar4 = *param_2;
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_0013e688;
  uVar1 = *param_4;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x20) = uVar4;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0x38;
  uVar6 = param_3[1];
  uVar4 = *param_3;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x30) = uVar6;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 001225b0  FUN_001225b0
 * undefined FUN_001225b0()
 * ------------------------------------------------------------ */

void FUN_001225b0(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar6[1];
  plVar2 = plVar6;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar6;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  plVar2[1] = lVar3 + 0x20;
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_0013e700;
  uVar1 = *param_4;
  uVar5 = *param_2;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0x37;
  uVar4 = *param_3;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x20) = uVar5;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 00122824  FUN_00122824
 * undefined FUN_00122824()
 * ------------------------------------------------------------ */

void FUN_00122824(long param_1,undefined8 *param_2,undefined8 *param_3,undefined1 *param_4,
                 ushort *param_5)

{
  undefined1 uVar1;
  ushort uVar2;
  long *plVar3;
  long lVar4;
  undefined8 uVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar4 = plVar6[1];
  plVar3 = plVar6;
  if (lVar4 - 0xfc0U < 0xfffffffffffff00f || lVar4 == -0x31) {
    plVar3 = (long *)malloc(0x1000);
    if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar4 = 0;
    *plVar3 = (long)plVar6;
    plVar3[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar3;
  }
  uVar5 = *param_2;
  plVar3[1] = lVar4 + 0x30;
  *(undefined **)((long)plVar3 + lVar4 + 0x10) = &UNK_0013e8e0;
  uVar2 = *param_5;
  *(undefined8 *)((long)plVar3 + lVar4 + 0x20) = uVar5;
  *(undefined1 *)((long)plVar3 + lVar4 + 0x18) = 0x3f;
  uVar5 = *param_3;
  uVar1 = *param_4;
  *(undefined8 *)((long)plVar3 + lVar4 + 0x30) = param_3[1];
  *(undefined8 *)((long)plVar3 + lVar4 + 0x28) = uVar5;
  *(ushort *)((long)plVar3 + lVar4 + 0x19) =
       *(ushort *)((long)plVar3 + lVar4 + 0x19) & 0xf000 | uVar2 & 0x3f | 0x540;
  *(undefined1 *)((long)plVar3 + lVar4 + 0x38) = uVar1;
  return;
}



/* ------------------------------------------------------------
 * 001228f0  FUN_001228f0
 * undefined FUN_001228f0()
 * ------------------------------------------------------------ */

void FUN_001228f0(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  undefined8 uVar4;
  long *plVar5;
  undefined8 uVar6;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar2 = plVar5;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar5;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  plVar2[1] = lVar3 + 0x30;
  uVar4 = *param_2;
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_0013e958;
  uVar1 = *param_4;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x20) = uVar4;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0x44;
  uVar6 = param_3[1];
  uVar4 = *param_3;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x30) = uVar6;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 001229b0  FUN_001229b0
 * undefined FUN_001229b0()
 * ------------------------------------------------------------ */

void FUN_001229b0(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 ushort *param_5)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  long *plVar7;
  
  plVar7 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar7[1];
  plVar2 = plVar7;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar7;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  plVar2[1] = lVar3 + 0x30;
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_0013e9d0;
  uVar1 = *param_5;
  uVar5 = *param_2;
  uVar6 = *param_3;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0x39;
  uVar4 = *param_4;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x20) = uVar5;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x28) = uVar6;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x30) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 00122b40  FUN_00122b40
 * undefined FUN_00122b40()
 * ------------------------------------------------------------ */

undefined8 * FUN_00122b40(long *param_1)

{
  short *psVar1;
  short *psVar2;
  char *pcVar3;
  short *psVar4;
  byte *pbVar5;
  undefined8 *puVar6;
  ulong uVar7;
  long *plVar8;
  undefined *puVar9;
  undefined8 uVar10;
  short *psVar11;
  long lVar12;
  byte *pbVar13;
  byte *pbVar14;
  long *plVar15;
  undefined1 auVar16 [16];
  undefined8 local_40;
  long lStack_38;
  long local_18;
  
  psVar2 = (short *)*param_1;
  psVar4 = (short *)param_1[1];
  if (psVar2 == psVar4) {
    return (undefined8 *)0x0;
  }
  if ((char)*psVar2 != 'L') {
    return (undefined8 *)0x0;
  }
  psVar11 = (short *)((long)psVar2 + 1);
  uVar7 = (long)psVar4 - (long)psVar11;
  *param_1 = (long)psVar11;
  if (psVar4 == psVar11) {
code_r0x00122bf4:
    local_18 = FUN_0011bcac();
    if (local_18 == 0) {
      return (undefined8 *)0x0;
    }
    local_40 = (byte *)*param_1;
    pbVar5 = (byte *)param_1[1];
    pbVar13 = local_40;
    if ((local_40 != pbVar5) && (*local_40 == 0x6e)) {
      pbVar13 = local_40 + 1;
      *param_1 = (long)pbVar13;
    }
    if (pbVar5 == pbVar13) {
      return (undefined8 *)0x0;
    }
    if (*pbVar13 - 0x3a < 0xfffffff6) {
      return (undefined8 *)0x0;
    }
    do {
      if (*pbVar13 - 0x3a < 0xfffffff6) {
        pbVar14 = pbVar13;
        goto LAB_00122c98;
      }
      pbVar13 = pbVar13 + 1;
      *param_1 = (long)pbVar13;
    } while (pbVar13 != pbVar5);
    pbVar14 = pbVar5;
LAB_00122c98:
    lStack_38 = (long)pbVar14 - (long)local_40;
    if (lStack_38 == 0) {
      return (undefined8 *)0x0;
    }
    if (pbVar13 == pbVar5) {
      return (undefined8 *)0x0;
    }
    if (*pbVar13 == 0x45) {
      *param_1 = (long)(pbVar13 + 1);
      puVar6 = (undefined8 *)FUN_001281fc(param_1,&local_18,&local_40);
      return puVar6;
    }
    return (undefined8 *)0x0;
  }
  switch(*(char *)psVar11) {
  case 'A':
    local_40 = (byte *)FUN_0011bcac();
    if (local_40 == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar3 = (char *)*param_1;
    if (pcVar3 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar3 == 'E') {
      *param_1 = (long)(pcVar3 + 1);
      puVar6 = (undefined8 *)func_0x00127890(param_1,&local_40);
      return puVar6;
    }
    return (undefined8 *)0x0;
  default:
    goto code_r0x00122bf4;
  case 'D':
    if (uVar7 < 2) {
      return (undefined8 *)0x0;
    }
    if (*psVar11 != 0x6e44) {
      return (undefined8 *)0x0;
    }
    psVar11 = (short *)((long)psVar2 + 3);
    *param_1 = (long)psVar11;
    if ((psVar11 != psVar4) && (*(char *)psVar11 == '0')) {
      psVar11 = psVar2 + 2;
      *param_1 = (long)psVar11;
    }
    if (psVar11 == psVar4) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar11 != 'E') {
      return (undefined8 *)0x0;
    }
    *param_1 = (long)((long)psVar11 + 1);
    plVar15 = (long *)param_1[0x266];
    lVar12 = plVar15[1];
    plVar8 = plVar15;
    if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
      plVar8 = (long *)malloc(0x1000);
      if (plVar8 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar12 = 0;
      *plVar8 = (long)plVar15;
      plVar8[1] = 0;
      param_1[0x266] = (long)plVar8;
    }
    plVar8[1] = lVar12 + 0x20;
    uVar10 = strlen(&UNK_0010b479);
    puVar6 = (undefined8 *)((long)plVar8 + lVar12 + 0x10);
    *puVar6 = &UNK_0013e040;
    *(undefined1 *)((long)plVar8 + lVar12 + 0x18) = 8;
    *(undefined **)((long)plVar8 + lVar12 + 0x20) = &UNK_0010b479;
    *(undefined8 *)((long)plVar8 + lVar12 + 0x28) = uVar10;
    *(ushort *)((long)plVar8 + lVar12 + 0x19) =
         *(ushort *)((long)plVar8 + lVar12 + 0x19) & 0xf000 | 0x540;
    return puVar6;
  case 'T':
    return (undefined8 *)0x0;
  case 'U':
    if (uVar7 < 2) {
      return (undefined8 *)0x0;
    }
    if ((char)psVar2[1] != 'l') {
      return (undefined8 *)0x0;
    }
    local_40 = (byte *)FUN_001279dc(param_1,0);
    if (local_40 == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar3 = (char *)*param_1;
    if (pcVar3 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar3 == 'E') {
      *param_1 = (long)(pcVar3 + 1);
      puVar6 = (undefined8 *)func_0x0012815c(param_1,&local_40);
      return puVar6;
    }
    return (undefined8 *)0x0;
  case '_':
    if (uVar7 < 2) {
      return (undefined8 *)0x0;
    }
    if (*psVar11 != 0x5a5f) {
      return (undefined8 *)0x0;
    }
    *param_1 = (long)((long)psVar2 + 3);
    puVar6 = (undefined8 *)FUN_0011b0e8();
    if (puVar6 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar3 = (char *)*param_1;
    if (pcVar3 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar3 == 'E') {
      *param_1 = (long)(pcVar3 + 1);
      return puVar6;
    }
    return (undefined8 *)0x0;
  case 'a':
    puVar9 = &UNK_0010b2b3;
    uVar10 = 0xb;
    break;
  case 'b':
    if ((uVar7 < 3) || (*psVar11 != 0x3062 || *(char *)((long)psVar2 + 3) != 'E')) {
      uVar7 = FUN_0011b088(param_1,&UNK_0010ab22,3);
      if ((uVar7 & 1) == 0) {
        return (undefined8 *)0x0;
      }
      local_40 = (byte *)CONCAT44(local_40._4_4_,1);
    }
    else {
      local_40 = (byte *)((ulong)local_40._4_4_ << 0x20);
      *param_1 = (long)(psVar2 + 2);
    }
    puVar6 = (undefined8 *)func_0x001277e8(param_1,&local_40);
    return puVar6;
  case 'c':
    puVar9 = &UNK_0010ac58;
    uVar10 = 4;
    break;
  case 'd':
    *param_1 = (long)(psVar2 + 1);
    if ((ulong)((long)psVar4 - (long)(psVar2 + 1)) < 0x11) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 1) - 0x30) && (5 < *(byte *)(psVar2 + 1) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 3) - 0x30) && (5 < *(byte *)((long)psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 2) - 0x30) && (5 < *(byte *)(psVar2 + 2) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 5) - 0x30) && (5 < *(byte *)((long)psVar2 + 5) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 3) - 0x30) && (5 < *(byte *)(psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 7) - 0x30) && (5 < *(byte *)((long)psVar2 + 7) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 4) - 0x30) && (5 < *(byte *)(psVar2 + 4) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 9) - 0x30) && (5 < *(byte *)((long)psVar2 + 9) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 5) - 0x30) && (5 < *(byte *)(psVar2 + 5) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0xb) - 0x30) && (5 < *(byte *)((long)psVar2 + 0xb) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 6) - 0x30) && (5 < *(byte *)(psVar2 + 6) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0xd) - 0x30) && (5 < *(byte *)((long)psVar2 + 0xd) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 7) - 0x30) && (5 < *(byte *)(psVar2 + 7) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0xf) - 0x30) && (5 < *(byte *)((long)psVar2 + 0xf) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 8) - 0x30) && (5 < *(byte *)(psVar2 + 8) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0x11) - 0x30) && (5 < *(byte *)((long)psVar2 + 0x11) - 0x61))
    {
      return (undefined8 *)0x0;
    }
    psVar11 = psVar2 + 9;
    *param_1 = (long)psVar11;
    if (psVar11 == psVar4) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar11 != 'E') {
      return (undefined8 *)0x0;
    }
    plVar15 = (long *)param_1[0x266];
    *param_1 = (long)((long)psVar2 + 0x13);
    lVar12 = plVar15[1];
    plVar8 = plVar15;
    if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
      plVar8 = (long *)malloc(0x1000);
      if (plVar8 == (long *)0x0) {
code_r0x001234c0:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar12 = 0;
      *plVar8 = (long)plVar15;
      plVar8[1] = 0;
      param_1[0x266] = (long)plVar8;
    }
    plVar8[1] = lVar12 + 0x20;
    puVar6 = (undefined8 *)((long)plVar8 + lVar12 + 0x10);
    *puVar6 = &UNK_0013eca0;
    *(undefined1 *)((long)plVar8 + lVar12 + 0x18) = 0x4f;
    *(ushort *)((long)plVar8 + lVar12 + 0x19) =
         *(ushort *)((long)plVar8 + lVar12 + 0x19) & 0xf000 | 0x540;
    uVar10 = 0x10;
    goto code_r0x001231c4;
  case 'e':
    psVar11 = psVar2 + 1;
    *param_1 = (long)psVar11;
    if ((ulong)((long)psVar4 - (long)psVar11) < 0x21) {
      return (undefined8 *)0x0;
    }
    lVar12 = 0;
    psVar1 = psVar2 + 0x11;
    do {
      if (9 < *(byte *)((long)psVar11 + lVar12) - 0x30 &&
          5 < *(byte *)((long)psVar11 + lVar12) - 0x61) {
        return (undefined8 *)0x0;
      }
      lVar12 = lVar12 + 1;
    } while (lVar12 != 0x20);
    *param_1 = (long)psVar1;
    if (psVar1 == psVar4) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar1 != 'E') {
      return (undefined8 *)0x0;
    }
    plVar15 = (long *)param_1[0x266];
    *param_1 = (long)((long)psVar2 + 0x23);
    lVar12 = plVar15[1];
    plVar8 = plVar15;
    if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
      plVar8 = (long *)malloc(0x1000);
      if (plVar8 == (long *)0x0) goto code_r0x001234c0;
      lVar12 = 0;
      *plVar8 = (long)plVar15;
      plVar8[1] = 0;
      param_1[0x266] = (long)plVar8;
    }
    plVar8[1] = lVar12 + 0x20;
    puVar6 = (undefined8 *)((long)plVar8 + lVar12 + 0x10);
    *puVar6 = &UNK_0013ed18;
    *(undefined1 *)((long)plVar8 + lVar12 + 0x18) = 0x50;
    *(ushort *)((long)plVar8 + lVar12 + 0x19) =
         *(ushort *)((long)plVar8 + lVar12 + 0x19) & 0xf000 | 0x540;
    uVar10 = 0x20;
    goto code_r0x001231c4;
  case 'f':
    *param_1 = (long)(psVar2 + 1);
    if ((ulong)((long)psVar4 - (long)(psVar2 + 1)) < 9) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 1) - 0x30) && (5 < *(byte *)(psVar2 + 1) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 3) - 0x30) && (5 < *(byte *)((long)psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 2) - 0x30) && (5 < *(byte *)(psVar2 + 2) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 5) - 0x30) && (5 < *(byte *)((long)psVar2 + 5) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 3) - 0x30) && (5 < *(byte *)(psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 7) - 0x30) && (5 < *(byte *)((long)psVar2 + 7) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 4) - 0x30) && (5 < *(byte *)(psVar2 + 4) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 9) - 0x30) && (5 < *(byte *)((long)psVar2 + 9) - 0x61)) {
      return (undefined8 *)0x0;
    }
    psVar11 = psVar2 + 5;
    *param_1 = (long)psVar11;
    if (psVar11 == psVar4) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar11 != 'E') {
      return (undefined8 *)0x0;
    }
    plVar15 = (long *)param_1[0x266];
    *param_1 = (long)((long)psVar2 + 0xb);
    lVar12 = plVar15[1];
    plVar8 = plVar15;
    if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
      plVar8 = (long *)malloc(0x1000);
      if (plVar8 == (long *)0x0) goto code_r0x001234c0;
      lVar12 = 0;
      *plVar8 = (long)plVar15;
      plVar8[1] = 0;
      param_1[0x266] = (long)plVar8;
    }
    plVar8[1] = lVar12 + 0x20;
    puVar6 = (undefined8 *)((long)plVar8 + lVar12 + 0x10);
    *puVar6 = &UNK_0013ec28;
    *(undefined1 *)((long)plVar8 + lVar12 + 0x18) = 0x4e;
    *(ushort *)((long)plVar8 + lVar12 + 0x19) =
         *(ushort *)((long)plVar8 + lVar12 + 0x19) & 0xf000 | 0x540;
    uVar10 = 8;
code_r0x001231c4:
    puVar6[2] = psVar2 + 1;
    puVar6[3] = uVar10;
    return puVar6;
  case 'h':
    puVar9 = &UNK_0010abe7;
    uVar10 = 0xd;
    break;
  case 'i':
    puVar9 = &UNK_0010a453;
    uVar10 = 0;
    break;
  case 'j':
    puVar9 = &UNK_0010b764;
    goto code_r0x001230d4;
  case 'l':
    puVar9 = &UNK_0010a804;
code_r0x001230d4:
    uVar10 = 1;
    break;
  case 'm':
    puVar9 = &UNK_0010b651;
    uVar10 = 2;
    break;
  case 'n':
    puVar9 = &UNK_0010a184;
    uVar10 = 8;
    break;
  case 'o':
    puVar9 = &UNK_0010a8ad;
    uVar10 = 0x11;
    break;
  case 's':
    puVar9 = &UNK_0010a8a7;
    uVar10 = 5;
    break;
  case 't':
    puVar9 = &UNK_00109fde;
    uVar10 = 0xe;
    break;
  case 'w':
    puVar9 = &UNK_00109fd6;
    uVar10 = 7;
    break;
  case 'x':
    puVar9 = &UNK_0010a806;
    uVar10 = 2;
    break;
  case 'y':
    puVar9 = &UNK_0010af70;
    uVar10 = 3;
  }
  *param_1 = (long)(psVar2 + 1);
  auVar16 = FUN_0011bb6c(param_1,1);
  if (((auVar16._8_8_ == 0) || (pcVar3 = (char *)*param_1, pcVar3 == (char *)param_1[1])) ||
     (*pcVar3 != 'E')) {
    puVar6 = (undefined8 *)0x0;
  }
  else {
    plVar15 = (long *)param_1[0x266];
    *param_1 = (long)(pcVar3 + 1);
    lVar12 = plVar15[1];
    plVar8 = plVar15;
    if (lVar12 - 0xfc0U < 0xfffffffffffff00f || lVar12 == -0x31) {
      plVar8 = (long *)malloc(0x1000);
      if (plVar8 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar12 = 0;
      *plVar8 = (long)plVar15;
      plVar8[1] = 0;
      param_1[0x266] = (long)plVar8;
    }
    plVar8[1] = lVar12 + 0x30;
    puVar6 = (undefined8 *)((long)plVar8 + lVar12 + 0x10);
    *puVar6 = &UNK_0013eb38;
    *(undefined1 *)((long)plVar8 + lVar12 + 0x18) = 0x4d;
    *(undefined1 (*) [16])((long)plVar8 + lVar12 + 0x30) = auVar16;
    *(undefined **)((long)plVar8 + lVar12 + 0x20) = puVar9;
    *(undefined8 *)((long)plVar8 + lVar12 + 0x28) = uVar10;
    *(ushort *)((long)plVar8 + lVar12 + 0x19) =
         *(ushort *)((long)plVar8 + lVar12 + 0x19) & 0xf000 | 0x540;
  }
  return puVar6;
}



/* ------------------------------------------------------------
 * 001234c4  FUN_001234c4
 * undefined FUN_001234c4()
 * ------------------------------------------------------------ */

undefined8 * FUN_001234c4(long *param_1)

{
  short *psVar1;
  byte *pbVar2;
  long *plVar3;
  undefined8 *puVar4;
  byte *pbVar5;
  long lVar6;
  byte *pbVar7;
  byte *pbVar8;
  long lVar9;
  long *plVar10;
  byte *local_40;
  long lStack_38;
  
  psVar1 = (short *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((ulong)((long)pbVar2 - (long)psVar1) < 3) {
    if ((long)pbVar2 - (long)psVar1 != 2) {
      return (undefined8 *)0x0;
    }
  }
  else if (*psVar1 == 0x7066 && (char)psVar1[1] == 'T') {
    plVar10 = (long *)param_1[0x266];
    *param_1 = (long)psVar1 + 3;
    lVar9 = plVar10[1];
    plVar3 = plVar10;
    if (0xfffffffffffff00e < lVar9 - 0xfd0U && lVar9 != -0x21) {
LAB_00123644:
      plVar3[1] = lVar9 + 0x20;
      puVar4 = (undefined8 *)((long)plVar3 + lVar9 + 0x10);
      *puVar4 = &UNK_0013e040;
      *(undefined1 *)((long)plVar3 + lVar9 + 0x18) = 8;
      *(ushort *)((long)plVar3 + lVar9 + 0x19) =
           *(ushort *)((long)plVar3 + lVar9 + 0x19) & 0xf000 | 0x540;
      *(undefined **)((long)plVar3 + lVar9 + 0x20) = &UNK_0010b771;
      *(undefined8 *)((long)plVar3 + lVar9 + 0x28) = 4;
      return puVar4;
    }
    plVar3 = (long *)malloc(0x1000);
    if (plVar3 != (long *)0x0) {
      lVar9 = 0;
      *plVar3 = (long)plVar10;
      plVar3[1] = 0;
      param_1[0x266] = (long)plVar3;
      goto LAB_00123644;
    }
    goto LAB_00123884;
  }
  if (*psVar1 == 0x7066) {
    pbVar5 = (byte *)(psVar1 + 1);
    *param_1 = (long)pbVar5;
    if ((pbVar5 != pbVar2) && (*pbVar5 == 0x72)) {
      pbVar5 = (byte *)((long)psVar1 + 3);
      *param_1 = (long)pbVar5;
    }
    if ((pbVar5 != pbVar2) && (*pbVar5 == 0x56)) {
      pbVar5 = pbVar5 + 1;
      *param_1 = (long)pbVar5;
    }
    if ((pbVar5 != pbVar2) && (*pbVar5 == 0x4b)) {
      pbVar5 = pbVar5 + 1;
      *param_1 = (long)pbVar5;
    }
    pbVar7 = pbVar5;
    if ((pbVar2 == pbVar5) || (*pbVar5 - 0x3a < 0xfffffff6)) {
      lVar9 = 0;
      pbVar5 = (byte *)0x0;
    }
    else {
      pbVar8 = pbVar5;
      do {
        if (*pbVar7 - 0x3a < 0xfffffff6) goto LAB_001236bc;
        pbVar7 = pbVar7 + 1;
        pbVar8 = pbVar8 + 1;
        *param_1 = (long)pbVar7;
      } while (pbVar7 != pbVar2);
      pbVar8 = pbVar2;
LAB_001236bc:
      lVar9 = (long)pbVar8 - (long)pbVar5;
    }
    if ((pbVar7 != pbVar2) && (*pbVar7 == 0x5f)) {
      plVar10 = (long *)param_1[0x266];
      *param_1 = (long)(pbVar7 + 1);
      lVar6 = plVar10[1];
      plVar3 = plVar10;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
LAB_00123884:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar6 = 0;
        *plVar3 = (long)plVar10;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar6 + 0x20;
      puVar4 = (undefined8 *)((long)plVar3 + lVar6 + 0x10);
      *puVar4 = &UNK_0013f2b8;
      *(byte **)((long)plVar3 + lVar6 + 0x20) = pbVar5;
      *(long *)((long)plVar3 + lVar6 + 0x28) = lVar9;
      *(undefined1 *)((long)plVar3 + lVar6 + 0x18) = 0x43;
      *(ushort *)((long)plVar3 + lVar6 + 0x19) =
           *(ushort *)((long)plVar3 + lVar6 + 0x19) & 0xf000 | 0x540;
      return puVar4;
    }
  }
  else if (*psVar1 == 0x4c66) {
    pbVar5 = (byte *)(psVar1 + 1);
    *param_1 = (long)pbVar5;
    if ((pbVar2 != pbVar5) && (0xfffffff5 < *pbVar5 - 0x3a)) {
      pbVar7 = pbVar5;
      do {
        if (*pbVar7 - 0x3a < 0xfffffff6) {
          pbVar8 = pbVar7;
          goto LAB_00123758;
        }
        pbVar7 = pbVar7 + 1;
        *param_1 = (long)pbVar7;
      } while (pbVar7 != pbVar2);
      pbVar8 = pbVar2;
LAB_00123758:
      if (pbVar8 == pbVar5) {
        return (undefined8 *)0x0;
      }
      if (pbVar7 == pbVar2) {
        return (undefined8 *)0x0;
      }
      if (*pbVar7 == 0x70) {
        local_40 = pbVar7 + 1;
        *param_1 = (long)local_40;
        if ((local_40 != pbVar2) && (*local_40 == 0x72)) {
          local_40 = pbVar7 + 2;
          *param_1 = (long)local_40;
        }
        if ((local_40 != pbVar2) && (*local_40 == 0x56)) {
          local_40 = local_40 + 1;
          *param_1 = (long)local_40;
        }
        if ((local_40 != pbVar2) && (*local_40 == 0x4b)) {
          local_40 = local_40 + 1;
          *param_1 = (long)local_40;
        }
        pbVar5 = local_40;
        if ((pbVar2 == local_40) || (*local_40 - 0x3a < 0xfffffff6)) {
          lStack_38 = 0;
          local_40 = (byte *)0x0;
        }
        else {
          pbVar7 = local_40;
          do {
            if (*pbVar5 - 0x3a < 0xfffffff6) goto LAB_00123828;
            pbVar5 = pbVar5 + 1;
            pbVar7 = pbVar7 + 1;
            *param_1 = (long)pbVar5;
          } while (pbVar5 != pbVar2);
          pbVar7 = pbVar2;
LAB_00123828:
          lStack_38 = (long)pbVar7 - (long)local_40;
        }
        if ((pbVar5 != pbVar2) && (*pbVar5 == 0x5f)) {
          *param_1 = (long)(pbVar5 + 1);
          puVar4 = (undefined8 *)FUN_0012ac38(param_1,&local_40);
          return puVar4;
        }
      }
    }
  }
  return (undefined8 *)0x0;
}



/* ------------------------------------------------------------
 * 00123888  FUN_00123888
 * undefined FUN_00123888()
 * ------------------------------------------------------------ */

void FUN_00123888(long *param_1)

{
  char *pcVar1;
  char cVar2;
  ushort uVar3;
  long lVar4;
  long lVar5;
  long *plVar6;
  undefined8 *puVar7;
  long lVar8;
  long lVar9;
  long *plVar10;
  
  pcVar1 = (char *)*param_1;
  if ((((char *)param_1[1] == pcVar1) || ((ulong)(param_1[1] - (long)pcVar1) < 2)) ||
     (*pcVar1 != 'd')) {
LAB_00123970:
    FUN_00121148();
    return;
  }
  cVar2 = pcVar1[1];
  if (cVar2 == 'X') {
    *param_1 = (long)(pcVar1 + 2);
    lVar4 = FUN_00121148();
    if (lVar4 == 0) {
      return;
    }
    lVar5 = FUN_00121148(param_1);
    if (lVar5 == 0) {
      return;
    }
    lVar8 = FUN_00123888(param_1);
    if (lVar8 == 0) {
      return;
    }
    plVar10 = (long *)param_1[0x266];
    lVar9 = plVar10[1];
    plVar6 = plVar10;
    if (lVar9 - 0xfc0U < 0xfffffffffffff00f || lVar9 == -0x31) {
      plVar6 = (long *)malloc(0x1000);
      if (plVar6 == (long *)0x0) {
LAB_00123ae0:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar9 = 0;
      *plVar6 = (long)plVar10;
      plVar6[1] = 0;
      param_1[0x266] = (long)plVar6;
    }
    plVar6[1] = lVar9 + 0x30;
    puVar7 = (undefined8 *)((long)plVar6 + lVar9 + 0x10);
    *puVar7 = &UNK_0013f498;
    uVar3 = *(ushort *)((long)plVar6 + lVar9 + 0x19);
    *(undefined1 *)((long)plVar6 + lVar9 + 0x18) = 0x52;
    *(long *)((long)plVar6 + lVar9 + 0x20) = lVar4;
    *(long *)((long)plVar6 + lVar9 + 0x28) = lVar5;
    *(long *)((long)plVar6 + lVar9 + 0x30) = lVar8;
  }
  else {
    if (cVar2 == 'x') {
      *param_1 = (long)(pcVar1 + 2);
      lVar4 = FUN_00121148();
      if (lVar4 == 0) {
        return;
      }
      lVar5 = FUN_00123888(param_1);
      if (lVar5 == 0) {
        return;
      }
      plVar10 = (long *)param_1[0x266];
      lVar8 = plVar10[1];
      plVar6 = plVar10;
      if (lVar8 - 0xfc0U < 0xfffffffffffff00f || lVar8 == -0x31) {
        plVar6 = (long *)malloc(0x1000);
        if (plVar6 == (long *)0x0) goto LAB_00123ae0;
        lVar8 = 0;
        *plVar6 = (long)plVar10;
        plVar6[1] = 0;
        param_1[0x266] = (long)plVar6;
      }
      plVar6[1] = lVar8 + 0x30;
      *(undefined **)((long)plVar6 + lVar8 + 0x10) = &UNK_0013f420;
      *(undefined1 *)((long)plVar6 + lVar8 + 0x18) = 0x51;
      *(long *)((long)plVar6 + lVar8 + 0x20) = lVar4;
      *(long *)((long)plVar6 + lVar8 + 0x28) = lVar5;
      *(ushort *)((long)plVar6 + lVar8 + 0x19) =
           *(ushort *)((long)plVar6 + lVar8 + 0x19) & 0xf000 | 0x540;
      *(undefined1 *)((long)plVar6 + lVar8 + 0x30) = 1;
      return;
    }
    if (cVar2 != 'i') goto LAB_00123970;
    *param_1 = (long)(pcVar1 + 2);
    lVar4 = FUN_0011f320();
    if (lVar4 == 0) {
      return;
    }
    lVar5 = FUN_00123888(param_1);
    if (lVar5 == 0) {
      return;
    }
    plVar10 = (long *)param_1[0x266];
    lVar8 = plVar10[1];
    plVar6 = plVar10;
    if (lVar8 - 0xfc0U < 0xfffffffffffff00f || lVar8 == -0x31) {
      plVar6 = (long *)malloc(0x1000);
      if (plVar6 == (long *)0x0) goto LAB_00123ae0;
      lVar8 = 0;
      *plVar6 = (long)plVar10;
      plVar6[1] = 0;
      param_1[0x266] = (long)plVar6;
    }
    plVar6[1] = lVar8 + 0x30;
    puVar7 = (undefined8 *)((long)plVar6 + lVar8 + 0x10);
    *puVar7 = &UNK_0013f420;
    uVar3 = *(ushort *)((long)plVar6 + lVar8 + 0x19);
    *(undefined1 *)((long)plVar6 + lVar8 + 0x18) = 0x51;
    *(long *)((long)plVar6 + lVar8 + 0x20) = lVar4;
    *(long *)((long)plVar6 + lVar8 + 0x28) = lVar5;
    *(undefined1 *)((long)plVar6 + lVar8 + 0x30) = 0;
  }
  *(ushort *)((long)puVar7 + 9) = uVar3 & 0xf000 | 0x540;
  return;
}



/* ------------------------------------------------------------
 * 00123ae4  FUN_00123ae4
 * undefined FUN_00123ae4()
 * ------------------------------------------------------------ */

void FUN_00123ae4(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  plVar3 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar3[1];
  plVar1 = plVar3;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar3;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f510;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x46;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = 0;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 00123b88  FUN_00123b88
 * undefined FUN_00123b88()
 * ------------------------------------------------------------ */

undefined8 * FUN_00123b88(long *param_1)

{
  byte *pbVar1;
  long lVar2;
  long lVar3;
  long *plVar4;
  undefined8 *puVar5;
  byte *pbVar6;
  long lVar7;
  byte *pbVar8;
  byte *pbVar9;
  long lVar10;
  long *plVar11;
  
  lVar2 = FUN_0011bcac();
  puVar5 = (undefined8 *)0x0;
  if (lVar2 != 0) {
    lVar3 = FUN_00121148(param_1);
    puVar5 = (undefined8 *)0x0;
    if (lVar3 != 0) {
      pbVar9 = (byte *)*param_1;
      pbVar1 = (byte *)param_1[1];
      pbVar6 = pbVar9;
      if ((pbVar9 != pbVar1) && (*pbVar9 == 0x6e)) {
        pbVar6 = pbVar9 + 1;
        *param_1 = (long)pbVar6;
      }
      if ((pbVar1 == pbVar6) || (*pbVar6 - 0x3a < 0xfffffff6)) {
        pbVar9 = (byte *)0x0;
        lVar10 = 0;
      }
      else {
        do {
          if (*pbVar6 - 0x3a < 0xfffffff6) {
            pbVar8 = pbVar6;
            goto LAB_00123c3c;
          }
          pbVar6 = pbVar6 + 1;
          *param_1 = (long)pbVar6;
        } while (pbVar6 != pbVar1);
        pbVar8 = pbVar1;
LAB_00123c3c:
        lVar10 = (long)pbVar8 - (long)pbVar9;
      }
      if ((pbVar6 == pbVar1) || (*pbVar6 != 0x45)) {
        puVar5 = (undefined8 *)0x0;
      }
      else {
        plVar11 = (long *)param_1[0x266];
        *param_1 = (long)(pbVar6 + 1);
        lVar7 = plVar11[1];
        plVar4 = plVar11;
        if (lVar7 - 0xfc0U < 0xfffffffffffff00f || lVar7 == -0x31) {
          plVar4 = (long *)malloc(0x1000);
          if (plVar4 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
            FUN_00119ab4();
          }
          lVar7 = 0;
          *plVar4 = (long)plVar11;
          plVar4[1] = 0;
          param_1[0x266] = (long)plVar4;
        }
        plVar4[1] = lVar7 + 0x30;
        puVar5 = (undefined8 *)((long)plVar4 + lVar7 + 0x10);
        *puVar5 = &UNK_0013f588;
        *(undefined1 *)((long)plVar4 + lVar7 + 0x18) = 0x45;
        *(long *)((long)plVar4 + lVar7 + 0x20) = lVar2;
        *(long *)((long)plVar4 + lVar7 + 0x28) = lVar3;
        *(byte **)((long)plVar4 + lVar7 + 0x30) = pbVar9;
        *(long *)((long)plVar4 + lVar7 + 0x38) = lVar10;
        *(ushort *)((long)plVar4 + lVar7 + 0x19) =
             *(ushort *)((long)plVar4 + lVar7 + 0x19) & 0xf000 | 0x542;
      }
    }
  }
  return puVar5;
}



/* ------------------------------------------------------------
 * 00123cf8  FUN_00123cf8
 * undefined FUN_00123cf8()
 * ------------------------------------------------------------ */

void FUN_00123cf8(long param_1,undefined8 *param_2,ushort *param_3)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  undefined8 uVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar2 = plVar5;
  if (lVar3 - 0xfb0U < 0xfffffffffffff00f || lVar3 == -0x41) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar5;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  plVar2[1] = lVar3 + 0x40;
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_0013eac0;
  uVar1 = *param_3;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0x3c;
  *(undefined **)((long)plVar2 + lVar3 + 0x20) = &UNK_0010b132;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x28) = 9;
  uVar4 = *param_2;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x38) = 0;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x40) = 0;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x30) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 00123db8  FUN_00123db8
 * undefined FUN_00123db8()
 * ------------------------------------------------------------ */

undefined8 * FUN_00123db8(long *param_1)

{
  long lVar1;
  char *pcVar2;
  long lVar3;
  long *plVar4;
  short *psVar5;
  undefined *puVar6;
  char *pcVar7;
  long lVar8;
  long lVar9;
  short *psVar10;
  undefined8 *puVar11;
  long *plVar12;
  long lVar13;
  undefined1 uVar14;
  undefined1 auVar15 [16];
  undefined1 auVar16 [16];
  
  psVar5 = (short *)*param_1;
  psVar10 = (short *)param_1[1];
  if ((ulong)((long)psVar10 - (long)psVar5) < 2) {
    return (undefined8 *)0x0;
  }
  if (*psVar5 == 0x5172) {
    lVar9 = param_1[2];
    lVar1 = param_1[3];
    psVar5 = psVar5 + 1;
    *param_1 = (long)psVar5;
    while ((psVar5 == psVar10 || ((char)*psVar5 != '_'))) {
      lVar3 = FUN_0011bcac(param_1);
      if (lVar3 == 0) {
        return (undefined8 *)0x0;
      }
      plVar4 = (long *)param_1[3];
      if (plVar4 == (long *)param_1[4]) {
        plVar12 = (long *)param_1[2];
        lVar13 = (long)plVar4 - (long)plVar12;
        if (plVar12 == param_1 + 5) {
          lVar8 = malloc(lVar13 * 2);
          if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar4 != param_1 + 5) {
            memmove(lVar8,plVar12,lVar13);
          }
          param_1[2] = lVar8;
        }
        else {
          lVar8 = realloc(plVar12);
          param_1[2] = lVar8;
          if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar4 = (long *)(lVar8 + lVar13);
        param_1[4] = lVar8 + (lVar13 >> 2) * 8;
      }
      psVar5 = (short *)*param_1;
      psVar10 = (short *)param_1[1];
      *plVar4 = lVar3;
      param_1[3] = (long)(plVar4 + 1);
    }
    *param_1 = (long)((long)psVar5 + 1);
    auVar15 = FUN_0011e1f0(param_1,lVar1 - lVar9 >> 3);
    psVar5 = (short *)*param_1;
    if (psVar5 == (short *)param_1[1]) {
      return (undefined8 *)0x0;
    }
  }
  else {
    if (*psVar5 != 0x7172) {
      return (undefined8 *)0x0;
    }
    auVar15 = ZEXT816(0);
    psVar5 = psVar5 + 1;
    *param_1 = (long)psVar5;
    if (psVar5 == psVar10) {
      return (undefined8 *)0x0;
    }
  }
  lVar9 = param_1[2];
  lVar1 = param_1[3];
  do {
    if ((char)*psVar5 == 'X') {
      *param_1 = (long)((long)psVar5 + 1);
      lVar3 = FUN_00121148(param_1);
      if (lVar3 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar7 = (char *)*param_1;
      pcVar2 = (char *)param_1[1];
      if ((pcVar7 == pcVar2) || (*pcVar7 != 'N')) {
        uVar14 = 0;
        if (pcVar7 != pcVar2) goto LAB_00124038;
LAB_00124064:
        lVar13 = 0;
      }
      else {
        pcVar7 = pcVar7 + 1;
        uVar14 = 1;
        *param_1 = (long)pcVar7;
        if (pcVar7 == pcVar2) goto LAB_00124064;
LAB_00124038:
        if (*pcVar7 != 'R') goto LAB_00124064;
        *param_1 = (long)(pcVar7 + 1);
        lVar13 = FUN_0011d624(param_1,0);
        if (lVar13 == 0) {
          return (undefined8 *)0x0;
        }
      }
      plVar12 = (long *)param_1[0x266];
      lVar8 = plVar12[1];
      plVar4 = plVar12;
      if (lVar8 - 0xfc0U < 0xfffffffffffff00f || lVar8 == -0x31) {
        plVar4 = (long *)malloc(0x1000);
        if (plVar4 == (long *)0x0) goto LAB_00124278;
        lVar8 = 0;
        *plVar4 = (long)plVar12;
        plVar4[1] = 0;
        param_1[0x266] = (long)plVar4;
      }
      plVar4[1] = lVar8 + 0x30;
      puVar11 = (undefined8 *)((long)plVar4 + lVar8 + 0x10);
      *puVar11 = &UNK_0013f600;
      *(undefined1 *)((long)plVar4 + lVar8 + 0x18) = 0x54;
      *(long *)((long)plVar4 + lVar8 + 0x20) = lVar3;
      *(undefined1 *)((long)plVar4 + lVar8 + 0x28) = uVar14;
      *(ushort *)((long)plVar4 + lVar8 + 0x19) =
           *(ushort *)((long)plVar4 + lVar8 + 0x19) & 0xf000 | 0x540;
      *(long *)((long)plVar4 + lVar8 + 0x30) = lVar13;
    }
    else {
      if ((char)*psVar5 == 'T') {
        *param_1 = (long)((long)psVar5 + 1);
        lVar3 = FUN_0011bcac(param_1);
        if (lVar3 == 0) {
          return (undefined8 *)0x0;
        }
        plVar12 = (long *)param_1[0x266];
        lVar13 = plVar12[1];
        plVar4 = plVar12;
        if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
          plVar4 = (long *)malloc(0x1000);
          if (plVar4 == (long *)0x0) goto LAB_00124278;
          lVar13 = 0;
          *plVar4 = (long)plVar12;
          plVar4[1] = 0;
          param_1[0x266] = (long)plVar4;
        }
        lVar8 = (long)plVar4 + lVar13;
        puVar6 = &UNK_0013f678;
        plVar4[1] = lVar13 + 0x20;
        uVar14 = 0x55;
      }
      else {
        if ((char)*psVar5 != 'Q') {
          return (undefined8 *)0x0;
        }
        *param_1 = (long)((long)psVar5 + 1);
        lVar3 = FUN_00121148(param_1);
        if (lVar3 == 0) {
          return (undefined8 *)0x0;
        }
        plVar12 = (long *)param_1[0x266];
        lVar13 = plVar12[1];
        plVar4 = plVar12;
        if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
          plVar4 = (long *)malloc(0x1000);
          if (plVar4 == (long *)0x0) goto LAB_00124278;
          lVar13 = 0;
          *plVar4 = (long)plVar12;
          plVar4[1] = 0;
          param_1[0x266] = (long)plVar4;
        }
        lVar8 = (long)plVar4 + lVar13;
        puVar6 = &UNK_0013f6f0;
        plVar4[1] = lVar13 + 0x20;
        uVar14 = 0x56;
      }
      puVar11 = (undefined8 *)(lVar8 + 0x10);
      *puVar11 = puVar6;
      *(undefined1 *)(lVar8 + 0x18) = uVar14;
      *(ushort *)(lVar8 + 0x19) = *(ushort *)(lVar8 + 0x19) & 0xf000 | 0x540;
      *(long *)(lVar8 + 0x20) = lVar3;
    }
    plVar4 = (long *)param_1[3];
    if (plVar4 == (long *)param_1[4]) {
      plVar12 = (long *)param_1[2];
      lVar3 = (long)plVar4 - (long)plVar12;
      if (plVar12 == param_1 + 5) {
        lVar13 = malloc(lVar3 * 2);
        if (lVar13 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        if (plVar4 != param_1 + 5) {
          memmove(lVar13,plVar12,lVar3);
        }
        param_1[2] = lVar13;
      }
      else {
        lVar13 = realloc(plVar12);
        param_1[2] = lVar13;
        if (lVar13 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      plVar4 = (long *)(lVar13 + lVar3);
      param_1[4] = lVar13 + (lVar3 >> 2) * 8;
    }
    psVar5 = (short *)*param_1;
    psVar10 = (short *)param_1[1];
    *plVar4 = (long)puVar11;
    param_1[3] = (long)(plVar4 + 1);
    if ((psVar5 != psVar10) && ((char)*psVar5 == 'E')) {
      *param_1 = (long)((long)psVar5 + 1);
      auVar16 = FUN_0011e1f0(param_1,lVar1 - lVar9 >> 3);
      plVar12 = (long *)param_1[0x266];
      lVar9 = plVar12[1];
      plVar4 = plVar12;
      if (lVar9 - 0xfc0U < 0xfffffffffffff00f || lVar9 == -0x31) {
        plVar4 = (long *)malloc(0x1000);
        if (plVar4 == (long *)0x0) {
LAB_00124278:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar9 = 0;
        *plVar4 = (long)plVar12;
        plVar4[1] = 0;
        param_1[0x266] = (long)plVar4;
      }
      plVar4[1] = lVar9 + 0x30;
      puVar11 = (undefined8 *)((long)plVar4 + lVar9 + 0x10);
      *puVar11 = &UNK_0013f768;
      *(undefined1 *)((long)plVar4 + lVar9 + 0x18) = 0x53;
      *(undefined1 (*) [16])((long)plVar4 + lVar9 + 0x30) = auVar16;
      *(undefined1 (*) [16])((long)plVar4 + lVar9 + 0x20) = auVar15;
      *(ushort *)((long)plVar4 + lVar9 + 0x19) =
           *(ushort *)((long)plVar4 + lVar9 + 0x19) & 0xf000 | 0x540;
      return puVar11;
    }
    if (psVar5 == psVar10) {
      return (undefined8 *)0x0;
    }
  } while( true );
}



/* ------------------------------------------------------------
 * 00124288  FUN_00124288
 * undefined FUN_00124288()
 * ------------------------------------------------------------ */

undefined8 * FUN_00124288(long *param_1)

{
  long lVar1;
  long lVar2;
  long lVar3;
  long *plVar4;
  byte *pbVar5;
  long lVar6;
  long lVar7;
  byte *pbVar8;
  undefined8 *puVar9;
  long *plVar10;
  byte *pbVar11;
  long lVar12;
  undefined1 uVar13;
  byte *pbVar14;
  long lVar15;
  undefined1 auVar16 [16];
  
  lVar2 = FUN_0011bcac();
  if ((lVar2 != 0) && (lVar3 = FUN_00121148(param_1), lVar3 != 0)) {
    pbVar14 = (byte *)*param_1;
    pbVar5 = (byte *)param_1[1];
    pbVar11 = pbVar14;
    if ((pbVar14 != pbVar5) && (*pbVar14 == 0x6e)) {
      pbVar11 = pbVar14 + 1;
      *param_1 = (long)pbVar11;
    }
    if ((pbVar5 == pbVar11) || (*pbVar11 - 0x3a < 0xfffffff6)) {
      pbVar14 = (byte *)0x0;
      lVar15 = 0;
    }
    else {
      do {
        if (*pbVar11 - 0x3a < 0xfffffff6) {
          pbVar8 = pbVar11;
          goto LAB_00124340;
        }
        pbVar11 = pbVar11 + 1;
        *param_1 = (long)pbVar11;
      } while (pbVar11 != pbVar5);
      pbVar8 = pbVar5;
LAB_00124340:
      lVar15 = (long)pbVar8 - (long)pbVar14;
    }
    lVar7 = param_1[2];
    lVar1 = param_1[3];
    if (pbVar11 == pbVar5) {
LAB_001244c8:
      if ((pbVar11 == pbVar5) || (*pbVar11 != 0x70)) {
        uVar13 = 0;
      }
      else {
        pbVar11 = pbVar11 + 1;
        uVar13 = 1;
        *param_1 = (long)pbVar11;
      }
      if ((pbVar11 != pbVar5) && (*pbVar11 == 0x45)) {
        *param_1 = (long)(pbVar11 + 1);
        auVar16 = FUN_0011e1f0(param_1,lVar1 - lVar7 >> 3);
        plVar10 = (long *)param_1[0x266];
        lVar7 = plVar10[1];
        plVar4 = plVar10;
        if (lVar7 - 4000U < 0xfffffffffffff00f || lVar7 == -0x51) {
          plVar4 = (long *)malloc(0x1000);
          if (plVar4 == (long *)0x0) {
LAB_001245d4:
                    /* WARNING: Subroutine does not return */
            FUN_00119ab4();
          }
          lVar7 = 0;
          *plVar4 = (long)plVar10;
          plVar4[1] = 0;
          param_1[0x266] = (long)plVar4;
        }
        plVar4[1] = lVar7 + 0x50;
        puVar9 = (undefined8 *)((long)plVar4 + lVar7 + 0x10);
        *puVar9 = &UNK_0013f7e0;
        *(undefined1 *)((long)plVar4 + lVar7 + 0x18) = 0x3b;
        *(byte **)((long)plVar4 + lVar7 + 0x30) = pbVar14;
        *(long *)((long)plVar4 + lVar7 + 0x38) = lVar15;
        *(long *)((long)plVar4 + lVar7 + 0x20) = lVar2;
        *(long *)((long)plVar4 + lVar7 + 0x28) = lVar3;
        *(ushort *)((long)plVar4 + lVar7 + 0x19) =
             *(ushort *)((long)plVar4 + lVar7 + 0x19) & 0xf000 | 0x540;
        *(undefined1 (*) [16])((long)plVar4 + lVar7 + 0x40) = auVar16;
        *(undefined1 *)((long)plVar4 + lVar7 + 0x50) = uVar13;
        return puVar9;
      }
    }
    else {
      do {
        if (*pbVar11 != 0x5f) goto LAB_001244c8;
        pbVar11 = pbVar11 + 1;
        *param_1 = (long)pbVar11;
        if ((pbVar5 == pbVar11) || (*pbVar11 - 0x3a < 0xfffffff6)) {
          pbVar11 = (byte *)0x0;
          lVar12 = 0;
        }
        else {
          pbVar8 = pbVar11;
          do {
            if (*pbVar8 - 0x3a < 0xfffffff6) goto LAB_00124454;
            pbVar8 = pbVar8 + 1;
            *param_1 = (long)pbVar8;
          } while (pbVar8 != pbVar5);
          pbVar8 = pbVar5;
LAB_00124454:
          lVar12 = (long)pbVar8 - (long)pbVar11;
        }
        plVar10 = (long *)param_1[0x266];
        lVar6 = plVar10[1];
        plVar4 = plVar10;
        if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
          plVar4 = (long *)malloc(0x1000);
          if (plVar4 == (long *)0x0) goto LAB_001245d4;
          lVar6 = 0;
          *plVar4 = (long)plVar10;
          plVar4[1] = 0;
          param_1[0x266] = (long)plVar4;
        }
        plVar4[1] = lVar6 + 0x20;
        puVar9 = (undefined8 *)((long)plVar4 + lVar6 + 0x10);
        *puVar9 = &UNK_0013e040;
        *(undefined1 *)((long)plVar4 + lVar6 + 0x18) = 8;
        *(byte **)((long)plVar4 + lVar6 + 0x20) = pbVar11;
        *(long *)((long)plVar4 + lVar6 + 0x28) = lVar12;
        *(ushort *)((long)plVar4 + lVar6 + 0x19) =
             *(ushort *)((long)plVar4 + lVar6 + 0x19) & 0xf000 | 0x540;
        plVar4 = (long *)param_1[3];
        if (plVar4 == (long *)param_1[4]) {
          plVar10 = (long *)param_1[2];
          lVar12 = (long)plVar4 - (long)plVar10;
          if (plVar10 == param_1 + 5) {
            lVar6 = malloc(lVar12 * 2);
            if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar4 != param_1 + 5) {
              memmove(lVar6,plVar10,lVar12);
            }
            param_1[2] = lVar6;
          }
          else {
            lVar6 = realloc(plVar10);
            param_1[2] = lVar6;
            if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar4 = (long *)(lVar6 + lVar12);
          param_1[4] = lVar6 + (lVar12 >> 2) * 8;
        }
        pbVar11 = (byte *)*param_1;
        pbVar5 = (byte *)param_1[1];
        *plVar4 = (long)puVar9;
        param_1[3] = (long)(plVar4 + 1);
      } while (pbVar11 != pbVar5);
    }
  }
  return (undefined8 *)0x0;
}



/* ------------------------------------------------------------
 * 001245e0  FUN_001245e0
 * undefined FUN_001245e0()
 * ------------------------------------------------------------ */

void FUN_001245e0(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f3a8;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x2a;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 00124680  FUN_00124680
 * undefined FUN_00124680()
 * ------------------------------------------------------------ */

void FUN_00124680(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f858;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x3e;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 00124720  FUN_00124720
 * undefined FUN_00124720()
 * ------------------------------------------------------------ */

void FUN_00124720(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfb0U < 0xfffffffffffff00f || lVar2 == -0x41) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x40;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013eac0;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x3c;
  *(undefined **)((long)plVar1 + lVar2 + 0x20) = &UNK_0010a87b;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = 10;
  uVar3 = *param_2;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x38) = 0;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x40) = 0;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* ------------------------------------------------------------
 * 001247d4  FUN_001247d4
 * undefined FUN_001247d4()
 * ------------------------------------------------------------ */

void FUN_001247d4(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  plVar3 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar3[1];
  plVar1 = plVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar3;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f8d0;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 00124870  FUN_00124870
 * undefined FUN_00124870()
 * ------------------------------------------------------------ */

void FUN_00124870(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  undefined8 uVar5;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  uVar3 = *param_2;
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f510;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x46;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  uVar5 = param_3[1];
  uVar3 = *param_3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0012491c  FUN_0012491c
 * undefined FUN_0012491c()
 * ------------------------------------------------------------ */

undefined8 * FUN_0012491c(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  undefined8 *puVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar1 = plVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar3 + 0x20;
  uVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)plVar1 + lVar3 + 0x10);
  *puVar4 = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar3 + 0x18) = 8;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x20) = param_2;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x28) = uVar2;
  *(ushort *)((long)plVar1 + lVar3 + 0x19) =
       *(ushort *)((long)plVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* ------------------------------------------------------------
 * 001249c8  FUN_001249c8
 * undefined FUN_001249c8()
 * ------------------------------------------------------------ */

void FUN_001249c8(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f948;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x48;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 00124a68  FUN_00124a68
 * undefined FUN_00124a68()
 * ------------------------------------------------------------ */

undefined8 * FUN_00124a68(long *param_1,ulong param_2)

{
  byte *pbVar1;
  short *psVar2;
  char *pcVar3;
  ushort uVar4;
  undefined8 *puVar5;
  long *plVar6;
  long lVar7;
  undefined8 *puVar8;
  undefined8 *puVar9;
  long lVar10;
  ulong uVar11;
  long *plVar12;
  long local_70;
  undefined8 *local_68;
  
  psVar2 = (short *)*param_1;
  uVar11 = param_1[1] - (long)psVar2;
  if (uVar11 < 3) {
    if (uVar11 == 2) goto LAB_00124acc;
  }
  else {
    if (*psVar2 == 0x7273 && (char)psVar2[1] == 'N') {
      *param_1 = (long)psVar2 + 3;
      puVar8 = (undefined8 *)FUN_0012cd7c(param_1);
      if (puVar8 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      puVar5 = puVar8;
      if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
        lVar7 = FUN_0011f9f8(param_1,0);
        if (lVar7 == 0) {
          return (undefined8 *)0x0;
        }
        plVar12 = (long *)param_1[0x266];
        lVar10 = plVar12[1];
        plVar6 = plVar12;
        if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
          plVar6 = (long *)malloc(0x1000);
          if (plVar6 == (long *)0x0) goto LAB_0012508c;
          lVar10 = 0;
          *plVar6 = (long)plVar12;
          plVar6[1] = 0;
          param_1[0x266] = (long)plVar6;
        }
        plVar6[1] = lVar10 + 0x20;
        puVar5 = (undefined8 *)((long)plVar6 + lVar10 + 0x10);
        *puVar5 = &UNK_00140140;
        *(undefined8 **)((long)plVar6 + lVar10 + 0x20) = puVar8;
        *(long *)((long)plVar6 + lVar10 + 0x28) = lVar7;
        *(undefined1 *)((long)plVar6 + lVar10 + 0x18) = 0x2d;
        *(ushort *)((long)plVar6 + lVar10 + 0x19) =
             *(ushort *)((long)plVar6 + lVar10 + 0x19) & 0xf000 | 0x540;
      }
      while ((pcVar3 = (char *)*param_1, pcVar3 == (char *)param_1[1] || (*pcVar3 != 'E'))) {
        puVar8 = (undefined8 *)FUN_0011f320(param_1);
        if (puVar8 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar9 = puVar8;
        if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
          lVar7 = FUN_0011f9f8(param_1,0);
          if (lVar7 == 0) {
            return (undefined8 *)0x0;
          }
          plVar12 = (long *)param_1[0x266];
          lVar10 = plVar12[1];
          plVar6 = plVar12;
          if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
            plVar6 = (long *)malloc(0x1000);
            if (plVar6 == (long *)0x0) goto LAB_0012508c;
            lVar10 = 0;
            *plVar6 = (long)plVar12;
            plVar6[1] = 0;
            param_1[0x266] = (long)plVar6;
          }
          plVar6[1] = lVar10 + 0x20;
          puVar9 = (undefined8 *)((long)plVar6 + lVar10 + 0x10);
          *puVar9 = &UNK_00140140;
          *(undefined8 **)((long)plVar6 + lVar10 + 0x20) = puVar8;
          *(long *)((long)plVar6 + lVar10 + 0x28) = lVar7;
          *(undefined1 *)((long)plVar6 + lVar10 + 0x18) = 0x2d;
          *(ushort *)((long)plVar6 + lVar10 + 0x19) =
               *(ushort *)((long)plVar6 + lVar10 + 0x19) & 0xf000 | 0x540;
        }
        plVar12 = (long *)param_1[0x266];
        lVar7 = plVar12[1];
        plVar6 = plVar12;
        if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
          plVar6 = (long *)malloc(0x1000);
          if (plVar6 == (long *)0x0) goto LAB_0012508c;
          lVar7 = 0;
          *plVar6 = (long)plVar12;
          plVar6[1] = 0;
          param_1[0x266] = (long)plVar6;
        }
        plVar6[1] = lVar7 + 0x20;
        puVar8 = (undefined8 *)((long)plVar6 + lVar7 + 0x10);
        *puVar8 = &UNK_0013f9c0;
        *(undefined1 *)((long)plVar6 + lVar7 + 0x18) = 0x17;
        *(undefined8 **)((long)plVar6 + lVar7 + 0x20) = puVar5;
        *(undefined8 **)((long)plVar6 + lVar7 + 0x28) = puVar9;
        *(ushort *)((long)plVar6 + lVar7 + 0x19) =
             *(ushort *)((long)plVar6 + lVar7 + 0x19) & 0xf000 | 0x540;
        puVar5 = puVar8;
      }
      *param_1 = (long)(pcVar3 + 1);
      lVar7 = FUN_0012cef0(param_1);
      if (lVar7 == 0) {
        return (undefined8 *)0x0;
      }
      plVar12 = (long *)param_1[0x266];
      lVar10 = plVar12[1];
      plVar6 = plVar12;
      if (0xfffffffffffff00e < lVar10 - 0xfd0U && lVar10 != -0x21) {
LAB_00125038:
        plVar6[1] = lVar10 + 0x20;
        puVar8 = (undefined8 *)((long)plVar6 + lVar10 + 0x10);
        *puVar8 = &UNK_0013f9c0;
        uVar4 = *(ushort *)((long)plVar6 + lVar10 + 0x19);
        *(undefined1 *)((long)plVar6 + lVar10 + 0x18) = 0x17;
        *(undefined8 **)((long)plVar6 + lVar10 + 0x20) = puVar5;
        *(long *)((long)plVar6 + lVar10 + 0x28) = lVar7;
        goto LAB_00125060;
      }
      plVar6 = (long *)malloc(0x1000);
      if (plVar6 != (long *)0x0) {
        lVar10 = 0;
        *plVar6 = (long)plVar12;
        plVar6[1] = 0;
        param_1[0x266] = (long)plVar6;
        goto LAB_00125038;
      }
      goto LAB_0012508c;
    }
LAB_00124acc:
    if (*psVar2 == 0x7273) {
      pbVar1 = (byte *)(psVar2 + 1);
      *param_1 = (long)pbVar1;
      if (((byte *)param_1[1] == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
        puVar5 = (undefined8 *)FUN_0012cd7c(param_1);
        if (puVar5 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        local_68 = puVar5;
        if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
          local_70 = FUN_0011f9f8(param_1,0);
          if (local_70 == 0) {
            return (undefined8 *)0x0;
          }
          puVar5 = (undefined8 *)FUN_0011fec4(param_1,&local_68,&local_70);
        }
      }
      else {
        puVar8 = (undefined8 *)FUN_0011f320(param_1);
        if (puVar8 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar9 = (undefined8 *)0x0;
        while( true ) {
          puVar5 = puVar8;
          if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
            lVar7 = FUN_0011f9f8(param_1,0);
            if (lVar7 == 0) {
              return (undefined8 *)0x0;
            }
            plVar12 = (long *)param_1[0x266];
            lVar10 = plVar12[1];
            plVar6 = plVar12;
            if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
              plVar6 = (long *)malloc(0x1000);
              if (plVar6 == (long *)0x0) goto LAB_0012508c;
              lVar10 = 0;
              *plVar6 = (long)plVar12;
              plVar6[1] = 0;
              param_1[0x266] = (long)plVar6;
            }
            plVar6[1] = lVar10 + 0x20;
            puVar5 = (undefined8 *)((long)plVar6 + lVar10 + 0x10);
            *puVar5 = &UNK_00140140;
            *(undefined8 **)((long)plVar6 + lVar10 + 0x20) = puVar8;
            *(long *)((long)plVar6 + lVar10 + 0x28) = lVar7;
            *(undefined1 *)((long)plVar6 + lVar10 + 0x18) = 0x2d;
            *(ushort *)((long)plVar6 + lVar10 + 0x19) =
                 *(ushort *)((long)plVar6 + lVar10 + 0x19) & 0xf000 | 0x540;
          }
          if (puVar9 == (undefined8 *)0x0) {
            if ((param_2 & 1) != 0) {
              plVar12 = (long *)param_1[0x266];
              lVar7 = plVar12[1];
              plVar6 = plVar12;
              if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
                plVar6 = (long *)malloc(0x1000);
                if (plVar6 == (long *)0x0) goto LAB_0012508c;
                lVar7 = 0;
                *plVar6 = (long)plVar12;
                plVar6[1] = 0;
                param_1[0x266] = (long)plVar6;
              }
              plVar6[1] = lVar7 + 0x20;
              puVar8 = (undefined8 *)((long)plVar6 + lVar7 + 0x10);
              *puVar8 = &UNK_0013fba0;
              *(undefined1 *)((long)plVar6 + lVar7 + 0x18) = 0x2e;
              *(undefined8 **)((long)plVar6 + lVar7 + 0x20) = puVar5;
              *(ushort *)((long)plVar6 + lVar7 + 0x19) =
                   *(ushort *)((long)plVar6 + lVar7 + 0x19) & 0xf000 | 0x540;
              puVar5 = puVar8;
            }
          }
          else {
            plVar12 = (long *)param_1[0x266];
            lVar7 = plVar12[1];
            plVar6 = plVar12;
            if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
              plVar6 = (long *)malloc(0x1000);
              if (plVar6 == (long *)0x0) goto LAB_0012508c;
              lVar7 = 0;
              *plVar6 = (long)plVar12;
              plVar6[1] = 0;
              param_1[0x266] = (long)plVar6;
            }
            plVar6[1] = lVar7 + 0x20;
            puVar8 = (undefined8 *)((long)plVar6 + lVar7 + 0x10);
            *puVar8 = &UNK_0013f9c0;
            *(undefined1 *)((long)plVar6 + lVar7 + 0x18) = 0x17;
            *(undefined8 **)((long)plVar6 + lVar7 + 0x20) = puVar9;
            *(undefined8 **)((long)plVar6 + lVar7 + 0x28) = puVar5;
            *(ushort *)((long)plVar6 + lVar7 + 0x19) =
                 *(ushort *)((long)plVar6 + lVar7 + 0x19) & 0xf000 | 0x540;
            puVar5 = puVar8;
          }
          pcVar3 = (char *)*param_1;
          if ((pcVar3 != (char *)param_1[1]) && (*pcVar3 == 'E')) break;
          puVar8 = (undefined8 *)FUN_0011f320(param_1);
          puVar9 = puVar5;
          if (puVar8 == (undefined8 *)0x0) {
            return (undefined8 *)0x0;
          }
        }
        *param_1 = (long)(pcVar3 + 1);
      }
      lVar7 = FUN_0012cef0(param_1);
      if (lVar7 == 0) {
        return (undefined8 *)0x0;
      }
      plVar12 = (long *)param_1[0x266];
      lVar10 = plVar12[1];
      plVar6 = plVar12;
      if (0xfffffffffffff00e < lVar10 - 0xfd0U && lVar10 != -0x21) {
LAB_00124fbc:
        plVar6[1] = lVar10 + 0x20;
        puVar8 = (undefined8 *)((long)plVar6 + lVar10 + 0x10);
        *puVar8 = &UNK_0013f9c0;
        uVar4 = *(ushort *)((long)plVar6 + lVar10 + 0x19);
        *(undefined8 **)((long)plVar6 + lVar10 + 0x20) = puVar5;
        *(long *)((long)plVar6 + lVar10 + 0x28) = lVar7;
        *(undefined1 *)((long)plVar6 + lVar10 + 0x18) = 0x17;
LAB_00125060:
        *(ushort *)((long)puVar8 + 9) = uVar4 & 0xf000 | 0x540;
        return puVar8;
      }
      plVar6 = (long *)malloc(0x1000);
      if (plVar6 != (long *)0x0) {
        lVar10 = 0;
        *plVar6 = (long)plVar12;
        plVar6[1] = 0;
        param_1[0x266] = (long)plVar6;
        goto LAB_00124fbc;
      }
      goto LAB_0012508c;
    }
  }
  puVar5 = (undefined8 *)FUN_0012cef0(param_1);
  puVar8 = puVar5;
  if (((param_2 & 1) != 0) && (puVar5 != (undefined8 *)0x0)) {
    plVar12 = (long *)param_1[0x266];
    lVar7 = plVar12[1];
    plVar6 = plVar12;
    if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
      plVar6 = (long *)malloc(0x1000);
      if (plVar6 == (long *)0x0) {
LAB_0012508c:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar7 = 0;
      *plVar6 = (long)plVar12;
      plVar6[1] = 0;
      param_1[0x266] = (long)plVar6;
    }
    plVar6[1] = lVar7 + 0x20;
    puVar8 = (undefined8 *)((long)plVar6 + lVar7 + 0x10);
    *puVar8 = &UNK_0013fba0;
    *(undefined8 **)((long)plVar6 + lVar7 + 0x20) = puVar5;
    *(undefined1 *)((long)plVar6 + lVar7 + 0x18) = 0x2e;
    *(ushort *)((long)plVar6 + lVar7 + 0x19) =
         *(ushort *)((long)plVar6 + lVar7 + 0x19) & 0xf000 | 0x540;
  }
  return puVar8;
}



/* ------------------------------------------------------------
 * 00125090  FUN_00125090
 * undefined FUN_00125090()
 * ------------------------------------------------------------ */

void FUN_00125090(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 ushort *param_5)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar6[1];
  plVar2 = plVar6;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar6;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  uVar4 = *param_2;
  plVar2[1] = lVar3 + 0x30;
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_0013e598;
  uVar1 = *param_5;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0x36;
  uVar5 = *param_4;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x20) = uVar4;
  uVar4 = *param_3;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x30) = param_3[1];
  *(undefined8 *)((long)plVar2 + lVar3 + 0x28) = uVar4;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)plVar2 + lVar3 + 0x38) = uVar5;
  return;
}



/* ------------------------------------------------------------
 * 0012515c  FUN_0012515c
 * undefined FUN_0012515c()
 * ------------------------------------------------------------ */

void FUN_0012515c(long param_1,long *param_2)

{
  uint uVar1;
  uint uVar2;
  bool bVar3;
  bool bVar4;
  long lVar5;
  ulong uVar6;
  long lVar7;
  ulong uVar8;
  long *plVar9;
  long lVar10;
  char *pcVar11;
  
  if ((int)param_2[4] == 0) {
    if (*(long *)(param_1 + 0x20) == 2) {
      if (**(short **)(param_1 + 0x18) == 0x3e3e) goto LAB_001255ec;
      goto LAB_00125184;
    }
    if ((*(long *)(param_1 + 0x20) != 1) || ((char)**(short **)(param_1 + 0x18) != '>'))
    goto LAB_00125184;
LAB_001255ec:
    lVar10 = param_2[1];
    lVar7 = *param_2;
    *(undefined4 *)(param_2 + 4) = 1;
    uVar8 = lVar10 + 1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar10 + 0x3e1U) {
        uVar8 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
      uVar8 = lVar10 + 1;
    }
    bVar3 = true;
    param_2[1] = uVar8;
    *(undefined1 *)(lVar7 + lVar10) = 0x28;
  }
  else {
LAB_00125184:
    bVar3 = false;
  }
  plVar9 = *(long **)(param_1 + 0x10);
  uVar2 = (uint)*(ushort *)(param_1 + 9) << 10;
  bVar4 = (uVar2 & 0xfc00) != 0x4400;
  uVar1 = 0xf;
  if (bVar4) {
    uVar1 = (int)((uint)*(ushort *)(param_1 + 9) << 0x1a) >> 0x1a;
  }
  if (bVar4) {
    uVar1 = uVar1 + 1;
  }
  if ((uint)((int)((uint)*(ushort *)((long)plVar9 + 9) << 0x1a) >> 0x1a) < uVar1) {
    (**(code **)(*plVar9 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
  }
  else {
    lVar10 = param_2[1];
    lVar7 = *param_2;
    uVar8 = lVar10 + 1;
    *(int *)(param_2 + 4) = (int)param_2[4] + 1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar10 + 0x3e1U) {
        uVar8 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
      uVar8 = lVar10 + 1;
    }
    param_2[1] = uVar8;
    lVar5 = *plVar9;
    *(undefined1 *)(lVar7 + lVar10) = 0x28;
    (**(code **)(lVar5 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
    lVar10 = param_2[1];
    lVar7 = *param_2;
    uVar8 = lVar10 + 1;
    *(int *)(param_2 + 4) = (int)param_2[4] + -1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar10 + 0x3e1U) {
        uVar8 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
      uVar8 = lVar10 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)(lVar7 + lVar10) = 0x29;
  }
  if ((*(long *)(param_1 + 0x20) == 1) && (pcVar11 = *(char **)(param_1 + 0x18), *pcVar11 == ',')) {
    lVar10 = 1;
  }
  else {
    lVar10 = param_2[1];
    lVar7 = *param_2;
    if ((ulong)param_2[2] < lVar10 + 1U) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar10 + 0x3e1U) {
        uVar8 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
    }
    *(undefined1 *)(lVar7 + lVar10) = 0x20;
    param_2[1] = param_2[1] + 1;
    lVar10 = *(long *)(param_1 + 0x20);
    if (lVar10 == 0) {
      lVar10 = param_2[1];
      goto LAB_001253d8;
    }
    pcVar11 = *(char **)(param_1 + 0x18);
  }
  lVar7 = param_2[1];
  lVar5 = *param_2;
  if ((ulong)param_2[2] < (ulong)(lVar7 + lVar10)) {
    uVar6 = param_2[2] * 2;
    uVar8 = lVar7 + lVar10 + 0x3e0;
    if (uVar6 <= uVar8) {
      uVar6 = uVar8;
    }
    param_2[2] = uVar6;
    lVar5 = realloc();
    *param_2 = lVar5;
    if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar7 = param_2[1];
  }
  memcpy(lVar5 + lVar7,pcVar11,lVar10);
  lVar10 = param_2[1] + lVar10;
  param_2[1] = lVar10;
LAB_001253d8:
  lVar7 = *param_2;
  if ((ulong)param_2[2] < lVar10 + 1U) {
    uVar8 = param_2[2] * 2;
    if (uVar8 <= lVar10 + 0x3e1U) {
      uVar8 = lVar10 + 0x3e1U;
    }
    param_2[2] = uVar8;
    lVar7 = realloc();
    *param_2 = lVar7;
    if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar10 = param_2[1];
  }
  *(undefined1 *)(lVar7 + lVar10) = 0x20;
  lVar7 = param_2[1];
  plVar9 = *(long **)(param_1 + 0x28);
  lVar10 = lVar7 + 1;
  param_2[1] = lVar10;
  uVar1 = (int)((uint)*(ushort *)(param_1 + 9) << 0x1a) >> 0x1a;
  if ((uVar2 & 0xffff) == 0x4400) {
    uVar1 = uVar1 + 1;
  }
  if ((uint)((int)((uint)*(ushort *)((long)plVar9 + 9) << 0x1a) >> 0x1a) < uVar1) {
    (**(code **)(*plVar9 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
  }
  else {
    uVar8 = lVar7 + 2;
    lVar5 = *param_2;
    *(int *)(param_2 + 4) = (int)param_2[4] + 1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar7 + 0x3e2U) {
        uVar8 = lVar7 + 0x3e2U;
      }
      param_2[2] = uVar8;
      lVar5 = realloc();
      *param_2 = lVar5;
      if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
      uVar8 = lVar10 + 1;
    }
    lVar7 = *plVar9;
    param_2[1] = uVar8;
    *(undefined1 *)(lVar5 + lVar10) = 0x28;
    (**(code **)(lVar7 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
    lVar10 = param_2[1];
    lVar7 = *param_2;
    uVar8 = lVar10 + 1;
    *(int *)(param_2 + 4) = (int)param_2[4] + -1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar10 + 0x3e1U) {
        uVar8 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
      uVar8 = lVar10 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)(lVar7 + lVar10) = 0x29;
  }
  if (bVar3) {
    lVar10 = param_2[1];
    lVar7 = *param_2;
    uVar8 = lVar10 + 1;
    *(int *)(param_2 + 4) = (int)param_2[4] + -1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar10 + 0x3e1U) {
        uVar8 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
      uVar8 = lVar10 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)(lVar7 + lVar10) = 0x29;
  }
  return;
}



/* ------------------------------------------------------------
 * 00126514  FUN_00126514
 * undefined FUN_00126514()
 * ------------------------------------------------------------ */

void FUN_00126514(long *param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  long lVar5;
  long *plVar6;
  long lVar7;
  bool bVar8;
  long lVar9;
  
  if (param_1[1] != 0) {
    lVar9 = param_2[1];
    lVar7 = 0;
    bVar8 = true;
    do {
      lVar1 = lVar9;
      if (!bVar8) {
        lVar1 = *param_2;
        if ((ulong)param_2[2] < lVar9 + 2U) {
          uVar4 = param_2[2] * 2;
          if (uVar4 <= lVar9 + 0x3e2U) {
            uVar4 = lVar9 + 0x3e2U;
          }
          param_2[2] = uVar4;
          lVar1 = realloc();
          *param_2 = lVar1;
          if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          lVar2 = param_2[1];
        }
        else {
          lVar2 = lVar9;
        }
        *(undefined2 *)(lVar1 + lVar2) = 0x202c;
        lVar1 = param_2[1] + 2;
        param_2[1] = lVar1;
      }
      plVar6 = *(long **)(*param_1 + lVar7 * 8);
      if ((*(ushort *)((long)plVar6 + 9) >> 1 & 0x1f) < 9) {
        (**(code **)(*plVar6 + 0x20))(plVar6,param_2);
        if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
          (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
        }
      }
      else {
        uVar4 = lVar1 + 1;
        lVar2 = *param_2;
        *(int *)(param_2 + 4) = (int)param_2[4] + 1;
        if ((ulong)param_2[2] < uVar4) {
          uVar4 = param_2[2] * 2;
          if (uVar4 <= lVar1 + 0x3e1U) {
            uVar4 = lVar1 + 0x3e1U;
          }
          param_2[2] = uVar4;
          lVar2 = realloc();
          *param_2 = lVar2;
          if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          uVar4 = param_2[1] + 1;
          lVar3 = param_2[1];
        }
        else {
          lVar3 = lVar1;
        }
        param_2[1] = uVar4;
        lVar5 = *plVar6;
        *(undefined1 *)(lVar2 + lVar3) = 0x28;
        (**(code **)(lVar5 + 0x20))(plVar6,param_2);
        if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
          (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
        }
        lVar2 = param_2[1];
        lVar3 = *param_2;
        uVar4 = lVar2 + 1;
        *(int *)(param_2 + 4) = (int)param_2[4] + -1;
        if ((ulong)param_2[2] < uVar4) {
          uVar4 = param_2[2] * 2;
          if (uVar4 <= lVar2 + 0x3e1U) {
            uVar4 = lVar2 + 0x3e1U;
          }
          param_2[2] = uVar4;
          lVar3 = realloc();
          *param_2 = lVar3;
          if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          lVar2 = param_2[1];
          uVar4 = lVar2 + 1;
        }
        param_2[1] = uVar4;
        *(undefined1 *)(lVar3 + lVar2) = 0x29;
      }
      if (lVar1 == param_2[1]) {
        param_2[1] = lVar9;
      }
      else {
        bVar8 = false;
        lVar9 = param_2[1];
      }
      lVar7 = lVar7 + 1;
    } while (lVar7 != param_1[1]);
  }
  return;
}



/* ------------------------------------------------------------
 * 00126744  FUN_00126744
 * undefined FUN_00126744()
 * ------------------------------------------------------------ */

void FUN_00126744(long param_1,long *param_2)

{
  char cVar1;
  long lVar2;
  long lVar3;
  long lVar4;
  ulong uVar5;
  long *plVar6;
  
  lVar4 = param_2[1];
  if (*(char *)(param_1 + 0x18) == '\x01') {
    lVar2 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 2U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3e2U) {
        uVar5 = lVar4 + 0x3e2U;
      }
      param_2[2] = uVar5;
      lVar2 = realloc();
      *param_2 = lVar2;
      if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined2 *)(lVar2 + lVar4) = 0x3a3a;
    lVar4 = param_2[1] + 2;
    param_2[1] = lVar4;
  }
  lVar2 = *param_2;
  if ((ulong)param_2[2] < lVar4 + 6U) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar4 + 0x3e6U) {
      uVar5 = lVar4 + 0x3e6U;
    }
    param_2[2] = uVar5;
    lVar2 = realloc();
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
  }
  *(undefined2 *)((undefined4 *)(lVar2 + lVar4) + 1) = 0x6574;
  *(undefined4 *)(lVar2 + lVar4) = 0x656c6564;
  lVar2 = param_2[1];
  cVar1 = *(char *)(param_1 + 0x19);
  lVar4 = lVar2 + 6;
  param_2[1] = lVar4;
  if (cVar1 == '\x01') {
    lVar3 = *param_2;
    if ((ulong)param_2[2] < lVar2 + 8U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar2 + 1000U) {
        uVar5 = lVar2 + 1000U;
      }
      param_2[2] = uVar5;
      lVar3 = realloc();
      *param_2 = lVar3;
      if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined2 *)(lVar3 + lVar4) = 0x5d5b;
    lVar4 = param_2[1] + 2;
    param_2[1] = lVar4;
  }
  uVar5 = lVar4 + 1;
  lVar2 = *param_2;
  if ((ulong)param_2[2] < uVar5) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar4 + 0x3e1U) {
      uVar5 = lVar4 + 0x3e1U;
    }
    param_2[2] = uVar5;
    lVar2 = realloc();
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
    uVar5 = lVar4 + 1;
  }
  param_2[1] = uVar5;
  *(undefined1 *)(lVar2 + lVar4) = 0x20;
  plVar6 = *(long **)(param_1 + 0x10);
  (**(code **)(*plVar6 + 0x20))(plVar6,param_2);
  if ((*(ushort *)((long)plVar6 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00126908. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
  return;
}



/* ------------------------------------------------------------
 * 001279dc  FUN_001279dc
 * undefined FUN_001279dc()
 * ------------------------------------------------------------ */

undefined8 * FUN_001279dc(long *param_1,long param_2)

{
  undefined1 uVar1;
  long *plVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined *puVar5;
  long lVar6;
  long lVar7;
  char cVar8;
  ulong uVar9;
  char *pcVar10;
  byte *pbVar11;
  long lVar12;
  byte *pbVar13;
  char *pcVar14;
  byte *pbVar15;
  byte *pbVar16;
  long *plVar17;
  long lVar18;
  long lVar19;
  short *psVar20;
  byte *local_110;
  long lStack_108;
  long local_100;
  undefined1 local_f8 [16];
  long local_e8;
  undefined1 local_e0 [16];
  long *local_d0;
  ulong uStack_c8;
  undefined8 *local_c0;
  undefined8 *puStack_b8;
  undefined1 *local_b0;
  undefined8 local_a8;
  undefined8 uStack_a0;
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  undefined1 auStack_68 [8];
  
  if (param_2 != 0) {
    param_1[0x54] = param_1[0x53];
  }
  psVar20 = (short *)*param_1;
  pbVar15 = (byte *)param_1[1];
  if ((ulong)((long)pbVar15 - (long)psVar20) < 2) {
    return (undefined8 *)0x0;
  }
  if (*psVar20 == 0x7455) {
    pbVar11 = (byte *)(psVar20 + 1);
    *param_1 = (long)pbVar11;
    pbVar13 = pbVar11;
    if ((pbVar15 == pbVar11) || (*pbVar11 - 0x3a < 0xfffffff6)) {
      lVar12 = 0;
      pbVar11 = (byte *)0x0;
    }
    else {
      pbVar16 = (byte *)(psVar20 + 1);
      do {
        if (*pbVar13 - 0x3a < 0xfffffff6) goto LAB_00127c3c;
        pbVar13 = pbVar13 + 1;
        pbVar16 = pbVar16 + 1;
        *param_1 = (long)pbVar13;
      } while (pbVar13 != pbVar15);
      pbVar16 = pbVar15;
LAB_00127c3c:
      lVar12 = (long)pbVar16 - (long)pbVar11;
    }
    if (pbVar13 == pbVar15) {
      return (undefined8 *)0x0;
    }
    if (*pbVar13 != 0x5f) {
      return (undefined8 *)0x0;
    }
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pbVar13 + 1);
    lVar18 = plVar17[1];
    plVar2 = plVar17;
    if (lVar18 - 0xfd0U < 0xfffffffffffff00f || lVar18 == -0x21) {
      plVar2 = (long *)malloc(0x1000);
      if (plVar2 == (long *)0x0) {
LAB_001280f4:
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar18 = 0;
      *plVar2 = (long)plVar17;
      plVar2[1] = 0;
      param_1[0x266] = (long)plVar2;
    }
    plVar2[1] = lVar18 + 0x20;
    puVar3 = (undefined8 *)((long)plVar2 + lVar18 + 0x10);
    *puVar3 = &UNK_0013ee08;
    *(byte **)((long)plVar2 + lVar18 + 0x20) = pbVar11;
    *(long *)((long)plVar2 + lVar18 + 0x28) = lVar12;
    *(undefined1 *)((long)plVar2 + lVar18 + 0x18) = 0x33;
    *(ushort *)((long)plVar2 + lVar18 + 0x19) =
         *(ushort *)((long)plVar2 + lVar18 + 0x19) & 0xf000 | 0x540;
    return puVar3;
  }
  if (*psVar20 != 0x6c55) {
    if (*psVar20 != 0x6255) {
      return (undefined8 *)0x0;
    }
    pbVar11 = (byte *)(psVar20 + 1);
    *param_1 = (long)pbVar11;
    if ((pbVar15 != pbVar11) && (0xfffffff5 < *pbVar11 - 0x3a)) {
      do {
        if (*pbVar11 - 0x3a < 0xfffffff6) break;
        pbVar11 = pbVar11 + 1;
        *param_1 = (long)pbVar11;
      } while (pbVar11 != pbVar15);
    }
    if (pbVar11 == pbVar15) {
      return (undefined8 *)0x0;
    }
    if (*pbVar11 != 0x5f) {
      return (undefined8 *)0x0;
    }
    plVar17 = (long *)param_1[0x266];
    *param_1 = (long)(pbVar11 + 1);
    lVar12 = plVar17[1];
    plVar2 = plVar17;
    if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
      plVar2 = (long *)malloc(0x1000);
      if (plVar2 == (long *)0x0) goto LAB_001280f4;
      lVar12 = 0;
      *plVar2 = (long)plVar17;
      plVar2[1] = 0;
      param_1[0x266] = (long)plVar2;
    }
    plVar2[1] = lVar12 + 0x20;
    puVar3 = (undefined8 *)((long)plVar2 + lVar12 + 0x10);
    *puVar3 = &UNK_0013e040;
    *(undefined1 *)((long)plVar2 + lVar12 + 0x18) = 8;
    *(ushort *)((long)plVar2 + lVar12 + 0x19) =
         *(ushort *)((long)plVar2 + lVar12 + 0x19) & 0xf000 | 0x540;
    *(undefined **)((long)plVar2 + lVar12 + 0x20) = &UNK_0010b1d6;
    *(undefined8 *)((long)plVar2 + lVar12 + 0x28) = 0xf;
    return puVar3;
  }
  plVar2 = (long *)param_1[0x54];
  plVar17 = (long *)param_1[0x53];
  psVar20 = psVar20 + 1;
  lVar18 = (long)plVar2 - (long)plVar17;
  uStack_c8 = lVar18 >> 3;
  lVar12 = param_1[0x62];
  *param_1 = (long)psVar20;
  param_1[0x62] = uStack_c8;
  local_b0 = auStack_68;
  uStack_a0 = 0;
  local_a8 = 0;
  uStack_90 = 0;
  local_98 = 0;
  uStack_80 = 0;
  local_88 = 0;
  uStack_70 = 0;
  local_78 = 0;
  local_d0 = param_1;
  local_c0 = &local_a8;
  puStack_b8 = &local_a8;
  if (plVar2 == (long *)param_1[0x55]) {
    if (plVar17 == param_1 + 0x56) {
      lVar4 = malloc(lVar18 * 2);
      if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar2 != plVar17) {
        memmove(lVar4,plVar17,lVar18);
      }
      param_1[0x53] = lVar4;
    }
    else {
      lVar4 = realloc(plVar17);
      param_1[0x53] = lVar4;
      if (lVar4 == 0) goto LAB_00128118;
      psVar20 = (short *)*param_1;
      pbVar15 = (byte *)param_1[1];
    }
    plVar2 = (long *)(lVar4 + lVar18);
    param_1[0x55] = lVar4 + (lVar18 >> 2) * 8;
  }
  lVar18 = param_1[2];
  lVar4 = param_1[3];
  *plVar2 = (long)&local_c0;
  param_1[0x54] = (long)(plVar2 + 1);
  uVar9 = (long)pbVar15 - (long)psVar20;
  if (uVar9 != 0) {
    while ((char)*psVar20 == 'T') {
      if (uVar9 < 2) {
        cVar8 = '\0';
      }
      else {
        cVar8 = *(char *)((long)psVar20 + 1);
      }
      puVar5 = (undefined *)memchr(&UNK_0010a317,cVar8,5);
      if ((puVar5 == (undefined *)0x0) || (puVar5 == &UNK_0010a316)) break;
      lVar6 = FUN_00128e78(param_1,&local_c0);
      puVar3 = (undefined8 *)0x0;
      if (lVar6 == 0) goto LAB_00128078;
      plVar2 = (long *)param_1[3];
      if (plVar2 == (long *)param_1[4]) {
        plVar17 = (long *)param_1[2];
        lVar19 = (long)plVar2 - (long)plVar17;
        if (plVar17 == param_1 + 5) {
          lVar7 = malloc(lVar19 * 2);
          if (lVar7 == 0) goto LAB_001280f0;
          if (plVar2 != param_1 + 5) {
            memmove(lVar7,plVar17,lVar19);
          }
          param_1[2] = lVar7;
        }
        else {
          lVar7 = realloc(plVar17);
          param_1[2] = lVar7;
          if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar2 = (long *)(lVar7 + lVar19);
        param_1[4] = lVar7 + (lVar19 >> 2) * 8;
      }
      psVar20 = (short *)*param_1;
      lVar19 = param_1[1];
      *plVar2 = lVar6;
      param_1[3] = (long)(plVar2 + 1);
      uVar9 = lVar19 - (long)psVar20;
      if (uVar9 == 0) break;
    }
  }
  lVar18 = lVar4 - lVar18 >> 3;
  local_e0 = FUN_0011e1f0(param_1,lVar18);
  if (local_e0._8_8_ == 0) {
    if (param_1[0x54] == param_1[0x53]) {
      FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0x81,&UNK_0010a5b4);
LAB_00128118:
                    /* WARNING: Subroutine does not return */
      abort();
    }
    param_1[0x54] = param_1[0x54] + -8;
  }
  pcVar10 = (char *)*param_1;
  pcVar14 = (char *)param_1[1];
  local_e8 = 0;
  if (pcVar10 == pcVar14) {
LAB_00127eb0:
    do {
      lVar4 = FUN_0011bcac(param_1);
      puVar3 = (undefined8 *)0x0;
      if (lVar4 == 0) goto LAB_00128078;
      plVar2 = (long *)param_1[3];
      if (plVar2 == (long *)param_1[4]) {
        plVar17 = (long *)param_1[2];
        lVar6 = (long)plVar2 - (long)plVar17;
        if (plVar17 == param_1 + 5) {
          lVar19 = malloc(lVar6 * 2);
          if (lVar19 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar2 != param_1 + 5) {
            memmove(lVar19,plVar17,lVar6);
          }
          param_1[2] = lVar19;
        }
        else {
          lVar19 = realloc(plVar17);
          param_1[2] = lVar19;
          if (lVar19 == 0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar2 = (long *)(lVar19 + lVar6);
        param_1[4] = lVar19 + (lVar6 >> 2) * 8;
      }
      pcVar10 = (char *)*param_1;
      pcVar14 = (char *)param_1[1];
      *plVar2 = lVar4;
      param_1[3] = (long)(plVar2 + 1);
    } while ((pcVar14 == pcVar10) || ((cVar8 = *pcVar10, cVar8 != 'Q' && (cVar8 != 'E'))));
  }
  else {
    if (*pcVar10 == 'Q') {
      uVar1 = *(undefined1 *)((long)param_1 + 0x30a);
      *param_1 = (long)(pcVar10 + 1);
      *(undefined1 *)((long)param_1 + 0x30a) = 1;
      local_e8 = FUN_00121148(param_1);
      *(undefined1 *)((long)param_1 + 0x30a) = uVar1;
      puVar3 = (undefined8 *)0x0;
      if (local_e8 == 0) goto LAB_00128078;
      pcVar10 = (char *)*param_1;
      pcVar14 = (char *)param_1[1];
    }
    if ((pcVar14 == pcVar10) || (*pcVar10 != 'v')) goto LAB_00127eb0;
    *param_1 = (long)(pcVar10 + 1);
  }
  local_f8 = FUN_0011e1f0(param_1,lVar18);
  pbVar15 = (byte *)*param_1;
  pbVar11 = (byte *)param_1[1];
  local_100 = 0;
  if (pbVar15 != pbVar11) {
    if (*pbVar15 == 0x51) {
      uVar1 = *(undefined1 *)((long)param_1 + 0x30a);
      *param_1 = (long)(pbVar15 + 1);
      *(undefined1 *)((long)param_1 + 0x30a) = 1;
      local_100 = FUN_00121148(param_1);
      *(undefined1 *)((long)param_1 + 0x30a) = uVar1;
      puVar3 = (undefined8 *)0x0;
      if (local_100 == 0) goto LAB_00128078;
      pbVar15 = (byte *)*param_1;
      pbVar11 = (byte *)param_1[1];
    }
    if ((pbVar15 != pbVar11) && (*pbVar15 == 0x45)) {
      local_110 = pbVar15 + 1;
      *param_1 = (long)local_110;
      pbVar15 = local_110;
      if ((pbVar11 == local_110) || (*local_110 - 0x3a < 0xfffffff6)) {
        lStack_108 = 0;
        local_110 = (byte *)0x0;
      }
      else {
        do {
          if (*pbVar15 - 0x3a < 0xfffffff6) {
            pbVar13 = pbVar15;
            goto LAB_00128028;
          }
          pbVar15 = pbVar15 + 1;
          *param_1 = (long)pbVar15;
        } while (pbVar15 != pbVar11);
        pbVar13 = pbVar11;
LAB_00128028:
        lStack_108 = (long)pbVar13 - (long)local_110;
      }
      if ((pbVar15 != pbVar11) && (*pbVar15 == 0x5f)) {
        *param_1 = (long)(pbVar15 + 1);
        puVar3 = (undefined8 *)
                 FUN_001297c4(param_1,local_e0,&local_e8,local_f8,&local_100,&local_110);
        goto LAB_00128078;
      }
    }
  }
  puVar3 = (undefined8 *)0x0;
LAB_00128078:
  if (uStack_c8 <= (ulong)(local_d0[0x54] - local_d0[0x53] >> 3)) {
    local_d0[0x54] = local_d0[0x53] + uStack_c8 * 8;
    if (local_c0 != &local_a8) {
      free(local_c0);
    }
    param_1[0x62] = lVar12;
    return puVar3;
  }
  FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0xac7,&UNK_0010a453);
LAB_001280f0:
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 001281fc  FUN_001281fc
 * undefined FUN_001281fc()
 * ------------------------------------------------------------ */

void FUN_001281fc(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  undefined8 uVar5;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  uVar3 = *param_2;
  plVar1[1] = lVar2 + 0x30;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f240;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x4c;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  uVar5 = param_3[1];
  uVar3 = *param_3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 001282a8  FUN_001282a8
 * undefined FUN_001282a8()
 * ------------------------------------------------------------ */

void FUN_001282a8(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  ulong uVar5;
  ulong uVar6;
  char *pcVar7;
  undefined8 uVar8;
  long lVar9;
  
  if (3 < *(ulong *)(param_1 + 0x18)) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    uVar6 = lVar3 + 1;
    *(int *)(param_2 + 4) = (int)param_2[4] + 1;
    if ((ulong)param_2[2] < uVar6) {
      uVar6 = param_2[2] * 2;
      if (uVar6 <= lVar3 + 0x3e1U) {
        uVar6 = lVar3 + 0x3e1U;
      }
      param_2[2] = uVar6;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
      uVar6 = lVar3 + 1;
    }
    param_2[1] = uVar6;
    *(undefined1 *)(lVar1 + lVar3) = 0x28;
    lVar1 = *(long *)(param_1 + 0x18);
    lVar3 = param_2[1];
    if (lVar1 != 0) {
      uVar8 = *(undefined8 *)(param_1 + 0x10);
      lVar2 = *param_2;
      if ((ulong)param_2[2] < (ulong)(lVar3 + lVar1)) {
        uVar4 = param_2[2] * 2;
        uVar6 = lVar3 + lVar1 + 0x3e0;
        if (uVar4 <= uVar6) {
          uVar4 = uVar6;
        }
        param_2[2] = uVar4;
        lVar2 = realloc();
        *param_2 = lVar2;
        if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        lVar3 = param_2[1];
      }
      memcpy(lVar2 + lVar3,uVar8,lVar1);
      lVar3 = param_2[1] + lVar1;
      param_2[1] = lVar3;
    }
    uVar6 = lVar3 + 1;
    lVar1 = *param_2;
    *(int *)(param_2 + 4) = (int)param_2[4] + -1;
    if ((ulong)param_2[2] < uVar6) {
      uVar6 = param_2[2] * 2;
      if (uVar6 <= lVar3 + 0x3e1U) {
        uVar6 = lVar3 + 0x3e1U;
      }
      param_2[2] = uVar6;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
      uVar6 = lVar3 + 1;
    }
    param_2[1] = uVar6;
    *(undefined1 *)(lVar1 + lVar3) = 0x29;
  }
  pcVar7 = *(char **)(param_1 + 0x20);
  if (*pcVar7 == 'n') {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    uVar6 = lVar3 + 1;
    if ((ulong)param_2[2] < uVar6) {
      uVar6 = param_2[2] * 2;
      if (uVar6 <= lVar3 + 0x3e1U) {
        uVar6 = lVar3 + 0x3e1U;
      }
      param_2[2] = uVar6;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
      uVar6 = lVar3 + 1;
    }
    param_2[1] = uVar6;
    *(undefined1 *)(lVar1 + lVar3) = 0x2d;
    lVar3 = *(long *)(param_1 + 0x28) + -1;
    if (lVar3 == 0) goto LAB_001284f4;
    lVar1 = param_2[1];
    lVar2 = *param_2;
    lVar9 = *(long *)(param_1 + 0x20);
    if ((ulong)param_2[2] < (ulong)(lVar1 + lVar3)) {
      uVar4 = param_2[2] * 2;
      uVar6 = lVar1 + lVar3 + 0x3e0;
      if (uVar4 <= uVar6) {
        uVar4 = uVar6;
      }
      param_2[2] = uVar4;
      lVar2 = realloc();
      *param_2 = lVar2;
      if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar1 = param_2[1];
    }
    memcpy(lVar2 + lVar1,lVar9 + 1,lVar3);
    lVar3 = param_2[1] + lVar3;
  }
  else {
    lVar3 = *(long *)(param_1 + 0x28);
    if (lVar3 == 0) goto LAB_001284f4;
    lVar1 = param_2[1];
    lVar2 = *param_2;
    if ((ulong)param_2[2] < (ulong)(lVar1 + lVar3)) {
      uVar4 = param_2[2] * 2;
      uVar6 = lVar1 + lVar3 + 0x3e0;
      if (uVar4 <= uVar6) {
        uVar4 = uVar6;
      }
      param_2[2] = uVar4;
      lVar2 = realloc();
      *param_2 = lVar2;
      if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar1 = param_2[1];
    }
    memcpy(lVar2 + lVar1,pcVar7,lVar3);
    lVar3 = param_2[1] + lVar3;
  }
  param_2[1] = lVar3;
LAB_001284f4:
  uVar6 = *(ulong *)(param_1 + 0x18);
  if ((uVar6 < 4) && (uVar6 != 0)) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    uVar8 = *(undefined8 *)(param_1 + 0x10);
    if ((ulong)param_2[2] < lVar3 + uVar6) {
      uVar5 = param_2[2] * 2;
      uVar4 = lVar3 + uVar6 + 0x3e0;
      if (uVar5 <= uVar4) {
        uVar5 = uVar4;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    memcpy(lVar1 + lVar3,uVar8,uVar6);
    param_2[1] = param_2[1] + uVar6;
  }
  return;
}



/* ------------------------------------------------------------
 * 00128e78  FUN_00128e78
 * undefined FUN_00128e78()
 * ------------------------------------------------------------ */

undefined8 * FUN_00128e78(long *param_1,long *param_2)

{
  short *psVar1;
  int iVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  long *plVar5;
  long lVar6;
  long lVar7;
  ushort uVar8;
  long lVar9;
  char *pcVar10;
  undefined1 uVar11;
  char *pcVar12;
  long lVar13;
  long lVar14;
  long *plVar15;
  undefined1 auVar16 [16];
  long *local_c8;
  ulong uStack_c0;
  undefined8 *local_b8;
  undefined8 *puStack_b0;
  long local_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  
  psVar1 = (short *)*param_1;
  if ((ulong)(param_1[1] - (long)psVar1) < 2) {
LAB_00128eac:
    puVar3 = (undefined8 *)0x0;
  }
  else {
    if (*psVar1 == 0x7954) {
      lVar14 = param_1[99];
      plVar15 = (long *)param_1[0x266];
      *param_1 = (long)(psVar1 + 1);
      *(int *)(param_1 + 99) = (int)lVar14 + 1;
      lVar9 = plVar15[1];
      plVar5 = plVar15;
      if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) goto LAB_00129754;
        lVar9 = 0;
        *plVar5 = (long)plVar15;
        plVar5[1] = 0;
        param_1[0x266] = (long)plVar5;
      }
      plVar5[1] = lVar9 + 0x20;
      puVar4 = (undefined8 *)((long)plVar5 + lVar9 + 0x10);
      *puVar4 = &UNK_0013ee80;
      *(undefined4 *)((long)plVar5 + lVar9 + 0x1c) = 0;
      *(int *)((long)plVar5 + lVar9 + 0x20) = (int)lVar14;
      *(undefined1 *)((long)plVar5 + lVar9 + 0x18) = 0x21;
      *(ushort *)((long)plVar5 + lVar9 + 0x19) =
           *(ushort *)((long)plVar5 + lVar9 + 0x19) & 0xf000 | 0x540;
      if (param_2 != (long *)0x0) {
        plVar5 = (long *)param_2[1];
        if (plVar5 == (long *)param_2[2]) {
          plVar15 = (long *)*param_2;
          lVar14 = (long)plVar5 - (long)plVar15;
          if (plVar15 == param_2 + 3) {
            lVar9 = malloc(lVar14 * 2);
            if (lVar9 == 0) {
LAB_00129780:
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar5 != plVar15) {
              memmove(lVar9,plVar15,lVar14);
            }
            *param_2 = lVar9;
          }
          else {
            lVar9 = realloc(plVar15);
            *param_2 = lVar9;
            if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar5 = (long *)(lVar9 + lVar14);
          param_2[2] = lVar9 + (lVar14 >> 2) * 8;
        }
        *plVar5 = (long)puVar4;
        param_2[1] = (long)(plVar5 + 1);
      }
      plVar15 = (long *)param_1[0x266];
      lVar14 = plVar15[1];
      plVar5 = plVar15;
      if (lVar14 - 0xfd0U < 0xfffffffffffff00f || lVar14 == -0x21) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) {
LAB_00129754:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar14 = 0;
        *plVar5 = (long)plVar15;
        plVar5[1] = 0;
        param_1[0x266] = (long)plVar5;
      }
      plVar5[1] = lVar14 + 0x20;
      puVar3 = (undefined8 *)((long)plVar5 + lVar14 + 0x10);
      *puVar3 = &UNK_0013eef8;
      uVar8 = *(ushort *)((long)plVar5 + lVar14 + 0x19);
      uVar11 = 0x23;
      *(undefined8 **)((long)plVar5 + lVar14 + 0x20) = puVar4;
    }
    else {
      if (*psVar1 == 0x6b54) {
        uVar11 = *(undefined1 *)((long)param_1 + 0x30a);
        *param_1 = (long)(psVar1 + 1);
        *(undefined1 *)((long)param_1 + 0x30a) = 1;
        lVar14 = FUN_0011d624(param_1,0);
        if (lVar14 == 0) {
          *(undefined1 *)((long)param_1 + 0x30a) = uVar11;
          return (undefined8 *)0x0;
        }
        lVar9 = param_1[99];
        plVar15 = (long *)param_1[0x266];
        *(int *)(param_1 + 99) = (int)lVar9 + 1;
        lVar13 = plVar15[1];
        plVar5 = plVar15;
        if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
          plVar5 = (long *)malloc(0x1000);
          if (plVar5 == (long *)0x0) goto LAB_00129754;
          lVar13 = 0;
          *plVar5 = (long)plVar15;
          plVar5[1] = 0;
          param_1[0x266] = (long)plVar5;
        }
        plVar5[1] = lVar13 + 0x20;
        puVar4 = (undefined8 *)((long)plVar5 + lVar13 + 0x10);
        *puVar4 = &UNK_0013ee80;
        *(undefined4 *)((long)plVar5 + lVar13 + 0x1c) = 0;
        *(int *)((long)plVar5 + lVar13 + 0x20) = (int)lVar9;
        *(undefined1 *)((long)plVar5 + lVar13 + 0x18) = 0x21;
        *(ushort *)((long)plVar5 + lVar13 + 0x19) =
             *(ushort *)((long)plVar5 + lVar13 + 0x19) & 0xf000 | 0x540;
        if (param_2 != (long *)0x0) {
          plVar5 = (long *)param_2[1];
          if (plVar5 == (long *)param_2[2]) {
            plVar15 = (long *)*param_2;
            lVar9 = (long)plVar5 - (long)plVar15;
            if (plVar15 == param_2 + 3) {
              lVar13 = malloc(lVar9 * 2);
              if (lVar13 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar5 != param_2 + 3) {
                memmove(lVar13,plVar15,lVar9);
              }
              *param_2 = lVar13;
            }
            else {
              lVar13 = realloc(plVar15);
              *param_2 = lVar13;
              if (lVar13 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar5 = (long *)(lVar13 + lVar9);
            param_2[2] = lVar13 + (lVar9 >> 2) * 8;
          }
          *plVar5 = (long)puVar4;
          param_2[1] = (long)(plVar5 + 1);
        }
        plVar15 = (long *)param_1[0x266];
        lVar9 = plVar15[1];
        plVar5 = plVar15;
        if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
          plVar5 = (long *)malloc(0x1000);
          if (plVar5 == (long *)0x0) goto LAB_00129754;
          lVar9 = 0;
          *plVar5 = (long)plVar15;
          plVar5[1] = 0;
          param_1[0x266] = (long)plVar5;
        }
        plVar5[1] = lVar9 + 0x20;
        puVar3 = (undefined8 *)((long)plVar5 + lVar9 + 0x10);
        *puVar3 = &UNK_0013ef70;
        *(long *)((long)plVar5 + lVar9 + 0x20) = lVar14;
        *(undefined8 **)((long)plVar5 + lVar9 + 0x28) = puVar4;
        *(undefined1 *)((long)plVar5 + lVar9 + 0x18) = 0x24;
        *(ushort *)((long)plVar5 + lVar9 + 0x19) =
             *(ushort *)((long)plVar5 + lVar9 + 0x19) & 0xf000 | 0x500;
        *(undefined1 *)((long)param_1 + 0x30a) = uVar11;
        return puVar3;
      }
      if (*psVar1 != 0x6e54) {
        if (*psVar1 == 0x7454) {
          lVar14 = param_1[100];
          plVar15 = (long *)param_1[0x266];
          *param_1 = (long)(psVar1 + 1);
          *(int *)(param_1 + 100) = (int)lVar14 + 1;
          lVar9 = plVar15[1];
          plVar5 = plVar15;
          if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
            plVar5 = (long *)malloc(0x1000);
            if (plVar5 == (long *)0x0) goto LAB_00129754;
            lVar9 = 0;
            *plVar5 = (long)plVar15;
            plVar5[1] = 0;
            param_1[0x266] = (long)plVar5;
          }
          plVar5[1] = lVar9 + 0x20;
          puVar4 = (undefined8 *)((long)plVar5 + lVar9 + 0x10);
          *puVar4 = &UNK_0013ee80;
          *(undefined1 *)((long)plVar5 + lVar9 + 0x18) = 0x21;
          *(undefined4 *)((long)plVar5 + lVar9 + 0x1c) = 2;
          *(int *)((long)plVar5 + lVar9 + 0x20) = (int)lVar14;
          *(ushort *)((long)plVar5 + lVar9 + 0x19) =
               *(ushort *)((long)plVar5 + lVar9 + 0x19) & 0xf000 | 0x540;
          if (param_2 != (long *)0x0) {
            plVar5 = (long *)param_2[1];
            if (plVar5 == (long *)param_2[2]) {
              plVar15 = (long *)*param_2;
              lVar14 = (long)plVar5 - (long)plVar15;
              if (plVar15 == param_2 + 3) {
                lVar9 = malloc(lVar14 * 2);
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                if (plVar5 != param_2 + 3) {
                  memmove(lVar9,plVar15,lVar14);
                }
                *param_2 = lVar9;
              }
              else {
                lVar9 = realloc(plVar15);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
              }
              plVar5 = (long *)(lVar9 + lVar14);
              param_2[2] = lVar9 + (lVar14 >> 2) * 8;
            }
            *plVar5 = (long)puVar4;
            param_2[1] = (long)(plVar5 + 1);
          }
          plVar5 = (long *)param_1[0x54];
          plVar15 = (long *)param_1[0x53];
          local_a8 = (long)register0x00000008 + -0x60;
          lVar13 = (long)plVar5 - (long)plVar15;
          lVar14 = param_1[2];
          lVar9 = param_1[3];
          uStack_c0 = lVar13 >> 3;
          uStack_98 = 0;
          local_a0 = 0;
          uStack_88 = 0;
          uStack_90 = 0;
          uStack_78 = 0;
          local_80 = 0;
          uStack_68 = 0;
          uStack_70 = 0;
          local_c8 = param_1;
          local_b8 = &local_a0;
          puStack_b0 = &local_a0;
          if (plVar5 == (long *)param_1[0x55]) {
            if (plVar15 == param_1 + 0x56) {
              lVar6 = malloc(lVar13 * 2);
              if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar5 != plVar15) {
                memmove(lVar6,plVar15,lVar13);
              }
              param_1[0x53] = lVar6;
            }
            else {
              lVar6 = realloc(plVar15);
              param_1[0x53] = lVar6;
              if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar5 = (long *)(lVar6 + lVar13);
            param_1[0x55] = lVar6 + (lVar13 >> 2) * 8;
          }
          *plVar5 = (long)&local_b8;
          pcVar10 = (char *)*param_1;
          pcVar12 = (char *)param_1[1];
          param_1[0x54] = (long)(plVar5 + 1);
          do {
            if ((pcVar10 != pcVar12) && (*pcVar10 == 'E')) {
              lVar13 = 0;
              goto LAB_0012966c;
            }
            lVar13 = FUN_00128e78(param_1,&local_b8);
            puVar3 = (undefined8 *)0x0;
            if (lVar13 == 0) goto LAB_001296f4;
            plVar5 = (long *)param_1[3];
            if (plVar5 == (long *)param_1[4]) {
              plVar15 = (long *)param_1[2];
              lVar6 = (long)plVar5 - (long)plVar15;
              if (plVar15 == param_1 + 5) {
                lVar7 = malloc(lVar6 * 2);
                if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                if (plVar5 != param_1 + 5) {
                  memmove(lVar7,plVar15,lVar6);
                }
                param_1[2] = lVar7;
              }
              else {
                lVar7 = realloc(plVar15);
                param_1[2] = lVar7;
                if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
              }
              plVar5 = (long *)(lVar7 + lVar6);
              param_1[4] = lVar7 + (lVar6 >> 2) * 8;
            }
            *plVar5 = lVar13;
            pcVar10 = (char *)*param_1;
            pcVar12 = (char *)param_1[1];
            param_1[3] = (long)(plVar5 + 1);
          } while ((pcVar10 == pcVar12) || (*pcVar10 != 'Q'));
          uVar11 = *(undefined1 *)((long)param_1 + 0x30a);
          *param_1 = (long)(pcVar10 + 1);
          *(undefined1 *)((long)param_1 + 0x30a) = 1;
          lVar13 = FUN_00121148(param_1);
          *(undefined1 *)((long)param_1 + 0x30a) = uVar11;
          if ((lVar13 == 0) ||
             ((pcVar10 = (char *)*param_1, pcVar10 == (char *)param_1[1] || (*pcVar10 != 'E')))) {
            puVar3 = (undefined8 *)0x0;
          }
          else {
LAB_0012966c:
            *param_1 = (long)(pcVar10 + 1);
            auVar16 = FUN_0011e1f0(param_1,lVar9 - lVar14 >> 3);
            plVar15 = (long *)param_1[0x266];
            lVar14 = plVar15[1];
            plVar5 = plVar15;
            if (lVar14 - 0xfc0U < 0xfffffffffffff00f || lVar14 == -0x31) {
              plVar5 = (long *)malloc(0x1000);
              if (plVar5 == (long *)0x0) goto LAB_00129754;
              lVar14 = 0;
              *plVar5 = (long)plVar15;
              plVar5[1] = 0;
              param_1[0x266] = (long)plVar5;
            }
            plVar5[1] = lVar14 + 0x30;
            puVar3 = (undefined8 *)((long)plVar5 + lVar14 + 0x10);
            *puVar3 = &UNK_0013f060;
            *(undefined1 *)((long)plVar5 + lVar14 + 0x18) = 0x26;
            *(undefined8 **)((long)plVar5 + lVar14 + 0x20) = puVar4;
            *(undefined1 (*) [16])((long)plVar5 + lVar14 + 0x28) = auVar16;
            *(long *)((long)plVar5 + lVar14 + 0x38) = lVar13;
            *(ushort *)((long)plVar5 + lVar14 + 0x19) =
                 *(ushort *)((long)plVar5 + lVar14 + 0x19) & 0xf000 | 0x500;
          }
LAB_001296f4:
          if (uStack_c0 <= (ulong)(local_c8[0x54] - local_c8[0x53] >> 3)) {
            local_c8[0x54] = local_c8[0x53] + uStack_c0 * 8;
            if (local_b8 == &local_a0) {
              return puVar3;
            }
            free(local_b8);
            return puVar3;
          }
          FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0xac7,&UNK_0010a453);
          goto LAB_00129780;
        }
        if (*psVar1 == 0x7054) {
          *param_1 = (long)(psVar1 + 1);
          local_c8 = (long *)FUN_00128e78(param_1,param_2);
          if (local_c8 == (long *)0x0) {
            return (undefined8 *)0x0;
          }
          puVar4 = (undefined8 *)FUN_00129b20(param_1,&local_c8);
          return puVar4;
        }
        goto LAB_00128eac;
      }
      iVar2 = *(int *)((long)param_1 + 0x31c);
      plVar15 = (long *)param_1[0x266];
      *param_1 = (long)(psVar1 + 1);
      *(int *)((long)param_1 + 0x31c) = iVar2 + 1;
      lVar14 = plVar15[1];
      plVar5 = plVar15;
      if (lVar14 - 0xfd0U < 0xfffffffffffff00f || lVar14 == -0x21) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) goto LAB_00129754;
        lVar14 = 0;
        *plVar5 = (long)plVar15;
        plVar5[1] = 0;
        param_1[0x266] = (long)plVar5;
      }
      plVar5[1] = lVar14 + 0x20;
      puVar4 = (undefined8 *)((long)plVar5 + lVar14 + 0x10);
      *puVar4 = &UNK_0013ee80;
      *(undefined1 *)((long)plVar5 + lVar14 + 0x18) = 0x21;
      *(undefined4 *)((long)plVar5 + lVar14 + 0x1c) = 1;
      *(int *)((long)plVar5 + lVar14 + 0x20) = iVar2;
      *(ushort *)((long)plVar5 + lVar14 + 0x19) =
           *(ushort *)((long)plVar5 + lVar14 + 0x19) & 0xf000 | 0x540;
      if (param_2 != (long *)0x0) {
        plVar5 = (long *)param_2[1];
        if (plVar5 == (long *)param_2[2]) {
          plVar15 = (long *)*param_2;
          lVar14 = (long)plVar5 - (long)plVar15;
          if (plVar15 == param_2 + 3) {
            lVar9 = malloc(lVar14 * 2);
            if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar5 != param_2 + 3) {
              memmove(lVar9,plVar15,lVar14);
            }
            *param_2 = lVar9;
          }
          else {
            lVar9 = realloc(plVar15);
            *param_2 = lVar9;
            if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar5 = (long *)(lVar9 + lVar14);
          param_2[2] = lVar9 + (lVar14 >> 2) * 8;
        }
        *plVar5 = (long)puVar4;
        param_2[1] = (long)(plVar5 + 1);
      }
      lVar14 = FUN_0011bcac(param_1);
      if (lVar14 == 0) {
        return (undefined8 *)0x0;
      }
      plVar15 = (long *)param_1[0x266];
      lVar9 = plVar15[1];
      plVar5 = plVar15;
      if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) goto LAB_00129754;
        lVar9 = 0;
        *plVar5 = (long)plVar15;
        plVar5[1] = 0;
        param_1[0x266] = (long)plVar5;
      }
      plVar5[1] = lVar9 + 0x20;
      puVar3 = (undefined8 *)((long)plVar5 + lVar9 + 0x10);
      *puVar3 = &UNK_0013efe8;
      uVar8 = *(ushort *)((long)plVar5 + lVar9 + 0x19);
      uVar11 = 0x25;
      *(undefined8 **)((long)plVar5 + lVar9 + 0x20) = puVar4;
      *(long *)((long)plVar5 + lVar9 + 0x28) = lVar14;
    }
    *(undefined1 *)(puVar3 + 1) = uVar11;
    *(ushort *)((long)puVar3 + 9) = uVar8 & 0xf000 | 0x500;
  }
  return puVar3;
}



/* ------------------------------------------------------------
 * 001297c4  FUN_001297c4
 * undefined FUN_001297c4()
 * ------------------------------------------------------------ */

void FUN_001297c4(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 undefined8 *param_5,undefined8 *param_6)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  long *plVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar5[1];
  plVar1 = plVar5;
  if (lVar2 - 4000U < 0xfffffffffffff00f || lVar2 == -0x51) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  uVar3 = *param_3;
  plVar1[1] = lVar2 + 0x50;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f150;
  uVar4 = *param_5;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x34;
  uVar7 = param_2[1];
  uVar6 = *param_2;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x30) = uVar3;
  uVar8 = param_4[1];
  uVar3 = *param_4;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x48) = uVar4;
  uVar9 = param_6[1];
  uVar4 = *param_6;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar7;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar6;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x40) = uVar8;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x38) = uVar3;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x58) = uVar9;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x50) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 001298a4  FUN_001298a4
 * undefined FUN_001298a4()
 * ------------------------------------------------------------ */

void FUN_001298a4(long *param_1)

{
  long lVar1;
  long *plVar2;
  
  lVar1 = *param_1;
  if ((ulong)(*(long *)(lVar1 + 0x2a0) - *(long *)(lVar1 + 0x298) >> 3) < (ulong)param_1[1]) {
    FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0xac7,&UNK_0010a453);
                    /* WARNING: Subroutine does not return */
    FUN_00117e94();
  }
  plVar2 = (long *)param_1[2];
  *(long *)(lVar1 + 0x2a0) = *(long *)(lVar1 + 0x298) + param_1[1] * 8;
  if (plVar2 == param_1 + 5) {
    return;
  }
  free(plVar2);
  return;
}



/* ------------------------------------------------------------
 * 001298a8  FUN_001298a8
 * undefined FUN_001298a8()
 * ------------------------------------------------------------ */

void FUN_001298a8(long *param_1)

{
  long lVar1;
  long *plVar2;
  
  lVar1 = *param_1;
  if ((ulong)(*(long *)(lVar1 + 0x2a0) - *(long *)(lVar1 + 0x298) >> 3) < (ulong)param_1[1]) {
    FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0xac7,&UNK_0010a453);
                    /* WARNING: Subroutine does not return */
    FUN_00117e94();
  }
  plVar2 = (long *)param_1[2];
  *(long *)(lVar1 + 0x2a0) = *(long *)(lVar1 + 0x298) + param_1[1] * 8;
  if (plVar2 == param_1 + 5) {
    return;
  }
  free(plVar2);
  return;
}



/* ------------------------------------------------------------
 * 00129920  FUN_00129920
 * undefined FUN_00129920()
 * ------------------------------------------------------------ */

undefined8 * FUN_00129920(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  undefined8 *puVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar1 = plVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar3 + 0x20;
  uVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)plVar1 + lVar3 + 0x10);
  *puVar4 = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar3 + 0x18) = 8;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x20) = param_2;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x28) = uVar2;
  *(ushort *)((long)plVar1 + lVar3 + 0x19) =
       *(ushort *)((long)plVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* ------------------------------------------------------------
 * 00129b20  FUN_00129b20
 * undefined FUN_00129b20()
 * ------------------------------------------------------------ */

void FUN_00129b20(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar4[1];
  plVar1 = plVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar4;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f0d8;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x27;
  uVar3 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x500;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 0012ac38  FUN_0012ac38
 * undefined FUN_0012ac38()
 * ------------------------------------------------------------ */

void FUN_0012ac38(long param_1,undefined8 *param_2)

{
  long *plVar1;
  long lVar2;
  long *plVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  plVar3 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar3[1];
  plVar1 = plVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar3;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013f2b8;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x43;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 0012acd8  FUN_0012acd8
 * undefined FUN_0012acd8()
 * ------------------------------------------------------------ */

void FUN_0012acd8(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  long lVar4;
  ulong uVar5;
  undefined8 uVar6;
  
  lVar4 = param_2[1];
  lVar2 = *param_2;
  if ((ulong)param_2[2] < lVar4 + 2U) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar4 + 0x3e2U) {
      uVar5 = lVar4 + 0x3e2U;
    }
    param_2[2] = uVar5;
    lVar2 = realloc(lVar2);
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
  }
  *(undefined2 *)(lVar2 + lVar4) = 0x7066;
  lVar4 = param_2[1] + 2;
  param_2[1] = lVar4;
  lVar2 = *(long *)(param_1 + 0x18);
  if (lVar2 != 0) {
    uVar6 = *(undefined8 *)(param_1 + 0x10);
    lVar1 = *param_2;
    if ((ulong)param_2[2] < (ulong)(lVar4 + lVar2)) {
      uVar3 = param_2[2] * 2;
      uVar5 = lVar4 + lVar2 + 0x3e0;
      if (uVar3 <= uVar5) {
        uVar3 = uVar5;
      }
      param_2[2] = uVar3;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    memcpy(lVar1 + lVar4,uVar6,lVar2);
    param_2[1] = param_2[1] + lVar2;
  }
  return;
}



/* ------------------------------------------------------------
 * 0012cc80  FUN_0012cc80
 * undefined FUN_0012cc80()
 * ------------------------------------------------------------ */

void FUN_0012cc80(long param_1)

{
  FUN_00126514(param_1 + 0x10);
  return;
}



/* ------------------------------------------------------------
 * 0012cc8c  FUN_0012cc8c
 * undefined FUN_0012cc8c()
 * ------------------------------------------------------------ */

void FUN_0012cc8c(undefined8 param_1)

{
  free(param_1,0x20);
  return;
}



/* ------------------------------------------------------------
 * 0012cc98  FUN_0012cc98
 * undefined FUN_0012cc98()
 * ------------------------------------------------------------ */

void FUN_0012cc98(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  long *plVar4;
  
  lVar2 = param_2[1];
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar2 + 6U) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e6U) {
      uVar3 = lVar2 + 0x3e6U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc(lVar1);
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
  }
  *(undefined2 *)((undefined4 *)(lVar1 + lVar2) + 1) = 0x2077;
  *(undefined4 *)(lVar1 + lVar2) = 0x6f726874;
  plVar4 = *(long **)(param_1 + 0x10);
  lVar2 = *plVar4;
  param_2[1] = param_2[1] + 6;
  (**(code **)(lVar2 + 0x20))(plVar4,param_2);
  if ((*(ushort *)((long)plVar4 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0012cd68. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar4 + 0x28))(plVar4,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0012cd7c  FUN_0012cd7c
 * undefined FUN_0012cd7c()
 * ------------------------------------------------------------ */

void FUN_0012cd7c(long *param_1)

{
  char cVar1;
  long lVar2;
  long lVar3;
  long lVar4;
  long *plVar5;
  long *plVar6;
  
  if ((char *)param_1[1] == (char *)*param_1) {
LAB_0012ce04:
    FUN_00120464();
    return;
  }
  cVar1 = *(char *)*param_1;
  if (cVar1 == 'D') {
    lVar2 = FUN_00120334();
    if (lVar2 == 0) {
      return;
    }
    plVar6 = (long *)param_1[0x26];
    if (plVar6 != (long *)param_1[0x27]) goto LAB_0012ceb0;
    plVar5 = (long *)param_1[0x25];
    lVar4 = (long)plVar6 - (long)plVar5;
    if (plVar5 == param_1 + 0x28) {
      lVar3 = malloc(lVar4 * 2);
      if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar6 != plVar5) {
LAB_0012ce80:
        memmove(lVar3,plVar5,lVar4);
      }
LAB_0012ce94:
      param_1[0x25] = lVar3;
    }
    else {
      lVar3 = realloc(plVar5);
      param_1[0x25] = lVar3;
      if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
  }
  else {
    if (cVar1 != 'T') goto LAB_0012ce04;
    lVar2 = FUN_0011ff6c();
    if (lVar2 == 0) {
      return;
    }
    plVar6 = (long *)param_1[0x26];
    if (plVar6 != (long *)param_1[0x27]) goto LAB_0012ceb0;
    plVar5 = (long *)param_1[0x25];
    lVar4 = (long)plVar6 - (long)plVar5;
    if (plVar5 == param_1 + 0x28) {
      lVar3 = malloc(lVar4 * 2);
      if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar6 != param_1 + 0x28) goto LAB_0012ce80;
      goto LAB_0012ce94;
    }
    lVar3 = realloc(plVar5);
    param_1[0x25] = lVar3;
    if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
  }
  plVar6 = (long *)(lVar3 + lVar4);
  param_1[0x27] = lVar3 + (lVar4 >> 2) * 8;
LAB_0012ceb0:
  *plVar6 = lVar2;
  param_1[0x26] = (long)(plVar6 + 1);
  return;
}



/* ------------------------------------------------------------
 * 0012cef0  FUN_0012cef0
 * undefined FUN_0012cef0()
 * ------------------------------------------------------------ */

undefined8 * FUN_0012cef0(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  undefined8 *puVar3;
  long lVar4;
  long *plVar5;
  long lVar6;
  undefined8 *puVar7;
  long *plVar8;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if (pbVar2 == pbVar1) {
LAB_0012cf54:
    puVar3 = (undefined8 *)FUN_0012d2a4(param_1,0);
  }
  else {
    if (*pbVar1 - 0x3a < 0xfffffff6) {
      if (1 < (ulong)((long)pbVar2 - (long)pbVar1)) {
        if (*(short *)pbVar1 == 0x6e64) {
          pbVar1 = pbVar1 + 2;
          *param_1 = (long)pbVar1;
          if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
            puVar3 = (undefined8 *)FUN_0012cd7c(param_1);
            if (puVar3 == (undefined8 *)0x0) {
              return (undefined8 *)0x0;
            }
          }
          else {
            puVar7 = (undefined8 *)FUN_0011f320(param_1);
            if (puVar7 == (undefined8 *)0x0) {
              return (undefined8 *)0x0;
            }
            puVar3 = puVar7;
            if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
              lVar4 = FUN_0011f9f8(param_1,0);
              if (lVar4 == 0) {
                return (undefined8 *)0x0;
              }
              plVar8 = (long *)param_1[0x266];
              lVar6 = plVar8[1];
              plVar5 = plVar8;
              if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
                plVar5 = (long *)malloc(0x1000);
                if (plVar5 == (long *)0x0) goto LAB_0012d17c;
                lVar6 = 0;
                *plVar5 = (long)plVar8;
                plVar5[1] = 0;
                param_1[0x266] = (long)plVar5;
              }
              plVar5[1] = lVar6 + 0x20;
              puVar3 = (undefined8 *)((long)plVar5 + lVar6 + 0x10);
              *puVar3 = &UNK_00140140;
              *(undefined8 **)((long)plVar5 + lVar6 + 0x20) = puVar7;
              *(long *)((long)plVar5 + lVar6 + 0x28) = lVar4;
              *(undefined1 *)((long)plVar5 + lVar6 + 0x18) = 0x2d;
              *(ushort *)((long)plVar5 + lVar6 + 0x19) =
                   *(ushort *)((long)plVar5 + lVar6 + 0x19) & 0xf000 | 0x540;
            }
          }
          plVar8 = (long *)param_1[0x266];
          lVar4 = plVar8[1];
          plVar5 = plVar8;
          if (0xfffffffffffff00e < lVar4 - 0xfd0U && lVar4 != -0x21) {
LAB_0012d080:
            plVar5[1] = lVar4 + 0x20;
            puVar7 = (undefined8 *)((long)plVar5 + lVar4 + 0x10);
            *puVar7 = &UNK_0013fa38;
            *(undefined8 **)((long)plVar5 + lVar4 + 0x20) = puVar3;
            *(undefined1 *)((long)plVar5 + lVar4 + 0x18) = 0x32;
            *(ushort *)((long)plVar5 + lVar4 + 0x19) =
                 *(ushort *)((long)plVar5 + lVar4 + 0x19) & 0xf000 | 0x540;
            return puVar7;
          }
          plVar5 = (long *)malloc(0x1000);
          if (plVar5 != (long *)0x0) {
            lVar4 = 0;
            *plVar5 = (long)plVar8;
            plVar5[1] = 0;
            param_1[0x266] = (long)plVar5;
            goto LAB_0012d080;
          }
          goto LAB_0012d17c;
        }
        if (*(short *)pbVar1 == 0x6e6f) {
          *param_1 = (long)(pbVar1 + 2);
        }
      }
      goto LAB_0012cf54;
    }
    puVar3 = (undefined8 *)FUN_0011f320(param_1);
  }
  puVar7 = puVar3;
  if (((puVar3 != (undefined8 *)0x0) && ((char *)param_1[1] != (char *)*param_1)) &&
     (*(char *)*param_1 == 'I')) {
    lVar4 = FUN_0011f9f8(param_1,0);
    puVar7 = (undefined8 *)0x0;
    if (lVar4 != 0) {
      plVar8 = (long *)param_1[0x266];
      lVar6 = plVar8[1];
      plVar5 = plVar8;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        plVar5 = (long *)malloc(0x1000);
        if (plVar5 == (long *)0x0) {
LAB_0012d17c:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar6 = 0;
        *plVar5 = (long)plVar8;
        plVar5[1] = 0;
        param_1[0x266] = (long)plVar5;
      }
      plVar5[1] = lVar6 + 0x20;
      puVar7 = (undefined8 *)((long)plVar5 + lVar6 + 0x10);
      *puVar7 = &UNK_00140140;
      *(undefined8 **)((long)plVar5 + lVar6 + 0x20) = puVar3;
      *(long *)((long)plVar5 + lVar6 + 0x28) = lVar4;
      *(undefined1 *)((long)plVar5 + lVar6 + 0x18) = 0x2d;
      *(ushort *)((long)plVar5 + lVar6 + 0x19) =
           *(ushort *)((long)plVar5 + lVar6 + 0x19) & 0xf000 | 0x540;
    }
  }
  return puVar7;
}



/* ------------------------------------------------------------
 * 0012d180  FUN_0012d180
 * undefined FUN_0012d180()
 * ------------------------------------------------------------ */

void FUN_0012d180(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x10);
  (**(code **)(*plVar4 + 0x20))(plVar4);
  if ((*(ushort *)((long)plVar4 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar4 + 0x28))(plVar4,param_2);
  }
  lVar2 = param_2[1];
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar2 + 2U) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e2U) {
      uVar3 = lVar2 + 0x3e2U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
  }
  *(undefined2 *)(lVar1 + lVar2) = 0x3a3a;
  plVar4 = *(long **)(param_1 + 0x18);
  lVar2 = *plVar4;
  param_2[1] = param_2[1] + 2;
  (**(code **)(lVar2 + 0x20))(plVar4,param_2);
  if ((*(ushort *)((long)plVar4 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0012d27c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar4 + 0x28))(plVar4,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0012d2a4  FUN_0012d2a4
 * undefined FUN_0012d2a4()
 * ------------------------------------------------------------ */

undefined8 * FUN_0012d2a4(long *param_1,undefined1 *param_2)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  byte bVar4;
  undefined1 uVar5;
  long lVar6;
  long *plVar7;
  undefined8 *puVar8;
  undefined8 uVar9;
  undefined *puVar10;
  long lVar11;
  undefined1 uVar12;
  long lVar13;
  ulong uVar14;
  ulong uVar15;
  ulong uVar16;
  undefined8 uVar17;
  long *plVar18;
  
  pbVar2 = (byte *)*param_1;
  pbVar3 = (byte *)param_1[1];
  if (1 < (ulong)((long)pbVar3 - (long)pbVar2)) {
    bVar4 = *pbVar2;
    uVar14 = 0;
    uVar15 = 0x3e;
    do {
      uVar16 = uVar14 + uVar15 >> 1;
      if ((byte)(&UNK_0013e198)[uVar16 * 0x10] < bVar4) {
        uVar14 = uVar16 + 1;
      }
      else if ((&UNK_0013e198)[uVar16 * 0x10] == bVar4) {
        if ((byte)(&UNK_0013e199)[uVar16 * 0x10] < pbVar2[1]) {
          uVar14 = uVar16 + 1;
          uVar16 = uVar15;
        }
        uVar15 = uVar16;
      }
      else {
        uVar15 = uVar16;
      }
    } while (uVar15 != uVar14);
    lVar11 = uVar14 * 0x10;
    if (((&UNK_0013e198)[lVar11] == bVar4) && ((&UNK_0013e199)[lVar11] == pbVar2[1])) {
      bVar4 = (&UNK_0013e19a)[lVar11];
      *param_1 = (long)(pbVar2 + 2);
      if (bVar4 == 8) {
        uVar5 = *(undefined1 *)((long)param_1 + 0x309);
        lVar11 = param_1[0x61];
        *(undefined1 *)(param_1 + 0x61) = 0;
        uVar12 = uVar5;
        if (param_2 != (undefined1 *)0x0) {
          uVar12 = 1;
        }
        *(undefined1 *)((long)param_1 + 0x309) = uVar12;
        lVar6 = FUN_0011bcac();
        if (lVar6 == 0) {
          puVar8 = (undefined8 *)0x0;
        }
        else {
          if (param_2 != (undefined1 *)0x0) {
            *param_2 = 1;
          }
          plVar18 = (long *)param_1[0x266];
          lVar13 = plVar18[1];
          plVar7 = plVar18;
          if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
            plVar7 = (long *)malloc(0x1000);
            if (plVar7 == (long *)0x0) goto LAB_0012d608;
            lVar13 = 0;
            *plVar7 = (long)plVar18;
            plVar7[1] = 0;
            param_1[0x266] = (long)plVar7;
          }
          plVar7[1] = lVar13 + 0x20;
          puVar8 = (undefined8 *)((long)plVar7 + lVar13 + 0x10);
          *puVar8 = &UNK_0013fab0;
          *(long *)((long)plVar7 + lVar13 + 0x20) = lVar6;
          *(undefined1 *)((long)plVar7 + lVar13 + 0x18) = 4;
          *(ushort *)((long)plVar7 + lVar13 + 0x19) =
               *(ushort *)((long)plVar7 + lVar13 + 0x19) & 0xf000 | 0x540;
        }
        *(undefined1 *)((long)param_1 + 0x309) = uVar5;
        *(char *)(param_1 + 0x61) = (char)lVar11;
        return puVar8;
      }
      if (10 < bVar4) {
        return (undefined8 *)0x0;
      }
      if ((bVar4 == 4) && (((&UNK_0013e19b)[lVar11] & 1) == 0)) {
        return (undefined8 *)0x0;
      }
      uVar17 = *(undefined8 *)(&UNK_0013e1a0 + lVar11);
      uVar9 = strlen(uVar17);
      plVar18 = (long *)param_1[0x266];
      lVar11 = plVar18[1];
      plVar7 = plVar18;
      if (0xfffffffffffff00e < lVar11 - 0xfd0U && lVar11 != -0x21) {
LAB_0012d5b8:
        plVar7[1] = lVar11 + 0x20;
        puVar8 = (undefined8 *)((long)plVar7 + lVar11 + 0x10);
        *puVar8 = &UNK_0013e040;
        *(undefined8 *)((long)plVar7 + lVar11 + 0x20) = uVar17;
        *(undefined8 *)((long)plVar7 + lVar11 + 0x28) = uVar9;
        *(undefined1 *)((long)plVar7 + lVar11 + 0x18) = 8;
        *(ushort *)((long)plVar7 + lVar11 + 0x19) =
             *(ushort *)((long)plVar7 + lVar11 + 0x19) & 0xf000 | 0x540;
        return puVar8;
      }
      plVar7 = (long *)malloc(0x1000);
      if (plVar7 != (long *)0x0) {
        lVar11 = 0;
        *plVar7 = (long)plVar18;
        plVar7[1] = 0;
        param_1[0x266] = (long)plVar7;
        goto LAB_0012d5b8;
      }
      goto LAB_0012d608;
    }
    if (*(short *)pbVar2 == 0x696c) {
      *param_1 = (long)(pbVar2 + 2);
      lVar11 = FUN_0011f320();
      if (lVar11 == 0) {
        return (undefined8 *)0x0;
      }
      plVar18 = (long *)param_1[0x266];
      lVar6 = plVar18[1];
      plVar7 = plVar18;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        plVar7 = (long *)malloc(0x1000);
        if (plVar7 == (long *)0x0) goto LAB_0012d608;
        lVar6 = 0;
        *plVar7 = (long)plVar18;
        plVar7[1] = 0;
        param_1[0x266] = (long)plVar7;
      }
      lVar13 = (long)plVar7 + lVar6;
      puVar10 = &UNK_0013fb28;
      plVar7[1] = lVar6 + 0x20;
      uVar12 = 0x14;
      goto LAB_0012d518;
    }
  }
  if ((pbVar2 != pbVar3) && (*pbVar2 == 0x76)) {
    pbVar1 = pbVar2 + 1;
    *param_1 = (long)pbVar1;
    if ((pbVar3 != pbVar1) && (*pbVar1 - 0x30 < 10)) {
      *param_1 = (long)(pbVar2 + 2);
      lVar11 = FUN_0011f320();
      if (lVar11 == 0) {
        return (undefined8 *)0x0;
      }
      plVar18 = (long *)param_1[0x266];
      lVar6 = plVar18[1];
      plVar7 = plVar18;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        plVar7 = (long *)malloc(0x1000);
        if (plVar7 == (long *)0x0) {
LAB_0012d608:
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar6 = 0;
        *plVar7 = (long)plVar18;
        plVar7[1] = 0;
        param_1[0x266] = (long)plVar7;
      }
      lVar13 = (long)plVar7 + lVar6;
      puVar10 = &UNK_0013fab0;
      plVar7[1] = lVar6 + 0x20;
      uVar12 = 4;
LAB_0012d518:
      *(undefined8 *)(lVar13 + 0x10) = puVar10;
      *(undefined1 *)(lVar13 + 0x18) = uVar12;
      *(long *)(lVar13 + 0x20) = lVar11;
      *(ushort *)(lVar13 + 0x19) = *(ushort *)(lVar13 + 0x19) & 0xf000 | 0x540;
      return (undefined8 *)(lVar13 + 0x10);
    }
  }
  return (undefined8 *)0x0;
}



/* ------------------------------------------------------------
 * 0012d974  FUN_0012d974
 * undefined FUN_0012d974()
 * ------------------------------------------------------------ */

undefined8 * FUN_0012d974(long *param_1,undefined8 *param_2)

{
  ushort uVar1;
  undefined8 *puVar2;
  long *plVar3;
  char *pcVar4;
  long lVar5;
  long *plVar6;
  undefined1 auVar7 [16];
  
  pcVar4 = (char *)*param_1;
  puVar2 = param_2;
  if (pcVar4 != (char *)param_1[1]) {
    do {
      puVar2 = param_2;
      if (*pcVar4 != 'B') break;
      *param_1 = (long)(pcVar4 + 1);
      auVar7 = FUN_0012df8c(param_1);
      if (auVar7._8_8_ == 0) {
        return (undefined8 *)0x0;
      }
      plVar6 = (long *)param_1[0x266];
      lVar5 = plVar6[1];
      plVar3 = plVar6;
      if (lVar5 - 0xfc0U < 0xfffffffffffff00f || lVar5 == -0x31) {
        plVar3 = (long *)malloc(0x1000);
        if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          FUN_00119ab4();
        }
        lVar5 = 0;
        *plVar3 = (long)plVar6;
        plVar3[1] = 0;
        param_1[0x266] = (long)plVar3;
      }
      plVar3[1] = lVar5 + 0x30;
      uVar1 = *(ushort *)((long)param_2 + 9);
      puVar2 = (undefined8 *)((long)plVar3 + lVar5 + 0x10);
      *puVar2 = &UNK_0013fd08;
      *(long *)((long)plVar3 + lVar5 + 0x28) = auVar7._0_8_;
      *(undefined8 **)((long)plVar3 + lVar5 + 0x20) = param_2;
      *(undefined1 *)((long)plVar3 + lVar5 + 0x18) = 9;
      *(long *)((long)plVar3 + lVar5 + 0x30) = auVar7._8_8_;
      *(ushort *)((long)plVar3 + lVar5 + 0x19) =
           *(ushort *)((long)plVar3 + lVar5 + 0x19) & 0xf000 | uVar1 & 0xfc0;
      pcVar4 = (char *)*param_1;
      param_2 = puVar2;
    } while (pcVar4 != (char *)param_1[1]);
  }
  return puVar2;
}



/* ------------------------------------------------------------
 * 0012da84  FUN_0012da84
 * undefined FUN_0012da84()
 * ------------------------------------------------------------ */

void FUN_0012da84(long param_1,long *param_2)

{
  uint uVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  long lVar5;
  ulong uVar6;
  int *piVar7;
  
  lVar5 = param_2[1];
  lVar3 = *param_2;
  if ((ulong)param_2[2] < lVar5 + 5U) {
    uVar6 = param_2[2] * 2;
    if (uVar6 <= lVar5 + 0x3e5U) {
      uVar6 = lVar5 + 0x3e5U;
    }
    param_2[2] = uVar6;
    lVar3 = realloc(lVar3);
    *param_2 = lVar3;
    if (lVar3 == 0) goto LAB_0012dc30;
    lVar5 = param_2[1];
  }
  *(undefined1 *)((undefined4 *)(lVar3 + lVar5) + 1) = 0x3a;
  *(undefined4 *)(lVar3 + lVar5) = 0x3a647473;
  uVar1 = *(uint *)(param_1 + 0xc);
  lVar5 = param_2[1] + 5;
  param_2[1] = lVar5;
  if ((int)uVar1 < 3) {
    if (1 < uVar1 - 1) {
      piVar7 = (int *)&UNK_0010b158;
      lVar3 = 9;
      goto LAB_0012dba8;
    }
    piVar7 = (int *)&UNK_0010b33e;
    if (uVar1 < 2) {
      lVar3 = 0xc;
      goto LAB_0012dba8;
    }
    lVar3 = 6;
  }
  else {
    if (uVar1 == 3) {
      piVar7 = (int *)&UNK_0010b6c4;
    }
    else {
      if (uVar1 == 5) {
        piVar7 = (int *)&UNK_0010b1e6;
        lVar3 = 8;
        goto LAB_0012db84;
      }
      piVar7 = (int *)&UNK_0010b59b;
    }
    lVar3 = 7;
  }
LAB_0012db84:
  if (*piVar7 != 0x69736162 || (short)piVar7[1] != 0x5f63) {
    FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0x6be,&UNK_0010a453);
LAB_0012dc30:
                    /* WARNING: Subroutine does not return */
    abort();
  }
  piVar7 = (int *)((long)piVar7 + 6);
LAB_0012dba8:
  lVar2 = *param_2;
  if ((ulong)param_2[2] < (ulong)(lVar5 + lVar3)) {
    uVar4 = param_2[2] * 2;
    uVar6 = lVar5 + lVar3 + 0x3e0;
    if (uVar4 <= uVar6) {
      uVar4 = uVar6;
    }
    param_2[2] = uVar4;
    lVar2 = realloc();
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar5 = param_2[1];
  }
  memcpy(lVar2 + lVar5,piVar7,lVar3);
  param_2[1] = param_2[1] + lVar3;
  return;
}



/* ------------------------------------------------------------
 * 0012dce8  FUN_0012dce8
 * undefined FUN_0012dce8()
 * ------------------------------------------------------------ */

void FUN_0012dce8(void)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0x6be,&UNK_0010a453);
  free(uVar1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 0012dd1c  FUN_0012dd1c
 * undefined FUN_0012dd1c()
 * ------------------------------------------------------------ */

void FUN_0012dd1c(long *param_1,long *param_2)

{
  undefined8 *puVar1;
  int iVar2;
  long lVar3;
  long lVar4;
  ulong uVar5;
  long lVar6;
  ulong uVar7;
  undefined1 auVar8 [16];
  
  lVar6 = param_2[1];
  lVar4 = *param_2;
  if ((ulong)param_2[2] < lVar6 + 5U) {
    uVar7 = param_2[2] * 2;
    if (uVar7 <= lVar6 + 0x3e5U) {
      uVar7 = lVar6 + 0x3e5U;
    }
    param_2[2] = uVar7;
    lVar4 = realloc(lVar4);
    *param_2 = lVar4;
    if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar6 = param_2[1];
  }
  *(undefined1 *)((undefined4 *)(lVar4 + lVar6) + 1) = 0x3a;
  *(undefined4 *)(lVar4 + lVar6) = 0x3a647473;
  lVar6 = *param_1;
  param_2[1] = param_2[1] + 5;
  auVar8 = (**(code **)(lVar6 + 0x38))(param_1);
  lVar6 = auVar8._8_8_;
  if (lVar6 != 0) {
    lVar4 = param_2[1];
    lVar3 = *param_2;
    if ((ulong)param_2[2] < (ulong)(lVar4 + lVar6)) {
      uVar5 = param_2[2] * 2;
      uVar7 = lVar4 + lVar6 + 0x3e0;
      if (uVar5 <= uVar7) {
        uVar5 = uVar7;
      }
      param_2[2] = uVar5;
      lVar3 = realloc();
      *param_2 = lVar3;
      if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    memcpy(lVar3 + lVar4,auVar8._0_8_,lVar6);
    param_2[1] = param_2[1] + lVar6;
  }
  if (1 < *(uint *)((long)param_1 + 0xc)) {
    lVar6 = param_2[1];
    lVar4 = *param_2;
    if ((ulong)param_2[2] < lVar6 + 0x1dU) {
      uVar7 = param_2[2] * 2;
      if (uVar7 <= lVar6 + 0x3fdU) {
        uVar7 = lVar6 + 0x3fdU;
      }
      param_2[2] = uVar7;
      lVar4 = realloc();
      *param_2 = lVar4;
      if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
    }
    puVar1 = (undefined8 *)(lVar4 + lVar6);
    puVar1[1] = 0x726168633a3a6474;
    *puVar1 = 0x73202c726168633c;
    *(undefined8 *)((long)puVar1 + 0x15) = 0x3e726168633c7374;
    *(undefined8 *)((long)puVar1 + 0xd) = 0x696172745f726168;
    lVar4 = param_2[1];
    iVar2 = *(int *)((long)param_1 + 0xc);
    lVar6 = lVar4 + 0x1d;
    param_2[1] = lVar6;
    if (iVar2 == 2) {
      lVar3 = *param_2;
      if ((ulong)param_2[2] < lVar4 + 0x33U) {
        uVar7 = param_2[2] * 2;
        if (uVar7 <= lVar4 + 0x413U) {
          uVar7 = lVar4 + 0x413U;
        }
        param_2[2] = uVar7;
        lVar3 = realloc();
        *param_2 = lVar3;
        if (lVar3 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        lVar6 = param_2[1];
      }
      puVar1 = (undefined8 *)(lVar3 + lVar6);
      puVar1[1] = 0x726f7461636f6c6c;
      *puVar1 = 0x613a3a647473202c;
      *(undefined8 *)((long)puVar1 + 0xe) = 0x3e726168633c726f;
      lVar6 = param_2[1] + 0x16;
      param_2[1] = lVar6;
    }
    lVar4 = *param_2;
    if ((ulong)param_2[2] < lVar6 + 1U) {
      uVar7 = param_2[2] * 2;
      if (uVar7 <= lVar6 + 0x3e1U) {
        uVar7 = lVar6 + 0x3e1U;
      }
      param_2[2] = uVar7;
      lVar4 = realloc();
      *param_2 = lVar4;
      if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
    }
    *(undefined1 *)(lVar4 + lVar6) = 0x3e;
    param_2[1] = param_2[1] + 1;
  }
  return;
}



/* ------------------------------------------------------------
 * 0012df80  FUN_0012df80
 * undefined FUN_0012df80()
 * ------------------------------------------------------------ */

void FUN_0012df80(undefined8 param_1)

{
  free(param_1,0x10);
  return;
}



/* ------------------------------------------------------------
 * 0012df8c  FUN_0012df8c
 * undefined FUN_0012df8c()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_0012df8c(long *param_1)

{
  ulong uVar1;
  long lVar2;
  undefined1 auVar3 [16];
  ulong local_8;
  
  uVar1 = FUN_0011f4cc(param_1,&local_8);
  if ((uVar1 & 1) == 0) {
    lVar2 = *param_1;
    if (local_8 <= (ulong)(param_1[1] - lVar2)) {
      *param_1 = lVar2 + local_8;
      goto LAB_0012dfd4;
    }
  }
  lVar2 = 0;
  local_8 = 0;
LAB_0012dfd4:
  auVar3._8_8_ = local_8;
  auVar3._0_8_ = lVar2;
  return auVar3;
}



/* ------------------------------------------------------------
 * 0012dfe4  FUN_0012dfe4
 * undefined FUN_0012dfe4()
 * ------------------------------------------------------------ */

void FUN_0012dfe4(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  ulong uVar5;
  undefined8 uVar6;
  
  (**(code **)(**(long **)(param_1 + 0x10) + 0x20))();
  lVar3 = param_2[1];
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar3 + 5U) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar3 + 0x3e5U) {
      uVar5 = lVar3 + 0x3e5U;
    }
    param_2[2] = uVar5;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)((undefined4 *)(lVar1 + lVar3) + 1) = 0x3a;
  *(undefined4 *)(lVar1 + lVar3) = 0x6962615b;
  lVar3 = param_2[1] + 5;
  param_2[1] = lVar3;
  lVar1 = *(long *)(param_1 + 0x20);
  if (lVar1 != 0) {
    uVar6 = *(undefined8 *)(param_1 + 0x18);
    lVar2 = *param_2;
    if ((ulong)param_2[2] < (ulong)(lVar3 + lVar1)) {
      uVar4 = param_2[2] * 2;
      uVar5 = lVar3 + lVar1 + 0x3e0;
      if (uVar4 <= uVar5) {
        uVar4 = uVar5;
      }
      param_2[2] = uVar4;
      lVar2 = realloc();
      *param_2 = lVar2;
      if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    memcpy(lVar2 + lVar3,uVar6,lVar1);
    lVar3 = param_2[1] + lVar1;
    param_2[1] = lVar3;
  }
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar3 + 1U) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar3 + 0x3e1U) {
      uVar5 = lVar3 + 0x3e1U;
    }
    param_2[2] = uVar5;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)(lVar1 + lVar3) = 0x5d;
  param_2[1] = param_2[1] + 1;
  return;
}



/* ------------------------------------------------------------
 * 0012e248  FUN_0012e248
 * undefined FUN_0012e248()
 * ------------------------------------------------------------ */

void FUN_0012e248(long param_1,long *param_2)

{
  undefined8 *puVar1;
  undefined4 uVar2;
  long *plVar3;
  long lVar4;
  long lVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar4 = plVar6[1];
  plVar3 = plVar6;
  if (lVar4 - 0xfe0U < 0xfffffffffffff00f || lVar4 == -0x11) {
    plVar3 = (long *)malloc(0x1000);
    if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar4 = 0;
    *plVar3 = (long)plVar6;
    plVar3[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar3;
  }
  lVar5 = *param_2;
  plVar3[1] = lVar4 + 0x10;
  puVar1 = (undefined8 *)(lVar4 + 0x10 + (long)plVar3);
  *(undefined1 *)(puVar1 + 1) = 0x2f;
  *puVar1 = &UNK_0013fca8;
  uVar2 = *(undefined4 *)(lVar5 + 0xc);
  *(ushort *)((long)puVar1 + 9) = *(ushort *)((long)puVar1 + 9) & 0xf000 | 0x540;
  *(undefined4 *)((long)puVar1 + 0xc) = uVar2;
  return;
}



/* ------------------------------------------------------------
 * 0012e2ec  FUN_0012e2ec
 * undefined FUN_0012e2ec()
 * ------------------------------------------------------------ */

void FUN_0012e2ec(long param_1,undefined8 *param_2,undefined1 *param_3,undefined4 *param_4)

{
  undefined4 uVar1;
  undefined1 uVar2;
  long *plVar3;
  long lVar4;
  undefined8 uVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar4 = plVar6[1];
  plVar3 = plVar6;
  if (lVar4 - 0xfd0U < 0xfffffffffffff00f || lVar4 == -0x21) {
    plVar3 = (long *)malloc(0x1000);
    if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar4 = 0;
    *plVar3 = (long)plVar6;
    plVar3[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar3;
  }
  uVar5 = *param_2;
  plVar3[1] = lVar4 + 0x20;
  *(undefined **)((long)plVar3 + lVar4 + 0x10) = &UNK_0013fdf8;
  uVar2 = *param_3;
  *(undefined8 *)((long)plVar3 + lVar4 + 0x20) = uVar5;
  *(undefined1 *)((long)plVar3 + lVar4 + 0x18) = 0x31;
  uVar1 = *param_4;
  *(undefined1 *)((long)plVar3 + lVar4 + 0x28) = uVar2;
  *(ushort *)((long)plVar3 + lVar4 + 0x19) =
       *(ushort *)((long)plVar3 + lVar4 + 0x19) & 0xf000 | 0x540;
  *(undefined4 *)((long)plVar3 + lVar4 + 0x2c) = uVar1;
  return;
}



/* ------------------------------------------------------------
 * 0012e3ac  FUN_0012e3ac
 * undefined FUN_0012e3ac()
 * ------------------------------------------------------------ */

void FUN_0012e3ac(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  ulong uVar4;
  long lVar5;
  undefined1 auVar6 [16];
  
  if (*(char *)(param_1 + 0x18) == '\x01') {
    lVar5 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar5 + 1U) {
      uVar3 = param_2[2] * 2;
      if (uVar3 <= lVar5 + 0x3e1U) {
        uVar3 = lVar5 + 0x3e1U;
      }
      param_2[2] = uVar3;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    *(undefined1 *)(lVar1 + lVar5) = 0x7e;
    param_2[1] = param_2[1] + 1;
  }
  auVar6 = (**(code **)(**(long **)(param_1 + 0x10) + 0x38))();
  lVar5 = auVar6._8_8_;
  if (lVar5 != 0) {
    lVar1 = param_2[1];
    lVar2 = *param_2;
    if ((ulong)param_2[2] < (ulong)(lVar1 + lVar5)) {
      uVar4 = param_2[2] * 2;
      uVar3 = lVar1 + lVar5 + 0x3e0;
      if (uVar4 <= uVar3) {
        uVar4 = uVar3;
      }
      param_2[2] = uVar4;
      lVar2 = realloc();
      *param_2 = lVar2;
      if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar1 = param_2[1];
    }
    memcpy(lVar2 + lVar1,auVar6._0_8_,lVar5);
    param_2[1] = param_2[1] + lVar5;
  }
  return;
}



/* ------------------------------------------------------------
 * 0012e83c  FUN_0012e83c
 * undefined FUN_0012e83c()
 * ------------------------------------------------------------ */

byte * FUN_0012e83c(byte *param_1,byte *param_2)

{
  uint uVar1;
  byte *pbVar2;
  
  if (param_1 != param_2) {
    uVar1 = (uint)*param_1;
    pbVar2 = param_1;
    if (uVar1 == 0x5f) {
      if (param_1 + 1 != param_2) {
        uVar1 = (uint)param_1[1];
        if (0xfffffff5 < uVar1 - 0x3a) {
          return param_1 + 2;
        }
        if (uVar1 == 0x5f) {
          for (pbVar2 = param_1 + 2; pbVar2 != param_2; pbVar2 = pbVar2 + 1) {
            if (*pbVar2 - 0x3a < 0xfffffff6) {
              if (*pbVar2 == 0x5f) {
                param_1 = pbVar2 + 1;
              }
              return param_1;
            }
          }
        }
      }
    }
    else {
      while (0xfffffff5 < uVar1 - 0x3a) {
        pbVar2 = pbVar2 + 1;
        if (pbVar2 == param_2) {
          return param_2;
        }
        uVar1 = (uint)*pbVar2;
      }
    }
  }
  return param_1;
}



/* ------------------------------------------------------------
 * 0012e8ec  FUN_0012e8ec
 * undefined FUN_0012e8ec()
 * ------------------------------------------------------------ */

undefined8 * FUN_0012e8ec(long param_1,undefined8 param_2)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  undefined8 *puVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar1 = plVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar3 + 0x20;
  uVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)plVar1 + lVar3 + 0x10);
  *puVar4 = &UNK_0013e040;
  *(undefined1 *)((long)plVar1 + lVar3 + 0x18) = 8;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x20) = param_2;
  *(undefined8 *)((long)plVar1 + lVar3 + 0x28) = uVar2;
  *(ushort *)((long)plVar1 + lVar3 + 0x19) =
       *(ushort *)((long)plVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* ------------------------------------------------------------
 * 0012e998  FUN_0012e998
 * undefined FUN_0012e998()
 * ------------------------------------------------------------ */

void FUN_0012e998(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  long *plVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar2 = plVar5[1];
  plVar1 = plVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    plVar1 = (long *)malloc(0x1000);
    if (plVar1 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar2 = 0;
    *plVar1 = (long)plVar5;
    plVar1[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar1;
  }
  plVar1[1] = lVar2 + 0x20;
  *(undefined **)((long)plVar1 + lVar2 + 0x10) = &UNK_0013ffd8;
  *(undefined1 *)((long)plVar1 + lVar2 + 0x18) = 0x1a;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)plVar1 + lVar2 + 0x19) =
       *(ushort *)((long)plVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)plVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* ------------------------------------------------------------
 * 0012ea40  FUN_0012ea40
 * undefined FUN_0012ea40()
 * ------------------------------------------------------------ */

void FUN_0012ea40(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  long *plVar4;
  
  plVar4 = *(long **)(param_1 + 0x10);
  (**(code **)(*plVar4 + 0x20))(plVar4);
  if ((*(ushort *)((long)plVar4 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar4 + 0x28))(plVar4,param_2);
  }
  lVar2 = param_2[1];
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar2 + 2U) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e2U) {
      uVar3 = lVar2 + 0x3e2U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
  }
  *(undefined2 *)(lVar1 + lVar2) = 0x3a3a;
  plVar4 = *(long **)(param_1 + 0x18);
  lVar2 = *plVar4;
  param_2[1] = param_2[1] + 2;
  (**(code **)(lVar2 + 0x20))(plVar4,param_2);
  if ((*(ushort *)((long)plVar4 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0012eb3c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar4 + 0x28))(plVar4,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0012eb50  FUN_0012eb50
 * undefined FUN_0012eb50()
 * ------------------------------------------------------------ */

ulong FUN_0012eb50(long param_1,long param_2)

{
  ushort uVar1;
  undefined8 *puVar2;
  ulong uVar3;
  long lVar4;
  
  if (*(int *)(param_2 + 0x1c) == -1) {
    lVar4 = *(long *)(param_1 + 0x18);
    uVar3 = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(int *)(param_2 + 0x1c) = (int)lVar4;
    if (lVar4 == 0) {
      return 0;
    }
  }
  else {
    uVar3 = (ulong)*(uint *)(param_2 + 0x18);
    if (*(ulong *)(param_1 + 0x18) <= uVar3) {
      return 0;
    }
  }
  puVar2 = *(undefined8 **)(*(long *)(param_1 + 0x10) + uVar3 * 8);
  uVar1 = *(ushort *)((long)puVar2 + 9);
  if ((char)uVar1 < -0x40) {
                    /* WARNING: Could not recover jumptable at 0x0012eb90. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar3 = (**(code **)*puVar2)();
    return uVar3;
  }
  return (ulong)((uVar1 & 0xc0) == 0);
}



/* ------------------------------------------------------------
 * 0012ebbc  FUN_0012ebbc
 * undefined FUN_0012ebbc()
 * ------------------------------------------------------------ */

ulong FUN_0012ebbc(long param_1,long param_2)

{
  byte bVar1;
  long *plVar2;
  ulong uVar3;
  long lVar4;
  
  if (*(int *)(param_2 + 0x1c) == -1) {
    lVar4 = *(long *)(param_1 + 0x18);
    uVar3 = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(int *)(param_2 + 0x1c) = (int)lVar4;
    if (lVar4 == 0) {
      return 0;
    }
  }
  else {
    uVar3 = (ulong)*(uint *)(param_2 + 0x18);
    if (*(ulong *)(param_1 + 0x18) <= uVar3) {
      return 0;
    }
  }
  plVar2 = *(long **)(*(long *)(param_1 + 0x10) + uVar3 * 8);
  bVar1 = *(byte *)((long)plVar2 + 10);
  if ((bVar1 & 3) == 2) {
                    /* WARNING: Could not recover jumptable at 0x0012ebfc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar3 = (**(code **)(*plVar2 + 8))();
    return uVar3;
  }
  return (ulong)((bVar1 & 3) == 0);
}



/* ------------------------------------------------------------
 * 0012ec28  FUN_0012ec28
 * undefined FUN_0012ec28()
 * ------------------------------------------------------------ */

ulong FUN_0012ec28(long param_1,long param_2)

{
  ushort uVar1;
  long *plVar2;
  ulong uVar3;
  long lVar4;
  
  if (*(int *)(param_2 + 0x1c) == -1) {
    lVar4 = *(long *)(param_1 + 0x18);
    uVar3 = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(int *)(param_2 + 0x1c) = (int)lVar4;
    if (lVar4 == 0) {
      return 0;
    }
  }
  else {
    uVar3 = (ulong)*(uint *)(param_2 + 0x18);
    if (*(ulong *)(param_1 + 0x18) <= uVar3) {
      return 0;
    }
  }
  plVar2 = *(long **)(*(long *)(param_1 + 0x10) + uVar3 * 8);
  uVar1 = *(ushort *)((long)plVar2 + 9) >> 10 & 3;
  if (uVar1 == 2) {
                    /* WARNING: Could not recover jumptable at 0x0012ec68. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar3 = (**(code **)(*plVar2 + 0x10))();
    return uVar3;
  }
  return (ulong)(uVar1 == 0);
}



/* ------------------------------------------------------------
 * 0012ec94  FUN_0012ec94
 * undefined FUN_0012ec94()
 * ------------------------------------------------------------ */

void FUN_0012ec94(long param_1,long param_2)

{
  ulong uVar1;
  long lVar2;
  
  if (*(int *)(param_2 + 0x1c) == -1) {
    lVar2 = *(long *)(param_1 + 0x18);
    uVar1 = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(int *)(param_2 + 0x1c) = (int)lVar2;
    if (lVar2 == 0) {
      return;
    }
  }
  else {
    uVar1 = (ulong)*(uint *)(param_2 + 0x18);
    if (*(ulong *)(param_1 + 0x18) <= uVar1) {
      return;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x0012ecc4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(**(long **)(*(long *)(param_1 + 0x10) + uVar1 * 8) + 0x18))();
  return;
}



/* ------------------------------------------------------------
 * 0012ece0  FUN_0012ece0
 * undefined FUN_0012ece0()
 * ------------------------------------------------------------ */

void FUN_0012ece0(long param_1,long param_2)

{
  ulong uVar1;
  long lVar2;
  
  if (*(int *)(param_2 + 0x1c) == -1) {
    lVar2 = *(long *)(param_1 + 0x18);
    uVar1 = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(int *)(param_2 + 0x1c) = (int)lVar2;
    if (lVar2 == 0) {
      return;
    }
  }
  else {
    uVar1 = (ulong)*(uint *)(param_2 + 0x18);
    if (*(ulong *)(param_1 + 0x18) <= uVar1) {
      return;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x0012ed10. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(**(long **)(*(long *)(param_1 + 0x10) + uVar1 * 8) + 0x20))();
  return;
}



/* ------------------------------------------------------------
 * 0012ed2c  FUN_0012ed2c
 * undefined FUN_0012ed2c()
 * ------------------------------------------------------------ */

void FUN_0012ed2c(long param_1,long param_2)

{
  ulong uVar1;
  long lVar2;
  
  if (*(int *)(param_2 + 0x1c) == -1) {
    lVar2 = *(long *)(param_1 + 0x18);
    uVar1 = 0;
    *(undefined4 *)(param_2 + 0x18) = 0;
    *(int *)(param_2 + 0x1c) = (int)lVar2;
    if (lVar2 == 0) {
      return;
    }
  }
  else {
    uVar1 = (ulong)*(uint *)(param_2 + 0x18);
    if (*(ulong *)(param_1 + 0x18) <= uVar1) {
      return;
    }
  }
                    /* WARNING: Could not recover jumptable at 0x0012ed5c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(**(long **)(*(long *)(param_1 + 0x10) + uVar1 * 8) + 0x28))();
  return;
}



/* ------------------------------------------------------------
 * 0012ed78  FUN_0012ed78
 * undefined FUN_0012ed78()
 * ------------------------------------------------------------ */

void FUN_0012ed78(undefined8 param_1)

{
  free(param_1,0x20);
  return;
}



/* ------------------------------------------------------------
 * 0012ed84  FUN_0012ed84
 * undefined FUN_0012ed84()
 * ------------------------------------------------------------ */

void FUN_0012ed84(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  
  lVar3 = param_2[1];
  lVar2 = *param_2;
  lVar1 = param_2[4];
  *(undefined4 *)(param_2 + 4) = 0;
  if ((ulong)param_2[2] < lVar3 + 1U) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar3 + 0x3e1U) {
      uVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = uVar4;
    lVar2 = realloc();
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)(lVar2 + lVar3) = 0x3c;
  param_2[1] = param_2[1] + 1;
  FUN_00126514(param_1 + 0x10,param_2);
  lVar3 = param_2[1];
  lVar2 = *param_2;
  if ((ulong)param_2[2] < lVar3 + 1U) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar3 + 0x3e1U) {
      uVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = uVar4;
    lVar2 = realloc();
    *param_2 = lVar2;
    if (lVar2 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)(lVar2 + lVar3) = 0x3e;
  param_2[1] = param_2[1] + 1;
  *(int *)(param_2 + 4) = (int)lVar1;
  return;
}



/* ------------------------------------------------------------
 * 0012ef54  FUN_0012ef54
 * undefined FUN_0012ef54()
 * ------------------------------------------------------------ */

void FUN_0012ef54(long param_1)

{
  FUN_00126514(param_1 + 0x10);
  return;
}



/* ------------------------------------------------------------
 * 0012ef60  FUN_0012ef60
 * undefined FUN_0012ef60()
 * ------------------------------------------------------------ */

void FUN_0012ef60(undefined8 param_1)

{
  free(param_1,0x20);
  return;
}



/* ------------------------------------------------------------
 * 0012ef6c  FUN_0012ef6c
 * undefined FUN_0012ef6c()
 * ------------------------------------------------------------ */

void FUN_0012ef6c(long param_1,undefined8 param_2)

{
  long *plVar1;
  
  plVar1 = *(long **)(param_1 + 0x18);
  (**(code **)(*plVar1 + 0x20))(plVar1);
  if ((*(ushort *)((long)plVar1 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0012efd0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar1 + 0x28))(plVar1,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0012f1c0  FUN_0012f1c0
 * undefined FUN_0012f1c0()
 * ------------------------------------------------------------ */

undefined8 FUN_0012f1c0(void)

{
  return 1;
}



/* ------------------------------------------------------------
 * 0012f1cc  FUN_0012f1cc
 * undefined FUN_0012f1cc()
 * ------------------------------------------------------------ */

undefined8 FUN_0012f1cc(void)

{
  return 1;
}



/* ------------------------------------------------------------
 * 0012f1d8  FUN_0012f1d8
 * undefined FUN_0012f1d8()
 * ------------------------------------------------------------ */

void FUN_0012f1d8(long param_1,long *param_2)

{
  long *plVar1;
  undefined8 *puVar2;
  ulong uVar3;
  long lVar4;
  long lVar5;
  
  plVar1 = *(long **)(param_1 + 0x10);
  if (plVar1 != (long *)0x0) {
    (**(code **)(*plVar1 + 0x20))(plVar1,param_2);
    puVar2 = *(undefined8 **)(param_1 + 0x10);
    if ((char)*(ushort *)((long)puVar2 + 9) < -0x40) {
      uVar3 = (**(code **)*puVar2)(puVar2,param_2);
      if ((uVar3 & 1) != 0) goto LAB_0012f28c;
    }
    else if ((*(ushort *)((long)puVar2 + 9) & 0xff) < 0x40) goto LAB_0012f28c;
    lVar5 = param_2[1];
    lVar4 = *param_2;
    if ((ulong)param_2[2] < lVar5 + 1U) {
      uVar3 = param_2[2] * 2;
      if (uVar3 <= lVar5 + 0x3e1U) {
        uVar3 = lVar5 + 0x3e1U;
      }
      param_2[2] = uVar3;
      lVar4 = realloc();
      *param_2 = lVar4;
      if (lVar4 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    *(undefined1 *)(lVar4 + lVar5) = 0x20;
    param_2[1] = param_2[1] + 1;
  }
LAB_0012f28c:
  plVar1 = *(long **)(param_1 + 0x18);
  (**(code **)(*plVar1 + 0x20))(plVar1,param_2);
  if ((*(ushort *)((long)plVar1 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0012f2e0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar1 + 0x28))(plVar1,param_2);
  return;
}



/* ------------------------------------------------------------
 * 0012f2e8  FUN_0012f2e8
 * undefined FUN_0012f2e8()
 * ------------------------------------------------------------ */

void FUN_0012f2e8(long param_1,long *param_2)

{
  long lVar1;
  long *plVar2;
  uint uVar3;
  long lVar4;
  ulong uVar5;
  
  lVar4 = param_2[1];
  lVar1 = *param_2;
  uVar5 = lVar4 + 1;
  *(int *)(param_2 + 4) = (int)param_2[4] + 1;
  if ((ulong)param_2[2] < uVar5) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar4 + 0x3e1U) {
      uVar5 = lVar4 + 0x3e1U;
    }
    param_2[2] = uVar5;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
    uVar5 = lVar4 + 1;
  }
  param_2[1] = uVar5;
  *(undefined1 *)(lVar1 + lVar4) = 0x28;
  FUN_00126514(param_1 + 0x20,param_2);
  lVar4 = param_2[1];
  lVar1 = *param_2;
  uVar5 = lVar4 + 1;
  *(int *)(param_2 + 4) = (int)param_2[4] + -1;
  if ((ulong)param_2[2] < uVar5) {
    uVar5 = param_2[2] * 2;
    if (uVar5 <= lVar4 + 0x3e1U) {
      uVar5 = lVar4 + 0x3e1U;
    }
    param_2[2] = uVar5;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
    uVar5 = lVar4 + 1;
  }
  param_2[1] = uVar5;
  *(undefined1 *)(lVar1 + lVar4) = 0x29;
  plVar2 = *(long **)(param_1 + 0x10);
  if (plVar2 != (long *)0x0) {
    (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
  }
  uVar3 = *(uint *)(param_1 + 0x40);
  if ((uVar3 & 1) != 0) {
    lVar4 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 6U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3e6U) {
        uVar5 = lVar4 + 0x3e6U;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined2 *)((undefined4 *)(lVar1 + lVar4) + 1) = 0x7473;
    *(undefined4 *)(lVar1 + lVar4) = 0x6e6f6320;
    uVar3 = *(uint *)(param_1 + 0x40);
    param_2[1] = param_2[1] + 6;
  }
  if ((uVar3 >> 1 & 1) != 0) {
    lVar4 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 9U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3e9U) {
        uVar5 = lVar4 + 0x3e9U;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined1 *)((undefined8 *)(lVar1 + lVar4) + 1) = 0x65;
    *(undefined8 *)(lVar1 + lVar4) = 0x6c6974616c6f7620;
    uVar3 = *(uint *)(param_1 + 0x40);
    param_2[1] = param_2[1] + 9;
  }
  if ((uVar3 >> 2 & 1) != 0) {
    lVar4 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 9U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3e9U) {
        uVar5 = lVar4 + 0x3e9U;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined1 *)((undefined8 *)(lVar1 + lVar4) + 1) = 0x74;
    *(undefined8 *)(lVar1 + lVar4) = 0x6369727473657220;
    param_2[1] = param_2[1] + 9;
  }
  if (*(char *)(param_1 + 0x44) == '\x02') {
    lVar4 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 3U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3e3U) {
        uVar5 = lVar4 + 0x3e3U;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined1 *)((undefined2 *)(lVar1 + lVar4) + 1) = 0x26;
    *(undefined2 *)(lVar1 + lVar4) = 0x2620;
    lVar4 = 3;
  }
  else {
    if (*(char *)(param_1 + 0x44) != '\x01') goto LAB_0012f5bc;
    lVar4 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 2U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3e2U) {
        uVar5 = lVar4 + 0x3e2U;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined2 *)(lVar1 + lVar4) = 0x2620;
    lVar4 = 2;
  }
  param_2[1] = param_2[1] + lVar4;
LAB_0012f5bc:
  plVar2 = *(long **)(param_1 + 0x30);
  if ((plVar2 != (long *)0x0) &&
     ((**(code **)(*plVar2 + 0x20))(plVar2,param_2), (*(ushort *)((long)plVar2 + 9) & 0xc0) != 0x40)
     ) {
    (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
  }
  if (*(long *)(param_1 + 0x38) != 0) {
    lVar4 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar4 + 10U) {
      uVar5 = param_2[2] * 2;
      if (uVar5 <= lVar4 + 0x3eaU) {
        uVar5 = lVar4 + 0x3eaU;
      }
      param_2[2] = uVar5;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined2 *)((undefined8 *)(lVar1 + lVar4) + 1) = 0x2073;
    *(undefined8 *)(lVar1 + lVar4) = 0x6572697571657220;
    plVar2 = *(long **)(param_1 + 0x38);
    lVar4 = *plVar2;
    param_2[1] = param_2[1] + 10;
    (**(code **)(lVar4 + 0x20))(plVar2,param_2);
    if ((*(ushort *)((long)plVar2 + 9) & 0xc0) != 0x40) {
                    /* WARNING: Could not recover jumptable at 0x0012f6c0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
      return;
    }
  }
  return;
}



/* ------------------------------------------------------------
 * 00130e9c  FUN_00130e9c
 * undefined FUN_00130e9c()
 * ------------------------------------------------------------ */

undefined8 * FUN_00130e9c(long *param_1)

{
  short *psVar1;
  undefined8 *puVar2;
  long lVar3;
  long *plVar4;
  long lVar5;
  undefined *puVar6;
  undefined8 uVar7;
  long *plVar8;
  
  psVar1 = (short *)*param_1;
  if ((ulong)(param_1[1] - (long)psVar1) < 2) {
LAB_00130ec4:
    puVar2 = (undefined8 *)FUN_0011d624(param_1,0);
    return puVar2;
  }
  if (*psVar1 == 0x7354) {
    puVar6 = &UNK_0010b91d;
    uVar7 = 6;
  }
  else if (*psVar1 == 0x7554) {
    puVar6 = &UNK_0010a779;
    uVar7 = 5;
  }
  else {
    if (*psVar1 != 0x6554) goto LAB_00130ec4;
    puVar6 = &UNK_0010add6;
    uVar7 = 4;
  }
  *param_1 = (long)(psVar1 + 1);
  lVar3 = FUN_0011d624(param_1,0);
  puVar2 = (undefined8 *)0x0;
  if (lVar3 != 0) {
    plVar8 = (long *)param_1[0x266];
    lVar5 = plVar8[1];
    plVar4 = plVar8;
    if (lVar5 - 0xfc0U < 0xfffffffffffff00f || lVar5 == -0x31) {
      plVar4 = (long *)malloc(0x1000);
      if (plVar4 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
        FUN_00119ab4();
      }
      lVar5 = 0;
      *plVar4 = (long)plVar8;
      plVar4[1] = 0;
      param_1[0x266] = (long)plVar4;
    }
    plVar4[1] = lVar5 + 0x30;
    puVar2 = (undefined8 *)((long)plVar4 + lVar5 + 0x10);
    *puVar2 = &UNK_00140b18;
    *(undefined1 *)((long)plVar4 + lVar5 + 0x18) = 6;
    *(long *)((long)plVar4 + lVar5 + 0x30) = lVar3;
    *(undefined **)((long)plVar4 + lVar5 + 0x20) = puVar6;
    *(undefined8 *)((long)plVar4 + lVar5 + 0x28) = uVar7;
    *(ushort *)((long)plVar4 + lVar5 + 0x19) =
         *(ushort *)((long)plVar4 + lVar5 + 0x19) & 0xf000 | 0x540;
  }
  return puVar2;
}



/* ------------------------------------------------------------
 * 00130fe8  FUN_00130fe8
 * undefined FUN_00130fe8()
 * ------------------------------------------------------------ */

void FUN_00130fe8(long param_1,long *param_2)

{
  ushort uVar1;
  long *plVar2;
  long lVar3;
  long lVar4;
  long *plVar5;
  
  plVar5 = *(long **)(param_1 + 0x1330);
  lVar3 = plVar5[1];
  plVar2 = plVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    plVar2 = (long *)malloc(0x1000);
    if (plVar2 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar3 = 0;
    *plVar2 = (long)plVar5;
    plVar2[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar2;
  }
  lVar4 = *param_2;
  plVar2[1] = lVar3 + 0x20;
  uVar1 = *(ushort *)(lVar4 + 9);
  *(undefined **)((long)plVar2 + lVar3 + 0x10) = &UNK_00140b90;
  *(undefined1 *)((long)plVar2 + lVar3 + 0x18) = 0xc;
  *(ushort *)((long)plVar2 + lVar3 + 0x19) =
       uVar1 & 0xc0 | 0x500 | *(ushort *)((long)plVar2 + lVar3 + 0x19) & 0xf000;
  *(long *)((long)plVar2 + lVar3 + 0x20) = lVar4;
  return;
}



/* ------------------------------------------------------------
 * 00131094  FUN_00131094
 * undefined FUN_00131094()
 * ------------------------------------------------------------ */

void FUN_00131094(long param_1,long *param_2,undefined4 *param_3)

{
  undefined4 uVar1;
  ushort uVar2;
  long *plVar3;
  long lVar4;
  long lVar5;
  long *plVar6;
  
  plVar6 = *(long **)(param_1 + 0x1330);
  lVar4 = plVar6[1];
  plVar3 = plVar6;
  if (lVar4 - 0xfd0U < 0xfffffffffffff00f || lVar4 == -0x21) {
    plVar3 = (long *)malloc(0x1000);
    if (plVar3 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    lVar4 = 0;
    *plVar3 = (long)plVar6;
    plVar3[1] = 0;
    *(long **)(param_1 + 0x1330) = plVar3;
  }
  lVar5 = *param_2;
  plVar3[1] = lVar4 + 0x20;
  uVar2 = *(ushort *)(lVar5 + 9);
  uVar1 = *param_3;
  *(undefined **)((long)plVar3 + lVar4 + 0x10) = &UNK_00140c08;
  *(undefined1 *)((long)plVar3 + lVar4 + 0x18) = 0xd;
  *(long *)((long)plVar3 + lVar4 + 0x20) = lVar5;
  *(undefined4 *)((long)plVar3 + lVar4 + 0x28) = uVar1;
  *(ushort *)((long)plVar3 + lVar4 + 0x19) =
       uVar2 & 0xc0 | 0x500 | *(ushort *)((long)plVar3 + lVar4 + 0x19) & 0xf000;
  *(undefined1 *)((long)plVar3 + lVar4 + 0x2c) = 0;
  return;
}



/* ------------------------------------------------------------
 * 00131680  FUN_00131680
 * undefined FUN_00131680()
 * ------------------------------------------------------------ */

undefined8 FUN_00131680(void)

{
  return 1;
}



/* ------------------------------------------------------------
 * 0013168c  FUN_0013168c
 * undefined FUN_0013168c()
 * ------------------------------------------------------------ */

undefined8 FUN_0013168c(void)

{
  return 1;
}



/* ------------------------------------------------------------
 * 00131698  FUN_00131698
 * undefined FUN_00131698()
 * ------------------------------------------------------------ */

void FUN_00131698(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  
  (**(code **)(**(long **)(param_1 + 0x10) + 0x20))();
  lVar2 = param_2[1];
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar2 + 1U) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e1U) {
      uVar3 = lVar2 + 0x3e1U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
  }
  *(undefined1 *)(lVar1 + lVar2) = 0x20;
  param_2[1] = param_2[1] + 1;
  return;
}



/* ------------------------------------------------------------
 * 0013171c  FUN_0013171c
 * undefined FUN_0013171c()
 * ------------------------------------------------------------ */

void FUN_0013171c(long param_1,long *param_2)

{
  long lVar1;
  uint uVar2;
  long lVar3;
  ulong uVar4;
  long *plVar5;
  
  lVar3 = param_2[1];
  lVar1 = *param_2;
  uVar4 = lVar3 + 1;
  *(int *)(param_2 + 4) = (int)param_2[4] + 1;
  if ((ulong)param_2[2] < uVar4) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar3 + 0x3e1U) {
      uVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = uVar4;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
    uVar4 = lVar3 + 1;
  }
  param_2[1] = uVar4;
  *(undefined1 *)(lVar1 + lVar3) = 0x28;
  FUN_00126514(param_1 + 0x18,param_2);
  lVar3 = param_2[1];
  lVar1 = *param_2;
  uVar4 = lVar3 + 1;
  *(int *)(param_2 + 4) = (int)param_2[4] + -1;
  if ((ulong)param_2[2] < uVar4) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar3 + 0x3e1U) {
      uVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = uVar4;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
    uVar4 = lVar3 + 1;
  }
  param_2[1] = uVar4;
  *(undefined1 *)(lVar1 + lVar3) = 0x29;
  (**(code **)(**(long **)(param_1 + 0x10) + 0x28))(*(long **)(param_1 + 0x10),param_2);
  uVar2 = *(uint *)(param_1 + 0x28);
  if ((uVar2 & 1) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 6U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e6U) {
        uVar4 = lVar3 + 0x3e6U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined2 *)((undefined4 *)(lVar1 + lVar3) + 1) = 0x7473;
    *(undefined4 *)(lVar1 + lVar3) = 0x6e6f6320;
    uVar2 = *(uint *)(param_1 + 0x28);
    param_2[1] = param_2[1] + 6;
  }
  if ((uVar2 >> 1 & 1) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 9U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e9U) {
        uVar4 = lVar3 + 0x3e9U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined1 *)((undefined8 *)(lVar1 + lVar3) + 1) = 0x65;
    *(undefined8 *)(lVar1 + lVar3) = 0x6c6974616c6f7620;
    uVar2 = *(uint *)(param_1 + 0x28);
    param_2[1] = param_2[1] + 9;
  }
  if ((uVar2 >> 2 & 1) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 9U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e9U) {
        uVar4 = lVar3 + 0x3e9U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined1 *)((undefined8 *)(lVar1 + lVar3) + 1) = 0x74;
    *(undefined8 *)(lVar1 + lVar3) = 0x6369727473657220;
    param_2[1] = param_2[1] + 9;
  }
  if (*(char *)(param_1 + 0x2c) == '\x02') {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 3U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e3U) {
        uVar4 = lVar3 + 0x3e3U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined1 *)((undefined2 *)(lVar1 + lVar3) + 1) = 0x26;
    *(undefined2 *)(lVar1 + lVar3) = 0x2620;
    lVar3 = 3;
  }
  else {
    if (*(char *)(param_1 + 0x2c) != '\x01') goto LAB_001319e8;
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 2U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e2U) {
        uVar4 = lVar3 + 0x3e2U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined2 *)(lVar1 + lVar3) = 0x2620;
    lVar3 = 2;
  }
  param_2[1] = param_2[1] + lVar3;
LAB_001319e8:
  if (*(long *)(param_1 + 0x30) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    uVar4 = lVar3 + 1;
    if ((ulong)param_2[2] < uVar4) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e1U) {
        uVar4 = lVar3 + 0x3e1U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
      uVar4 = lVar3 + 1;
    }
    param_2[1] = uVar4;
    *(undefined1 *)(lVar1 + lVar3) = 0x20;
    plVar5 = *(long **)(param_1 + 0x30);
    (**(code **)(*plVar5 + 0x20))(plVar5,param_2);
    if ((*(ushort *)((long)plVar5 + 9) & 0xc0) != 0x40) {
                    /* WARNING: Could not recover jumptable at 0x00131a8c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
      return;
    }
  }
  return;
}



/* ------------------------------------------------------------
 * 00131dac  FUN_00131dac
 * undefined FUN_00131dac()
 * ------------------------------------------------------------ */

ulong FUN_00131dac(long param_1)

{
  ushort uVar1;
  ulong uVar2;
  
  uVar1 = *(ushort *)((long)*(undefined8 **)(param_1 + 0x10) + 9);
  if ((char)uVar1 < -0x40) {
                    /* WARNING: Could not recover jumptable at 0x00131dcc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (**(code **)**(undefined8 **)(param_1 + 0x10))();
    return uVar2;
  }
  return (ulong)((uVar1 & 0xc0) == 0);
}



/* ------------------------------------------------------------
 * 00131ddc  FUN_00131ddc
 * undefined FUN_00131ddc()
 * ------------------------------------------------------------ */

ulong FUN_00131ddc(long param_1)

{
  byte bVar1;
  ulong uVar2;
  
  bVar1 = *(byte *)((long)*(long **)(param_1 + 0x10) + 10);
  if ((bVar1 & 3) == 2) {
                    /* WARNING: Could not recover jumptable at 0x00131dfc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (**(code **)(**(long **)(param_1 + 0x10) + 8))();
    return uVar2;
  }
  return (ulong)((bVar1 & 3) == 0);
}



/* ------------------------------------------------------------
 * 00131e0c  FUN_00131e0c
 * undefined FUN_00131e0c()
 * ------------------------------------------------------------ */

ulong FUN_00131e0c(long param_1)

{
  ushort uVar1;
  ulong uVar2;
  
  uVar1 = *(ushort *)((long)*(long **)(param_1 + 0x10) + 9) >> 10 & 3;
  if (uVar1 == 2) {
                    /* WARNING: Could not recover jumptable at 0x00131e2c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (**(code **)(**(long **)(param_1 + 0x10) + 0x10))();
    return uVar2;
  }
  return (ulong)(uVar1 == 0);
}



/* ------------------------------------------------------------
 * 00131e3c  FUN_00131e3c
 * undefined FUN_00131e3c()
 * ------------------------------------------------------------ */

void FUN_00131e3c(long param_1,long *param_2)

{
  long lVar1;
  uint uVar2;
  long lVar3;
  ulong uVar4;
  
  (**(code **)(**(long **)(param_1 + 0x10) + 0x20))();
  uVar2 = *(uint *)(param_1 + 0xc);
  if ((uVar2 & 1) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 6U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e6U) {
        uVar4 = lVar3 + 0x3e6U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined2 *)((undefined4 *)(lVar1 + lVar3) + 1) = 0x7473;
    *(undefined4 *)(lVar1 + lVar3) = 0x6e6f6320;
    uVar2 = *(uint *)(param_1 + 0xc);
    param_2[1] = param_2[1] + 6;
  }
  if ((uVar2 >> 1 & 1) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 9U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e9U) {
        uVar4 = lVar3 + 0x3e9U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined1 *)((undefined8 *)(lVar1 + lVar3) + 1) = 0x65;
    *(undefined8 *)(lVar1 + lVar3) = 0x6c6974616c6f7620;
    uVar2 = *(uint *)(param_1 + 0xc);
    param_2[1] = param_2[1] + 9;
  }
  if ((uVar2 >> 2 & 1) != 0) {
    lVar3 = param_2[1];
    lVar1 = *param_2;
    if ((ulong)param_2[2] < lVar3 + 9U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar3 + 0x3e9U) {
        uVar4 = lVar3 + 0x3e9U;
      }
      param_2[2] = uVar4;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined1 *)((undefined8 *)(lVar1 + lVar3) + 1) = 0x74;
    *(undefined8 *)(lVar1 + lVar3) = 0x6369727473657220;
    param_2[1] = param_2[1] + 9;
  }
  return;
}



/* ------------------------------------------------------------
 * 00132a50  FUN_00132a50
 * undefined FUN_00132a50()
 * ------------------------------------------------------------ */

undefined8 FUN_00132a50(void)

{
  return 1;
}



/* ------------------------------------------------------------
 * 00132a5c  FUN_00132a5c
 * undefined FUN_00132a5c()
 * ------------------------------------------------------------ */

void FUN_00132a5c(long param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00132a6c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(**(long **)(param_1 + 0x10) + 0x20))();
  return;
}



/* ------------------------------------------------------------
 * 00132a70  FUN_00132a70
 * undefined FUN_00132a70()
 * ------------------------------------------------------------ */

void FUN_00132a70(long param_1,long *param_2)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  long *plVar4;
  
  lVar2 = param_2[1];
  if (lVar2 == 0) {
    FUN_00119f34(&UNK_0010a01a,&UNK_0010a816,0xae,&UNK_0010a453);
LAB_00132c08:
                    /* WARNING: Subroutine does not return */
    abort();
  }
  lVar1 = *param_2;
  if (*(char *)(lVar1 + lVar2 + -1) != ']') {
    if ((ulong)param_2[2] < lVar2 + 1U) {
      uVar3 = param_2[2] * 2;
      if (uVar3 <= lVar2 + 0x3e1U) {
        uVar3 = lVar2 + 0x3e1U;
      }
      param_2[2] = uVar3;
      lVar1 = realloc();
      *param_2 = lVar1;
      if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
    }
    *(undefined1 *)(lVar1 + lVar2) = 0x20;
    lVar1 = *param_2;
    lVar2 = param_2[1] + 1;
    param_2[1] = lVar2;
  }
  if ((ulong)param_2[2] < lVar2 + 1U) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e1U) {
      uVar3 = lVar2 + 0x3e1U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) goto LAB_00132c08;
    lVar2 = param_2[1];
  }
  *(undefined1 *)(lVar1 + lVar2) = 0x5b;
  plVar4 = *(long **)(param_1 + 0x18);
  param_2[1] = param_2[1] + 1;
  if ((plVar4 != (long *)0x0) &&
     ((**(code **)(*plVar4 + 0x20))(plVar4,param_2), (*(ushort *)((long)plVar4 + 9) & 0xc0) != 0x40)
     ) {
    (**(code **)(*plVar4 + 0x28))(plVar4,param_2);
  }
  lVar2 = param_2[1];
  lVar1 = *param_2;
  if ((ulong)param_2[2] < lVar2 + 1U) {
    uVar3 = param_2[2] * 2;
    if (uVar3 <= lVar2 + 0x3e1U) {
      uVar3 = lVar2 + 0x3e1U;
    }
    param_2[2] = uVar3;
    lVar1 = realloc();
    *param_2 = lVar1;
    if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
  }
  *(undefined1 *)(lVar1 + lVar2) = 0x5d;
  plVar4 = *(long **)(param_1 + 0x10);
  lVar2 = *plVar4;
  param_2[1] = param_2[1] + 1;
                    /* WARNING: Could not recover jumptable at 0x00132be4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(lVar2 + 0x28))(plVar4,param_2);
  return;
}



/* ------------------------------------------------------------
 * 00132c14  FUN_00132c14
 * undefined FUN_00132c14()
 * ------------------------------------------------------------ */

undefined8 FUN_00132c14(long param_1,long *param_2,undefined8 *param_3)

{
  long *plVar1;
  byte bVar2;
  undefined1 uVar3;
  bool bVar4;
  undefined8 uVar5;
  long lVar6;
  long lVar7;
  ulong uVar8;
  long lVar9;
  ulong uVar10;
  undefined2 uVar11;
  byte *pbVar12;
  long *plVar13;
  int iVar14;
  uint uVar15;
  
  lVar7 = *(long *)(param_1 + 0x10);
  if (((*(char *)(lVar7 + 8) == '\b') && (*(long *)(lVar7 + 0x18) == 4)) &&
     (**(int **)(lVar7 + 0x10) == 0x72616863)) {
    lVar7 = param_2[1];
    lVar6 = *param_2;
    uVar8 = lVar7 + 1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar7 + 0x3e1U) {
        uVar8 = lVar7 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar6 = realloc(lVar6,uVar8);
      *param_2 = lVar6;
      if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar8 = param_2[1] + 1;
      lVar9 = param_2[1];
    }
    else {
      lVar9 = lVar7;
    }
    param_2[1] = uVar8;
    *(undefined1 *)(lVar6 + lVar9) = 0x22;
    if (param_3[1] != 0) {
      plVar13 = (long *)*param_3;
      bVar4 = false;
      plVar1 = plVar13 + param_3[1];
      do {
        lVar6 = *plVar13;
        if (*(char *)(lVar6 + 8) != 'M') {
LAB_00133324:
          param_2[1] = lVar7;
          return 0;
        }
        lVar9 = *(long *)(lVar6 + 0x28);
        if (lVar9 == 0) {
          uVar8 = 0;
          if (bVar4) goto LAB_00132d70;
LAB_00132e00:
          if (10 < (int)uVar8) goto LAB_00132e08;
LAB_00132e7c:
          iVar14 = (int)uVar8;
          if (iVar14 < 9) {
            if (iVar14 != 7) {
              if (iVar14 != 8) goto LAB_00133148;
              lVar6 = param_2[1];
              lVar9 = *param_2;
              if ((ulong)param_2[2] < lVar6 + 2U) {
                uVar8 = param_2[2] * 2;
                if (uVar8 <= lVar6 + 0x3e2U) {
                  uVar8 = lVar6 + 0x3e2U;
                }
                param_2[2] = uVar8;
                lVar9 = realloc(lVar9,uVar8);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                lVar6 = param_2[1];
              }
              uVar11 = 0x625c;
              goto LAB_00133128;
            }
            lVar6 = param_2[1];
            lVar9 = *param_2;
            if ((ulong)param_2[2] < lVar6 + 2U) {
              uVar8 = param_2[2] * 2;
              if (uVar8 <= lVar6 + 0x3e2U) {
                uVar8 = lVar6 + 0x3e2U;
              }
              param_2[2] = uVar8;
              lVar9 = realloc(lVar9,uVar8);
              *param_2 = lVar9;
              if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              lVar6 = param_2[1];
            }
            *(undefined2 *)(lVar9 + lVar6) = 0x615c;
          }
          else {
            if (iVar14 == 9) {
              lVar6 = param_2[1];
              lVar9 = *param_2;
              if ((ulong)param_2[2] < lVar6 + 2U) {
                uVar8 = param_2[2] * 2;
                if (uVar8 <= lVar6 + 0x3e2U) {
                  uVar8 = lVar6 + 0x3e2U;
                }
                param_2[2] = uVar8;
                lVar9 = realloc(lVar9,uVar8);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                lVar6 = param_2[1];
              }
              uVar11 = 0x745c;
            }
            else {
              if (iVar14 != 10) goto LAB_00133148;
              lVar6 = param_2[1];
              lVar9 = *param_2;
              if ((ulong)param_2[2] < lVar6 + 2U) {
                uVar8 = param_2[2] * 2;
                if (uVar8 <= lVar6 + 0x3e2U) {
                  uVar8 = lVar6 + 0x3e2U;
                }
                param_2[2] = uVar8;
                lVar9 = realloc(lVar9,uVar8);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                lVar6 = param_2[1];
              }
              uVar11 = 0x6e5c;
            }
LAB_00133128:
            *(undefined2 *)(lVar9 + lVar6) = uVar11;
          }
LAB_0013312c:
          bVar4 = false;
          param_2[1] = param_2[1] + 2;
        }
        else {
          pbVar12 = *(byte **)(lVar6 + 0x20);
          uVar8 = 0;
          do {
            if ((0x19 < (int)uVar8) || (bVar2 = *pbVar12, 9 < bVar2 - 0x30)) goto LAB_00133324;
            lVar9 = lVar9 + -1;
            pbVar12 = pbVar12 + 1;
            uVar15 = ((uint)bVar2 + (int)uVar8 * 10) - 0x30;
            uVar8 = (ulong)uVar15;
          } while (lVar9 != 0);
          if (0xff < (int)uVar15) goto LAB_00133324;
          if (!bVar4) goto LAB_00132e00;
LAB_00132d70:
          iVar14 = (int)uVar8;
          if (iVar14 - 0x30U < 10) {
LAB_00132d9c:
            lVar6 = param_2[1];
            lVar9 = *param_2;
            if ((ulong)param_2[2] < lVar6 + 2U) {
              uVar10 = param_2[2] * 2;
              if (uVar10 <= lVar6 + 0x3e2U) {
                uVar10 = lVar6 + 0x3e2U;
              }
              param_2[2] = uVar10;
              lVar9 = realloc(lVar9,uVar10);
              *param_2 = lVar9;
              if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              lVar6 = param_2[1];
            }
            *(undefined2 *)(lVar9 + lVar6) = 0x2222;
            param_2[1] = param_2[1] + 2;
            if (iVar14 < 0xb) goto LAB_00132e7c;
LAB_00132e08:
            iVar14 = (int)uVar8;
            if (iVar14 < 0xd) {
LAB_00132fdc:
              if ((int)uVar8 == 0xb) {
                lVar6 = param_2[1];
                lVar9 = *param_2;
                if ((ulong)param_2[2] < lVar6 + 2U) {
                  uVar8 = param_2[2] * 2;
                  if (uVar8 <= lVar6 + 0x3e2U) {
                    uVar8 = lVar6 + 0x3e2U;
                  }
                  param_2[2] = uVar8;
                  lVar9 = realloc(lVar9,uVar8);
                  *param_2 = lVar9;
                  if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                    abort();
                  }
                  lVar6 = param_2[1];
                }
                uVar11 = 0x765c;
              }
              else {
                if ((int)uVar8 != 0xc) goto LAB_00133148;
                lVar6 = param_2[1];
                lVar9 = *param_2;
                if ((ulong)param_2[2] < lVar6 + 2U) {
                  uVar8 = param_2[2] * 2;
                  if (uVar8 <= lVar6 + 0x3e2U) {
                    uVar8 = lVar6 + 0x3e2U;
                  }
                  param_2[2] = uVar8;
                  lVar9 = realloc(lVar9,uVar8);
                  *param_2 = lVar9;
                  if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                    abort();
                  }
                  lVar6 = param_2[1];
                }
                uVar11 = 0x665c;
              }
            }
            else {
              if (iVar14 != 0xd) {
                if (iVar14 != 0x22) goto LAB_00132e20;
LAB_00133094:
                lVar6 = param_2[1];
                lVar9 = *param_2;
                if ((ulong)param_2[2] < lVar6 + 2U) {
                  uVar8 = param_2[2] * 2;
                  if (uVar8 <= lVar6 + 0x3e2U) {
                    uVar8 = lVar6 + 0x3e2U;
                  }
                  param_2[2] = uVar8;
                  lVar9 = realloc(lVar9,uVar8);
                  *param_2 = lVar9;
                  if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                    abort();
                  }
                  lVar6 = param_2[1];
                }
                *(undefined2 *)(lVar9 + lVar6) = 0x225c;
                goto LAB_0013312c;
              }
LAB_001330e0:
              lVar6 = param_2[1];
              lVar9 = *param_2;
              if ((ulong)param_2[2] < lVar6 + 2U) {
                uVar8 = param_2[2] * 2;
                if (uVar8 <= lVar6 + 0x3e2U) {
                  uVar8 = lVar6 + 0x3e2U;
                }
                param_2[2] = uVar8;
                lVar9 = realloc(lVar9,uVar8);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                lVar6 = param_2[1];
              }
              uVar11 = 0x725c;
            }
            goto LAB_00133128;
          }
          if (iVar14 < 0x41) {
            if (iVar14 < 0xb) goto LAB_00132e7c;
            if (iVar14 < 0xd) goto LAB_00132fdc;
            if (iVar14 == 0xd) goto LAB_001330e0;
            if (iVar14 == 0x22) goto LAB_00133094;
          }
          else {
            if ((iVar14 - 0x41U < 6) || (iVar14 - 0x61U < 6)) goto LAB_00132d9c;
LAB_00132e20:
            if ((int)uVar8 == 0x5c) {
              lVar6 = param_2[1];
              lVar9 = *param_2;
              if ((ulong)param_2[2] < lVar6 + 2U) {
                uVar8 = param_2[2] * 2;
                if (uVar8 <= lVar6 + 0x3e2U) {
                  uVar8 = lVar6 + 0x3e2U;
                }
                param_2[2] = uVar8;
                lVar9 = realloc(lVar9,uVar8);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                lVar6 = param_2[1];
              }
              *(undefined2 *)(lVar9 + lVar6) = 0x5c5c;
              goto LAB_0013312c;
            }
          }
LAB_00133148:
          uVar15 = (uint)uVar8;
          if (((int)uVar15 < 0x20) || (uVar15 == 0x7f)) {
            lVar6 = param_2[1];
            lVar9 = *param_2;
            uVar10 = lVar6 + 1;
            if ((ulong)param_2[2] < uVar10) {
              uVar10 = param_2[2] * 2;
              if (uVar10 <= lVar6 + 0x3e1U) {
                uVar10 = lVar6 + 0x3e1U;
              }
              param_2[2] = uVar10;
              lVar9 = realloc(lVar9,uVar10);
              *param_2 = lVar9;
              if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              lVar6 = param_2[1];
              uVar10 = lVar6 + 1;
            }
            param_2[1] = uVar10;
            *(undefined1 *)(lVar9 + lVar6) = 0x5c;
            if (7 < (int)uVar15) {
              lVar6 = param_2[1];
              lVar9 = *param_2;
              uVar10 = lVar6 + 1;
              if ((ulong)param_2[2] < uVar10) {
                uVar10 = param_2[2] * 2;
                if (uVar10 <= lVar6 + 0x3e1U) {
                  uVar10 = lVar6 + 0x3e1U;
                }
                param_2[2] = uVar10;
                lVar9 = realloc(lVar9,uVar10);
                *param_2 = lVar9;
                if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                lVar6 = param_2[1];
                uVar10 = lVar6 + 1;
              }
              param_2[1] = uVar10;
              *(undefined1 *)(lVar9 + lVar6) = 0x78;
              if (0xf < uVar15) {
                lVar6 = param_2[1];
                lVar9 = *param_2;
                uVar10 = lVar6 + 1;
                uVar3 = (&UNK_0010a1a2)[uVar8 >> 4];
                if ((ulong)param_2[2] < uVar10) {
                  uVar10 = param_2[2] * 2;
                  if (uVar10 <= lVar6 + 0x3e1U) {
                    uVar10 = lVar6 + 0x3e1U;
                  }
                  param_2[2] = uVar10;
                  lVar9 = realloc(lVar9,uVar10);
                  *param_2 = lVar9;
                  if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                    abort();
                  }
                  lVar6 = param_2[1];
                  uVar10 = lVar6 + 1;
                }
                param_2[1] = uVar10;
                *(undefined1 *)(lVar9 + lVar6) = uVar3;
              }
            }
            lVar6 = param_2[1];
            lVar9 = *param_2;
            uVar3 = (&UNK_0010a1a2)[uVar8 & 0xf];
            uVar8 = lVar6 + 1;
            if ((ulong)param_2[2] < uVar8) {
              uVar8 = param_2[2] * 2;
              if (uVar8 <= lVar6 + 0x3e1U) {
                uVar8 = lVar6 + 0x3e1U;
              }
              param_2[2] = uVar8;
              lVar9 = realloc(lVar9,uVar8);
              *param_2 = lVar9;
              if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              lVar6 = param_2[1];
              uVar8 = lVar6 + 1;
            }
            param_2[1] = uVar8;
            bVar4 = true;
            *(undefined1 *)(lVar9 + lVar6) = uVar3;
          }
          else {
            lVar6 = param_2[1];
            lVar9 = *param_2;
            uVar10 = lVar6 + 1;
            if ((ulong)param_2[2] < uVar10) {
              uVar10 = param_2[2] * 2;
              if (uVar10 <= lVar6 + 0x3e1U) {
                uVar10 = lVar6 + 0x3e1U;
              }
              param_2[2] = uVar10;
              lVar9 = realloc(lVar9,uVar10);
              *param_2 = lVar9;
              if (lVar9 == 0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              lVar6 = param_2[1];
              uVar10 = lVar6 + 1;
            }
            bVar4 = false;
            param_2[1] = uVar10;
            *(char *)(lVar9 + lVar6) = (char)uVar8;
          }
        }
        plVar13 = plVar13 + 1;
      } while (plVar13 != plVar1);
    }
    lVar7 = param_2[1];
    lVar6 = *param_2;
    uVar8 = lVar7 + 1;
    if ((ulong)param_2[2] < uVar8) {
      uVar8 = param_2[2] * 2;
      if (uVar8 <= lVar7 + 0x3e1U) {
        uVar8 = lVar7 + 0x3e1U;
      }
      param_2[2] = uVar8;
      lVar6 = realloc(lVar6,uVar8);
      *param_2 = lVar6;
      if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar7 = param_2[1];
      uVar8 = lVar7 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)(lVar6 + lVar7) = 0x22;
    uVar5 = 1;
  }
  else {
    uVar5 = 0;
  }
  return uVar5;
}



/* ------------------------------------------------------------
 * 001338a8  FUN_001338a8
 * undefined FUN_001338a8()
 * ------------------------------------------------------------ */

ulong FUN_001338a8(long param_1)

{
  ushort uVar1;
  ulong uVar2;
  
  uVar1 = *(ushort *)((long)*(undefined8 **)(param_1 + 0x10) + 9);
  if ((char)uVar1 < -0x40) {
                    /* WARNING: Could not recover jumptable at 0x001338c8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (**(code **)**(undefined8 **)(param_1 + 0x10))();
    return uVar2;
  }
  return (ulong)((uVar1 & 0xc0) == 0);
}



/* ------------------------------------------------------------
 * 001338d8  FUN_001338d8
 * undefined FUN_001338d8()
 * ------------------------------------------------------------ */

void FUN_001338d8(long param_1,long *param_2)

{
  ushort uVar1;
  ushort uVar2;
  long *plVar3;
  ulong uVar4;
  long lVar5;
  long lVar6;
  long lVar7;
  ulong uVar8;
  undefined1 uVar9;
  long lVar10;
  
  plVar3 = *(long **)(param_1 + 0x10);
  if (((((char)plVar3[1] == '\v') && (lVar7 = plVar3[2], *(char *)(lVar7 + 8) == '\b')) &&
      (*(long *)(lVar7 + 0x18) == 0xb)) &&
     (**(long **)(lVar7 + 0x10) == 0x6a626f5f636a626f &&
      *(long *)((long)*(long **)(lVar7 + 0x10) + 3) == 0x7463656a626f5f63)) {
    lVar7 = param_2[1];
    lVar5 = *param_2;
    if ((ulong)param_2[2] < lVar7 + 3U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar7 + 0x3e3U) {
        uVar4 = lVar7 + 0x3e3U;
      }
      param_2[2] = uVar4;
      lVar5 = realloc(lVar5);
      *param_2 = lVar5;
      if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar7 = param_2[1];
    }
    *(undefined1 *)((undefined2 *)(lVar5 + lVar7) + 1) = 0x3c;
    *(undefined2 *)(lVar5 + lVar7) = 0x6469;
    lVar7 = param_2[1] + 3;
    param_2[1] = lVar7;
    lVar5 = plVar3[4];
    if (lVar5 != 0) {
      lVar10 = plVar3[3];
      lVar6 = *param_2;
      if ((ulong)param_2[2] < (ulong)(lVar7 + lVar5)) {
        uVar8 = param_2[2] * 2;
        uVar4 = lVar7 + lVar5 + 0x3e0;
        if (uVar8 <= uVar4) {
          uVar8 = uVar4;
        }
        param_2[2] = uVar8;
        lVar6 = realloc();
        *param_2 = lVar6;
        if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        lVar7 = param_2[1];
      }
      memcpy(lVar6 + lVar7,lVar10,lVar5);
      lVar7 = param_2[1] + lVar5;
      param_2[1] = lVar7;
    }
    lVar5 = *param_2;
    if ((ulong)param_2[2] < lVar7 + 1U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar7 + 0x3e1U) {
        uVar4 = lVar7 + 0x3e1U;
      }
      param_2[2] = uVar4;
      lVar5 = realloc();
      *param_2 = lVar5;
      if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar7 = param_2[1];
    }
    uVar9 = 0x3e;
    goto LAB_00133ac4;
  }
  (**(code **)(*plVar3 + 0x20))(plVar3,param_2);
  plVar3 = *(long **)(param_1 + 0x10);
  if (((*(byte *)((long)plVar3 + 10) & 3) == 0) ||
     (((*(byte *)((long)plVar3 + 10) & 3) == 2 &&
      (uVar4 = (**(code **)(*plVar3 + 8))(plVar3,param_2), (uVar4 & 1) != 0)))) {
    lVar7 = param_2[1];
    lVar5 = *param_2;
    if ((ulong)param_2[2] < lVar7 + 1U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar7 + 0x3e1U) {
        uVar4 = lVar7 + 0x3e1U;
      }
      param_2[2] = uVar4;
      lVar5 = realloc();
      *param_2 = lVar5;
      if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar7 = param_2[1];
    }
    *(undefined1 *)(lVar5 + lVar7) = 0x20;
    param_2[1] = param_2[1] + 1;
  }
  plVar3 = *(long **)(param_1 + 0x10);
  uVar1 = *(ushort *)((long)plVar3 + 9);
  uVar2 = uVar1 >> 8 & 3;
  if (uVar2 == 0) {
LAB_00133a3c:
    lVar7 = param_2[1];
    lVar5 = *param_2;
    if ((ulong)param_2[2] < lVar7 + 1U) {
      uVar4 = param_2[2] * 2;
      if (uVar4 <= lVar7 + 0x3e1U) {
        uVar4 = lVar7 + 0x3e1U;
      }
      param_2[2] = uVar4;
      lVar5 = realloc();
      *param_2 = lVar5;
      if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar7 = param_2[1];
    }
    *(undefined1 *)(lVar5 + lVar7) = 0x28;
    param_2[1] = param_2[1] + 1;
  }
  else {
    if (uVar2 == 2) {
      uVar4 = (**(code **)(*plVar3 + 8))(plVar3,param_2);
      if ((uVar4 & 1) != 0) goto LAB_00133a3c;
      plVar3 = *(long **)(param_1 + 0x10);
      uVar1 = *(ushort *)((long)plVar3 + 9);
    }
    if (((uVar1 >> 10 & 3) == 0) ||
       (((uVar1 >> 10 & 3) == 2 &&
        (uVar4 = (**(code **)(*plVar3 + 0x10))(plVar3,param_2), (uVar4 & 1) != 0))))
    goto LAB_00133a3c;
  }
  lVar7 = param_2[1];
  lVar5 = *param_2;
  if ((ulong)param_2[2] < lVar7 + 1U) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar7 + 0x3e1U) {
      uVar4 = lVar7 + 0x3e1U;
    }
    param_2[2] = uVar4;
    lVar5 = realloc();
    *param_2 = lVar5;
    if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar7 = param_2[1];
  }
  uVar9 = 0x2a;
LAB_00133ac4:
  *(undefined1 *)(lVar5 + lVar7) = uVar9;
  param_2[1] = param_2[1] + 1;
  return;
}



/* ------------------------------------------------------------
 * 00133c08  FUN_00133c08
 * undefined FUN_00133c08()
 * ------------------------------------------------------------ */

void FUN_00133c08(long param_1,long *param_2)

{
  ushort uVar1;
  ushort uVar2;
  long *plVar3;
  ulong uVar4;
  long lVar5;
  long lVar6;
  
  plVar3 = *(long **)(param_1 + 0x10);
  if (((((char)plVar3[1] == '\v') && (lVar6 = plVar3[2], *(char *)(lVar6 + 8) == '\b')) &&
      (*(long *)(lVar6 + 0x18) == 0xb)) &&
     (**(long **)(lVar6 + 0x10) == 0x6a626f5f636a626f &&
      *(long *)((long)*(long **)(lVar6 + 0x10) + 3) == 0x7463656a626f5f63)) {
    return;
  }
  uVar1 = *(ushort *)((long)plVar3 + 9);
  uVar2 = uVar1 >> 8 & 3;
  if (uVar2 != 0) {
    if (uVar2 == 2) {
      uVar4 = (**(code **)(*plVar3 + 8))(plVar3,param_2);
      if ((uVar4 & 1) != 0) goto LAB_00133cdc;
      plVar3 = *(long **)(param_1 + 0x10);
      uVar1 = *(ushort *)((long)plVar3 + 9);
    }
    if (((uVar1 >> 10 & 3) != 0) &&
       (((uVar1 >> 10 & 3) != 2 ||
        (uVar4 = (**(code **)(*plVar3 + 0x10))(plVar3,param_2), (uVar4 & 1) == 0))))
    goto LAB_00133d28;
  }
LAB_00133cdc:
  lVar6 = param_2[1];
  lVar5 = *param_2;
  if ((ulong)param_2[2] < lVar6 + 1U) {
    uVar4 = param_2[2] * 2;
    if (uVar4 <= lVar6 + 0x3e1U) {
      uVar4 = lVar6 + 0x3e1U;
    }
    param_2[2] = uVar4;
    lVar5 = realloc();
    *param_2 = lVar5;
    if (lVar5 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar6 = param_2[1];
  }
  *(undefined1 *)(lVar5 + lVar6) = 0x29;
  param_2[1] = param_2[1] + 1;
LAB_00133d28:
                    /* WARNING: Could not recover jumptable at 0x00133d44. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(**(long **)(param_1 + 0x10) + 0x28))(*(long **)(param_1 + 0x10),param_2);
  return;
}



/* ------------------------------------------------------------
 * 00133d68  FUN_00133d68
 * undefined FUN_00133d68()
 * ------------------------------------------------------------ */

ulong FUN_00133d68(long param_1)

{
  ushort uVar1;
  ulong uVar2;
  
  uVar1 = *(ushort *)((long)*(undefined8 **)(param_1 + 0x10) + 9);
  if ((char)uVar1 < -0x40) {
                    /* WARNING: Could not recover jumptable at 0x00133d88. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (**(code **)**(undefined8 **)(param_1 + 0x10))();
    return uVar2;
  }
  return (ulong)((uVar1 & 0xc0) == 0);
}



/* ------------------------------------------------------------
 * 00133d98  FUN_00133d98
 * undefined FUN_00133d98()
 * ------------------------------------------------------------ */

void FUN_00133d98(long param_1,long *param_2)

{
  undefined *puVar1;
  byte bVar2;
  ushort uVar3;
  ushort uVar4;
  bool bVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  long *plVar9;
  long lVar10;
  ulong uVar11;
  undefined1 auVar12 [16];
  
  bVar2 = *(byte *)(param_1 + 0x1c);
  if ((bVar2 & 1) != 0) {
    return;
  }
  *(undefined1 *)(param_1 + 0x1c) = 1;
  auVar12 = FUN_001340dc();
  plVar9 = auVar12._8_8_;
  if (plVar9 == (long *)0x0) goto LAB_00133f80;
  (**(code **)(*plVar9 + 0x20))(plVar9,param_2);
  if (((*(byte *)((long)plVar9 + 10) & 3) == 0) ||
     (((*(byte *)((long)plVar9 + 10) & 3) == 2 &&
      (uVar6 = (**(code **)(*plVar9 + 8))(plVar9,param_2), (uVar6 & 1) != 0)))) {
    lVar10 = param_2[1];
    lVar7 = *param_2;
    if ((ulong)param_2[2] < lVar10 + 1U) {
      uVar6 = param_2[2] * 2;
      if (uVar6 <= lVar10 + 0x3e1U) {
        uVar6 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar6;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
    }
    *(undefined1 *)(lVar7 + lVar10) = 0x20;
    param_2[1] = param_2[1] + 1;
  }
  uVar3 = *(ushort *)((long)plVar9 + 9);
  uVar4 = uVar3 >> 8 & 3;
  if (uVar4 == 0) {
LAB_00133ec0:
    lVar10 = param_2[1];
    lVar7 = *param_2;
    if ((ulong)param_2[2] < lVar10 + 1U) {
      uVar6 = param_2[2] * 2;
      if (uVar6 <= lVar10 + 0x3e1U) {
        uVar6 = lVar10 + 0x3e1U;
      }
      param_2[2] = uVar6;
      lVar7 = realloc();
      *param_2 = lVar7;
      if (lVar7 == 0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar10 = param_2[1];
    }
    *(undefined1 *)(lVar7 + lVar10) = 0x28;
    param_2[1] = param_2[1] + 1;
  }
  else {
    if (uVar4 == 2) {
      uVar6 = (**(code **)(*plVar9 + 8))(plVar9,param_2);
      if ((uVar6 & 1) != 0) goto LAB_00133ec0;
      uVar3 = *(ushort *)((long)plVar9 + 9);
    }
    if (((uVar3 >> 10 & 3) == 0) ||
       (((uVar3 >> 10 & 3) == 2 &&
        (uVar6 = (**(code **)(*plVar9 + 0x10))(plVar9,param_2), (uVar6 & 1) != 0))))
    goto LAB_00133ec0;
  }
  bVar5 = (auVar12._0_8_ & 0xffffffff) != 0;
  lVar10 = 1;
  if (bVar5) {
    lVar10 = 2;
  }
  lVar7 = param_2[1];
  lVar8 = *param_2;
  puVar1 = &UNK_0010a69c;
  if (bVar5) {
    puVar1 = &UNK_0010a69e;
  }
  if ((ulong)param_2[2] < (ulong)(lVar7 + lVar10)) {
    uVar11 = param_2[2] * 2;
    uVar6 = lVar7 + lVar10 + 0x3e0;
    if (uVar11 <= uVar6) {
      uVar11 = uVar6;
    }
    param_2[2] = uVar11;
    lVar8 = realloc();
    *param_2 = lVar8;
    if (lVar8 == 0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar7 = param_2[1];
  }
  memcpy(lVar8 + lVar7,puVar1,lVar10);
  param_2[1] = param_2[1] + lVar10;
LAB_00133f80:
  *(byte *)(param_1 + 0x1c) = bVar2;
  return;
}



/* ------------------------------------------------------------
 * 001340d0  FUN_001340d0
 * undefined FUN_001340d0()
 * ------------------------------------------------------------ */

void FUN_001340d0(undefined8 param_1)

{
  free(param_1,0x20);
  return;
}



/* ------------------------------------------------------------
 * 001340dc  FUN_001340dc
 * undefined FUN_001340dc()
 * ------------------------------------------------------------ */

int FUN_001340dc(long param_1,undefined8 param_2)

{
  long lVar1;
  undefined8 *puVar2;
  ulong uVar3;
  ulong uVar4;
  long *plVar5;
  int iVar6;
  int iVar7;
  undefined8 *local_a8;
  undefined8 *local_a0;
  undefined8 *local_98;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 uStack_78;
  undefined8 local_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 uStack_58;
  
  plVar5 = *(long **)(param_1 + 0x10);
  local_98 = (undefined8 *)((long)register0x00000008 + -0x50);
  uStack_88 = 0;
  local_90 = 0;
  uStack_78 = 0;
  uStack_80 = 0;
  uStack_68 = 0;
  local_70 = 0;
  uStack_58 = 0;
  uStack_60 = 0;
  iVar6 = *(int *)(param_1 + 0x18);
  local_a8 = &local_90;
  local_a0 = &local_90;
  do {
    do {
      lVar1 = (**(code **)(*plVar5 + 0x18))(plVar5,param_2);
      iVar7 = iVar6;
      if (*(char *)(lVar1 + 8) != '\r') goto LAB_00134204;
      plVar5 = *(long **)(lVar1 + 0x10);
      iVar7 = *(int *)(lVar1 + 0x18);
      if (iVar6 <= *(int *)(lVar1 + 0x18)) {
        iVar7 = iVar6;
      }
      if (local_a0 == local_98) {
        lVar1 = (long)local_a0 - (long)local_a8;
        if (local_a8 == &local_90) {
          puVar2 = (undefined8 *)malloc(lVar1 * 2);
          if (puVar2 == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (local_a0 != &local_90) {
            memmove(puVar2,local_a8,lVar1);
          }
          local_a8 = puVar2;
        }
        else {
          local_a8 = (undefined8 *)realloc(local_a8);
          if (local_a8 == (undefined8 *)0x0) goto LAB_0013425c;
        }
        local_a0 = (undefined8 *)((long)local_a8 + lVar1);
        local_98 = local_a8 + (lVar1 >> 2);
      }
      puVar2 = local_a0 + 1;
      *local_a0 = plVar5;
      uVar3 = (long)puVar2 - (long)local_a8 >> 3;
      iVar6 = iVar7;
      local_a0 = puVar2;
    } while (uVar3 < 2);
    uVar4 = uVar3 - 1 >> 1;
    if (uVar3 <= uVar4) {
      FUN_00119f34(&UNK_0010a01a,&UNK_0010acfd,0x94,&UNK_0010a58c);
LAB_0013425c:
                    /* WARNING: Subroutine does not return */
      abort();
    }
  } while (plVar5 != (long *)local_a8[uVar4]);
LAB_00134204:
  if (local_a8 != &local_90) {
    free(local_a8);
  }
  return iVar7;
}



/* ------------------------------------------------------------
 * 00134294  FUN_00134294
 * undefined FUN_00134294()
 * ------------------------------------------------------------ */

undefined8 FUN_00134294(undefined8 *param_1)

{
  return *param_1;
}



/* ------------------------------------------------------------
 * 001342a0  FUN_001342a0
 * undefined FUN_001342a0()
 * ------------------------------------------------------------ */

bool FUN_001342a0(ulong *param_1)

{
  return *param_1 >> 8 == 0x434c4e47432b2b;
}



/* ------------------------------------------------------------
 * 001342c4  FUN_001342c4
 * undefined FUN_001342c4()
 * ------------------------------------------------------------ */

long FUN_001342c4(long param_1)

{
  long lVar1;
  
  lVar1 = FUN_0013452c(param_1 + 0x8fU & 0xfffffffffffffff0);
  if (lVar1 == 0) {
                    /* WARNING: Subroutine does not return */
    FUN_00119ab4();
  }
  memset(lVar1,0,param_1 + 0x8fU & 0xfffffffffffffff0);
  return lVar1 + 0x80;
}



/* ------------------------------------------------------------
 * 00134314  FUN_00134314
 * undefined FUN_00134314()
 * ------------------------------------------------------------ */

ulong * FUN_00134314(ulong *param_1)

{
  int iVar1;
  int iVar2;
  long *plVar3;
  ulong *puVar4;
  ulong *puVar5;
  ulong uVar6;
  
  uVar6 = *param_1;
  plVar3 = (long *)FUN_00119c7c();
  puVar4 = param_1 + -0xc;
  if (uVar6 >> 8 == 0x434c4e47432b2b) {
    iVar2 = (int)param_1[-5];
    puVar5 = (ulong *)*plVar3;
    iVar1 = -iVar2;
    if (-1 < iVar2) {
      iVar1 = iVar2;
    }
    *(int *)(param_1 + -5) = iVar1 + 1;
    if (puVar4 != puVar5) {
      param_1[-6] = (ulong)puVar5;
      *plVar3 = (long)puVar4;
    }
    param_1 = (ulong *)param_1[-1];
    *(int *)(plVar3 + 1) = (int)plVar3[1] + -1;
  }
  else {
    if (*plVar3 != 0) {
                    /* WARNING: Subroutine does not return */
      FUN_00119ab4();
    }
    *plVar3 = (long)puVar4;
    param_1 = param_1 + 4;
  }
  return param_1;
}



/* ------------------------------------------------------------
 * 001343b0  FUN_001343b0
 * undefined FUN_001343b0()
 * ------------------------------------------------------------ */

void FUN_001343b0(long param_1)

{
  FUN_00134700(param_1 + -0x80);
  return;
}



/* ------------------------------------------------------------
 * 001343d4  FUN_001343d4
 * undefined FUN_001343d4()
 * ------------------------------------------------------------ */

long FUN_001343d4(long param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  *(undefined8 *)(param_1 + -0x78) = 0;
  uVar1 = FUN_00119aa0();
  *(undefined8 *)(param_1 + -0x60) = uVar1;
  uVar1 = FUN_00119af4();
  *(undefined8 *)(param_1 + -0x70) = param_2;
  *(undefined8 *)(param_1 + -0x68) = param_3;
  *(undefined8 *)(param_1 + -0x58) = uVar1;
  *(undefined8 *)(param_1 + -0x20) = 0x434c4e47432b2b00;
  *(code **)(param_1 + -0x18) = FUN_00134444;
  return param_1 + -0x80;
}



/* ------------------------------------------------------------
 * 00134444  FUN_00134444
 * undefined FUN_00134444()
 * ------------------------------------------------------------ */

void FUN_00134444(int param_1,long param_2)

{
  long lVar1;
  
  if (param_1 != 1) {
    FUN_00119b08(*(undefined8 *)(param_2 + -0x38));
                    /* WARNING: Subroutine does not return */
    FUN_00117e94();
  }
  lVar1 = FUN_001356f0(0xffffffffffffffff,param_2 + -0x58);
  if (lVar1 == 1) {
    if (*(code **)(param_2 + -0x48) != (code *)0x0) {
      (**(code **)(param_2 + -0x48))(param_2 + 0x20);
    }
    FUN_00134700(param_2 + -0x60);
  }
  return;
}



/* ------------------------------------------------------------
 * 001344ac  FUN_001344ac
 * undefined FUN_001344ac()
 * ------------------------------------------------------------ */

void FUN_001344ac(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  long lVar1;
  long lVar2;
  ulong uVar3;
  long lStack_58;
  undefined1 *puStack_50;
  code *pcStack_48;
  long lStack_40;
  undefined1 auStack_38 [8];
  
  lVar1 = FUN_00119c7c();
  *(int *)(lVar1 + 8) = *(int *)(lVar1 + 8) + 1;
  lVar1 = FUN_001343d4(param_1,param_2,param_3);
  *(undefined8 *)(lVar1 + 8) = 1;
  FUN_00135720(lVar1 + 0x60);
  lVar2 = FUN_00134508(lVar1);
  pcStack_48 = FUN_00134508;
  puStack_50 = auStack_38 + 8;
  lStack_40 = lVar1;
  FUN_00134314(lVar2 + 0x60);
  uVar3 = FUN_00119b08(*(undefined8 *)(lVar2 + 0x28));
  lStack_58 = 0;
  if (uVar3 < 2) {
    uVar3 = 1;
  }
  posix_memalign(&lStack_58,0x10,uVar3);
  if (lStack_58 == 0) {
    FUN_00134578(uVar3);
  }
  return;
}



/* ------------------------------------------------------------
 * 00134508  FUN_00134508
 * undefined FUN_00134508()
 * ------------------------------------------------------------ */

void FUN_00134508(long param_1)

{
  ulong uVar1;
  long lStack_28;
  
  FUN_00134314(param_1 + 0x60);
  uVar1 = FUN_00119b08(*(undefined8 *)(param_1 + 0x28));
  lStack_28 = 0;
  if (uVar1 < 2) {
    uVar1 = 1;
  }
  posix_memalign(&lStack_28,0x10,uVar1);
  if (lStack_28 == 0) {
    FUN_00134578(uVar1);
  }
  return;
}



/* ------------------------------------------------------------
 * 0013452c  FUN_0013452c
 * undefined FUN_0013452c()
 * ------------------------------------------------------------ */

void FUN_0013452c(ulong param_1)

{
  long local_8;
  
  local_8 = 0;
  if (param_1 < 2) {
    param_1 = 1;
  }
  posix_memalign(&local_8,0x10,param_1);
  if (local_8 == 0) {
    FUN_00134578(param_1);
  }
  return;
}



/* ------------------------------------------------------------
 * 00134578  FUN_00134578
 * undefined FUN_00134578()
 * ------------------------------------------------------------ */

ushort * FUN_00134578(long param_1)

{
  ulong uVar1;
  ushort uVar2;
  ushort uVar3;
  undefined8 uVar4;
  long lVar5;
  long extraout_x8;
  ushort *extraout_x9;
  ushort *puVar6;
  ushort *extraout_x10;
  ushort *puVar7;
  long lVar8;
  long extraout_x11;
  ulong uVar9;
  ulong uVar10;
  ulong uVar11;
  ushort *puVar12;
  
  pthread_mutex_lock(0x145370);
  lVar5 = 0x145000;
  if (puRam0000000000145398 == (ushort *)0x0) {
    puRam0000000000145398 = (ushort *)0x1453ac;
    uRam00000000001453ac = 0x7d0080;
  }
  else if (puRam0000000000145398 == (ushort *)0x1455a0) goto LAB_00134634;
  lVar8 = 0x1453a0;
  uVar9 = param_1 + 3U >> 2;
  uVar1 = uVar9 + 1;
  puVar7 = (ushort *)0x0;
  puVar6 = puRam0000000000145398;
  do {
    puVar12 = puVar6 + 2;
    if (((ulong)puVar12 & 0xf) != 0) {
      uVar4 = FUN_00119f34(&UNK_0010a01a,&UNK_0010addb,0x92,&UNK_0010a453);
      pthread_mutex_unlock(0x145370);
                    /* WARNING: Subroutine does not return */
      FUN_00135a70(uVar4);
    }
    uVar2 = puVar6[1];
    uVar11 = (ulong)uVar2;
    uVar10 = (ulong)((uint)uVar2 - (int)uVar1 & 3);
    if (uVar11 <= uVar1) {
      uVar10 = 0;
    }
    if (uVar10 + uVar1 < uVar11) {
      uVar3 = (ushort)(uVar10 + uVar1);
      uVar2 = uVar2 - uVar3;
      puVar7 = puVar6 + (ulong)uVar2 * 2;
      puVar6[1] = uVar2;
      puVar12 = puVar7 + 2;
      *puVar7 = 0;
      puVar7[1] = uVar3;
      if (((ulong)puVar12 & 0xf) != 0) {
        FUN_00119f34(&UNK_0010a01a,&UNK_0010addb,0xa7,&UNK_0010a453);
        lVar5 = extraout_x8;
        puVar6 = extraout_x9;
        puVar7 = extraout_x10;
        lVar8 = extraout_x11;
LAB_0013467c:
        uVar2 = *puVar6;
        if (puVar7 == (ushort *)0x0) {
          *puVar6 = 0;
          *(ulong *)(lVar5 + 0x398) = lVar8 + (ulong)uVar2 * 4;
        }
        else {
          *puVar7 = uVar2;
          *puVar6 = 0;
        }
      }
      goto code_r0x001346a0;
    }
    if (uVar9 < uVar11) goto LAB_0013467c;
    uVar2 = *puVar6;
    puVar7 = puVar6;
    puVar6 = (ushort *)((ulong)uVar2 * 4 + 0x1453a0);
  } while ((ulong)uVar2 != 0x80);
LAB_00134634:
  puVar12 = (ushort *)0x0;
code_r0x001346a0:
  pthread_mutex_unlock(0x145370);
  return puVar12;
}



/* ------------------------------------------------------------
 * 00134700  FUN_00134700
 * undefined FUN_00134700()
 * ------------------------------------------------------------ */

void FUN_00134700(ulong param_1)

{
  ushort uVar1;
  int iVar2;
  ushort *puVar3;
  ushort *puVar4;
  ushort *puVar5;
  
  if ((param_1 < 0x1453a0) || (0x14559f < param_1)) {
    free();
    return;
  }
  puVar5 = (ushort *)(param_1 - 4);
  pthread_mutex_lock(0x145370);
  if ((puRam0000000000145398 != (ushort *)0x0) && (puRam0000000000145398 != (ushort *)0x1455a0)) {
    puVar3 = (ushort *)0x0;
    puVar4 = puRam0000000000145398;
    do {
      uVar1 = puVar4[1];
      if (puVar4 + (ulong)uVar1 * 2 == puVar5) {
        puVar4[1] = *(short *)(param_1 - 2) + uVar1;
        goto code_r0x00134814;
      }
      if (puVar5 + (ulong)*(ushort *)(param_1 - 2) * 2 == puVar4) {
        *(ushort *)(param_1 - 2) = *(ushort *)(param_1 - 2) + uVar1;
        if (puVar3 == (ushort *)0x0) {
          puRam0000000000145398 = puVar5;
          *puVar5 = *puVar4;
        }
        else {
          *puVar3 = (ushort)((int)puVar5 - 0x1453a0U >> 2);
        }
        goto code_r0x00134814;
      }
      uVar1 = *puVar4;
      puVar3 = puVar4;
      puVar4 = (ushort *)((ulong)uVar1 * 4 + 0x1453a0);
    } while ((ulong)uVar1 != 0x80);
  }
  iVar2 = (int)puRam0000000000145398;
  puRam0000000000145398 = puVar5;
  *puVar5 = (ushort)(iVar2 - 0x1453a0U >> 2);
code_r0x00134814:
  pthread_mutex_unlock(0x145370);
  return;
}



/* ------------------------------------------------------------
 * 00134e00  FUN_00134e00
 * undefined FUN_00134e00()
 * ------------------------------------------------------------ */

/* WARNING: Type propagation algorithm not settling */

ulong * FUN_00134e00(undefined8 *param_1,uint param_2,long param_3)

{
  uint uVar1;
  byte bVar2;
  ulong uVar3;
  ulong *puVar4;
  uint *puVar5;
  uint *puVar6;
  uint *puVar7;
  ulong uVar8;
  ulong uVar9;
  
  if ((param_2 & 0xff) == 0xff) {
    return (ulong *)0x0;
  }
  uVar1 = param_2 & 0xf;
  puVar5 = (uint *)*param_1;
  if (uVar1 < 4) {
    if (uVar1 < 2) {
      if (uVar1 == 0) goto LAB_00134f0c;
      if (uVar1 != 1) goto LAB_00134fa0;
      uVar8 = 0;
      puVar4 = (ulong *)0x0;
      puVar6 = puVar5;
      do {
        puVar7 = (uint *)((long)puVar6 + 1);
        uVar1 = *puVar6;
        uVar3 = uVar8 & 0x3f;
        uVar8 = uVar8 + 7;
        puVar4 = (ulong *)(((ulong)(byte)uVar1 & 0x7f) << uVar3 | (ulong)puVar4);
        puVar6 = puVar7;
      } while ((char)(byte)uVar1 < '\0');
    }
    else if (uVar1 == 2) {
      puVar7 = (uint *)((long)puVar5 + 2);
      puVar4 = (ulong *)(ulong)(ushort)*puVar5;
    }
    else {
      if (uVar1 != 3) {
LAB_00134fa0:
                    /* WARNING: Subroutine does not return */
        abort();
      }
      puVar7 = puVar5 + 1;
      puVar4 = (ulong *)(ulong)*puVar5;
    }
  }
  else if (uVar1 < 10) {
    if (uVar1 == 4) {
LAB_00134f0c:
      puVar7 = puVar5 + 2;
      puVar4 = *(ulong **)puVar5;
    }
    else {
      if (uVar1 != 9) goto LAB_00134fa0;
      uVar8 = 0;
      uVar3 = 0;
      puVar6 = puVar5;
      do {
        puVar7 = (uint *)((long)puVar6 + 1);
        bVar2 = (byte)*puVar6;
        uVar9 = uVar8 & 0x3f;
        uVar8 = uVar8 + 7;
        uVar3 = ((ulong)bVar2 & 0x7f) << uVar9 | uVar3;
        puVar6 = puVar7;
      } while ((char)bVar2 < '\0');
      uVar9 = -1L << (uVar8 & 0x3f);
      if (0x3f < uVar8 || bVar2 < 0x40) {
        uVar9 = 0;
      }
      puVar4 = (ulong *)(uVar3 | uVar9);
    }
  }
  else if (uVar1 == 10) {
    puVar7 = (uint *)((long)puVar5 + 2);
    puVar4 = (ulong *)(long)(short)*puVar5;
  }
  else {
    if (uVar1 != 0xb) {
      if (uVar1 != 0xc) goto LAB_00134fa0;
      goto LAB_00134f0c;
    }
    puVar7 = puVar5 + 1;
    puVar4 = (ulong *)(long)(int)*puVar5;
  }
  uVar1 = (param_2 & 0xff) >> 4 & 7;
  if (uVar1 != 0) {
    if (uVar1 == 3) {
      if (puVar4 == (ulong *)0x0) goto LAB_00134f74;
      puVar4 = (ulong *)((long)puVar4 + param_3);
    }
    else {
      if (uVar1 != 1) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (puVar4 == (ulong *)0x0) goto LAB_00134f74;
      puVar4 = (ulong *)((long)puVar4 + (long)puVar5);
    }
  }
  if ((puVar4 != (ulong *)0x0) && ((param_2 >> 7 & 1) != 0)) {
    puVar4 = (ulong *)*puVar4;
  }
LAB_00134f74:
  *param_1 = puVar7;
  return puVar4;
}



/* ------------------------------------------------------------
 * 001350b8  FUN_001350b8
 * undefined FUN_001350b8()
 * ------------------------------------------------------------ */

ulong FUN_001350b8(long *param_1)

{
  undefined4 uVar1;
  undefined8 *puVar2;
  long lVar3;
  ulong uVar4;
  ulong uVar5;
  long lVar6;
  
  uVar5 = param_1[2];
  if (uVar5 == 0) {
    pthread_once(0x1455a8,FUN_001352e0);
    pthread_mutex_lock(0x1455b8);
    uVar5 = param_1[2];
    if (uVar5 == 0) {
      uVar5 = uRam00000000001455b0 + 1;
      uRam00000000001455b0 = uVar5;
      param_1[2] = uVar5;
    }
    pthread_mutex_unlock(0x1455b8);
    puVar2 = (undefined8 *)pthread_getspecific(uRam00000000001455a4);
    if (puVar2 == (undefined8 *)0x0) goto LAB_00135198;
LAB_001350ec:
    uVar4 = puVar2[1];
    if (uVar5 <= uVar4) goto LAB_001351e0;
    lVar6 = (uVar5 + 0x11 & 0xfffffffffffffff0) - 2;
    puVar2 = (undefined8 *)realloc(puVar2,lVar6 * 8 + 0x10);
    if (puVar2 == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    memset(puVar2 + uVar4 + 2,0,(lVar6 - uVar4) * 8);
  }
  else {
    puVar2 = (undefined8 *)pthread_getspecific(uRam00000000001455a4);
    if (puVar2 != (undefined8 *)0x0) goto LAB_001350ec;
LAB_00135198:
    lVar6 = (uVar5 + 0x11 & 0xfffffffffffffff0) - 2;
    puVar2 = (undefined8 *)malloc(lVar6 * 8 + 0x10);
    if (puVar2 == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    memset(puVar2 + 2,0,lVar6 * 8);
    *puVar2 = 1;
  }
  uVar1 = uRam00000000001455a4;
  puVar2[1] = lVar6;
  pthread_setspecific(uVar1,puVar2);
LAB_001351e0:
  if (puVar2[uVar5 + 1] != 0) {
    return puVar2[uVar5 + 1];
  }
  uVar4 = param_1[1];
  if (uVar4 < 9) {
    uVar4 = 8;
  }
  if ((uVar4 & uVar4 - 1) != 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  lVar3 = *param_1;
  lVar6 = malloc(uVar4 + 7 + lVar3);
  if (lVar6 == 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  uVar4 = lVar6 + uVar4 + 7 & -uVar4;
  *(long *)(uVar4 - 8) = lVar6;
  if (param_1[3] == 0) {
    memset(uVar4,0,lVar3);
  }
  else {
    memcpy(uVar4,param_1[3],lVar3);
  }
  puVar2[uVar5 + 1] = uVar4;
  return uVar4;
}



/* ------------------------------------------------------------
 * 001352a4  FUN_001352a4
 * undefined FUN_001352a4()
 * ------------------------------------------------------------ */

void FUN_001352a4(void)

{
  if (cRam00000000001455a0 == '\x01') {
    pthread_key_delete(uRam00000000001455a4);
    cRam00000000001455a0 = '\0';
  }
  return;
}



/* ------------------------------------------------------------
 * 001352e0  FUN_001352e0
 * undefined FUN_001352e0()
 * ------------------------------------------------------------ */

void FUN_001352e0(void)

{
  int iVar1;
  
  iVar1 = pthread_key_create(0x1455a4,FUN_0013531c);
  if (iVar1 != 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  uRam00000000001455a0 = 1;
  return;
}



/* ------------------------------------------------------------
 * 0013531c  FUN_0013531c
 * undefined FUN_0013531c()
 * ------------------------------------------------------------ */

void FUN_0013531c(long *param_1)

{
  ulong uVar1;
  ulong uVar2;
  
  if (*param_1 != 0) {
    *param_1 = *param_1 + -1;
    pthread_setspecific(uRam00000000001455a4,param_1);
    return;
  }
  uVar1 = param_1[1];
  if (uVar1 != 0) {
    uVar2 = 0;
    do {
      if (param_1[uVar2 + 2] != 0) {
        free(*(undefined8 *)(param_1[uVar2 + 2] + -8));
        uVar1 = param_1[1];
      }
      uVar2 = uVar2 + 1;
    } while (uVar2 < uVar1);
  }
  free(param_1);
  return;
}



/* ------------------------------------------------------------
 * 001353a4  _INIT_0
 * undefined _INIT_0()
 * ------------------------------------------------------------ */

void _INIT_0(void)

{
  uint uVar1;
  int iVar2;
  undefined1 auStack_6c [92];
  
  uVar1 = getauxval(0x10);
  if ((uVar1 >> 8 & 1) == 0) {
    uRam00000000001455e0 = 0;
    return;
  }
  iVar2 = __system_property_get(&UNK_0010a42b,auStack_6c);
  if (iVar2 < 1) {
    uRam00000000001455e0 = 1;
    return;
  }
  iVar2 = strncmp(auStack_6c,&UNK_0010a6a1,10);
  uRam00000000001455e0 = iVar2 != 0;
  return;
}



/* ------------------------------------------------------------
 * 0013543c  FUN_0013543c
 * undefined FUN_0013543c()
 * ------------------------------------------------------------ */

void FUN_0013543c(ulong param_1,long param_2)

{
  ulong uVar1;
  ulong uVar2;
  undefined1 auVar3 [16];
  undefined1 auVar4 [16];
  undefined1 auVar5 [16];
  undefined1 auVar6 [16];
  undefined1 auVar7 [16];
  undefined1 auVar8 [16];
  byte bVar10;
  undefined1 auVar9 [16];
  
  if ((param_1 >> 0x3e & 1) == 0) {
    uVar1 = 0;
  }
  else {
    uVar1 = *(ulong *)(param_2 + 0x10);
  }
  auVar8._8_8_ = uVar1;
  auVar8._0_8_ = uVar1;
  auVar3._8_8_ = 0x17;
  auVar3._0_8_ = 0x21;
  auVar5._8_8_ = 0x1e;
  auVar5._0_8_ = 0x20;
  auVar7._8_8_ = 0x18;
  auVar7._0_8_ = 0x10;
  auVar9 = NEON_ushl(auVar8,auVar3,8);
  auVar5 = NEON_ushl(auVar8,auVar5,8);
  auVar3 = NEON_ushl(auVar8,auVar7,8);
  auVar4[8] = 0x14;
  auVar4._0_8_ = 0x13;
  auVar4._9_7_ = 0;
  auVar4 = NEON_ushl(auVar8,auVar4,8);
  bVar10 = auVar3[3] & 1;
  auVar6[0xe] = auVar9[0xe] & 0x40 | auVar5[0xe] & 0x80;
  auVar6._0_8_ = CONCAT17(auVar5[7],CONCAT16(auVar9[6],CONCAT15(auVar4[5],(uint5)bVar10 << 0x18))) &
                 0x10404ffffffffff;
  auVar6._8_4_ = 0;
  auVar6[0xc] = auVar3[0xc] & 0xc;
  auVar6[0xd] = 0;
  auVar6[0xf] = auVar4[0xf] & 2;
  auVar8 = NEON_ext(auVar6,auVar6,8,1);
  uVar2 = CONCAT17(auVar5[7] & 1 | auVar8[7],
                   CONCAT16(auVar9[6] & 4 | auVar8[6],
                            CONCAT15(auVar4[5] & 4 | auVar8[5],
                                     CONCAT14(auVar8[4],CONCAT13(bVar10 | auVar8[3],auVar8._0_3_))))
                  ) | (param_1 & 0x80) << 3 |
          param_1 >> 0x1a & 2 | (param_1 >> 4 & 1) << 0xf |
          param_1 >> 0xe & 0x20 | param_1 >> 0x10 & 0x10 |
          param_1 >> 0x14 & 8 | (param_1 >> 9 & 1) << 0x10 |
          param_1 >> 7 & 0x20000 | param_1 >> 6 & 0x40 |
          param_1 << 7 & 0x300000 | (param_1 >> 6 & 1) << 0xc |
          (param_1 & 0x10000000) << 0x15 | (param_1 >> 0x1d & 1) << 0x2e |
          param_1 >> 1 & 0x80 | uVar1 >> 5 & 4 |
          uVar1 << 0x23 & 0x3c000000000 | (uVar1 >> 0x12 & 1) << 0x2c |
          auVar4._0_8_ & 0x80000 | uVar1 >> 0x10 & 1 |
          auVar3._0_8_ & 0x800000000000000 | (uVar1 >> 0xd & 1) << 0x1a;
  if ((param_1 & 1) != 0) {
    uVar2 = uVar2 | 0x300;
  }
  uRam00000000001455e8 =
       (param_1 >> 0x16 & 1) << 0x1e | (uVar1 >> 0x2e & 1) << 0x3a |
       param_1 << 7 & 0x400000 | (param_1 >> 0x10 & 1) << 0x12 | param_1 >> 3 & 0x800000 |
       param_1 >> 4 & 0x2000 | (uVar1 >> 0xe & 1) << 0x1b | uVar1 << 0x23 & 0x1000000000 | uVar2 |
       0x8000000000000000;
  return;
}



/* ------------------------------------------------------------
 * 00135628  _INIT_1
 * undefined _INIT_1()
 * ------------------------------------------------------------ */

void _INIT_1(void)

{
  int iVar1;
  ulong uVar2;
  undefined8 local_70;
  ulong uStack_68;
  undefined8 local_60;
  
  if (lRam00000000001455e8 != 0) {
    return;
  }
  iVar1 = __system_property_get(&UNK_0010a42b,&local_70);
  if ((iVar1 < 1) || (iVar1 = strncmp(&local_70,&UNK_0010a6a1,10), iVar1 != 0)) {
    uVar2 = getauxval(0x10);
    local_60 = getauxval(0x1a);
    local_70 = 0x18;
    uStack_68 = uVar2;
    FUN_0013543c(uVar2 | 0x4000000000000000,&local_70);
  }
  return;
}



/* ------------------------------------------------------------
 * 001356c0  FUN_001356c0
 * undefined FUN_001356c0()
 * ------------------------------------------------------------ */

int FUN_001356c0(int param_1,int *param_2)

{
  char cVar1;
  bool bVar2;
  int iVar3;
  
  if (cRam00000000001455e0 != '\0') {
    LOAcquire();
    iVar3 = *param_2;
    *param_2 = iVar3 + param_1;
    LORelease();
    return iVar3;
  }
  do {
    iVar3 = *param_2;
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
    if (bVar2) {
      *param_2 = iVar3 + param_1;
      cVar1 = ExclusiveMonitorsStatus();
    }
  } while (cVar1 != '\0');
  return iVar3;
}



/* ------------------------------------------------------------
 * 001356f0  FUN_001356f0
 * undefined FUN_001356f0()
 * ------------------------------------------------------------ */

long FUN_001356f0(long param_1,long *param_2)

{
  char cVar1;
  bool bVar2;
  long lVar3;
  
  if (cRam00000000001455e0 != '\0') {
    LOAcquire();
    lVar3 = *param_2;
    *param_2 = lVar3 + param_1;
    LORelease();
    return lVar3;
  }
  do {
    lVar3 = *param_2;
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
    if (bVar2) {
      *param_2 = lVar3 + param_1;
      cVar1 = ExclusiveMonitorsStatus();
    }
  } while (cVar1 != '\0');
  return lVar3;
}



/* ------------------------------------------------------------
 * 00135720  FUN_00135720
 * undefined FUN_00135720()
 * ------------------------------------------------------------ */

undefined8 FUN_00135720(undefined8 *param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined1 auStack_4f0 [624];
  undefined1 auStack_280 [528];
  undefined8 local_70;
  undefined1 auStack_68 [24];
  code *local_50;
  
  FUN_00139644(auStack_280);
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_00135d18(auStack_4f0,auStack_280);
  iVar1 = FUN_00135f28(auStack_4f0);
  while( true ) {
    if (iVar1 == 0) {
      return 5;
    }
    if ((iVar1 < 0) || (iVar1 = FUN_00135f50(auStack_4f0,auStack_68), iVar1 != 0)) break;
    if ((local_50 != (code *)0x0) &&
       (iVar1 = (*local_50)(1,1,*param_1,param_1,auStack_4f0), iVar1 != 8)) {
      if (iVar1 == 6) {
        FUN_00135dc0(auStack_4f0,0xfffffffe,&local_70);
        param_1[3] = local_70;
        uVar2 = FUN_00135818(auStack_280,auStack_4f0,param_1);
        return uVar2;
      }
      return 3;
    }
    iVar1 = FUN_00135f28(auStack_4f0);
  }
  return 3;
}



/* ------------------------------------------------------------
 * 00135818  FUN_00135818
 * undefined FUN_00135818()
 * ------------------------------------------------------------ */

/* WARNING: Removing unreachable block (ram,0x00135878) */
/* WARNING: Removing unreachable block (ram,0x00135888) */
/* WARNING: Removing unreachable block (ram,0x00135890) */
/* WARNING: Removing unreachable block (ram,0x001358b8) */
/* WARNING: Removing unreachable block (ram,0x001358bc) */
/* WARNING: Removing unreachable block (ram,0x001358dc) */
/* WARNING: Removing unreachable block (ram,0x001358fc) */
/* WARNING: Removing unreachable block (ram,0x00135904) */
/* WARNING: Removing unreachable block (ram,0x00135920) */
/* WARNING: Removing unreachable block (ram,0x00135930) */
/* WARNING: Removing unreachable block (ram,0x00135940) */
/* WARNING: Removing unreachable block (ram,0x001358a4) */
/* WARNING: Removing unreachable block (ram,0x00135a18) */
/* WARNING: Removing unreachable block (ram,0x00135a1c) */

undefined8 FUN_00135818(undefined8 param_1,undefined8 param_2,undefined8 *param_3)

{
  int iVar1;
  undefined8 uVar2;
  code *UNRECOVERED_JUMPTABLE;
  undefined4 uVar3;
  undefined1 auStack_a8 [24];
  code *local_90;
  long local_48;
  
  FUN_00135d18(param_2,param_1);
  iVar1 = FUN_00135f3c(param_2);
  if (iVar1 != 0) {
    do {
      if (iVar1 < 0) {
        return 2;
      }
      FUN_00135dc0(param_2,0xfffffffe,&local_48);
      iVar1 = FUN_00135f50(param_2,auStack_a8);
      if (iVar1 != 0) {
        return 2;
      }
      if (local_90 != (code *)0x0) {
        uVar3 = 6;
        if (local_48 != param_3[3]) {
          uVar3 = 2;
        }
        iVar1 = (*local_90)(1,uVar3,*param_3,param_3,param_2);
        if (iVar1 != 8) {
          if (iVar1 == 7) {
            uVar2 = FUN_00135d08(param_2);
            UNRECOVERED_JUMPTABLE = (code *)FUN_00135cf8();
                    /* WARNING: Could not recover jumptable at 0x00135a44. Too many branches */
                    /* WARNING: Treating indirect jump as call */
            uVar2 = (*UNRECOVERED_JUMPTABLE)(uVar2);
            return uVar2;
          }
          return 2;
        }
        if (local_48 == param_3[3]) {
          fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a8bf,&UNK_0010ae83);
          fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      iVar1 = FUN_00135f3c(param_2);
    } while (iVar1 != 0);
  }
  return 5;
}



/* ------------------------------------------------------------
 * 00135a70  FUN_00135a70
 * undefined FUN_00135a70()
 * ------------------------------------------------------------ */

void FUN_00135a70(long param_1)

{
  undefined1 auStack_4a0 [624];
  undefined1 auStack_230 [528];
  
  FUN_00139644(auStack_230);
  if (*(long *)(param_1 + 0x10) == 0) {
    FUN_00135818(auStack_230,auStack_4a0,param_1);
  }
  else {
    FUN_00135af4(auStack_230,auStack_4a0,param_1,*(long *)(param_1 + 0x10),
                 *(undefined8 *)(param_1 + 0x18));
  }
  fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b5d4,&UNK_0010a35a);
  fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 00135af4  FUN_00135af4
 * undefined FUN_00135af4()
 * ------------------------------------------------------------ */

/* WARNING: Removing unreachable block (ram,0x00135bf0) */
/* WARNING: Removing unreachable block (ram,0x00135bf4) */
/* WARNING: Removing unreachable block (ram,0x00135bf8) */
/* WARNING: Removing unreachable block (ram,0x00135c08) */

void FUN_00135af4(undefined8 param_1,undefined8 param_2,undefined8 *param_3,code *param_4,
                 undefined8 param_5)

{
  int iVar1;
  undefined8 uVar2;
  code *UNRECOVERED_JUMPTABLE;
  undefined1 auStack_98 [24];
  code *local_80;
  
  FUN_00135d18(param_2,param_1);
  iVar1 = FUN_00135f3c(param_2);
  while( true ) {
    if (iVar1 < 1) {
      (*param_4)(1,0x1a,*param_3,param_3,param_2,param_5);
      return;
    }
    iVar1 = FUN_00135f50(param_2,auStack_98);
    if (iVar1 != 0) {
      return;
    }
    iVar1 = (*param_4)(1,10,*param_3,param_3,param_2,param_5);
    if (iVar1 != 0) {
      return;
    }
    if ((local_80 != (code *)0x0) &&
       (iVar1 = (*local_80)(1,10,*param_3,param_3,param_2), iVar1 != 8)) break;
    iVar1 = FUN_00135f3c(param_2);
  }
  if (iVar1 == 7) {
    uVar2 = FUN_00135d08(param_2);
    UNRECOVERED_JUMPTABLE = (code *)FUN_00135cf8();
                    /* WARNING: Could not recover jumptable at 0x00135b64. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (*UNRECOVERED_JUMPTABLE)(uVar2);
    return;
  }
  return;
}



/* ------------------------------------------------------------
 * 00135ce8  FUN_00135ce8
 * undefined FUN_00135ce8()
 * ------------------------------------------------------------ */

void FUN_00135ce8(undefined8 param_1,undefined8 param_2)

{
  FUN_00135e3c(param_1,0xffffffff,param_2);
  return;
}



/* ------------------------------------------------------------
 * 00135cf8  FUN_00135cf8
 * undefined FUN_00135cf8()
 * ------------------------------------------------------------ */

code * FUN_00135cf8(void)

{
  return FUN_001395a4;
}



/* ------------------------------------------------------------
 * 00135d08  FUN_00135d08
 * undefined FUN_00135d08()
 * ------------------------------------------------------------ */

void FUN_00135d08(long *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00135d14. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 0x78))();
  return;
}



/* ------------------------------------------------------------
 * 00135d18  FUN_00135d18
 * undefined FUN_00135d18()
 * ------------------------------------------------------------ */

undefined8 FUN_00135d18(undefined8 *param_1,long param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  *param_1 = &UNK_00140c80;
  param_1[1] = 0x1455f0;
  memcpy(param_1 + 2,param_2,0x110);
  uVar3 = *(undefined8 *)(param_2 + 0x130);
  uVar2 = *(undefined8 *)(param_2 + 0x148);
  uVar1 = *(undefined8 *)(param_2 + 0x140);
  uVar7 = *(undefined8 *)(param_2 + 0x118);
  uVar6 = *(undefined8 *)(param_2 + 0x110);
  uVar5 = *(undefined8 *)(param_2 + 0x128);
  uVar4 = *(undefined8 *)(param_2 + 0x120);
  param_1[0x29] = *(undefined8 *)(param_2 + 0x138);
  param_1[0x28] = uVar3;
  param_1[0x2b] = uVar2;
  param_1[0x2a] = uVar1;
  param_1[0x25] = uVar7;
  param_1[0x24] = uVar6;
  param_1[0x27] = uVar5;
  param_1[0x26] = uVar4;
  uVar3 = *(undefined8 *)(param_2 + 0x170);
  uVar2 = *(undefined8 *)(param_2 + 0x188);
  uVar1 = *(undefined8 *)(param_2 + 0x180);
  uVar7 = *(undefined8 *)(param_2 + 0x158);
  uVar6 = *(undefined8 *)(param_2 + 0x150);
  uVar5 = *(undefined8 *)(param_2 + 0x168);
  uVar4 = *(undefined8 *)(param_2 + 0x160);
  param_1[0x31] = *(undefined8 *)(param_2 + 0x178);
  param_1[0x30] = uVar3;
  param_1[0x33] = uVar2;
  param_1[0x32] = uVar1;
  param_1[0x2d] = uVar7;
  param_1[0x2c] = uVar6;
  param_1[0x2f] = uVar5;
  param_1[0x2e] = uVar4;
  uVar3 = *(undefined8 *)(param_2 + 0x1b0);
  uVar2 = *(undefined8 *)(param_2 + 0x1c8);
  uVar1 = *(undefined8 *)(param_2 + 0x1c0);
  uVar7 = *(undefined8 *)(param_2 + 0x198);
  uVar6 = *(undefined8 *)(param_2 + 400);
  uVar5 = *(undefined8 *)(param_2 + 0x1a8);
  uVar4 = *(undefined8 *)(param_2 + 0x1a0);
  param_1[0x39] = *(undefined8 *)(param_2 + 0x1b8);
  param_1[0x38] = uVar3;
  param_1[0x3b] = uVar2;
  param_1[0x3a] = uVar1;
  param_1[0x35] = uVar7;
  param_1[0x34] = uVar6;
  param_1[0x37] = uVar5;
  param_1[0x36] = uVar4;
  uVar3 = *(undefined8 *)(param_2 + 0x1f0);
  uVar2 = *(undefined8 *)(param_2 + 0x208);
  uVar1 = *(undefined8 *)(param_2 + 0x200);
  uVar7 = *(undefined8 *)(param_2 + 0x1d8);
  uVar6 = *(undefined8 *)(param_2 + 0x1d0);
  uVar5 = *(undefined8 *)(param_2 + 0x1e8);
  uVar4 = *(undefined8 *)(param_2 + 0x1e0);
  param_1[0x41] = *(undefined8 *)(param_2 + 0x1f8);
  param_1[0x40] = uVar3;
  param_1[0x43] = uVar2;
  param_1[0x42] = uVar1;
  param_1[0x3d] = uVar7;
  param_1[0x3c] = uVar6;
  param_1[0x3f] = uVar5;
  param_1[0x3e] = uVar4;
  *(undefined8 *)((long)param_1 + 0x263) = 0;
  *(undefined8 *)((long)param_1 + 0x25b) = 0;
  param_1[0x45] = 0;
  param_1[0x44] = 0;
  param_1[0x47] = 0;
  param_1[0x46] = 0;
  param_1[0x49] = 0;
  param_1[0x48] = 0;
  param_1[0x4b] = 0;
  param_1[0x4a] = 0;
  FUN_001367d8(param_1,0);
  return 0;
}



/* ------------------------------------------------------------
 * 00135dc0  FUN_00135dc0
 * undefined FUN_00135dc0()
 * ------------------------------------------------------------ */

undefined8 FUN_00135dc0(long *param_1,undefined4 param_2,undefined8 *param_3)

{
  ulong uVar1;
  undefined8 uVar2;
  
  uVar1 = (**(code **)(*param_1 + 0x10))();
  if ((uVar1 & 1) == 0) {
    return 0xffffe672;
  }
  uVar2 = (**(code **)(*param_1 + 0x18))(param_1,param_2);
  *param_3 = uVar2;
  return 0;
}



/* ------------------------------------------------------------
 * 00135e3c  FUN_00135e3c
 * undefined FUN_00135e3c()
 * ------------------------------------------------------------ */

undefined8 FUN_00135e3c(long *param_1,int param_2,undefined8 param_3)

{
  ulong uVar1;
  long lVar2;
  undefined1 auStack_78 [32];
  long local_58;
  
  uVar1 = (**(code **)(*param_1 + 0x10))();
  if ((uVar1 & 1) == 0) {
    return 0xffffe672;
  }
  (**(code **)(*param_1 + 0x20))(param_1,param_2,param_3);
  if (param_2 == -1) {
    (**(code **)(*param_1 + 0x48))(param_1,auStack_78);
    (**(code **)(*param_1 + 0x68))(param_1,0);
    if (local_58 != 0) {
      lVar2 = (**(code **)(*param_1 + 0x18))(param_1,0xfffffffe);
      (**(code **)(*param_1 + 0x20))(param_1,0xfffffffe,local_58 + lVar2);
    }
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00135f28  FUN_00135f28
 * undefined FUN_00135f28()
 * ------------------------------------------------------------ */

void FUN_00135f28(long *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00135f38. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 0x40))(param_1,0);
  return;
}



/* ------------------------------------------------------------
 * 00135f3c  FUN_00135f3c
 * undefined FUN_00135f3c()
 * ------------------------------------------------------------ */

void FUN_00135f3c(long *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00135f4c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 0x40))(param_1,1);
  return;
}



/* ------------------------------------------------------------
 * 00135f50  FUN_00135f50
 * undefined FUN_00135f50()
 * ------------------------------------------------------------ */

undefined4 FUN_00135f50(long *param_1,long param_2)

{
  undefined4 uVar1;
  
  (**(code **)(*param_1 + 0x48))();
  uVar1 = 0xffffe66b;
  if (*(long *)(param_2 + 8) != 0) {
    uVar1 = 0;
  }
  return uVar1;
}



/* ------------------------------------------------------------
 * 00135f90  FUN_00135f90
 * undefined FUN_00135f90()
 * ------------------------------------------------------------ */

undefined *
FUN_00135f90(undefined8 param_1,uint *param_2,undefined8 *param_3,long *param_4,ulong param_5)

{
  byte bVar1;
  uint *puVar2;
  long lVar3;
  long lVar4;
  long lVar5;
  undefined8 uVar6;
  undefined *puVar7;
  long lVar8;
  ulong uVar9;
  uint *puVar10;
  uint *local_48;
  
  puVar10 = param_2 + 1;
  uVar9 = (ulong)*param_2;
  if (*param_2 == 0xffffffff) {
    uVar9 = *(ulong *)(param_2 + 1);
    puVar10 = param_2 + 3;
  }
  if (uVar9 == 0) {
    puVar7 = &UNK_0010a4d0;
  }
  else if (*puVar10 == 0) {
    puVar7 = &UNK_0010ab5b;
  }
  else {
    lVar8 = (long)puVar10 - (ulong)*puVar10;
    if ((param_5 & 1) == 0) {
      puVar7 = (undefined *)FUN_00136128(param_1,lVar8,param_4);
      if (puVar7 != (undefined *)0x0) {
        return puVar7;
      }
    }
    else if (*param_4 != lVar8) {
      return &UNK_0010b68d;
    }
    lVar8 = (long)puVar10 + uVar9;
    local_48 = puVar10 + 1;
    lVar3 = FUN_00137d00(param_1,&local_48,lVar8,(char)param_4[3],0);
    lVar4 = FUN_00137d00(param_1,&local_48,lVar8,*(byte *)(param_4 + 3) & 0xf,0);
    bVar1 = *(byte *)((long)param_4 + 0x31);
    param_3[5] = 0;
    puVar10 = local_48;
    if ((bVar1 & 1) != 0) {
      lVar5 = FUN_0013808c(&local_48,lVar8);
      puVar2 = local_48;
      puVar10 = (uint *)((long)local_48 + lVar5);
      if ((*(byte *)((long)param_4 + 0x19) != 0xff) &&
         (lVar5 = FUN_00137d00(param_1,&local_48,lVar8,*(byte *)((long)param_4 + 0x19) & 0xf,0),
         lVar5 != 0)) {
        local_48 = puVar2;
        uVar6 = FUN_00137d00(param_1,&local_48,lVar8,*(undefined1 *)((long)param_4 + 0x19),0);
        param_3[5] = uVar6;
      }
    }
    puVar7 = (undefined *)0x0;
    param_3[2] = puVar10;
    param_3[3] = lVar3;
    *param_3 = param_2;
    param_3[1] = lVar8 - (long)param_2;
    param_3[4] = lVar4 + lVar3;
  }
  return puVar7;
}



/* ------------------------------------------------------------
 * 00136128  FUN_00136128
 * undefined FUN_00136128()
 * ------------------------------------------------------------ */

undefined * FUN_00136128(undefined8 param_1,uint *param_2,long *param_3)

{
  byte *pbVar1;
  byte bVar2;
  uint uVar3;
  undefined1 uVar4;
  undefined4 uVar5;
  undefined *puVar6;
  long lVar7;
  uint *puVar8;
  byte *pbVar9;
  byte *pbVar10;
  ulong uVar11;
  ulong uVar12;
  byte *pbVar13;
  byte *pbVar14;
  uint uVar15;
  byte *pbVar16;
  byte *local_48;
  
  *(undefined2 *)((long)param_3 + 0x33) = 0;
  param_3[4] = 0;
  param_3[5] = 0;
  *(undefined2 *)(param_3 + 6) = 0;
  *param_3 = (long)param_2;
  *(undefined4 *)(param_3 + 3) = 0xff00;
  puVar8 = param_2 + 1;
  uVar11 = (ulong)*param_2;
  if (*param_2 == 0xffffffff) {
    uVar11 = *(ulong *)(param_2 + 1);
    puVar8 = param_2 + 3;
    pbVar1 = (byte *)(uVar11 + (long)puVar8);
  }
  else {
    pbVar1 = (byte *)((long)puVar8 + uVar11);
  }
  if (uVar11 == 0) {
    puVar6 = (undefined *)0x0;
  }
  else if (*puVar8 == 0) {
    uVar3 = puVar8[1];
    if (((byte)uVar3 & 0xfd) == 1) {
      pbVar16 = (byte *)((long)puVar8 + 5);
      pbVar9 = pbVar16;
      do {
        local_48 = pbVar9 + 1;
        bVar2 = *pbVar9;
        pbVar9 = local_48;
      } while (bVar2 != 0);
      uVar5 = FUN_0013808c(&local_48,pbVar1);
      uVar12 = 0;
      uVar11 = 0xfffffffffffffff9;
      *(undefined4 *)(param_3 + 5) = uVar5;
      pbVar9 = local_48;
      pbVar13 = local_48;
      do {
        pbVar10 = pbVar9;
        if (pbVar13 == pbVar1) {
          fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
          fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
          abort();
        }
        pbVar14 = pbVar13 + 1;
        bVar2 = *pbVar13;
        uVar11 = uVar11 + 7;
        pbVar9 = pbVar10 + 1;
        uVar12 = ((ulong)bVar2 & 0x7f) << (uVar11 & 0x3f) | uVar12;
        pbVar13 = pbVar14;
      } while ((char)bVar2 < '\0');
      uVar15 = (uint)(-1L << ((ulong)((int)uVar11 + 7) & 0x3f));
      if (0x38 < uVar11 || bVar2 < 0x40) {
        uVar15 = 0;
      }
      *(uint *)((long)param_3 + 0x2c) = (uint)uVar12 | uVar15;
      if ((byte)uVar3 == 1) {
        local_48 = pbVar10 + 2;
        *(byte *)((long)param_3 + 0x32) = *pbVar14;
        bVar2 = *pbVar16;
      }
      else {
        local_48 = pbVar9;
        uVar4 = FUN_0013808c(&local_48,pbVar1);
        *(undefined1 *)((long)param_3 + 0x32) = uVar4;
        bVar2 = *pbVar16;
      }
      if (bVar2 == 0x7a) {
        FUN_0013808c(&local_48,pbVar1);
LAB_001362a8:
        bVar2 = *pbVar16;
        if (bVar2 < 0x50) {
          if (bVar2 < 0x47) {
            if (bVar2 != 0x42) {
              if (bVar2 != 0) goto LAB_00136348;
              goto LAB_0013638c;
            }
            *(undefined1 *)((long)param_3 + 0x33) = 1;
            pbVar16 = pbVar16 + 1;
            goto LAB_001362a8;
          }
          if (bVar2 == 0x47) {
            *(undefined1 *)((long)param_3 + 0x34) = 1;
            goto LAB_00136348;
          }
          if (bVar2 == 0x4c) {
            pbVar16 = pbVar16 + 1;
            *(byte *)((long)param_3 + 0x19) = *local_48;
            local_48 = local_48 + 1;
            goto LAB_001362a8;
          }
        }
        else if (bVar2 < 0x53) {
          if (bVar2 == 0x50) {
            bVar2 = *local_48;
            *(byte *)((long)param_3 + 0x1a) = bVar2;
            *(char *)((long)param_3 + 0x1b) = (char)(local_48 + 1) - (char)param_2;
            local_48 = local_48 + 1;
            lVar7 = FUN_00137d00(param_1,&local_48,pbVar1,bVar2,0);
            param_3[4] = lVar7;
            pbVar16 = pbVar16 + 1;
            goto LAB_001362a8;
          }
          if (bVar2 == 0x52) {
            pbVar16 = pbVar16 + 1;
            *(byte *)(param_3 + 3) = *local_48;
            local_48 = local_48 + 1;
            goto LAB_001362a8;
          }
        }
        else {
          if (bVar2 == 0x53) {
            *(undefined1 *)(param_3 + 6) = 1;
            pbVar16 = pbVar16 + 1;
            goto LAB_001362a8;
          }
          if (bVar2 == 0x7a) {
            *(undefined1 *)((long)param_3 + 0x31) = 1;
            pbVar16 = pbVar16 + 1;
            goto LAB_001362a8;
          }
        }
LAB_00136348:
        pbVar16 = pbVar16 + 1;
        goto LAB_001362a8;
      }
LAB_0013638c:
      puVar6 = (undefined *)0x0;
      param_3[1] = (long)pbVar1 - *param_3;
      param_3[2] = (long)local_48;
    }
    else {
      puVar6 = &UNK_0010a28a;
    }
  }
  else {
    puVar6 = &UNK_0010b627;
  }
  return puVar6;
}



/* ------------------------------------------------------------
 * 001363f8  FUN_001363f8
 * undefined FUN_001363f8()
 * ------------------------------------------------------------ */

void FUN_001363f8(void)

{
  return;
}



/* ------------------------------------------------------------
 * 00136400  FUN_00136400
 * undefined FUN_00136400()
 * ------------------------------------------------------------ */

bool FUN_00136400(undefined8 param_1,uint param_2)

{
  if (0xfffffffd < param_2) {
    return true;
  }
  if (0x5f < param_2) {
    return false;
  }
  if (param_2 == 0x22) {
    return true;
  }
  return param_2 - 0x40 < 0xffffffe1;
}



/* ------------------------------------------------------------
 * 00136444  FUN_00136444
 * undefined FUN_00136444()
 * ------------------------------------------------------------ */

undefined8 FUN_00136444(long param_1,uint param_2)

{
  if ((int)param_2 < 0x1e) {
    if (param_2 == 0xfffffffe) {
LAB_001364ac:
      return *(undefined8 *)(param_1 + 0x108);
    }
    if (param_2 == 0xffffffff) goto LAB_001364a0;
    if (param_2 == 0x1d) {
      return *(undefined8 *)(param_1 + 0xf8);
    }
  }
  else if ((int)param_2 < 0x20) {
    if (param_2 == 0x1e) {
      return *(undefined8 *)(param_1 + 0x100);
    }
    if (param_2 == 0x1f) goto LAB_001364ac;
  }
  else {
    if (param_2 == 0x22) {
      return *(undefined8 *)(param_1 + 0x118);
    }
    if (param_2 == 0x20) {
LAB_001364a0:
      return *(undefined8 *)(param_1 + 0x110);
    }
  }
  if (0x1c < param_2) {
    fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
    fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
    abort();
  }
  return *(undefined8 *)(param_1 + 0x10 + (ulong)param_2 * 8);
}



/* ------------------------------------------------------------
 * 00136610  FUN_00136610
 * undefined FUN_00136610()
 * ------------------------------------------------------------ */

undefined1  [16] FUN_00136610(long param_1,int param_2)

{
  undefined1 auVar1 [16];
  
  auVar1._0_8_ = *(ulong *)(param_1 + (long)param_2 * 8 + -0xe0);
  auVar1._8_8_ = 0;
  return auVar1;
}



/* ------------------------------------------------------------
 * 00136620  FUN_00136620
 * undefined FUN_00136620()
 * ------------------------------------------------------------ */

void FUN_00136620(undefined8 param_1,long param_2,int param_3)

{
  *(undefined8 *)(param_2 + (long)param_3 * 8 + -0xe0) = param_1;
  return;
}



/* ------------------------------------------------------------
 * 00136630  FUN_00136630
 * undefined FUN_00136630()
 * ------------------------------------------------------------ */

ulong FUN_00136630(long *param_1,uint param_2)

{
  undefined8 uVar1;
  ulong uVar2;
  long lVar3;
  long lVar4;
  long *plVar5;
  long lVar6;
  
  if ((*(byte *)(param_1 + 0x4d) & 1) != 0) {
    return 0;
  }
  if (*(char *)((long)param_1 + 0x26a) == '\x01') {
    lVar3 = param_1[0x21];
    lVar4 = 0;
    plVar5 = (long *)(lVar3 + 0x138);
    do {
      lVar6 = *plVar5;
      if ((int)lVar4 == 0x1e) {
        param_1[0x20] = lVar6;
      }
      else if ((int)lVar4 == 0x1d) {
        param_1[0x1f] = lVar6;
      }
      else {
        param_1[lVar4 + 2] = lVar6;
      }
      lVar4 = lVar4 + 1;
      plVar5 = plVar5 + 1;
    } while (lVar4 != 0x1f);
    param_1[0x21] = *(long *)(lVar3 + 0x230);
    lVar4 = *(long *)(lVar3 + 0x238);
    *(undefined1 *)((long)param_1 + 0x269) = 1;
    param_1[0x22] = lVar4;
  }
  else {
    lVar4 = param_1[1];
    uVar1 = (**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
    uVar2 = FUN_00136a34(lVar4,uVar1,param_1[0x4b],param_1 + 2,(long)param_1 + 0x269,param_2 & 1);
    if ((int)uVar2 != 1) {
      return uVar2;
    }
  }
  (**(code **)(*param_1 + 0x68))(param_1,1);
  return (ulong)(*(byte *)(param_1 + 0x4d) ^ 1);
}



/* ------------------------------------------------------------
 * 0013674c  FUN_0013674c
 * undefined FUN_0013674c()
 * ------------------------------------------------------------ */

void FUN_0013674c(long param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  if (*(char *)(param_1 + 0x268) == '\x01') {
    param_2[8] = 0;
    param_2[1] = 0;
    *param_2 = 0;
    param_2[3] = 0;
    param_2[2] = 0;
    param_2[5] = 0;
    param_2[4] = 0;
    param_2[7] = 0;
    param_2[6] = 0;
    return;
  }
  uVar1 = *(undefined8 *)(param_1 + 0x220);
  param_2[1] = *(undefined8 *)(param_1 + 0x228);
  *param_2 = uVar1;
  uVar6 = *(undefined8 *)(param_1 + 0x248);
  uVar5 = *(undefined8 *)(param_1 + 0x240);
  uVar2 = *(undefined8 *)(param_1 + 600);
  uVar1 = *(undefined8 *)(param_1 + 0x250);
  uVar4 = *(undefined8 *)(param_1 + 0x238);
  uVar3 = *(undefined8 *)(param_1 + 0x230);
  param_2[8] = *(undefined8 *)(param_1 + 0x260);
  param_2[5] = uVar6;
  param_2[4] = uVar5;
  param_2[7] = uVar2;
  param_2[6] = uVar1;
  param_2[3] = uVar4;
  param_2[2] = uVar3;
  return;
}



/* ------------------------------------------------------------
 * 00136794  FUN_00136794
 * undefined FUN_00136794()
 * ------------------------------------------------------------ */

void FUN_00136794(long param_1)

{
  FUN_001395a4(param_1 + 0x10);
  return;
}



/* ------------------------------------------------------------
 * 001367a0  FUN_001367a0
 * undefined FUN_001367a0()
 * ------------------------------------------------------------ */

undefined1 FUN_001367a0(long param_1)

{
  return *(undefined1 *)(param_1 + 0x269);
}



/* ------------------------------------------------------------
 * 001367ac  FUN_001367ac
 * undefined FUN_001367ac()
 * ------------------------------------------------------------ */

undefined8 FUN_001367ac(long *param_1)

{
  (**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
  return 0;
}



/* ------------------------------------------------------------
 * 001367b0  FUN_001367b0
 * undefined FUN_001367b0()
 * ------------------------------------------------------------ */

undefined8 FUN_001367b0(long *param_1)

{
  (**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
  return 0;
}



/* ------------------------------------------------------------
 * 001367d8  FUN_001367d8
 * undefined FUN_001367d8()
 * ------------------------------------------------------------ */

void FUN_001367d8(long *param_1,ulong param_2)

{
  int iVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  ulong uVar5;
  int *piVar6;
  int *piVar7;
  undefined1 auStack_6f8 [32];
  long local_6d8;
  long local_6c0;
  undefined4 uStack_6b8;
  long local_6a8;
  long lStack_6a0;
  long local_698;
  undefined1 auStack_690 [16];
  long local_680;
  long local_660;
  undefined1 *puStack_658;
  ulong local_650;
  
  *(undefined1 *)((long)param_1 + 0x26a) = 0;
  lVar3 = (**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
  if (lVar3 != 0) {
    local_660 = param_1[1];
    puStack_658 = auStack_690;
    uVar5 = (lVar3 - (param_2 & 1)) + (ulong)*(byte *)((long)param_1 + 0x269);
    local_650 = uVar5;
    iVar2 = dl_iterate_phdr(FUN_00138eec,&local_660);
    if (((iVar2 != 0) && (local_680 != 0)) &&
       (uVar4 = FUN_00138c18(param_1,uVar5,auStack_690,0), (uVar4 & 1) != 0)) {
      return;
    }
    pthread_rwlock_rdlock(0x1455f4);
    for (uVar4 = uRam00000000001452e0; uVar4 < uRam00000000001452e8; uVar4 = uVar4 + 0x20) {
      if ((*(ulong *)(uVar4 + 8) <= uVar5) && (uVar5 < *(ulong *)(uVar4 + 0x10))) {
        lVar3 = *(long *)(uVar4 + 0x18);
        pthread_rwlock_unlock(0x1455f4);
        if ((lVar3 != 0) &&
           (lVar3 = FUN_00135f90(param_1[1],lVar3,&local_6c0,auStack_6f8,0), lVar3 == 0)) {
          memset(&local_660,0,0x620);
          uVar5 = FUN_00136ee4(param_1[1],&local_6c0,auStack_6f8,uVar5,4,&local_660);
          if ((uVar5 & 1) != 0) {
            param_1[0x49] = 0;
            param_1[0x46] = local_698;
            param_1[0x47] = local_6d8;
            param_1[0x48] = local_650 & 0xffffffff;
            *(undefined4 *)(param_1 + 0x4a) = 0x3000000;
            param_1[0x45] = lStack_6a0;
            param_1[0x44] = local_6a8;
            param_1[0x4c] = 0;
            param_1[0x4b] = local_6c0;
            *(undefined4 *)((long)param_1 + 0x254) = uStack_6b8;
            return;
          }
        }
        goto LAB_00136958;
      }
    }
    pthread_rwlock_unlock(0x1455f4);
LAB_00136958:
    piVar6 = (int *)(**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
    if (piVar6 != (int *)0x0) {
      piVar7 = (int *)__errno();
      iVar2 = *piVar7;
      syscall(0x87,0xffffffff,piVar6,0,8);
      iVar1 = *piVar7;
      *piVar7 = iVar2;
      if (((iVar1 != 0xe) && (*piVar6 == -0x2d7fee98)) && (piVar6[1] == -0x2bffffff)) {
        param_1[0x4c] = 0;
        param_1[0x45] = (long)(piVar6 + 1);
        param_1[0x44] = (long)piVar6;
        *(undefined1 *)((long)param_1 + 0x26a) = 1;
        param_1[0x49] = 0;
        param_1[0x48] = 0;
        param_1[0x4b] = 0;
        param_1[0x4a] = 0;
        param_1[0x47] = 0;
        param_1[0x46] = 0;
        return;
      }
    }
  }
  *(undefined1 *)(param_1 + 0x4d) = 1;
  return;
}



/* ------------------------------------------------------------
 * 00136a1c  FUN_00136a1c
 * undefined FUN_00136a1c()
 * ------------------------------------------------------------ */

void FUN_00136a1c(undefined8 param_1,undefined4 param_2)

{
  FUN_00139574(param_2);
  return;
}



/* ------------------------------------------------------------
 * 00136a28  FUN_00136a28
 * undefined FUN_00136a28()
 * ------------------------------------------------------------ */

long FUN_00136a28(long param_1)

{
  return param_1 + 0x10;
}



/* ------------------------------------------------------------
 * 00136a34  FUN_00136a34
 * undefined FUN_00136a34()
 * ------------------------------------------------------------ */

undefined8
FUN_00136a34(undefined8 param_1,undefined8 param_2,undefined8 param_3,long param_4,
            undefined1 *param_5,ulong param_6)

{
  bool bVar1;
  int iVar2;
  undefined8 uVar3;
  uint uVar4;
  long lVar5;
  ulong uVar6;
  ulong *puVar7;
  ulong uVar8;
  long *plVar9;
  int *piVar10;
  ulong uVar11;
  undefined1 auStack_d38 [528];
  undefined1 auStack_b28 [288];
  ulong local_a08 [96];
  undefined1 auStack_708 [24];
  int local_6f0 [2];
  long local_6e8 [67];
  undefined8 local_4d0;
  ulong uStack_4c8;
  undefined1 auStack_e8 [48];
  undefined1 local_b8;
  byte local_b6;
  char local_b4;
  undefined1 auStack_b0 [48];
  undefined8 local_80;
  ulong uStack_78;
  
  lVar5 = FUN_00135f90(param_1,param_3,auStack_b0,auStack_e8,0);
  if (lVar5 == 0) {
    memset(auStack_708,0,0x620);
    uVar6 = FUN_00136ee4(param_1,auStack_b0,auStack_e8,param_2,4,auStack_708);
    if ((uVar6 & 1) != 0) {
      uVar6 = FUN_001379bc(param_1,auStack_708,param_4);
      if (((param_6 & 1) != 0) && (local_b4 == '\x01')) {
        for (uVar8 = *(ulong *)(param_4 + 0xf8) & 0xfffffffffffffff0; uVar8 < uVar6;
            uVar8 = uVar8 + 0x10) {
        }
      }
      memcpy(local_a08 + 0x1e,param_4,0x210);
      uVar8 = 0;
      lVar5 = 0;
      piVar10 = local_6f0;
      local_a08[0x3d] = uVar6;
      do {
        iVar2 = *piVar10;
        if (iVar2 == 0) {
          if (uVar8 == local_b6) {
            if (local_b6 < 0x1f) {
              plVar9 = (long *)(param_4 + 0xe8);
              if ((local_b6 != 0x1d) && (plVar9 = (long *)(param_4 + 0xf0), local_b6 != 0x1e))
              goto LAB_00136ce8;
            }
            else {
              plVar9 = (long *)(param_4 + 0x108);
              if ((local_b6 != 0x22) &&
                 ((plVar9 = (long *)(param_4 + 0x100), local_b6 != 0x20 &&
                  (plVar9 = (long *)(param_4 + 0xf8), local_b6 != 0x1f)))) {
LAB_00136ce8:
                if (0x1c < local_b6) {
                  fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
                  fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                plVar9 = (long *)(param_4 + (ulong)local_b6 * 8);
              }
            }
            lVar5 = *plVar9;
          }
        }
        else {
          uVar4 = (uint)uVar8;
          if ((uVar4 & 0x60) == 0x40) {
            if (iVar2 < 5) {
              uVar11 = 0;
              if (iVar2 != 1) {
                if (iVar2 != 2) goto LAB_00136e48;
                uVar11 = *(ulong *)(*(long *)(piVar10 + 2) + uVar6);
              }
            }
            else if (iVar2 == 5) {
              uVar11 = *(ulong *)(param_4 + 0x110 +
                                 ((*(long *)(piVar10 + 2) << 0x20) + -0x4000000000 >> 0x1d));
            }
            else {
              if (iVar2 != 6) {
LAB_00136e48:
                fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a121,&UNK_0010a8ea);
                fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
                abort();
              }
              puVar7 = (ulong *)FUN_00138254(*(undefined8 *)(piVar10 + 2),param_1,param_4,uVar6);
              uVar11 = *puVar7;
            }
            local_a08[uVar8] = uVar11;
          }
          else if (uVar8 == local_b6) {
            lVar5 = FUN_00137af0(param_1,param_4,uVar6,piVar10);
          }
          else if (uVar8 == 0x22) {
            local_a08[0x3f] = FUN_00137af0(param_1,param_4,uVar6,piVar10);
          }
          else {
            if (0x20 < uVar8) {
              return 0xffffe672;
            }
            uVar11 = FUN_00137af0(param_1,param_4,uVar6,piVar10);
            if ((int)uVar4 < 0x1f) {
              if (uVar4 == 0x1d) {
                local_a08[0x3b] = uVar11;
              }
              else {
                if (uVar4 != 0x1e) goto LAB_00136d14;
                local_a08[0x3c] = uVar11;
              }
            }
            else if (uVar4 == 0x1f) {
              local_a08[0x3d] = uVar11;
            }
            else if (uVar4 == 0x20) {
              local_a08[0x3e] = uVar11;
            }
            else {
LAB_00136d14:
              if (0x1c < uVar8) {
                fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010af90,&UNK_0010a6ac);
                fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
                abort();
              }
              local_a08[uVar8 + 0x1e] = uVar11;
            }
          }
        }
        uVar8 = uVar8 + 1;
        piVar10 = piVar10 + 4;
        if (uVar8 == 0x60) {
          *param_5 = local_b8;
          memcpy(auStack_b28,param_4,0x210);
          uStack_78 = uStack_4c8;
          local_80 = local_4d0;
          uVar3 = local_80;
          local_80._0_4_ = (int)local_4d0;
          bVar1 = (int)local_80 != 0;
          uVar8 = uStack_4c8;
          if (bVar1) {
            local_80 = uVar3;
            uVar8 = FUN_00137af0(param_1,auStack_b28,uVar6,&local_80);
          }
          if (((uVar8 & 1) != 0) && (lVar5 != 0)) {
            do {
              memcpy(auStack_d38,param_4,0x210);
              uStack_78 = uStack_4c8;
              local_80 = local_4d0;
              uVar3 = local_80;
              local_80._0_4_ = (int)local_4d0;
              if ((int)local_80 == 0) {
                uVar4 = (uint)uStack_4c8;
              }
              else {
                local_80 = uVar3;
                uVar4 = FUN_00137af0(param_1,auStack_d38,uVar6,&local_80);
              }
            } while ((uVar4 >> 1 & 1) == 0);
          }
          local_a08[0x3e] = lVar5;
          memcpy(param_4,local_a08 + 0x1e,0x210);
          return 1;
        }
      } while( true );
    }
  }
  return 0xffffe66e;
}



/* ------------------------------------------------------------
 * 00136ee4  FUN_00136ee4
 * undefined FUN_00136ee4()
 * ------------------------------------------------------------ */

undefined8
FUN_00136ee4(undefined8 param_1,long *param_2,long *param_3,long param_4,int param_5,
            undefined4 *param_6)

{
  byte *pbVar1;
  byte bVar2;
  byte bVar3;
  undefined8 *puVar4;
  undefined4 uVar5;
  long lVar6;
  undefined *puVar7;
  undefined8 uVar8;
  uint uVar9;
  byte *pbVar10;
  ulong uVar11;
  byte *pbVar12;
  long lVar13;
  int iVar14;
  ulong uVar15;
  ulong uVar16;
  ulong uVar17;
  ulong uVar18;
  undefined8 *puVar19;
  ulong uVar20;
  long lVar21;
  undefined8 uVar22;
  undefined1 auStack_700 [8];
  undefined8 *local_6f8;
  undefined8 *puStack_6f0;
  undefined8 local_6e8;
  long *plStack_6e0;
  int local_6d4;
  undefined8 *local_6d0;
  undefined1 *local_6c8;
  undefined1 auStack_6a8 [544];
  undefined8 auStack_488 [125];
  byte *local_a0;
  ulong local_98 [7];
  
  puVar4 = (undefined8 *)auStack_700;
  lVar21 = 0;
  local_98[0] = param_3[2];
  local_98[1] = param_3[1] + *param_3;
  local_98[2] = 0xffffffffffffffff;
  local_98[3] = param_2[2];
  local_6d4 = param_5;
  local_6e8 = param_1;
  plStack_6e0 = param_2;
  local_98[4] = param_2[1] + *param_2;
  local_98[5] = param_4 - param_2[3];
  local_6d0 = (undefined8 *)0x0;
  local_6c8 = auStack_6a8;
  local_6f8 = auStack_488;
  puStack_6f0 = (undefined8 *)(param_6 + 0x8e);
  do {
    local_a0 = *(byte **)((long)local_98 + lVar21);
    pbVar1 = *(byte **)((long)local_98 + lVar21 + 8);
    uVar17 = *(ulong *)((long)local_98 + lVar21 + 0x10);
    if (local_a0 < pbVar1 && uVar17 != 0) {
      uVar18 = 0;
      pbVar12 = local_a0;
      do {
        puVar19 = local_6d0;
        pbVar10 = pbVar12 + 1;
        bVar2 = *pbVar12;
        local_a0 = pbVar10;
        switch((ulong)bVar2) {
        case 0:
          break;
        case 1:
          uVar18 = FUN_00137d00(local_6e8,&local_a0,pbVar1,(char)param_3[3],0);
          break;
        case 2:
          uVar9 = (uint)pbVar12[1];
          iVar14 = (int)param_3[5];
          local_a0 = pbVar12 + 2;
          goto code_r0x0013741c;
        case 3:
          uVar9 = (uint)*(ushort *)(pbVar12 + 1);
          iVar14 = (int)param_3[5];
          local_a0 = pbVar12 + 3;
          goto code_r0x0013741c;
        case 4:
          uVar9 = *(uint *)(pbVar12 + 1);
          iVar14 = (int)param_3[5];
          local_a0 = pbVar12 + 5;
code_r0x0013741c:
          uVar18 = uVar18 + iVar14 * uVar9;
          break;
        case 5:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          lVar6 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010a486;
            uVar8 = 0x46;
            goto code_r0x001378ac;
          }
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          lVar13 = (long)*(int *)((long)param_3 + 0x2c);
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
LAB_00137704:
          lVar6 = lVar6 * lVar13;
code_r0x00137708:
          uVar5 = 2;
          goto code_r0x0013770c;
        case 6:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010b02d;
code_r0x00137818:
            uVar8 = 0x47;
            goto code_r0x001378ac;
          }
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          if (*(char *)((long)puVar19 + 4) == '\x01') {
            uVar22 = *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8);
            uVar8 = *(undefined8 *)(local_6c8 + uVar20 * 0x10);
code_r0x001376b8:
            puVar19[1] = uVar22;
            *puVar19 = uVar8;
          }
          break;
        case 7:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010b5e3;
code_r0x001378a0:
            uVar8 = 0x40;
            goto code_r0x001378ac;
          }
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
          *(undefined4 *)puVar19 = 1;
          break;
        case 8:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010b924;
code_r0x00137884:
            uVar8 = 0x41;
            goto code_r0x001378ac;
          }
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
          *(undefined4 *)puVar19 = 0;
          break;
        case 9:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          uVar15 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010b49e;
            uVar8 = 0x3f;
            goto code_r0x001378ac;
          }
          if (0x5f < uVar15) {
            puVar7 = &UNK_0010aa05;
            goto code_r0x001378a0;
          }
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
          puVar19[1] = uVar15;
          *(undefined4 *)puVar19 = 5;
          break;
        case 10:
          puVar19 = (undefined8 *)((long)puVar4 + -0x630);
          *puVar19 = local_6d0;
          memcpy((undefined1 *)((long)puVar4 + -0x628),param_6,0x620);
          local_6d0 = puVar19;
          puVar4 = puVar19;
          break;
        case 0xb:
          if (local_6d0 == (undefined8 *)0x0) {
            return 0;
          }
          memcpy(param_6,local_6d0 + 1,0x620);
          local_6d0 = (undefined8 *)*puVar19;
          break;
        case 0xc:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          uVar5 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010a1b3;
            uVar8 = 0x3e;
            goto code_r0x001378ac;
          }
          *param_6 = (int)uVar20;
          param_6[1] = uVar5;
          break;
        case 0xd:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010b4de;
            goto code_r0x00137818;
          }
          *param_6 = (int)uVar20;
          break;
        case 0xe:
          uVar5 = FUN_0013808c(&local_a0,pbVar1);
          param_6[1] = uVar5;
          break;
        case 0xf:
          *param_6 = 0;
          *(byte **)(param_6 + 2) = pbVar10;
          goto code_r0x001375bc;
        case 0x10:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010aca4;
            goto code_r0x00137884;
          }
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
          uVar5 = 6;
code_r0x001375b4:
          *(undefined4 *)puVar19 = uVar5;
          puVar19[1] = local_a0;
code_r0x001375bc:
          lVar6 = FUN_0013808c(&local_a0,pbVar1);
          local_a0 = local_a0 + lVar6;
          break;
        case 0x11:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            puVar7 = &UNK_0010ad54;
            uVar8 = 0x49;
            goto code_r0x001378ac;
          }
          uVar11 = 0;
          uVar15 = 0xfffffffffffffff9;
          pbVar12 = local_a0;
          pbVar10 = local_a0;
          do {
            if (pbVar10 == pbVar1) {
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            bVar2 = *pbVar10;
            uVar15 = uVar15 + 7;
            pbVar12 = pbVar12 + 1;
            uVar11 = ((ulong)bVar2 & 0x7f) << (uVar15 & 0x3f) | uVar11;
            pbVar10 = pbVar10 + 1;
          } while ((char)bVar2 < '\0');
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          local_a0 = pbVar12;
          uVar16 = -1L << ((ulong)((int)uVar15 + 7) & 0x3f);
          iVar14 = *(int *)((long)param_3 + 0x2c);
          if (0x38 < uVar15 || bVar2 < 0x40) {
            uVar16 = 0;
          }
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
          uVar11 = uVar11 | uVar16;
          uVar5 = 2;
code_r0x00137564:
          *(undefined4 *)puVar19 = uVar5;
          puVar19[1] = uVar11 * (long)iVar14;
          break;
        case 0x12:
          uVar15 = FUN_0013808c(&local_a0,pbVar1);
          uVar11 = 0;
          uVar20 = 0xfffffffffffffff9;
          pbVar12 = local_a0;
          pbVar10 = local_a0;
          do {
            uVar16 = uVar20;
            if (pbVar10 == pbVar1) {
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            bVar2 = *pbVar10;
            uVar20 = uVar16 + 7;
            pbVar12 = pbVar12 + 1;
            uVar11 = ((ulong)bVar2 & 0x7f) << (uVar20 & 0x3f) | uVar11;
            pbVar10 = pbVar10 + 1;
          } while ((char)bVar2 < '\0');
          local_a0 = pbVar12;
          if (0x5f < uVar15) {
            puVar7 = &UNK_0010a378;
            goto code_r0x00137884;
          }
          uVar9 = (uint)(-1L << (uVar16 + 0xe & 0x3f));
          if (0x38 < uVar20 || bVar2 < 0x40) {
            uVar9 = 0;
          }
          iVar14 = *(int *)((long)param_3 + 0x2c);
          *param_6 = (int)uVar15;
          param_6[1] = iVar14 * ((uint)uVar11 | uVar9);
          break;
        case 0x13:
          uVar15 = 0;
          uVar20 = 0xfffffffffffffff9;
          pbVar12 = pbVar10;
          do {
            if (pbVar12 == pbVar1) {
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            bVar2 = *pbVar12;
            uVar20 = uVar20 + 7;
            pbVar10 = pbVar10 + 1;
            uVar15 = ((ulong)bVar2 & 0x7f) << (uVar20 & 0x3f) | uVar15;
            pbVar12 = pbVar12 + 1;
          } while ((char)bVar2 < '\0');
          local_a0 = pbVar10;
          uVar9 = (uint)(-1L << ((ulong)((int)uVar20 + 7) & 0x3f));
          if (0x38 < uVar20 || bVar2 < 0x40) {
            uVar9 = 0;
          }
          param_6[1] = *(int *)((long)param_3 + 0x2c) * ((uint)uVar15 | uVar9);
          break;
        case 0x14:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (0x5f < uVar20) {
            fprintf(0x1462f0,&UNK_0010a224,uVar20);
            goto code_r0x001378b4;
          }
          lVar6 = FUN_0013808c(&local_a0,pbVar1);
          puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
          iVar14 = *(int *)((long)param_3 + 0x2c);
          if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
            uVar8 = *puVar19;
            *(undefined1 *)((long)puVar19 + 4) = 1;
            *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
            *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
          }
          lVar6 = lVar6 * iVar14;
          uVar5 = 4;
code_r0x0013770c:
          *(undefined4 *)puVar19 = uVar5;
          puVar19[1] = lVar6;
          break;
        case 0x15:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (uVar20 < 0x60) {
            uVar11 = 0;
            uVar15 = 0xfffffffffffffff9;
            pbVar12 = local_a0;
            pbVar10 = local_a0;
            do {
              if (pbVar10 == pbVar1) {
                fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
                fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
                abort();
              }
              bVar2 = *pbVar10;
              uVar15 = uVar15 + 7;
              pbVar12 = pbVar12 + 1;
              uVar11 = ((ulong)bVar2 & 0x7f) << (uVar15 & 0x3f) | uVar11;
              pbVar10 = pbVar10 + 1;
            } while ((char)bVar2 < '\0');
            puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
            local_a0 = pbVar12;
            uVar16 = -1L << ((ulong)((int)uVar15 + 7) & 0x3f);
            iVar14 = *(int *)((long)param_3 + 0x2c);
            if (0x38 < uVar15 || bVar2 < 0x40) {
              uVar16 = 0;
            }
            if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
              uVar8 = *puVar19;
              *(undefined1 *)((long)puVar19 + 4) = 1;
              *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
              *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
            }
            uVar11 = uVar11 | uVar16;
            uVar5 = 4;
            goto code_r0x00137564;
          }
          puVar7 = &UNK_0010b795;
          uVar8 = 0x44;
          goto code_r0x001378ac;
        case 0x16:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (uVar20 < 0x60) {
            puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
            if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
              uVar8 = *puVar19;
              *(undefined1 *)((long)puVar19 + 4) = 1;
              *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
              *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
            }
            uVar5 = 7;
            goto code_r0x001375b4;
          }
          puVar7 = &UNK_0010b16f;
          uVar8 = 0x45;
          goto code_r0x001378ac;
        default:
          bVar3 = bVar2 >> 6;
          uVar20 = (ulong)bVar2 & 0x3f;
          if (bVar3 < 2) {
            if (bVar3 != 1) {
              return 0;
            }
            uVar18 = uVar18 + (uint)((int)param_3[5] * (int)uVar20);
          }
          else {
            if (bVar3 != 3) {
              lVar6 = FUN_0013808c(&local_a0,pbVar1);
              puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
              lVar13 = (long)*(int *)((long)param_3 + 0x2c);
              if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
                uVar8 = *puVar19;
                *(undefined1 *)((long)puVar19 + 4) = 1;
                *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
                *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
              }
              goto LAB_00137704;
            }
            puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
            if (*(char *)((long)puVar19 + 4) == '\x01') {
              uVar22 = *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8);
              uVar8 = *(undefined8 *)(local_6c8 + uVar20 * 0x10);
              goto code_r0x001376b8;
            }
          }
          break;
        case 0x2c:
          if ((*(byte *)(param_6 + 0x8f) & 1) == 0) {
            uVar22 = puStack_6f0[1];
            uVar8 = *puStack_6f0;
            *(undefined1 *)(param_6 + 0x8f) = 1;
            local_6f8[1] = uVar22;
            *local_6f8 = uVar8;
          }
          lVar6 = plStack_6e0[3];
          *(ulong *)(param_6 + 0x90) = *(ulong *)(param_6 + 0x90) ^ 3;
          *(ulong *)(param_6 + 0x186) = uVar18 + lVar6 + -4;
          break;
        case 0x2d:
          if (local_6d4 == 4) {
            if ((*(byte *)(param_6 + 0x8f) & 1) == 0) {
              uVar22 = puStack_6f0[1];
              uVar8 = *puStack_6f0;
              *(undefined1 *)(param_6 + 0x8f) = 1;
              local_6f8[1] = uVar22;
              *local_6f8 = uVar8;
            }
            *(ulong *)(param_6 + 0x90) = *(ulong *)(param_6 + 0x90) ^ 1;
          }
          break;
        case 0x2e:
          uVar5 = FUN_0013808c(&local_a0,pbVar1);
          param_6[4] = uVar5;
          break;
        case 0x2f:
          uVar20 = FUN_0013808c(&local_a0,pbVar1);
          if (uVar20 < 0x60) {
            lVar6 = FUN_0013808c(&local_a0,pbVar1);
            puVar19 = (undefined8 *)(param_6 + uVar20 * 4 + 6);
            iVar14 = *(int *)((long)param_3 + 0x2c);
            if ((*(byte *)((long)puVar19 + 4) & 1) == 0) {
              uVar8 = *puVar19;
              *(undefined1 *)((long)puVar19 + 4) = 1;
              *(undefined8 *)((long)(local_6c8 + uVar20 * 0x10) + 8) = puVar19[1];
              *(undefined8 *)(local_6c8 + uVar20 * 0x10) = uVar8;
            }
            lVar6 = -(lVar6 * iVar14);
            goto code_r0x00137708;
          }
          puVar7 = &UNK_0010b3d1;
          uVar8 = 0x53;
code_r0x001378ac:
          fwrite(puVar7,uVar8,1,0x1462f0);
code_r0x001378b4:
          fflush(0x1462f0);
          return 0;
        }
      } while ((local_a0 < pbVar1) && (pbVar12 = local_a0, uVar18 < uVar17));
    }
    lVar21 = lVar21 + 0x18;
    if (lVar21 == 0x30) {
      return 1;
    }
  } while( true );
}



/* ------------------------------------------------------------
 * 001379bc  FUN_001379bc
 * undefined FUN_001379bc()
 * ------------------------------------------------------------ */

long FUN_001379bc(undefined8 param_1,uint *param_2,long param_3)

{
  uint uVar1;
  long lVar2;
  
  uVar1 = *param_2;
  if ((int)uVar1 < 0x1e) {
    if ((int)uVar1 < 0) {
      if (uVar1 == 0xfffffffe) {
LAB_001379fc:
        return *(long *)(param_3 + 0xf8) + (long)(int)param_2[1];
      }
      if (uVar1 == 0xffffffff) goto LAB_00137a40;
    }
    else {
      if (uVar1 == 0) {
        lVar2 = FUN_00138254(*(undefined8 *)(param_2 + 2),param_1,param_3,0);
        return lVar2;
      }
      if (uVar1 == 0x1d) {
        return *(long *)(param_3 + 0xe8) + (long)(int)param_2[1];
      }
    }
  }
  else if ((int)uVar1 < 0x20) {
    if (uVar1 == 0x1e) {
      return *(long *)(param_3 + 0xf0) + (long)(int)param_2[1];
    }
    if (uVar1 == 0x1f) goto LAB_001379fc;
  }
  else {
    if (uVar1 == 0x22) {
      return *(long *)(param_3 + 0x108) + (long)(int)param_2[1];
    }
    if (uVar1 == 0x20) {
LAB_00137a40:
      return *(long *)(param_3 + 0x100) + (long)(int)param_2[1];
    }
  }
  if (0x1c < uVar1) {
    fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
    fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
    abort();
  }
  return *(long *)(param_3 + (ulong)uVar1 * 8) + (long)(int)param_2[1];
}



/* ------------------------------------------------------------
 * 00137af0  FUN_00137af0
 * undefined FUN_00137af0()
 * ------------------------------------------------------------ */

undefined8 FUN_00137af0(undefined8 param_1,long param_2,long param_3,int *param_4)

{
  int iVar1;
  undefined8 uVar2;
  undefined8 *puVar3;
  uint uVar4;
  
  iVar1 = *param_4;
  if (iVar1 < 5) {
    if (iVar1 == 1) {
      return 0;
    }
    if ((iVar1 == 2) || (iVar1 == 3)) {
      return *(undefined8 *)(*(long *)(param_4 + 2) + param_3);
    }
  }
  else {
    if (iVar1 == 5) {
      uVar4 = (uint)*(ulong *)(param_4 + 2);
      if ((int)uVar4 < 0x1e) {
        if (uVar4 == 0xfffffffe) {
LAB_00137c2c:
          return *(undefined8 *)(param_2 + 0xf8);
        }
        if (uVar4 == 0xffffffff) goto LAB_00137c14;
        if (uVar4 == 0x1d) {
          return *(undefined8 *)(param_2 + 0xe8);
        }
      }
      else if ((int)uVar4 < 0x20) {
        if (uVar4 == 0x1e) {
          return *(undefined8 *)(param_2 + 0xf0);
        }
        if (uVar4 == 0x1f) goto LAB_00137c2c;
      }
      else {
        if (uVar4 == 0x22) {
          return *(undefined8 *)(param_2 + 0x108);
        }
        if (uVar4 == 0x20) {
LAB_00137c14:
          return *(undefined8 *)(param_2 + 0x100);
        }
      }
      if (0x1c < uVar4) {
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      }
      return *(undefined8 *)(param_2 + (*(ulong *)(param_4 + 2) & 0x1f) * 8);
    }
    if (iVar1 == 6) {
      puVar3 = (undefined8 *)FUN_00138254(*(undefined8 *)(param_4 + 2),param_1,param_2,param_3);
      return *puVar3;
    }
    if (iVar1 == 7) {
      uVar2 = FUN_00138254(*(undefined8 *)(param_4 + 2),param_1,param_2,param_3);
      return uVar2;
    }
  }
  fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010aa76,&UNK_0010a6c7);
  fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 00137d00  FUN_00137d00
 * undefined FUN_00137d00()
 * ------------------------------------------------------------ */

/* WARNING: Type propagation algorithm not settling */

undefined8 * FUN_00137d00(undefined8 param_1,long *param_2,ulong *param_3,uint param_4,long param_5)

{
  uint uVar1;
  byte bVar2;
  undefined8 *puVar3;
  ulong uVar4;
  ulong *puVar5;
  ulong uVar6;
  ulong *puVar7;
  ulong uVar8;
  ulong *puVar9;
  
  uVar1 = param_4 & 0xf;
  puVar9 = (ulong *)*param_2;
  if (uVar1 < 4) {
    if (uVar1 < 2) {
      if ((param_4 & 0xf) == 0) goto LAB_00137e4c;
      if (uVar1 != 1) {
LAB_00138058:
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b7da,&UNK_0010ae0e);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      }
      puVar3 = (undefined8 *)FUN_0013808c(param_2,param_3);
    }
    else if (uVar1 == 2) {
      puVar3 = (undefined8 *)(ulong)(ushort)*puVar9;
      *param_2 = (long)puVar9 + 2;
    }
    else {
      if (uVar1 != 3) goto LAB_00138058;
      puVar3 = (undefined8 *)(ulong)(uint)*puVar9;
      *param_2 = (long)((long)puVar9 + 4);
    }
  }
  else if (uVar1 < 10) {
    if (uVar1 == 4) {
LAB_00137e4c:
      puVar3 = (undefined8 *)*puVar9;
      *param_2 = (long)(puVar9 + 1);
    }
    else {
      if (uVar1 != 9) goto LAB_00138058;
      uVar4 = 0;
      uVar6 = 0xfffffffffffffff9;
      puVar5 = puVar9;
      puVar7 = puVar9;
      do {
        if (puVar7 == param_3) {
          fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
          fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
          abort();
        }
        bVar2 = (byte)*puVar7;
        uVar6 = uVar6 + 7;
        puVar5 = (ulong *)((long)puVar5 + 1);
        uVar4 = ((ulong)bVar2 & 0x7f) << (uVar6 & 0x3f) | uVar4;
        puVar7 = (ulong *)((long)puVar7 + 1);
      } while ((char)bVar2 < '\0');
      uVar8 = -1L << ((ulong)((int)uVar6 + 7) & 0x3f);
      *param_2 = (long)puVar5;
      if (0x38 < uVar6 || bVar2 < 0x40) {
        uVar8 = 0;
      }
      puVar3 = (undefined8 *)(uVar4 | uVar8);
    }
  }
  else if (uVar1 == 10) {
    puVar3 = (undefined8 *)(long)(short)*puVar9;
    *param_2 = (long)puVar9 + 2;
  }
  else {
    if (uVar1 != 0xb) {
      if (uVar1 != 0xc) goto LAB_00138058;
      goto LAB_00137e4c;
    }
    puVar3 = (undefined8 *)(long)(int)(uint)*puVar9;
    *param_2 = (long)((long)puVar9 + 4);
  }
  uVar1 = (param_4 & 0xff) >> 4 & 7;
  if (uVar1 < 2) {
    if (uVar1 != 0) {
      if (uVar1 != 1) goto LAB_00138024;
      puVar3 = (undefined8 *)((long)puVar3 + (long)puVar9);
    }
LAB_00137ed8:
    if ((param_4 >> 7 & 1) == 0) {
      return puVar3;
    }
    return (undefined8 *)*puVar3;
  }
  if (uVar1 < 4) {
    if (uVar1 == 3) {
      if (param_5 == 0) {
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b7da,&UNK_0010b2dd);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      }
      puVar3 = (undefined8 *)((long)puVar3 + param_5);
      goto LAB_00137ed8;
    }
    if (uVar1 == 2) {
      fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b7da,&UNK_0010b075);
      fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
      abort();
    }
  }
  else {
    if (uVar1 == 4) {
      fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b7da,&UNK_0010a062);
      fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
      abort();
    }
    if (uVar1 == 5) {
      fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b7da,&UNK_0010aa46);
      fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
      abort();
    }
  }
LAB_00138024:
  fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010b7da,&UNK_0010ae0e);
  fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 0013808c  FUN_0013808c
 * undefined FUN_0013808c()
 * ------------------------------------------------------------ */

ulong FUN_0013808c(long *param_1,byte *param_2)

{
  byte bVar1;
  ulong uVar2;
  byte *pbVar3;
  byte *pbVar4;
  
  pbVar3 = (byte *)*param_1;
  if (pbVar3 != param_2) {
    pbVar4 = pbVar3 + 1;
    uVar2 = (ulong)*pbVar3 & 0x7f;
    if (-1 < (char)*pbVar3) {
LAB_001380bc:
      *param_1 = (long)pbVar4;
      return uVar2;
    }
    if (pbVar4 != param_2) {
      uVar2 = uVar2 | (ulong)((int)(char)pbVar3[1] & 0x7f) << 7;
      pbVar4 = pbVar3 + 2;
      if (-1 < (char)pbVar3[1]) goto LAB_001380bc;
      if (pbVar4 != param_2) {
        uVar2 = uVar2 | (ulong)((int)(char)pbVar3[2] & 0x7f) << 0xe;
        pbVar4 = pbVar3 + 3;
        if (-1 < (char)pbVar3[2]) goto LAB_001380bc;
        if (pbVar4 != param_2) {
          uVar2 = uVar2 | (ulong)((int)(char)pbVar3[3] & 0x7f) << 0x15;
          pbVar4 = pbVar3 + 4;
          if (-1 < (char)pbVar3[3]) goto LAB_001380bc;
          if (pbVar4 != param_2) {
            uVar2 = uVar2 | (ulong)((int)(char)pbVar3[4] & 0x7f) << 0x1c;
            pbVar4 = pbVar3 + 5;
            if (-1 < (char)pbVar3[4]) goto LAB_001380bc;
            if (pbVar4 != param_2) {
              uVar2 = uVar2 | (ulong)((int)(char)pbVar3[5] & 0x7f) << 0x23;
              pbVar4 = pbVar3 + 6;
              if (-1 < (char)pbVar3[5]) goto LAB_001380bc;
              if (pbVar4 != param_2) {
                uVar2 = uVar2 | (ulong)((int)(char)pbVar3[6] & 0x7f) << 0x2a;
                pbVar4 = pbVar3 + 7;
                if (-1 < (char)pbVar3[6]) goto LAB_001380bc;
                if (pbVar4 != param_2) {
                  uVar2 = uVar2 | (ulong)((int)(char)pbVar3[7] & 0x7f) << 0x31;
                  pbVar4 = pbVar3 + 8;
                  if (-1 < (char)pbVar3[7]) goto LAB_001380bc;
                  if (pbVar4 != param_2) {
                    uVar2 = uVar2 | (ulong)((int)(char)pbVar3[8] & 0x7f) << 0x38;
                    pbVar4 = pbVar3 + 9;
                    if (-1 < (char)pbVar3[8]) goto LAB_001380bc;
                    if (pbVar4 != param_2) {
                      bVar1 = *pbVar4;
                      if ((bVar1 & 0x7e) == 0) {
                        if (-1 < (char)bVar1) {
                          *param_1 = (long)(pbVar3 + 10);
                          return uVar2 | (ulong)bVar1 << 0x3f;
                        }
                        if (pbVar3 + 10 == param_2) goto LAB_001381ec;
                      }
                      fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a433,&UNK_0010a8cd);
                      fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
                      abort();
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
LAB_001381ec:
  fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a433,&UNK_0010a5d3);
  fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 00138254  FUN_00138254
 * undefined FUN_00138254()
 * ------------------------------------------------------------ */

ulong FUN_00138254(byte *param_1,undefined8 param_2,long param_3,ulong param_4)

{
  ulong *puVar1;
  ulong *puVar2;
  ulong *puVar3;
  ulong *puVar4;
  ulong *puVar5;
  byte *pbVar6;
  byte bVar7;
  byte bVar8;
  uint uVar9;
  long lVar10;
  ulong uVar11;
  ulong uVar12;
  byte *pbVar13;
  ulong *puVar14;
  uint uVar15;
  ulong uVar16;
  byte *pbVar17;
  ulong uVar18;
  ulong *puVar19;
  undefined1 auVar20 [16];
  ulong local_380 [99];
  byte *local_68;
  
  local_68 = param_1;
  lVar10 = FUN_0013808c(&local_68,param_1 + 0x14);
  local_380[0] = param_4;
  pbVar6 = local_68 + lVar10;
  if (local_68 < pbVar6) {
    puVar1 = (ulong *)(param_3 + 0xf0);
    puVar2 = (ulong *)(param_3 + 0xe8);
    puVar3 = (ulong *)(param_3 + 0x108);
    puVar4 = (ulong *)(param_3 + 0xf8);
    puVar19 = local_380;
    puVar5 = (ulong *)(param_3 + 0x100);
    pbVar17 = local_68;
    do {
      pbVar13 = pbVar17 + 1;
      local_68 = pbVar13;
      bVar8 = *pbVar17;
      uVar9 = (uint)bVar8;
      if (0x91 < uVar9 - 3) {
code_r0x00138ad8:
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a848,&UNK_0010b0a5);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar15 = (uint)bVar8;
      puVar14 = puVar4;
      switch(uVar9) {
      case 3:
      case 0xe:
      case 0xf:
        uVar16 = *(ulong *)(pbVar17 + 1);
        local_68 = pbVar17 + 9;
        goto code_r0x0013873c;
      case 4:
      case 5:
      case 7:
        goto code_r0x00138ad8;
      case 6:
        puVar14 = (ulong *)*puVar19;
code_r0x001386cc:
        *puVar19 = *puVar14;
        goto code_r0x001382d8;
      case 8:
        uVar16 = (ulong)pbVar17[1];
        goto code_r0x001386a0;
      case 9:
        uVar16 = (ulong)(char)pbVar17[1];
code_r0x001386a0:
        local_68 = pbVar17 + 2;
        goto code_r0x0013873c;
      case 10:
        uVar16 = (ulong)*(ushort *)(pbVar17 + 1);
        local_68 = pbVar17 + 3;
        goto code_r0x0013873c;
      case 0xb:
        uVar16 = (ulong)*(short *)(pbVar17 + 1);
        local_68 = pbVar17 + 3;
        goto code_r0x0013873c;
      case 0xc:
        uVar16 = (ulong)*(uint *)(pbVar17 + 1);
        local_68 = pbVar17 + 5;
        goto code_r0x0013873c;
      case 0xd:
        uVar16 = (ulong)*(int *)(pbVar17 + 1);
        local_68 = pbVar17 + 5;
        goto code_r0x0013873c;
      case 0x10:
        uVar16 = FUN_0013808c(&local_68,pbVar6);
        puVar19 = puVar19 + 1;
        *puVar19 = uVar16;
        goto code_r0x001382d8;
      case 0x11:
        uVar11 = 0;
        uVar16 = 0xfffffffffffffff9;
        pbVar17 = pbVar13;
        do {
          if (pbVar17 == pbVar6) {
            fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
            fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
            abort();
          }
          bVar8 = *pbVar17;
          uVar16 = uVar16 + 7;
          pbVar13 = pbVar13 + 1;
          uVar11 = ((ulong)bVar8 & 0x7f) << (uVar16 & 0x3f) | uVar11;
          pbVar17 = pbVar17 + 1;
        } while ((char)bVar8 < '\0');
        uVar12 = -1L << ((ulong)((int)uVar16 + 7) & 0x3f);
        local_68 = pbVar13;
        if (0x38 < uVar16 || bVar8 < 0x40) {
          uVar12 = 0;
        }
        puVar19 = puVar19 + 1;
        *puVar19 = uVar11 | uVar12;
        goto code_r0x001382d8;
      case 0x12:
        uVar16 = *puVar19;
        goto code_r0x001382d4;
      case 0x13:
        puVar19 = puVar19 + -1;
        goto code_r0x001382d8;
      case 0x14:
        uVar16 = puVar19[-1];
        goto code_r0x001382d4;
      case 0x15:
        local_68 = pbVar17 + 2;
        uVar16 = puVar19[-(ulong)pbVar17[1]];
code_r0x0013873c:
code_r0x001382d4:
        puVar19[1] = uVar16;
        puVar19 = puVar19 + 1;
        goto code_r0x001382d8;
      case 0x16:
        auVar20 = NEON_ext(*(undefined1 (*) [16])(puVar19 + -1),*(undefined1 (*) [16])(puVar19 + -1)
                           ,8,1);
        *puVar19 = auVar20._8_8_;
        puVar19[-1] = auVar20._0_8_;
        goto code_r0x001382d8;
      case 0x17:
        uVar16 = *puVar19;
        *puVar19 = SUB168(*(undefined1 (*) [16])(puVar19 + -2),8);
        puVar19[-1] = SUB168(*(undefined1 (*) [16])(puVar19 + -2),0);
        puVar19[-2] = uVar16;
        goto code_r0x001382d8;
      case 0x18:
        puVar14 = (ulong *)*puVar19;
        puVar19 = puVar19 + -1;
        *puVar19 = *puVar14;
        goto code_r0x001382d8;
      case 0x19:
        uVar16 = *puVar19;
        if ((long)uVar16 < 0) goto code_r0x00138874;
        goto code_r0x001382d8;
      case 0x1a:
        uVar16 = puVar19[-1] & *puVar19;
        break;
      case 0x1b:
        uVar16 = 0;
        if (*puVar19 != 0) {
          uVar16 = (long)puVar19[-1] / (long)*puVar19;
        }
        break;
      case 0x1c:
        uVar16 = puVar19[-1] - *puVar19;
        break;
      case 0x1d:
        uVar16 = *puVar19;
        lVar10 = 0;
        if (uVar16 != 0) {
          lVar10 = (long)puVar19[-1] / (long)uVar16;
        }
        uVar16 = puVar19[-1] - lVar10 * uVar16;
        break;
      case 0x1e:
        uVar16 = puVar19[-1] * *puVar19;
        break;
      case 0x1f:
        uVar16 = *puVar19;
code_r0x00138874:
        *puVar19 = -uVar16;
        goto code_r0x001382d8;
      case 0x20:
        *puVar19 = ~*puVar19;
        goto code_r0x001382d8;
      case 0x21:
        uVar16 = puVar19[-1] | *puVar19;
        break;
      case 0x22:
        uVar16 = puVar19[-1] + *puVar19;
        break;
      case 0x23:
        lVar10 = FUN_0013808c(&local_68,pbVar6);
        *puVar19 = *puVar19 + lVar10;
        goto code_r0x001382d8;
      case 0x24:
        uVar16 = puVar19[-1] << (*puVar19 & 0x3f);
        break;
      case 0x25:
        uVar16 = puVar19[-1] >> (*puVar19 & 0x3f);
        break;
      case 0x26:
        uVar16 = (long)puVar19[-1] >> (*puVar19 & 0x3f);
        break;
      case 0x27:
        uVar16 = puVar19[-1] ^ *puVar19;
        break;
      case 0x28:
        puVar14 = puVar19 + -1;
        uVar16 = *puVar19;
        local_68 = pbVar17 + 3;
        puVar19 = puVar14;
        if (uVar16 != 0) {
          local_68 = pbVar17 + 3 + *(short *)(pbVar17 + 1);
        }
        goto code_r0x001382d8;
      case 0x29:
        uVar16 = (ulong)(puVar19[-1] == *puVar19);
        break;
      case 0x2a:
        uVar16 = (ulong)(*puVar19 <= puVar19[-1]);
        break;
      case 0x2b:
        uVar16 = (ulong)(*puVar19 < puVar19[-1]);
        break;
      case 0x2c:
        uVar16 = (ulong)(puVar19[-1] <= *puVar19);
        break;
      case 0x2d:
        uVar16 = (ulong)(puVar19[-1] < *puVar19);
        break;
      case 0x2e:
        uVar16 = (ulong)(puVar19[-1] != *puVar19);
        break;
      case 0x2f:
        local_68 = pbVar17 + (long)*(short *)(pbVar17 + 1) + 3;
        goto code_r0x001382d8;
      default:
        uVar16 = (ulong)(uVar15 - 0x30);
        goto code_r0x001382d4;
      case 0x50:
      case 0x51:
      case 0x52:
      case 0x53:
      case 0x54:
      case 0x55:
      case 0x56:
      case 0x57:
      case 0x58:
      case 0x59:
      case 0x5a:
      case 0x5b:
      case 0x5c:
      case 0x5d:
      case 0x5e:
      case 0x5f:
      case 0x60:
      case 0x61:
      case 0x62:
      case 99:
      case 100:
      case 0x65:
      case 0x66:
      case 0x67:
      case 0x68:
      case 0x69:
      case 0x6a:
      case 0x6b:
      case 0x6c:
      case 0x6d:
      case 0x6e:
      case 0x6f:
        if (((uVar15 != 0x6f) && (puVar14 = puVar1, bVar8 != 0x6e)) &&
           (puVar14 = puVar2, bVar8 != 0x6d)) {
          puVar14 = (ulong *)(param_3 + (ulong)(uVar15 - 0x50) * 8);
        }
        goto code_r0x001382d0;
      case 0x70:
      case 0x71:
      case 0x72:
      case 0x73:
      case 0x74:
      case 0x75:
      case 0x76:
      case 0x77:
      case 0x78:
      case 0x79:
      case 0x7a:
      case 0x7b:
      case 0x7c:
      case 0x7d:
      case 0x7e:
      case 0x7f:
      case 0x80:
      case 0x81:
      case 0x82:
      case 0x83:
      case 0x84:
      case 0x85:
      case 0x86:
      case 0x87:
      case 0x88:
      case 0x89:
      case 0x8a:
      case 0x8b:
      case 0x8c:
      case 0x8d:
      case 0x8e:
      case 0x8f:
        uVar11 = 0;
        uVar16 = 0xfffffffffffffff9;
        pbVar17 = pbVar13;
        do {
          if (pbVar17 == pbVar6) {
            fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
            fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
            abort();
          }
          bVar7 = *pbVar17;
          uVar16 = uVar16 + 7;
          pbVar13 = pbVar13 + 1;
          uVar11 = ((ulong)bVar7 & 0x7f) << (uVar16 & 0x3f) | uVar11;
          pbVar17 = pbVar17 + 1;
        } while ((char)bVar7 < '\0');
        uVar12 = -1L << ((ulong)((int)uVar16 + 7) & 0x3f);
        local_68 = pbVar13;
        if (0x38 < uVar16 || bVar7 < 0x40) {
          uVar12 = 0;
        }
        if (bVar8 < 0x8e) {
          if (((bVar8 != 0x6e) && (puVar14 = puVar5, bVar8 != 0x6f)) &&
             (puVar14 = puVar2, bVar8 != 0x8d)) goto code_r0x00138410;
        }
        else if (bVar8 < 0x90) {
          puVar14 = puVar1;
          if ((bVar8 != 0x8e) && (puVar14 = puVar4, uVar15 != 0x8f)) goto code_r0x00138410;
        }
        else {
          puVar14 = puVar5;
          if ((bVar8 != 0x90) && (puVar14 = puVar3, bVar8 != 0x92)) {
code_r0x00138410:
            if (0x1c < uVar9 - 0x70) {
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            puVar14 = (ulong *)(param_3 + (ulong)(uVar9 - 0x70) * 8);
          }
        }
        uVar16 = *puVar14 + (uVar11 | uVar12);
        goto code_r0x001382d4;
      case 0x90:
        uVar16 = FUN_0013808c(&local_68,pbVar6);
        uVar9 = (uint)uVar16;
        if ((int)uVar9 < 0x1e) {
          if (((uVar9 != 0xfffffffe) && (puVar14 = puVar5, uVar9 != 0xffffffff)) &&
             (puVar14 = puVar2, uVar9 != 0x1d)) goto code_r0x00138974;
        }
        else if ((int)uVar9 < 0x20) {
          puVar14 = puVar1;
          if ((uVar9 != 0x1e) && (puVar14 = puVar4, uVar9 != 0x1f)) goto code_r0x00138974;
        }
        else {
          puVar14 = puVar5;
          if ((uVar9 != 0x20) && (puVar14 = puVar3, uVar9 != 0x22)) {
code_r0x00138974:
            if (0x1c < uVar9) {
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            puVar14 = (ulong *)(param_3 + (uVar16 & 0x1f) * 8);
          }
        }
code_r0x001382d0:
        uVar16 = *puVar14;
        goto code_r0x001382d4;
      case 0x91:
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a848,&UNK_0010b7e6);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      case 0x92:
        uVar11 = FUN_0013808c(&local_68,pbVar6);
        uVar12 = 0;
        uVar16 = 0xfffffffffffffff9;
        pbVar17 = local_68;
        pbVar13 = local_68;
        do {
          if (pbVar13 == pbVar6) {
            fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ae27,&UNK_0010a77f);
            fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
            abort();
          }
          bVar8 = *pbVar13;
          uVar16 = uVar16 + 7;
          pbVar17 = pbVar17 + 1;
          uVar12 = ((ulong)bVar8 & 0x7f) << (uVar16 & 0x3f) | uVar12;
          pbVar13 = pbVar13 + 1;
        } while ((char)bVar8 < '\0');
        uVar18 = -1L << ((ulong)((int)uVar16 + 7) & 0x3f);
        local_68 = pbVar17;
        if (0x38 < uVar16 || bVar8 < 0x40) {
          uVar18 = 0;
        }
        uVar9 = (uint)uVar11;
        if ((int)uVar9 < 0x1e) {
          if (((uVar9 != 0xfffffffe) && (puVar14 = puVar5, uVar9 != 0xffffffff)) &&
             (puVar14 = puVar2, uVar9 != 0x1d)) goto code_r0x001389a0;
        }
        else if ((int)uVar9 < 0x20) {
          puVar14 = puVar1;
          if ((uVar9 != 0x1e) && (puVar14 = puVar4, uVar9 != 0x1f)) goto code_r0x001389a0;
        }
        else {
          puVar14 = puVar5;
          if ((uVar9 != 0x20) && (puVar14 = puVar3, uVar9 != 0x22)) {
code_r0x001389a0:
            if (0x1c < uVar9) {
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010ab47,&UNK_0010a6ac);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            puVar14 = (ulong *)(param_3 + (uVar11 & 0x1f) * 8);
          }
        }
        uVar16 = *puVar14 + (uVar12 | uVar18);
        goto code_r0x001382d4;
      case 0x93:
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a848,&UNK_0010a79c);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      case 0x94:
        local_68 = pbVar17 + 2;
        puVar14 = (ulong *)*puVar19;
        bVar8 = pbVar17[1];
        if (bVar8 < 4) {
          if (bVar8 == 1) {
            *puVar19 = (ulong)(byte)*puVar14;
          }
          else {
            if (bVar8 != 2) goto code_r0x00138b7c;
            *puVar19 = (ulong)(ushort)*puVar14;
          }
        }
        else {
          if (bVar8 != 4) {
            if (bVar8 != 8) {
code_r0x00138b7c:
              fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a848,&UNK_0010ae32);
              fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
              abort();
            }
            goto code_r0x001386cc;
          }
          *puVar19 = (ulong)(uint)*puVar14;
        }
        goto code_r0x001382d8;
      }
      puVar19[-1] = uVar16;
      puVar19 = puVar19 + -1;
code_r0x001382d8:
      pbVar17 = local_68;
    } while (local_68 < pbVar6);
    param_4 = *puVar19;
  }
  return param_4;
}



/* ------------------------------------------------------------
 * 00138c18  FUN_00138c18
 * undefined FUN_00138c18()
 * ------------------------------------------------------------ */

undefined8 FUN_00138c18(long param_1,ulong param_2,long *param_3,uint param_4)

{
  bool bVar1;
  ulong uVar2;
  long *plVar3;
  long *plVar4;
  long lVar5;
  long lVar6;
  byte bVar7;
  undefined1 auStack_6f0 [32];
  undefined8 local_6d0;
  long local_6b8;
  undefined4 uStack_6b0;
  long local_6a0;
  long local_698;
  undefined8 uStack_690;
  undefined1 auStack_688 [16];
  uint local_678;
  
  if (((param_4 == 0) ||
      (uVar2 = FUN_00139148(*(undefined8 *)(param_1 + 8),param_2,param_3[2],param_3[3],
                            param_3[2] + (ulong)param_4,&local_6b8,auStack_6f0), (uVar2 & 1) == 0))
     && ((param_3[4] == 0 ||
         (uVar2 = FUN_00139310(*(undefined8 *)(param_1 + 8),param_2,param_3[4],(int)param_3[5],
                               &local_6b8,auStack_6f0), (uVar2 & 1) == 0)))) {
    lVar6 = *param_3;
    pthread_rwlock_rdlock(0x1455f4);
    if (plRam00000000001452e0 < plRam00000000001452e8) {
      plVar4 = plRam00000000001452e0;
      if (lVar6 == -1) {
        do {
          if (((ulong)plVar4[1] <= param_2) && (param_2 < (ulong)plVar4[2])) goto LAB_00138d20;
          plVar4 = plVar4 + 4;
        } while (plVar4 < plRam00000000001452e8);
      }
      else {
        do {
          if (((lVar6 == *plVar4) && ((ulong)plVar4[1] <= param_2)) && (param_2 < (ulong)plVar4[2]))
          goto LAB_00138d20;
          plVar4 = plVar4 + 4;
        } while (plVar4 < plRam00000000001452e8);
      }
    }
    pthread_rwlock_unlock(0x1455f4);
    goto LAB_00138d68;
  }
LAB_00138d88:
  bVar7 = 1;
LAB_00138d8c:
  lVar6 = *param_3;
  memset(auStack_688,0,0x620);
  uVar2 = FUN_00136ee4(*(undefined8 *)(param_1 + 8),&local_6b8,auStack_6f0,param_2,4,auStack_688);
  if ((uVar2 & 1) == 0) {
    return 0;
  }
  *(undefined8 *)(param_1 + 0x230) = uStack_690;
  *(long *)(param_1 + 0x228) = local_698;
  *(undefined8 *)(param_1 + 0x238) = local_6d0;
  bVar1 = (bool)(bVar7 ^ 1);
  *(ulong *)(param_1 + 0x240) = (ulong)local_678;
  *(undefined4 *)(param_1 + 0x250) = 0x3000000;
  *(long *)(param_1 + 0x220) = local_6a0;
  *(undefined8 *)(param_1 + 0x248) = 0;
  *(undefined4 *)(param_1 + 0x254) = uStack_6b0;
  if (param_4 != 0) {
    bVar1 = true;
  }
  *(long *)(param_1 + 600) = local_6b8;
  *(long *)(param_1 + 0x260) = lVar6;
  if (bVar1) {
    return 1;
  }
  if (param_3[4] != 0) {
    return 1;
  }
  lVar6 = *param_3;
  pthread_rwlock_wrlock(0x1455f4);
  plVar4 = plRam00000000001452e0;
  if (plRam00000000001452f0 <= plRam00000000001452e8) {
    lVar5 = (long)plRam00000000001452f0 - (long)plRam00000000001452e0;
    plVar3 = (long *)malloc(lVar5 * 4);
    memcpy(plVar3,plVar4,lVar5);
    if (plVar4 != (long *)0x145630) {
      free(plVar4);
    }
    plRam00000000001452f0 = plVar3 + (lVar5 >> 3) * 4;
    plRam00000000001452e8 = (long *)((long)plVar3 + lVar5);
    plRam00000000001452e0 = plVar3;
  }
  *plRam00000000001452e8 = lVar6;
  plRam00000000001452e8[1] = local_6a0;
  plRam00000000001452e8[3] = local_6b8;
  plRam00000000001452e8[2] = local_698;
  plRam00000000001452e8 = plRam00000000001452e8 + 4;
  pthread_rwlock_unlock(0x1455f4);
  return 1;
LAB_00138d20:
  lVar6 = plVar4[3];
  pthread_rwlock_unlock(0x1455f4);
  if ((lVar6 != 0) &&
     (uVar2 = FUN_00139148(*(undefined8 *)(param_1 + 8),param_2,param_3[2],param_3[3],lVar6,
                           &local_6b8,auStack_6f0), (uVar2 & 1) != 0)) {
    bVar7 = 0;
    goto LAB_00138d8c;
  }
LAB_00138d68:
  uVar2 = FUN_00139148(*(undefined8 *)(param_1 + 8),param_2,param_3[2],param_3[3],0,&local_6b8,
                       auStack_6f0);
  if ((uVar2 & 1) == 0) {
    return 0;
  }
  goto LAB_00138d88;
}



/* ------------------------------------------------------------
 * 00138eec  FUN_00138eec
 * undefined FUN_00138eec()
 * ------------------------------------------------------------ */

undefined8 FUN_00138eec(ulong *param_1,undefined8 param_2,undefined8 *param_3)

{
  ulong uVar1;
  undefined8 uVar2;
  long lVar3;
  ulong uVar4;
  ulong uVar5;
  long lVar6;
  ulong uVar7;
  ulong *puVar8;
  long lVar9;
  int *piVar10;
  ulong uVar11;
  ulong uVar12;
  undefined8 local_70 [4];
  
  uVar5 = (ulong)(ushort)param_1[3];
  if (uVar5 == 0) {
    return 0;
  }
  uVar7 = param_3[2];
  uVar12 = *param_1;
  if (uVar12 <= uVar7) {
    piVar10 = (int *)param_1[2];
    uVar4 = uVar5;
    do {
      if (((*piVar10 == 1) && (uVar1 = *(long *)(piVar10 + 4) + uVar12, uVar1 <= uVar7)) &&
         (uVar11 = *(ulong *)(piVar10 + 10), uVar7 < uVar11 + uVar1)) {
        puVar8 = (ulong *)param_3[1];
        uVar7 = uVar5 + 0xffffffff;
        *puVar8 = uVar1;
        puVar8[1] = uVar11;
        do {
          uVar5 = uVar5 - 1;
          piVar10 = (int *)(param_1[2] + (uVar7 & 0xffffffff) * 0x38);
          if (*piVar10 == 0x6474e550) {
            uVar2 = *param_3;
            lVar3 = param_3[1];
            lVar6 = *(long *)(piVar10 + 10);
            lVar9 = *(long *)(piVar10 + 4) + uVar12;
            *(long *)(lVar3 + 0x20) = lVar9;
            *(long *)(lVar3 + 0x28) = lVar6;
            uVar4 = FUN_00139028(uVar2,lVar9,lVar6 + lVar9,local_70);
            if ((uVar4 & 1) != 0) {
              lVar9 = param_3[1];
              *(undefined8 *)(lVar9 + 0x10) = local_70[0];
              *(undefined8 *)(lVar9 + 0x18) = 0xffffffffffffffff;
              return 1;
            }
          }
          uVar7 = uVar7 - 1;
        } while ((uVar5 & 0xffff) != 0);
        return 0;
      }
      uVar4 = uVar4 - 1;
      piVar10 = piVar10 + 0xe;
    } while (uVar4 != 0);
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00139028  FUN_00139028
 * undefined FUN_00139028()
 * ------------------------------------------------------------ */

undefined8 FUN_00139028(undefined8 param_1,char *param_2,char *param_3,undefined8 *param_4)

{
  char cVar1;
  char cVar2;
  undefined8 uVar3;
  char *local_28;
  
  if ((ulong)((long)param_3 - (long)param_2) < 4) {
    if (param_3 == param_2) {
      return 0;
    }
    fprintf(0x1462f0,&UNK_0010aee6,param_2);
  }
  else {
    if (*param_2 == '\x01') {
      local_28 = param_2 + 4;
      cVar1 = param_2[2];
      cVar2 = param_2[1];
      *(char *)(param_4 + 3) = param_2[3];
      uVar3 = FUN_00137d00(param_1,&local_28,param_3,cVar2,param_2);
      *param_4 = uVar3;
      if (cVar1 == -1) {
        uVar3 = 0;
      }
      else {
        uVar3 = FUN_00137d00(param_1,&local_28,param_3,cVar1,param_2);
      }
      param_4[1] = uVar3;
      param_4[2] = local_28;
      return 1;
    }
    fprintf(0x1462f0,&UNK_0010a5f0,*param_2,param_2);
  }
  fflush(0x1462f0);
  return 0;
}



/* ------------------------------------------------------------
 * 00139148  FUN_00139148
 * undefined FUN_00139148()
 * ------------------------------------------------------------ */

undefined8
FUN_00139148(undefined8 param_1,ulong param_2,uint *param_3,long param_4,uint *param_5,
            undefined8 *param_6,long param_7)

{
  uint *puVar1;
  byte bVar2;
  uint *puVar3;
  long lVar4;
  long lVar5;
  undefined8 uVar6;
  uint *puVar7;
  ulong uVar8;
  uint *puVar9;
  uint *local_68;
  
  puVar9 = (uint *)(param_4 + (long)param_3);
  puVar1 = param_3;
  if (param_5 != (uint *)0x0) {
    puVar1 = param_5;
  }
  if (param_4 == -1) {
    puVar9 = (uint *)0xffffffffffffffff;
  }
  while( true ) {
    puVar3 = puVar1;
    if (puVar9 <= puVar3) {
      return 0;
    }
    local_68 = puVar3 + 1;
    uVar8 = (ulong)*puVar3;
    if (*puVar3 == 0xffffffff) {
      uVar8 = *(ulong *)(puVar3 + 1);
      local_68 = puVar3 + 3;
    }
    if (uVar8 == 0) break;
    puVar1 = (uint *)((long)local_68 + uVar8);
    if ((((*local_68 != 0) &&
         (puVar7 = (uint *)((long)local_68 - (ulong)*local_68), param_3 <= puVar7)) &&
        (puVar7 < puVar9)) && (lVar4 = FUN_00136128(param_1,puVar7,param_7), lVar4 == 0)) {
      local_68 = local_68 + 1;
      uVar8 = FUN_00137d00(param_1,&local_68,puVar1,*(undefined1 *)(param_7 + 0x18),0);
      lVar4 = FUN_00137d00(param_1,&local_68,puVar1,*(byte *)(param_7 + 0x18) & 0xf,0);
      if ((uVar8 < param_2) && (param_2 <= lVar4 + uVar8)) {
        bVar2 = *(byte *)(param_7 + 0x31);
        param_6[5] = 0;
        if ((bVar2 & 1) == 0) {
          puVar9 = local_68;
        }
        else {
          lVar5 = FUN_0013808c(&local_68,puVar1);
          puVar7 = local_68;
          puVar9 = (uint *)((long)local_68 + lVar5);
          if ((*(byte *)(param_7 + 0x19) != 0xff) &&
             (lVar5 = FUN_00137d00(param_1,&local_68,puVar1,*(byte *)(param_7 + 0x19) & 0xf,0),
             lVar5 != 0)) {
            local_68 = puVar7;
            uVar6 = FUN_00137d00(param_1,&local_68,puVar1,*(undefined1 *)(param_7 + 0x19),0);
            param_6[5] = uVar6;
          }
        }
        param_6[2] = puVar9;
        param_6[3] = uVar8;
        *param_6 = puVar3;
        param_6[1] = (long)puVar1 - (long)puVar3;
        param_6[4] = lVar4 + uVar8;
        return 1;
      }
    }
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00139310  FUN_00139310
 * undefined FUN_00139310()
 * ------------------------------------------------------------ */

undefined8
FUN_00139310(undefined8 param_1,ulong param_2,long param_3,ulong param_4,long param_5,
            undefined8 param_6)

{
  ulong uVar1;
  long lVar2;
  undefined8 uVar3;
  long lVar4;
  ulong uVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  long local_88;
  undefined1 auStack_80 [8];
  ulong local_78;
  long local_70;
  undefined1 local_68;
  
  lVar4 = param_3 + (param_4 & 0xffffffff);
  uVar1 = FUN_00139028(param_1,param_3,lVar4,auStack_80);
  if (((uVar1 & 1) != 0) && (local_78 != 0)) {
    lVar2 = FUN_00139478(local_68);
    lVar7 = 0;
    do {
      if (local_78 < 2) {
        lVar8 = lVar7 * lVar2;
        break;
      }
      uVar6 = local_78 >> 1;
      lVar8 = (uVar6 + lVar7) * lVar2;
      local_88 = local_70 + lVar8;
      uVar1 = FUN_00137d00(param_1,&local_88,lVar4,local_68,param_3);
      uVar5 = local_78 - uVar6;
      local_78 = uVar6;
      if (uVar1 < param_2) {
        local_78 = uVar5;
        lVar7 = uVar6 + lVar7;
      }
    } while (uVar1 != param_2);
    local_88 = local_70 + lVar8;
    FUN_00137d00(param_1,&local_88,lVar4,local_68,param_3);
    uVar3 = FUN_00137d00(param_1,&local_88,lVar4,local_68,param_3);
    lVar4 = FUN_00135f90(param_1,uVar3,param_5,param_6,0);
    if (((lVar4 == 0) && (*(ulong *)(param_5 + 0x18) <= param_2)) &&
       (param_2 < *(ulong *)(param_5 + 0x20))) {
      return 1;
    }
  }
  return 0;
}



/* ------------------------------------------------------------
 * 00139478  FUN_00139478
 * undefined FUN_00139478()
 * ------------------------------------------------------------ */

undefined8 FUN_00139478(uint param_1)

{
  param_1 = param_1 & 0xf;
  if (param_1 < 9) {
    if (param_1 < 3) {
      if (param_1 == 2) {
        return 4;
      }
      if (param_1 == 1) {
LAB_00139540:
        fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a6f1,&UNK_0010a3ba);
        fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    else {
      if (param_1 == 3) {
        return 8;
      }
      if (param_1 == 4) {
        return 0x10;
      }
    }
  }
  else if (param_1 < 0xb) {
    if (param_1 == 10) {
      return 4;
    }
    if (param_1 == 9) goto LAB_00139540;
  }
  else {
    if (param_1 == 0xc) {
      return 0x10;
    }
    if (param_1 == 0xb) {
      return 8;
    }
  }
  fprintf(0x1462f0,&UNK_0010a04e,&UNK_0010a6f1,&UNK_0010b311);
  fflush(0x1462f0);
                    /* WARNING: Subroutine does not return */
  abort();
}



/* ------------------------------------------------------------
 * 00139574  FUN_00139574
 * undefined FUN_00139574()
 * ------------------------------------------------------------ */

undefined * FUN_00139574(int param_1)

{
  if (param_1 + 2U < 0x62) {
    return &UNK_0010d1bc + *(int *)(&UNK_0010d1bc + (ulong)(param_1 + 2U) * 4);
  }
  return &UNK_0010b221;
}



/* ------------------------------------------------------------
 * 001395a4  FUN_001395a4
 * undefined FUN_001395a4()
 * ------------------------------------------------------------ */

/* WARNING: Removing unreachable block (ram,0x0013963c) */

undefined8 FUN_001395a4(undefined8 *param_1)

{
  return *param_1;
}



/* ------------------------------------------------------------
 * 00139644  FUN_00139644
 * undefined FUN_00139644()
 * ------------------------------------------------------------ */

undefined8
FUN_00139644(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
            undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8,
            undefined8 param_9,long param_10,undefined8 param_11,undefined8 param_12,
            undefined8 param_13,undefined8 param_14,undefined8 param_15,undefined8 param_16,
            undefined8 param_17)

{
  undefined8 in_x9;
  undefined8 in_x10;
  undefined8 in_x11;
  undefined8 in_x12;
  undefined8 in_x13;
  undefined8 in_x14;
  undefined8 in_x15;
  undefined8 in_x16;
  undefined8 in_x17;
  undefined8 in_x18;
  undefined8 unaff_x19;
  undefined8 unaff_x20;
  undefined8 unaff_x21;
  undefined8 unaff_x22;
  undefined8 unaff_x23;
  undefined8 unaff_x24;
  undefined8 unaff_x25;
  undefined8 unaff_x26;
  undefined8 unaff_x27;
  undefined8 unaff_x28;
  undefined8 unaff_x29;
  undefined8 unaff_x30;
  undefined8 unaff_d8;
  undefined8 unaff_d9;
  undefined8 unaff_d10;
  undefined8 unaff_d11;
  undefined8 unaff_d12;
  undefined8 unaff_d13;
  undefined8 unaff_d14;
  undefined8 unaff_d15;
  undefined8 in_d16;
  undefined8 in_d17;
  undefined8 in_d18;
  undefined8 in_d19;
  undefined8 in_d20;
  undefined8 in_d21;
  undefined8 in_d22;
  undefined8 in_d23;
  undefined8 in_d24;
  undefined8 in_d25;
  undefined8 in_d26;
  undefined8 in_d27;
  undefined8 in_d28;
  undefined8 in_d29;
  undefined8 in_d30;
  undefined8 in_d31;
  
  *(long *)param_10 = param_10;
  *(undefined8 *)(param_10 + 8) = param_11;
  *(undefined8 *)(param_10 + 0x10) = param_12;
  *(undefined8 *)(param_10 + 0x18) = param_13;
  *(undefined8 *)(param_10 + 0x20) = param_14;
  *(undefined8 *)(param_10 + 0x28) = param_15;
  *(undefined8 *)(param_10 + 0x30) = param_16;
  *(undefined8 *)(param_10 + 0x38) = param_17;
  *(undefined8 *)(param_10 + 0x40) = param_1;
  *(undefined8 *)(param_10 + 0x48) = in_x9;
  *(undefined8 *)(param_10 + 0x50) = in_x10;
  *(undefined8 *)(param_10 + 0x58) = in_x11;
  *(undefined8 *)(param_10 + 0x60) = in_x12;
  *(undefined8 *)(param_10 + 0x68) = in_x13;
  *(undefined8 *)(param_10 + 0x70) = in_x14;
  *(undefined8 *)(param_10 + 0x78) = in_x15;
  *(undefined8 *)(param_10 + 0x80) = in_x16;
  *(undefined8 *)(param_10 + 0x88) = in_x17;
  *(undefined8 *)(param_10 + 0x90) = in_x18;
  *(undefined8 *)(param_10 + 0x98) = unaff_x19;
  *(undefined8 *)(param_10 + 0xa0) = unaff_x20;
  *(undefined8 *)(param_10 + 0xa8) = unaff_x21;
  *(undefined8 *)(param_10 + 0xb0) = unaff_x22;
  *(undefined8 *)(param_10 + 0xb8) = unaff_x23;
  *(undefined8 *)(param_10 + 0xc0) = unaff_x24;
  *(undefined8 *)(param_10 + 200) = unaff_x25;
  *(undefined8 *)(param_10 + 0xd0) = unaff_x26;
  *(undefined8 *)(param_10 + 0xd8) = unaff_x27;
  *(undefined8 *)(param_10 + 0xe0) = unaff_x28;
  *(undefined8 *)(param_10 + 0xe8) = unaff_x29;
  *(undefined8 *)(param_10 + 0xf0) = unaff_x30;
  *(BADSPACEBASE **)(param_10 + 0xf8) = register0x00000008;
  *(undefined8 *)(param_10 + 0x100) = unaff_x30;
  *(undefined8 *)(param_10 + 0x110) = param_2;
  *(undefined8 *)(param_10 + 0x118) = param_3;
  *(undefined8 *)(param_10 + 0x120) = param_4;
  *(undefined8 *)(param_10 + 0x128) = param_5;
  *(undefined8 *)(param_10 + 0x130) = param_6;
  *(undefined8 *)(param_10 + 0x138) = param_7;
  *(undefined8 *)(param_10 + 0x140) = param_8;
  *(undefined8 *)(param_10 + 0x148) = param_9;
  *(undefined8 *)(param_10 + 0x150) = unaff_d8;
  *(undefined8 *)(param_10 + 0x158) = unaff_d9;
  *(undefined8 *)(param_10 + 0x160) = unaff_d10;
  *(undefined8 *)(param_10 + 0x168) = unaff_d11;
  *(undefined8 *)(param_10 + 0x170) = unaff_d12;
  *(undefined8 *)(param_10 + 0x178) = unaff_d13;
  *(undefined8 *)(param_10 + 0x180) = unaff_d14;
  *(undefined8 *)(param_10 + 0x188) = unaff_d15;
  *(undefined8 *)(param_10 + 400) = in_d16;
  *(undefined8 *)(param_10 + 0x198) = in_d17;
  *(undefined8 *)(param_10 + 0x1a0) = in_d18;
  *(undefined8 *)(param_10 + 0x1a8) = in_d19;
  *(undefined8 *)(param_10 + 0x1b0) = in_d20;
  *(undefined8 *)(param_10 + 0x1b8) = in_d21;
  *(undefined8 *)(param_10 + 0x1c0) = in_d22;
  *(undefined8 *)(param_10 + 0x1c8) = in_d23;
  *(undefined8 *)(param_10 + 0x1d0) = in_d24;
  *(undefined8 *)(param_10 + 0x1d8) = in_d25;
  *(undefined8 *)(param_10 + 0x1e0) = in_d26;
  *(undefined8 *)(param_10 + 0x1e8) = in_d27;
  *(undefined8 *)(param_10 + 0x1f0) = in_d28;
  *(undefined8 *)(param_10 + 0x1f8) = in_d29;
  *(undefined8 *)(param_10 + 0x200) = in_d30;
  *(undefined8 *)(param_10 + 0x208) = in_d31;
  return 0;
}



/* ------------------------------------------------------------
 * 001396e0  FUN_001396e0
 * undefined FUN_001396e0()
 * ------------------------------------------------------------ */

void FUN_001396e0(ulong param_1)

{
  undefined1 *puVar1;
  long lVar2;
  code *pcVar3;
  undefined8 unaff_x19;
  undefined1 *unaff_x29;
  undefined8 unaff_x30;
  
  do {
    puVar1 = (undefined1 *)((long)register0x00000008 + -0x20);
    *(undefined1 **)((long)register0x00000008 + -0x20) = unaff_x29;
    *(undefined8 *)((long)register0x00000008 + -0x18) = unaff_x30;
    *(undefined8 *)((long)register0x00000008 + -0x10) = unaff_x19;
    if (param_1 < 2) {
      param_1 = 1;
    }
    while( true ) {
      lVar2 = malloc(param_1);
      if (lVar2 != 0) {
        return;
      }
      pcVar3 = (code *)FUN_00119b38();
      if (pcVar3 == (code *)0x0) break;
      (*pcVar3)();
    }
    unaff_x19 = FUN_001342c4(8);
    FUN_00119ccc();
    unaff_x30 = 0x13974c;
    param_1 = FUN_001344ac(unaff_x19,&PTR_PTR_0013dce0,FUN_00119cc4);
    register0x00000008 = (BADSPACEBASE *)((long)register0x00000008 + -0x20);
    unaff_x29 = puVar1;
  } while( true );
}



/* ------------------------------------------------------------
 * 001397f0  FUN_001397f0
 * undefined FUN_001397f0()
 * ------------------------------------------------------------ */

void FUN_001397f0(void)

{
  (*(code *)(undefined *)0x0)();
  return;
}



