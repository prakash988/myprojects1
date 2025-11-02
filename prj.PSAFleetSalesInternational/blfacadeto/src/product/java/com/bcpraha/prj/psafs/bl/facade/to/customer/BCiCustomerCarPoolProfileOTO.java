package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolProfileOTO}
 * </p>
 * <p>
 * Description: Customer car pool profile OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.12.2020 10:56
 */
@PlTO
@BlTO
public interface BCiCustomerCarPoolProfileOTO extends BCiOutputDataObject {

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.YEAR_NULLABLE)
	Integer getYear();

	/**
	 * Gets passenger car lifetime.
	 *
	 * @return the passenger car lifetime
	 */
	Integer getPassengerCarLifetime();

	/**
	 * Gets annual passenger car mileage.
	 *
	 * @return the annual passenger car mileage
	 */
	Integer getAnnualPassengerCarMileage();

	/**
	 * Gets commercial car lifetime.
	 *
	 * @return the commercial car lifetime
	 */
	Integer getCommercialCarLifetime();

	/**
	 * Gets annual commercial car mileage.
	 *
	 * @return the annual commercial car mileage
	 */
	Integer getAnnualCommercialCarMileage();

	/**
	 * Gets total annual demand.
	 *
	 * @return the annual demand
	 */
	Integer getTotalAnnualDemand();

	/**
	 * Gets peugeot annual demand.
	 *
	 * @return the annual demand for the mandant/brand
	 */
	Integer getPeugeotAnnualDemand();

	/**
	 * Gets citroen annual demand.
	 *
	 * @return the annual demand for the mandant/brand
	 */
	Integer getCitroenAnnualDemand();

	/**
	 * Gets ds annual demand.
	 *
	 * @return the annual demand for the mandant/brand
	 */
	Integer getDsAnnualDemand();

	/**
	 * Gets opel annual demand.
	 *
	 * @return the annual demand for the mandant/brand
	 */
	Integer getOpelAnnualDemand();

	/**
	 * @return electric thermic share
	 */
	@Min(0)
	@Max(100)
	BigDecimal getElectricThermicShare();

	/**
	 * Gets financing type.
	 *
	 * @return the type of the financing
	 */
	BCiKeyValueOTO<BCcDataId, String> getFinancingType();

	/**
	 * Gets leaser passenger car lifetime.
	 *
	 * @return the leaser passenger car lifetime
	 */
	Integer getLeaserPassengerCarLifetime();

	/**
	 * Gets leaser annual passenger car mileage.
	 *
	 * @return the leaser annual passenger car mileage
	 */
	Integer getLeaserAnnualPassengerCarMileage();

	/**
	 * Gets leaser commercial car lifetime.
	 *
	 * @return the leaser commercial car lifetime
	 */
	Integer getLeaserCommercialCarLifetime();

	/**
	 * Gets leaser annual commercial car mileage.
	 *
	 * @return the leaser annual commercial car mileage
	 */
	Integer getLeaserAnnualCommercialCarMileage();

	/**
	 * Gets leaser total annual demand.
	 *
	 * @return the leaser annual demand
	 */
	Integer getLeaserTotalAnnualDemand();

	/**
	 * Gets leaser peugeot annual demand.
	 *
	 * @return the leaser annual demand
	 */
	Integer getLeaserPeugeotAnnualDemand();

	/**
	 * Gets leaser citroen annual demand.
	 *
	 * @return the leaser annual demand
	 */
	Integer getLeaserCitroenAnnualDemand();

	/**
	 * Gets leaser ds annual demand.
	 *
	 * @return the leaser ds annual demand
	 */
	Integer getLeaserDsAnnualDemand();

	/**
	 * Gets leaser opel annual demand.
	 *
	 * @return the leaser annual demand
	 */
	Integer getLeaserOpelAnnualDemand();

	/**
	 * @return leaser electric thermic share
	 */
	@Min(0)
	@Max(100)
	BigDecimal getLeaserElectricThermicShare();

	/**
	 * @return the converters
	 */
	String getConverters();

	/**
	 * @return customer car pool segment list
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerCarPoolSegmentItemOTO> getCustomerCarPoolSegmentList();

	/**
	 * @return total leaser car count
	 */
	Integer getTotalLeaserCarCount();

	/**
	 * @return customer car pool profile leaser list
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerCarPoolProfileLeaserItemOTO> getCustomerCarPoolProfileLeaserList();

	/**
	 * {@link BCiCustomerCarPoolDescriptionOTO#getIdent()} is used as the map key
	 *
	 * @return the map of the car counts
	 */
	@Nullable(false)
	Map<String, Integer> getTotalCarCountMap();

	/**
	 * {@link BCiCustomerCarPoolDescriptionOTO#getIdent()} is used as the map key
	 *
	 * @return the map of the car counts
	 */
	@Nullable(false)
	Map<String, Integer> getEstimatedCarCountMap();

	/**
	 * @return car pool description list
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerCarPoolDescriptionOTO> getCarPoolDescriptionList();

	/**
	 * @return the name of the user who changed the customer car pool
	 */
	String getCustomerCarPoolChangedByUserName();

	/**
	 * @return the last change date of the the customer car pool
	 */
	Date getCustomerCarPoolChangedAt();

	/* Available data */

	/**
	 * @return available year list
	 */
	@Nullable(false)
	List<Integer> getAvailableYearList();

	/**
	 * Indicates whether car poll segment has to be filled or not
	 *
	 * @return <code>true</code> if the car pool is mandatory; <code>false</code> otherwise
	 */
	boolean isCarPoolSegmentMandatory();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

	/* Field description */

	/**
	 * @return customer car pool profile leaser permission level
	 */
	BCnPermissionLevel getCustomerCarPoolProfileLeaserPermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether "customer profile data" can be modified or not
	 *
	 * @return permission level for the "customer profile data" modification
	 */
	BCnPermissionLevel getCustomerCarPoolProfileDataModificationPermissionLevel();

}
