require linux-silvio.inc

SUMMARY = "Linux Kernel 6.18 para SilvioLinux Aurora"

DESCRIPTION = "Kernel Linux customizado do SilvioLinux 1.0 Aurora"

SRC_URI = "https://cdn.kernel.org/pub/linux/kernel/v6.x/linux-6.18.47.tar.xz"

S = "${WORKDIR}/linux-${PV}"

KERNEL_DEFCONFIG = "defconfig"

do_configure:prepend() {
    cp ${WORKDIR}/defconfig ${B}/.config
}

COMPATIBLE_MACHINE = "silviolinux-i686"
