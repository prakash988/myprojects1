package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcDocumentFacadeTest}
 * </p>
 * <p>
 * Description: System facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 5.2.2013 22:08:04
 */
public class BCtcDocumentFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDocumentFacade documentFacade;

	private final BCiDocumentTestParameter documentTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcDocumentTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new byte[] {
				1, 2, 3, 4, 5
		}, "test1"));

		parameterBag.add(new BCcDocumentTestParameter(BCsTestUserHelper.SUPERVISOR_CITROEN, new byte[] {
				11, 12, 13, 14, 15
		}, "test2"));

		parameterBag.add(new BCcDocumentTestParameter(BCsTestUserHelper.SUPERVISOR_DS, new byte[] {
				21, 22, 23, 24, 25
		}, "test3"));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcDocumentFacadeTest}
	 *
	 * @param aDocumentTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcDocumentFacadeTest(BCiDocumentTestParameter aDocumentTestParameter) {
		super();
		documentTestParameter = aDocumentTestParameter;
	}

	/**
	 * Tests {@link BCiDocumentFacade#uploadDocument(com.bcpraha.common.common.BCiDocumentITO)} Tests
	 * {@link BCiDocumentFacade#getDocument(BCcDataId)}
	 */
	@Test
	public void testUploadAndGetDocument() {

		BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
		newDocumentITO.setDocumentName(documentTestParameter.getDocumentName());
		newDocumentITO.setDocumentExtension("dat");
		newDocumentITO.setDocumentData(documentTestParameter.getDocumentData());
		newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
		newDocumentITO.setTemporary(false);

		BCcDataId documentId = documentFacade.uploadDocument(newDocumentITO);

		BCiDocumentOTO documentOTO = documentFacade.getDocument(documentId);
		Assert.assertNotNull(documentOTO);

		Assert.assertEquals(documentOTO.getDocumentName(), documentTestParameter.getDocumentName());
		Assert.assertEquals(documentOTO.getDocumentExtension(), "dat");
		Assert.assertEquals(documentOTO.getDocumentData(), documentTestParameter.getDocumentData());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return documentTestParameter;
	}

}
