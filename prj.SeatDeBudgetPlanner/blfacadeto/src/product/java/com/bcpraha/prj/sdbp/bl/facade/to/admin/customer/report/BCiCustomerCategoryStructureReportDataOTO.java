package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryKpiDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiProcessingTypeDescriptionOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructureReportDataOTO}
 * </p>
 * <p>
 * Description: Customer category structure report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.11.2023 9:25
 */
public interface BCiCustomerCategoryStructureReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return customer structure version
	 */
	String getCustomerStructureVersion();

	/**
	 * Gets customer category group description list.
	 *
	 * @return customer category group description list
	 */
	List<BCiCustomerCategoryKpiDescriptionOTO> getCustomerCategoryKpiDescriptionList();

	/**
	 * Gets processing type description list.
	 *
	 * @return processing type description list
	 */
	List<BCiProcessingTypeDescriptionOTO> getProcessingTypeDescriptionList();

	/**
	 * Gets customer category structure member list.
	 *
	 * @return customer category structure item list
	 */
	List<BCiCustomerCategoryStructureMemberItemOTO> getCustomerCategoryStructureMemberList();

}
