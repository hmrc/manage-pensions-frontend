import sbt.*

object AppDependencies {

  private val bootstrapVersion = "10.10.0"

  val compile: Seq[ModuleID] = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc" %% "bootstrap-frontend-play-30" % bootstrapVersion,
    "uk.gov.hmrc" %% "domain-play-30"             % "13.0.0",
    "uk.gov.hmrc" %% "play-partials-play-30"      % "10.2.0",
    "uk.gov.hmrc" %% "play-frontend-hmrc-play-30" % "13.19.0",
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"          %% "bootstrap-test-play-30" % bootstrapVersion,
    "org.scalatestplus"    %% "scalacheck-1-17"        % "3.2.18.0",
    "org.jsoup"            %  "jsoup"                  % "1.24.1",
    "io.github.wolfendale" %% "scalacheck-gen-regexp"  % "1.1.0"
  ).map(_ % Test)

  def apply(): Seq[ModuleID] = compile ++ test
}
