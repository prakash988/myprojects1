package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletOTO;

/**
 * <p>
 * Title: {@link BCtcReportArchivFacadeTest}
 * </p>
 * <p>
 * Description: Report Archiv facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/29/2019 9:25 AM
 */
public class BCtcReportArchivFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiReportArchivFacade reportArchivFacade;

	/**
	 * Report archiv test parameter
	 */
	private final BCiReportArchivFacadeTestParameter aReportArchivFacadeTestParameter;

	/**
	 * Constructs {@link BCtcReportArchivFacadeTest}
	 *
	 * @param aReportArchivFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsReportArchivTestParameterProvider.class)
	public BCtcReportArchivFacadeTest(BCiReportArchivFacadeTestParameter aReportArchivFacadeTestParameter) {
		super();
		this.aReportArchivFacadeTestParameter = aReportArchivFacadeTestParameter;
	}

	/**
	 * Test {@link BCcReportArchivFacade#getReportArchiveBrowseView(BCiDataFilterITO)} ()}
	 */
	@Test
	public void testGetReportArchivBrowseView() throws Exception {
		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
			final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
			assertDataBrowseViewMethodCall(() -> {
				BCiReportArchivOTO reportArchivBrowseOTO = reportArchivFacade.getReportArchiveBrowseView(
						dataFilterITO);

				return reportArchivBrowseOTO;
			}, aReportArchivFacadeTestParameter.getExpectedReportArchivCount());
			return null;
		});
	}

	/**
	 * Test {@link BCcReportArchivFacade#getReportTyp()}
	 */
	@Test
	public void testGetReportTypList() {
		List<BCiKeyValueOTO<String, String>> listOfReportType = reportArchivFacade.getReportTyp();
		Assert.assertEquals(listOfReportType.size(), aReportArchivFacadeTestParameter.getExpectedReportTypCount());
	}

	/**
	 * Test {@link BCcReportArchivFacade#getReportArchivPortletData()}
	 */
	@Test
	public void testGetReportArchivPortletData() {
		BCiReportArchivPortletOTO portletDat = reportArchivFacade.getReportArchivPortletData();
		Assert.assertNotNull(portletDat.getReportTypesPortletData());
	}

	/**
	 * Test {@link BCcReportArchivFacade#getRollenList()}
	 */
	@Test
	public void testGetReportArchivRollen() {
		List<BCiKeyValueOTO<String, String>> rollen = reportArchivFacade.getRollenList();
		Assert.assertNotNull(rollen);
	}

//	@Test
//	public void testGetReportArchivDocument() {
//		BCiDocumentOTO document = reportArchivFacade.getReportDocument(aReportArchivFacadeTestParameter.getIdReportArchiv());
//		Assert.assertNull(document);
//	}

	/**
	 * Gets description of the test parameter used for current test methods
	 *
	 * @return the test parameter description
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return aReportArchivFacadeTestParameter;
	}

	@Test(enabled = false)
	public void testUpdateCreatorGeneratedReport() {
		reportArchivFacade.updateCreatorGeneratedReport();
		Assert.assertNotNull(true);
	}
}
