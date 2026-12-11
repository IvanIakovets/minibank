#!/bin/bash

# Определяем, какая среда сейчас активна
CURRENT=$(grep -o 'gateway-[a-z]*' nginx/nginx.conf | head -1)
if [ "$CURRENT" == "gateway-blue" ]; then
    TARGET="gateway-green"
else
    TARGET="gateway-blue"
fi

echo "Переключаем трафик с $CURRENT на $TARGET..."

# Создаём временный файл с новым конфигом
sed "s/server $CURRENT:8080;/server $TARGET:8080;/" nginx/nginx.conf > nginx/nginx.conf.tmp

# Атомарно заменяем старый файл новым (это предотвращает чтение "полузаписанного" файла)
mv nginx/nginx.conf.tmp nginx/nginx.conf

# Даём Docker время, чтобы "увидеть" изменения
sleep 1

# Перезагружаем Nginx
docker exec minibank-nginx nginx -s reload

echo "Трафик переключён на $TARGET!"