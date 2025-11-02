package com.bcpraha.prj.psafs.dal.eo.extsys.cronos;

import java.math.BigDecimal;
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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCronosDt1xEO}
 * </p>
 * <p>
 * Description: CRONOS DT1X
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
@Table(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosDt1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.CRONOS_DT1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.CRONOS_DT1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.CRONOS_DT1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosDt1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_ID_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_ID_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_ID_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_ID_LENGTH)
	private String dtId;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_CODE_LENGTH)
	private String dtCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_LABEL_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_LABEL_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_LABEL_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_LABEL_LENGTH)
	private String dtLabel;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_PRICE_PRECISION, scale = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_PRICE_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_PRICE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_PRICE_NULLABLE)
	private BigDecimal dtPrice;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DISCOUNT_PRECISION, scale = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DISCOUNT_NULLABLE)
	private BigDecimal dtDiscount;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_OD_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_OD_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_OD_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_OD_NUMBER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_OD_NUMBER_LENGTH)
	private String dtOdNumber;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DL_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DL_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DL_NUMBER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.DT_DL_NUMBER_LENGTH)
	private String dtDlNumber;

	@Nullable(BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DT1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosDt1xId();
	}

	/**
	 * Gets cronos dp 1 x id.
	 *
	 * @return the cronos dp 1 x id
	 */
	public BCcDataId getCronosDt1xId() {
		return cronosDt1xId;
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
	 * Gets dt id.
	 *
	 * @return the dt id
	 */
	public String getDtId() {
		return dtId;
	}

	/**
	 * Sets dt id.
	 *
	 * @param aDtId the dt id
	 */
	public void setDtId(String aDtId) {
		dtId = aDtId;
	}

	/**
	 * Gets dt code.
	 *
	 * @return the dt code
	 */
	public String getDtCode() {
		return dtCode;
	}

	/**
	 * Sets dt code.
	 *
	 * @param aDtCode the dt code
	 */
	public void setDtCode(String aDtCode) {
		dtCode = aDtCode;
	}

	/**
	 * Gets dt label.
	 *
	 * @return the dt label
	 */
	public String getDtLabel() {
		return dtLabel;
	}

	/**
	 * Sets dt label.
	 *
	 * @param aDtLabel the dt label
	 */
	public void setDtLabel(String aDtLabel) {
		dtLabel = aDtLabel;
	}

	/**
	 * Gets dt price.
	 *
	 * @return the dt price
	 */
	public BigDecimal getDtPrice() {
		return dtPrice;
	}

	/**
	 * Sets dt price.
	 *
	 * @param aDtPrice the dt price
	 */
	public void setDtPrice(BigDecimal aDtPrice) {
		dtPrice = aDtPrice;
	}

	/**
	 * Gets dt discount.
	 *
	 * @return the dt discount
	 */
	public BigDecimal getDtDiscount() {
		return dtDiscount;
	}

	/**
	 * Sets dt discount.
	 *
	 * @param aDtDiscount the dt discount
	 */
	public void setDtDiscount(BigDecimal aDtDiscount) {
		dtDiscount = aDtDiscount;
	}

	/**
	 * Gets dt od number.
	 *
	 * @return the dt od number
	 */
	public String getDtOdNumber() {
		return dtOdNumber;
	}

	/**
	 * Sets dt od number.
	 *
	 * @param aDtOdNumber the dt od number
	 */
	public void setDtOdNumber(String aDtOdNumber) {
		dtOdNumber = aDtOdNumber;
	}

	/**
	 * Gets dt dl number.
	 *
	 * @return the dt dl number
	 */
	public String getDtDlNumber() {
		return dtDlNumber;
	}

	/**
	 * Sets dt dl number.
	 *
	 * @param aDtDlNumber the dt dl number
	 */
	public void setDtDlNumber(String aDtDlNumber) {
		dtDlNumber = aDtDlNumber;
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