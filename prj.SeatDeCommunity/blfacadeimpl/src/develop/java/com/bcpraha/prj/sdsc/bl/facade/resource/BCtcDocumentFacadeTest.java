package com.bcpraha.prj.sdsc.bl.facade.resource;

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
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcDocumentFacadeTest}
 * </p>
 * <p>
 * Description: Image facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2149 $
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

		parameterBag.add(new BCcDocumentTestParameter(BCsTestUserHelper.ADMINISTRATOR_BROWN_NC, new byte[] {
				1, 2, 3, 4, 5
		}, "test"));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcDocumentFacadeTest}
	 *
	 * @param aDocumentTestParameter Test parameter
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

//	/**
//	 * Tests unzip of the stream
//	 *
//	 * @throws Exception the exception
//	 */
//	@Test
//	public void testUnzipStream() throws Exception {
//
//		InputStream inputStream = new FileInputStream("D:/Temp/KW50.zip");
//		OutputStream outputStream = new FileOutputStream("D:/Temp/KW50.xlsx");
//
//		try {
//			BCsPackUtils.unzipStream(inputStream, outputStream);
//		}
//		catch (IOException ex) {
//			throw new IllegalStateException("Error in unzipping the resource data!", ex);
//		}
//		finally {
//			inputStream.close();
//			outputStream.close();
//		}
//	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return documentTestParameter;
	}

}
