package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;

/**
 * <p>
 * Title: {@link BCcExternalFadFinancialApprovalReferenceIdentifiedDocumentImportProvider}
 * </p>
 * <p>
 * Description: external fad reference import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.07.2024 16:26
 */
@Service
public class BCcExternalFadFinancialApprovalReferenceIdentifiedDocumentImportProvider
		extends BCcAbstractExternalFadFinancialApprovalDocumentImportProvider {

	@Override
	protected String normalizeFileName(String aFileName) {
		return aFileName;
	}

	@Override
	protected BCnFinancialApprovalPropertyType getFinancialApprovalPropertyType() {
		return BCnFinancialApprovalPropertyType.REFERENCE;
	}

	@Override
	protected String getPropertyName() {
		return "reference";
	}
}
