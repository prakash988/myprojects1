package com.bcpraha.prj.psafs.bl.facade.to.contact;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;


/**
 * <p>Title: {@link BCiContactOverviewItemOTO}</p>
 * <p>Description: Contact overview item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 *
 */
public interface BCiContactOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets contact traffic light type. It can be <code>null</code> for total figures
	 * @return contact traffic light type
	 */
	BCnContactTrafficLight getContactTrafficLight();
	
	/**
	 * Gets number of contacts
	 * @return number of contacts
	 */
	Integer getContactCount();

	/**
	 * Gets type of the grid view
	 * @return type of the grid view
	 */
	BCnContactGridViewType getContactGridViewType();
	
}
