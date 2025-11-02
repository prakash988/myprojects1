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
 * Title: {@link BCcCronosLo1xEO}
 * </p>
 * <p>
 * Description: CRONOS LO1X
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
@Table(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosLo1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.CRONOS_LO1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.CRONOS_LO1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.CRONOS_LO1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosLo1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_AFF_LENGTH)
	private String numAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_LOT_AFF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_LOT_AFF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_LOT_AFF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_LOT_AFF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.NUM_LOT_AFF_LENGTH)
	private String numLotAff;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_LIV_LOT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_LIV_LOT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_LIV_LOT_NULLABLE)
	private Date dateLivLot;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MODIF_TVA_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MODIF_TVA_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MODIF_TVA_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MODIF_TVA_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.MODIF_TVA_LENGTH)
	private String modifTva;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_PSV_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_PSV_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_PSV_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_PSV_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_PSV_LENGTH)
	private String adlivPsv;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_OCCU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_OCCU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_OCCU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_OCCU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_OCCU_LENGTH)
	private String adlivOccu;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_TYPE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.ADLIV_TYPE_LENGTH)
	private String adlivType;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LOT_BLOQUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LOT_BLOQUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LOT_BLOQUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LOT_BLOQUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LOT_BLOQUE_LENGTH)
	private String lotBloque;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_PREV_DEBLC_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_PREV_DEBLC_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_PREV_DEBLC_NULLABLE)
	private Date datePrevDeblc;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_PAYS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_PAYS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_PAYS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_PAYS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_PAYS_LENGTH)
	private String adPays;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_RUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_RUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_RUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_RUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_RUE_LENGTH)
	private String adRue;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIEU_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIEU_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIEU_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIEU_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIEU_LENGTH)
	private String adLieu;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_CP_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_CP_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_CP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_CP_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_CP_LENGTH)
	private String adCp;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_VILLE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_VILLE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_VILLE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_VILLE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_VILLE_LENGTH)
	private String adVille;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_CREATION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_CREATION_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_CREATION_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_CREATION_LENGTH)
	private String userCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_CREATION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_CREATION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_CREATION_NULLABLE)
	private Date dateCreation;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_MODIF_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.DATE_MODIF_NULLABLE)
	private Date dateModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_MODIF_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_MODIF_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_MODIF_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_MODIF_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.USER_MODIF_LENGTH)
	private String userModif;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LENGTH)
	private String ad;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIBELLE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIBELLE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIBELLE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIBELLE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.AD_LIBELLE_LENGTH)
	private String adLibelle;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.QUANTITE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.QUANTITE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.QUANTITE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.QUANTITE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.QUANTITE_LENGTH)
	private String quantite;

	@Nullable(BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_LO1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosLo1xId();
	}

	/**
	 * Gets cronos lo1x id.
	 *
	 * @return the cronos lo1x id
	 */
	public BCcDataId getCronosLo1xId() {
		return cronosLo1xId;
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
	 * Gets num lot aff.
	 *
	 * @return the num lot aff
	 */
	public String getNumLotAff() {
		return numLotAff;
	}

	/**
	 * Sets num lot aff.
	 *
	 * @param aNumLotAff the num lot aff
	 */
	public void setNumLotAff(String aNumLotAff) {
		numLotAff = aNumLotAff;
	}

	/**
	 * Gets date liv lot.
	 *
	 * @return the date liv lot
	 */
	public Date getDateLivLot() {
		return dateLivLot;
	}

	/**
	 * Sets date liv lot.
	 *
	 * @param aDateLivLot the date liv lot
	 */
	public void setDateLivLot(Date aDateLivLot) {
		dateLivLot = aDateLivLot;
	}

	/**
	 * Gets modif tva.
	 *
	 * @return the modif tva
	 */
	public String getModifTva() {
		return modifTva;
	}

	/**
	 * Sets modif tva.
	 *
	 * @param aModifTva the modif tva
	 */
	public void setModifTva(String aModifTva) {
		modifTva = aModifTva;
	}

	/**
	 * Gets adliv psv.
	 *
	 * @return the adliv psv
	 */
	public String getAdlivPsv() {
		return adlivPsv;
	}

	/**
	 * Sets adliv psv.
	 *
	 * @param aAdlivPsv the adliv psv
	 */
	public void setAdlivPsv(String aAdlivPsv) {
		adlivPsv = aAdlivPsv;
	}

	/**
	 * Gets adliv occu.
	 *
	 * @return the adliv occu
	 */
	public String getAdlivOccu() {
		return adlivOccu;
	}

	/**
	 * Sets adliv occu.
	 *
	 * @param aAdlivOccu the adliv occu
	 */
	public void setAdlivOccu(String aAdlivOccu) {
		adlivOccu = aAdlivOccu;
	}

	/**
	 * Gets adliv type.
	 *
	 * @return the adliv type
	 */
	public String getAdlivType() {
		return adlivType;
	}

	/**
	 * Sets adliv type.
	 *
	 * @param aAdlivType the adliv type
	 */
	public void setAdlivType(String aAdlivType) {
		adlivType = aAdlivType;
	}

	/**
	 * Gets lot bloque.
	 *
	 * @return the lot bloque
	 */
	public String getLotBloque() {
		return lotBloque;
	}

	/**
	 * Sets lot bloque.
	 *
	 * @param aLotBloque the lot bloque
	 */
	public void setLotBloque(String aLotBloque) {
		lotBloque = aLotBloque;
	}

	/**
	 * Gets date prev deblc.
	 *
	 * @return the date prev deblc
	 */
	public Date getDatePrevDeblc() {
		return datePrevDeblc;
	}

	/**
	 * Sets date prev deblc.
	 *
	 * @param aDatePrevDeblc the date prev deblc
	 */
	public void setDatePrevDeblc(Date aDatePrevDeblc) {
		datePrevDeblc = aDatePrevDeblc;
	}

	/**
	 * Gets ad pays.
	 *
	 * @return the ad pays
	 */
	public String getAdPays() {
		return adPays;
	}

	/**
	 * Sets ad pays.
	 *
	 * @param aAdPays the ad pays
	 */
	public void setAdPays(String aAdPays) {
		adPays = aAdPays;
	}

	/**
	 * Gets ad rue.
	 *
	 * @return the ad rue
	 */
	public String getAdRue() {
		return adRue;
	}

	/**
	 * Sets ad rue.
	 *
	 * @param aAdRue the ad rue
	 */
	public void setAdRue(String aAdRue) {
		adRue = aAdRue;
	}

	/**
	 * Gets ad lieu.
	 *
	 * @return the ad lieu
	 */
	public String getAdLieu() {
		return adLieu;
	}

	/**
	 * Sets ad lieu.
	 *
	 * @param aAdLieu the ad lieu
	 */
	public void setAdLieu(String aAdLieu) {
		adLieu = aAdLieu;
	}

	/**
	 * Gets ad cp.
	 *
	 * @return the ad cp
	 */
	public String getAdCp() {
		return adCp;
	}

	/**
	 * Sets ad cp.
	 *
	 * @param aAdCp the ad cp
	 */
	public void setAdCp(String aAdCp) {
		adCp = aAdCp;
	}

	/**
	 * Gets ad ville.
	 *
	 * @return the ad ville
	 */
	public String getAdVille() {
		return adVille;
	}

	/**
	 * Sets ad ville.
	 *
	 * @param aAdVille the ad ville
	 */
	public void setAdVille(String aAdVille) {
		adVille = aAdVille;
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
	 * Gets ad libelle.
	 *
	 * @return the ad libelle
	 */
	public String getAdLibelle() {
		return adLibelle;
	}

	/**
	 * Sets ad libelle.
	 *
	 * @param aAdLibelle the ad libelle
	 */
	public void setAdLibelle(String aAdLibelle) {
		adLibelle = aAdLibelle;
	}

	/**
	 * Gets quantite.
	 *
	 * @return the quantite
	 */
	public String getQuantite() {
		return quantite;
	}

	/**
	 * Sets quantite.
	 *
	 * @param aQuantite the quantite
	 */
	public void setQuantite(String aQuantite) {
		quantite = aQuantite;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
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