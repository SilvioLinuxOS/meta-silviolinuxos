SUMMARY = "SilvioLinuxOS 1.0 Aurora Image"
DESCRIPTION = "Imagem base do SilvioLinuxOS para x86 32-bit"
LICENSE = "MIT"

inherit core-image

IMAGE_BASENAME = "silviolinuxos-1.0-aurora"

IMAGE_LINGUAS = "pt-br"

IMAGE_FSTYPES = "tar.gz ext4 wic"

IMAGE_INSTALL = " \
    base-files \
    base-passwd \
    busybox \
    init-ifupdown \
    initscripts \
    netbase \
    opkg \
    packagegroup-core-boot \
    "

IMAGE_INSTALL:append = " \
    kernel-modules \
    "

IMAGE_ROOTFS_SIZE = "8192"

IMAGE_ROOTFS_EXTRA_SPACE = "2048"

ROOTFS_POSTPROCESS_COMMAND:append = " silviolinux_rootfs;"

silviolinux_rootfs() {
    install -d ${IMAGE_ROOTFS}/etc

    echo "SilvioLinux 1.0 Aurora" \
        > ${IMAGE_ROOTFS}/etc/silviolinux-release

    echo "NAME=\"SilvioLinux\"" \
        >> ${IMAGE_ROOTFS}/etc/os-release

    echo "VERSION=\"1.0\"" \
        >> ${IMAGE_ROOTFS}/etc/os-release

    echo "VERSION_CODENAME=\"Aurora\"" \
        >> ${IMAGE_ROOTFS}/etc/os-release

    echo "ID=silviolinux" \
        >> ${IMAGE_ROOTFS}/etc/os-release

    echo "ID_LIKE=\"linux\"" \
        >> ${IMAGE_ROOTFS}/etc/os-release
}