package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiChangedVehicleSegmentValueITO;

/**
 * <p>
 * Title: {@link BCiCustomerProfileDataITO}
 * </p>
 * <p>
 * Description: Customer profile data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 27. 11. 2013 8:40:37
 * @version $Rev$
 */
@PlTO
@BlTO
public interface BCiCustomerProfileDataITO extends BCiInputDataObject {

	/* Customer profile */

	/**
	 * @return the information about the branch
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	BCcDataId getCustomerBranchId();

	/**
	 * @return the number of employees
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.EMPLOYEE_COUNT_NULLABLE)
	Integer getEmployeeCount();

	/**
	 * @return the private vehicle lifetime
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PRIVATE_VEHICLE_LIFETIME_NULLABLE)
	Integer getPrivateVehicleLifetime();

	/**
	 * @return the annual private vehicle mileage
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_PRIVATE_VEHICLE_MILEAGE_NULLABLE)
	Integer getAnnualPrivateVehicleMileage();

	/**
	 * @return the commercial vehicle lifetime
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.COMMERCIAL_VEHICLE_LIFETIME_NULLABLE)
	Integer getCommercialVehicleLifetime();

	/**
	 * @return the annual commercial vehicle mileage
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE_NULLABLE)
	Integer getAnnualCommercialVehicleMileage();

	/**
	 * @return the annual demand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_NULLABLE)
	Integer getVehicleAnnualDemand();

	/**
	 * @return the annual demand for the mandant/brand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT_NULLABLE)
	Integer getVehicleAnnualDemandForMandant();

	/**
	 * @return the type of the financing
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	BCcDataId getFinancingTypeId();

	/**
	 * @return the name of the financing provider
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	BCcDataId getFinancingProviderId();

	/* Fleet profile */

	/**
	 * @return the list of vehicle segments
	 */
	@Valid
	@Nullable(false)
	@Size(min=1)
	List<BCiChangedVehicleSegmentItemITO> getVehicleSegmentList();

	/**
	 * @return estimated number of vehicles
	 */
	@Valid
	@Nullable(false)
	BCiChangedVehicleSegmentValueITO getEstimatedVehicleCount();
	
}
