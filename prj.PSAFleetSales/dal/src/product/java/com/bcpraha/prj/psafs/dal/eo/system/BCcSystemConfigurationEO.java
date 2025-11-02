package com.bcpraha.prj.psafs.dal.eo.system;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationEO}
 * </p>
 * <p>
 * Description: System configuration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSystemConfigurationEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.SYSTEM_CONFIGURATION_ID_NULLABLE, unique = true)
	private BCcDataId systemConfigurationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE)
	private Integer newCustomerContractMinimalCustomerTotalVehicleCount;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CONTRACT_TOTAL_VEHICLE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CONTRACT_TOTAL_VEHICLE_COUNT_NULLABLE)
	private Integer newCustomerContractMinimalContractTotalVehicleCount;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.USAGE_OF_EXPIRED_CUSTOMER_CONTRACT_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.USAGE_OF_EXPIRED_CUSTOMER_CONTRACT_IN_DAYS_NULLABLE)
	private Integer usageOfExpiredCustomerContractInDays;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.OPT_IN_EMAIL_RESPONSE_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.OPT_IN_EMAIL_RESPONSE_IN_DAYS_NULLABLE)
	private Integer optInEmailResponseInDays;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_IN_DAYS_NULLABLE)
	private Integer maxDifferenceBetweenApplicationAndSalesContractDateInDays;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_WARNING_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_DIFF_BETWEEN_APPLICATION_AND_SALES_CONTRACT_DATE_WARNING_NULLABLE)
	private boolean maxDifferenceBetweenApplicationAndSalesContractDateWarning;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_DIFF_BETWEEN_NEW_APPLICATION_AND_MISSING_EXTERNAL_CAR_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_DIFF_BETWEEN_NEW_APPLICATION_AND_MISSING_EXTERNAL_CAR_IN_DAYS_NULLABLE)
	private Integer maxDifferenceBetweenNewApplicationAndMissingExternalCarInDays;

	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MIN_DIFF_BETWEEN_EXTERNAL_CAR_FIRST_REGISTRATION_DATE_AND_APPLICATION_EXPORT_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MIN_DIFF_BETWEEN_EXTERNAL_CAR_FIRST_REGISTRATION_DATE_AND_APPLICATION_EXPORT_IN_DAYS_NULLABLE)
	private Integer minDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_APPLICATION_SALES_CONTRACT_DATE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.MAX_APPLICATION_SALES_CONTRACT_DATE_NULLABLE)
	private Date maxApplicationSalesContractDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.ADVERTISING_SUBSIDY_EXPORT_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.ADVERTISING_SUBSIDY_EXPORT_SINCE_NULLABLE)
	private Date advertisingSubsidyExportSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_CONTRACT_EXPORT_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_CONTRACT_EXPORT_SINCE_NULLABLE)
	private Date profleetsContractExportSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_APPLICATION_EXPORT_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_APPLICATION_EXPORT_SINCE_NULLABLE)
	private Date profleetsApplicationExportSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_CONTRACT_EXPORT_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_CONTRACT_EXPORT_UNTIL_NULLABLE)
	private Date profleetsContractExportUntil;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_APPLICATION_EXPORT_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.PROFLEETS_APPLICATION_EXPORT_UNTIL_NULLABLE)
	private Date profleetsApplicationExportUntil;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.CUSTOMER_CONTRACT_PERIOD_SPLIT_REQUIRED_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.CUSTOMER_CONTRACT_PERIOD_SPLIT_REQUIRED_SINCE_NULLABLE)
	private Date customerContractPeriodSplitRequiredSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.LAST_DIALOG_IMPORT_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_SYSTEM_CONFIGURATION_ENTITY.LAST_DIALOG_IMPORT_AT_NULLABLE)
	private Date lastDialogImportAt;

	/**
	 * Constructs {@link BCcSystemConfigurationEO}
	 */
	public BCcSystemConfigurationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSystemConfigurationId();
	}

	/**
	 * @return the systemConfigurationId
	 */
	public BCcDataId getSystemConfigurationId() {
		return systemConfigurationId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @return the newCustomerContractMinimalCustomerTotalVehicleCount
	 */
	public Integer getNewCustomerContractMinimalCustomerTotalVehicleCount() {
		return newCustomerContractMinimalCustomerTotalVehicleCount;
	}

	/**
	 * @param aNewCustomerContractMinimalCustomerTotalVehicleCount the
	 * 		newCustomerContractMinimalCustomerTotalVehicleCount to set
	 */
	public void setNewCustomerContractMinimalCustomerTotalVehicleCount(Integer aNewCustomerContractMinimalCustomerTotalVehicleCount) {
		newCustomerContractMinimalCustomerTotalVehicleCount = aNewCustomerContractMinimalCustomerTotalVehicleCount;
	}

	/**
	 * @return the newCustomerContractMinimalContractTotalVehicleCount
	 */
	public Integer getNewCustomerContractMinimalContractTotalVehicleCount() {
		return newCustomerContractMinimalContractTotalVehicleCount;
	}

	/**
	 * @param aNewCustomerContractMinimalContractTotalVehicleCount the
	 * 		newCustomerContractMinimalContractTotalVehicleCount to set
	 */
	public void setNewCustomerContractMinimalContractTotalVehicleCount(Integer aNewCustomerContractMinimalContractTotalVehicleCount) {
		newCustomerContractMinimalContractTotalVehicleCount = aNewCustomerContractMinimalContractTotalVehicleCount;
	}

	/**
	 * @return number of days when the expired customer contract can be still used
	 */
	public Integer getUsageOfExpiredCustomerContractInDays() {
		return usageOfExpiredCustomerContractInDays;
	}

	/**
	 * @param aUsageOfExpiredCustomerContractInDays the usageOfExpiredCustomerContractInDays to set
	 */
	public void setUsageOfExpiredCustomerContractInDays(Integer aUsageOfExpiredCustomerContractInDays) {
		usageOfExpiredCustomerContractInDays = aUsageOfExpiredCustomerContractInDays;
	}

	/**
	 * @return the optInEmailResponseInDays
	 */
	public Integer getOptInEmailResponseInDays() {
		return optInEmailResponseInDays;
	}

	/**
	 * @param aOptInEmailResponseInDays the optInEmailResponseInDays to set
	 */
	public void setOptInEmailResponseInDays(Integer aOptInEmailResponseInDays) {
		optInEmailResponseInDays = aOptInEmailResponseInDays;
	}

	/**
	 * @return the maxDifferenceBetweenApplicationAndSalesContractDateInDays
	 */
	public Integer getMaxDifferenceBetweenApplicationAndSalesContractDateInDays() {
		return maxDifferenceBetweenApplicationAndSalesContractDateInDays;
	}

	/**
	 * @param aMaxDifferenceBetweenApplicationAndSalesContractDateInDays the
	 * 		maxDifferenceBetweenApplicationAndSalesContractDateInDays to set
	 */
	public void setMaxDifferenceBetweenApplicationAndSalesContractDateInDays(
			Integer aMaxDifferenceBetweenApplicationAndSalesContractDateInDays) {
		maxDifferenceBetweenApplicationAndSalesContractDateInDays = aMaxDifferenceBetweenApplicationAndSalesContractDateInDays;
	}

	/**
	 * @return the maxDifferenceBetweenApplicationAndSalesContractDateWarning
	 */
	public boolean isMaxDifferenceBetweenApplicationAndSalesContractDateWarning() {
		return maxDifferenceBetweenApplicationAndSalesContractDateWarning;
	}

	/**
	 * @param aMaxDifferenceBetweenApplicationAndSalesContractDateWarning the
	 * 		maxDifferenceBetweenApplicationAndSalesContractDateWarning to set
	 */
	public void setMaxDifferenceBetweenApplicationAndSalesContractDateWarning(
			boolean aMaxDifferenceBetweenApplicationAndSalesContractDateWarning) {
		maxDifferenceBetweenApplicationAndSalesContractDateWarning = aMaxDifferenceBetweenApplicationAndSalesContractDateWarning;
	}

	/**
	 * @return the maxDifferenceBetweenNewApplicationAndMissingExternalCarInDays
	 */
	public Integer getMaxDifferenceBetweenNewApplicationAndMissingExternalCarInDays() {
		return maxDifferenceBetweenNewApplicationAndMissingExternalCarInDays;
	}

	/**
	 * @param aMaxDifferenceBetweenNewApplicationAndMissingExternalCarInDays the maxDifferenceBetweenNewApplicationAndMissingExternalCarInDays to set
	 */
	public void setMaxDifferenceBetweenNewApplicationAndMissingExternalCarInDays(
			Integer aMaxDifferenceBetweenNewApplicationAndMissingExternalCarInDays) {
		maxDifferenceBetweenNewApplicationAndMissingExternalCarInDays = aMaxDifferenceBetweenNewApplicationAndMissingExternalCarInDays;
	}

	/**
	 * @return the minDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays
	 */
	public Integer getMinDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays() {
		return minDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays;
	}

	/**
	 * @param aMinDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays the minDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays
	 */
	public void setMinDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays(Integer aMinDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays) {
		minDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays = aMinDifferenceBetweenExternalCarFirstRegistrationDateAndApplicationExportInDays;
	}

	/**
	 * @return the maxApplicationSalesContractDate
	 */
	public Date getMaxApplicationSalesContractDate() {
		return maxApplicationSalesContractDate;
	}

	/**
	 * @param aMaxApplicationSalesContractDate the maxApplicationSalesContractDate
	 */
	public void setMaxApplicationSalesContractDate(Date aMaxApplicationSalesContractDate) {
		maxApplicationSalesContractDate = aMaxApplicationSalesContractDate;
	}

	/**
	 * @return the advertisingSubsidyExportSince
	 */
	public Date getAdvertisingSubsidyExportSince() {
		return advertisingSubsidyExportSince;
	}

	/**
	 * @param aAdvertisingSubsidyExportSince the advertisingSubsidyExportSince
	 */
	public void setAdvertisingSubsidyExportSince(Date aAdvertisingSubsidyExportSince) {
		advertisingSubsidyExportSince = aAdvertisingSubsidyExportSince;
	}

	/**
	 * @return the Profleets contract export since
	 */
	public Date getProfleetsContractExportSince() {
		return profleetsContractExportSince;
	}

	/**
	 * @param aProfleetsContractExportSince the Profleets contract export since
	 */
	public void setProfleetsContractExportSince(Date aProfleetsContractExportSince) {
		profleetsContractExportSince = aProfleetsContractExportSince;
	}

	/**
	 * @return the Profleets application export since
	 */
	public Date getProfleetsApplicationExportSince() {
		return profleetsApplicationExportSince;
	}

	/**
	 * @param aProfleetsApplicationExportSince the Profleets application export since
	 */
	public void setProfleetsApplicationExportSince(Date aProfleetsApplicationExportSince) {
		profleetsApplicationExportSince = aProfleetsApplicationExportSince;
	}

	/**
	 * @return the profleetsContractExportUntil
	 */
	public Date getProfleetsContractExportUntil() {
		return profleetsContractExportUntil;
	}

	/**
	 * @param aProfleetsContractExportUntil the profleetsContractExportUntil
	 */
	public void setProfleetsContractExportUntil(Date aProfleetsContractExportUntil) {
		profleetsContractExportUntil = aProfleetsContractExportUntil;
	}

	/**
	 * @return the profleetsApplicationExportUntil
	 */
	public Date getProfleetsApplicationExportUntil() {
		return profleetsApplicationExportUntil;
	}

	/**
	 * @param aProfleetsApplicationExportUntil the profleetsApplicationExportUntil
	 */
	public void setProfleetsApplicationExportUntil(Date aProfleetsApplicationExportUntil) {
		profleetsApplicationExportUntil = aProfleetsApplicationExportUntil;
	}

	/**
	 * @return the customer contract period split required since
	 */
	public Date getCustomerContractPeriodSplitRequiredSince() {
		return customerContractPeriodSplitRequiredSince;
	}

	/**
	 * @param aCustomerContractPeriodSplitRequiredSince the customer contract period split required since
	 */
	public void setCustomerContractPeriodSplitRequiredSince(Date aCustomerContractPeriodSplitRequiredSince) {
		customerContractPeriodSplitRequiredSince = aCustomerContractPeriodSplitRequiredSince;
	}

	/**
	 * @return the lastDialogImportAt
	 */
	public Date getLastDialogImportAt() {
		return lastDialogImportAt;
	}

	/**
	 * @param aLastDialogImportAt the lastDialogImportAt
	 */
	public void setLastDialogImportAt(Date aLastDialogImportAt) {
		lastDialogImportAt = aLastDialogImportAt;
	}
}
