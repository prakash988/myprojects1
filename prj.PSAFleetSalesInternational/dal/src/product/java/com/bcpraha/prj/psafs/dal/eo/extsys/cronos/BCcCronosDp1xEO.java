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
 * Title: {@link BCcCronosDp1xEO}
 * </p>
 * <p>
 * Description: CRONOS DP1X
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
@Table(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.SEQUENCE_NAME)
})
public class BCcCronosDp1xEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.CRONOS_DP1X_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.CRONOS_DP1X_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.CRONOS_DP1X_ID_NULLABLE, unique = true)
	private BCcDataId cronosDp1xId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.TOP_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.TOP_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.TOP_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.TOP_APPLI_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.TOP_APPLI_LENGTH)
	private String topAppli;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DATE_EXTRACTION_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DATE_EXTRACTION_NULLABLE)
	private Date dateExtraction;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_ID_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_ID_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_ID_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_ID_LENGTH)
	private String dpId;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_RD_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_RD_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_RD_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_RD_CODE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_RD_CODE_LENGTH)
	private String dpRdCode;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_LD_VALUE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_LD_VALUE_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_LD_VALUE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_LD_VALUE_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_LD_VALUE_LENGTH)
	private String dpLdValue;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_PURCHASING_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_PURCHASING_PRICE_PRECISION, scale = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_PURCHASING_PRICE_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_PURCHASING_PRICE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_PURCHASING_PRICE_NULLABLE)
	private BigDecimal dpPurchasingPrice;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_SELLING_PRICE_NULLABLE)
	@Numeric(precision = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_SELLING_PRICE_PRECISION, scale = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_SELLING_PRICE_SCALE)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_SELLING_PRICE_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_SELLING_PRICE_NULLABLE)
	private BigDecimal dpSellingPrice;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OUTGOINGS_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OUTGOINGS_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OUTGOINGS_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OUTGOINGS_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OUTGOINGS_LENGTH)
	private String dpOutgoings;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_EOTP_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_EOTP_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_EOTP_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_EOTP_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_EOTP_LENGTH)
	private String dpEotp;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OD_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OD_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OD_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OD_NUMBER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_OD_NUMBER_LENGTH)
	private String dpOdNumber;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_DL_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_DL_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_DL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_DL_NUMBER_NULLABLE, length = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.DP_DL_NUMBER_LENGTH)
	private String dpDlNumber;

	@Nullable(BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_CRONOS_DP1X_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getCronosDp1xId();
	}

	/**
	 * Gets cronos dp 1 x id.
	 *
	 * @return the cronos dp 1 x id
	 */
	public BCcDataId getCronosDp1xId() {
		return cronosDp1xId;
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
	 * Gets dp id.
	 *
	 * @return the dp id
	 */
	public String getDpId() {
		return dpId;
	}

	/**
	 * Sets dp id.
	 *
	 * @param aDpId the dp id
	 */
	public void setDpId(String aDpId) {
		dpId = aDpId;
	}

	/**
	 * Gets dp rd code.
	 *
	 * @return the dp rd code
	 */
	public String getDpRdCode() {
		return dpRdCode;
	}

	/**
	 * Sets dp rd code.
	 *
	 * @param aDpRdCode the dp rd code
	 */
	public void setDpRdCode(String aDpRdCode) {
		dpRdCode = aDpRdCode;
	}

	/**
	 * Gets dp ld value.
	 *
	 * @return the dp ld value
	 */
	public String getDpLdValue() {
		return dpLdValue;
	}

	/**
	 * Sets dp ld value.
	 *
	 * @param aDpLdValue the dp ld value
	 */
	public void setDpLdValue(String aDpLdValue) {
		dpLdValue = aDpLdValue;
	}

	/**
	 * Gets dp purchasing price.
	 *
	 * @return the dp purchasing price
	 */
	public BigDecimal getDpPurchasingPrice() {
		return dpPurchasingPrice;
	}

	/**
	 * Sets dp purchasing price.
	 *
	 * @param aDpPurchasingPrice the dp purchasing price
	 */
	public void setDpPurchasingPrice(BigDecimal aDpPurchasingPrice) {
		dpPurchasingPrice = aDpPurchasingPrice;
	}

	/**
	 * Gets dp selling price.
	 *
	 * @return the dp selling price
	 */
	public BigDecimal getDpSellingPrice() {
		return dpSellingPrice;
	}

	/**
	 * Sets dp selling price.
	 *
	 * @param aDpSellingPrice the dp selling price
	 */
	public void setDpSellingPrice(BigDecimal aDpSellingPrice) {
		dpSellingPrice = aDpSellingPrice;
	}

	/**
	 * Gets dp outgoings.
	 *
	 * @return the dp outgoings
	 */
	public String getDpOutgoings() {
		return dpOutgoings;
	}

	/**
	 * Sets dp outgoings.
	 *
	 * @param aDpOutgoings the dp outgoings
	 */
	public void setDpOutgoings(String aDpOutgoings) {
		dpOutgoings = aDpOutgoings;
	}

	/**
	 * Gets dp eotp.
	 *
	 * @return the dp eotp
	 */
	public String getDpEotp() {
		return dpEotp;
	}

	/**
	 * Sets dp eotp.
	 *
	 * @param aDpEotp the dp eotp
	 */
	public void setDpEotp(String aDpEotp) {
		dpEotp = aDpEotp;
	}

	/**
	 * Gets dp od number.
	 *
	 * @return the dp od number
	 */
	public String getDpOdNumber() {
		return dpOdNumber;
	}

	/**
	 * Sets dp od number.
	 *
	 * @param aDpOdNumber the dp od number
	 */
	public void setDpOdNumber(String aDpOdNumber) {
		dpOdNumber = aDpOdNumber;
	}

	/**
	 * Gets dp dl number.
	 *
	 * @return the dp dl number
	 */
	public String getDpDlNumber() {
		return dpDlNumber;
	}

	/**
	 * Sets dp dl number.
	 *
	 * @param aDpDlNumber the dp dl number
	 */
	public void setDpDlNumber(String aDpDlNumber) {
		dpDlNumber = aDpDlNumber;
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