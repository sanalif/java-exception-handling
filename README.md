# Java exception handling

## Checked Exceptions, Unchecked Exceptions, and Errors

Separate Java exercises illustrating different categories of exceptional conditions.

## Educational provenance and attribution

This README documents the existing coursework in the sanalif repository `105223004_AP11`. The original repository identifier preserves the Ikhsan / 105223004 assignment context; it is not a new authorship claim. Existing source comments, educational examples, and any original attributions remain the author’s work. Exact institutional or sole-author attribution has not been independently verified. The original assignment identifier is retained for provenance; no license grant is made by this documentation.

No existing README was present in the collected snapshot.

## Files and behavior

- `checked/Main.java`: Catches IOException around FileReader and BufferedReader.
- `checked/data.txt`: An empty fixture; its actual location differs from the source lookup path.
- `unchecked/Main.java`: Catches an out-of-bounds array access. The later division is 10 / 5, so it is not a divide-by-zero example.
- `error/Main.java`: Intentionally attempts an extremely large long array allocation and catches OutOfMemoryError.

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations

**Safety warning:** do not run error.Main as part of routine exploration; it deliberately attempts memory exhaustion. checked.Main requests src/data.txt, which is absent from this snapshot. The supplied checked/data.txt is empty. Resource handling could use try-with-resources. No tests were found.

## Audit scope

Static inspection of the downloaded default branch (`main`) only. Other branches and Git history were not scanned. Source was not compiled or executed, dependencies were not installed, and no runtime results are claimed. This README is a local draft for review; the original repository and source files were not modified.
## Repository identity

Current repository: `sanalif/java-exception-handling`. Original repository identifier: `105223004_AP11`. The original coursework context and contribution history are retained.
