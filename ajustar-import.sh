#!/usr/bin/env bash
# Confere todos os "import net.minecraft..." do mod contra o Minecraft baixado
# e corrige automaticamente as classes que mudaram de pacote.
lista=$(mktemp)
while IFS= read -r jar; do
  unzip -Z1 "$jar" 2>/dev/null | grep '^net/minecraft/.*\.class$'
done < <(find "$HOME/.gradle" .gradle -name '*.jar' 2>/dev/null | grep -i minecraft) | sed 's/\.class$//; s#/#.#g' | sort -u > "$lista"

if [ ! -s "$lista" ]; then
  echo "Minecraft nao localizado; mantendo os imports originais."
  exit 0
fi

grep -rhoE '^import net\.minecraft\.[A-Za-z0-9_.]+;' src/main/java | sed 's/^import //; s/;$//' | sort -u |
while IFS= read -r classe; do
  grep -qxF "$classe" "$lista" && continue
  nome=${classe##*.}
  nova=$(grep -E "\.${nome}\$" "$lista")
  if [ "$(printf '%s\n' "$nova" | grep -c .)" = "1" ]; then
    echo "Corrigido: $classe -> $nova"
    grep -rlF "import $classe;" src/main/java | xargs sed -i "s/^import ${classe//./\\.};/import $nova;/"
  else
    echo "AVISO: nao foi possivel corrigir $classe"
  fi
done
rm -f "$lista"
