# Runbook
How to get the code, deploy, roll back, and read logs for the application in Azure using CI/CD.

## Prerequisites
* Git and SSH access to GitHub configured.
* [GitHub CLI (`gh`)](https://github.com) installed and authenticated.
* [Azure CLI (`az`)](https://microsoft.com) installed and authenticated (for reading logs).
* **GitHub Repository Secrets:** `AZURE_CLIENT_ID`, `AZURE_TENANT_ID`, `AZURE_SUBSCRIPTION_ID` (configured for OIDC login).
* **GitHub Repository Variables:** `AZURE_RESOURCE_GROUP`, `ALERT_EMAIL`.
* **Terminal Variables:** Set these in your terminal session before running Azure commands:
  ```bash
  NAME=sebastian
  RESOURCE_GROUP=\$(az group list --query "[0].name" --output tsv)
  IDENTITY_NAME=id-waypoint-pipeline-\$NAME
  APP_NAME=app-waypoint-\$NAME
  APP_URL=https://\$APP_NAME.azurewebsites.net
  ```

## Get the Code
If you do not have the repository locally:
```bash
git clone git@github.com:Svgz88/svgzOps.git
cd svgzOps
```

If you already have the repository locally:
```bash
cd svgzOps
git switch main
git pull origin main
```

## Deploy
Changes are deployed to Azure automatically when pushed to `main`, or can be triggered manually via GitHub CLI:
```bash
gh workflow run infra-deploy-pipeline.yml
```

Verify that the deployment succeeded:
```bash
LAST_RUN=\$(gh run list \
  --workflow infra-deploy-pipeline.yml \
  --limit 1 \
  --json databaseId \
  --jq '.[0].databaseId')
gh run watch "\$LAST_RUN"
```

## Roll Back
If a deploy breaks the application, revert the broken commit on `main` and trigger the pipeline again.

1. Find the commit hash of the broken change:
   ```bash
   git log -n 5 --oneline
   ```
2. Revert the commit and push to `main`:
   ```bash
   git revert <commit-hash>
   git push origin main
   ```
3. Run the deployment pipeline again (if not triggered automatically by push):
   ```bash
   gh workflow run infra-deploy-pipeline.yml
   ```

## Logs
Application logs are located in Azure:

* **Via Azure CLI:**
  ```bash
  az webapp log tail --name "\(APP_NAME" --resource-group "\)RESOURCE_GROUP"
  ```
* **Via Azure Portal:** Open your **App Service** (`$APP_NAME`) in the Azure Portal, go to **Monitoring** in the left menu, and click **Log stream**.