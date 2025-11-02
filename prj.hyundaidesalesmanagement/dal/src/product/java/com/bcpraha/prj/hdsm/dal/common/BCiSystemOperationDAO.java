package com.bcpraha.prj.hdsm.dal.common;

import com.bcpraha.common.spring.orm.hibernate.BCiAbstractCommonDAO;

/**
 * <p>
 * Title: {@link BCiSystemOperationDAO}
 * </p>
 * <p>
 * Description: Methods for user handling during app initialization and special system operations.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 8.2.2011 14:23:26
 * @version $Rev: 5181 $
 */
public interface BCiSystemOperationDAO extends BCiAbstractCommonDAO {

	/**
	 * Save ID of the actual user to the global temporary table (via stored procedure)
	 * 
	 * @param aIdUser ID of the actual logged user
	 */
	void loginUserToTemporaryTable(final Long aIdUser);

//	/**
//	 * @param aIdBenutzer Id of the BC user
//	 * @return BCcBenutzerEO object with the given ID user
//	 */
//	BCcBenutzerEO getBenutzer(final Long aIdBenutzer);
}
