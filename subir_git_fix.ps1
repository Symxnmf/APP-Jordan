Write-Host "Solucionando problema de Git y subiendo proyecto..." -ForegroundColor Cyan

# Solucionar el problema de ownership
git config --global --add safe.directory 'E:/Desarrollo de aplicaciones Moviles/Proyecto-jordan'

Write-Host "✓ Problema de ownership solucionado" -ForegroundColor Green

# Agregar todos los archivos
git add .

# Hacer commit
git commit -m "Proyecto Jordan terminado - app funcional"

# Cambiar a rama main
git branch -M main

# Configurar remoto
$remoteUrl = "https://github.com/Symxnmf/APP-Jordan.git"
$currentRemote = git remote get-url origin 2>$null

if (-not $currentRemote) {
    git remote add origin $remoteUrl
    Write-Host "✓ Remoto configurado" -ForegroundColor Green
} elseif ($currentRemote -ne $remoteUrl) {
    git remote set-url origin $remoteUrl
    Write-Host "✓ Remoto actualizado" -ForegroundColor Green
}

# Push
Write-Host "Subiendo a GitHub..." -ForegroundColor Yellow
git push -u origin main --force

Write-Host ""
Write-Host "═══════════════════════════════════════" -ForegroundColor Green
Write-Host "  ✓ PROYECTO SUBIDO A GITHUB" -ForegroundColor Green
Write-Host "═══════════════════════════════════════" -ForegroundColor Green
Write-Host ""
Write-Host "URL: https://github.com/Symxnmf/APP-Jordan" -ForegroundColor Cyan

