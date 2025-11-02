package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiExternalCarInfoOTO}</p>
 * <p>Description: External car info OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 3. 2014 15:32:41
 */
@PlTO
public interface BCiExternalCarInfoOTO extends BCiOutputDataObject {

	/**
	 * @return order number
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_LENGTH)
	String getOrderNumber();

	/**
	 * @return VIN
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_LENGTH)
	String getVin();

	/**
	 * @return the LCDV code
	 */
	String getLcdvCode();

	/**
	 * @return the car model version
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_MODEL_VERSION_LENGTH)
	String getCarModelVersion();

	/**
	 * @return Licence plate
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.CAR_LICENCE_PLATE_LENGTH)
	String getLicencePlate();

	/**
	 * @return sales contract date
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.SALES_CONTRACT_DATE_NULLABLE)
	Date getSalesContractDate();

	/**
	 * @return Registration date
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.REGISTRATION_DATE_NULLABLE)
	Date getRegistrationDate();

	/**
	 * @return the customer contract usage type
	 */
	@Nullable(BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.ECA_EXTERNAL_CAR_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH)
	String getCustomerContractUsageType();

}
