package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolProfileITO}
 * </p>
 * <p>
 * Description: Customer car pool profile data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.12.2020 12:28
 */
@PlTO
public interface BCiCustomerCarPoolProfileITO extends BCiInputDataObject {

	/**
	 * Gets year
	 *
	 * @return year
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.YEAR_NULLABLE)
	Integer getYear();

	/**
	 * Gets passenger car lifetime.
	 *
	 * @return the passenger car lifetime
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PASSENGER_CAR_LIFETIME_NULLABLE)
	Integer getPassengerCarLifetime();

	/**
	 * Gets annual passenger car mileage.
	 *
	 * @return the annual passenger car mileage
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE)
	Integer getAnnualPassengerCarMileage();

	/**
	 * Gets commercial car lifetime.
	 *
	 * @return the commercial car lifetime
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.COMMERCIAL_CAR_LIFETIME_NULLABLE)
	Integer getCommercialCarLifetime();

	/**
	 * Gets annual commercial car mileage.
	 *
	 * @return the annual commercial car mileage
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE)
	Integer getAnnualCommercialCarMileage();

	/**
	 * Gets total annual demand.
	 *
	 * @return the annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.TOTAL_ANNUAL_DEMAND_NULLABLE)
	Integer getTotalAnnualDemand();

	/**
	 * Gets peugeot annual demand.
	 *
	 * @return the annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.PEUGEOT_ANNUAL_DEMAND_NULLABLE)
	Integer getPeugeotAnnualDemand();

	/**
	 * Gets citroen annual demand.
	 *
	 * @return the annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CITROEN_ANNUAL_DEMAND_NULLABLE)
	Integer getCitroenAnnualDemand();

	/**
	 * Gets ds annual demand.
	 *
	 * @return the annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.DS_ANNUAL_DEMAND_NULLABLE)
	Integer getDsAnnualDemand();

	/**
	 * Gets opel annual demand.
	 *
	 * @return the annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.OPEL_ANNUAL_DEMAND_NULLABLE)
	Integer getOpelAnnualDemand();

	/**
	 * @return electric thermic share
	 */
	@Min(0)
	@Max(100)
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.ELECTRIC_THERMIC_SHARE_NULLABLE)
	BigDecimal getElectricThermicShare();

	/**
	 * @return the type of the financing
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	BCcDataId getFinancingTypeId();

	/**
	 * Gets leaser passenger car lifetime.
	 *
	 * @return the leaser passenger car lifetime
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PASSENGER_CAR_LIFETIME_NULLABLE)
	Integer getLeaserPassengerCarLifetime();

	/**
	 * Gets leaser annual passenger car mileage.
	 *
	 * @return the leaser annual passenger car mileage
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_PASSENGER_CAR_MILEAGE_NULLABLE)
	Integer getLeaserAnnualPassengerCarMileage();

	/**
	 * Gets leaser commercial car lifetime.
	 *
	 * @return the leaser commercial car lifetime
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_COMMERCIAL_CAR_LIFETIME_NULLABLE)
	Integer getLeaserCommercialCarLifetime();

	/**
	 * Gets leaser annual commercial car mileage.
	 *
	 * @return the leaser annual commercial car mileage
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ANNUAL_COMMERCIAL_CAR_MILEAGE_NULLABLE)
	Integer getLeaserAnnualCommercialCarMileage();

	/**
	 * Gets leaser total annual demand.
	 *
	 * @return the leaser annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_TOTAL_ANNUAL_DEMAND_NULLABLE)
	Integer getLeaserTotalAnnualDemand();

	/**
	 * Gets leaser peugeot annual demand.
	 *
	 * @return the leaser annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_PEUGEOT_ANNUAL_DEMAND_NULLABLE)
	Integer getLeaserPeugeotAnnualDemand();

	/**
	 * Gets leaser citroen annual demand.
	 *
	 * @return the leaser annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_CITROEN_ANNUAL_DEMAND_NULLABLE)
	Integer getLeaserCitroenAnnualDemand();

	/**
	 * Gets leaser ds annual demand.
	 *
	 * @return the leaser ds annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_DS_ANNUAL_DEMAND_NULLABLE)
	Integer getLeaserDsAnnualDemand();

	/**
	 * Gets leaser opel annual demand.
	 *
	 * @return the leaser annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_OPEL_ANNUAL_DEMAND_NULLABLE)
	Integer getLeaserOpelAnnualDemand();

	/**
	 * @return leaser electric thermic share
	 */
	@Min(0)
	@Max(100)
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.LEASER_ELECTRIC_THERMIC_SHARE_NULLABLE)
	BigDecimal getLeaserElectricThermicShare();

	/**
	 * @return the converters
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_ENTITY.CONVERTERS_NULLABLE)
	String getConverters();

	/**
	 * @return customer car pool segment list
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerCarPoolSegmentItemITO> getCustomerCarPoolSegmentList();

	/**
	 * @return customer car pool profile leaser item list
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerCarPoolProfileLeaserItemITO> getCustomerCarPoolProfileLeaserList();

	/**
	 * {@link BCiCustomerCarPoolDescriptionOTO#getIdent()} ()} is used as the map key
	 *
	 * @return the map of the car counts
	 */
	@Nullable(false)
	Map<String, Integer> getEstimatedCarCountMap();

}
