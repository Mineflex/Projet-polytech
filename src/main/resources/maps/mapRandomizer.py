
from pathlib import Path
import shutil
import re
import random

fichier = Path(" MAP FINI, NE PAS LANCER")

contenu = fichier.read_text(encoding="utf-8")

# Créer une sauvegarde
shutil.copy2(fichier, str(fichier) + ".backup")

# Chiffres possibles : 0, 1, 2, 4, 5, 6
nombres_possibles = [0, 1, 2, 4, 5, 6]

contenu = re.sub(
    r'\b0\b',
    lambda match: str(random.choice(nombres_possibles)),
    contenu
)

fichier.write_text(contenu, encoding="utf-8")

print("Fini")
