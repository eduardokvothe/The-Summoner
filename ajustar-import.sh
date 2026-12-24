#!/usr/bin/env bash
# Descobre em qual pacote do Minecraft esta a classe BuiltInClientRegistries
# e corrige a linha de import antes de compilar.
alvo=src/main/java/com/thesummoner/TheSummonerClient.java
classe=""
while IFS= read -r jar; do
  classe=$(unzip -Z1 "$jar" 2>/dev/null | grep -m1 '/BuiltInClientRegistries\.class$')
  [ -n "$classe" ] && break
done < <(find "$HOME/.gradle" .gradle -name '*.jar' 2>/dev/null | grep -i minecraft)
if [ -z "$classe" ]; then
  echo "Classe nao localizada; mantendo o import original."
  exit 0
fi
nome=${classe%.class}
nome=${nome//\//.}
echo "Encontrada: $nome"
sed -i "s/^import .*\.BuiltInClientRegistries;/import $nome;/" "$alvo"
