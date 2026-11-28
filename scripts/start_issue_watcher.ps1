param(
    [string]$Repo = "Arvindvincentz/mika-phone",
    [int]$Interval = 15,
    [string]$Model = "flash",
    [switch]$Once,
    [switch]$DryRun,
    [switch]$RetryIdle
)

$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$WatcherScript = Join-Path $ScriptDir "issue_watcher.py"

if (-not (Get-Command python -ErrorAction SilentlyContinue)) {
    Write-Error "python is not installed or not on PATH."
    exit 1
}

if (-not (Get-Command gh -ErrorAction SilentlyContinue)) {
    Write-Error "gh CLI is not installed or not on PATH."
    exit 1
}

if (-not $DryRun -and ([string]::IsNullOrWhiteSpace($env:ANTIGRAVITY_LS_ADDRESS) -or [string]::IsNullOrWhiteSpace($env:ANTIGRAVITY_CSRF_TOKEN))) {
    Write-Error "ANTIGRAVITY_LS_ADDRESS and ANTIGRAVITY_CSRF_TOKEN must be set in this environment."
    exit 1
}

$ArgsList = @(
    $WatcherScript,
    "--repo", $Repo,
    "--interval", "$Interval",
    "--model", $Model
)
if ($Once) { $ArgsList += "--once" }
if ($DryRun) { $ArgsList += "--dry-run" }
if ($RetryIdle) { $ArgsList += "--retry-idle" }

& python @ArgsList
exit $LASTEXITCODE
