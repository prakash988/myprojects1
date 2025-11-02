package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnKamDistrictAssigmentType;

/**
 * <p>
 * Title: {@link BCiCustomerAreaAssigmentOTO}
 * </p>
 * <p>
 * Description: Customer area assignment data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2021 13:39
 */
@PlTO
public interface BCiCustomerAreaAssigmentOTO extends BCiOutputDataObject {

	/**
	 * @return the KAM sales area.
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	BCiKamDistrictAssigmentOTO getKamDistrict();

	/**
	 * @return the preferred KAM sales area. It is not <code>null</code> if the KAM sales area has to be overwritten.
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.PREFERRED_KAM_DISTRICT_ID_NULLABLE)
	BCiKamDistrictAssigmentOTO getPreferredKamDistrict();

	/**
	 * @return the type of the KAM district assigment type
	 */
	@Nullable(value = false)
	BCnKamDistrictAssigmentType getKamDistrictAssigmentType();

	/**
	 * @return Name of the responsible "KAM" user for the associated sales area
	 */
	@Nullable(value = true)
	String getResponsibleKamUserName();

	/**
	 * @return the customer classification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCustomerClassification();

	/**
	 * @return customer sales area list
	 */
	@NotNull
	@Valid
	List<BCiCustomerSalesAreaItemOTO> getCustomerSalesAreaList();

	/* Field modification securities */

	/**
	 * Indicates whether kam district fields can be modified or not
	 *
	 * @return permission level for kam district fields modification
	 */
	BCnPermissionLevel getCustomerCareKamDistrictFieldsPermissionLevel();

	/**
	 * Indicates whether sales area fields can be modified or not
	 *
	 * @return permission level for sales area fields modification
	 */
	BCnPermissionLevel getCustomerCareSalesAreaFieldsPermissionLevel();

	/**
	 * @return permission level to select default kam district
	 */
	BCnPermissionLevel getKamDistrictSelectionPermissionLevel();

	/**
	 * @return permission level to select preferred kam district
	 */
	BCnPermissionLevel getPreferredKamDistrictSelectionPermissionLevel();

	/**
	 * @return permission level for the "KAM district" report generation
	 */
	BCnPermissionLevel getKamDistrictGenerationReportPermissionLevel();

}
