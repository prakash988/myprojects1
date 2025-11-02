package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiCustomerInterestModificationDataITO}</p>
 * <p>Description: The customer interest modification data ITO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 26. 8. 2014 15:34:59
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerInterestModificationDataITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the customer selection
	 */
	@Nullable(false)
	BCcDataId getCustomerSelectionId();
	
	/**
	 * @return the list of customer interests for adding
	 */
	List<BCcDataId> getCustomerInterestListForAdding();
	
	/**
	 * @return the list of customer interests for removing
	 */
	List<BCcDataId> getCustomerInterestListForRemoving();
	
}
