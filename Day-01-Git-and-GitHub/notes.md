# Day 1: Git and GitHub

## 1. Setup I did
- Installed Git and set my name and email: `git config --global user.name` / `user.email`
- Created an SSH key (`ssh-keygen -t ed25519`) and added the public key to GitHub
- Tested the connection with `ssh -T git@github.com`
- Changed Git's editor from vi to nano: `git config --global core.editor "nano"`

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
| `git log --oneline --graph --all` | Shows history, including branches, as a graph |
| `git switch -c <name>` | Creates and moves to a new branch |
| `git push -u origin <branch>` | Pushes a branch and sets its upstream |
| `git pull` | Brings remote changes into my local branch |
| `git branch -a` | Lists local and remote branches |

## 4. Workflow I followed today
1. Created a branch `Git-and-GitHub`
2. Committed my work on it
3. Pushed it to GitHub
4. Opened a Pull Request and used Squash and merge (the option is in the dropdown arrow next to the merge button)
5. Switched to `main` and ran `git pull`. I kept the old branch instead of deleting it.

## 5. Merge, conflicts and rebase
- **Fast-forward:** one branch is simply behind the other, so Git just moves the label forward. No merge commit.
- **Merge commit:** both branches have new commits, so Git adds one commit with two parents that joins them. History looks like a diamond.
- **Conflict:** two branches changed the same line differently. Git stops and puts markers in the file:
  `<<<<<<< HEAD` (my current branch), `=======`, `>>>>>>> other-branch` (incoming).
  I edit the file to the final text, delete all marker lines, then `git add <file>` and `git commit --no-edit` (or `git rebase --continue`).
- **Rebase:** replays my commits on top of another branch. History becomes a straight line, and my commit gets a **new ID** because it has a new parent.
- Rule: only rebase commits nobody else has pulled.
- Escape hatches: `git merge --abort` and `git rebase --abort`.

## 6. Undoing things
| Where is the mistake? | Undo with |
|---|---|
| Only in my files (not staged) | `git restore <file>` (permanent, edit is lost) |
| Staged | `git restore --staged <file>` (keeps the edit, unstages it) |
| In a commit, not pushed | `git reset` |
| In a commit, already pushed | `git revert <commit>` |

The three kinds of reset (each removes the commit from history):
- `git reset --soft HEAD~1`: changes stay **staged**
- `git reset HEAD~1` (mixed, default): changes stay but **unstaged**
- `git reset --hard HEAD~1`: changes are **deleted**

`git revert HEAD --no-edit` adds a new commit that cancels the old one. The old commit stays in history.

## 7. Reflog (the safety net)
- `git reflog` lists every place HEAD has been.
- After `git reset --hard`, the "lost" commit can still be found there and restored with `git reset --hard <commit-id>`.

## 8. My own answers (to fill in, in my own words)
- Why can a commit be recovered after `reset --hard`?
- Why is `revert` safe for shared history and `reset` not?
- If a password is pushed by mistake, which one do I use, and what else must I do?