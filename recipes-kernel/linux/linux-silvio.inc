SUMMARY = "SilvioLinux Custom Linux Kernel"
DESCRIPTION = "Linux kernel customizado para SilvioLinux"
SECTION = "kernel"
LICENSE = "GPL-2.0-only"

inherit kernel

KERNEL_VERSION = "6.18"

LINUX_VERSION = "6.18"

PV = "6.18"

S = "${WORKDIR}/linux-${PV}"

KERNEL_LOCALVERSION = "-silvio"

COMPATIBLE_MACHINE = "silviolinux-i686"

KERNEL_FEATURES = ""

DEPENDS += "openssl-native util-linux-native"
