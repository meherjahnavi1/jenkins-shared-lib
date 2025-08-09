def call(String requirements = 'requirements.txt') {
  sh """
    python3 -m venv .venv
    . .venv/bin/activate
    pip install --upgrade pip
    if [ -f ${requirements} ]; then pip install -r ${requirements}; fi
  """
}