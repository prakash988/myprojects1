package com.bcpraha.prj.psafs.bl.core.extsys.psabank;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.product.BCiPsaBankProduct;

/**
 * <p>
 * Title: {@link BCiExternalPsaBankImportProvider}
 * </p>
 * <p>
 * Description: External PSA bank import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/20/2019 8:33 AM
 */
public interface BCiExternalPsaBankImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * @param aPsaBankProductList psa bank car bonus application product list
	 * @param aViolationCollector The violation collector
	 * @param aMandantEntryCountMap map of entry count selected by BCnMandant
	 * @return imported data id list
	 */
	List<BCcDataId> importData(
			List<BCiPsaBankProduct> aPsaBankProductList,
			StringBuilder aViolationCollector,
			Map<BCnMandant, Integer> aMandantEntryCountMap);

	/**
	 * @param aImportedExternalBankProductIdSet set of external bank product id, which has been imported successfully
	 */
	void afterImport(Set<BCcDataId> aImportedExternalBankProductIdSet);
}
