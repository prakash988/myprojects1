package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosLa1x}
 * </p>
 * <p>
 * Description: CRONOS LA1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 17:26
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosLa1x extends BCiCommonCronosC39Data {

	/**
	 * Gets num aff.
	 *
	 * @return the num aff
	 */
	@CSVColumnMapping(names = "NUM_AFF", ord = 8, wordLengths = 10)
	String getNumAff();

	/**
	 * Gets num lig aff.
	 *
	 * @return the num lig aff
	 */
	@CSVColumnMapping(names = "NUM_LIG_AFF", ord = 9, wordLengths = 5)
	String getNumLigAff();

	/**
	 * Gets id titre.
	 *
	 * @return the id titre
	 */
	@CSVColumnMapping(names = "ID_TITRE", ord = 10, wordLengths = 15)
	String getIdTitre();

	/**
	 * Gets nb veh.
	 *
	 * @return the nb veh
	 */
	@CSVColumnMapping(names = "NB_VEH", ord = 11, wordLengths = 5)
	String getNbVeh();

	/**
	 * Gets commentaire.
	 *
	 * @return the commentaire
	 */
	@CSVColumnMapping(names = "COMMENTAIRE", ord = 12, wordLengths = 140)
	String getCommentaire();

	/**
	 * Gets type fiche prix.
	 *
	 * @return the type fiche prix
	 */
	@CSVColumnMapping(names = "TYPE_FICHE_PRIX", ord = 13, wordLengths = 1)
	String getTypeFichePrix();

	/**
	 * Gets delai paiement.
	 *
	 * @return the delai paiement
	 */
	@CSVColumnMapping(names = "DELAI_PAIEMENT", ord = 14, wordLengths = 5)
	String getDelaiPaiement();

	/**
	 * Gets montant remise ex.
	 *
	 * @return the montant remise ex
	 */
	@CSVColumnMapping(names = "MONTANT_REMISE_EX", ord = 15, wordLengths = 11)
	String getMontantRemiseEx();

	/**
	 * Gets libelle remise ex.
	 *
	 * @return the libelle remise ex
	 */
	@CSVColumnMapping(names = "LIBELLE_REMISE_EX", ord = 16, wordLengths = 256)
	String getLibelleRemiseEx();

	/**
	 * Gets texte bas fac.
	 *
	 * @return the texte bas fac
	 */
	@CSVColumnMapping(names = "TEXTE_BAS_FAC", ord = 17, wordLengths = 420)
	String getTexteBasFac();

	/**
	 * Gets montant valo.
	 *
	 * @return the montant valo
	 */
	@CSVColumnMapping(names = "MONTANT_VALO", ord = 18, wordLengths = 11)
	String getMontantValo();

	/**
	 * Gets statut valo.
	 *
	 * @return the statut valo
	 */
	@CSVColumnMapping(names = "STATUT_VALO", ord = 19, wordLengths = 1)
	String getStatutValo();

	/**
	 * Gets date maj valo.
	 *
	 * @return the date maj valo
	 */
	@CSVColumnMapping(names = "DATE_MAJ_VALO", metadata = "yyyyMMdd", ord = 20, wordLengths = 8)
	Date getDateMajValo();

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	@CSVColumnMapping(names = "USER_CREATION", ord = 21, wordLengths = 8)
	String getUserCreation();

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	@CSVColumnMapping(names = "DATE_CREATION", metadata = "yyyyMMdd", ord = 22, wordLengths = 8)
	Date getDateCreation();

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	@CSVColumnMapping(names = "DATE_MODIF", metadata = "yyyyMMdd", ord = 23, wordLengths = 8)
	Date getDateModif();

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	@CSVColumnMapping(names = "USER_MODIF", ord = 24, wordLengths = 8)
	String getUserModif();

	/**
	 * Gets psv demandeur.
	 *
	 * @return the psv demandeur
	 */
	@CSVColumnMapping(names = "PSV_DEMANDEUR", ord = 25, wordLengths = 7)
	String getPsvDemandeur();

	/**
	 * Gets psv facture.
	 *
	 * @return the psv facture
	 */
	@CSVColumnMapping(names = "PSV_FACTURE", ord = 26, wordLengths = 7)
	String getPsvFacture();

	/**
	 * Gets psv bene vente.
	 *
	 * @return the psv bene vente
	 */
	@CSVColumnMapping(names = "PSV_BENE_VENTE", ord = 27, wordLengths = 7)
	String getPsvBeneVente();

	/**
	 * Gets date annulation aff.
	 *
	 * @return the date annulation aff
	 */
	@CSVColumnMapping(names = "DATE_ANNULATION_AFF", metadata = "yyyyMMdd", ord = 28, wordLengths = 8)
	Date getDateAnnulationAff();

	/**
	 * Gets user annulation.
	 *
	 * @return the user annulation
	 */
	@CSVColumnMapping(names = "USER_ANNULATION", ord = 29, wordLengths = 8)
	String getUserAnnulation();

	/**
	 * Gets options creation.
	 *
	 * @return the options creation
	 */
	@CSVColumnMapping(names = "OPTIONS_CREATION", ord = 30, wordLengths = 1000)
	String getOptionsCreation();

	/**
	 * Gets statut.
	 *
	 * @return the statut
	 */
	@CSVColumnMapping(names = "STATUT", ord = 31, wordLengths = 1)
	String getStatut();

}
