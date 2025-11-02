package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;

/**
 * <p>
 * Title: {@link BCiCustomerInterestDataITO}
 * </p>
 * <p>
 * Description: Customer interest data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 13.8.2014 13:40:37
 * @version $Rev$
 */
@BlTO
public interface BCiCustomerInterestDataITO extends BCiInputDataObject {

	/**
	 * @return list of customer interests
	 */
	@Nullable(true)
	List<BCcDataId> getCustomerInterestList();	
		
}
