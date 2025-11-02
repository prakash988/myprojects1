# LEO 7G Enterprise - Complete Startup & Validation
# This script does everything needed to get the system running

param(
    [switch]$SkipDeps,
    [switch]$SkipPrisma,
    [switch]$RunTests
)

$ErrorActionPreference = "Continue"
$projectPath = "V:\LEO 7G\new LEO 7G\leo7g-enterprise"

# Colors
function Write-Success { param($msg) Write-Host $msg -ForegroundColor Green }
function Write-Info { param($msg) Write-Host $msg -ForegroundColor Cyan }
function Write-Warning { param($msg) Write-Host $msg -ForegroundColor Yellow }
function Write-Error { param($msg) Write-Host $msg -ForegroundColor Red }

Write-Info "`n========================================`n"
Write-Info "   LEO 7G ENTERPRISE - STARTUP SCRIPT`n"
Write-Info "========================================`n"

# Change to project directory
Write-Info "📂 Setting working directory..."
Set-Location $projectPath
Write-Success "✓ Working directory: $projectPath`n"

# Check prerequisites
Write-Info "🔍 Checking prerequisites..."
$nodeVersion = node --version 2>$null
$npmVersion = npm --version 2>$null

if ($nodeVersion) {
    Write-Success "✓ Node.js: $nodeVersion"
} else {
    Write-Error "✗ Node.js not found!"
    exit 1
}

if ($npmVersion) {
    Write-Success "✓ npm: $npmVersion"
} else {
    Write-Error "✗ npm not found!"
    exit 1
}

# Check .env file
if (Test-Path ".env") {
    Write-Success "✓ .env file found"
} else {
    Write-Warning "⚠ .env file not found - server may fail to start"
}

Write-Host ""

# Install dependencies
if (-not $SkipDeps) {
    Write-Info "📦 Installing dependencies..."
    $installOutput = npm install 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Success "✓ Dependencies installed`n"
    } else {
        Write-Error "✗ Dependency installation failed`n"
        Write-Host $installOutput
        exit 1
    }
} else {
    Write-Warning "⊘ Skipping dependency installation`n"
}

# Generate Prisma Client
if (-not $SkipPrisma) {
    Write-Info "🗄️  Generating Prisma Client..."
    $prismaOutput = npx prisma generate 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Success "✓ Prisma Client generated`n"
    } else {
        Write-Error "✗ Prisma generation failed`n"
        Write-Host $prismaOutput
        exit 1
    }
} else {
    Write-Warning "⊘ Skipping Prisma generation`n"
}

# Check for TypeScript errors (non-blocking)
Write-Info "🔎 Checking for TypeScript errors..."
$tscOutput = npx tsc --noEmit 2>&1
$errorCount = ($tscOutput | Select-String "error TS" | Measure-Object).Count

if ($errorCount -eq 0) {
    Write-Success "✓ No TypeScript errors`n"
} else {
    Write-Warning "⚠ Found $errorCount TypeScript error(s) - continuing anyway`n"
    # Show first 5 errors
    $tscOutput | Select-String "error TS" | Select-Object -First 5 | ForEach-Object {
        Write-Host "  $_" -ForegroundColor Gray
    }
    Write-Host ""
}

# Start the development server
Write-Info "🚀 Starting development server..."
Write-Host ""
Write-Success "========================================`n"
Write-Success "   Server starting on http://localhost:3000`n"
Write-Success "========================================`n"
Write-Info "Press Ctrl+C to stop the server`n"

if ($RunTests) {
    Write-Info "Will run validation tests in 5 seconds after server starts...`n"
    
    # Start server in background
    $serverJob = Start-Job -ScriptBlock {
        param($path)
        Set-Location $path
        npm run dev
    } -ArgumentList $projectPath
    
    # Wait for server to be ready
    Start-Sleep -Seconds 5
    
    # Run tests
    Write-Info "`n🧪 Running validation tests...`n"
    node scripts/validate-all.js
    
    # Stop server
    Stop-Job $serverJob
    Remove-Job $serverJob
} else {
    # Start server normally
    npm run dev
}
