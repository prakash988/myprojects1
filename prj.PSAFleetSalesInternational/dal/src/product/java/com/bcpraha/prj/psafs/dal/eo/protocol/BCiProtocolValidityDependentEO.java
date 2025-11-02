package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Collection;
import java.util.Date;

import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;

/**
 * <p>
 * Title: {@link BCiProtocolValidityDependentEO}
 * </p>
 * <p>
 * Description: Protocol validity dependent EO
 *
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2021 11:26
 */
public interface BCiProtocolValidityDependentEO {

	/**
	 * Gets protocol.
	 *
	 * @return the protocol
	 */
	BCcProtocolEO getProtocol();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets effective valid since.
	 *
	 * @return the effective valid since
	 */
	Date getEffectiveValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets effective valid until.
	 *
	 * @return the effective valid until
	 */
	Date getEffectiveValidUntil();

	/**
	 * @return is deleted
	 */
	boolean isDeleted();

	/**
	 * @return is exported to another system
	 */
	default boolean isExported() {
		return BCsCommonDaoUtils.isDataExported(getExternalDataCollection());
	}

	/**
	 * @return the external data collection
	 */
	Collection<? extends BCiExternalSystemExportableDataEO<?>> getExternalDataCollection();

}
