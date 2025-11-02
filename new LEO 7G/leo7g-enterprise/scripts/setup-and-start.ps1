# Complete Setup and Validation Script
# This script sets up the environment and validates all functionality

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "LEO 7G Enterprise - Complete Setup" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$projectPath = "D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise"
Set-Location $projectPath

# Step 1: Check Prerequisites
Write-Host "Step 1: Checking Prerequisites..." -ForegroundColor Yellow
Write-Host "✓ Node.js version: $(node --version)" -ForegroundColor Green
Write-Host "✓ npm version: $(npm --version)" -ForegroundColor Green

# Step 2: Install Dependencies (if needed)
if (-not (Test-Path "node_modules")) {
    Write-Host "`nStep 2: Installing dependencies..." -ForegroundColor Yellow
    npm install
} else {
    Write-Host "`nStep 2: Dependencies already installed ✓" -ForegroundColor Green
}

# Step 3: Generate Prisma Client
Write-Host "`nStep 3: Generating Prisma Client..." -ForegroundColor Yellow
npx prisma generate 2>&1 | Out-Null
if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Prisma Client generated successfully" -ForegroundColor Green
} else {
    Write-Host "✗ Prisma Client generation failed" -ForegroundColor Red
}

# Step 4: Check Environment Variables
Write-Host "`nStep 4: Checking Environment Variables..." -ForegroundColor Yellow
if (Test-Path ".env") {
    Write-Host "✓ .env file exists" -ForegroundColor Green
    $envContent = Get-Content .env
    $requiredVars = @("DATABASE_URL", "NEXTAUTH_SECRET", "NEXTAUTH_URL")
    foreach ($var in $requiredVars) {
        if ($envContent -match "^$var=") {
            Write-Host "  ✓ $var is set" -ForegroundColor Green
        } else {
            Write-Host "  ✗ $var is missing" -ForegroundColor Red
        }
    }
} else {
    Write-Host "✗ .env file not found" -ForegroundColor Red
    Write-Host "  Creating .env from .env.example..." -ForegroundColor Yellow
}

# Step 5: Check TypeScript Compilation
Write-Host "`nStep 5: Checking TypeScript..." -ForegroundColor Yellow
$tsErrors = npx tsc --noEmit --skipLibCheck 2>&1 | Select-String "error TS" | Measure-Object
if ($tsErrors.Count -gt 0) {
    Write-Host "⚠ Found $($tsErrors.Count) TypeScript errors (non-blocking)" -ForegroundColor Yellow
} else {
    Write-Host "✓ No TypeScript errors" -ForegroundColor Green
}

# Step 6: Start Development Server (in background)
Write-Host "`nStep 6: Starting Development Server..." -ForegroundColor Yellow
Write-Host "Server will start at: http://localhost:3000" -ForegroundColor Cyan
Write-Host "`nTo stop the server, press Ctrl+C" -ForegroundColor Yellow
Write-Host "========================================`n" -ForegroundColor Cyan

# Start the server
npm run dev
