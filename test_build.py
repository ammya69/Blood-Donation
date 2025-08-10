import os
import subprocess
import sys

def run_command(command, description):
    print(f"\n{'='*50}")
    print(f"Testing: {description}")
    print(f"Command: {command}")
    print(f"{'='*50}")
    
    try:
        result = subprocess.run(command, shell=True, capture_output=True, text=True, timeout=60)
        print("STDOUT:")
        print(result.stdout)
        if result.stderr:
            print("STDERR:")
            print(result.stderr)
        print(f"Return Code: {result.returncode}")
        return result.returncode == 0
    except subprocess.TimeoutExpired:
        print("Command timed out after 60 seconds")
        return False
    except Exception as e:
        print(f"Error running command: {e}")
        return False

def main():
    print("Blood Donation App - Build Verification Test")
    print("=" * 60)
    
    # Test Gradle wrapper
    success1 = run_command("gradlew.bat --version", "Gradle Version Check")
    
    # Test clean task
    success2 = run_command("gradlew.bat clean", "Gradle Clean Task")
    
    # Test project sync (lightweight)
    success3 = run_command("gradlew.bat help", "Gradle Help Task")
    
    print(f"\n{'='*60}")
    print("FINAL RESULTS:")
    print(f"Gradle Version Check: {'✅ PASS' if success1 else '❌ FAIL'}")
    print(f"Gradle Clean Task: {'✅ PASS' if success2 else '❌ FAIL'}")
    print(f"Gradle Help Task: {'✅ PASS' if success3 else '❌ FAIL'}")
    
    if success1 and success2 and success3:
        print("\n🎉 BUILD SYSTEM IS WORKING! 🎉")
        print("You can now open the project in Android Studio.")
        print("The 'module()' method error should be completely resolved.")
    else:
        print("\n⚠️ Some issues detected. Check the output above.")
    
    print(f"{'='*60}")

if __name__ == "__main__":
    main()
