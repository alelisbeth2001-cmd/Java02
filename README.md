# Java02

\# Java02



Curso de Java 02



`Hola Mundo!`



\## Intro



\### Repositorio git



\#### Crear el repositorio en Github

\* `git config --global user.name "tu-usuario"`

\* `git config --global user.email "tu-correo@ejemplo.com"`



\#### Generar la clave ssh

\* `ssh-keygen -t ed25519 -C "tu-correo@ejemplo.com"`

\* Mostrar la clave pública

\* `cat \~/.ssh/id\_ed25519.pub`

\* Configurar github para trabajar con la clave ssh en Settings/SSH

\* Probar que la clave funciona

\* `ssh -T git@github.com`



\#### Acceder al repositorio

\* `git clone git@github.com:tu-usuario/Java02.git`



