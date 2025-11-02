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
 * Title: {@link BCcCronosCf2xEO}
 * </p>
 * <p>
 * Description: CRONOS CF2X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 17:40
 */
@Entity
@Table(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosCf2xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CRONOS_CF2X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CRONOS_CF2X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CRONOS_CF2X_ID_NULLABLE, unique = true)
	private BCcDataId cronosCf2xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CCF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CCF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CCF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CCF_LENGTH)
	private String ccf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_LENGTH)
	private String type;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CIVIL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CIVIL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CIVIL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CIVIL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CIVIL_LENGTH)
	private String civil;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NOM_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NOM_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NOM_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NOM_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NOM_LENGTH)
	private String nom;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PRENOM_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PRENOM_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PRENOM_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PRENOM_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PRENOM_LENGTH)
	private String prenom;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.ENTREPRISE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.ENTREPRISE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.ENTREPRISE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.ENTREPRISE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.ENTREPRISE_LENGTH)
	private String entreprise;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SOCIETE_MERE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SOCIETE_MERE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SOCIETE_MERE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SOCIETE_MERE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SOCIETE_MERE_LENGTH)
	private String societeMere;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SECTEUR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SECTEUR_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SECTEUR_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SECTEUR_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.SECTEUR_LENGTH)
	private String secteur;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TVA_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TVA_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TVA_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TVA_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TVA_LENGTH)
	private String tva;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.AD_LENGTH)
	private String ad;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.COMPLEMENT_AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.COMPLEMENT_AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.COMPLEMENT_AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.COMPLEMENT_AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.COMPLEMENT_AD_LENGTH)
	private String complementAd;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROVINCE_AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROVINCE_AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROVINCE_AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROVINCE_AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROVINCE_AD_LENGTH)
	private String provinceAd;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CP_AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CP_AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CP_AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CP_AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.CP_AD_LENGTH)
	private String cpAd;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.VILLE_AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.VILLE_AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.VILLE_AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.VILLE_AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.VILLE_AD_LENGTH)
	private String villeAd;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PAYS_AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PAYS_AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PAYS_AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PAYS_AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PAYS_AD_LENGTH)
	private String paysAd;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROFESSION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROFESSION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROFESSION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROFESSION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROFESSION_LENGTH)
	private String profession;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LANGUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LANGUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LANGUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LANGUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LANGUE_LENGTH)
	private String langue;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.DATE_NAISSANCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.DATE_NAISSANCE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.DATE_NAISSANCE_NULLABLE)
	private Date dateNaissance;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NUM_SECU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NUM_SECU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NUM_SECU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NUM_SECU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.NUM_SECU_LENGTH)
	private String numSecu;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROG_FIDEL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROG_FIDEL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROG_FIDEL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROG_FIDEL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.PROG_FIDEL_LENGTH)
	private String progFidel;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_PORT_PERSO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_PORT_PERSO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_PORT_PERSO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_PORT_PERSO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_PORT_PERSO_LENGTH)
	private String telPortPerso;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PRO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PRO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PRO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PRO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PRO_LENGTH)
	private String telFixePro;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PERSO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PERSO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PERSO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PERSO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TEL_FIXE_PERSO_LENGTH)
	private String telFixePerso;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PERSO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PERSO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PERSO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PERSO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PERSO_LENGTH)
	private String mailPerso;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PRO_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PRO_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PRO_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PRO_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.MAIL_PRO_LENGTH)
	private String mailPro;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_CCF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_CCF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_CCF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_CCF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.TYPE_CCF_LENGTH)
	private String typeCcf;

	@Nullable(BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_CF2X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getComplementAd();
	}

	/**
	 * Gets cronos cf2x id.
	 *
	 * @return the cronos cf2x id
	 */
	public BCcDataId getCronosCf2xId() {
		return cronosCf2xId;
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
	 * Gets ccf.
	 *
	 * @return the ccf
	 */
	public String getCcf() {
		return ccf;
	}

	/**
	 * Sets ccf.
	 *
	 * @param aCcf the ccf
	 */
	public void setCcf(String aCcf) {
		ccf = aCcf;
	}

	/**
	 * Gets type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * Sets type.
	 *
	 * @param aType the type
	 */
	public void setType(String aType) {
		type = aType;
	}

	/**
	 * Gets civil.
	 *
	 * @return the civil
	 */
	public String getCivil() {
		return civil;
	}

	/**
	 * Sets civil.
	 *
	 * @param aCivil the civil
	 */
	public void setCivil(String aCivil) {
		civil = aCivil;
	}

	/**
	 * Gets nom.
	 *
	 * @return the nom
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Sets nom.
	 *
	 * @param aNom the nom
	 */
	public void setNom(String aNom) {
		nom = aNom;
	}

	/**
	 * Gets prenom.
	 *
	 * @return the prenom
	 */
	public String getPrenom() {
		return prenom;
	}

	/**
	 * Sets prenom.
	 *
	 * @param aPrenom the prenom
	 */
	public void setPrenom(String aPrenom) {
		prenom = aPrenom;
	}

	/**
	 * Gets entreprise.
	 *
	 * @return the entreprise
	 */
	public String getEntreprise() {
		return entreprise;
	}

	/**
	 * Sets entreprise.
	 *
	 * @param aEntreprise the entreprise
	 */
	public void setEntreprise(String aEntreprise) {
		entreprise = aEntreprise;
	}

	/**
	 * Gets societe mere.
	 *
	 * @return the societe mere
	 */
	public String getSocieteMere() {
		return societeMere;
	}

	/**
	 * Sets societe mere.
	 *
	 * @param aSocieteMere the societe mere
	 */
	public void setSocieteMere(String aSocieteMere) {
		societeMere = aSocieteMere;
	}

	/**
	 * Gets secteur.
	 *
	 * @return the secteur
	 */
	public String getSecteur() {
		return secteur;
	}

	/**
	 * Sets secteur.
	 *
	 * @param aSecteur the secteur
	 */
	public void setSecteur(String aSecteur) {
		secteur = aSecteur;
	}

	/**
	 * Gets tva.
	 *
	 * @return the tva
	 */
	public String getTva() {
		return tva;
	}

	/**
	 * Sets tva.
	 *
	 * @param aTva the tva
	 */
	public void setTva(String aTva) {
		tva = aTva;
	}

	/**
	 * Gets ad.
	 *
	 * @return the ad
	 */
	public String getAd() {
		return ad;
	}

	/**
	 * Sets ad.
	 *
	 * @param aAd the ad
	 */
	public void setAd(String aAd) {
		ad = aAd;
	}

	/**
	 * Gets complement ad.
	 *
	 * @return the complement ad
	 */
	public String getComplementAd() {
		return complementAd;
	}

	/**
	 * Sets complement ad.
	 *
	 * @param aComplementAd the complement ad
	 */
	public void setComplementAd(String aComplementAd) {
		complementAd = aComplementAd;
	}

	/**
	 * Gets province ad.
	 *
	 * @return the province ad
	 */
	public String getProvinceAd() {
		return provinceAd;
	}

	/**
	 * Sets province ad.
	 *
	 * @param aProvinceAd the province ad
	 */
	public void setProvinceAd(String aProvinceAd) {
		provinceAd = aProvinceAd;
	}

	/**
	 * Gets cp ad.
	 *
	 * @return the cp ad
	 */
	public String getCpAd() {
		return cpAd;
	}

	/**
	 * Sets cp ad.
	 *
	 * @param aCpAd the cp ad
	 */
	public void setCpAd(String aCpAd) {
		cpAd = aCpAd;
	}

	/**
	 * Gets ville ad.
	 *
	 * @return the ville ad
	 */
	public String getVilleAd() {
		return villeAd;
	}

	/**
	 * Sets ville ad.
	 *
	 * @param aVilleAd the ville ad
	 */
	public void setVilleAd(String aVilleAd) {
		villeAd = aVilleAd;
	}

	/**
	 * Gets pays ad.
	 *
	 * @return the pays ad
	 */
	public String getPaysAd() {
		return paysAd;
	}

	/**
	 * Sets pays ad.
	 *
	 * @param aPaysAd the pays ad
	 */
	public void setPaysAd(String aPaysAd) {
		paysAd = aPaysAd;
	}

	/**
	 * Gets profession.
	 *
	 * @return the profession
	 */
	public String getProfession() {
		return profession;
	}

	/**
	 * Sets profession.
	 *
	 * @param aProfession the profession
	 */
	public void setProfession(String aProfession) {
		profession = aProfession;
	}

	/**
	 * Gets langue.
	 *
	 * @return the langue
	 */
	public String getLangue() {
		return langue;
	}

	/**
	 * Sets langue.
	 *
	 * @param aLangue the langue
	 */
	public void setLangue(String aLangue) {
		langue = aLangue;
	}

	/**
	 * Gets date naissance.
	 *
	 * @return the date naissance
	 */
	public Date getDateNaissance() {
		return dateNaissance;
	}

	/**
	 * Sets date naissance.
	 *
	 * @param aDateNaissance the date naissance
	 */
	public void setDateNaissance(Date aDateNaissance) {
		dateNaissance = aDateNaissance;
	}

	/**
	 * Gets num secu.
	 *
	 * @return the num secu
	 */
	public String getNumSecu() {
		return numSecu;
	}

	/**
	 * Sets num secu.
	 *
	 * @param aNumSecu the num secu
	 */
	public void setNumSecu(String aNumSecu) {
		numSecu = aNumSecu;
	}

	/**
	 * Gets prog fidel.
	 *
	 * @return the prog fidel
	 */
	public String getProgFidel() {
		return progFidel;
	}

	/**
	 * Sets prog fidel.
	 *
	 * @param aProgFidel the prog fidel
	 */
	public void setProgFidel(String aProgFidel) {
		progFidel = aProgFidel;
	}

	/**
	 * Gets tel port perso.
	 *
	 * @return the tel port perso
	 */
	public String getTelPortPerso() {
		return telPortPerso;
	}

	/**
	 * Sets tel port perso.
	 *
	 * @param aTelPortPerso the tel port perso
	 */
	public void setTelPortPerso(String aTelPortPerso) {
		telPortPerso = aTelPortPerso;
	}

	/**
	 * Gets tel fixe pro.
	 *
	 * @return the tel fixe pro
	 */
	public String getTelFixePro() {
		return telFixePro;
	}

	/**
	 * Sets tel fixe pro.
	 *
	 * @param aTelFixePro the tel fixe pro
	 */
	public void setTelFixePro(String aTelFixePro) {
		telFixePro = aTelFixePro;
	}

	/**
	 * Gets tel fixe perso.
	 *
	 * @return the tel fixe perso
	 */
	public String getTelFixePerso() {
		return telFixePerso;
	}

	/**
	 * Sets tel fixe perso.
	 *
	 * @param aTelFixePerso the tel fixe perso
	 */
	public void setTelFixePerso(String aTelFixePerso) {
		telFixePerso = aTelFixePerso;
	}

	/**
	 * Gets mail perso.
	 *
	 * @return the mail perso
	 */
	public String getMailPerso() {
		return mailPerso;
	}

	/**
	 * Sets mail perso.
	 *
	 * @param aMailPerso the mail perso
	 */
	public void setMailPerso(String aMailPerso) {
		mailPerso = aMailPerso;
	}

	/**
	 * Gets mail pro.
	 *
	 * @return the mail pro
	 */
	public String getMailPro() {
		return mailPro;
	}

	/**
	 * Sets mail pro.
	 *
	 * @param aMailPro the mail pro
	 */
	public void setMailPro(String aMailPro) {
		mailPro = aMailPro;
	}

	/**
	 * Gets type ccf.
	 *
	 * @return the type ccf
	 */
	public String getTypeCcf() {
		return typeCcf;
	}

	/**
	 * Sets type ccf.
	 *
	 * @param aTypeCcf the type ccf
	 */
	public void setTypeCcf(String aTypeCcf) {
		typeCcf = aTypeCcf;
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
