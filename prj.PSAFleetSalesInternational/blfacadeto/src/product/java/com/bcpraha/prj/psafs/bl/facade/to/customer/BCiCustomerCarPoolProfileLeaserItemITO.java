package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolProfileLeaserItemITO}
 * </p>
 * <p>
 * Description: Customer Car Pool Profile Leaser Item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 28.05.2021 15:30
 */
@PlTO
public interface BCiCustomerCarPoolProfileLeaserItemITO extends BCiInputDataObject {

	/**
	 * @return leaser id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getLeaserId();

	/**
	 * @return leaser person id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	BCcDataId getLeaserPersonId();

	/**
	 * @return car count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CAR_COUNT_NULLABLE)
	Integer getCarCount();

}
