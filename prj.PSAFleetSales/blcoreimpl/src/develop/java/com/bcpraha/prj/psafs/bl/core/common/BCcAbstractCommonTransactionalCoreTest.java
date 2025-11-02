package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.prj.psafs.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.core.session.BCiSession;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.session.BCsSessionUtils;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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
	@Qualifier("fleetSalesSession")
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
		BCiUserTestParameter userTestParameter = getUserTestParameter();
		if (userTestParameter != null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO userEO = systemDAO.findUser(userTestParameter.getLoginName(), true);

			session.login(
					userEO.getUserId(),
					userTestParameter.getUserRole(),
					userTestParameter.getMandant(),
					null,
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
	protected BCiSessionUser getSessionUser() {
		return session.getSessionUser();
	}

	/**
	 * Gets test parameter for user
	 * 
	 * @return test parameter for user
	 */
	protected abstract BCiUserTestParameter getUserTestParameter();

}
