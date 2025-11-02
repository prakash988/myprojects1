package com.bcpraha.prj.psafs.dal.eo.extsys.isis;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcIsisCoftEO}
 * </p>
 * <p>
 * Description: CRONOS COFT
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 2:18 PM
 */
@Entity
@Table(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_ISIS_COFT_ENTITY.SEQUENCE_NAME)
})
public class BCcIsisCoftEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_ISIS_COFT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_ISIS_COFT_ENTITY.ISIS_COFT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.ISIS_COFT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.ISIS_COFT_ID_NULLABLE, unique = true)
	private BCcDataId isisCoftId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ISIS_COFT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.INDI_APPLI_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_COFT_ENTITY.INDI_APPLI_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.INDI_APPLI_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.INDI_APPLI_NULLABLE, length = BCcgMetadata.ESY_ISIS_COFT_ENTITY.INDI_APPLI_LENGTH)
	private String indiAppli;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_TYPE_NULLABLE, length = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_TYPE_LENGTH)
	private String doType;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_NUMBER_NULLABLE, length = BCcgMetadata.ESY_ISIS_COFT_ENTITY.DO_NUMBER_LENGTH)
	private String doNumber;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_COFT_ENTITY.VIN_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.VIN_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.VIN_NULLABLE, length = BCcgMetadata.ESY_ISIS_COFT_ENTITY.VIN_LENGTH)
	private String vin;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_NUMBER_NULLABLE, length = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_NUMBER_LENGTH)
	private String orNumber;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_CUSTOMER_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_CUSTOMER_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_CUSTOMER_CODE_NULLABLE, length = BCcgMetadata.ESY_ISIS_COFT_ENTITY.OR_CUSTOMER_CODE_LENGTH)
	private String orCustomerCode;

	@Nullable(BCcgMetadata.ESY_ISIS_COFT_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ISIS_COFT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ISIS_COFT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ISIS_COFT_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getIsisCoftId();
	}

	/**
	 * Gets isis coft id
	 *
	 * @return the isis coft id
	 */
	public BCcDataId getIsisCoftId() {
		return isisCoftId;
	}

	/**
	 * Gets market mandant
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant
	 *
	 * @param aMarketMandant the a market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets top appli
	 *
	 * @return the top appli
	 */
	public String getIndiAppli() {
		return indiAppli;
	}

	/**
	 * Sets indi appli
	 *
	 * @param aIndiAppli the a indi appli
	 */
	public void setIndiAppli(String aIndiAppli) {
		indiAppli = aIndiAppli;
	}

	/**
	 * @return do type
	 */
	public String getDoType() {
		return doType;
	}

	/**
	 * @param aDoType do type
	 */
	public void setDoType(String aDoType) {
		doType = aDoType;
	}

	/**
	 * @return do number
	 */
	public String getDoNumber() {
		return doNumber;
	}

	/**
	 * @param aDoNumber do number
	 */
	public void setDoNumber(String aDoNumber) {
		doNumber = aDoNumber;
	}

	/**
	 * @return vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin vin
	 */
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @return or number
	 */
	public String getOrNumber() {
		return orNumber;
	}

	/**
	 * @param aOrNumber or number
	 */
	public void setOrNumber(String aOrNumber) {
		orNumber = aOrNumber;
	}

	/**
	 * @return or customer code
	 */
	public String getOrCustomerCode() {
		return orCustomerCode;
	}

	/**
	 * @param aOrCustomerCode or customer code
	 */
	public void setOrCustomerCode(String aOrCustomerCode) {
		orCustomerCode = aOrCustomerCode;
	}

	/**
	 * @return Gets deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets last external system log
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
