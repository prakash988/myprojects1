package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionImportDataITO}
 * </p>
 * <p>
 * Description: Customer contract condition import filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jul 18, 2014 3:17:25 PM
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractConditionImportDataITO extends BCiInputDataObject {

	/**
	 * @return condition start date
	 */
	Date getConditionStartDate();

	/**
	 * @return condition end date
	 */
	Date getConditionEndDate();

	/**
	 * @return document ID
	 */
	BCcDataId getDocumentId();
}
