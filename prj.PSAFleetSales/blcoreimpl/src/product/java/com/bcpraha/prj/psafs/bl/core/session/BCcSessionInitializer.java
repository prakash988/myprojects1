package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSessionInitializer}
 * </p>
 * <p>
 * Description: Session initializer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.3.2013 19:45:57
 * @version $Rev: 586 $
 */
@Service
public class BCcSessionInitializer implements BCiSessionInitializer {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(BCiSession aSession, String aLoginName, BCnUserRole aUserRole, BCnMandant aMandant, Locale aLocale, TimeZone aTimeZone) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserEO userEO = systemDAO.findUser(aLoginName, true);
		if (userEO == null) {
			throw new BCxDataNotFoundException("User [" + aLoginName + "] was not found!");
		}

		aSession.login(userEO.getUserId(), aUserRole, aMandant, null, null, aLocale, aTimeZone);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void logout(BCiSession aSession) {
		aSession.logout();
	}

}
