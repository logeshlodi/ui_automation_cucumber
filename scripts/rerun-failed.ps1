# Re-runs only the scenarios listed in target/rerun.txt (written by Cucumber's rerun plugin).
# Pass the same profile you used first, for example: .\scripts\rerun-failed.ps1 -Plab
$rerunFile = "target/rerun.txt"
if (-not (Test-Path $rerunFile) -or (Get-Item $rerunFile).Length -eq 0) {
    Write-Output "Nothing to re-run: $rerunFile is missing or empty."
    exit 0
}

$features = ((Get-Content $rerunFile -Raw) -split '\s+' | Where-Object { $_ }) -join ','
Copy-Item $rerunFile target/rerun-previous.txt -Force
mvn --batch-mode --no-transfer-progress verify "-Dcucumber.features=$features" @args
exit $LASTEXITCODE
