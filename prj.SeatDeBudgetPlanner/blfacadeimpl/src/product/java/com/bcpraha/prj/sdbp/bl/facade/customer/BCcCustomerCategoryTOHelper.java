package com.bcpraha.prj.sdbp.bl.facade.customer;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCigdCustomerCategorySelectableTreeItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryTOHelper}
 * </p>
 * <p>
 * Description: Customer category TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2021 16:38
 */
@Service
public class BCcCustomerCategoryTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerCategorySelectableTreeItemOTO}
	 *
	 * @param aAvailableCustomerCategoryDataOTO TO to fill
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryName customer category name
	 * @param aIsSelectable is selectable
	 * @param aIsLeaf is leaf
	 * @param aAvailableCustomerCategoryList children list
	 * @return filled TO
	 */
	public BCigdCustomerCategorySelectableTreeItemOTO fillCustomerCategorySelectableTreeItemOTO(
			BCigdCustomerCategorySelectableTreeItemOTO aAvailableCustomerCategoryDataOTO,
			BCcDataId aCustomerCategoryId,
			String aCustomerCategoryName,
			boolean aIsSelectable,
			boolean aIsLeaf,
			List<BCiCustomerCategorySelectableTreeItemOTO> aAvailableCustomerCategoryList) {

		aAvailableCustomerCategoryDataOTO.setCustomerCategoryId(aCustomerCategoryId);
		aAvailableCustomerCategoryDataOTO.setCustomerCategoryName(aCustomerCategoryName);
		aAvailableCustomerCategoryDataOTO.setSelectable(aIsSelectable);
		aAvailableCustomerCategoryDataOTO.setLeaf(aIsLeaf);
		aAvailableCustomerCategoryDataOTO.setChildrenList(aAvailableCustomerCategoryList);

		return aAvailableCustomerCategoryDataOTO;
	}

}
