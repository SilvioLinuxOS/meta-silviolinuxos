---

# DEPENDENCES.md

```markdown
# Dependências do SilvioLinux

## Sistemas Operacionais Compatíveis para Compilação

- Debian
- Ubuntu
- Linux Mint
- Fedora
- Arch Linux
- openSUSE

## Dependências para Debian/Ubuntu

```bash
sudo apt update

sudo apt install -y \
gawk wget git diffstat unzip texinfo gcc build-essential \
chrpath socat cpio python3 python3-pip python3-pexpect \
xz-utils debianutils iputils-ping python3-git python3-jinja2 \
libsdl1.2-dev xterm zstd lz4 file locales

## Dependências para Fedora/RHEL

```bash
sudo dnf install -y \
gawk make wget tar bzip2 gzip python3 unzip perl patch \
diffutils diffstat git cpp gcc gcc-c++ glibc-devel texinfo \
chrpath ccache perl-Data-Dumper perl-Text-ParseWords \
perl-Thread-Queue perl-bignum socat findutils which file \
cpio python python3-pip xz SDL-devel xterm zstd lz4

## Dependências para Arch/Manjaro

```bash
sudo pacman -Syu

sudo pacman -S \
base-devel wget git diffstat unzip texinfo chrpath socat \
cpio python python-pip xz sdl xterm zstd lz4