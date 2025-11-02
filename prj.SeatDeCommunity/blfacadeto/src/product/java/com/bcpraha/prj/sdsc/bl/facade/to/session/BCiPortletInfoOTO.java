package com.bcpraha.prj.sdsc.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPortletInfoOTO}
 * </p>
 * <p>
 * Description: Portlet info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 12.6.2013 18:28:50
 * @version $Rev: 19 $
 */
@PlTO
public interface BCiPortletInfoOTO extends BCiOutputDataObject {

	/**
	 * @return portlet type
	 */
	BCnPortletType getPortletType();

}
