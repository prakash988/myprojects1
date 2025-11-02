package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbBonus}
 * </p>
 * <p>
 * Description: Ifdb bonus
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2021 12:30 PM
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbBonus {

	/**
	 * Gets protocol code
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 1)
	String getProtocolCode();

	/**
	 * Gets bonus code
	 *
	 * @return the bonus code
	 */
	@CSVColumnMapping(names = "BonusConditionId", ord = 2)
	String getBonusCode();

	/**
	 * Gets bonus name
	 *
	 * @return the bonus name
	 */
	@CSVColumnMapping(names = "BonusTechName", ord = 3)
	String getBonusName();

	/**
	 * Gets bonus short name
	 *
	 * @return the bonus short name
	 */
	@CSVColumnMapping(names = "BonusName", ord = 4)
	String getBonusShortName();

	/**
	 * Gets active
	 *
	 * @return the active
	 */
	@CSVColumnMapping(names = "BonusActiveStatus", ord = 5)
	Boolean getActive();

	/**
	 * Gets order valid since
	 *
	 * @return the order valid since
	 */
	@CSVColumnMapping(names = "BonusStartDateOrder", ord = 6, metadata = "dd/MM/yyyy")
	Date getOrderValidSince();

	/**
	 * Gets order valid until
	 *
	 * @return the order valid until
	 */
	@CSVColumnMapping(names = "BonusEndDateOrder", ord = 7, metadata = "dd/MM/yyyy")
	Date getOrderValidUntil();

	/**
	 * Gets delivery valid since
	 *
	 * @return the delivery valid since
	 */
	@CSVColumnMapping(names = "BonusStartDateDelivery", ord = 8, metadata = "dd/MM/yyyy")
	Date getDeliveryValidSince();

	/**
	 * Gets delivery valid until
	 *
	 * @return the delivery valid until
	 */
	@CSVColumnMapping(names = "BonusEndDateDelivery", ord = 9, metadata = "dd/MM/yyyy")
	Date getDeliveryValidUntil();

	/**
	 * Gets registration valid since
	 *
	 * @return the registration valid since
	 */
	@CSVColumnMapping(names = "BonusStartDateRegistration", ord = 10, metadata = "dd/MM/yyyy")
	Date getRegistrationValidSince();

	/**
	 * Gets registration valid until
	 *
	 * @return the registration valid until
	 */
	@CSVColumnMapping(names = "BonusEndDateRegistration", ord = 11, metadata = "dd/MM/yyyy")
	Date getRegistrationValidUntil();

	/**
	 * Gets bonus type
	 *
	 * @return the bonus type
	 */
	@CSVColumnMapping(names = "BonusType", ord = 12)
	Integer getBonusType();

	/**
	 * Gets car count
	 *
	 * @return the car count
	 */
	@CSVColumnMapping(names = "EstimatedVolume", ord = 13)
	Integer getTotalTargetVolume();

	/**
	 * Gets total amount
	 *
	 * @return total amount
	 */
	@CSVColumnMapping(names = "EstimatedAverageAmount", ord = 14, metadata = "#0.##")
	BigDecimal getPricePerCar();

	/**
	 * Gets bonus calculation type
	 *
	 * @return the bonus calculation type
	 */
	@CSVColumnMapping(names = "BonusRulesCalculation", ord = 15)
	Integer getBonusCalculationType();

	/**
	 * Gets volume from 1
	 *
	 * @return the volume from 1
	 */
	@CSVColumnMapping(names = "LowerLimitL1", ord = 16)
	Integer getVolumeFrom1();

	/**
	 * Gets bonus value 1
	 *
	 * @return bonus value 1
	 */
	@CSVColumnMapping(names = "BonusValueV1", ord = 17, metadata = "#0.##")
	BigDecimal getBonusValue1();

	/**
	 * Gets volume from 2
	 *
	 * @return the volume from 2
	 */
	@CSVColumnMapping(names = "LowerLimitL2", ord = 18)
	Integer getVolumeFrom2();

	/**
	 * Gets bonus value 2
	 *
	 * @return bonus value 2
	 */
	@CSVColumnMapping(names = "BonusValueV2", ord = 19, metadata = "#0.##")
	BigDecimal getBonusValue2();

	/**
	 * Gets volume from 3
	 *
	 * @return the volume from 3
	 */
	@CSVColumnMapping(names = "LowerLimitL3", ord = 20)
	Integer getVolumeFrom3();

	/**
	 * Gets bonus value 3
	 *
	 * @return bonus value 3
	 */
	@CSVColumnMapping(names = "BonusValueV3", ord = 21, metadata = "#0.##")
	BigDecimal getBonusValue3();

	/**
	 * Gets volume from 4
	 *
	 * @return the volume from 4
	 */
	@CSVColumnMapping(names = "LowerLimitL4", ord = 22)
	Integer getVolumeFrom4();

	/**
	 * Gets bonus value 4
	 *
	 * @return bonus value 4
	 */
	@CSVColumnMapping(names = "BonusValueV4", ord = 23, metadata = "#0.##")
	BigDecimal getBonusValue4();

	/**
	 * Gets volume from 5
	 *
	 * @return the volume from 5
	 */
	@CSVColumnMapping(names = "LowerLimitL5", ord = 24)
	Integer getVolumeFrom5();

	/**
	 * Gets bonus value 5
	 *
	 * @return bonus value 5
	 */
	@CSVColumnMapping(names = "BonusValueV5", ord = 25, metadata = "#0.##")
	BigDecimal getBonusValue5();

	/**
	 * Gets volume from 6
	 *
	 * @return the volume from 6
	 */
	@CSVColumnMapping(names = "LowerLimitL6", ord = 26)
	Integer getVolumeFrom6();

	/**
	 * Gets bonus value 6
	 *
	 * @return bonus value 6
	 */
	@CSVColumnMapping(names = "BonusValueV6", ord = 27, metadata = "#0.##")
	BigDecimal getBonusValue6();

	/**
	 * Gets customer subsidiary exclusion valid since
	 *
	 * @return the customer subsidiary exclusion valid since
	 */
	@CSVColumnMapping(names = "SubsidiaryExclusionStartDate", ord = 28, metadata = "dd/MM/yyyy")
	Date getCustomerSubsidiaryExclusionValidSince();

	/**
	 * Gets customer subsidiary exclusion valid until
	 *
	 * @return the customer subsidiary exclusion valid until
	 */
	@CSVColumnMapping(names = "SubsidiaryExclusionEndDate", ord = 29, metadata = "dd/MM/yyyy")
	Date getCustomerSubsidiaryExclusionValidUntil();

	/**
	 * Gets customer subsidiary exclusion type
	 *
	 * @return the customer subsidiary exclusion type
	 */
	@CSVColumnMapping(names = "TypologySubsidiaryExclusion", ord = 30)
	Integer getCustomerSubsidiaryExclusionType();

	/**
	 * Gets car utilization type (PC/LCV)
	 *
	 * @return the car utilization type (PC/LCV)
	 */
	@CSVColumnMapping(names = "PcLcvExclusion", ord = 31)
	Integer getCarUtilizationType();

	/**
	 * Gets utilization exclusion valid since
	 *
	 * @return the utilization exclusion valid since
	 */
	@CSVColumnMapping(names = "ExclusionPcLcvStartDate", ord = 32, metadata = "dd/MM/yyyy")
	Date getUtilizationExclusionValidSince();

	/**
	 * Gets utilization exclusion valid until
	 *
	 * @return the utilization exclusion valid until
	 */
	@CSVColumnMapping(names = "PcLcvExclusionEndDate", ord = 33, metadata = "dd/MM/yyyy")
	Date getUtilizationExclusionValidUntil();

	/**
	 * Gets utilization exclusion type
	 *
	 * @return the utilization exclusion type
	 */
	@CSVColumnMapping(names = "TypologyExclusionPCLCV", ord = 34)
	Integer getUtilizationExclusionType();

	/**
	 * Gets mandant
	 *
	 * @return the mandant
	 */
	@CSVColumnMapping(names = "BrandsIncluded", ord = 35)
	Integer getMandantNumber();

	/**
	 * Gets car model inclusion/exclusion valid since
	 *
	 * @return the car model inclusion/exclusion valid since
	 */
	@CSVColumnMapping(names = "CarFamilyInclusionExclusionStartDate", ord = 36, metadata = "dd/MM/yyyy")
	Date getCarModelExclusionValidSince();

	/**
	 * Gets car model inclusion/exclusion valid until
	 *
	 * @return the car model inclusion/exclusion valid until
	 */
	@CSVColumnMapping(names = "CarFamilyInclusionExclusionEndDate", ord = 37, metadata = "dd/MM/yyyy")
	Date getCarModelExclusionValidUntil();

	/**
	 * Gets car model exclusion type
	 *
	 * @return the car model exclusion type
	 */
	@CSVColumnMapping(names = "TypologyCarFamilyExclusion", ord = 38)
	Integer getCarModelExclusionType();

	/**
	 * Gets event type
	 *
	 * @return the event type
	 */
	@CSVColumnMapping(names = "CMS", ord = 41)
	String getEventType();

	/**
	 * Gets mandant code
	 *
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "BrandTrtt", ord = 42)
	String getMandantCode();

	/**
	 * Gets country code
	 *
	 * @return country code
	 */
	@CSVColumnMapping(names = "CountryTrtt", ord = 43)
	String getMarketCode();
}
