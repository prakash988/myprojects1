package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCronosLa1xEO}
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
 * @date 03.02.2021 9:21
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosLa1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.CRONOS_LA1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.CRONOS_LA1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.CRONOS_LA1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosLa1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_AFF_LENGTH)
	private String numAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_LIG_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_LIG_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_LIG_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_LIG_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NUM_LIG_AFF_LENGTH)
	private String numLigAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.ID_TITRE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.ID_TITRE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.ID_TITRE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.ID_TITRE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.ID_TITRE_LENGTH)
	private String idTitre;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NB_VEH_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NB_VEH_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NB_VEH_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NB_VEH_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.NB_VEH_LENGTH)
	private String nbVeh;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.COMMENTAIRE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.COMMENTAIRE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.COMMENTAIRE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.COMMENTAIRE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.COMMENTAIRE_LENGTH)
	private String commentaire;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TYPE_FICHE_PRIX_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TYPE_FICHE_PRIX_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TYPE_FICHE_PRIX_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TYPE_FICHE_PRIX_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TYPE_FICHE_PRIX_LENGTH)
	private String typeFichePrix;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DELAI_PAIEMENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DELAI_PAIEMENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DELAI_PAIEMENT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DELAI_PAIEMENT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DELAI_PAIEMENT_LENGTH)
	private String delaiPaiement;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_REMISE_EX_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_REMISE_EX_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_REMISE_EX_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_REMISE_EX_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_REMISE_EX_LENGTH)
	private String montantRemiseEx;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LIBELLE_REMISE_EX_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LIBELLE_REMISE_EX_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LIBELLE_REMISE_EX_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LIBELLE_REMISE_EX_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LIBELLE_REMISE_EX_LENGTH)
	private String libelleRemiseEx;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TEXTE_BAS_FAC_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TEXTE_BAS_FAC_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TEXTE_BAS_FAC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TEXTE_BAS_FAC_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.TEXTE_BAS_FAC_LENGTH)
	private String texteBasFac;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_VALO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_VALO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_VALO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_VALO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.MONTANT_VALO_LENGTH)
	private String montantValo;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_VALO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_VALO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_VALO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_VALO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_VALO_LENGTH)
	private String statutValo;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_MAJ_VALO_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_MAJ_VALO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_MAJ_VALO_NULLABLE)
	private Date dateMajValo;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_CREATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_CREATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_CREATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_CREATION_LENGTH)
	private String userCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_CREATION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_CREATION_NULLABLE)
	private Date dateCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_MODIF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_MODIF_NULLABLE)
	private Date dateModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_MODIF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_MODIF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_MODIF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_MODIF_LENGTH)
	private String userModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_DEMANDEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_DEMANDEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_DEMANDEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_DEMANDEUR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_DEMANDEUR_LENGTH)
	private String psvDemandeur;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_FACTURE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_FACTURE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_FACTURE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_FACTURE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_FACTURE_LENGTH)
	private String psvFacture;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_BENE_VENTE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_BENE_VENTE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_BENE_VENTE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_BENE_VENTE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.PSV_BENE_VENTE_LENGTH)
	private String psvBeneVente;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_ANNULATION_AFF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_ANNULATION_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.DATE_ANNULATION_AFF_NULLABLE)
	private Date dateAnnulationAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_ANNULATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_ANNULATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_ANNULATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_ANNULATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.USER_ANNULATION_LENGTH)
	private String userAnnulation;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.OPTIONS_CREATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.OPTIONS_CREATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.OPTIONS_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.OPTIONS_CREATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.OPTIONS_CREATION_LENGTH)
	private String optionsCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.STATUT_LENGTH)
	private String statut;

	@Nullable(BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LA1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosLa1xId();
	}

	/**
	 * Gets cronos la1x id.
	 *
	 * @return the cronos la1x id
	 */
	public BCcDataId getCronosLa1xId() {
		return cronosLa1xId;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets top appli.
	 *
	 * @return the top appli
	 */
	public String getTopAppli() {
		return topAppli;
	}

	/**
	 * Sets top appli.
	 *
	 * @param aTopAppli the top appli
	 */
	public void setTopAppli(String aTopAppli) {
		topAppli = aTopAppli;
	}

	/**
	 * Gets date extraction.
	 *
	 * @return the date extraction
	 */
	public Date getDateExtraction() {
		return dateExtraction;
	}

	/**
	 * Sets date extraction.
	 *
	 * @param aDateExtraction the date extraction
	 */
	public void setDateExtraction(Date aDateExtraction) {
		dateExtraction = aDateExtraction;
	}

	/**
	 * Gets num aff.
	 *
	 * @return the num aff
	 */
	public String getNumAff() {
		return numAff;
	}

	/**
	 * Sets num aff.
	 *
	 * @param aNumAff the num aff
	 */
	public void setNumAff(String aNumAff) {
		numAff = aNumAff;
	}

	/**
	 * Gets num lig aff.
	 *
	 * @return the num lig aff
	 */
	public String getNumLigAff() {
		return numLigAff;
	}

	/**
	 * Sets num lig aff.
	 *
	 * @param aNumLigAff the num lig aff
	 */
	public void setNumLigAff(String aNumLigAff) {
		numLigAff = aNumLigAff;
	}

	/**
	 * Gets id titre.
	 *
	 * @return the id titre
	 */
	public String getIdTitre() {
		return idTitre;
	}

	/**
	 * Sets id titre.
	 *
	 * @param aIdTitre the id titre
	 */
	public void setIdTitre(String aIdTitre) {
		idTitre = aIdTitre;
	}

	/**
	 * Gets nb veh.
	 *
	 * @return the nb veh
	 */
	public String getNbVeh() {
		return nbVeh;
	}

	/**
	 * Sets nb veh.
	 *
	 * @param aNbVeh the nb veh
	 */
	public void setNbVeh(String aNbVeh) {
		nbVeh = aNbVeh;
	}

	/**
	 * Gets commentaire.
	 *
	 * @return the commentaire
	 */
	public String getCommentaire() {
		return commentaire;
	}

	/**
	 * Sets commentaire.
	 *
	 * @param aCommentaire the commentaire
	 */
	public void setCommentaire(String aCommentaire) {
		commentaire = aCommentaire;
	}

	/**
	 * Gets type fiche prix.
	 *
	 * @return the type fiche prix
	 */
	public String getTypeFichePrix() {
		return typeFichePrix;
	}

	/**
	 * Sets type fiche prix.
	 *
	 * @param aTypeFichePrix the type fiche prix
	 */
	public void setTypeFichePrix(String aTypeFichePrix) {
		typeFichePrix = aTypeFichePrix;
	}

	/**
	 * Gets delai paiement.
	 *
	 * @return the delai paiement
	 */
	public String getDelaiPaiement() {
		return delaiPaiement;
	}

	/**
	 * Sets delai paiement.
	 *
	 * @param aDelaiPaiement the delai paiement
	 */
	public void setDelaiPaiement(String aDelaiPaiement) {
		delaiPaiement = aDelaiPaiement;
	}

	/**
	 * Gets montant remise ex.
	 *
	 * @return the montant remise ex
	 */
	public String getMontantRemiseEx() {
		return montantRemiseEx;
	}

	/**
	 * Sets montant remise ex.
	 *
	 * @param aMontantRemiseEx the montant remise ex
	 */
	public void setMontantRemiseEx(String aMontantRemiseEx) {
		montantRemiseEx = aMontantRemiseEx;
	}

	/**
	 * Gets libelle remise ex.
	 *
	 * @return the libelle remise ex
	 */
	public String getLibelleRemiseEx() {
		return libelleRemiseEx;
	}

	/**
	 * Sets libelle remise ex.
	 *
	 * @param aLibelleRemiseEx the libelle remise ex
	 */
	public void setLibelleRemiseEx(String aLibelleRemiseEx) {
		libelleRemiseEx = aLibelleRemiseEx;
	}

	/**
	 * Gets texte bas fac.
	 *
	 * @return the texte bas fac
	 */
	public String getTexteBasFac() {
		return texteBasFac;
	}

	/**
	 * Sets texte bas fac.
	 *
	 * @param aTexteBasFac the texte bas fac
	 */
	public void setTexteBasFac(String aTexteBasFac) {
		texteBasFac = aTexteBasFac;
	}

	/**
	 * Gets montant valo.
	 *
	 * @return the montant valo
	 */
	public String getMontantValo() {
		return montantValo;
	}

	/**
	 * Sets montant valo.
	 *
	 * @param aMontantValo the montant valo
	 */
	public void setMontantValo(String aMontantValo) {
		montantValo = aMontantValo;
	}

	/**
	 * Gets statut valo.
	 *
	 * @return the statut valo
	 */
	public String getStatutValo() {
		return statutValo;
	}

	/**
	 * Sets statut valo.
	 *
	 * @param aStatutValo the statut valo
	 */
	public void setStatutValo(String aStatutValo) {
		statutValo = aStatutValo;
	}

	/**
	 * Gets date maj valo.
	 *
	 * @return the date maj valo
	 */
	public Date getDateMajValo() {
		return dateMajValo;
	}

	/**
	 * Sets date maj valo.
	 *
	 * @param aDateMajValo the date maj valo
	 */
	public void setDateMajValo(Date aDateMajValo) {
		dateMajValo = aDateMajValo;
	}

	/**
	 * Gets user creation.
	 *
	 * @return the user creation
	 */
	public String getUserCreation() {
		return userCreation;
	}

	/**
	 * Sets user creation.
	 *
	 * @param aUserCreation the user creation
	 */
	public void setUserCreation(String aUserCreation) {
		userCreation = aUserCreation;
	}

	/**
	 * Gets date creation.
	 *
	 * @return the date creation
	 */
	public Date getDateCreation() {
		return dateCreation;
	}

	/**
	 * Sets date creation.
	 *
	 * @param aDateCreation the date creation
	 */
	public void setDateCreation(Date aDateCreation) {
		dateCreation = aDateCreation;
	}

	/**
	 * Gets date modif.
	 *
	 * @return the date modif
	 */
	public Date getDateModif() {
		return dateModif;
	}

	/**
	 * Sets date modif.
	 *
	 * @param aDateModif the date modif
	 */
	public void setDateModif(Date aDateModif) {
		dateModif = aDateModif;
	}

	/**
	 * Gets user modif.
	 *
	 * @return the user modif
	 */
	public String getUserModif() {
		return userModif;
	}

	/**
	 * Sets user modif.
	 *
	 * @param aUserModif the user modif
	 */
	public void setUserModif(String aUserModif) {
		userModif = aUserModif;
	}

	/**
	 * Gets psv demandeur.
	 *
	 * @return the psv demandeur
	 */
	public String getPsvDemandeur() {
		return psvDemandeur;
	}

	/**
	 * Sets psv demandeur.
	 *
	 * @param aPsvDemandeur the psv demandeur
	 */
	public void setPsvDemandeur(String aPsvDemandeur) {
		psvDemandeur = aPsvDemandeur;
	}

	/**
	 * Gets psv facture.
	 *
	 * @return the psv facture
	 */
	public String getPsvFacture() {
		return psvFacture;
	}

	/**
	 * Sets psv facture.
	 *
	 * @param aPsvFacture the psv facture
	 */
	public void setPsvFacture(String aPsvFacture) {
		psvFacture = aPsvFacture;
	}

	/**
	 * Gets psv bene vente.
	 *
	 * @return the psv bene vente
	 */
	public String getPsvBeneVente() {
		return psvBeneVente;
	}

	/**
	 * Sets psv bene vente.
	 *
	 * @param aPsvBeneVente the psv bene vente
	 */
	public void setPsvBeneVente(String aPsvBeneVente) {
		psvBeneVente = aPsvBeneVente;
	}

	/**
	 * Gets date annulation aff.
	 *
	 * @return the date annulation aff
	 */
	public Date getDateAnnulationAff() {
		return dateAnnulationAff;
	}

	/**
	 * Sets date annulation aff.
	 *
	 * @param aDateAnnulationAff the date annulation aff
	 */
	public void setDateAnnulationAff(Date aDateAnnulationAff) {
		dateAnnulationAff = aDateAnnulationAff;
	}

	/**
	 * Gets user annulation.
	 *
	 * @return the user annulation
	 */
	public String getUserAnnulation() {
		return userAnnulation;
	}

	/**
	 * Sets user annulation.
	 *
	 * @param aUserAnnulation the user annulation
	 */
	public void setUserAnnulation(String aUserAnnulation) {
		userAnnulation = aUserAnnulation;
	}

	/**
	 * Gets options creation.
	 *
	 * @return the options creation
	 */
	public String getOptionsCreation() {
		return optionsCreation;
	}

	/**
	 * Sets options creation.
	 *
	 * @param aOptionsCreation the options creation
	 */
	public void setOptionsCreation(String aOptionsCreation) {
		optionsCreation = aOptionsCreation;
	}

	/**
	 * Gets statut.
	 *
	 * @return the statut
	 */
	public String getStatut() {
		return statut;
	}

	/**
	 * Sets statut.
	 *
	 * @param aStatut the statut
	 */
	public void setStatut(String aStatut) {
		statut = aStatut;
	}

	/**
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the a deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets last external system log.
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log.
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}