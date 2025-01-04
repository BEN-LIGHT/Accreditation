package univ.gov.campusfaso.accreditations_service.api;

import univ.gov.campusfaso.accreditations_service.dto.CreateDemandeDTO;

/*
 * L'interface pour les méthodes généralistes
 * Les méthodes où plusieurs services des entités interagissent
 * */
public interface IClient {
	
	
	/*
	 * Méthode de création d'une demande d'accréditation
	 * Les services comme TypeDemande, Promoteur, Etablissements
	 * interviennent
	 * */
	void createDemandeAccreditation(CreateDemandeDTO createDemande);
	
}
