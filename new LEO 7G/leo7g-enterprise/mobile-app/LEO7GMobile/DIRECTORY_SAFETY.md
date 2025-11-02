# LEO7G Mobile App - Directory Safety Guide

## 🚨 CRITICAL: Always Verify Directory Before Running Commands

### Mobile App Directory (React Native/Expo):
```
D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise\mobile-app\LEO7GMobile\
```

### Web App Directory (Next.js):
```
D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise\
```

## Safety Commands:

### 1. Navigate to Mobile App:
```powershell
Set-Location "d:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise\mobile-app\LEO7GMobile"
```

### 2. Verify Current Directory:
```powershell
pwd
```
Should show: `D:\DiskV\LEO 7G\new LEO 7G\leo7g-enterprise\mobile-app\LEO7GMobile`

### 3. Start Mobile App:
```powershell
npx expo start --web
```

## Directory Identifiers:
- **Mobile App**: Contains `App.tsx`, `expo` in package.json, `src/screens/`
- **Web App**: Contains `next.config.ts`, `src/app/`, Next.js dependencies

## ⚠️ WARNING:
NEVER run Expo commands from the web app directory!
ALWAYS verify `pwd` before running any commands!