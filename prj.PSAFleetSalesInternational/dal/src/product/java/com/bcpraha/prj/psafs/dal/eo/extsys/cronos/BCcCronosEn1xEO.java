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
 * Title: {@link BCcCronosEn1xEO}
 * </p>
 * <p>
 * Description: CRONOS EN1X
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
@Table(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosEn1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CRONOS_EN1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CRONOS_EN1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CRONOS_EN1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosEn1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CODE_ENTI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CODE_ENTI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CODE_ENTI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CODE_ENTI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.CODE_ENTI_LENGTH)
	private String codeEnti;

	@Nullable(BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.RAISON_SOCIALE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.RAISON_SOCIALE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.RAISON_SOCIALE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.RAISON_SOCIALE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.RAISON_SOCIALE_LENGTH)
	private String raisonSociale;

	@Nullable(BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.ID_FISCAL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.ID_FISCAL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.ID_FISCAL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.ID_FISCAL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.ID_FISCAL_LENGTH)
	private String idFiscal;

	@Nullable(BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_EN1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosEn1xId();
	}

	/**
	 * Gets cronos en1x id.
	 *
	 * @return the cronos en1x id
	 */
	public BCcDataId getCronosEn1xId() {
		return cronosEn1xId;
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
	 * Gets code enti.
	 *
	 * @return the code enti
	 */
	public String getCodeEnti() {
		return codeEnti;
	}

	/**
	 * Sets code enti.
	 *
	 * @param aCodeEnti the code enti
	 */
	public void setCodeEnti(String aCodeEnti) {
		codeEnti = aCodeEnti;
	}

	/**
	 * Gets raison sociale.
	 *
	 * @return the raison sociale
	 */
	public String getRaisonSociale() {
		return raisonSociale;
	}

	/**
	 * Sets raison sociale.
	 *
	 * @param aRaisonSociale the raison sociale
	 */
	public void setRaisonSociale(String aRaisonSociale) {
		raisonSociale = aRaisonSociale;
	}

	/**
	 * Gets id fiscal.
	 *
	 * @return the id fiscal
	 */
	public String getIdFiscal() {
		return idFiscal;
	}

	/**
	 * Sets id fiscal.
	 *
	 * @param aIdFiscal the id fiscal
	 */
	public void setIdFiscal(String aIdFiscal) {
		idFiscal = aIdFiscal;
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