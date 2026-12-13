import java.nio.file.{Files, Path, Paths}
import java.security.MessageDigest
import scala.jdk.CollectionConverters.*

/** Checks each `<name>.txt` against the expected hash in `<name>.sha256`.
  *
  * Usage: Main [dir]   (default: ../antlr_output)
  * Exit code 0 when every txt file matches, 1 otherwise.
  */
@main def Main(args: String*): Unit =
  val dir = Paths.get(args.headOption.getOrElse("../antlr_output"))

  val txtFiles = Files.list(dir).iterator.asScala
    .filter(p => Files.isRegularFile(p) && p.getFileName.toString.endsWith(".txt"))
    .toList
    .sortBy(_.getFileName.toString)

  if txtFiles.isEmpty then
    System.err.println(s"No .txt files found in $dir")
    sys.exit(1)

  val results = txtFiles.map(check)
  val failed = results.count(!_)
  println(s"\n${results.size - failed}/${results.size} OK")
  sys.exit(if failed == 0 then 0 else 1)

def check(txt: Path): Boolean =
  val name = txt.getFileName.toString.stripSuffix(".txt")
  val shaFile = txt.resolveSibling(s"$name.sha256")

  if !Files.exists(shaFile) then
    println(s"MISSING  ${txt.getFileName}  (no $name.sha256)")
    false
  else
    // Accept both a bare hash and `sha256sum` output ("<hash>  <file>").
    val expected = Files.readString(shaFile).trim.split("\\s+").head.toLowerCase
    val actual = sha256(txt)
    if actual == expected then
      println(s"OK       ${txt.getFileName}  $actual")
      true
    else
      println(s"MISMATCH ${txt.getFileName}")
      println(s"  expected $expected")
      println(s"  actual   $actual")
      false

def sha256(file: Path): String =
  MessageDigest.getInstance("SHA-256")
    .digest(Files.readAllBytes(file))
    .map(b => f"${b & 0xff}%02x")
    .mkString
