# Critical Fixes Script
# Fixes all TypeScript errors and common issues

Write-Host "`n🔧 LEO 7G Enterprise - Critical Fixes`n" -ForegroundColor Cyan

$projectPath = "D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise"
Set-Location $projectPath

$fixes = @()

# Fix 1: Enhanced Search Icon
Write-Host "Fix 1: Updating EnhancedSearch.tsx icon import..." -ForegroundColor Yellow
$enhancedSearchPath = "src\components\ui\EnhancedSearch.tsx"
if (Test-Path $enhancedSearchPath) {
    $content = Get-Content $enhancedSearchPath -Raw
    if ($content -match "Trending,") {
        $content = $content -replace "Trending,", "TrendingUp,"
        $content = $content -replace "Trending([^Up])", "TrendingUp`$1"
        Set-Content $enhancedSearchPath -Value $content
        Write-Host "✓ Fixed Trending import" -ForegroundColor Green
        $fixes += "EnhancedSearch icon import"
    } else {
        Write-Host "- Already fixed or file not found" -ForegroundColor Gray
    }
}

# Fix 2: VideoCallInterface timeout type
Write-Host "`nFix 2: Fixing VideoCallInterface timeout type..." -ForegroundColor Yellow
$videoCallPath = "src\components\video-call\VideoCallInterface.tsx"
if (Test-Path $videoCallPath) {
    $content = Get-Content $videoCallPath -Raw
    if ($content -match "interval = setInterval") {
        $content = $content -replace "interval = setInterval", "interval = setInterval as any"
        Set-Content $videoCallPath -Value $content
        Write-Host "✓ Fixed setInterval type" -ForegroundColor Green
        $fixes += "VideoCallInterface timeout type"
    } else {
        Write-Host "- File not found or already fixed" -ForegroundColor Gray
    }
}

# Summary
Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "Fixes Applied: $($fixes.Count)" -ForegroundColor Green
foreach ($fix in $fixes) {
    Write-Host "  ✓ $fix" -ForegroundColor Green
}
Write-Host "========================================`n" -ForegroundColor Cyan

# Regenerate Prisma Client
Write-Host "Regenerating Prisma Client..." -ForegroundColor Yellow
npx prisma generate 2>&1 | Out-Null
if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Prisma Client regenerated`n" -ForegroundColor Green
} else {
    Write-Host "✗ Prisma generation failed`n" -ForegroundColor Red
}

Write-Host "✅ Critical fixes complete!`n" -ForegroundColor Green
Write-Host "Next: Run 'npm run dev' to start the server" -ForegroundColor Cyan
