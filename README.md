# SilvioLinux - Meta Layer do Yocto Project

SilvioLinux é uma camada personalizada de distribuição linux (`meta-silviolinux`) para o Yocto Project/Poky focada em criar uma distribuição Linux leve, rápida e compatível com computadores antigos e modernos.

O objetivo do projeto é fornecer uma distribuição Linux minimalista baseada no Yocto Project com suporte para arquiteturas x86 e ambientes virtualizados como QEMU, VirtualBox e VMware.

## Repositório Oficial

Projeto hospedado em Codeberg:

https://codeberg.org/SilvioRamalhoNeto/meta-silviolinux/

## Recursos

- Baseado no Poky do Yocto Project
- Sistema leve e minimalista
- Compatível com processadores Intel e AMD
- Suporte para QEMU
- Compatível com VirtualBox
- Compatível com VMware
- Geração de imagens `.iso`
- Geração de imagens `.wic`
- Kernel Linux customizado
- Sistema modular baseado em layers
- Suporte a pacotes `.ipk`
- Ambiente desktop leve

## Estrutura da Layer

```text
meta-silviolinux/
├── conf/
├── recipes-core/
├── recipes-kernel/
├── recipes-graphics/
├── recipes-apps/
├── recipes-support/
├── wic/
└── README.md