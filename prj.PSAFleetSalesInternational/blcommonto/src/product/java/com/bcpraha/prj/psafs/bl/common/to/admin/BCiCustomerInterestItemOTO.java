package com.bcpraha.prj.psafs.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;

/**
 * <p>Title: {@link BCiCustomerInterestItemOTO}</p>
 * <p>Description: The customer interest item OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 13. 8. 2014 16:04:12
 * @version $Rev$
 *
 */
@PlTO(idProperty = "customerInterestId")
@BlTO
public interface BCiCustomerInterestItemOTO extends BCiOutputDataObject {
	
	/**
	 * @return the customerInterestId
	 */
	BCcDataId getCustomerInterestId();

	/**
	 * @return the customerInterestGroupName
	 */
	String getCustomerInterestGroupName();

	/**
	 * @return the customerInterestName
	 */
	String getCustomerInterestName();

	/**
	 * @return the customerInterestType
	 */
	BCnCustomerInterestType getCustomerInterestType();

	/**
	 * @return the activity flag
	 */
	Boolean getIsActive();

	/**
	 * @return the createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();
	
}
