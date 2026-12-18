#!/bin/bash

# 1. Folder where we install (standard for Linux/macOS)
INSTALL_DIR="$HOME/.local/bin"
JAR_PATH="$INSTALL_DIR/my_data_library.jar"

DOWNLOAD_URL=$(curl -s https://api.github.com/repos/MykhailoMatichak/my_data_library/releases/latest \
  | grep browser_download_url \
  | grep 'my_data_library-.*\.jar' \
  | grep -v 'plain' \
  | cut -d '"' -f 4)

if [ -z "$DOWNLOAD_URL" ]; then
    echo "❌ Error: Could not get the download URL from GitHub API."
    exit 1
fi

# 2. Create the folder if it doesn't exist
mkdir -p "$INSTALL_DIR"

echo "⏳ Downloading the program from GitHub..."
# 3. Download the jar file
curl -sL -o "$JAR_PATH" "$DOWNLOAD_URL"

# Check if the file was actually downloaded
if [ ! -f "$JAR_PATH" ]; then
    echo "❌ Error: Failed to download the file. Check the link."
    exit 1
fi

echo "⚙️ Creating the 'mylib' command..."
# 4. Create the wrapper file (our short command)
cat << 'EOF' > "$INSTALL_DIR/mylib"
#!/bin/bash
java -jar "$HOME/.local/bin/my_data_library.jar" "$@"
EOF

# 5. Make this command executable
chmod +x "$INSTALL_DIR/mylib"

# 6. AUTOMATIC PATH CHECK (for Mac and Linux)
if [[ ":$PATH:" != *":$HOME/.local/bin:"* ]]; then
    echo "🔧 Adding ~/.local/bin to the system PATH..."

    # Determine which config file is used (zsh for Mac, bash for Linux)
    if [ -n "$ZSH_VERSION" ] || [ "$(basename "$SHELL")" = "zsh" ]; then
        SHELL_RC="$HOME/.zshrc"
    else
        SHELL_RC="$HOME/.bashrc"
    fi

    # Add the path if it's not already there
    if ! grep -q 'export PATH="$HOME/.local/bin:$PATH"' "$SHELL_RC" 2>/dev/null; then
        echo 'export PATH="$HOME/.local/bin:$PATH"' >> "$SHELL_RC"
        echo "✅ Path added to $SHELL_RC"
    fi

    # Apply changes in the current session
    export PATH="$HOME/.local/bin:$PATH"
fi

echo "✅ Installation complete!"
echo "Now you can run the program with the command: mylib"