package org.example

class Utils implements Serializable {
  def steps
  Utils(steps) { this.steps = steps }
  void banner(String title) {
    def text = steps.libraryResource('org/example/banner.txt')
    steps.echo("${text}\n=== ${title} ===")
  }
}