# ELF 解析器（relinker.elf 包，13 类）

> ReLinker 的 ELF 版本/ABI 校验模块，用于判断 APK 内 `.so` 与已解压版本是否一致。

## 类映射表

| 原混淆类 | 可读化类 | 语义 |
|---|---|---|
| `elf.i` | `ElfParser.java` | **ELF 解析器**（magic/class/段/动态字符串表） |
| `elf.d` | `ElfHeader.java` | 文件头基类（programHeaderCount 等 9 字段） |
| `elf.g` | `Elf32Header.java` | 32 位文件头（偏移 16/28/32/42/44） |
| `elf.h` | `Elf64Header.java` | 64 位文件头（偏移 16/32/40/54/56） |
| `elf.a` | `ElfSectionHeader32.java` | 32 位节头（8 字节） |
| `elf.b` | `ElfSectionHeader64.java` | 64 位节头（16 字节） |
| `elf.e` | `ElfProgramHeader.java` | 程序头基类（type/offset/vaddr/filesz） |
| `elf.j` | `Elf32ProgramHeader.java` | 32 位程序头 |
| `elf.k` | `Elf64ProgramHeader.java` | 64 位程序头 |
| `elf.f` | `ElfDynamic.java` | 动态段基类（tag） |
| `elf.l` | `Elf32Dynamic.java` | 32 位动态段 |
| `elf.m` | `Elf64Dynamic.java` | 64 位动态段 |
| `elf.c` | `ElfStructureBase.java` | 结构基类（offset/size） |
| `MinElf` | `MinElf.java` | 常量（ELF_MAGIC=1179403647） |

## ELF 头读取偏移

| 字段 | 32 位 | 64 位 |
|---|---|---|
| programHeaderCount | +16 (2B) | +16 (2B) |
| programHeaderOffset | +28 (4B) | +32 (8B) |
| sectionHeaderOffset | +32 (4B) | +40 (8B) |
| programHeaderSize | +42 (2B) | +54 (2B) |
| sectionHeaderCount | +44 (2B) | +56 (2B) |

## .dynstr 依赖解析（ElfParser.b）

```text
① ELF header → programHeaderCount
② 遍历程序头找 segmentType==2（PT_DYNAMIC）→ dynamicOffset
③ 动态段遍历：
     tag==1（DT_NEEDED）→ 记录 offset
     tag==5（DT_STRTAB）→ 字符串表 vma
     tag==0（DT_NULL）→ 结束
④ mapVmaToOffset：遍历 PT_LOAD 段将 vma 映射为文件偏移
⑤ 逐个读 C 字符串 → 依赖 .so 名列表
```

## 校验链路

```text
ReLinker LibraryExtractor
  → APK 内 .so 解压前
  → ElfParser 解析 dataDir 已有 .so 版本/依赖
  → 与 APK 内 ELF 对比 → 决定是否重新解压
```
