package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractBonusITO}
 * </p>
 * <p>
 * Description: Customer contract bonus ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 10. 1. 2014 15:58:02
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractBonusITO extends BCiInputDataObject {

	/**
	 * @return the selected contract period identifier
	 */
	@Nullable(true)
	BCcDataId getCustomerContractPeriodId();

	/* HPTASK simon.kohout 20.11.2017 8:48 new contract condition ? */
	/**
	 * @return the associated contract condition identifier
	 */
	@Nullable(true)
	BCcDataId getCustomerContractConditionId();
	
	/**
	 * @return the list of car models with bonuses
	 */
	@Valid
	@Nullable(false)
	List<BCiCustomerContractCarModelBonusITO> getCarModelBonusList();

	/**
	 * @return the list of special bonuses
	 */
	@Nullable(false)
	List<BCcDataId> getCustomerContractSpecialBonusList();

	/**
	 * Gets the new contract period start date if the new contract period has to be created
	 * 
	 * @return the new contract period start date or <code>null</code>
	 */
	@Nullable(true)
	Date getNewContractPeriodStartDate();

}
