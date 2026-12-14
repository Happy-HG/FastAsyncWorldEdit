# Fork changes (Happy-HG)

This branch is a modified version of FastAsyncWorldEdit (GPL-3.0, see LICENSE).
Base: upstream commit 8256013919890ae1fbbda49de792aa12e5ad4ce2 "26.3 Support (#3661)".
Date of this summary: 2026-12-14.

Changes compared to the base:

- build: the 26.3 adapter dev bundle is pinned to `26.3.build.135-beta`, so the jar also runs on Paper 26.3 build 135.
- fix: entities without NBT (Entity#save() == false) are skipped in copy/paste instead of throwing a NullPointerException
  that aborted //stack, //move and //paste.
- fix: an exclusive region mask manager (e.g. PlotSquared) is skipped only when a cached mask covers the player; before,
  the player stayed restricted to the first plot edited in the session.
- backport: upstream commit 46b1e1d77 "fix: stop assuming unknown palettes are global" (#3688, FastAsyncWorldEdit 2.16.1),
  unchanged.
- feat: without per-player schematics, `//schem list <filter>` searches all subfolders of the schematics folder and shows
  matches with their relative path; a folder path without the trailing '/' lists that folder.
- fix: clipboard (disk clipboard) and schematic entities fall back to the vanilla lowercase "id" when "Id" is missing;
  an entity without any id or position is skipped with a warning instead of aborting the load (upstream issue #2494).

Changed source lines are marked with "Happy-HG fork" comments.
