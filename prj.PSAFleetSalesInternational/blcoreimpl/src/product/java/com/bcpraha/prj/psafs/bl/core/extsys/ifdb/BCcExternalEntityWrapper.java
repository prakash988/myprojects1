package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalEntityWrapper}
 * </p>
 * <p>
 * Description: External entity wrapper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.12.2021 14:55
 */
public class BCcExternalEntityWrapper<T extends BCiExternalSystemExportableDataEO<S>, S extends BCiExternalSystemDataLogEO>
		implements BCiExternalSystemExportableDataEO<S> {

	private final T mainEntity;
	private final List<T> wrappedEntityList;

	/**
	 * @param aWrappedEntityList wrapped entity list
	 */
	public BCcExternalEntityWrapper(List<T> aWrappedEntityList) {
		if (aWrappedEntityList == null || aWrappedEntityList.isEmpty()) {
			throw new IllegalArgumentException();
		}

		mainEntity = aWrappedEntityList.get(0);
		wrappedEntityList = aWrappedEntityList;

		/* Validate entities consistency */
		boolean isInconsistent = wrappedEntityList.stream().anyMatch(e -> {
			if (!BCsObjectUtils.objectsEqual(e.getExternalSystem(), mainEntity.getExternalSystem())) {
				return true;
			}
			if (!BCsObjectUtils.objectsEqual(e.getMarketMandant(), mainEntity.getMarketMandant())) {
				return true;
			}
			return false;
		});
		if (isInconsistent) {
			throw new IllegalArgumentException("Inconsistent wrapped entities!");
		}

		/* Consolidate export state */
		boolean exportRequired = mainEntity.isExportRequired();
		wrappedEntityList.forEach(e -> e.setExportRequired(exportRequired));
	}

	@Override
	public BCcExternalSystemEO getExternalSystem() {
		return mainEntity.getExternalSystem();
	}

	@Override
	public void setExternalSystem(BCcExternalSystemEO aExternalSystemEO) {
		wrappedEntityList.forEach(e -> e.setExternalSystem(aExternalSystemEO));
	}

	@Override
	public void setMarketMandant(BCcMarketMandantEO aMarketMandantEO) {
		wrappedEntityList.forEach(e -> e.setMarketMandant(aMarketMandantEO));
	}

	@Override
	public Collection<S> getExternalLogCollection() {
		return wrappedEntityList.stream().flatMap(e -> e.getExternalLogCollection().stream()).collect(Collectors.toList());
	}

	@Override
	public boolean isExportRequired() {
		return mainEntity.isExportRequired();
	}

	@Override
	public void setExportRequired(boolean aExportRequired) {
		wrappedEntityList.forEach(e -> e.setExportRequired(aExportRequired));
	}

	@Override
	public S getLastExternalExportLog() {
		S lastExternalExportLogEO = wrappedEntityList.stream().map(BCiExternalSystemExportableDataEO::getLastExternalExportLog).
				filter(Objects::nonNull).max(Comparator.comparing(e -> e.getExternalSystemLog().getPerformedAt()))
				.orElse(null);
		return lastExternalExportLogEO;
	}

	@Override
	public void setLastExternalExportLog(S aLastExternalExportLog) {
		throw new UnsupportedOperationException();
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return mainEntity.getMarketMandant();
	}
}
