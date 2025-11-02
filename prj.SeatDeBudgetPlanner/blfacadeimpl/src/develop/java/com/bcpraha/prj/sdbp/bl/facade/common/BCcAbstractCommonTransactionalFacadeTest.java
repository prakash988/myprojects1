package com.bcpraha.prj.sdbp.bl.facade.common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.Function;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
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
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortITO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionInternalFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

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
 * @version $Rev:$
 * @date 5.2.2013 22:00:07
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
	private BCiSessionInternalFacade sessionFacade;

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
			sessionFacade.login(
					userTestParameter.getLoginName(),
					userTestParameter.getUserRole(),
					userTestParameter.getMandant(),
					userTestParameter.getLocale(),
					userTestParameter.getTimeZone());
		}

		this.testName = aMethod.getName() + " [" + getTestParameter().getParameterIndex() + "]";
	}

	/**
	 * Logs out the test user
	 */
	@AfterMethod
	public void logoutUser() {
		getDaoManager().getSystemDAO().flush();

		sessionFacade.logout(BCnLogoutType.USER);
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
	 * @param aFilePath path to the file in the resources
	 * @return uploaded document identifier
	 * @throws IOException an exception
	 */
	protected BCcDataId uploadDocument(String aFilePath) throws IOException {

		InputStream inputStream = BCsStreamUtils.loadStream(null, aFilePath, true);

		if (inputStream == null) {
			throw new IllegalStateException("File not found");
		}

		String fileName = FilenameUtils.getBaseName(aFilePath);
		String extension = FilenameUtils.getExtension(aFilePath);

		BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
		newDocumentITO.setDocumentName(fileName);
		newDocumentITO.setDocumentExtension(extension);
		newDocumentITO.setDocumentData(IOUtils.toByteArray(inputStream));
		newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
		newDocumentITO.setTemporary(false);

		BCcDataId documentId = documentFacade.uploadDocument(newDocumentITO);
		return documentId;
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
	 * Tests the standard browse view method
	 *
	 * @param aBrowseViewMethod the browse view method
	 * @param aFilterCondition the filter condition
	 * @param aSortFieldName the field name for sorting
	 * @param aExpectedDataCount the expected data count
	 * @param aExpectedExceptions the expected exceptions
	 */
	protected void testBrowseViewMethod(
			Function<BCiDataFilterITO<?>, BCiBaseDataListOTO<?>> aBrowseViewMethod,
			BCiAbstractFilterNode aFilterCondition,
			String aSortFieldName,
			int aExpectedDataCount,
			BCiExpectedExceptions aExpectedExceptions) {

		testBrowseViewMethod(
				aBrowseViewMethod,
				aFilterCondition,
				aSortFieldName,
				aExpectedDataCount,
				aExpectedExceptions.getExpectedBrowseViewException());
	}

	/**
	 * Tests the standard browse view method
	 *
	 * @param aBrowseViewMethod the browse view method
	 * @param aFilterCondition the filter condition
	 * @param aSortFieldName the field name for sorting
	 * @param aExpectedDataCount the expected data count
	 * @param aExpectedBrowseViewException the expected browse view exception
	 */
	protected void testBrowseViewMethod(
			Function<BCiDataFilterITO<?>, BCiBaseDataListOTO<?>> aBrowseViewMethod,
			BCiAbstractFilterNode aFilterCondition,
			String aSortFieldName,
			int aExpectedDataCount,
			Class<?> aExpectedBrowseViewException) {

		List<BCiGridConfigSortITO> sortList = new ArrayList<>();
		if (aSortFieldName != null) {
			BCigdGridConfigSortITO sortITO = new BCcgdGridConfigSortITO();
			sortITO.setName(aSortFieldName);
			sortITO.setType(BCnSortType.ASC);

			sortList.add(sortITO);
		}

		BCsAssert.assertMethodCall(() -> {

			BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(aFilterCondition, sortList);

			assertDataBrowseViewMethodCall(
					() -> aBrowseViewMethod.apply(dataFilterITO),
					aExpectedDataCount);

		}, aExpectedBrowseViewException);
	}

	protected void testBrowseExportMethod(
			Function<BCiExportDataFilterITO<?>, BCcDataId> aBrowseExportMethod,
			BCiAbstractFilterNode aFilterCondition,
			List<String> aFieldNameList,
			BCiExpectedExceptions aExpectedExceptions) {

		testBrowseExportMethod(aBrowseExportMethod, aFilterCondition, aFieldNameList, aExpectedExceptions.getExpectedBrowseExportException());
	}

	protected void testBrowseExportMethod(
			Function<BCiExportDataFilterITO<?>, BCcDataId> aBrowseExportMethod,
			BCiAbstractFilterNode aFilterCondition,
			List<String> aFieldNameList,
			Class<?> aExpectedBrowseExportException) {

		BCiExportDataFilterITO<Object> dataFilterITO = BCsFilterUtils.createDefaultExportDataFilter(
				aFieldNameList.toArray(new String[0]),
				aFilterCondition);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> aBrowseExportMethod.apply(dataFilterITO)),
				aExpectedBrowseExportException);
	}

	protected void testBrowseExportMethod(
			Function<BCiExportDataFilterITO<?>, BCcDataId> aBrowseExportMethod,
			BCiAbstractFilterNode aFilterCondition,
			Class<?> aFieldsMetadataClass,
			BCiExpectedExceptions aExpectedExceptions) {

		testBrowseExportMethod(
				aBrowseExportMethod,
				aFilterCondition,
				aFieldsMetadataClass,
				aExpectedExceptions.getExpectedBrowseExportException());
	}

	protected void testBrowseExportMethod(
			Function<BCiExportDataFilterITO<?>, BCcDataId> aBrowseExportMethod,
			BCiAbstractFilterNode aFilterCondition,
			Class<?> aFieldsMetadataClass,
			Class<?> aExpectedBrowseExportException) {

		List<String> fieldNameList = new ArrayList<>();

		Field[] fields = aFieldsMetadataClass.getFields();
		for (Field field : fields) {

			int modifiers = field.getModifiers();

			if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
				try {
					Object value = field.get(null);
					if (value instanceof String) {
						fieldNameList.add((String) value);
					}
					else {
						throw new IllegalStateException(
								"Invalid field type of [" + field.getName() + "] of metadata class [" + aFieldsMetadataClass + "]!");
					}
				}
				catch (IllegalAccessException ex) {
					throw new IllegalStateException("Invalid field [" + field.getName() + "] of metadata class [" + aFieldsMetadataClass + "]!", ex);
				}
			}
			else {
				throw new IllegalStateException("Invalid field metadata class [" + aFieldsMetadataClass + "]!");
			}
		}

		testBrowseExportMethod(aBrowseExportMethod, aFilterCondition, fieldNameList, aExpectedBrowseExportException);
	}

	/**
	 * Tests the standard view detail method
	 *
	 * @param <T> View Detail OTO
	 * @param aDataId the identifier of the data
	 * @param aViewDetailMethod the "view detail" method
	 * @param aExpectedExceptions the expected exceptions
	 */
	protected <T extends BCiOutputDataObject> void testViewDetailMethod(
			BCcDataId aDataId,
			Function<BCcDataId, T> aViewDetailMethod,
			BCiExpectedExceptions aExpectedExceptions) {

		if (aDataId == null) {
			return;
		}

		BCiMethodCallResult<T> result = BCsAssert.assertMethodCall(
				() -> aViewDetailMethod.apply(aDataId),
				aExpectedExceptions.getExpectedViewDetailException());

		if (result.isTestSkipped()) {
			return;
		}

		T detailOTO = result.getResult();
		Assert.assertNotNull(detailOTO);
	}

	/**
	 * @param <T> View Detail OTO
	 * @param aDataId the identifier of the data
	 * @param aDeleteMethod the "delete" method
	 * @param aViewDetailMethod the "view detail" method
	 * @param aExpectedExceptions the expected exceptions
	 */
	protected <T extends BCiVersionable> void testDeleteMethod(
			BCcDataId aDataId,
			BiConsumer<BCcDataId, Long> aDeleteMethod,
			Function<BCcDataId, T> aViewDetailMethod,
			BCiExpectedExceptions aExpectedExceptions) {

		testDeleteMethod(
				aDataId,
				aDeleteMethod,
				aViewDetailMethod,
				aExpectedExceptions.getExpectedViewDetailException(),
				aExpectedExceptions.getExpectedDeletionException());
	}

	/**
	 * @param <T> View Detail OTO
	 * @param aDataId the identifier of the data
	 * @param aDeleteMethod the "delete" method
	 * @param aViewDetailMethod the "view detail" method
	 * @param aExpectedViewDetailException view exception
	 * @param aExpectedDeletionException delete exception
	 */
	protected <T extends BCiVersionable> void testDeleteMethod(
			BCcDataId aDataId,
			BiConsumer<BCcDataId, Long> aDeleteMethod,
			Function<BCcDataId, T> aViewDetailMethod,
			Class<?> aExpectedViewDetailException,
			Class<?> aExpectedDeletionException) {

		if (aDataId == null) {
			return;
		}

		BCiMethodCallResult<T> viewMethodCallResult = BCsAssert.assertMethodCall(
				() -> aViewDetailMethod.apply(aDataId),
				aExpectedViewDetailException);

		if (viewMethodCallResult.isTestSkipped()) {
			return;
		}

		T detailOTO = viewMethodCallResult.getResult();
		Assert.assertNotNull(detailOTO);

		BCiMethodCallResult<Void> deleteMethodCallResult = BCsAssert.assertMethodCall(
				() -> aDeleteMethod.accept(aDataId, detailOTO.getChangeTimestamp()),
				aExpectedDeletionException);

		if (deleteMethodCallResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> aViewDetailMethod.apply(aDataId), BCxDataNotFoundException.class);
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
