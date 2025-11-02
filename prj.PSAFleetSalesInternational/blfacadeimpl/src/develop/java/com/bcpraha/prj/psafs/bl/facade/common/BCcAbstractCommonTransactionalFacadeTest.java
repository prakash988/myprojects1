package com.bcpraha.prj.psafs.bl.facade.common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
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
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.cache.process.BCiProcessCache;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnProcessState;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCcAbstractCommonTransactionalTest;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionInternalFacade;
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
 * @version $Rev:$
 * @date 5.2.2013 22:00:07
 */
@ContextConfiguration(locations = {
		"classpath*:application-facade-test-config.xml"
})
public abstract class BCcAbstractCommonTransactionalFacadeTest extends BCcAbstractCommonTransactionalTest implements ITest {

	private String testName = "";

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSessionInternalFacade sessionFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiProcessCache<BCcProcessTask<?>> processCache;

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
					userTestParameter.getUsername(),
					userTestParameter.getUserRole(),
					userTestParameter.getMarketCode(),
					userTestParameter.getMandant(),
					userTestParameter.getTimeZone());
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
	 * @param aMethodCall method call
	 * @param aClass class of result
	 * @param aExpectedExceptions expected exceptions
	 * @param <T> callback return type
	 * @return method call result
	 */
	protected <T> BCiMethodCallResult<T> assertAsyncProcessMethodCall(
			BCiMethodCall<String> aMethodCall,
			Class<T> aClass,
			Class<?>... aExpectedExceptions) {

		BCiMethodCallResult<T> methodCallResult = BCsAssert.assertMethodCall(() -> {

			String processId = aMethodCall.execute();
			T result = getProcessTaskData(processId, aClass);
			return result;

		}, aExpectedExceptions);
		return methodCallResult;
	}

	/**
	 * @param aProcessId process id
	 * @param aClass class
	 * @param <T> task type
	 * @return process task data
	 */
	protected <T> T getProcessTaskData(String aProcessId, Class<T> aClass) {
		BCcProcessTask<?> process = processCache.getProcess(aProcessId);
		Exception exception = process.getException();
		if (process.getException() != null) {
			if (exception instanceof RuntimeException) {
				throw (RuntimeException) exception;
			}
			Assert.fail("Unsupported exception has been expected! [" + exception + "]!");
		}

		if (!BCnProcessState.FINISHED.equals(process.getProcessState())) {
			return null;
		}
		Object data = process.getData();
		if (data == null) {
			return null;
		}

		Assert.assertTrue(aClass.isAssignableFrom(data.getClass()));
		return aClass.cast(data);
	}

	/**
	 * @param aProcessId process id
	 */
	protected void assertProcessIsFinished(String aProcessId) {
		BCcProcessTask<?> process = processCache.getProcess(aProcessId);
		Exception exception = process.getException();
		if (process.getException() != null) {
			if (exception instanceof RuntimeException) {
				throw (RuntimeException) exception;
			}
			Assert.fail("Unsupported exception has been expected! [" + exception + "]!");
		}

		Assert.assertEquals(process.getProcessState(), BCnProcessState.FINISHED);
	}

	/**
	 * General test of browse export
	 *
	 * @param aMethodCall method call
	 * @param aExpectedExceptions the expected exceptions
	 */
	public void assertDataGenerationMethodCall(BCiMethodCall<BCcDataId> aMethodCall, Class<?>... aExpectedExceptions) {

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(aMethodCall, aExpectedExceptions);
		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId documentId = methodCallResult.getResult();
		BCiDocumentOTO documentOTO = getDocument(documentId);

		assertDocumentNotEmpty(documentOTO);

		/* test
		try (FileOutputStream outputStream = new FileOutputStream(
				"D:/Temp/" + documentOTO.getDocumentName() + "." + documentOTO.getDocumentExtension())) {
			outputStream.write(documentOTO.getDocumentData());
		}
		catch (Exception ex) {
			throw new RuntimeException(ex);
		}
		*/
	}

	/**
	 * Assert async data generation method call
	 *
	 * @param aMethodCall method call
	 * @param aExpectedExceptions expected exceptions
	 */
	protected void assertDataGenerationAsyncMethodCall(BCiMethodCall<String> aMethodCall, Class<?>... aExpectedExceptions) {

		BCiMethodCallResult<BCcDataId> methodCallResult = assertAsyncProcessMethodCall(
				aMethodCall,
				BCcDataId.class,
				aExpectedExceptions);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId documentId = methodCallResult.getResult();
		Assert.assertNotNull(documentId);

		BCiDocumentOTO documentOTO = getDocument(documentId);

		assertDocumentNotEmpty(documentOTO);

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
	 * Executes the method and checks the results. The test method can be used only for testing the
	 * particular facade methods like "getCustomerBrowseView"
	 *
	 * @param aMethodCall Method call command
	 * @param aExpectedDataCount Number of expected rows for comparison
	 */
	public static void assertDataBrowseViewMethodCall(BCiMethodCall<BCiBaseDataListOTO<?>> aMethodCall, int aExpectedDataCount) {
		assertDataBrowseViewMethodCall(aMethodCall, null, aExpectedDataCount);
	}

	/**
	 * Executes the method and checks the results. The test method can be used only for testing the
	 * particular facade methods like "getCustomerBrowseView"
	 *
	 * @param aDataMethodCall Data method call command
	 * @param aTotalCountMethodCall Total method call command. Useful for grids without precalculated total count
	 * @param aExpectedDataCount Number of expected rows for comparison
	 */
	public static void assertDataBrowseViewMethodCall(
			BCiMethodCall<BCiBaseDataListOTO<?>> aDataMethodCall,
			BCiMethodCall<Long> aTotalCountMethodCall,
			int aExpectedDataCount) {

		BCiBaseDataListOTO<?> dataListOTO = aDataMethodCall.execute();
		Assert.assertNotNull(dataListOTO);

		if (aTotalCountMethodCall != null) {
			Long totalCount = aTotalCountMethodCall.execute();
			Assert.assertNotNull(totalCount);

			Assert.assertEquals(totalCount.intValue(), aExpectedDataCount);

			if (dataListOTO.getTotalCount() != null && dataListOTO.getTotalCount().compareTo(-1L) > 0) {
				Assert.assertEquals(dataListOTO.getTotalCount().intValue(), aExpectedDataCount);
			}
		}
		else {
			Assert.assertNotNull(dataListOTO.getTotalCount());
			Assert.assertEquals(dataListOTO.getTotalCount().intValue(), aExpectedDataCount);
		}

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

		testBrowseViewMethod(aBrowseViewMethod, null, aFilterCondition, aSortFieldName, aExpectedDataCount, aExpectedExceptions);
	}

	/**
	 * Tests the standard browse view method
	 *
	 * @param aBrowseViewMethod the browse view method
	 * @param aTotalCountMethod Total method call command. Useful for grids without precalculated total count
	 * @param aFilterCondition the filter condition
	 * @param aSortFieldName the field name for sorting
	 * @param aExpectedDataCount the expected data count
	 * @param aExpectedExceptions the expected exceptions
	 */
	protected void testBrowseViewMethod(
			Function<BCiDataFilterITO<?>, BCiBaseDataListOTO<?>> aBrowseViewMethod,
			Function<BCiDataFilterITO<?>, Long> aTotalCountMethod,
			BCiAbstractFilterNode aFilterCondition,
			String aSortFieldName,
			int aExpectedDataCount,
			BCiExpectedExceptions aExpectedExceptions) {

		testBrowseViewMethod(
				aBrowseViewMethod,
				aTotalCountMethod,
				aFilterCondition,
				aSortFieldName,
				aExpectedDataCount,
				aExpectedExceptions.getExpectedBrowseViewException());
	}

	/**
	 * Tests the standard browse view method
	 *
	 * @param aBrowseViewMethod the browse view method
	 * @param aTotalCountMethod Total method call command. Useful for grids without precalculated total count
	 * @param aFilterCondition the filter condition
	 * @param aSortFieldName the field name for sorting
	 * @param aExpectedDataCount the expected data count
	 * @param aExpectedBrowseViewException the expected "browseView" exception
	 */
	protected void testBrowseViewMethod(
			Function<BCiDataFilterITO<?>, BCiBaseDataListOTO<?>> aBrowseViewMethod,
			Function<BCiDataFilterITO<?>, Long> aTotalCountMethod,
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
					aTotalCountMethod != null ? () -> aTotalCountMethod.apply(dataFilterITO) : null,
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

		assertDataGenerationMethodCall(() -> aBrowseExportMethod.apply(dataFilterITO), aExpectedBrowseExportException);
	}

	protected void testBrowseExportMethod(
			Function<BCiExportDataFilterITO<?>, BCcDataId> aBrowseExportMethod,
			BCiAbstractFilterNode aFilterCondition,
			Class<?> aFieldsMetadataClass,
			BCiExpectedExceptions aExpectedExceptions) {

		List<String> fieldNameList = createExportedFieldNameList(aFieldsMetadataClass);

		testBrowseExportMethod(aBrowseExportMethod, aFilterCondition, fieldNameList, aExpectedExceptions);
	}

	protected void testBrowseExportAsyncMethod(
			Function<BCiExportDataFilterITO<?>, String> aBrowseExportAsyncMethod,
			BCiAbstractFilterNode aFilterCondition,
			List<String> aFieldNameList,
			BCiExpectedExceptions aExpectedExceptions) {

		testBrowseExportAsyncMethod(aBrowseExportAsyncMethod, aFilterCondition, aFieldNameList, aExpectedExceptions.getExpectedBrowseExportException());
	}

	protected void testBrowseExportAsyncMethod(
			Function<BCiExportDataFilterITO<?>, String> aBrowseExportAsyncMethod,
			BCiAbstractFilterNode aFilterCondition,
			List<String> aFieldNameList,
			Class<?> aExpectedBrowseExportException) {

		BCiExportDataFilterITO<Object> dataFilterITO = BCsFilterUtils.createDefaultExportDataFilter(
				aFieldNameList.toArray(new String[0]),
				aFilterCondition);

		assertDataGenerationAsyncMethodCall(() -> aBrowseExportAsyncMethod.apply(dataFilterITO), aExpectedBrowseExportException);
	}

	protected void testBrowseExportAsyncMethod(
			Function<BCiExportDataFilterITO<?>, String> aBrowseExportAsyncMethod,
			BCiAbstractFilterNode aFilterCondition,
			Class<?> aFieldsMetadataClass,
			BCiExpectedExceptions aExpectedExceptions) {

		List<String> fieldNameList = createExportedFieldNameList(aFieldsMetadataClass);

		testBrowseExportAsyncMethod(aBrowseExportAsyncMethod, aFilterCondition, fieldNameList, aExpectedExceptions);
	}

	protected void testBrowseExportAsyncMethod(
			Function<BCiExportDataFilterITO<?>, String> aBrowseExportAsyncMethod,
			BCiAbstractFilterNode aFilterCondition,
			Class<?> aFieldsMetadataClass,
			Class<?> aExpectedException) {

		List<String> fieldNameList = createExportedFieldNameList(aFieldsMetadataClass);

		testBrowseExportAsyncMethod(aBrowseExportAsyncMethod, aFilterCondition, fieldNameList, aExpectedException);
	}

	private List<String> createExportedFieldNameList(Class<?> aFieldsMetadataClass) {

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

		return fieldNameList;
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

		testViewDetailMethod(aDataId, aViewDetailMethod, aExpectedExceptions.getExpectedViewDetailException());
	}

	/**
	 * Tests the standard view detail method
	 *
	 * @param <T> View Detail OTO
	 * @param aDataId the identifier of the data
	 * @param aViewDetailMethod the "view detail" method
	 * @param aExpectedViewDetailException the expected "viewDetail" exception
	 */
	protected <T extends BCiOutputDataObject> void testViewDetailMethod(
			BCcDataId aDataId,
			Function<BCcDataId, T> aViewDetailMethod,
			Class<?> aExpectedViewDetailException) {

		if (aDataId == null) {
			return;
		}

		BCiMethodCallResult<T> result = BCsAssert.assertMethodCall(
				() -> aViewDetailMethod.apply(aDataId),
				aExpectedViewDetailException);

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

		if (aDataId == null) {
			return;
		}

		BCiMethodCallResult<T> viewMethodCallResult = BCsAssert.assertMethodCall(
				() -> aViewDetailMethod.apply(aDataId),
				aExpectedExceptions.getExpectedViewDetailException());

		if (viewMethodCallResult.isTestSkipped()) {
			return;
		}

		T detailOTO = viewMethodCallResult.getResult();
		Assert.assertNotNull(detailOTO);

		BCiMethodCallResult<Void> deleteMethodCallResult = BCsAssert.assertMethodCall(
				() -> aDeleteMethod.accept(aDataId, detailOTO.getChangeTimestamp()),
				aExpectedExceptions.getExpectedDeletionException());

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
	 * @return the session user
	 */
	protected final BCiSessionUser getSessionUser() {
		BCiSessionUser sessionUser = sessionCoreService.getSessionUser();
		return sessionUser;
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
