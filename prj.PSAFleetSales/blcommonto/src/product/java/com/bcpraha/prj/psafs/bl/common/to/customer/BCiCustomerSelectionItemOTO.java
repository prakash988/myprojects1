package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiCustomerSelectionItemOTO}</p>
 * <p>Description: The customer selection item OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 13. 8. 2014 22:12:31
 */
@BlTO
@PlTO(idProperty = "customerSelectionId")
public interface BCiCustomerSelectionItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerSelectionId
	 */
	BCcDataId getCustomerSelectionId();

	/**
	 * @return the customerSelectionName
	 */
	String getCustomerSelectionName();

	/**
	 * @return the customerCount
	 */
	Integer getCustomerCount();

	/**
	 * @return the customerPersonCount
	 */
	Integer getCustomerPersonCount();

	/**
	 * @return the createByUserName
	 */
	String getCreateByUserName();

	/**
	 * @return the createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return the changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	Date getChangedAt();

	/**
	 * @return the exportedByUserName
	 */
	String getExportedByUserName();

	/**
	 * @return the exportedAt
	 */
	Date getExportedAt();

}
