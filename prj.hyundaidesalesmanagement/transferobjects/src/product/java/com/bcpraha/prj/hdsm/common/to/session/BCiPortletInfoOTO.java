package com.bcpraha.prj.hdsm.common.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.annotation.PlEnum;


/**
 * <p>Title: {@link BCiPortletInfoOTO}</p>
 * <p>Description: Portlet info OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 12.6.2013 18:28:50
 * @version $Rev: 19 $
 *
 */
@PlEnum
public interface BCiPortletInfoOTO extends BCiOutputDataObject {

	/**
	 * @return portlet type
	 */
	BCnPortletType getPortletType();
	
}
