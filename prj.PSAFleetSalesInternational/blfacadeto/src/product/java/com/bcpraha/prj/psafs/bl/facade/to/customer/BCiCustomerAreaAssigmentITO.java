package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerAreaAssigmentITO}
 * </p>
 * <p>
 * Description: Customer area assignment ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2021 13:57
 */
@PlTO
public interface BCiCustomerAreaAssigmentITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the preferred KAM sales area
	 */
	BCcDataId getPreferredKamDistrictId();

	/**
	 * @return the customer classification
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE)
	BCcDataId getCustomerClassificationId();

	/**
	 * @return customer sales area list
	 */
	@ValidTO
	@NotNull
	List<BCiCustomerSalesAreaItemITO> getCustomerSalesAreaList();

}
