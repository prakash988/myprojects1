package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableFinancialApprovalCarSegmentOTO}
 * </p>
 * <p>
 * Description: Financial approval car segment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.07.2022 11:58
 */
@PlTO(idProperty = "itemIdentifier")
public interface BCiAvailableFinancialApprovalCarSegmentOTO extends BCiOutputDataObject {

	/**
	 * @return unique item identifier. if isLeaf=true then the identifier is car segment id
	 */
	@NotNull
	BCcDataId getItemIdentifier();

	/**
	 * @return item name
	 */
	String getItemName();

	/**
	 * @return is item selectable
	 */
	boolean isSelectable();

	/**
	 * @return is item a leaf in the car model structure
	 */
	boolean isLeaf();

	/**
	 * @return children list
	 */
	List<BCiAvailableFinancialApprovalCarSegmentOTO> getChildrenList();

}
