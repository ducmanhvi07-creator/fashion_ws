#!/bin/bash
# Script chạy Spring Boot Server - TheHill API
# Sử dụng: bash run.sh

echo ""
echo "======================================"
echo "  TheHill API - Spring Boot Server"
echo "======================================"
echo ""

echo "[*] Checking Maven..."
if [ ! -f "mvnw" ]; then
    echo "[X] Error: mvnw not found"
    echo "[*] Make sure you're in d:\\myproject\\api directory"
    exit 1
fi

echo "[✓] Maven wrapper found"

echo "[*] Cleaning & Building..."
./mvnw clean package -DskipTests -q

if [ $? -ne 0 ]; then
    echo "[X] Build failed"
    echo "[*] Error: Check database config in application.properties"
    exit 1
fi

echo "[✓] Build successful"

echo ""
echo "[*] Starting Spring Boot Server..."
echo "[*] Server will run at: http://localhost:8081 (or custom port)"
echo "[*] Press Ctrl+C to stop the server"
echo ""

./mvnw spring-boot:run
