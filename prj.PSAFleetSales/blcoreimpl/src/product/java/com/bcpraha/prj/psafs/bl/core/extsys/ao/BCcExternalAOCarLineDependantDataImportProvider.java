package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemFilterType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.data.BCiCarLineDependentAOData;

/**
 * <p>
 * Title: {@link BCcExternalAOCarLineDependantDataImportProvider}
 * </p>
 * <p>
 * Description: External AO Car line dependant data import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.10.2018 12:11
 */
public abstract class BCcExternalAOCarLineDependantDataImportProvider<T extends BCiCarLineDependentAOData>
		extends BCcExternalAOCommonImportProvider<T> {

	@Override
	protected Predicate<T> resolveInputFilterPredicate(BCnMandant aMandant) {

		BCnExternalSystemFilterType filterType = BCcExternalAOConfiguration.getCarLinePrefixFilterTypeForMandant(aMandant);
		Set<String> carLinePrefixSet = BCcExternalAOConfiguration.getCarLinePrefixSetForMandant(aMandant);

		if (filterType == null || BCnExternalSystemFilterType.NONE.equals(filterType)) {
			return null;
		}
		else if (BCnExternalSystemFilterType.INCLUDE.equals(filterType) || BCnExternalSystemFilterType.EXCLUDE.equals(filterType)) {
			return (aData) -> {

				String carLineCode = aData.getCarLineCode();
				boolean match =
						carLinePrefixSet != null && carLinePrefixSet.stream().anyMatch(e -> StringUtils.startsWithIgnoreCase(carLineCode, e));

				if (BCnExternalSystemFilterType.INCLUDE.equals(filterType)) {
					return match;
				}
				else {
					return !match;
				}
			};
		}
		else {
			throw new IllegalStateException("Unsupported filter type");
		}

	}

	@Override
	protected List<String> resolveIdentifierCode(T aCarLineDependentAOData) {
		String identifier = aCarLineDependentAOData.getIdentifier();
		String carLineIdentifier = aCarLineDependentAOData.getCarLineCode();

		if (StringUtils.isEmpty(identifier) || StringUtils.isEmpty(carLineIdentifier)) {
			getLogger().warn("[SKIPPED] The data identifier is missing!");
			return null;
		}

		List<String> dataIdent = Stream.of(identifier, carLineIdentifier).collect(Collectors.toList());
		return dataIdent;

	}
}
