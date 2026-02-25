# 启动 TodoList 后端服务
Write-Host "🚀 正在启动 TodoList 后端..." -ForegroundColor Green

# 检查是否已有进程在运行
$existing = Get-Process -Name java -ErrorAction SilentlyContinue | Where-Object { $_.CommandLine -like "*todo-backend*" }
if ($existing) {
    Write-Host "⚠️ 检测到已有后端进程在运行，正在停止..." -ForegroundColor Yellow
    Stop-Process -Id $existing.Id -Force
    Start-Sleep -Seconds 2
}

# 进入后端目录
Set-Location $PSScriptRoot\todo-backend

# 启动后端
Write-Host "📦 启动 Spring Boot..." -ForegroundColor Cyan
Start-Process java -ArgumentList "-jar", "target\todo-backend-1.0.0.jar" -WindowStyle Normal -Wait
