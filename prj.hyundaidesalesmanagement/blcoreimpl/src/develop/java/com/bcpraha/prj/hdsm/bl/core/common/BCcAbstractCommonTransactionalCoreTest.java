package com.bcpraha.prj.hdsm.bl.core.common;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.prj.hdsm.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.session.BCsSessionUtils;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;

/**
 * <p>
 * Title: {@link BCcAbstractCommonTransactionalCoreTest}
 * </p>
 * <p>
 * Description: Abstract common transactional facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 5.2.2013 22:00:07
 * @version $Rev: 586 $
 */
@ContextConfiguration(locations = {
	"classpath*:application-core-test-config.xml"
})
public abstract class BCcAbstractCommonTransactionalCoreTest extends BCcAbstractCommonTransactionalTest {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	@Qualifier("hdsmSession")
	private BCiSession session;

	/**
	 * Constructs {@link BCcAbstractCommonTransactionalCoreTest}
	 */
	public BCcAbstractCommonTransactionalCoreTest() {
		super();
	}

	/**
	 * Logs in the test user
	 */
	@BeforeMethod
	public void loginUser() {
		BCiBenutzerTestParameter userTestParameter = getUserTestParameter();
		if (userTestParameter != null) {
			BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
			BCcBenutzerEO userEO = benutzerDAO.findBenutzer(userTestParameter.getLoginName(), true);

			session.login(
					userEO.getIdBenutzer(),
					userTestParameter.getBenutzerRolle(),
					null,
					userTestParameter.getLocale(),
					userTestParameter.getTimeZone());

			// put session copy to inheritable thread-local context
			BCsSessionUtils.putSessionCopy2MDC(session);
		}
	}

	/**
	 * Logs out the test user
	 */
	@AfterMethod
	public void logoutUser() {
		getDaoManager().getSystemDAO().flush();

		session.logout();
	}

	/**
	 * Clears milliseconds in the date
	 * 
	 * @param aDate Date
	 * @return date without milliseconds
	 */
	protected static Date clearDateMillis(Date aDate) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.setTime(aDate);
		calendar.set(Calendar.MILLISECOND, 0);

		return calendar.getTime();
	}

	/**
	 * @return the daoManager
	 */
	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the session
	 */
	protected BCiSessionBenutzer getSessionUser() {
		return session.getSessionBenutzer();
	}

	/**
	 * Gets test parameter for user
	 * 
	 * @return test parameter for user
	 */
	protected abstract BCiBenutzerTestParameter getUserTestParameter();

}
