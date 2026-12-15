package bowling;

/**
 * Le 10° tour, différent de tous les autres tours : il peut avoir trois lancers.
 * Il n'a pas de tour suivant.
 * La classe n'est pas publique, sa visibilité est limitée au package.
 */
class DernierTour extends Tour {

	private int quillesTroisiemeLancer = 0;

	DernierTour() {
		this.numero = 10;
		this.suivant = null; // Pas de tour suivant
	}

	@Override
	void enregistreLancer(int quillesAbattues) {
		if (quillesAbattues < 0) {
			throw new IllegalArgumentException("Ne peut pas être négatif");
		}
		if (quillesAbattues > 10) {
			throw new IllegalArgumentException("Max 10 quilles par lancer");
		}
		if (estTermine()) {
			throw new IllegalStateException("Le dernier tour est déjà terminé");
		}

		boulesLancees++;
		switch (boulesLancees) {
			case 1:
				quillesAbattuesLancer1 = quillesAbattues;
				break;
			case 2:
				if (!estUnStrike() && (quillesAbattuesLancer1 + quillesAbattues) > 10) {
					boulesLancees--;
					throw new IllegalArgumentException("Max 10 quilles sur les deux premiers lancers sans strike");
				}
				quillesAbattuesLancer2 = quillesAbattues;
				break;
			case 3:
				quillesTroisiemeLancer = quillesAbattues;
				break;
			default:
				throw new IllegalStateException("Trop de lancers dans le dernier tour");
		}
	}

	@Override
	int bonusPourStrike() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2;
	}

	@Override
	int scoreCumule() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesTroisiemeLancer;
	}

	@Override
	public boolean estTermine() {
		return (estUnStrike() || estUnSpare()) ? (boulesLancees == 3) : (boulesLancees == 2);
	}

	@Override
	public String toString() {
		return super.toString() + ", Troisième lancer: " + quillesTroisiemeLancer;
	}
}