package com.bcpraha.prj.hdsm.common.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>Title: {@link BCiBenutzerLoginPossibilityOTO}</p>
 * <p>Description: User login possibility OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.2.2013 17:38:40
 * @version $Rev: 19 $
 *
 */
@PlTO
public interface BCiBenutzerLoginPossibilityOTO extends BCiOutputDataObject {
	
	/**
	 * Gets user role
	 * @return user role
	 */
	BCnBenutzerRolle getBenutzerRolle();
	
	/**
	 * Gets mandant
	 * @return mandant
	 */
	BCnMandant getMandant();
	

}
