package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;


/**
 * <p>Title: {@link BCiCustomerOverviewOTO}</p>
 * <p>Description: Customer overview OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerOverviewOTO extends BCiOutputDataObject {

	/**
	 * Indicates whether the customer overview is for the "dealer" user or "non-dealer" user 
	 * @return <code>true</code> if the customer overview is generated for "dealer" user; <code>false</code> otherwise 
	 */
	boolean isDealerUserContext();

	/**
	 * Indicates whether there are shown only the customers with direct customer care 
	 * @return <code>true</code> if there are shown only the customer with direct customer care; <code>false</code> otherwise
	 */
	boolean isOnlyDirectCustomerCare();

	/**
	 * Gets the selected sales are responsible user. If the user is <code>null</code>, "all" users are considered
	 * @return the identifier of the sales area responsible user 
	 */
	BCiKeyValueOTO<BCcDataId, String> getSalesAreaResponsibleUser();
	
	/**
	 * Gets "customers" overview item
	 * @return "customers" overview item
	 */
	@Valid
	BCiCustomerOverviewItemOTO getCustomers(); 

	/**
	 * Gets "prospective customers" overview item
	 * @return "prospective customers" overview item
	 */
	@Valid
	BCiCustomerOverviewItemOTO getProspectiveCustomers(); 
	
	/**
	 * Gets "former customers" overview item
	 * @return "former customers" overview item
	 */
	@Valid
	BCiCustomerOverviewItemOTO getFormerCustomers(); 
	
	/**
	 * Gets the list of the customer overviews for each classification
	 * @return list of overviews for the customer classifications
	 */
	@Valid
	List<BCiCustomerClassificationOverviewItemOTO> getCustomerClassificationOverviewList();
	
	
	/* Action permissions */
	
	/**
	 * Indicates whether customer overview can be switched to the context of another user
	 * @return permission level for the customer overview
	 */
	BCnPermissionLevel getCustomerOverviewForOtherUsersPermissionLevel();
	
}
