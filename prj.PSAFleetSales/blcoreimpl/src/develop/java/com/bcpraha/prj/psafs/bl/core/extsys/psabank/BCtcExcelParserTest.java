package com.bcpraha.prj.psafs.bl.core.extsys.psabank;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bcpraha.common.util.datamng.parser.excel.BCcExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.BCiExcelParser;
import com.bcpraha.common.util.datamng.parser.excel.mapping.BCcExcelAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.core.common.BCcAbstractCommonTransactionalCoreTest;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCcPsaBankProduct;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCiPsaBankProduct;

/**
 * <p>
 * Title: {@link BCtcExcelParserTest}
 * </p>
 * <p>
 * Description: Excel Parser Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 06.06.2019 15:54
 */
public class BCtcExcelParserTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_PEUGEOT;

	/**
	 * @throws IOException e
	 */
	@Test(enabled = true)
	public void testParseExcelData() throws IOException {

		InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("PSA_BANK.xlsx");

		Assert.assertNotNull(inputStream);
		BCiExcelParser<BCiPsaBankProduct> excelParser = new BCcExcelParser<>(new BCcExcelAnnotationTranslateMappingStrategy<>(
				BCcPsaBankProduct.class));

		int recordCount = excelParser.resolveRecordCount(inputStream);
		List<BCiPsaBankProduct> excelParserResult = excelParser.parse(inputStream);

		Assert.assertEquals(
				recordCount,
				excelParserResult.size());

		Assert.assertEquals(excelParserResult.size(), 49);
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return userTestParam;
	}
}
