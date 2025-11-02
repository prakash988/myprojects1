package com.bcpraha.prj.psafs.bl.facade.common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.testng.Assert;
import org.testng.ITest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.core.session.BCiSession;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcAbstractCommonTransactionalFacadeTest}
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
 * @version $Rev:$
 */
@ContextConfiguration(locations = {
	"classpath*:application-facade-test-config.xml"
})
public abstract class BCcAbstractCommonTransactionalFacadeTest extends BCcAbstractCommonTransactionalTest implements ITest {

	protected static final int ASYNC_PROCESS_TIMEOUT_MILLIS = 60000;

	private String testName = "";

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSession session;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	/**
	 * Constructs {@link BCcAbstractCommonTransactionalFacadeTest}
	 */
	public BCcAbstractCommonTransactionalFacadeTest() {
		super();
	}

	/**
	 * Logs in the test user
	 * 
	 * @param aMethod the method
	 */
	@BeforeMethod
	public void loginUser(Method aMethod) {
		BCiUserTestParameter userTestParameter = getTestParameter().getUser();
		if (userTestParameter != null) {
			BCcDataId locUserId = sessionFacade.authenticateUser(userTestParameter.getLoginName(), userTestParameter.getPassword());
			sessionFacade.login(
					locUserId,
					userTestParameter.getUserRole(),
					userTestParameter.getMandant(),
					userTestParameter.getLocale(),
					userTestParameter.getTimeZone(),
					true);
		}

		/* @formatter:off */
		// *
		this.testName = aMethod.getName() + " [" + getTestParameter().getParameterIndex() + "]";
		/*
		this.testName = aMethod.getName() + " [" + getTestParameter().toString() + "]"; //
		*/
		/* @formatter:on */
	}

	/**
	 * Logs out the test user
	 */
	@AfterMethod
	public void logoutUser() {
		getDaoManager().getSystemDAO().flush();

		sessionFacade.logout();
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
	 * Uploads new document
	 * 
	 * @param aDocumentSize Size of the document
	 * @return uploaded document identifier
	 * @throws IOException an exception
	 */
	protected BCcDataId generateAndUploadDocument(int aDocumentSize) throws IOException {
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

		Random random = new Random();
		for (int i = 0; i < aDocumentSize; i++) {
			byteArrayOutputStream.write(random.nextInt(256));
		}
		byteArrayOutputStream.close();

		BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
		newDocumentITO.setDocumentName("Test document");
		newDocumentITO.setDocumentExtension("dat");
		newDocumentITO.setDocumentData(byteArrayOutputStream.toByteArray());
		newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
		newDocumentITO.setTemporary(false);

		BCcDataId documentId = documentFacade.uploadDocument(newDocumentITO);
		return documentId;
	}

	/**
	 * General test of async browse export
	 * 
	 * @param aMethodCall method call
	 * @param aAsyncProcessTimeoutMillis time limit before the process times out
	 */
	public void assertDataGenerationAsyncProcessMethodCall(BCiMethodCall<String> aMethodCall, final int aAsyncProcessTimeoutMillis) {

		throw new UnsupportedOperationException("Asynchronous tests are no longer supported!");
		
//		String processId = aMethodCall.execute();
//
//		BCcProcessTask<?> process;
//		long startTime = System.currentTimeMillis();
//
//		do {
//			process = processCache.getProcess(processId);
//			try {
//				Thread.sleep(100);
//			}
//			catch (InterruptedException ex) {
//				throw new IllegalStateException(ex);
//			}
//
//		}
//		while (!BCnProcessState.FINISHED.equals(process.getProcessState())
//				&& (System.currentTimeMillis() - startTime) <= aAsyncProcessTimeoutMillis);
//
//		if (!BCnProcessState.FINISHED.equals(process.getProcessState()) || System.currentTimeMillis() - startTime > aAsyncProcessTimeoutMillis) {
//			Assert.fail("The asynchronous export process timed out.");
//		}
//
//		BCcDataId documentId = (BCcDataId) process.getData();
//		BCiDocumentOTO documentOTO = getDocument(documentId);
//
//		assertDocumentNotEmpty(documentOTO);
	}

	/**
	 * General test of browse export
	 * 
	 * @param aMethodCall method call
	 */
	public void assertDataGenerationMethodCall(BCiMethodCall<BCcDataId> aMethodCall) {

		BCcDataId documentId = aMethodCall.execute();

		BCiDocumentOTO documentOTO = getDocument(documentId);

		assertDocumentNotEmpty(documentOTO);
	}

	/**
	 * Executes the method and checks the results. The test method can be used only for testing the
	 * particular facade methods like "getCustomerBrowseView"
	 * 
	 * @param aMethodCall Method call command
	 * @param aExpectedDataCount Number of expected rows for comparison
	 */
	public static void assertDataBrowseViewMethodCall(BCiMethodCall<BCiBaseDataListOTO<?>> aMethodCall, int aExpectedDataCount) {

		BCiBaseDataListOTO<?> dataListOTO = aMethodCall.execute();
		Assert.assertNotNull(dataListOTO);

		Assert.assertEquals(dataListOTO.getTotalCount().intValue(), aExpectedDataCount);

		List<?> dataList = dataListOTO.getData();
		for (Object dataItem : dataList) {
			Assert.assertNotNull(dataItem);
			if (dataItem instanceof BCiSmartDataObject) {
				BCiSmartDataObject dataItemOTO = (BCiSmartDataObject) dataItem;
				dataItemOTO.checkSmartDataObjectValidity();
			}
		}

	}

	/**
	 * Executes the method and checks the results. The test method can be used only for testing the
	 * particular facade methods like "getCustomerBrowseView"
	 * 
	 * @param aDocumentOTO Tested document data
	 */
	public static void assertDocumentNotEmpty(BCiDocumentOTO aDocumentOTO) {

		Assert.assertNotNull(aDocumentOTO);
		Assert.assertNotEquals(aDocumentOTO.getDocumentData().length, 0);
	}

	/**
	 * Gets document
	 * 
	 * @param aDocumentId Identifier of the document
	 * @return Document
	 */
	protected BCiDocumentOTO getDocument(BCcDataId aDocumentId) {
		BCiDocumentOTO documentOTO = documentFacade.getDocument(aDocumentId);
		return documentOTO;
	}

	/**
	 * @return the daoManager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the session user
	 */
	protected final BCiSessionUser getSessionUser() {
		return session.getSessionUser();
	}

	/**
	 * Gets description of the test parameter used for current test methods
	 * 
	 * @return the test parameter description
	 */
	protected abstract BCiCommonTestParameter getTestParameter();

	@Override
	public String getTestName() {
		return this.testName;
	}
}
