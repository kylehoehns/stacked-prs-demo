# stacked-prs-demo

A live example of [GitHub stacked pull requests](https://docs.github.com/en/pull-requests/get-started/about-stacked-prs),
which went into public preview on 30 July 2026.

The point of this repo is that the pull requests **stay open**. Go look at them.

## What to look at

Open any PR in the stack and check three things:

1. **The stack map in the merge box.** Every PR shows the whole chain and which layer you're on.
2. **The diff size.** Each PR shows only its own layer, not the cumulative change.
3. **The base branch**, just under the title. Only the bottom PR targets `main`; each of the
   others targets the branch of the PR below it.

Then look at the **Checks** tab on a middle PR. CI runs on every layer, including the ones whose
base branch isn't `main` — no workflow changes needed to make that happen.

## One gotcha worth knowing

This repo's workflow triggers on `pull_request: branches: [main]`, which filters on a PR's **base
branch**. Only PR #1 targets `main` — the rest target the branch below them. GitHub's stack support
is supposed to run those workflows for every PR in the stack anyway, and it does.

But when the stack was first created, PRs #2 and #3 showed *no checks at all*. `gh stack submit`
opens the pull requests and *then* links them into a stack, so their `opened` events were evaluated
before the stack existed and the base-branch filter excluded them. Closing and reopening each PR
fired the event again, and CI then ran and passed on both — with the `[main]` filter still in place.

So the documented behaviour is real. Just check your middle PRs actually got checks the first time
you build a stack, and re-trigger them if they didn't.

## The stack

One small feature — an in-memory bookmarks API — split on real boundaries instead of shipped as
one branch.

```
main
 └── feat/domain    #1  Bookmark record + repository      ← targets main
      └── feat/service   #2  service + unit tests
           └── feat/api      #3  REST controller
                └── feat/docs     #4  docs + request examples
```

Read bottom-up. `#1` is the foundation and could merge on its own today; `#4` depends on
everything under it.

## Why bother splitting it

The whole feature is a couple of hundred lines. As one pull request that's a single review nobody
schedules time for. As four, each layer is small enough that someone reads it properly, and three
of them can be reviewed and merged while the fourth is still being written.

That matters more now that coding agents produce changes faster than humans review them.

## Running it

```sh
./mvnw spring-boot:run
curl -s localhost:8080/bookmarks | jq
```

`requests.http` has ready-made requests for the three endpoints if your editor runs them.

## Build it yourself

```sh
gh extension install github/gh-stack   # optional — the browser works too
gh stack init feat/domain feat/service feat/api feat/docs
gh stack submit
```

You don't need the CLI. Open each PR in the browser with its base set to the branch below it, and
GitHub offers a **Preview stack** banner that links them together.
