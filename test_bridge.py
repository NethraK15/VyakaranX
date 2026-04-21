import subprocess
import sys

def test_java_api(sentence):
    process = subprocess.Popen(
        ['java', '-Dfile.encoding=UTF-8', '-cp', 'bin;C:/Users/nethr/Downloads/antlr-4.10.1-complete.jar', 'SemanticApi'],
        stdin=subprocess.PIPE,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
        text=False
    )
    
    # Send UTF-8 encoded bytes
    stdout, stderr = process.communicate(input=sentence.encode('utf-8'))
    
    print("STDOUT:")
    print(stdout.decode('utf-8'))
    
    if stderr:
        print("STDERR:")
        print(stderr.decode('utf-8'))

if __name__ == "__main__":
    test_java_api("लड़का आम खाता है")
