package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionModificationTestParameter}
 * </p>
 * <p>
 * Description: promote action version parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/24/2020 9:23 AM
 */
public interface BCiPromoteActionVersionModificationTestParameter {

	/**
	 * @return car model id list
	 */
	List<BCcDataId> getCarModelIdList();

	/**
	 * @return customer category id list
	 */
	List<BCcDataId> getCustomerCategoryIdList();

	/**
	 * @return external action definition id list
	 */
	List<BCcDataId> getExternalActionDefinitionIdList();

	/**
	 * @return external action code list
	 */
	List<String> getExternalActionCodeList();

	/**
	 * @return planning instrument version id
	 */
	BCcDataId getPlanningInstrumentVersionId();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();
}
