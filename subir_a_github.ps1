Param(
    [string]$RemoteUrl = "https://github.com/Symxnmf/APP-Jordan.git",
    [string]$CommitMsg = "Proyecto Jordan: limpieza y subida inicial"
)

Write-Host "Preparando commit y push..." -ForegroundColor Cyan

# Asegurar repo git
if (-not (Test-Path .git)) {
    git init
}

# Establecer rama main
try { git branch -M main } catch {}

# Remover del repositorio (si están trackeados) documentos innecesarios
$archivosQuitar = @(
  "RESUMEN_LIMPIEZA_CODIGO.md",
  "RESUMEN_FINAL.md",
  "REVISION_CODIGO.md",
  "CAMBIOS_REALIZADOS.md",
  "INSTRUCCIONES.txt",
  "eliminar_docs.ps1"
)

foreach ($f in $archivosQuitar) {
  if (Test-Path $f) {
    # Si está trackeado, git rm; si no, sólo delete
    git rm --cached $f 2>$null
  }
}

# Asegurar .gitignore actualizado
@"
# Android/IntelliJ defaults
*.iml
*.hprof
.gradle/
/local.properties
/.idea/
.DS_Store
/captures/
.externalNativeBuild/
.cxx/

# Build outputs
/build/
app/build/
*/build/

# Logs
*.log

# Keystores
*.jks
*.keystore

# Android Studio
.navigation/
/misc.xml

# APK / AAB / mapping
*.apk
*.aab
app/release/
app/debug/
app/mapping/

# Gradle cache
**/out/
"@ | Out-File -FilePath .gitignore -Encoding UTF8

# Agregar y commitear
git add .
git commit -m $CommitMsg

# Configurar remoto y push
$originUrl = (git remote get-url origin 2>$null)
if (-not $originUrl) {
  git remote add origin $RemoteUrl
} elseif ($originUrl -ne $RemoteUrl) {
  git remote set-url origin $RemoteUrl
}

git push -u origin main

Write-Host "Listo. Repositorio actualizado y subido." -ForegroundColor Green

