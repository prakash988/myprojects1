package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: ;@link BCiExportContextHolder}
 * </p>
 * <p>
 * Description: Export data id holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2018 10:13
 */
public interface BCiExportContextHolder {

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return customer contract id set
	 */
	Set<BCcDataId> getCustomerContractIdSet();

	/**
	 * @return customer id set
	 */
	Set<BCcDataId> getCustomerIdSet();

	/**
	 * @return customer contract type id set
	 */
	Set<BCcDataId> getCustomerContractTypeIdSet();

	/**
	 * @return contract car model bonus condition id set
	 */
	Set<BCcDataId> getContractCarModelBonusConditionIdSet();

	/**
	 * @return car model id set
	 */
	Set<BCcDataId> getCarModelIdSet();

	/**
	 * @return user id set
	 */
	Set<BCcDataId> getUserIdSet();

	/**
	 * @return car bonus application id set
	 */
	Set<BCcDataId> getCarBonusApplicationIdSet();

	/**
	 * @return export data count
	 */
	Integer getExportDataIdCount();

}
