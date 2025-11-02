package com.bcpraha.prj.psafs.bl.facade.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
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
	 * Constructs {@link BCtcDocumentFacadeTest}
	 *
	 * @param aDocumentTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsDocumentFacadeTestParameterProvider.class)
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
