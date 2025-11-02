package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerProfileDataOTO}
 * </p>
 * <p>
 * Description: Customer profile data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 27. 11. 2013 8:40:37
 */
@PlTO
@BlTO
public interface BCiCustomerProfileDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the customer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/* Customer profile */

	/**
	 * @return the type of the last customer contract
	 */
	String getCustomerContractTypeName();

	/**
	 * @return the information about the branch
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerBranch();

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
	BCiKeyValueOTO<BCcDataId, String> getFinancingType();

	/**
	 * @return the name of the financing provider
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getFinancingProvider();

	/**
	 * @return the name of the other financing provider
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.FINANCING_PROVIDER_NAME_NULLABLE)
	String getOtherFinancingProviderName();

	/**
	 * @return name of the user who changed the customer profile data
	 */
	String getCustomerProfileChangedByUserName();

	/**
	 * @return the date when the customer profile data was changed
	 */
	Date getCustomerProfileChangedAt();

	/* Fleet profile */

	/**
	 * @return the list of vehicle segments
	 */
	@Valid
	@Nullable(false)
	@Size(min = 1)
	List<BCiVehicleSegmentItemOTO> getVehicleSegmentList();

	/**
	 * @return total (exact) number of vehicles
	 */
	@Valid
	@Nullable(false)
	BCiVehicleSegmentValueOTO getTotalVehicleCount();

	/**
	 * @return estimated number of vehicles
	 */
	@Valid
	@Nullable(false)
	BCiVehicleSegmentValueOTO getEstimatedVehicleCount();

	/**
	 * @return the name of the user who changed the vehicle segments
	 */
	String getVehicleSegmentChangedByUserName();

	/**
	 * @return the last change date of the vehicle segments
	 */
	Date getVehicleSegmentChangedAt();

	/* Action securities */

	/**
	 * Indicates whether "customer profile data" can be modified or not
	 *
	 * @return permission level for the "customer profile data" modification
	 */
	BCnPermissionLevel getCustomerProfileDataModificationPermissionLevel();

	/**
	 * Indicates whether vehicle segment has to be filled or not
	 *
	 * @return <code>true</code> if the vehicle segment is mandatory; <code>false</code> otherwise
	 */
	boolean isVehicleSegmentMandatory();

	/**
	 * Indicates whether detailed (not just estimated total) vehicle segment has to be filled or not
	 *
	 * @return <code>true</code> if the detailed vehicle segment is mandatory; <code>false</code> otherwise
	 */
	boolean isDetailedVehicleSegmentMandatory();

	/**
	 * @return list of field descriptors
	 */
	@Valid
	List<BCiFieldDescriptorOTO> getFieldDescriptorList();

}
