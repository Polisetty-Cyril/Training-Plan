# Day 1: Git and GitHub

## 1. Setup I did
- Installed Git and set my name and email: `git config --global user.name` / `user.email`
- Created an SSH key (`ssh-keygen -t ed25519`) and added the public key to GitHub
- Tested the connection with `ssh -T git@github.com`

## 2. Mental model
- Working directory: where I edit files
- Staging area: what I picked for the next commit (`git add`)
- Repository: saved history (`git commit`)
- Branch = a movable label pointing at a commit
- HEAD = where I am right now
- Remote (`origin`) = the copy of my repo on GitHub

## 3. Commands I used and what they do
| Command | What it does |
|---|---|
| `git init` | Turns a folder into a Git repo |
| `git status` | Shows what changed and what is staged |
| `git add <file>` | Stages a file |
| `git commit -m "msg"` | Saves staged changes into history |
| `git log --oneline` | Shows history in short form |
| `git switch -c <name>` | Creates and moves to a new branch |
| `git push -u origin <branch>` | Pushes a branch and sets its upstream |
| `git pull` | Brings remote changes into my local branch |
| `git branch -a` | Lists local and remote branches |

## 4. Workflow I followed today
1. Created a branch `Git-and-GitHub`
2. Committed my work on it
3. Pushed it to GitHub
4. Opened a Pull Request and used Squash and merge
5. Switched to `main`, ran `git pull`, deleted the old branch

## 5. Mistakes or surprises
- (Write anything that confused you or errored, and how you fixed it.
  Example: what happened with `git branch -d` after a squash merge?)

## 6. Questions I still have
- (Write at least one real question.)