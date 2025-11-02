package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;

/**
 * <p>
 * Title: {@link BCcExternalFadFinancialApprovalOpportunityIdentifiedDocumentImportProvider}
 * </p>
 * <p>
 * Description: external fad opportunity import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.07.2024 16:25
 */
@Service
public class BCcExternalFadFinancialApprovalOpportunityIdentifiedDocumentImportProvider extends
		BCcAbstractExternalFadFinancialApprovalDocumentImportProvider {

	@Override
	protected String normalizeFileName(String aFileName) {
		if (aFileName != null && aFileName.length() > 3) {
			return StringUtils.substring(aFileName, 0, aFileName.length() - 3);
		}
		return aFileName;
	}

	@Override
	protected BCnFinancialApprovalPropertyType getFinancialApprovalPropertyType() {
		return BCnFinancialApprovalPropertyType.OPPORTUNITY_ID;
	}

	@Override
	protected String getPropertyName() {
		return "opportunity";
	}
}
