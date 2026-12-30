# Build Guide
All modules should have versions ending in `-SNAPSHOT`


## Set gpg passphrase
### Linux
```
export GPG_TTY=$(passphrase)
```
### Windows
```
set GPG_TTY=passphrase
```


## Dry run
### Simulate the release to catch configuration or Git permission errors 
### without making real commits or tags:
```
mvn release:prepare -B -DdryRun=true
mvn release:clean
```

## Prepare the release
### Run the prepare goal to strip -SNAPSHOT from your version, run tests, commit, 
### create a Git tag, and bump the pom.xml to the next development -SNAPSHOT version:
```
mvn release:prepare -B
```

## Rollback
### If something goes wrong during the prepare stage, you can roll back with
```
mvn release:rollback
```

## Perform the release
### Check out the newly created tag in a clean workspace, build the project, and deploy the artifact to your configured repository:
```
mvn release:perform
```