package com.bcpraha.prj.psafs.bl.core.extsys.incident;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import com.bcpraha.lib.customer.psa.incidmgmt.BCiPsaIncidentMessageDefinition;

/**
 * <p>
 * Title: {@link BCcPsaIncidentMessageDefinitionSupplier}
 * </p>
 * <p>
 * Description: provider for the instantiation of the PSA Incident reporter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 23.02.21 12:27
 */
public class BCcPsaIncidentMessageDefinitionSupplier implements Supplier<List<BCiPsaIncidentMessageDefinition>> {
	@Override
	public List<BCiPsaIncidentMessageDefinition> get() {
		return Arrays.asList(BCnPsaIncidentMessageDefinition.values());
	}
}
