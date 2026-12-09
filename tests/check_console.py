"""Exercise all compiled Java checkers against an intentionally incorrect program."""
import os
import re
import subprocess
import tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
CHECKERS = sorted(ROOT.glob("module-*/**/TaskTests.java"))
assert len(CHECKERS) == 74
env = {**os.environ, "NO_COLOR": "1"}

for path in CHECKERS:
    source = path.read_text(encoding="utf-8")
    package = re.search(r"^package ([\w.]+);", source, re.M).group(1)
    classes = path.parents[5] / "target" / "classes"
    assert (classes / Path(*package.split(".")) / "TaskTests.class").is_file(), path
    assert "__incorrect_kublab_test_output__" not in source
    with tempfile.TemporaryDirectory() as directory:
        tmp = Path(directory)
        stub = tmp / "Main.java"
        stub.write_text(
            f'package {package}; public class Main {{ public static void main(String[] args) {{ System.out.println("__incorrect_kublab_test_output__"); }} }}',
            encoding="utf-8",
        )
        subprocess.run(["javac", "-encoding", "UTF-8", "-d", str(tmp), str(stub)], check=True, timeout=20)
        result = subprocess.run(
            ["java", "-Dfile.encoding=UTF-8", "-cp", os.pathsep.join((str(tmp), str(classes))), package + ".TaskTests"],
            cwd=ROOT, env=env, capture_output=True, encoding="utf-8", errors="replace", timeout=15,
        )
        log = result.stdout + result.stderr
        assert result.returncode == 1, (path, log)
        assert "01  Локальная проверка" in log and "Проверка не пройдена" in log, (path, log)
        assert "02  Серверная проверка" not in log and "КОД ЗАЧЁТА:" not in log, (path, log)
        assert "\033[" not in log, (path, log)
print(f"Verified local failure and no premature credit in all {len(CHECKERS)} Java tasks and projects.")
