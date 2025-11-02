package com.bcpraha.prj.psafs.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>Title: {@link BCiUserLoginPossibilityOTO}</p>
 * <p>Description: User login possibility OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 4.2.2013 17:38:40
 */
@PlTO
public interface BCiUserLoginPossibilityOTO extends BCiOutputDataObject {

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * Gets market identifier
	 *
	 * @return the market identifier
	 */
	BCcDataId getMarketId();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets the dealer identifier
	 *
	 * @return the dealer identifier
	 */
	BCcDataId getDealerId();

	/**
	 * @return text
	 */
	String getText();

}
