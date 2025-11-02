package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;

/**
 * <p>Title: {@link BCiCustomerSelectionFilterITO}</p>
 * <p>Description: The customer selection filter ITO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 17. 8. 2014 23:08:15
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerSelectionFilterITO extends BCiInputDataObject {

	/**
	 * @return the type of customer selection
	 */
	@Nullable(false)
	BCnCustomerSelectionType getCustomerSelectionType();

	/**
	 * @return the type of dealer selection
	 */
	BCnDealerSelectionType getDealerSelectionType();
	
	/**
	 * @return the list of dealers. The list is empty/<code>null</code> for {@link BCnDealerSelectionType#MANDANT_DEALERS} or {@link BCnDealerSelectionType#ALL_DEALERS}
	 */
	List<BCcDataId> getDealerList();

	/**
	 * @return the list of customer types
	 */
	List<BCnCustomerType> getCustomerTypeList();
	
	/**
	 * @return list of customer interests
	 */
	List<BCcDataId> getCustomerInterestList();
	
	/**
	 * @return list of customer branches
	 */
	List<BCcDataId> getCustomerBranchList();

	/**
	 * @return list of responsible sales are users
	 */
	List<BCcDataId> getResponsibleSalesAreaUserList();

	/**
	 * @return list of responsible users for customer persons
	 */
	List<BCcDataId> getCustomerPersonResponsibleUserList();
	
	/**
	 * @return <code>true</code> if the phone communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	Boolean getIsPhoneNotAllowed();

	/**
	 * @return <code>true</code> if the mobile communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	Boolean getIsMobileNotAllowed();

	/**
	 * @return <code>true</code> if the "post" communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	Boolean getIsPostNotAllowed();

	/**
	 * @return <code>true</code> if the "email" communication is not allowed; otherwise
	 *         <code>false</code>
	 */
	Boolean getIsEmailNotAllowed();	

	/**
	 * @return the list of zip codes
	 */
	List<String> getZipList();
	
}

