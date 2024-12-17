package univ.gov.campusfaso.accreditations_service.dao.entity.enums;

import java.util.Arrays;

public enum ETypePromoteur {
	PHYSIQUE("Physique"),
	MORALE("Morale");
	
	private final String typePromoteur;
	
	ETypePromoteur(String typePromoteur) {
		this.typePromoteur = typePromoteur;
	}
	
	// Method to get enum by displayName
	public static ETypePromoteur fromTypePromoteur(String typePromoteur) {
		return Arrays.stream(ETypePromoteur.values())
					   .filter(eTypePromoteur -> eTypePromoteur.getTypePromoteur().equalsIgnoreCase(typePromoteur))
					   .findFirst()
					   .orElseThrow(() -> new IllegalArgumentException("Unknown nomVille: " + typePromoteur));
	}
	
	public String getTypePromoteur() {
		return typePromoteur;
	}
}
