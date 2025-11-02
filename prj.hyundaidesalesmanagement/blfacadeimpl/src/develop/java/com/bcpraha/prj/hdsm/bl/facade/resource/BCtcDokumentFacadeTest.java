package com.bcpraha.prj.hdsm.bl.facade.resource;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcDokumentFacadeTest}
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
 * @version $Rev: 4303 $
 * @date 5.2.2013 22:08:04
 */
public class BCtcDokumentFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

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

		parameterBag.add(new BCcDocumentTestParameter(BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR, new byte[] {
				1, 2, 3, 4, 5
		}, "test1"));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcDokumentFacadeTest}
	 *
	 * @param aDocumentTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcDokumentFacadeTest(BCiDocumentTestParameter aDocumentTestParameter) {
		super();
		documentTestParameter = aDocumentTestParameter;
	}

	/**
	 * Tests {@link BCiDocumentFacade#uploadDocument(com.bcpraha.common.common.BCiDocumentITO)} Tests
	 * {@link BCiDocumentFacade#getDocument(BCcDataId)}
	 */
//	@Test
//	public void testUploadAndGetDocument() {
//
//		BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
//		newDocumentITO.setDocumentName(documentTestParameter.getDokumentName());
//		newDocumentITO.setDocumentExtension("dat");
//		newDocumentITO.setDocumentData(documentTestParameter.getDocumentData());
//		newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
//		newDocumentITO.setTemporary(false);
//
//		Long documentId = documentFacade.uploadDocument(newDocumentITO);
//
//		BCiDocumentOTO documentOTO = documentFacade.getDokument(documentId);
//		Assert.assertNotNull(documentOTO);
//
//		Assert.assertEquals(documentOTO.getDokumentName(), documentTestParameter.getDokumentName());
//		Assert.assertEquals(documentOTO.getDocumentExtension(), "dat");
//		Assert.assertEquals(documentOTO.getDocumentData(), documentTestParameter.getDocumentData());
//	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return documentTestParameter;
	}

}
